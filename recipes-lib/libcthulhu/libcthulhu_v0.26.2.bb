

SRC_URI = "git://gitlab.com/prpl-foundation/lcm/libraries/libcthulhu.git;protocol=https;nobranch=1"
SRCREV = "f772d5456825eccb42f28f99206414077ec05f2a"

S = "${WORKDIR}/git"

inherit pkgconfig config-ambiorix

SUMMARY = "The module libcthulhu provides functions and datastructures that are shared between Cthulhu and its backends"
LICENSE += "BSD-2-Clause-Patent & SAH & BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE.BSD;md5=cd9db409406fd4c7234d852479547016"
LIC_FILES_CHKSUM += "file://LICENSE.BSD;md5=cd9db409406fd4c7234d852479547016"

COMPONENT = "libcthulhu"



export CONFIG_SAH_LIB_CTHULHU

CONFIG_SAH_LIB_CTHULHU ??= "y"

SAH_CONFIG += " \
                CONFIG_SAH_LIB_CTHULHU \
                "

DEPENDS += "libamxc"
DEPENDS += "libamxj"
DEPENDS += "libocispec"
DEPENDS += "libsahtrace"

RDEPENDS:${PN} += "libamxc"
RDEPENDS:${PN} += "libamxj"
RDEPENDS:${PN} += "libocispec"
RDEPENDS:${PN} += "libsahtrace"

EXTRA_OEMAKE += "DEST=${D} \
                 PREFIX=${prefix} \
                 LIBDIR=${libdir} \
                 BINDIR=${bindir} \
                 INCLUDEDIR=${includedir} \
                 "

FILES:${PN}-dev += "${INCLUDEDIR}/cthulhu/*.h"
FILES:${PN}-staticdev += "${LIBDIR}/${COMPONENT}.a"
FILES:${PN} += "${LIBDIR}/${COMPONENT}${SOLIBS}"
FILES:${PN}-dev += "${LIBDIR}/${COMPONENT}${SOLIBSDEV}"
