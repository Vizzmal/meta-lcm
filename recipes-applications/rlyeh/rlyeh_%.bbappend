FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

SRC_URI += "file://lcm-rlyeh.service"

SYSTEMD_SERVICE_${PN} = "lcm-rlyeh.service"
FILES_${PN} += "${systemd_unitdir}/system/lcm-rlyeh.service"

do_install_append () {
    install -D -m 0644 ${WORKDIR}/lcm-rlyeh.service ${D}${systemd_unitdir}/system/lcm-rlyeh.service
}
