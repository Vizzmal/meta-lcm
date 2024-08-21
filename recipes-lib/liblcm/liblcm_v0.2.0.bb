

SRC_URI = "git://gitlab.com/prpl-foundation/lcm/libraries/liblcm.git;protocol=https;nobranch=1"
SRCREV = "c156db93c653b7fea654f4d9e2b97f7fbe5cabcc"

S = "${WORKDIR}/git"

inherit pkgconfig config-ambiorix

SUMMARY = "The module liblcm provides common functions and datastructures for LCM components"
LICENSE += "BSD-2-Clause-Patent & SAH"
LIC_FILES_CHKSUM += "file://LICENSE;md5=cd9db409406fd4c7234d852479547016"

COMPONENT = "liblcm"



export CONFIG_SAH_LIB_LCM

CONFIG_SAH_LIB_LCM ??= "y"

SAH_CONFIG += " \
                CONFIG_SAH_LIB_LCM \
                "

DEPENDS += "libamxc"
DEPENDS += "libamxo"
DEPENDS += "libamxp"
DEPENDS += "libamxd"
DEPENDS += "libamxp"
DEPENDS += "libsahtrace"

RDEPENDS:${PN} += "libamxc"
RDEPENDS:${PN} += "libamxo"
RDEPENDS:${PN} += "libamxp"
RDEPENDS:${PN} += "libamxd"
RDEPENDS:${PN} += "libamxp"
RDEPENDS:${PN} += "libsahtrace"

EXTRA_OEMAKE += "DEST=${D} \
                 PREFIX=${prefix} \
                 LIBDIR=${libdir} \
                 BINDIR=${bindir} \
                 INCLUDEDIR=${includedir} \
                 "

FILES:${PN}-dev += "${INCLUDEDIR}/lcm/*.h"
FILES:${PN}-staticdev += "${LIBDIR}/${COMPONENT}.a"
FILES:${PN} += "${LIBDIR}/${COMPONENT}${SOLIBS}"
FILES:${PN}-dev += "${LIBDIR}/${COMPONENT}${SOLIBSDEV}"
