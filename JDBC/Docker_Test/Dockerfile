FROM openjdk:8u102-jdk

WORKDIR /app

COPY . /app

# Create output folder
RUN mkdir -p out

# Compile
RUN javac src/main/java/org/example/Main.java -d out

# Run
CMD ["java", "-cp", "out", "org.example.Main"]
