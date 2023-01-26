# meta-lcm
External yocto layer for Prpl LCM components.  
Runs LCM components: cthulhu, rlyeh and timingila as systemd services.
### Dependencies
This components in this layer depend on various Ambiorix libraries and components. These recipes are available in the meta-amx layer:
* [meta-amx](https://gitlab.com/prpl-foundation/components/ambiorix/meta-amx)
### Usage

Add this layer to an existing RDK-B yocto environment.  

Configure the layer into the build by adding the following into `conf/bblayers.conf`
```
BBLAYERS += "${RDKROOT}/meta-lcm"
```  
List all recipes to verify that the layer is added correctly.
```
$ bitbake -s
```
