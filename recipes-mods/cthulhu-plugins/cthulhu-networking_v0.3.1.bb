SUMMARY = "Cthulhu networking plugin"
LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=f8eaa5ae328592b1346db42ce2936d90"

inherit config-prpl-lcm

SRC_URI = "git://gitlab.com/prpl-foundation/lcm/plugins/cthulhu/cthulhu-networking.git;protocol=https;nobranch=1" 
SRCREV = "4cdba37e346d575cdf51d450bcb4baec057f83e8"
S = "${WORKDIR}/git"

DEPENDS += "libamxc libamxm libamxp libamxd libamxo libamxb libsahtrace libcthulhu liblcm"

RDEPENDS:${PN} += "libamxc libamxm libamxp libamxd libamxo libamxb libsahtrace libcthulhu liblcm"

FILES:${PN} += "/usr/lib/amx/cthulhu/plugins/cthulhu-networking.so"
FILES:${PN} += "/usr/lib/amx/cthulhu/plugins/mibs/*.odl"
