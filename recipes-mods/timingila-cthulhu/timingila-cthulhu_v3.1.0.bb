SUMMARY = "The module timingila-cthulhu provides cthulhu support as a container backend to timingila"
LICENSE += "SAH & BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=f8eaa5ae328592b1346db42ce2936d90"

inherit config-prpl-lcm

SRC_URI = "git://gitlab.com/prpl-foundation/lcm/modules/timingila-cthulhu.git;protocol=https;nobranch=1"
SRCREV = "86886d68cc2231f84821dedbcea711c942cf5986"
S = "${WORKDIR}/git"

DEPENDS += "libamxc libamxm libamxp libamxb libsahtrace libcthulhu liblcm timingila"
RDEPENDS:${PN} += "libamxc libamxm libamxp libamxb libsahtrace cthulhu liblcm timingila"

FILES:${PN} += "${libdir}/timingila-cthulhu/timingila-cthulhu.so"
