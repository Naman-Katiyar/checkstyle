/*
ParameterNumber
max = 1
ignoreAnnotatedBy = (default)
ignoreOverriddenMethods = (default)false
tokens = (default)METHOD_DEF, CTOR_DEF


*/

package com.puppycrawl.tools.checkstyle.checks.sizes.parameternumber;

public class InputParameterNumberReceiverParameter {

    void method(int first, int second) { // violation 'More than 1 parameters (found 2).'
    }

    void method(InputParameterNumberReceiverParameter this, int first) {
    }

    class Inner {

        Inner(int first, int second) { // violation 'More than 1 parameters (found 2).'
        }

        Inner(InputParameterNumberReceiverParameter InputParameterNumberReceiverParameter.this,
                int first) {
        }
    }
}
