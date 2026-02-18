FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"
SUMMARY = "The module Cthulhu-LXC provides LXC support as a backend to Cthluhu"
LICENSE += "SAH & BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=f8eaa5ae328592b1346db42ce2936d90"

inherit pkgconfig config-prpl-lcm

SRC_URI = "git://gitlab.com/prpl-foundation/lcm/modules/cthulhu-lxc.git;protocol=https;nobranch=1 \
           file://001-cthulhu-lxc-unset-seccomp.patch \
           file://002-keep-linux-capabilities.patch"
SRCREV = "a7cefa770abb0d482ce582269204b376f8d473fb"
S = "${WORKDIR}/git"

DEPENDS += "libamxc libamxm libamxj libamxp libamxd libamxo libsahtrace libcthulhu \
            liblcm yajl lxc"

RDEPENDS:${PN} += "libamxc libamxm libamxj libamxp libamxd libamxo libsahtrace libcthulhu \
                   liblcm yajl lxc"

FILES:${PN} += "${libdir}/cthulhu-lxc/cthulhu-lxc.so"
FILES:${PN} += "/etc/amx/cthulhu-lxc/default.conf"
FILES:${PN} += "/etc/amx/cthulhu-lxc/common.seccomp"
