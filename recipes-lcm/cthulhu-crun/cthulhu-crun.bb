SRC_URI = "git://gitlab.com/prpl-foundation/lcm/modules/cthulhu-crun.git;protocol=https;branch=LCM-668-Cthulhu-Crun-Changes \
          "

SRCREV = "35368066a2e0a987ad227d2c931b30895f7e9f3b"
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

