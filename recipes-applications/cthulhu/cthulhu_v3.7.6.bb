

SRC_URI = "git://gitlab.com/prpl-foundation/lcm/applications/cthulhu.git;protocol=https;nobranch=1"
SRCREV = "07f2ff9284fd164f01b01646f763c8b5092638c5"

S = "${WORKDIR}/git"

inherit pkgconfig config-ambiorix systemd

SUMMARY = "Cthulhu manages the lifecycle of containers"
LICENSE += "SAH & BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=cd9db409406fd4c7234d852479547016"

COMPONENT = "cthulhu"



export CONFIG_SAH_SERVICES_CTHULHU
export CONFIG_SAH_SERVICES_CTHULHU_INIT_START
export CONFIG_SAH_SERVICES_CTHULHU_INIT_STOP

CONFIG_SAH_SERVICES_CTHULHU ??= "y"
CONFIG_SAH_SERVICES_CTHULHU_INIT_START ??= "99"
CONFIG_SAH_SERVICES_CTHULHU_INIT_STOP ??= "60"

SAH_CONFIG += " \
                CONFIG_SAH_SERVICES_CTHULHU \
                CONFIG_SAH_SERVICES_CTHULHU_INIT_START \
                CONFIG_SAH_SERVICES_CTHULHU_INIT_STOP \
                "

DEPENDS += "libamxc"
DEPENDS += "libamxp"
DEPENDS += "libamxd"
DEPENDS += "libamxo"
DEPENDS += "libamxm"
DEPENDS += "libamxj"
DEPENDS += "libamxb"
DEPENDS += "libsahtrace"
DEPENDS += "yajl"
DEPENDS += "libcthulhu"
DEPENDS += "liblcm"
DEPENDS += "libarchive"
DEPENDS += "libocispec"
DEPENDS += "libnl"

RDEPENDS:${PN} += "libamxc"
RDEPENDS:${PN} += "libamxp"
RDEPENDS:${PN} += "libamxd"
RDEPENDS:${PN} += "libamxo"
RDEPENDS:${PN} += "libamxm"
RDEPENDS:${PN} += "libamxj"
RDEPENDS:${PN} += "libamxb"
RDEPENDS:${PN} += "libsahtrace"
RDEPENDS:${PN} += "yajl"
RDEPENDS:${PN} += "libcthulhu"
RDEPENDS:${PN} += "liblcm"
RDEPENDS:${PN} += "libarchive"
RDEPENDS:${PN} += "libocispec"
RDEPENDS:${PN} += "libnl"
RDEPENDS:${PN} += "libnl-route"
RDEPENDS:${PN} += "e2fsprogs"
RDEPENDS:${PN} += "e2fsprogs-e2fsck"
RDEPENDS:${PN} += "e2fsprogs-resize2fs"

inherit update-rc.d
INITSCRIPT_NAME = "${COMPONENT}"

INITSCRIPT_PARAMS = "start ${CONFIG_SAH_SERVICES_CTHULHU_INIT_START} 2 3 4 5 . stop ${CONFIG_SAH_SERVICES_CTHULHU_INIT_STOP} 0 1 6 ."

EXTRA_OEMAKE += "DEST=${D} \
                 PREFIX=${prefix} \
                 LIBDIR=${libdir} \
                 BINDIR=${bindir} \
                 INCLUDEDIR=${includedir} \
                 "

FILES:${PN} += "/etc/amx/${COMPONENT}/*.odl"
FILES:${PN} += "/etc/amx/${COMPONENT}/defaults.d/*.odl"
FILES:${PN} += "${LIBDIR}/amx/${COMPONENT}/${COMPONENT}.so"
FILES:${PN} += "/etc/amx/${COMPONENT}/syslog-ng-lcm.conf"
FILES:${PN} += "/usr/bin/${COMPONENT}"
FILES:${PN} += "${INITDIR}/${COMPONENT}"
FILES:${PN} += "${LIBDIR}/debuginfo/D$(CONFIG_SAH_SERVICES_CTHULHU_INIT_START)${COMPONENT}"
