DESCRIPTION = "UUID library"
LICENSE = "LGPL-2.1+"
LIC_FILES_CHKSUM = "file://COPYING;md5=fbc093901857fcd118f065f900982c24"
 
SRC_URI = "https://sourceforge.net/projects/libuuid/files/libuuid-1.0.3.tar.gz"
 
SRC_URI[md5sum] = "d44d866d06286c08ba0846aba1086d68"
SRC_URI[sha256sum] = "46af3275291091009ad7f1b899de3d0cea0252737550e7919d17237997db5644"
 
 
S = "${WORKDIR}/libuuid-1.0.3"
 
inherit autotools
 
FILES_${PN} += "${libdir}/libuuid.so"

do_install_append() {
    # Rename libuuid to libuuid.so for compatibility
    mv ${D}${libdir}/libuuid.so.1 ${D}${libdir}/libuuid.so
}

