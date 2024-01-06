# SPDX-License-Identifier: BSD-2-Clause-Patent
# SPDX-FileCopyrightText: 2020 the libcthulhu contributors (see AUTHORS.md)
# This code is subject to the terms of the BSD+Patent license.
# See LICENSE file for more details.

SUMMARY = "Library needed to support Prpl LCM"
DESCRIPTION = "The LCM library is mainly used to manage the worker thread."

LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM = "file://LICENSE;md5=6985054d3f2d7dbde00e278406c8cda2"

SRC_URI = "git://gitlab.com/prpl-foundation/lcm/libraries/liblcm.git;protocol=https;nobranch=1 \
           "

SRCREV = "v0.1.6"
S = "${WORKDIR}/git"
inherit pkgconfig config-prpl-lcm

COMPONENT = "liblcm"

DEPENDS += "libamxc"
DEPENDS += "libamxp"
DEPENDS += "libamxd"
DEPENDS += "libamxo"
DEPENDS += "libsahtrace"

RDEPENDS_${PN} += "libamxc"
RDEPENDS_${PN} += "libamxp"
RDEPENDS_${PN} += "libamxp"
RDEPENDS_${PN} += "libamxd"
RDEPENDS_${PN} += "libamxo"
RDEPENDS_${PN} += "libsahtrace"
