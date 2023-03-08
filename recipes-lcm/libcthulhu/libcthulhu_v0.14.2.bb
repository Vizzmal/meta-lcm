# SPDX-License-Identifier: BSD-2-Clause-Patent
# SPDX-FileCopyrightText: 2020 the libcthulhu contributors (see AUTHORS.md)
# This code is subject to the terms of the BSD+Patent license.
# See LICENSE file for more details.

SUMMARY = "Library needed to support Prpl LCM cthulhu."
DESCRIPTION = "The Cthulu library contains helper functions and variables that should be used to share information between the Cthulhu application and its modules."

LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM = "file://LICENSE;md5=a705237d3056b8a8c89eb03485d722ce"

SRC_URI = "git://gitlab.com/prpl-foundation/lcm/libraries/libcthulhu.git;protocol=https;nobranch=1 \
           file://0001-cthulhu-LIBDIR.patch \
           file://0002-LCM-653-libcthulhu-annotation-support.patch \
           ${@bb.utils.contains('DISTRO_FEATURES', 'lcm-bundle-support', 'file://0003-LCM-627-libcthulhu-bundle-support.patch', '', d)} \
           ${@bb.utils.contains('DISTRO_FEATURES', 'lcm-bundle-support', 'file://0004-LCM-651-add-bundle_provided-flag-to-cthulu-config.patch', '', d)} \
          "

SRCREV = "v0.14.2"
S = "${WORKDIR}/git"
inherit pkgconfig config-prpl-lcm

COMPONENT = "libcthulhu"

DEPENDS += "libamxc"

RDEPENDS_${PN} += "libamxc"

do_compile() {

  echo "build source code"
  cd ${S}/src
  make
}
