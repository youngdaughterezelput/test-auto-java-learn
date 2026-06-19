package pages;

import org.openqa.selenium.By;

public class SocksPage {
    /** Первый <h1> внутри <section class="important-section-block" for="main-header-page"> */
    public static final By FIRST_H1_IN_SECTION = By.cssSelector(
            "section.important-section-block[for='main-header-page'] > h1:first-child"
    );

    /** Последний <p> внутри <form class="form" id="login-form"> */
    public static final By LAST_P_IN_FORM = By.cssSelector("form.form#login-form > p:last-child");

    /** Третий дочерний элемент <body> */
    public static final By THIRD_CHILD_OF_BODY = By.cssSelector("body > *:nth-child(3)");

    /** Все <a>, которые являются первым элементом своего типа у родителя <div class="footer__menuList"> */
    public static final By FIRST_OF_TYPE_LINKS = By.cssSelector("div.footer__menuList > a:first-of-type");

    /** Необязательный: вложенный поиск по first-of-type */
    public static final By NESTED_FIRST_OF_TYPE = By.cssSelector(
            "div.footer__menu > div.footer__menuList:first-child > a:first-of-type"
    );

    private SocksPage() {
        throw new UnsupportedOperationException("Utility class");
    }}
