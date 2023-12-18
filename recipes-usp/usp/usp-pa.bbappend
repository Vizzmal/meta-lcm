

DEPENDS += "rbus"

FILESEXTRAPATHS_append := "${THISDIR}/files"

SRC_URI += " file://lcm_rbus_datamodel.c \
             file://vendor.c.patch;patchdir=${WORKDIR}/git/ \
             file://lcm_rbus_datamodel_timingila_no_device.patch;patchdir=${WORKDIR}/ \
             file://lcm_rbus_datamodel_register.patch;patchdir=${WORKDIR}/ \
             file://lcm_crash_fix.patch;patchdir=${WORKDIR}/"

#copy the source file and apply the patch for rbus integration for usp
do_configure_append() {        
	cp ${WORKDIR}/lcm_rbus_datamodel.c ${S}/src/vendor/lcm_rbus_datamodel.c
}

#add dependancy for this file onto rbus build

LDFLAGS += " -lrbus "
CFLAGS += " -isystem${STAGING_INCDIR}/rbus "
