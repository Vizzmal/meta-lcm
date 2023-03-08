SUMMARY = "Prpl LCM module timingila-celephais"
DESCRIPTION = "timingila-celephais is an adapter module for celephais."

LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=2b4b9871fa75f8b15d1c4c7129674b74"

SRC_URI = "git://git@gitlab.com:prpl-foundation/lcm/modules/timingila-celephais.git;protocol=ssh;branch=master"
SRCREV = "4734c6c1f008de04947bb57450e49ad728b0f966"
S = "${WORKDIR}/git"
inherit pkgconfig config-prpl-lcm

COMPONENT = "timingila-celephais"

DEPENDS += "libamxc"
DEPENDS += "libamxm"
DEPENDS += "libamxp"
DEPENDS += "libamxd"
DEPENDS += "libamxb"
DEPENDS += "libsahtrace"
DEPENDS += "libcelephais"
DEPENDS += "timingila"

RDEPENDS_${PN} += "libamxc"
RDEPENDS_${PN} += "libamxm"
RDEPENDS_${PN} += "libamxp"
RDEPENDS_${PN} += "libamxd"
RDEPENDS_${PN} += "libamxb"
RDEPENDS_${PN} += "libsahtrace"
RDEPENDS_${PN} += "libcelephais"
RDEPENDS_${PN} += "timingila"

FILES_${PN} += "/usr/lib/timingila-celephais/timingila-celephais.so"

do_compile() {
  echo "build source code"
  cd ${S}/src
  make
}
