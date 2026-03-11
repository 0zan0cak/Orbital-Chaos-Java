# 🌌 Orbital Chaos - N-Body Gravity Sandbox

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Physics Engine](https://img.shields.io/badge/Physics-Newtonian_Gravity-007396?style=for-the-badge)
![Simulation](https://img.shields.io/badge/Simulation-Particle_System-4CAF50?style=for-the-badge)

A visually stunning, real-time N-Body gravity simulation built entirely from scratch using core Java (Swing/AWT). It simulates Newtonian physics where hundreds of particles interact with a central black hole, featuring dynamic mass, velocity-based heatmaps, and optical illusions for motion blur.

## 🚀 Galactic Showcase

![Simulation Demo](OrbitalChaosGif.gif)

## ✨ Key Features & Physics Mechanics

- **Newtonian Gravity Engine:** Implements the Universal Law of Gravitation mathematically from scratch using custom 2D Vectors. Force is calculated based on distance and applied to particle acceleration.
- **Dynamic Mass & Momentum:** Particles are generated with random sizes, which directly dictate their mass ($F = m \cdot a$). Heavier "asteroids" resist gravitational pulls more than lighter "stardust".
- **Velocity-Based Heatmap:** The system dynamically calculates RGB values based on the magnitude of each particle's velocity vector. Slow particles emit a cold blue/cyan, while high-speed particles shift to a glowing red/orange as they approach the event horizon.
- **Alpha Compositing Trails:** Achieves a smooth, neon motion-blur effect without external libraries by layering a semi-transparent black overlay (Alpha 40) every frame instead of clearing the screen.

## 💻 How to Run

1. Clone the repository and compile the Java files:
   ```bash
   git clone [https://github.com/0zan0cak/Orbital-Chaos-Java.git](https://github.com/0zan0cak/Orbital-Chaos-Java.git)
   javac OrbitalSimulation.java Particle.java Vector2D.java
   ```
