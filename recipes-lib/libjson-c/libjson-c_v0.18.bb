SUMMARY = "JSON-C is a library aimed at easily constructing and parsing JSON objects in C"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://COPYING;md5=de54b60fbbc35123ba193fea8ee216f2"

inherit cmake

SRC_URI = "git://github.com/json-c/json-c.git;protocol=https;nobranch=1"
SRCREV = "41a55cfcedb54d9c1874f2f0eb07b504091d7e37"
S = "${WORKDIR}/git"

EXTRA_OECMAKE += " -DDISABLE_EXTRA_LIBS=TRUE "

FILES:${PN} += "${libdir}/libjson-c${SOLIBS}"
