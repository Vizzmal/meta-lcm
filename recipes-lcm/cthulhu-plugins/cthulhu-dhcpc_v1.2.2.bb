
SRC_URI = "git://gitlab.com/prpl-foundation/lcm/plugins/cthulhu/cthulhu-dhcpc.git;protocol=https;nobranch=1 \
          " 

SRCREV = "v1.2.2"
S = "${WORKDIR}/git"
inherit pkgconfig config-prpl-lcm

SUMMARY = "Cthulhu dhcpc plugin"
LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=6985054d3f2d7dbde00e278406c8cda2"

COMPONENT = "cthulhu-dhcpc"

DEPENDS += "libamxc"
DEPENDS += "libamxm"
DEPENDS += "libamxp"
DEPENDS += "libamxd"
DEPENDS += "libamxo"
DEPENDS += "libamxb"
DEPENDS += "libsahtrace"
DEPENDS += "libcthulhu"
DEPENDS += "liblcm"

RDEPENDS_${PN} += "libamxc"
RDEPENDS_${PN} += "libamxm"
RDEPENDS_${PN} += "libamxp"
RDEPENDS_${PN} += "libamxd"
RDEPENDS_${PN} += "libamxo"
RDEPENDS_${PN} += "libamxb"
RDEPENDS_${PN} += "libsahtrace"
RDEPENDS_${PN} += "libcthulhu"
RDEPENDS_${PN} += "liblcm"

FILES_${PN} += "/usr/lib/amx/cthulhu/plugins/cthulhu-dhcpc.so"
FILES_${PN} += "/usr/lib/amx/cthulhu/plugins/mibs/*.odl"
FILES_${PN} += "/usr/lib/amx/cthulhu/plugins/dhcpc/*.script"
