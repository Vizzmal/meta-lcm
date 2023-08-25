# SPDX-License-Identifier: BSD-2-Clause-Patent
# SPDX-FileCopyrightText: 2020 the cthulhu contributors (see AUTHORS.md)
# This code is subject to the terms of the BSD+Patent license.
# See LICENSE file for more details.

SUMMARY = "Prpl LCM module timingila-rlyeh."
DESCRIPTION = "timingila-rlyeh is a helper module for rlyeh."

LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=6985054d3f2d7dbde00e278406c8cda2"

SRC_URI = "git://gitlab.com/prpl-foundation/lcm/modules/timingila-rlyeh.git;protocol=https;nobranch=1 \
           file://0001-timingila-rlyeh-LIBDIR.patch"

SRCREV = "v0.1.4"
S = "${WORKDIR}/git"
inherit pkgconfig config-prpl-lcm

COMPONENT = "timingila-rlyeh"

DEPENDS += "libamxc"
DEPENDS += "libamxm"
DEPENDS += "libamxp"
DEPENDS += "libamxd"
DEPENDS += "libamxb"
DEPENDS += "libsahtrace"
DEPENDS += "librlyeh"
DEPENDS += "timingila"

RDEPENDS_${PN} += "libamxc"
RDEPENDS_${PN} += "libamxm"
RDEPENDS_${PN} += "libamxp"
RDEPENDS_${PN} += "libamxd"
RDEPENDS_${PN} += "libamxb"
RDEPENDS_${PN} += "libsahtrace"
RDEPENDS_${PN} += "librlyeh"
RDEPENDS_${PN} += "timingila"

FILES_${PN} += "/usr/lib/timingila-rlyeh/timingila-rlyeh.so"

do_compile() {
  echo "build source code"
  cd ${S}/src
  make
}
