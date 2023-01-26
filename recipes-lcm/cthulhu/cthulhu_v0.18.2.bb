# SPDX-License-Identifier: BSD-2-Clause-Patent
# SPDX-FileCopyrightText: 2020 the cthulhu contributors (see AUTHORS.md)
# This code is subject to the terms of the BSD+Patent license.
# See LICENSE file for more details.

SUMMARY = "Prpl LCM application cthulhu."
DESCRIPTION = "Cthulhu is a container manager that processes images that follow the OCI image spec, and creates containers for different container runtime engines, such as lxc and crun."

SRC_URI = "git://gitlab.com/prpl-foundation/lcm/applications/cthulhu.git;protocol=https;nobranch=1 \
           file://0001-cthulhu-LIBDIR.patch \
           file://0002-cthulhu-cgroup_c_-CorrectionSAH_TRACEZ_ERROR.patch \
           file://0003-cthulhu-extract-layer.patch \
           file://0004-cthulhu-overlayFS.patch"

SRCREV = "v0.18.2"
S = "${WORKDIR}/git"
inherit pkgconfig config-prpl-lcm

LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=a705237d3056b8a8c89eb03485d722ce"

DEPENDS += "libamxc" 
DEPENDS += "libamxp"
DEPENDS += "libamxd"
DEPENDS += "libamxo"
DEPENDS += "libamxm"
DEPENDS += "libamxj"
DEPENDS += "libamxb"
DEPENDS += "libsahtrace"
DEPENDS += "libcthulhu"
DEPENDS += "libarchive"
DEPENDS += "libocispec"
DEPENDS += "libnl"
DEPENDS += "yajl"

COMPONENT = "cthulhu"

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

do_compile() {

  echo "build source code"
  cd ${S}/src
  make
}
