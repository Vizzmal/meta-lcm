SUMMARY = "Support library for Celephais packager"
DESCRIPTION = "Contains functions, defines, variables etc. used by the OCI bundle packager Celephais"

LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM = "file://LICENSE;md5=2b4b9871fa75f8b15d1c4c7129674b74"

SRC_URI = "git://gitlab.com/prpl-foundation/lcm/libraries/libcelephais.git;protocol=https;branch=master"
SRCREV = "f856de25d536295217673abc9b986c9e5b2d55bc"
S = "${WORKDIR}/git"
inherit pkgconfig config-prpl-lcm

COMPONENT = "libcelephais"

DEPENDS += "libamxc"
DEPENDS += "libamxj"
DEPENDS += "libsahtrace"
DEPENDS += "curl"
DEPENDS += "openssl"
DEPENDS += "yajl"
DEPENDS += "gpgme"

RDEPENDS_${PN} += "libamxc"
RDEPENDS_${PN}+= "libamxj"
RDEPENDS_${PN} += "libsahtrace"
RDEPENDS_${PN} += "curl"
RDEPENDS_${PN} += "openssl"
RDEPENDS_${PN} += "yajl"
RDEPENDS_${PN} += "gpgme"

do_compile() {

  cd ${S}/src
  make

}

FILES_${PN} += "/usr/lib/libcelephais.so" 
