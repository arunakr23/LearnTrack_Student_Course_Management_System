# Design Notes

## Use of ArrayList
ArrayList was used instead of regular arrays because the data size can change during runtime. The number of students, courses, and enrollments are not known in advance, and ArrayList makes it easier to add or remove items without worrying about fixed sizes.

## Use of Static Members
Static members were used in the IdGenerator class to generate unique IDs for students, courses, and enrollments. Static methods ensure that ID generation remains consistent across the entire application without creating multiple objects.

## Use of Inheritance
Inheritance was used by creating a Person base class that contains common fields such as id, first name, last name, and email. The Student class extends Person, which avoids code duplication and improves maintainability.