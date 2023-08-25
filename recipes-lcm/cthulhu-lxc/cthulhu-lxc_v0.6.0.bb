# SPDX-License-Identifier: BSD-2-Clause-Patent
# SPDX-FileCopyrightText: 2020 the cthulhu-lxc contributors (see AUTHORS.md)
# This code is subject to the terms of the BSD+Patent license.
# See LICENSE file for more details.

SRC_URI = "git://gitlab.com/prpl-foundation/lcm/modules/cthulhu-lxc.git;protocol=https;nobranch=1 \
           file://Revert_LCMFT-162_Add_HostObjects.patch \
           " 

SRCREV = "v0.6.0"
S = "${WORKDIR}/git"
inherit pkgconfig config-prpl-lcm

SUMMARY = "Cthulhu-lxc mod"
LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=6985054d3f2d7dbde00e278406c8cda2"

COMPONENT = "cthulhu-lxc"

DEPENDS += "libamxc"
DEPENDS += "libamxm"
DEPENDS += "libamxj"
DEPENDS += "libamxp"
DEPENDS += "libamxd"
DEPENDS += "libamxo"
DEPENDS += "libsahtrace"
DEPENDS += "lxc"
DEPENDS += "libcthulhu"
DEPENDS += "yajl"

RDEPENDS_${PN} += "libamxc"
RDEPENDS_${PN} += "libamxm"
RDEPENDS_${PN} += "libamxj"
RDEPENDS_${PN} += "libamxp"
RDEPENDS_${PN} += "libamxd"
RDEPENDS_${PN} += "libamxo"
RDEPENDS_${PN} += "libsahtrace"
RDEPENDS_${PN} += "lxc"
RDEPENDS_${PN} += "libcthulhu"
RDEPENDS_${PN} += "yajl"

FILES_${PN} += "/usr/lib/cthulhu-lxc/cthulhu-lxc.so"
