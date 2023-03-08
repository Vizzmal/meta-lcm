sh -c 'echo 1 > /sys/fs/cgroup/memory/memory.use_hierarchy'
sh -c 'echo 1 > /sys/fs/cgroup/cpuset/cgroup.clone_children'

cthulhu -D
sleep 2
celephais -D
sleep 2
timingila -D
sleep 2
