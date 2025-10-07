@datatable
Feature: DataTable Feature

  @datatable1
  Scenario: To verify data table for single col mutiple rows
    When I enter the data for single col mutiple rows
      | Name   |
      | Tapas  |
      | Binod  |
      | Saran  |
      | Achuta |

  @datatable2
  Scenario: To verify data table for single col mutiple rows using direct list
    When I enter the data for single col mutiple rows using direct list
      | Name    |
      | Tapas   |
      | Binod   |
      | Abhijit |
      | Prinshu |

  @datatable3
  Scenario: To verify data table for single row and mutiple cols
    When I enter the data for single row mutiple cols
      | Name  | Age | Email           | ID     |
      | Tapas |  35 | tapfg@gmail.com | 450339 |

  @datatable4
  Scenario: To verify data table for multiple rows and mutiple cols
    When I enter the data for multiple rows and mutiple cols
      | Name   | Age | Email            | ID     |
      | Tapas  |  35 | tapfg@gmail.com  | 450339 |
      | Manoj  |  36 | manoj@gmail.com  | 450339 |
      | Smarak |  38 | smarak@gmail.com | 450367 |
