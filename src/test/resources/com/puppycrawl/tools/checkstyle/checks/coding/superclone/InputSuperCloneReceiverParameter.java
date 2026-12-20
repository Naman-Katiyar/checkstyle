/*
SuperClone


*/

package com.puppycrawl.tools.checkstyle.checks.coding.superclone;

public class InputSuperCloneReceiverParameter {

    // violation below "Method 'clone' should call 'super.clone'"
    public Object clone(InputSuperCloneReceiverParameter this)
            throws CloneNotSupportedException {
        return new InputSuperCloneReceiverParameter();
    }

    public Object clone(int value) {
        return null;
    }
}

class InputSuperCloneReceiverParameterWithSuperCall {

    public Object clone(InputSuperCloneReceiverParameterWithSuperCall this)
            throws CloneNotSupportedException {
        return super.clone();
    }
}
