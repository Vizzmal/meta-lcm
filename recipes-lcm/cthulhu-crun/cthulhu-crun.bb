SRC_URI = "git://git@gitlab.consult.red/dave.chapman/rdk-smart-router.git;protocol=ssh;branch=main"
SRCREV = "${AUTOREV}"
S = "${WORKDIR}/git/internal/develop/cthulhu-crun"
inherit pkgconfig

SUMMARY = "Cthulhu-crun module"
LICENSE += ""
LIC_FILES_CHKSUM += ""

COMPONENT = "cthulhu-crun"

DEPENDS += "yajl libamxc libamxm libamxj cthulhu crun"
RDEPENDS_${PN} += "yajl libamxc libamxm libamxj cthulhu crun"

EXTRA_OEMAKE += 'CFLAGS+="-I${STAGING_INCDIR}/crun/libocispec"'
EXTRA_OEMAKE += 'CFLAGS+="-I${STAGING_INCDIR}/crun"'
EXTRA_OEMAKE += 'CFLAGS+="-I${S}/include_priv"'

do_install_append() {
    install -d ${D}${libdir}/cthulhu-crun
    install -m 644 ${S}/output/arm-rdk-linux-gnueabi/cthulhu-crun.so ${D}${libdir}/cthulhu-crun
}
