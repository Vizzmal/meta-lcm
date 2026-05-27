SUMMARY = "The module timingila-rlyeh provides rlyeh support as a packager backend to timingila"
LICENSE += "SAH & BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=f8eaa5ae328592b1346db42ce2936d90"

inherit config-prpl-lcm

SRC_URI = "git://gitlab.com/prpl-foundation/lcm/modules/timingila-rlyeh.git;protocol=https;nobranch=1"
SRCREV = "b71c6fae1c6829621fa751de2e6577afa7c877be"
S = "${WORKDIR}/git"

DEPENDS += "libamxc libamxm libamxp libamxd libamxo libamxb libsahtrace timingila librlyeh"
RDEPENDS:${PN} += "libamxc libamxm libamxp libamxd libamxo libamxb libsahtrace rlyeh timingila"

FILES:${PN} += "${libdir}/timingila-rlyeh/timingila-rlyeh.so"
