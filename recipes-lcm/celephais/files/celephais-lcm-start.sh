sh -c 'echo 1 > /sys/fs/cgroup/memory/memory.use_hierarchy'
sh -c 'echo 1 > /sys/fs/cgroup/cpuset/cgroup.clone_children'

cthulhu -A -u ubus:/var/run/ubus.sock -B libamxb_ubus.so.0.0.0 -D
sleep 2
celephais -A -u ubus:/var/run/ubus.sock -B libamxb_ubus.so.0.0.0 -D
sleep 2
timingila -A -u ubus:/var/run/ubus.sock -B libamxb_ubus.so.0.0.0 -D
sleep 2
