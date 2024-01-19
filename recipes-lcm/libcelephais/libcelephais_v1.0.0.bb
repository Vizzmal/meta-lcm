SUMMARY = "Support library for Celephais packager"
DESCRIPTION = "Contains functions, defines, variables etc. used by the OCI bundle packager Celephais"

LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM = "file://LICENSE;md5=2b4b9871fa75f8b15d1c4c7129674b74"

SRC_URI = "git://gitlab.com/prpl-foundation/lcm/libraries/libcelephais.git;protocol=https;nobranch=1 \
          "

SO_VERSION="1.0.0"
SRCREV = "v${SO_VERSION}"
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

do_install() {
    # I hate this but for whatever reason the install call does not properly retrieve the version so I'm overriding it.
    # Try removing this in the future and see if the issue is still present, we shouldn't have to do this in the first place.
    oe_runmake install VERSION=${SO_VERSION}
}


FILES_${PN} += "/usr/lib/libcelephais.so" 
