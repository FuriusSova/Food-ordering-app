# Food ordering and promotional offers

This project combines a modelling language for product offers with two Java 17 Micronaut services. The [project report](Report.pdf) provides context for the design.

## Explore the project

| Directory | What to look for |
| --- | --- |
| [language](language/) | Eclipse modelling tools and the [Ecore definition](language/uk.ac.york.cs.eng2.offers/model/offers.ecore) for offers, conditions and actions |
| [model](model/) | Example model resources |
| [Product management](microservices/product-management/) | Product controller, persistence and tests |
| [Order management](microservices/order-management/) | Customer and order controllers and tests |
| [End-to-end tests](microservices/end2end-tests/) | Order placement scenarios that exercise both services |

The offers model supports rules such as a minimum order price paired with a percentage discount, or a date condition paired with a free product.

## Build and test

Use JDK 17, Docker with Compose and Gradle. The wrapper scripts are present but the wrapper JARs are missing. Use a local Gradle installation matching each module's `gradle/wrapper/gradle-wrapper.properties` or restore the wrappers first.

```sh
cd microservices
gradle -p product-management test
gradle -p order-management test
```

For integration work, inspect [the end-to-end Compose file](microservices/end2end-tests/compose.yml). It defines both application containers, two MariaDB databases and Kafka.

**Before using [run-tests.sh](microservices/run-tests.sh)**, reconcile the Compose paths. The script starts Compose from `microservices/`, where `compose.yml` contains only a placeholder. It also calls `docker compose down -v`, which removes the selected project's volumes. Use disposable test data.
