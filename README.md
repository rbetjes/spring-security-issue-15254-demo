A sample application that demonstrates the issue "Endpoint returns a 500, instead of 403 status code when the user does not have required permission"
See: https://github.com/spring-projects/spring-security/issues/15254

Note: the minimalistic setup results in what should be an error 401 instead of the original 403,
but the issue stays the same. 

The issue can be resolved by uncommenting the ExceptionHandler lines in the SecurityConfig inner class in the DemoApplication class.
However, shouldn't spring boot do this automatically? 
AuthenticationCredentialsNotFoundException and AuthorizationDeniedException should return 401 instead of 500.