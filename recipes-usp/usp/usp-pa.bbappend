

DEPENDS += "rbus"

FILESEXTRAPATHS_append := "${THISDIR}/files"

SRC_URI += " file://lcm_rbus_datamodel.c "
SRC_URI += " file://vendor.c.patch;patchdir=${WORKDIR}/git/"
SRC_URI += " file://lcm_rbus_datamodel_timingila_no_device.patch"

#copy the source file and apply the patch for rbus integration for usp
do_configure_append() {
	cp ${WORKDIR}/lcm_rbus_datamodel.c ${S}/src/vendor/lcm_rbus_datamodel.c
}

#add dependancy for this file onto rbus build

LDFLAGS += " -lrbus "
CFLAGS += " -isystem${STAGING_INCDIR}/rbus "
