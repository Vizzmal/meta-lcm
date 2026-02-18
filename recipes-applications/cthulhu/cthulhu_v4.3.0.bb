FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

SUMMARY = "Cthulhu manages the lifecycle of containers"
LICENSE += "SAH & BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=f8eaa5ae328592b1346db42ce2936d90"

inherit pkgconfig config-prpl-lcm systemd

SRC_URI = "git://gitlab.com/prpl-foundation/lcm/applications/cthulhu.git;protocol=https;nobranch=1"
SRC_URI += "${@bb.utils.contains('DISTRO_FEATURES', 'crun-backend', 'file://001-enable-bundle-support-odl.patch', '', d)} \
            file://lcm-cthulhu.service"
SRCREV = "47f04f993e92d14252ab0b9cc6517e369da5680a"
S = "${WORKDIR}/git"

DEPENDS += "libamxc libamxp libamxd libamxo libamxm libamxj libamxb libsahtrace \
            yajl libcthulhu liblcm libarchive libocispec libnl acl"

RDEPENDS:${PN} += "libamxc libamxp libamxd libamxo libamxm libamxj libamxb libsahtrace amxrt \
                   yajl libcthulhu liblcm libarchive libocispec libnl libnl-route \
                   e2fsprogs e2fsprogs-e2fsck e2fsprogs-resize2fs timingila-cthulhu \
                   syslog-ng acl"

SYSTEMD_SERVICE_${PN} = "lcm-cthulhu.service"
SYSTEMD_AUTO_ENABLE_${PN} = "enable"

do_install_append () {
    install -D -m 0644 ${WORKDIR}/lcm-cthulhu.service ${D}${systemd_unitdir}/system/lcm-cthulhu.service
}

FILES:${PN} += "${systemd_unitdir}/system/lcm-cthulhu.service"
FILES:${PN} += "/etc/amx/cthulhu/*.odl"
FILES:${PN} += "/etc/amx/cthulhu/defaults.d/*.odl"
FILES:${PN} += "/usr/lib/amx/cthulhu/cthulhu.so"
FILES:${PN} += "/etc/amx/cthulhu/syslog-ng-lcm.conf"
FILES:${PN} += "/usr/bin/cthulhu"
