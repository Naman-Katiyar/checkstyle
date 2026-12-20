/*
NoFinalizer


*/

package com.puppycrawl.tools.checkstyle.checks.coding.nofinalizer;

public class InputNoFinalizerReceiverParameter {

    // violation below 'Avoid using finalizer method.'
    protected void finalize(InputNoFinalizerReceiverParameter this) throws Throwable {
        super.finalize();
    }

    protected void finalize(int value) {
    }
}
