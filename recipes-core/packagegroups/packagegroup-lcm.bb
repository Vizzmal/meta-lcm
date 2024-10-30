DESCRIPTION = "Packagegroups for LCM on RDK-B"

inherit packagegroup

LICENSE= "CLOSED"

PACKAGES = " \
    packagegroup-lcm-common  \
    packagegroup-lcm-images  \
    packagegroup-lcm-bundles \
    packagegroup-lcm-lxc-backend \
    packagegroup-lcm-crun-backend \
    packagegroup-lcm-network-plugins \
"

RDEPENDS_packagegroup-lcm-common = " \
    cthulhu \
    timingila \
    timingila-cthulhu \
    amx-cli \
    mod-ba-cli \
    mod-amxb-rbus \
    mod-sahtrace \
    syslog-ng \
"

RDEPENDS_packagegroup-lcm-images = " \
    rlyeh \
    timingila-rlyeh \
    image-authentication \
"

RDEPENDS_packagegroup-lcm-bundles = " \
    celephais \
    timingila-celephais \
"

RDEPENDS_packagegroup-lcm-lxc-backend = " \
    lxc \
    cthulhu-lxc \
"

RDEPENDS_packagegroup-lcm-crun-backend = " \
    crun \
    cthulhu-crun \
"

RDEPENDS_packagegroup-lcm-network-plugins = " \
    cthulhu-networking \
    cthulhu-dhcpc \
"
