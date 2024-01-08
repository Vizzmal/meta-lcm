# SPDX-License-Identifier: BSD-2-Clause-Patent
# SPDX-FileCopyrightText: 2020 the cthulhu contributors (see AUTHORS.md)
# This code is subject to the terms of the BSD+Patent license.
# See LICENSE file for more details.

SUMMARY = "Prpl LCM application cthulhu."
DESCRIPTION = "Cthulhu is a container manager that processes images that follow the OCI image spec, and creates containers for different container runtime engines, such as lxc and crun."

SRC_URI = "git://gitlab.com/prpl-foundation/lcm/applications/cthulhu.git;protocol=https;nobranch=1 \
           file://0001-bundle-support-fixes.patch \
           file://0002-bundle-support-updates.patch \
           ${@bb.utils.contains('DISTRO_FEATURES', 'lcm-bundle-support', 'file://0003-enable-bundle-support-odl.patch', '', d)} \
           file://lcm-cthulhu.service \
           "

SRCREV = "v3.5.0"
S = "${WORKDIR}/git"
inherit pkgconfig config-prpl-lcm systemd

LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=6985054d3f2d7dbde00e278406c8cda2"

COMPONENT = "cthulhu"

DEPENDS += "libamxc" 
DEPENDS += "libamxp"
DEPENDS += "libamxd"
DEPENDS += "libamxo"
DEPENDS += "libamxm"
DEPENDS += "libamxj"
DEPENDS += "libamxb"
DEPENDS += "libsahtrace"
DEPENDS += "libcthulhu"
DEPENDS += "liblcm"
DEPENDS += "libarchive"
DEPENDS += "libocispec"
DEPENDS += "libnl"
DEPENDS += "yajl"


RDEPENDS_${PN} += "libamxc"
RDEPENDS_${PN} += "libamxp"
RDEPENDS_${PN} += "libamxd"
RDEPENDS_${PN} += "libamxo"
RDEPENDS_${PN} += "libamxm"
RDEPENDS_${PN} += "libamxj"
RDEPENDS_${PN} += "libamxb"
RDEPENDS_${PN} += "libsahtrace"
RDEPENDS_${PN} += "libcthulhu"
RDEPENDS_${PN} += "libarchive"
RDEPENDS_${PN} += "libocispec"
RDEPENDS_${PN} += "libnl"
RDEPENDS_${PN} += "yajl"

FILES_${PN} += "/usr/lib/amx/cthulhu/cthulhu.so"

do_install_append () {
    install -D -m 0644 ${WORKDIR}/lcm-cthulhu.service ${D}${systemd_unitdir}/system/lcm-cthulhu.service
}

SYSTEMD_AUTO_ENABLE = "enable"
SYSTEMD_SERVICE_${PN} = "lcm-cthulhu.service"
FILES_${PN} += "${systemd_unitdir}/system/lcm-cthulhu.service"

