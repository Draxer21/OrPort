import sys, nbtlib
from nbtlib.tag import Byte
level = nbtlib.load(sys.argv[1] + "/level.dat")
level["Data"]["allowCommands"] = Byte(1)
level.save()
print("comandos activados")
