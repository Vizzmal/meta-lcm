

SRC_URI = "git://gitlab.com/prpl-foundation/lcm/modules/timingila-cthulhu.git;protocol=https;nobranch=1"
SRCREV = "fac8bd4a1ab297598febba9506374d2278e0fa12"

S = "${WORKDIR}/git"

inherit pkgconfig config-ambiorix

SUMMARY = "The module timingila-cthulhu provides cthulhu support as a container backend to timingila"
LICENSE += "SAH & BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=cd9db409406fd4c7234d852479547016"

COMPONENT = "timingila-cthulhu"



export CONFIG_SAH_LIB_TIMINGILA-CTHULHU

CONFIG_SAH_LIB_TIMINGILA-CTHULHU ??= "y"

SAH_CONFIG += " \
                CONFIG_SAH_LIB_TIMINGILA-CTHULHU \
                "

DEPENDS += "libamxc"
DEPENDS += "libamxm"
DEPENDS += "libamxp"
DEPENDS += "libamxb"
DEPENDS += "libsahtrace"
DEPENDS += "libcthulhu"
DEPENDS += "timingila"

RDEPENDS:${PN} += "libamxc"
RDEPENDS:${PN} += "libamxm"
RDEPENDS:${PN} += "libamxp"
RDEPENDS:${PN} += "libamxb"
RDEPENDS:${PN} += "libsahtrace"
RDEPENDS:${PN} += "cthulhu"
RDEPENDS:${PN} += "timingila"

EXTRA_OEMAKE += "DEST=${D} \
                 PREFIX=${prefix} \
                 LIBDIR=${libdir} \
                 BINDIR=${bindir} \
                 INCLUDEDIR=${includedir} \
                 "

FILES:${PN} += "${LIBDIR}/${COMPONENT}/${COMPONENT}.so"
