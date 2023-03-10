#!/bin/bash
AMX_CTHULHU_DEFINITION_ODL=/etc/amx/cthulhu/cthulhu_definition.odl
AMX_CTHULHU_DEFAULT_ODL=/etc/amx/cthulhu/cthulhu_defaults.odl
CTHULHU_ODL=/etc/config/cthulhu/odl/cthulhu.odl

echo "configuring cthulhu"

echo "changing defaults"
if [ -f "$AMX_CTHULHU_DEFINITION_ODL" ]; then
    sed -i 's#UseBundles = false#UseBundles = true#g' $AMX_CTHULHU_DEFINITION_ODL
fi

if [ -f "$AMX_CTHULHU_DEFAULT_ODL" ]; then
    sed -i 's#cthulhu-lxc#cthulhu-crun#g' $AMX_CTHULHU_DEFAULT_ODL
fi

if [ -f "$CTHULHU_ODL" ]; then
    echo "existing cthulhu config found"
    sed -i "s#'UseBundles' = false#'UseBundles' = true#g" $CTHULHU_ODL
    sed -i 's#cthulhu-lxc#cthulhu-crun#g' $CTHULHU_ODL
fi

echo done
