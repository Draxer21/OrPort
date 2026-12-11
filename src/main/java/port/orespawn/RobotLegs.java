package port.orespawn;

import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;

/**
 * The walking legs of the Spider Robot (8) and the Red Ant Robot (6), from updateLegs, findNewFooting and
 * getNewVelocity of the 1.7.10 classes and RenderSpiderRobotInfo: each foot holds on to a block until the body has moved
 * too far from it, then looks for new footing ahead and swings the three leg segments towards it. Runs on the client.
 */
final class RobotLegs {
    final boolean ant;
    final int count;
    final float seg, maxReach, minReach, daFactor, velMul, velMin, velMax;
    final float[] ydisplayangle, ycurrentangle, yvelocity, ymid, yoff, yrange, uddisplayangle, udcurrentangle, udvelocity,
        pxvelocity, footX, footY, footZ, legoff, realX, realY, realZ, uppoint;
    final double[] p1, p2, p3;
    final int[] footup, footingticker, pairedwith;
    int gpcounter;

    RobotLegs(boolean ant, Entity e) {
        this.ant = ant;
        count = ant ? 6 : 8;
        seg = ant ? 49 : 99;
        maxReach = ant ? 144 : 294;
        minReach = ant ? 22 : 32;
        daFactor = ant ? 8f / 6f : 8f / 7f;
        velMul = ant ? 18 : 8;
        velMin = ant ? 2 : 1;
        velMax = ant ? 8 : 4;
        ydisplayangle = new float[count]; ycurrentangle = new float[count]; yvelocity = new float[count];
        ymid = new float[count]; yoff = new float[count]; yrange = new float[count];
        uddisplayangle = new float[count]; udcurrentangle = new float[count]; udvelocity = new float[count];
        pxvelocity = new float[count]; footX = new float[count]; footY = new float[count]; footZ = new float[count];
        legoff = new float[count]; realX = new float[count]; realY = new float[count]; realZ = new float[count];
        uppoint = new float[count]; p1 = new double[count]; p2 = new double[count]; p3 = new double[count];
        footup = new int[count]; footingticker = new int[count]; pairedwith = new int[count];
        float[] off = ant ? new float[]{0.75f, 0.75f, 1.0f, 1.0f, 1.15f, 1.15f} : new float[]{1.25f, 1.25f, 2.0f, 2.0f, 1.75f, 1.75f, 3.4f, 3.4f};
        float[] mid = ant ? new float[]{0f, (float)Math.PI, -0.7853982f, 3.9269907f, 0.7853982f, 2.3561945f}
            : new float[]{-0.32f, 3.4615927f, -1.0f, 4.1415925f, 0.62831855f, 2.5132742f, 1.05f, 2.0915928f};
        float[] yo = ant ? new float[]{-0.75f, -0.75f, -0.75f, -0.75f, -0.75f, -0.75f} : new float[]{-0.3f, -0.3f, -0.1f, -0.1f, -0.3f, -0.3f, -0.1f, -0.1f};
        for (int i = 0; i < count; i++) {
            p1[i] = Math.PI / 4;
            p3[i] = -Math.PI / 4;
            footX[i] = (float)e.getX();
            footY[i] = (float)e.getY();
            footZ[i] = (float)e.getZ();
            footup[i] = 1;
            legoff[i] = off[i];
            ymid[i] = mid[i];
            yoff[i] = yo[i];
            yrange[i] = i % 2 == 0 ? 0.2617994f : -0.2617994f;
            pairedwith[i] = i % 2 == 0 ? i + 1 : i - 1;
        }
    }

    private float newVelocity(float v, float diff, float cur) {
        float tv = Math.clamp(v * velMul, velMin, velMax);
        if (diff > 0) {
            if (diff < Math.PI / 360 * tv) return 0;
            cur = (float)(cur + 0.004363323129985824 * tv);
            if (diff < 0.06981317007977318 * tv) cur = (float)(Math.PI / 180 * tv);
            if (diff < Math.PI / 90 * tv) cur = (float)(Math.PI / 360 * tv);
            if (cur > 0.06981317007977318 * tv) cur = (float)(0.06981317007977318 * tv);
        } else {
            if (diff > -Math.PI / 360 * tv) return 0;
            cur = (float)(cur - 0.004363323129985824 * tv);
            if (diff > -0.06981317007977318 * tv) cur = -(float)(Math.PI / 180 * tv);
            if (diff > -Math.PI / 90 * tv) cur = -(float)(Math.PI / 360 * tv);
            if (cur < -0.06981317007977318 * tv) cur = -(float)(0.06981317007977318 * tv);
        }
        return cur;
    }
    private static double wrapPi(double a) {
        while (a > Math.PI) a -= Math.PI * 2;
        while (a < -Math.PI) a += Math.PI * 2;
        return a;
    }
    private double heading(Entity e, int i) { return Math.toRadians(Mth.wrapDegrees(e.getYRot() + 90.0f)) + ymid[i]; }

    void update(Entity e) {
        Level level = e.level();
        float yaw = e.getYRot() % 360f;
        if (yaw < 0) yaw += 360f;
        gpcounter++;
        float d1 = (float)(e.xo - e.getX()), d2 = (float)(e.yo - e.getY()), d3 = (float)(e.zo - e.getZ());
        float realv = (float)Math.sqrt(d1 * d1 + d2 * d2 + d3 * d3);
        for (int i = 0; i < count; i++) {
            int fcount = 0;
            footingticker[i]++;
            realX[i] = (float)(e.getX() - legoff[i] * Math.sin(heading(e, i)));
            realZ[i] = (float)(e.getZ() + legoff[i] * Math.cos(heading(e, i)));
            realY[i] = (float)e.getY() + yoff[i];
            int it = footingticker[i] + footingticker[pairedwith[i]];
            if (it > 50 && footingticker[i] > footingticker[pairedwith[i]]) footingticker[i] = 0;
            d1 = realX[i] - footX[i]; d2 = realY[i] - footY[i]; d3 = realZ[i] - footZ[i];
            float dd = (float)Math.sqrt(d1 * d1 + d2 * d2 + d3 * d3) * 16f;
            float da = (float)(Math.abs(ycurrentangle[i] - (Math.toRadians(Mth.wrapDegrees(yaw)) + ymid[i])) % (Math.PI * 2));
            da = Math.abs((float)wrapPi(da));
            if (dd > maxReach || dd < minReach || da > Math.abs(yrange[i]) * daFactor || Math.abs(udcurrentangle[i]) > 1.25 || footingticker[i] == 0) {
                findNewFooting(e, level, i);
                d1 = realX[i] - footX[i]; d2 = realY[i] - footY[i]; d3 = realZ[i] - footZ[i];
                dd = (float)Math.sqrt(d1 * d1 + d2 * d2 + d3 * d3) * 16f;
            }
            float cc = (float)(seg * Math.cos(p2[i] - p1[i])) + seg + (float)(seg * Math.cos(p2[i] - p3[i]));
            float diff = cc - dd;
            pxvelocity[i] = newVelocity(realv, (float)(diff * Math.PI / 360.0), pxvelocity[i]);
            if (pxvelocity[i] == 0 || Math.abs(diff) < 8) fcount++;
            p1[i] += pxvelocity[i];
            p2[i] = 0;
            p3[i] = -p1[i];
            dd = uppoint[i] != 0 ? (float)Math.atan2(dd, (realY[i] - uppoint[i]) * 16.0) : (float)Math.atan2(dd, (realY[i] - footY[i]) * 16.0);
            float udWanted = (float)wrapPi(dd - Math.PI / 2);
            double rhdir = udcurrentangle[i];
            diff = (float)wrapPi((udWanted - rhdir) % (Math.PI * 2));
            udvelocity[i] = newVelocity(realv * 2, diff, udvelocity[i]);
            if (udvelocity[i] == 0 || Math.abs(diff) < Math.PI / 90) { uppoint[i] = 0; fcount++; }
            rhdir = wrapPi(rhdir + udvelocity[i]);
            uddisplayangle[i] = udcurrentangle[i] = (float)rhdir;
            float yWanted = (float)Math.atan2(realZ[i] - footZ[i], realX[i] - footX[i]);
            double rdv = (yWanted - ycurrentangle[i]) % (Math.PI * 2);
            if (rdv > Math.PI) rdv -= Math.PI * 2;
            if (rdv < -Math.PI) rdv += Math.PI * 2;
            diff = (float)rdv;
            yvelocity[i] = newVelocity(realv, diff, yvelocity[i]);
            if (yvelocity[i] == 0 || Math.abs(diff) < Math.PI / 90) fcount++;
            ycurrentangle[i] = (float)wrapPi(ycurrentangle[i] + yvelocity[i]);
            ydisplayangle[i] = (float)wrapPi(ycurrentangle[i] - Math.toRadians(Mth.wrapDegrees(yaw)) - Math.PI / 2);
            if (fcount == 3) footup[i] = 0;
        }
    }

    private void findNewFooting(Entity e, Level level, int i) {
        float f = ant ? 9 : 16;
        boolean found = false;
        double rhdir = Math.toRadians((e.getYRot() + 90.0f) % 360.0f);
        footingticker[i] = 0;
        float d1 = (float)(e.getX() - e.xo), d3 = (float)(e.getZ() - e.zo), d2, dd;
        double rhm = Math.atan2(d3, d1);
        double velocity = Math.sqrt(d1 * d1 + d3 * d3);
        double rdv = Math.abs(rhm - rhdir) % (Math.PI * 2);
        if (rdv > Math.PI) rdv -= Math.PI * 2;
        rdv = Math.abs(rdv);
        if (Math.abs(velocity) < 0.01) rdv = 0;
        float range = yrange[i] * (ant ? 0.8f : 0.875f);
        if (Math.abs((e.yRotO - e.getYRot()) % 360.0f) > 0.75f) range = 0;
        if (i >= 4) f = ant ? 4 : 10;
        if (rdv > 1.5) {
            range = -range;
            f = ant ? 4 : 10;
            if (i >= 4) f = ant ? 9 : 16;
        }
        if (ant && i < 2) f = 6;
        double head = heading(e, i);
        float deffx = (float)(realX[i] - f / 2.0f * Math.sin(head));
        float deffz = (float)(realZ[i] + f / 2.0f * Math.cos(head));
        float deffy = realY[i] - 1;
        float fx = deffx, fy = deffy, fz = deffz;
        float oldf = f, minF = ant ? 2.5f : 3.5f;
        int span = 1, top = ant ? 8 : 11, bottom = ant ? -9 : -14;
        var pos = new BlockPos.MutableBlockPos();
        while (!found && f > minF) {
            fx = (float)(realX[i] - f * Math.sin(head - range));
            fz = (float)(realZ[i] + f * Math.cos(head - range));
            fy = realY[i];
            for (int j = top; !found && j > bottom; j--) {
                for (int m = -span; !found && m <= span; m++) {
                    for (int n = -span; !found && n <= span; n++) {
                        pos.set((int)fx + m, (int)fy + j, (int)fz + n);
                        var state = level.getBlockState(pos);
                        if (state.isAir() || state.getCollisionShape(level, pos).isEmpty()) continue;
                        if (ant) {
                            float a = realX[i] - (fx + m), b = realY[i] - (fy + j + 1), c = realZ[i] - (fz + n);
                            if (Math.sqrt(a * a + b * b + c * c) * 16 > maxReach) continue;
                        }
                        fy += j + 1;
                        fx += m;
                        fz += n;
                        found = true;
                    }
                }
            }
            if (found && !ant) {
                d1 = realX[i] - fx; d2 = realY[i] - fy; d3 = realZ[i] - fz;
                if (Math.sqrt(d1 * d1 + d2 * d2 + d3 * d3) * 16 > maxReach) found = false;
            }
            if ((f -= 1) >= minF || range == 0) continue;
            range = 0;
            span = 3;
            f = oldf;
        }
        if (!found) { fx = deffx; fy = deffy; fz = deffz; }
        float sfx = footX[i], sfy = footY[i], sfz = footZ[i];
        footX[i] = fx; footY[i] = fy; footZ[i] = fz;
        if (footup[i] == 0) {
            footup[i] = 1;
            d1 = sfx - fx; d2 = sfy - fy; d3 = sfz - fz;
            dd = (float)Math.sqrt(d1 * d1 + d2 * d2 + d3 * d3) * 16;
            float up = (sfy + fy) / 2;
            if (dd > 3) up += ant ? 0.3f : 1.0f;
            if (dd > (ant ? 24 : 48)) up += ant ? 0.6f : 1.5f;
            if (dd > (ant ? 50 : 100)) up += ant ? 0.6f : 1.5f;
            uppoint[i] = up;
        }
    }
}
