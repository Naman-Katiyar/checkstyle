/*
NoClone


*/

package com.puppycrawl.tools.checkstyle.checks.coding.noclone;

public class InputNoCloneReceiverParameter {

    // violation below 'Avoid using clone method.'
    public Object clone(InputNoCloneReceiverParameter this)
            throws CloneNotSupportedException {
        return super.clone();
    }

    public Object clone(int value) {
        return null;
    }
}
