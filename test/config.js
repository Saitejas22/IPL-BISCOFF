const noOfDay = 32;

const testSuites = [
  {
  "day": 1,
  "dayWiseTestcase": [
    {
      "fileName": [
        "DayOneTest.java"
      ],
      "testcases": [
        {
          "name": "testCricketerParameterizedConstructor_Day1",
          "value": "Verify that the Cricketer parameterized constructor correctly initializes all Cricketer fields with the supplied values."
        },
        {
          "name": "testCricketerSettersAndGetters_Day1",
          "value": "Verify that the Cricketer setters correctly assign values and the corresponding getters return the assigned values."
        },
        {
          "name": "testUserParameterizedConstructorAndSetters_Day1",
          "value": "Verify that the User parameterized constructor initializes the fields correctly and the setters and getters work as expected."
        }
      ]
    }
  ]
},
{
  "day": 2,
  "dayWiseTestcase": [
    {
      "fileName": [
        "DayTwoTest.java"
      ],
      "testcases": [
        {
          "name": "testMatchParameterizedConstructor_Day2",
          "value": "Verify that the Match parameterized constructor correctly initializes all Match fields with the supplied values."
        },
        {
          "name": "testMatchSettersAndGetters_Day2",
          "value": "Verify that the Match setters correctly assign values and the corresponding getters return the assigned values."
        },
        {
          "name": "testTeamParameterizedConstructor_Day2",
          "value": "Verify that the Team parameterized constructor correctly initializes all Team fields with the supplied values."
        },
        {
          "name": "testTeamSettersAndGetters_Day2",
          "value": "Verify that the Team setters correctly assign values and the corresponding getters return the assigned values."
        }
      ]
    }
  ]
},
{
  "day": 3,
  "dayWiseTestcase": [
    {
      "fileName": [
        "DayThreeTest.java"
      ],
      "testcases": [
        {
          "name": "testGetDatabaseConnection_Day3",
          "value": "Verify that the database connection method successfully establishes and returns a valid database connection."
        }
      ]
    }
  ]
},
{
  "day": 4,
  "dayWiseTestcase": [
    {
      "fileName": [
        "DayFourTest.java"
      ],
      "testcases": [
        {
          "name": "testAddAndGetAllTeamsFromArrayList_Day4",
          "value": "Verify that teams can be added to the ArrayList and that all added teams can be retrieved successfully."
        },
        {
          "name": "testGetAllTeamsSortedByName_Day4",
          "value": "Verify that all teams are sorted and returned in ascending order based on team name."
        },
        {
          "name": "testGetAllCricketersSortedByExperience_Day4",
          "value": "Verify that all cricketers are sorted and returned according to their experience."
        }
      ]
    }
  ]
},
{
  "day": 5,
  "dayWiseTestcase": [
    {
      "fileName": [
        "DayFiveTest.java"
      ],
      "testcases": [
        {
          "name": "testCricketerComparableByExperience_Day5",
          "value": "Verify that Cricketer implements Comparable and compares cricketers correctly based on experience."
        },
        {
          "name": "testTeamComparableByName_Day5",
          "value": "Verify that Team implements Comparable and compares teams correctly based on team name."
        },
        {
          "name": "testGetAllCricketersSortedByExperience_Day5",
          "value": "Verify that the service returns all cricketers sorted correctly using their Comparable implementation based on experience."
        }
      ]
    }
  ]
},
{
  "day": 6,
  "dayWiseTestcase": [
    {
      "fileName": [
        "DaySixTest.java"
      ],
      "testcases": [
        {
          "name": "testGetAllCricketersFromJdbcService_Day6",
          "value": "Verify that the JDBC service successfully retrieves all cricketer records from the database."
        },
        {
          "name": "testAddCricketerThroughJdbcService_Day6",
          "value": "Verify that a new cricketer can be successfully inserted into the database through the JDBC service."
        },
        {
          "name": "testGetAllCricketersSortedByExperience_Day6",
          "value": "Verify that the JDBC service returns all cricketers sorted correctly based on experience."
        }
      ]
    }
  ]
},
{
  "day": 7,
  "dayWiseTestcase": [
    {
      "fileName": [
        "DaySevenTest.java"
      ],
      "testcases": [
        {
          "name": "testGetAllTeamsFromJdbcService_Day7",
          "value": "Verify that the JDBC service successfully retrieves all team records from the database."
        },
        {
          "name": "testAddTeamThroughJdbcService_Day7",
          "value": "Verify that a new team can be successfully inserted into the database through the JDBC service."
        },
        {
          "name": "testGetAllTeamsSortedByName_Day7",
          "value": "Verify that the JDBC service returns all teams sorted correctly in ascending order based on team name."
        }
      ]
    }
  ]
},
{
  "day": 8,
  "dayWiseTestcase": [
    {
      "fileName": [
        "DayEightTest.java"
      ],
      "testcases": [
        {
          "name": "testGetAllMatchesFromJdbcService_Day8",
          "value": "Verify that the JDBC service successfully retrieves all match records from the database."
        },
        {
          "name": "testAddMatchThroughJdbcService_Day8",
          "value": "Verify that a new match can be successfully inserted into the database through the JDBC service."
        },
        {
          "name": "testGetMatchByIdThroughJdbcService_Day8",
          "value": "Verify that the JDBC service successfully retrieves the correct match using the specified match ID."
        }
      ]
    }
  ]
},
{
  "day": 9,
  "dayWiseTestcase": [
    {
      "fileName": [
        "DayNineTest.java"
      ],
      "testcases": [
        {
          "name": "testIplApplicationSpringBootConfiguration_Day9",
          "value": "Verify that the IplApplication class is correctly configured as a Spring Boot application and can be loaded successfully."
        }
      ]
    }
  ]
},
{
  "day": 10,
  "dayWiseTestcase": [
    {
      "fileName": [
        "DayTenTest.java"
      ],
      "testcases": [
        {
          "name": "testCricketerControllerRestControllerAnnotation_Day10",
          "value": "Verify that the CricketerController class is correctly annotated as a REST controller."
        },
        {
          "name": "testMatchControllerRestControllerAnnotation_Day10",
          "value": "Verify that the MatchController class is correctly annotated as a REST controller."
        },
        {
          "name": "testCricketerEntityComparableByExperience_Day10",
          "value": "Verify that the Cricketer entity implements Comparable and compares cricketers correctly based on experience."
        },
        {
          "name": "testMatchAndUserParameterizedConstructors_Day10",
          "value": "Verify that the Match and User parameterized constructors correctly initialize their respective fields with the supplied values."
        }
      ]
    }
  ]
},
{
  "day": 11,
  "dayWiseTestcase": [
    {
      "fileName": [
        "DayElevenTest.java"
      ],
      "testcases": [
        {
          "name": "testTeamControllerRestControllerAnnotation_Day11",
          "value": "Verify that the TeamController class is correctly annotated with @RestController."
        },
        {
          "name": "testEntityClassesHaveEntityAnnotation_Day11",
          "value": "Verify that the required entity classes are correctly annotated with @Entity."
        },
        {
          "name": "testTeamComparableByTeamName_Day11",
          "value": "Verify that the Team class implements Comparable and compares teams correctly based on team name."
        },
        {
          "name": "testCricketerComparableByExperience_Day11",
          "value": "Verify that the Cricketer class implements Comparable and compares cricketers correctly based on experience."
        }
      ]
    }
  ]
},
  {
    "day": 12,
    "dayWiseTestcase": [
      {
        "fileName": [
          "DayTwelveTest.java"
        ],
        "testcases": [
			{
			  "name": "testAddTeamToArrayList_Day12",
			  "value": "Test adding a team to ArrayList via /team/toArrayList endpoint (mockMvc)- Day12"
			},
			{
			  "name": "testGetAllTeamsSortedByNameFromArrayList_Day12",
			  "value": "Test fetching all teams sorted by name from ArrayList via /team/fromArrayList/sorted endpoint -Day12"
			},
			{
			  "name": "testGetAllTeam_Day12",
			  "value": "Test fetching all teams from ArrayList via /team/fromArrayList endpoint - Day12"
			}
        ]
      }
    ]
  },
  {
    "day": 13,
    "dayWiseTestcase": [
      {
        "fileName": [
          "DayThirteenTest.java"
        ],
        "testcases": [
				 {
			  "name": "testAddTeamController_Day13",
			  "value": "Add a team via /team endpoint and verify repository - Day13"
			},
			{
			  "name": "testUpdateTeamController_Day13",
			  "value": "Update a team via /team/{id} endpoint and verify name Day13"
			},
			{
			  "name": "testDeleteTeamController_Day13",
			  "value": "Delete a team via /team/{id} endpoint - Day13"
			},
			{
			  "name": "testGetAllTeam_Day13",
			  "value": "Fetch all teams from service - Day13"
			},
			{
			  "name": "testGetTeamById_Day13",
			  "value": "Fetch team by ID from service - Day13"
			}
        ]
      }
    ]
  },
  {
    "day": 14,
    "dayWiseTestcase": [
      {
        "fileName": [
          "DayFourteenTest.java"
        ],
        "testcases": [
		{
		  "name": "testGetAllCricketer_Day14",
		  "value": "Fetch all cricketers from service - Day14"
		},
		{
		  "name": "testGetCricketersByTeam_Day14",
		  "value": "Fetch cricketers of a specific team - Day14"
		},
		{
		  "name": "testGetAllCricketersSortedByExperience_Day14",
		  "value": "Fetch cricketers sorted by experience - Day14"
		},
		{
		  "name": "testUpdateCricketerController_Day14",
		  "value": "Update a cricketer via /cricketer/{id} - Day14"
		},
		{
		  "name": "testDeleteCricketerController_Day14",
		  "value": "Delete a cricketer via /cricketer/{id} - Day14"
		}
        ]
      }
    ]
  },
  {
    "day": 15,
    "dayWiseTestcase": [
      {
        "fileName": [
          "DayFifteenTest.java"
        ],
        "testcases": [
			{
			  "name": "testGetAllMatchesController_Day15",
			  "value": "Fetch all matches via /match endpoint - Day15"
			},
			{
			  "name": "testGetAllMatchesByStatusController_Day15",
			  "value": "Fetch matches by status via /match/status/{status}- Day15"
			},
			{
			  "name": "testUpdateMatch_Day15",
			  "value": "Update a match and verify status - Day15"
			},
			{
			  "name": "testDeleteMatch_Day15",
			  "value": "Delete a match and verify removal - Day15"
			}
        ]
      }
    ]
  },
  {
    "day": 16,
    "dayWiseTestcase": [
      {
        "fileName": [
          "DaySixteenTest.java"
        ],
        "testcases": [
          {
			 "name": "testTeamAlreadyExistsException_Day16",
			 "value": "Test that adding a duplicate team via JPA service throws TeamAlreadyExistsException - Day16"
			},
			{
			  "name": "testTeamDoesNotExistException_Day16",
			  "value": "Test that fetching a non-existent team by ID throws TeamDoesNotExistException - Day16"
			},
			{
			  "name": "testNoMatchesFoundExceptionException_Day16",
			  "value": "Test that fetching matches by status with no matches throws NoMatchesFoundException - Day16"
			}
        ]
      }
    ]
  },
  {
    "day": 17,
    "dayWiseTestcase": [
      {
        "fileName": [
          "DaySeventeenTest.java"
        ],
        "testcases": [
			  {
			  "name": "testGetAllVotesController_Day17",
			  "value": "Test fetching all votes via /vote endpoint returns correct number of votes - Day17"
			},
			{
			  "name": "testCreateVoteController_Day17",
			  "value": "Test creating a vote via /vote endpoint successfully stores the vote - Day17"
			},
			{
			  "name": "testGetVotesCountByAllCategory_Day17",
			  "value": "Test fetching vote counts by category via /vote/count endpoint returns correct counts - Day17"
			}
        ]
      }
    ]
  },
  {
    "day": 18,
    "dayWiseTestcase": [
      {
        "fileName": [
          "DayEighteenTest.java"
        ],
        "testcases": [
          {
		  "name": "testGetAllBookings_Day18",
		  "value": "Test fetching all ticket bookings via /ticket endpoint returns correct bookings - Day18"
		},
		{
		  "name": "testCreateBooking_Day18",
		  "value": "Test creating a ticket booking via /ticket endpoint successfully stores the booking- Day18"
		},
		{
		  "name": "testCancelBooking_Day18",
		  "value": "Test cancelling a ticket booking via /ticket/{id} endpoint successfully deletes the booking - Day18"
		},
		{
		  "name": "testGetBookingsByUserEmail_Day18",
		  "value": "Test fetching bookings by user email via /ticket/user/{email} endpoint returns correct bookings - Day18"
		}
        ]
      }
    ]
  },
  {
    "day": 19,
    "dayWiseTestcase": [
      {
        "fileName": [
          "DayNineteenTest.java"
        ],
        "testcases": [
			{
			  "name": "testGenerateToken_Day19",
			  "value": "Test JWT token generation includes correct username and role claims - Day19"
			},
			{
			  "name": "testValidateToken_Day19",
			  "value": "Test JWT token validation returns true for valid token and user details - Day19"
			}
        ]
      }
    ]
  },
  {
    "day": 20,
    "dayWiseTestcase": [
      {
        "fileName": [
          "DayTwentyTest.java"
        ],
        "testcases": [
          {
      "name": "testTeamControllerGetAllTeam_Day20",
      "value": "Test fetching all teams via /team endpoint returns correct team list - Day20"
    },
    {
      "name": "testTeamControllerAddTeam_Day20",
      "value": "Test adding a team via /team endpoint creates team successfully in repository -- Day20"
    },
    {
      "name": "testTeamControllerDeleteTeam_Day20",
      "value": "Test deleting a team via /team/{teamId} endpoint removes team from repository -- Day20"
    },
    {
      "name": "testCricketerControllerGetAllCricketer_Day20",
      "value": "Test fetching all cricketers via /cricketer endpoint returns correct cricketer list- Day20"
    },
    {
      "name": "testCricketerControllerAddCricketer_Day20",
      "value": "Test adding a cricketer via /cricketer endpoint creates cricketer successfully in repository - Day20"
    },
    {
      "name": "testMatchControllerGetAllMatches_Day20",
      "value": "Test fetching all matches via /match endpoint returns correct match list - Day20"
    },
    {
      "name": "testMatchControllerUpdateMatch_Day20",
      "value": "Test updating a match via /match/{id} endpoint successfully modifies match status- Day20"
    },
    {
      "name": "testRegisterUserSuccess_Day20",
      "value": "Test user registration via /user/register endpoint successfully registers and returns user details - Day20"
    }
        ]
      }
    ]
  },
{
  day: 21,
  dayWiseTestcase: [
    {
      fileName: [
        "day_21.test.js"
      ],
      testcases: [
      {
      "name": "register function should log correct information - Day 21",
      "value": "Test register() logs correct name, email, username, and password information from DOM input fields_Day21"
	  },
	  {
      "name": "login function should log correct information - Day 21",
      "value": "Test login() logs correct username and password information from DOM input field_Day 21"
	  }
        ]
    }
  ]
},
 {
    "day": 22,
    "dayWiseTestcase": [
      {
        "fileName": [
          "day_22.spec.ts"
        ],
        "testcases": [
         {
		  "name": "Cricketer Class - displayInfo method",
		  "value": "Test displayInfo() logs correct cricketer details including ID, team ID, and name_Day22"
		},
		{
		  "name": "Team Class - displayInfo method",
		  "value": "Test displayInfo() logs correct team details including ID, name, and location_Day22"
		},
		{
		  "name": "Match Class - displayInfo method",
		  "value": "Test displayInfo() logs correct match details including ID and venue_Day22"
		}
        ]
      }
    ]
  },
  {
    "day": 23,
    "dayWiseTestcase": [
      {
        "fileName": [
          "day_23.spec.ts"
        ],
        "testcases": [
    {
      "name": "CricketerSampleComponent - display cricketer information",
      "value": "Test verifies that the CricketerSampleComponent correctly renders cricketer details such as ID, team ID, and name in the template_Day23"
    },
    {
      "name": "TeamSampleComponent - display team details correctly",
      "value": "Test ensures that the TeamSampleComponent properly displays team details including ID, name, and location in the rendered output_Day23"
    }
        ]
      }
    ]
  },
 {
  "day": 24,
  "dayWiseTestcase": [
    {
      "fileName": [
        "day_24.spec.ts"
      ],
      "testcases": [
        {
          "name": "CricketerArrayComponent should create the CricketerArrayComponent",
          "value": "Verify that the CricketerArrayComponent is created successfully and the component instance is defined."
        },
        {
          "name": "CricketerArrayComponent should toggle showCricketers value when toggleCricketers is called",
          "value": "Verify that calling toggleCricketers changes the showCricketers value from true to false and from false to true."
        }
      ]
    }
  ]
},
{
  "day": 25,
  "dayWiseTestcase": [
    {
      "fileName": [
        "day_25.spec.ts"
      ],
      "testcases": [
        {
          "name": "CricketerArrayComponent should load three cricketers into the cricketers array",
          "value": "Verify that the CricketerArrayComponent initializes the cricketers array with exactly three cricketer objects."
        },
        {
          "name": "CricketerArrayComponent should hide and show cricketer list when toggle button is clicked",
          "value": "Verify that clicking the toggle button changes the component state and hides or displays the cricketer list accordingly."
        }
      ]
    }
  ]
},
{
  "day": 26,
  "dayWiseTestcase": [
    {
      "fileName": [
        "day_26.spec.ts"
      ],
      "testcases": [
        {
          "name": "CricketerDetailsComponent should read route parameter and query parameter",
          "value": "Verify that the CricketerDetailsComponent correctly reads the route parameter and query parameter using Angular ActivatedRoute."
        },
        {
          "name": "CricketerDetailsComponent should find and display cricketer based on route parameter",
          "value": "Verify that the component finds the correct cricketer from the cricketers array using the route parameter and displays the corresponding details."
        }
      ]
    }
  ]
},
{
  "day": 27,
  "dayWiseTestcase": [
    {
      "fileName": [
        "day_27.spec.ts"
      ],
      "testcases": [
        {
          "name": "IPL Create Components CricketerCreateComponent should create the CricketerCreateComponent",
          "value": "Verify that the CricketerCreateComponent is created successfully and the component instance is defined."
        },
        {
          "name": "IPL Create Components CricketerCreateComponent should make the cricketer form invalid when required fields are empty",
          "value": "Verify that the cricketer reactive form is invalid when its required fields are empty."
        },
        {
          "name": "IPL Create Components CricketerCreateComponent should create cricketer successfully when valid data is submitted",
          "value": "Verify that submitting valid cricketer form data successfully creates the cricketer and displays the expected success result."
        },
        {
          "name": "IPL Create Components MatchCreateComponent should create the MatchCreateComponent",
          "value": "Verify that the MatchCreateComponent is created successfully and the component instance is defined."
        },
        {
          "name": "IPL Create Components MatchCreateComponent should make the match form invalid when required fields are empty",
          "value": "Verify that the match reactive form is invalid when its required fields are empty."
        },
        {
          "name": "IPL Create Components MatchCreateComponent should create match successfully when valid data is submitted",
          "value": "Verify that submitting valid match form data successfully creates the match and produces the expected success result."
        },
        {
          "name": "IPL Create Components TeamCreateComponent should create the TeamCreateComponent",
          "value": "Verify that the TeamCreateComponent is created successfully and the component instance is defined."
        },
        {
          "name": "IPL Create Components TeamCreateComponent should validate team name with minimum length of 2 characters",
          "value": "Verify that the team name field is invalid for values with fewer than 2 characters and valid when the minimum length requirement is satisfied."
        },
        {
          "name": "IPL Create Components TeamCreateComponent should display success message when valid team form is submitted",
          "value": "Verify that submitting valid team form data successfully displays the expected team creation success message."
        },
        {
          "name": "IPL Create Components TicketBookingComponent should create the TicketBookingComponent",
          "value": "Verify that the TicketBookingComponent is created successfully and the component instance is defined."
        },
        {
          "name": "IPL Create Components TicketBookingComponent should validate email field correctly",
          "value": "Verify that the email field is invalid for an incorrectly formatted email address and valid for a correctly formatted email address."
        },
        {
          "name": "IPL Create Components TicketBookingComponent should book tickets successfully with valid form data",
          "value": "Verify that submitting valid ticket booking form data successfully books the tickets and displays the expected success result."
        },
        {
          "name": "IPL Create Components VoteComponent should create the VoteComponent",
          "value": "Verify that the VoteComponent is created successfully and the component instance is defined."
        },
        {
          "name": "IPL Create Components VoteComponent should make the vote form invalid when required fields are empty",
          "value": "Verify that the vote reactive form is invalid when its required fields are empty."
        },
        {
          "name": "IPL Create Components VoteComponent should submit vote successfully with valid form data",
          "value": "Verify that submitting valid vote form data successfully records the vote and displays the expected success result."
        }
      ]
    }
  ]
},
{
  day: 28,
  dayWiseTestcase: [
    {
      fileName: [
        "day_28.spec.ts"
      ],
      testcases: [
         {
      "name": "LoginComponent - component creation",
      "value": "Verifies that the LoginComponent initializes correctly and is truthy upon creation_Day28"
    },
    {
      "name": "LoginComponent - invalid username validation",
      "value": "Ensures an error message 'Please fill out all required fields correctly.' is shown when username format is invalid_Day28"
    },
    {
      "name": "LoginComponent - invalid credentials backend error",
      "value": "Checks that when invalid login credentials are entered, the error message 'Invalid username or password.' is displayed_Day28"
    },
    {
      "name": "RegistrationComponent - component creation",
      "value": "Verifies that the RegistrationComponent initializes correctly and is truthy upon creation_Day28"
    },
    {
      "name": "RegistrationComponent - invalid email validation",
      "value": "Ensures that if the email format is invalid, the error message 'Please fill out all required fields correctly.' is displayed_Day28"
    },
    {
      "name": "RegistrationComponent - valid form submission success",
      "value": "Checks that when valid registration data is submitted, the success message 'Registration successful!' is displayed_Day28"
    },
    {
      "name": "TeamCreateComponent - component creation",
      "value": "Verifies that the TeamCreateComponent initializes correctly and is truthy upon creation_Day28"
    },
    {
      "name": "TeamCreateComponent - teamId required validation",
      "value": "Ensures that the teamId field must not be null and validation error occurs if left empty_Day28"
    },
    {
      "name": "TeamCreateComponent - teamName special character validation",
      "value": "Checks that teamName field does not allow special characters like '@' and marks field invalid_Day28"
    },
    {
      "name": "CricketerCreateComponent - component creation",
      "value": "Verifies that the CricketerCreateComponent initializes correctly and is truthy upon creation_Day28"
    },
    {
      "name": "CricketerCreateComponent - experience non-negative validation",
      "value": "Ensures that the experience field cannot have negative values and validation marks it as invalid_Day28"
    }
        ]
    }
  ]
},
{
    day: 29,
    dayWiseTestcase: [
      {
        fileName: [
          "day_29.spec.ts"
        ],
        testcases: [
           {
      "name": "AuthService_creation",
      "value": "Verifies that AuthService is instantiated successfully with HttpClientTestingModule_Day29"
    },
    {
      "name": "AuthService_login_POST",
      "value": "Ensures AuthService.login() makes a POST request to /user/login with correct user payload and returns expected response_Day29"
    },
    {
      "name": "AuthService_getToken_localStorage",
      "value": "Checks that AuthService.getToken() retrieves the token correctly from localStorage_Day29"
    },
    {
      "name": "AuthService_createUser_POST",
      "value": "Verifies AuthService.createUser() makes a POST request to /user/register with correct request body and returns created user data_Day29"
    },
    {
      "name": "LoginComponent_creation",
      "value": "Ensures LoginComponent initializes successfully within the testing module_Day29"
    },
    {
      "name": "LoginComponent_ngOnInit_initialForm",
      "value": "Checks that ngOnInit() initializes loginForm with empty username and password fields and validators_Day29"
    },
    {
      "name": "LoginComponent_onSubmit_invalidForm",
      "value": "Validates that onSubmit() does not call AuthService.login() when the loginForm is invalid_Day29"
    },
    {
      "name": "LoginComponent_onSubmit_validForm",
      "value": "Ensures onSubmit() calls AuthService.login() with valid username and password when form is valid_Day29"
    },
    {
      "name": "RegistrationComponent_creation",
      "value": "Verifies RegistrationComponent is created successfully and compiles correctly_Day29"
    },
    {
      "name": "RegistrationComponent_ngOnInit_initialForm",
      "value": "Checks that ngOnInit() initializes registrationForm with empty username and password fields and validators_Day29"
    }
        ]
      }
    ]
  },
{
    day: 30,
    dayWiseTestcase: [
      {
        fileName: [
          "day_30.spec.ts"
        ],
        testcases: [
          {
		  "name": "DashboardComponent - load teams, cricketers, and matches",
		  "value": "Verifies that DashboardComponent calls IplService.getAllTeams(), getAllCricketers(), and getAllMatches() on initialization and loads the correct data into the component properties_Day30"
		},
		{
		  "name": "DashboardComponent - handle empty lists",
		  "value": "Checks that DashboardComponent correctly handles empty arrays returned from IplService and sets teams, cricketers, and matches to empty arrays_Day30"
		},
		{
		  "name": "TeamCreateComponent - form initialization",
		  "value": "Ensures that TeamCreateComponent initializes the teamForm with validators and that all required fields are initially invalid_Day30"
		},
		{
		  "name": "TeamCreateComponent - valid form submission",
		  "value": "Verifies that submitting a valid teamForm calls IplService.addTeam() and displays the success message 'Team created successfully!'_Day30"
		},
		{
		  "name": "TeamCreateComponent - invalid form submission shows error",
		  "value": "Checks that submitting an invalid teamForm does not call IplService.addTeam() and displays the error message 'Please fill out all required fields correctly.'_Day30"
		}
        ]
      }
    ]
  },
{
    day: 31,
    dayWiseTestcase: [
      {
        fileName: [
          "day_31.spec.ts"
        ],
        testcases: [
          {
      "name": "TicketBookingComponent - component creation",
      "value": "Verifies that the TicketBookingComponent initializes correctly and is truthy upon creation_Day31"
    },
    {
      "name": "TicketBookingComponent - load matches",
      "value": "Ensures that TicketBookingComponent loads matches correctly using IplService.getAllMatches()_Day31"
    },
    {
      "name": "TicketBookingComponent - valid form submission",
      "value": "Ensures that when a valid ticket booking form is submitted, a booking is created and the success message 'Ticket booked successfully!' is displayed_Day31"
    },
    {
      "name": "TicketBookingComponent - invalid form submission shows error",
      "value": "Checks that submitting an invalid ticket booking form displays the error message 'Please fill out all required fields correctly.'_Day31"
    },
    {
      "name": "DashboardComponent - component creation",
      "value": "Verifies that the DashboardComponent initializes correctly and is truthy upon creation_Day31"
    },
    {
      "name": "DashboardComponent - fetch tickets by email",
      "value": "Ensures that DashboardComponent fetches tickets booked for a given email and populates ticketsBooked correctly_Day31"
    },
    {
      "name": "VoteComponent - component creation",
      "value": "Verifies that the VoteComponent initializes correctly and is truthy upon creation_Day31"
    },
    {
      "name": "VoteComponent - load teams and cricketers",
      "value": "Checks that VoteComponent loads available teams and cricketers from IplService correctly_Day31"
    },
    {
      "name": "VoteComponent - valid form submission",
      "value": "Ensures that casting a valid vote creates a vote object and displays the success message 'Vote casted successfully!'_Day31"
    },
    {
      "name": "VoteComponent - invalid form submission shows error",
      "value": "Checks that submitting an invalid vote form displays the error message 'Please fill out all required fields correctly.'_Day31"
    }
        ]
      }
    ]
  },
{
    day: 32,
    dayWiseTestcase: [
      {
        fileName: [
          "day_32.spec.ts"
        ],
        testcases: [
			  {
			  "name": "TeamEditComponent - component creation",
			  "value": "Verifies that the TeamEditComponent initializes correctly and is truthy upon creation_Day32"
			},
			{
			  "name": "TeamEditComponent - form initialization",
			  "value": "Checks that the form is created with required controls: teamName, location, ownerName, establishmentYear_Day32"
			},
			{
			  "name": "TeamEditComponent - load team details on init",
			  "value": "Ensures that getTeamById() is called and team details are loaded into the form correctly_Day32"
			},
			{
			  "name": "TeamEditComponent - valid form submission updates team",
			  "value": "Verifies that submitting a valid form calls updateTeam() with correct team data_Day32"
			},
			{
			  "name": "TeamEditComponent - invalid form submission does not update team",
			  "value": "Ensures that submitting an invalid form does not call updateTeam()_Day32"
			},
			{
			  "name": "DashboardComponent - component creation",
			  "value": "Verifies that the DashboardComponent initializes correctly and is truthy upon creation_Day32"
			},
			{
			  "name": "DashboardComponent - delete team functionality",
			  "value": "Ensures that clicking the delete button calls deleteTeam() and confirms deletion using window.confirm_Day32"
			}
        ]
      }
    ]
  }

]

module.exports = {
  noOfDay,
  testSuites
};