# SPDX-License-Identifier: BSD-2-Clause-Patent
# SPDX-FileCopyrightText: 2020 the libcthulhu contributors (see AUTHORS.md)
# This code is subject to the terms of the BSD+Patent license.
# See LICENSE file for more details.

SUMMARY = "Library needed to support Prpl LCM cthulhu."
DESCRIPTION = "The Cthulu library contains helper functions and variables that should be used to share information between the Cthulhu application and its modules."

LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM = "file://LICENSE;md5=6985054d3f2d7dbde00e278406c8cda2"

SRC_URI = "git://gitlab.com/prpl-foundation/lcm/libraries/libcthulhu.git;protocol=https;nobranch=1 \
           "

SRCREV = "v0.25.1"
S = "${WORKDIR}/git"
inherit pkgconfig config-prpl-lcm

COMPONENT = "libcthulhu"

DEPENDS += "libamxc"
DEPENDS += "libamxj"
DEPENDS += "libsahtrace"
DEPENDS += "libocispec"

RDEPENDS_${PN} += "libamxc"
RDEPENDS_${PN} += "libamxj"
RDEPENDS_${PN} += "libsahtrace"

do_compile() {

  echo "build source code"
  cd ${S}/src
  make
}
