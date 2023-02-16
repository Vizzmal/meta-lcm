#Adds in a patch to amxb_rbus that makes the rbus method handler pass-through the uspasynchandle as an outparam.

FILESEXTRAPATHS_append := "${THISDIR}/files"
SRC_URI += " file://amxb_rbus_register.c.patch" 
