

SRC_URI = "git://gitlab.com/prpl-foundation/lcm/applications/rlyeh.git;protocol=https;nobranch=1"
SRCREV = "d800d41d2f3e780179942dfc867979facc91b16a"

S = "${WORKDIR}/git"

inherit pkgconfig config-ambiorix systemd

SUMMARY = "Rlyeh is the local LCM repository"
LICENSE += "SAH & BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=6985054d3f2d7dbde00e278406c8cda2"

COMPONENT = "rlyeh"



export CONFIG_SAH_SERVICES_RLYEH
export CONFIG_SAH_SERVICES_RLYEH_LCM_STORAGE_LOCATION
export CONFIG_SAH_SERVICES_RLYEH_ORDER

CONFIG_SAH_SERVICES_RLYEH ??= "y"
CONFIG_SAH_SERVICES_RLYEH_LCM_STORAGE_LOCATION ??= "/usr/share"
CONFIG_SAH_SERVICES_RLYEH_ORDER ??= "90"

SAH_CONFIG += " \
                CONFIG_SAH_SERVICES_RLYEH \
                CONFIG_SAH_SERVICES_RLYEH_LCM_STORAGE_LOCATION \
                CONFIG_SAH_SERVICES_RLYEH_ORDER \
                "

DEPENDS += "libamxc"
DEPENDS += "libamxp"
DEPENDS += "libamxd"
DEPENDS += "libamxo"
DEPENDS += "libamxm"
DEPENDS += "libsahtrace"
DEPENDS += "librlyeh"

RDEPENDS:${PN} += "libamxc"
RDEPENDS:${PN} += "libamxp"
RDEPENDS:${PN} += "libamxd"
RDEPENDS:${PN} += "libamxo"
RDEPENDS:${PN} += "libamxm"
RDEPENDS:${PN} += "libsahtrace"
RDEPENDS:${PN} += "librlyeh"

inherit update-rc.d
INITSCRIPT_NAME = "${COMPONENT}"

INITSCRIPT_PARAMS = "start ${CONFIG_SAH_SERVICES_RLYEH_ORDER} 2 3 4 5 . stop ${CONFIG_SAH_SERVICES_RLYEH_ORDER} 0 1 6 ."

EXTRA_OEMAKE += "DEST=${D} \
                 PREFIX=${prefix} \
                 LIBDIR=${libdir} \
                 BINDIR=${bindir} \
                 INCLUDEDIR=${includedir} \
                 "

FILES:${PN} += "/etc/amx/${COMPONENT}/*.odl"
FILES:${PN} += "${LIBDIR}/amx/${COMPONENT}/${COMPONENT}.so"
FILES:${PN} += "/etc/amx/${COMPONENT}/default-policy.json"
FILES:${PN} += "/usr/bin/${COMPONENT}"
FILES:${PN} += "${INITDIR}/${COMPONENT}"
FILES:${PN} += "${LIBDIR}/debuginfo/D$(CONFIG_SAH_SERVICES_RLYEH_ORDER)${COMPONENT}"
