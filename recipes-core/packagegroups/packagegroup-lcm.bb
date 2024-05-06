# SPDX-License-Identifier: BSD-2-Clause-Patent
# SPDX-FileCopyrightText: 2024 the prplMesh contributors (see AUTHORS.md)
# This code is subject to the terms of the BSD+Patent license.
# See LICENSE file for more details.

DESCRIPTION = "LCM Packages needed to be installed"

LICENSE = "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM = "file://${FILE_DIRNAME}/${PN}/LICENSE;md5=6985054d3f2d7dbde00e278406c8cda2"

PR = "r0"

inherit packagegroup

RDEPENDS_${PN} = "\
    amxrt \
    cthulhu \
    ${@bb.utils.contains('DISTRO_FEATURES', 'lcm-bundle-support', '', 'cthulhu-lxc', d)} \
    libcthulhu \
    liblcm \
    ${@bb.utils.contains('DISTRO_FEATURES', 'lcm-bundle-support', 'libcelephais', 'librlyeh', d)} \
    ${@bb.utils.contains('DISTRO_FEATURES', 'lcm-bundle-support', 'celephais', 'rlyeh', d)} \
    timingila \
    timingila-cthulhu \
    ${@bb.utils.contains('DISTRO_FEATURES', 'lcm-bundle-support', 'timingila-celephais', 'timingila-rlyeh', d)} \
    mod-amxb-rbus \
    mod-sahtrace \
    mod-dmproxy \
    rbus \
"
