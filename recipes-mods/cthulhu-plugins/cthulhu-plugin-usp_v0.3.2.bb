SUMMARY = "cthulhu plugin to configure usp on the host"
LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=f8eaa5ae328592b1346db42ce2936d90"

inherit config-prpl-lcm

SRC_URI = "git://gitlab.com/prpl-foundation/lcm/plugins/cthulhu/cthulhu-plugin-usp.git;protocol=https;nobranch=1"
SRCREV = "995790a66fa7dc14e51925f52c368d542be948d1"
S = "${WORKDIR}/git"

DEPENDS += "libamxc libamxm libamxp libamxd libamxo libamxb libsahtrace libcthulhu libocispec liblcm util-linux"

RDEPENDS:${PN} += "libamxc libamxm libamxp libamxd libamxo libamxb libsahtrace libcthulhu libocispec liblcm util-linux-libuuid"

FILES_${PN} = " \
    /usr/lib/amx/cthulhu/plugins/cthulhu-plugin-usp.so \
    /etc/amx/cthulhu/extensions/cthulhu-plugin-usp.odl \
    /etc/amx/cthulhu/extensions/cthulhu_usp.odl \
"
