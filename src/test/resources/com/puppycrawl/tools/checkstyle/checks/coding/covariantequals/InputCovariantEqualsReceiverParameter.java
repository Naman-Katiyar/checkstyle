/*
CovariantEquals


*/

package com.puppycrawl.tools.checkstyle.checks.coding.covariantequals;

public class InputCovariantEqualsReceiverParameter {

    public boolean equals(InputCovariantEqualsReceiverParameter this) {
        return true;
    }
}

class CovariantReceiver {

    public boolean equals(CovariantReceiver this, // violation 'covariant equals'
            CovariantReceiver other) {
        return true;
    }
}

class InputCovariantEqualsReceiverObject {

    public boolean equals(InputCovariantEqualsReceiverObject this, Object other) {
        return true;
    }

    public boolean equals(InputCovariantEqualsReceiverObject other) {
        return true;
    }
}
