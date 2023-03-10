SRC_URI = "git://gitlab.com/prpl-foundation/lcm/modules/cthulhu-crun.git;protocol=https;branch=master \
           file://0001-LCM-653-cthulhu-crun-annotation-support.patch \
           file://0002-LCM-659-Fix-annotations-invalid-ptr-leak.patch \
           ${@bb.utils.contains('DISTRO_FEATURES', 'lcm-bundle-support', 'file://0003-handle-bundle-provided-flag.patch', '', d)} \
          "

SRCREV = "0c582ebd767e044f889da4fb7f940917ba596418"
S = "${WORKDIR}/git"
inherit pkgconfig

SUMMARY = "Cthulhu-crun module"
LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=2b4b9871fa75f8b15d1c4c7129674b74"

COMPONENT = "cthulhu-crun"

DEPENDS += "yajl libamxc libamxm libamxj cthulhu crun"
RDEPENDS_${PN} += "yajl libamxc libamxm libamxj cthulhu crun"

EXTRA_OEMAKE += 'CFLAGS+="-I${STAGING_INCDIR}/crun/libocispec"'
EXTRA_OEMAKE += 'CFLAGS+="-I${STAGING_INCDIR}/crun"'
EXTRA_OEMAKE += 'CFLAGS+="-I${S}/include_priv"'

do_install_append() {
    install -d ${D}${libdir}/cthulhu-crun
    install -d ${D}/etc/amx/cthulhu-crun
    install -m 644 ${S}/output/arm-rdk-linux-gnueabi/cthulhu-crun.so ${D}${libdir}/cthulhu-crun
    install -m 644 ${S}/config/default.json ${D}/etc/amx/cthulhu-crun
}

