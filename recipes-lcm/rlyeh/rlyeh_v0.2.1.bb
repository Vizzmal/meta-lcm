# SPDX-License-Identifier: BSD-2-Clause-Patent
# SPDX-FileCopyrightText: 2020 the rlyeh contributors (see CONTRIBUTING.md)
# This code is subject to the terms of the BSD+Patent license.
# See LICENSE file for more details.

SUMMARY = "Prpl LCM application rlyeh."
DESCRIPTION = "R'lyeh is the local repository which is used to store the manifests and blobs after they have been downloaded from the LCM Repository."

LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=6985054d3f2d7dbde00e278406c8cda2"


SRC_URI = "git://gitlab.com/prpl-foundation/lcm/applications/rlyeh.git;protocol=https;nobranch=1 \
           file://0001-rlyeh-LIBDIR.patch \
           file://lcm-rlyeh.service \
           file://Rlyeh_odl.patch \
             "

SRCREV = "v0.2.1"
S = "${WORKDIR}/git"
inherit pkgconfig config-prpl-lcm systemd

COMPONENT = "rlyeh"

DEPENDS += "libamxc"
DEPENDS += "libamxp"
DEPENDS += "libamxd"
DEPENDS += "libamxo"
DEPENDS += "libamxm"
DEPENDS += "libsahtrace"
DEPENDS += "librlyeh"

RDEPENDS_${PN} += "libamxc"
RDEPENDS_${PN} += "libamxp"
RDEPENDS_${PN} += "libamxd"
RDEPENDS_${PN} += "libamxo"
RDEPENDS_${PN} += "libamxm"
RDEPENDS_${PN} += "libsahtrace"
RDEPENDS_${PN} += "librlyeh"

FILES_${PN} += "/usr/lib/amx/rlyeh/rlyeh.so"

do_compile() {

  echo "build source code"
  cd ${S}/src
  make
}

SYSTEMD_AUTO_ENABLE = "enable"
SYSTEMD_SERVICE_${PN} = "lcm-rlyeh.service"
FILES_${PN} += "${systemd_unitdir}/system/lcm-rlyeh.service"

do_install_append () {
    install -D -m 0644 ${WORKDIR}/lcm-rlyeh.service ${D}${systemd_unitdir}/system/lcm-rlyeh.service
}
