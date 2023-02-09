# meta-lcm
External yocto layer for Prpl LCM components.  
Runs LCM components: cthulhu, rlyeh and timingila as systemd services.
### Dependencies
The components in this layer depend on various Ambiorix libraries and components. These recipes are available in the meta-amx layer:
* [meta-amx](https://gitlab.com/prpl-foundation/components/ambiorix/meta-amx)

The usp-pa recipe introduces a dependency on rbus for usp-pa and requires a minimum rbus version of 22q3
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
