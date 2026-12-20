/*
RequireThis
checkFields = (default)true
checkMethods = (default)true
validateOnlyOverlapping = false


*/

package com.puppycrawl.tools.checkstyle.checks.coding.requirethis;

public class InputRequireThisReceiverParameter {

    void foo(InputRequireThisReceiverParameter this) {
    }

    void baz(InputRequireThisReceiverParameter this, int value) {
    }

    void bar() {
        foo(); // violation 'Method call to 'foo' needs "this.".'
        baz(1); // violation 'Method call to 'baz' needs "this.".'
    }
}
