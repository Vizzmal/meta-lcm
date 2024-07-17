FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

SRC_URI += "file://001-cthulu-definition-event-filters.patch"
SRC_URI += "file://002-cthulhu-config.patch"
SRC_URI += "file://lcm-cthulhu.service"

SYSTEMD_SERVICE_${PN} = "lcm-cthulhu.service"
FILES_${PN} += "${systemd_unitdir}/system/lcm-cthulhu.service"

do_install_append () {
    install -D -m 0644 ${WORKDIR}/lcm-cthulhu.service ${D}${systemd_unitdir}/system/lcm-cthulhu.service
}