# spring-data-rest-enums-errors-sample

To reproduce the error perform a GET request on 
`http://localhost:8080/sampleEntities/search/findBySampleEnumIn?enums=VALUE1&enums=VALUE2`

It works if performing a GET request on
`http://localhost:8080/sampleEntities/search/findBySampleEnumIn?enums=VALUE1,VALUE2`

Or providing a single value as filter
`http://localhost:8080/sampleEntities/search/findBySampleEnumIn?enums=VALUE1`