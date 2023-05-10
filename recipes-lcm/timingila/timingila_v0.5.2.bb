# SPDX-License-Identifier: BSD-2-Clause-Patent
# SPDX-FileCopyrightText: 2020 the Timingila contributors (see AUTHORS.md)
# This code is subject to the terms of the BSD+Patent license.
# See LICENSE file for more details.

SUMMARY = "Prpl LCM application Timingila."
DESCRIPTION = "Timingila is the embedded LCM agent that implements the Broadband Forum TR-181 (namely the SoftwareModules) and translates it to the respective underlying technology. Some refer to it as the DSM-core."

LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=6985054d3f2d7dbde00e278406c8cda2"

SRC_URI = "git://gitlab.com/prpl-foundation/lcm/applications/timingila.git;protocol=https;branch=LCM-668-Timingila-Changes \
           file://0001-timingila-LIBDIR.patch \
           ${@bb.utils.contains('DISTRO_FEATURES', 'lcm-bundle-support', 'file://0002-celephais-adapter.patch', '', d)} \
           file://lcm-timingila.service \
          "

SRCREV = "f55c6cc03d2c4c189ce428bc8f5b089d069c0889"
S = "${WORKDIR}/git"
inherit pkgconfig config-prpl-lcm systemd

COMPONENT = "timingila"

DEPENDS += "libamxc"
DEPENDS += "libamxp"
DEPENDS += "libamxd"
DEPENDS += "libamxo"
DEPENDS += "libamxm"
DEPENDS += "libsahtrace"

RDEPENDS_${PN} += "libamxc"
RDEPENDS_${PN} += "libamxp"
RDEPENDS_${PN} += "libamxd"
RDEPENDS_${PN} += "libamxo"
RDEPENDS_${PN} += "libamxm"
RDEPENDS_${PN} += "libsahtrace"
RDEPENDS_${PN} += "mod-dmproxy"

EXTRA_OEMAKE += " CONFIG_SAH_SERVICES_TIMINGILA_INIT_ADAPTERS=y "
EXTRA_OEMAKE += " CONFIG_SAH_SERVICES_TIMINGILA_ADAPTER_PACKAGER=/usr/lib/timingila-rlyeh/timingila-rlyeh.so "
EXTRA_OEMAKE += " CONFIG_SAH_SERVICES_TIMINGILA_ADAPTER_CONTAINER=/usr/lib/timingila-cthulhu/timingila-cthulhu.so "

FILES_${PN} += "/usr/lib/amx/timingila/timingila.so"

do_compile() {
  echo "build source code"
  cd ${S}/src
  make
}

SYSTEMD_AUTO_ENABLE = "${@bb.utils.contains('DISTRO_FEATURES', 'lcm-bundle-support', 'disable', 'enable', d)}"
SYSTEMD_SERVICE_${PN} = "lcm-timingila.service"
FILES_${PN} += "${systemd_unitdir}/system/lcm-timingila.service"

do_install_append () {
    install -D -m 0644 ${WORKDIR}/lcm-timingila.service ${D}${systemd_unitdir}/system/lcm-timingila.service
}
