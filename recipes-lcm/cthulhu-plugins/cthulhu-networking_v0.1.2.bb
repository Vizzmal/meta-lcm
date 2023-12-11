
SRC_URI = "git://gitlab.com/prpl-foundation/lcm/plugins/cthulhu/cthulhu-networking.git;protocol=https;nobranch=1 \
          " 

SRCREV = "v0.1.2"
S = "${WORKDIR}/git"
inherit pkgconfig config-prpl-lcm

SUMMARY = "Cthulhu networking plugin"
LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=6985054d3f2d7dbde00e278406c8cda2"

COMPONENT = "cthulhu-networking"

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

FILES_${PN} += "/usr/lib/amx/cthulhu/plugins/cthulhu-networking.so"
FILES_${PN} += "/usr/lib/amx/cthulhu/plugins/mibs/*.odl"
