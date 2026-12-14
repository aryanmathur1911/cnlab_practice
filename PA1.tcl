set ns [new Simulator]
set nf [open PA1.nam w]
set tr [open PA1.tr w]

$ns trace-all $tr
$ns namtrace-all $nf

proc finish {} {
    global ns nf tr
    $ns flush-trace
    close $nf
    close $tr

    exec nam PA1.nam &
    exit 0
}

set n0 [$ns node]
set n1 [$ns node]
set n2 [$ns node]

$ns duplex-link $n0 $n1 200Mb 10ms DropTail
$ns duplex-link $n1 $n2 1Mb 1000ms DropTail
$ns queue-limit $n0 $n1 10

set udp0 [new Agent/UDP]
$ns attach-agent $n0 $udp0

set cbr0 [new Application/Traffic/CBR]
$cbr0 set packetSize_ 500
$cbr0 set interval_ 0.005
$cbr0 attach-agent $udp0

set null0 [new Agent/Null]
$ns attach-agent $n2 $null0
$ns connect $udp0 $null0

$ns at 0.1 "$cbr0 start"
$ns at 1.0 "finish"

$ns run
