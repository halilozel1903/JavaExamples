# Java Examples

[![CI](https://github.com/halilozel1903/JavaExamples/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/JavaExamples/actions/workflows/ci.yml)

Ten programs that show Java from classes and constructors to pattern matching and virtual threads. Each one has its own `main` method and runs on its own.

| Topic | Example | What it shows |
| --- | --- | --- |
| Basics | [EnumExample](src/main/java/basic/EnumExample.java) | Enums with fields, methods and abstract methods |
| Object-oriented | [ConstructorExample](src/main/java/oop/ConstructorExample.java) | Constructors that check their arguments |
| | [RectangleExample](src/main/java/oop/RectangleExample.java) | Encapsulation with getters and setters |
| | [PhoneExample](src/main/java/oop/PhoneExample.java) | A class next to a record |
| | [InheritanceExample](src/main/java/oop/InheritanceExample.java) | Inheritance, abstract classes, interfaces and polymorphism |
| Collections | [CollectionsExample](src/main/java/collections/CollectionsExample.java) | Lists, sets, maps and streams |
| Modern Java | [ModernJavaFeatures](src/main/java/modern/ModernJavaFeatures.java) | Lambdas, streams, `Optional` and method references |
| | [PatternMatchingExample](src/main/java/modern/PatternMatchingExample.java) | Sealed types, record patterns, sequenced collections and virtual threads |
| Advanced | [ExceptionHandlingExample](src/main/java/advanced/ExceptionHandlingExample.java) | Custom exceptions, try-with-resources and causes |
| | [FileIOExample](src/main/java/advanced/FileIOExample.java) | Reading and writing files and folders with NIO.2 |

The [legacy](legacy) folder has the first versions from 2017, with comments in Turkish.

<img src="docs/screenshots/output.png" width="580" alt="Terminal with the output of ./run-examples.sh modern.PatternMatchingExample">

## Run

You need JDK 21 or newer and Maven.

```sh
./run-examples.sh                     # all examples
./run-examples.sh oop.PhoneExample    # one example
mvn test                              # runs every example and checks some results
```

## License

MIT, see [LICENSE](LICENSE).
