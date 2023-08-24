# SPDX-License-Identifier: BSD-2-Clause-Patent
# SPDX-FileCopyrightText: 2020 the librlyeh contributors (see AUTHORS.md)
# This code is subject to the terms of the BSD+Patent license.
# See LICENSE file for more details.

SUMMARY = "Library needed to support Prpl LCM rlyeh."
DESCRIPTION = "This Rlyeh library contains functions and variables used by the Rlyeh application to pull OCI image specifications"

LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM = "file://LICENSE;md5=6985054d3f2d7dbde00e278406c8cda2"

SRC_URI = "git://gitlab.com/prpl-foundation/lcm/libraries/librlyeh.git;protocol=https;nobranch=1 \ 
           "

SRCREV = "v0.4.26"
S = "${WORKDIR}/git"
inherit pkgconfig config-prpl-lcm

COMPONENT = "librlyeh"

DEPENDS += "libamxc"
DEPENDS += "libamxj"
DEPENDS += "yajl"
DEPENDS += "libocispec"
DEPENDS += "openssl"
DEPENDS += "curl"
DEPENDS += "libsahtrace"
DEPENDS += "gpgme"

RDEPENDS_${PN} += "libamxc"
RDEPENDS_${PN} += "libamxj"
RDEPENDS_${PN} += "yajl"
RDEPENDS_${PN} += "libocispec"
RDEPENDS_${PN} += "openssl"
RDEPENDS_${PN} += "curl"
RDEPENDS_${PN} += "libsahtrace"
RDEPENDS_${PN} += "gpgme"

FILES_${PN} += "/usr/lib/librlyeh.so"

do_compile() {

  echo "build source code"
  cd ${S}/src
  make
}
