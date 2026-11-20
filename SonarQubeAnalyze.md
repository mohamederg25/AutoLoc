# Analyse SonarQube

# Impact Faible
* Explicitly import the specific classes needed. [java:S2208]
* Use multiple calls to "append" instead of string concatenation. [java:S3024]
* Rename this generic name to match the regular expression '^[A-Z][0-9]?$'. [java:S119]
* Remove the 'ApiResponses' wrapper from this annotation group [java:S1710]
* Remove this 'public' modifier. [java:S5786]
* Move this file to a named package. [java:S1220]

# Impact Moyen
* Add a private constructor to hide the implicit public one. [java:S1118]
* Replace this use of System.out by a logger. [java:S106]
* Define a constant instead of duplicating this literal "/{id}" 3 times. [java:S1192]
* There are 2 top-level types in this file; move all but one of them to other files. [java:S1996]
* Remove this field injection and use constructor injection instead. [java:S6813]

# Impact Important
* Add at least one assertion to this test case. [java:S2699]
* Replace this persistent entity with a simple POJO or DTO object. [java:S4684]
