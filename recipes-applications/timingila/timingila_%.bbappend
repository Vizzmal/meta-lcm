FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

SRC_URI += "file://001-timingila-device-softwaremodules.patch"
SRC_URI += "file://lcm-timingila.service"

SYSTEMD_SERVICE_${PN} = "lcm-timingila.service"
FILES_${PN} += "${systemd_unitdir}/system/lcm-timingila.service"

do_install_append () {
    install -D -m 0644 ${WORKDIR}/lcm-timingila.service ${D}${systemd_unitdir}/system/lcm-timingila.service
}