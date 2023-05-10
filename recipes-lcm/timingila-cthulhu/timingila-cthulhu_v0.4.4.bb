# SPDX-License-Identifier: BSD-2-Clause-Patent
# SPDX-FileCopyrightText: 2020 the cthulhu contributors (see CONTRIBUTORS.md)
# This code is subject to the terms of the BSD+Patent license.
# See LICENSE file for more details.

SUMMARY = "Prpl LCM module timingila-cthulhu. Ubus Backend"
DESCRIPTION = "timingila-cthulhu is the back end for Cthulhu which is the container manager that processes images that follow the OCI image spec, and creates containers for different container runtime engines, such as lxc and crun."

LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=6985054d3f2d7dbde00e278406c8cda2"

SRC_URI = "git://gitlab.com/prpl-foundation/lcm/modules/timingila-cthulhu;protocol=https;nobranch=1 \
           file://0001-timingila-cthulhu-LIBDIR.patch"

SRCREV = "v0.4.4"
S = "${WORKDIR}/git"
inherit pkgconfig config-prpl-lcm

COMPONENT = "timingila-cthulhu"

DEPENDS += "libamxc"
DEPENDS += "libamxt"
DEPENDS += "libamxm"
DEPENDS += "libamxp"
DEPENDS += "libamxd"
DEPENDS += "libamxb"
DEPENDS += "libamxo"
DEPENDS += "libamxa"
DEPENDS += "amx-cli"
DEPENDS += "libsahtrace"
DEPENDS += "libcthulhu"
DEPENDS += "timingila"

RDEPENDS_${PN} += "libamxc"
RDEPENDS_${PN} += "libamxt"
RDEPENDS_${PN} += "libamxm"
RDEPENDS_${PN} += "libamxp"
RDEPENDS_${PN} += "libamxd"
RDEPENDS_${PN} += "libamxb"
RDEPENDS_${PN} += "libamxo"
RDEPENDS_${PN} += "libamxa"
RDEPENDS_${PN} += "amx-cli"
RDEPENDS_${PN} += "libsahtrace"
RDEPENDS_${PN} += "libcthulhu"
RDEPENDS_${PN} += "timingila"

FILES_${PN} += "/usr/lib/timingila-cthulhu/timingila-cthulhu.so"

do_compile() {
  echo "build source code"
  cd ${S}/src
  make
}
