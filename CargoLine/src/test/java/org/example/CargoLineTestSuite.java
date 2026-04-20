package org.example;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({FirstTestTest.class, SecondTestTest.class, ThirdTestTest.class})
public class CargoLineTestSuite{
}