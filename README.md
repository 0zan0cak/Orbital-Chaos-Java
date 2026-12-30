# 🌌 Orbital Chaos — N-Body Gravity Sandbox

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Physics Engine](https://img.shields.io/badge/Physics-Newtonian_Gravity-007396?style=for-the-badge)
![Simulation](https://img.shields.io/badge/Simulation-Particle_System-4CAF50?style=for-the-badge)

A real-time Newtonian gravity particle simulation built from scratch using core Java (Swing/AWT). Hundreds of particles with variable mass orbit and interact with a central gravitational attractor, rendered with velocity-based heatmaps and alpha-composited motion trails.

## 🚀 Simulation Showcase

![Simulation Demo](OrbitalChaosGif.gif)

## ✨ Key Features & Physics Mechanics

- **Newtonian Gravity Engine:** Implements the Universal Law of Gravitation from scratch using custom 2D vector math, integrating distance-dependent gravitational forces into particle acceleration.
- **Dynamic Mass & Momentum:** Particle size determines mass ($F = m \cdot a$), creating realistic inertial differences between heavier bodies and lighter particles.
- **Velocity-Based Heatmap:** Maps each particle's velocity magnitude smoothly to RGB colors—cooler blue/cyan at lower speeds shifting to orange/red near high-velocity periapsis passes.
- **Alpha Compositing Trails:** Creates smooth motion-blur trails without external graphics libraries by layering a semi-transparent dark overlay (`Alpha 40`) each frame instead of hard-clearing the buffer.

## 📂 Project Structure

- `OrbitalSimulation.java`: Real-time simulation loop, gravity integration, and Swing/AWT rendering canvas.
- `Particle.java`: Particle state (position, velocity, acceleration, mass) and velocity-heatmap coloring.
- `Vector2D.java`: Custom 2D vector math utilities.

## 💻 How to Run

1. Clone the repository and compile the Java files:
   ```bash
   git clone https://github.com/0zan0cak/Orbital-Chaos-Java.git
   cd Orbital-Chaos-Java
   javac OrbitalSimulation.java Particle.java Vector2D.java
   ```

2. Launch the simulation:
   ```bash
   java OrbitalSimulation
   ```
