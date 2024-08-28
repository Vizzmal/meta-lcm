

SRC_URI = "git://gitlab.com/prpl-foundation/lcm/libraries/librlyeh.git;protocol=https;nobranch=1"
SRCREV = "bf8907d5c6e24ff81b8bbe5a25442f2175425cb5"

S = "${WORKDIR}/git"

inherit pkgconfig config-ambiorix

SUMMARY = "The module librlyeh provides functions and datastructures to interact with OCI registries"
LICENSE += "BSD-2-Clause-Patent & SAH"
LIC_FILES_CHKSUM += "file://LICENSE;md5=cd9db409406fd4c7234d852479547016"

COMPONENT = "librlyeh"



export CONFIG_SAH_LIB_RLYEH

CONFIG_SAH_LIB_RLYEH ??= "y"

SAH_CONFIG += " \
                CONFIG_SAH_LIB_RLYEH \
                "

DEPENDS += "libamxc"
DEPENDS += "libamxj"
DEPENDS += "yajl"
DEPENDS += "libocispec"
DEPENDS += "openssl"
DEPENDS += "curl"
DEPENDS += "libsahtrace"
DEPENDS += "gpgme"

RDEPENDS:${PN} += "libamxc"
RDEPENDS:${PN} += "libamxj"
RDEPENDS:${PN} += "yajl"
RDEPENDS:${PN} += "libocispec"
RDEPENDS:${PN} += "openssl"
RDEPENDS:${PN} += "curl"
RDEPENDS:${PN} += "libsahtrace"
RDEPENDS:${PN} += "gpgme"

EXTRA_OEMAKE += "DEST=${D} \
                 PREFIX=${prefix} \
                 LIBDIR=${libdir} \
                 BINDIR=${bindir} \
                 INCLUDEDIR=${includedir} \
                 "

FILES:${PN}-dev += "${INCLUDEDIR}/rlyeh/*.h"
FILES:${PN} += "/etc/amx/${COMPONENT}/registry-auth.json"
FILES:${PN} += "/etc/amx/${COMPONENT}/policy.json"
FILES:${PN} += "/etc/amx/${COMPONENT}/sigstore.json"
FILES:${PN} += "${LIBDIR}/${COMPONENT}${SOLIBS}"
FILES:${PN}-dev += "${LIBDIR}/${COMPONENT}${SOLIBSDEV}"
