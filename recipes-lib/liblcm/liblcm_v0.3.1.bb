SUMMARY = "The module liblcm provides common functions and datastructures for LCM components"
LICENSE += "BSD-2-Clause-Patent & SAH"
LIC_FILES_CHKSUM += "file://LICENSE;md5=f8eaa5ae328592b1346db42ce2936d90"

inherit config-prpl-lcm

SRC_URI = "git://gitlab.com/prpl-foundation/lcm/libraries/liblcm.git;protocol=https;nobranch=1"
SRCREV = "6082c3358c72e5c67c7a2120231cbfa2cfe1937b"
S = "${WORKDIR}/git"

DEPENDS += "libamxc libamxo libamxp libamxd libamxp libamxj libsahtrace yajl"
RDEPENDS:${PN} += "libamxc libamxo libamxp libamxd libamxp libamxj libsahtrace yajl"

FILES:${PN} += "${libdir}/liblcm${SOLIBS}"
FILES:${PN}-dev += "${libdir}/liblcm${SOLIBSDEV}"
FILES:${PN}-dev += "${includedir}/lcm/*.h"
FILES:${PN}-staticdev += "${libdir}/liblcm.a"
