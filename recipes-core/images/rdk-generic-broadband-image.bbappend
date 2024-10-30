IMAGE_INSTALL_append = " \
    packagegroup-lcm-common \
    ${@bb.utils.contains('DISTRO_FEATURES', 'lcm-images', 'packagegroup-lcm-images', '', d)} \
    ${@bb.utils.contains('DISTRO_FEATURES', 'lcm-bundles', 'packagegroup-lcm-bundles', '', d)} \
    ${@bb.utils.contains('DISTRO_FEATURES', 'lxc-backend', 'packagegroup-lcm-lxc-backend', '', d)} \
    ${@bb.utils.contains('DISTRO_FEATURES', 'crun-backend', 'packagegroup-lcm-crun-backend', '', d)} \
    ${@bb.utils.contains('DISTRO_FEATURES', 'network-plugins', 'packagegroup-lcm-network-plugins', '', d)} \
"
