

SRC_URI = "git://gitlab.com/prpl-foundation/lcm/modules/timingila-rlyeh.git;protocol=https;nobranch=1"
SRCREV = "ce426a673acdbc122d2a6668968e1cbdd8d28eb2"

S = "${WORKDIR}/git"

inherit pkgconfig config-ambiorix

SUMMARY = "The module timingila-rlyeh provides rlyeh support as a packager backend to timingila"
LICENSE += "SAH & BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=6985054d3f2d7dbde00e278406c8cda2"

COMPONENT = "timingila-rlyeh"



export CONFIG_SAH_LIB_TIMINGILA-RLYEH

CONFIG_SAH_LIB_TIMINGILA-RLYEH ??= "y"

SAH_CONFIG += " \
                CONFIG_SAH_LIB_TIMINGILA-RLYEH \
                "

DEPENDS += "libamxc"
DEPENDS += "libamxm"
DEPENDS += "libamxp"
DEPENDS += "libamxd"
DEPENDS += "libamxo"
DEPENDS += "libamxb"
DEPENDS += "libsahtrace"
DEPENDS += "timingila"
DEPENDS += "librlyeh"

RDEPENDS:${PN} += "libamxc"
RDEPENDS:${PN} += "libamxm"
RDEPENDS:${PN} += "libamxp"
RDEPENDS:${PN} += "libamxd"
RDEPENDS:${PN} += "libamxo"
RDEPENDS:${PN} += "libamxb"
RDEPENDS:${PN} += "libsahtrace"
RDEPENDS:${PN} += "rlyeh"
RDEPENDS:${PN} += "timingila"

EXTRA_OEMAKE += "DEST=${D} \
                 PREFIX=${prefix} \
                 LIBDIR=${libdir} \
                 BINDIR=${bindir} \
                 INCLUDEDIR=${includedir} \
                 "

FILES:${PN} += "${LIBDIR}/${COMPONENT}/${COMPONENT}.so"
