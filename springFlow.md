# Spring Flow

* **package** must not be in plural, must be in singular  
Eg:
```txt
src/main/java/com/example/demo/
├── users/
│   ├── UserController.java
│   ├── UserService.java
│   ├── UserRepository.java
│   └── User.java
├── orders/
│   ├── OrderController.java
│   ├── OrderService.java
│   ├── OrderRepository.java
│   └── Order.java
└── shared/
    ├── exception/
    └── config/
```

* **class and interface names are singular**
* API need to be as **plural**
---

1) API Version

* Path versioning

```
api/v1/user
```

* Request Parameter versioning
```
api/v1/user?version=1
```

* Header versioning
```
api/user

Header:
X-API-VERSION:1
```

* Media Type versioning **(We are using this)**

```
api/v1/user

Accept: application/vnd.myapp+json;v=1.0

vnd - vendor or client
myapp - application name or company name
v -version
json - formate of data
```

2) Script Run while Application up
3) Docker compose    
4) CORS
5) Gloable Exception
6) Validation --> DTO, Pathvariable and RequestParam
7) JPA Auditing
8) Spring Security JWT
9) CSRF Token
10) Need to do only Login for INDIA
11) Need to do Muliple Authenticaterprovider OTP,SecrityKey  
12) Dynamic Authetication and Authorization
13) POSTMAN Script for All API's
14) DB Script is Added
15)  caffiene Cacheable (in SecurityController) and in Role
16) Reddis and  Cacheable --> Pending
17) Logback based on env
18) Actuator
Pic:  
![Multiple OAuth](./authenticationflow.png)


### Maven Parent overrides

Due to Maven's design, elements are inherited from the parent POM to the project POM.
While most of the inheritance is fine, it also inherits unwanted elements like `<license>` and `<developers>` from the
parent.
To prevent this, the project POM contains empty overrides for these elements.
If you manually switch to a different parent and actually want the inheritance, you need to remove those overrides.

