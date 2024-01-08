SUMMARY = "Prpl LCM application Celephais"
DESCRIPTION = "Celephais is a repository application for OCI bundles for use with the Prpl LCM"

LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=2b4b9871fa75f8b15d1c4c7129674b74"

SRC_URI = "git://gitlab.com/prpl-foundation/lcm/applications/celephais.git;protocol=https;branch=master \
           file://celephais-setup.sh \
           file://celephais-lcm-start.sh \
           file://lcm-celephais.service \
          "
SRCREV = "f8a040b1ad6311d75761a437675c5b048512faf6"
S = "${WORKDIR}/git"

inherit pkgconfig cmake

COMPONENT = "celephais"

DEPENDS += "libamxc"
DEPENDS += "libamxp"
DEPENDS += "libamxd"
DEPENDS += "libamxo"
DEPENDS += "libamxm"
DEPENDS += "libsahtrace"
DEPENDS += "libcelephais"
DEPENDS += "libarchive"

RDEPENDS_${PN} += "libamxc"
RDEPENDS_${PN} += "libamxp"
RDEPENDS_${PN} += "libamxd"
RDEPENDS_${PN} += "libamxo"
RDEPENDS_${PN} += "libamxm"
RDEPENDS_${PN} += "libsahtrace"
RDEPENDS_${PN} += "libcelephais"
RDEPENDS_${PN} += "libarchive"
RDEPENDS_${PN} += "amxrt"
RDEPENDS_${PN} += "bash"

OECMAKE_C_FLAGS += "-I${STAGING_INCDIR}/celephais"

do_install_append () {
     install -d -m 0755 ${D}/usr/bin	
     ln -sfr ${D}/usr/bin/amxrt ${D}/usr/bin/celephais

     install -D -m 0644 ${WORKDIR}/lcm-celephais.service ${D}${systemd_unitdir}/system/lcm-celephais.service

     install -D -m 0777 ${WORKDIR}/celephais-setup.sh ${D}/home/root/celephais-setup.sh
     install -D -m 0777 ${WORKDIR}/celephais-lcm-start.sh ${D}/home/root/celephais-lcm-start.sh 
}

# package allocation goes very awry here. Redo manually
FILES_${PN} = ""
FILES_${PN} += "/etc/amx/celephais/*.odl"
FILES_${PN} += "/etc/amx/celephais/celephais${SOLIBS}"
FILES_${PN} += "/usr/lib/x86_64-linux-gnu/celephais${SOLIBS}"
FILES_${PN} += "/usr/bin/celephais"
FILES_${PN} += "/home/root/celephais-setup.sh"
FILES_${PN} += "/home/root/celephais-lcm-start.sh"

FILES_${PN}-dev = ""
FILES_${PN}-dev += "/usr/lib/x86_64-linux-gnu/celephais.so"

# we need the symlink in the base package since this is an ambiorix app. Insane skip needed
INSANE_SKIP_${PN} += "dev-so"
FILES_${PN} += "/etc/amx/celephais/celephais.so"


SYSTEMD_AUTO_ENABLE = "enable"
SYSTEMD_SERVICE_${PN} = "lcm-celephais.service"
FILES_${PN} += "${systemd_unitdir}/system/lcm-celephais.service"
