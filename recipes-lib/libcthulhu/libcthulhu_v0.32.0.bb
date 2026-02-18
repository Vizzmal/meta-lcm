SUMMARY = "The module libcthulhu provides functions and datastructures that are shared between Cthulhu and its backends"
LICENSE += "BSD-2-Clause-Patent & SAH & BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=f8eaa5ae328592b1346db42ce2936d90"

inherit config-prpl-lcm

SRC_URI = "git://gitlab.com/prpl-foundation/lcm/libraries/libcthulhu.git;protocol=https;nobranch=1"
SRCREV = "95a9c5cc4101b8d985e7f7d9e2816400bc3749d3"
S = "${WORKDIR}/git"

DEPENDS += "libamxc libamxj libocispec libsahtrace liblcm acl"
RDEPENDS:${PN} += "libamxc libamxj libocispec libsahtrace liblcm acl"

FILES:${PN} += "${libdir}/libcthulhu${SOLIBS}"
FILES:${PN}-dev += "${includedir}/cthulhu/*.h"
FILES:${PN}-dev += "${libdir}/libcthulhu${SOLIBSDEV}"
FILES:${PN}-staticdev += "${libdir}/libcthulhu.a"
