/*
ConstructorsDeclarationGrouping
orderByIncreasingParameterCount = true


*/

package com.puppycrawl.tools.checkstyle.checks.coding.constructorsdeclarationgrouping;

public class InputConstructorsDeclarationGroupingReceiverParameter {

    class Inner {

        Inner(int first, int second) {
        }

        // violation below 'Constructors should be ordered by increasing parameter count.'
        Inner(InputConstructorsDeclarationGroupingReceiverParameter
                InputConstructorsDeclarationGroupingReceiverParameter.this, int first) {
        }
    }
}
