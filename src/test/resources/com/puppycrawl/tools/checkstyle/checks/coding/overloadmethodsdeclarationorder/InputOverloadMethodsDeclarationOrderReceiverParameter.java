/*
OverloadMethodsDeclarationOrder
orderByIncreasingParameterCount = true

*/

package com.puppycrawl.tools.checkstyle.checks.coding.overloadmethodsdeclarationorder;

public class InputOverloadMethodsDeclarationOrderReceiverParameter {

    void method(int first, int second) {
    }

    // violation below 'Overloaded methods should be ordered by increasing parameter count.'
    void method(InputOverloadMethodsDeclarationOrderReceiverParameter this, int first) {
    }

    void other(InputOverloadMethodsDeclarationOrderReceiverParameter this, int first) {
    }

    void other(int first, int second) {
    }
}
