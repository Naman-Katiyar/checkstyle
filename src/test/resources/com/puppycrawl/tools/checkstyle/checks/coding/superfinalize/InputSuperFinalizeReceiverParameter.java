/*
SuperFinalize


*/

package com.puppycrawl.tools.checkstyle.checks.coding.superfinalize;

public class InputSuperFinalizeReceiverParameter {

    // violation below "Method 'finalize' should call 'super.finalize'"
    protected void finalize(InputSuperFinalizeReceiverParameter this) throws Throwable {
    }

    protected void finalize(int value) {
    }
}

class InputSuperFinalizeReceiverParameterWithSuperCall {

    protected void finalize(InputSuperFinalizeReceiverParameterWithSuperCall this)
            throws Throwable {
        super.finalize();
    }
}
