DESCRIPTION = "A fast and low-memory footprint OCI Container Runtime fully written in C."
LICENSE = "LGPLv2.1 & GPLv2"
LIC_FILES_CHKSUM = "file://COPYING;md5=b234ee4d69f5fce4486a80fdaf4a4263 \
                    file://COPYING.libcrun;md5=4fbd65380cdd255951079008b364516c"

SRC_URI = "git://github.com/containers/crun.git;protocol=http;nobranch=1"
SRC_URI_append += " file://0001-Add-libcrun-get-version.patch"

SRCREV = "1.6"
SRCREV_FORMAT = "crun-lxc:%H"

S = "${WORKDIR}/git"

COMPONENT = "crun"

inherit pkgconfig autotools-brokensep

EXTRA_OECONF += "--enable-shared"

DEPENDS += "yajl libcap libseccomp systemd"
RDEPENDS_${PN} += "yajl libcap libseccomp systemd"

do_configure() {
    ./autogen.sh
    oe_runconf
}

do_install_append() {
    install -d ${D}/usr/include/crun/libocispec

    install -D ${S}/config.h ${D}/usr/include/crun/
    install -D ${S}/src/libcrun/container.h ${D}/usr/include/crun/
    install -D ${S}/src/libcrun/error.h ${D}/usr/include/crun/
    install -D ${S}/src/libcrun/status.h ${D}/usr/include/crun/

    install -D ${S}/libocispec/src/json_common.h ${D}/usr/include/crun/libocispec/
    install -D ${S}/libocispec/src/runtime_spec_schema_config*.h ${D}/usr/include/crun/libocispec/
    install -D ${S}/libocispec/src/runtime_spec_schema_def*.h ${D}/usr/include/crun/libocispec/
}
