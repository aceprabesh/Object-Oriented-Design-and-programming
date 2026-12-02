# Object Oriented Design and Programming - Workshops

Workshop exercises for the Object Oriented Design and Programming module.

## Structure

```
src/week1/   Week 1 exercises (Qsn1.java - Qsn12.java)
```

## Running

This is an Eclipse project (`.project` / `.classpath` included), so it can be
imported directly via **File > Import > Existing Projects into Workspace**.

To run from the command line instead:

```bash
cd src
javac week1/*.java module-info.java -d ../bin
java --module-path ../bin -m WORKSHOP/week1.Qsn1
```

Replace `Qsn1` with the class you want to run (`Qsn2`, `Qsn3`, ... `Qsn12`).
