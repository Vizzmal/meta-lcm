

SRC_URI = "git://gitlab.com/prpl-foundation/lcm/applications/timingila.git;protocol=https;nobranch=1"
SRCREV = "1bcc5970f9cb3039e5e0fca34e9dd1153f724a01"

S = "${WORKDIR}/git"

inherit pkgconfig config-ambiorix systemd

SUMMARY = "High level LCM component"
LICENSE += "BSD-2-Clause-Patent & SAH"
LIC_FILES_CHKSUM += "file://LICENSE;md5=cd9db409406fd4c7234d852479547016"

COMPONENT = "timingila"



export CONFIG_SAH_SERVICES_TIMINGILA
export CONFIG_SAH_SERVICES_TIMINGILA_INIT_START
export CONFIG_SAH_SERVICES_TIMINGILA_INIT_STOP
export CONFIG_SAH_SERVICES_TIMINGILA_INIT_ADAPTERS
export CONFIG_SAH_SERVICES_TIMINGILA_ADAPTER_PACKAGER
export CONFIG_SAH_SERVICES_TIMINGILA_ADAPTER_CONTAINER

CONFIG_SAH_SERVICES_TIMINGILA ??= "y"
CONFIG_SAH_SERVICES_TIMINGILA_INIT_START ??= "91"
CONFIG_SAH_SERVICES_TIMINGILA_INIT_STOP ??= "80"
CONFIG_SAH_SERVICES_TIMINGILA_INIT_ADAPTERS ??= "y"
CONFIG_SAH_SERVICES_TIMINGILA_ADAPTER_PACKAGER ??= "/usr/lib/timingila-rlyeh/timingila-rlyeh.so"
CONFIG_SAH_SERVICES_TIMINGILA_ADAPTER_CONTAINER ??= "/usr/lib/timingila-cthulhu/timingila-cthulhu.so"

SAH_CONFIG += " \
                CONFIG_SAH_SERVICES_TIMINGILA \
                CONFIG_SAH_SERVICES_TIMINGILA_INIT_START \
                CONFIG_SAH_SERVICES_TIMINGILA_INIT_STOP \
                CONFIG_SAH_SERVICES_TIMINGILA_INIT_ADAPTERS \
                CONFIG_SAH_SERVICES_TIMINGILA_ADAPTER_PACKAGER \
                CONFIG_SAH_SERVICES_TIMINGILA_ADAPTER_CONTAINER \
                "

DEPENDS += "libsahtrace"
DEPENDS += "libamxc"
DEPENDS += "libamxp"
DEPENDS += "libamxd"
DEPENDS += "libamxo"
DEPENDS += "libamxm"
DEPENDS += "util-linux"

RDEPENDS:${PN} += "libsahtrace"
RDEPENDS:${PN} += "libamxc"
RDEPENDS:${PN} += "libamxp"
RDEPENDS:${PN} += "libamxd"
RDEPENDS:${PN} += "libamxm"
RDEPENDS:${PN} += "libamxo"
RDEPENDS:${PN} += "mod-dmproxy"
RDEPENDS:${PN} += "util-linux"

inherit update-rc.d
INITSCRIPT_NAME = "${COMPONENT}"

INITSCRIPT_PARAMS = "start ${CONFIG_SAH_SERVICES_TIMINGILA_INIT_START} 2 3 4 5 . stop ${CONFIG_SAH_SERVICES_TIMINGILA_INIT_STOP} 0 1 6 ."

EXTRA_OEMAKE += "DEST=${D} \
                 PREFIX=${prefix} \
                 LIBDIR=${libdir} \
                 BINDIR=${bindir} \
                 INCLUDEDIR=${includedir} \
                 "

FILES:${PN} += "/etc/amx/${COMPONENT}/${COMPONENT}.odl"
FILES:${PN} += "/etc/amx/${COMPONENT}/${COMPONENT}_defaults.odl"
FILES:${PN} += "/etc/amx/${COMPONENT}/${COMPONENT}_definition.odl"
FILES:${PN} += "/etc/amx/${COMPONENT}/softwaremodules_defaults.odl"
FILES:${PN} += "/etc/amx/${COMPONENT}/softwaremodules_definition.odl"
FILES:${PN} += "/etc/amx/tr181-device/extensions/01_device-softwaremodules_mapping.odl"
FILES:${PN} += "${LIBDIR}/amx/${COMPONENT}/${COMPONENT}.so"
FILES:${PN}-dev += "${INCLUDEDIR}/timingila/*.h"
FILES:${PN} += "/usr/bin/${COMPONENT}"
FILES:${PN} += "${INITDIR}/${COMPONENT}"
FILES:${PN} += "${LIBDIR}/debuginfo/D$(CONFIG_SAH_SERVICES_TIMINGILA_INIT_START)${COMPONENT}"
