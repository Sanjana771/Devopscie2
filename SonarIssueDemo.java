
package com.devopscie2;

public class SonarIssueDemo {

    // Deliberate issue: unused private field
    private int unusedValue = 100;

    public void displayMessage() {
        System.out.println("SonarQube issue demonstration");
    }
}
