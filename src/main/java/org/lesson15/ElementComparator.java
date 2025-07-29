package org.lesson15;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.Rectangle;

public class ElementComparator {
    public static void compareElements(WebElement elem1, WebElement elem2) {
        Rectangle rect1 = elem1.getRect();
        Rectangle rect2 = elem2.getRect();

        System.out.println("Higher element: " + (rect1.y < rect2.y ? "Element1" : "Element2"));
        System.out.println("Leftmost element: " + (rect1.x < rect2.x ? "Element1" : "Element2"));
        System.out.println("Larger area: " +
                (rect1.height * rect1.width > rect2.height * rect2.width ? "Element1" : "Element2"));
    }
}