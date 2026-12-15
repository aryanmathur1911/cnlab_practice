import matplotlib.pyplot as plt

def read_trace(filename):
    times = []
    cwnd = []

    with open(filename, 'r') as f:
        for line in f:
            values = line.split()
            if len(values) >= 7 and values[5] == "cwnd_":
                times.append(float(values[0]))
                cwnd.append(float(values[6]))

    return times, cwnd

t1, c1 = read_trace("file1.tr")
t2, c2 = read_trace("file2.tr")

print("TCP0 data points:", len(t1))
print("TCP2 data points:", len(t2))

plt.figure(figsize=(10, 6))
plt.plot(t1, c1, color='red', label='TCP0')
plt.plot(t2, c2, color='blue', label='TCP2')

plt.xlabel("Time (seconds)")
plt.ylabel("Congestion Window (packets)")
plt.title("TCP Congestion Window vs Time")
plt.legend()
plt.grid(True)
plt.xlim(0, 16)
plt.tight_layout()
plt.show()
