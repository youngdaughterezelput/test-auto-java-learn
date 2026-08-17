package tests.suite;

import org.junit.platform.suite.api.IncludeClassNamePatterns;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SuiteDisplayName;

@Suite
@SuiteDisplayName("Полная регрессия интернет-магазина")
@SelectPackages({
    "tests.main_page",
    "tests.catalog_page",
    "tests.cart_page",
    "tests.account",
    "tests.checkout_page"
})
@IncludeClassNamePatterns(".*Test")
public class RegressionTestSuite {
}
