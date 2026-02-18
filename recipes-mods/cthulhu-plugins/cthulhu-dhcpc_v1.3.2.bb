SUMMARY = "Cthulhu dhcpc plugin"
LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=f8eaa5ae328592b1346db42ce2936d90"

inherit config-prpl-lcm

SRC_URI = "git://gitlab.com/prpl-foundation/lcm/plugins/cthulhu/cthulhu-dhcpc.git;protocol=https;nobranch=1" 
SRCREV = "8d0ac13c2f745a09f89908c2f7051b5656f5fa5c"
S = "${WORKDIR}/git"

DEPENDS += "libamxc libamxm libamxp libamxd libamxo libamxb libsahtrace libcthulhu liblcm"

RDEPENDS:${PN} += "libamxc libamxm libamxp libamxd libamxo libamxb libsahtrace libcthulhu liblcm"

FILES:${PN} += "/usr/lib/amx/cthulhu/plugins/cthulhu-dhcpc.so"
FILES:${PN} += "/usr/lib/amx/cthulhu/plugins/mibs/*.odl"
FILES:${PN} += "/usr/lib/amx/cthulhu/plugins/dhcpc/*.script"
