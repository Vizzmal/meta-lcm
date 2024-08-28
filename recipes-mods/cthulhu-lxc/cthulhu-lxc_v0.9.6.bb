

SRC_URI = "git://gitlab.com/prpl-foundation/lcm/modules/cthulhu-lxc.git;protocol=https;nobranch=1"
SRCREV = "80d03c0e172b3421c240a9fbf9458ced1edfed10"

S = "${WORKDIR}/git"

inherit pkgconfig config-ambiorix

SUMMARY = "The module Cthulhu-LXC provides LXC support as a backend to Cthluhu"
LICENSE += "SAH & BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=cd9db409406fd4c7234d852479547016"

COMPONENT = "cthulhu-lxc"



export CONFIG_SAH_LIB_CTHULHU-LXC
export CONFIG_SAH_LIB_CTHULHU-LXC_PRPL_OS_RPATH

CONFIG_SAH_LIB_CTHULHU-LXC ??= "y"
CONFIG_SAH_LIB_CTHULHU-LXC_PRPL_OS_RPATH ??= "n"

SAH_CONFIG += " \
                CONFIG_SAH_LIB_CTHULHU-LXC \
                CONFIG_SAH_LIB_CTHULHU-LXC_PRPL_OS_RPATH \
                "

DEPENDS += "libamxc"
DEPENDS += "libamxm"
DEPENDS += "libamxj"
DEPENDS += "libamxp"
DEPENDS += "libamxd"
DEPENDS += "libamxo"
DEPENDS += "libsahtrace"
DEPENDS += "libcthulhu"
DEPENDS += "liblcm"
DEPENDS += "yajl"
DEPENDS += "lxc"

RDEPENDS:${PN} += "libamxc"
RDEPENDS:${PN} += "libamxm"
RDEPENDS:${PN} += "libamxj"
RDEPENDS:${PN} += "libamxp"
RDEPENDS:${PN} += "libamxd"
RDEPENDS:${PN} += "libamxo"
RDEPENDS:${PN} += "libsahtrace"
RDEPENDS:${PN} += "libcthulhu"
RDEPENDS:${PN} += "liblcm"
RDEPENDS:${PN} += "yajl"
RDEPENDS:${PN} += "lxc"

EXTRA_OEMAKE += "DEST=${D} \
                 PREFIX=${prefix} \
                 LIBDIR=${libdir} \
                 BINDIR=${bindir} \
                 INCLUDEDIR=${includedir} \
                 "

FILES:${PN} += "${LIBDIR}/${COMPONENT}/${COMPONENT}.so"
FILES:${PN} += "/etc/amx/${COMPONENT}/default.conf"
FILES:${PN} += "/etc/amx/${COMPONENT}/common.seccomp"
