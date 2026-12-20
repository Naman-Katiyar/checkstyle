/*
UnusedLocalVariable
allowUnnamedVariables = false
jdkVersion = (default)22

*/

package com.puppycrawl.tools.checkstyle.checks.coding.unusedlocalvariable;

public class InputUnusedLocalVariableShadowingDeclarations2 {

    void localRecordField() {
        int g = 1; // violation 'Unused local variable'
        record Local() {
            static int g = 2;

            int get() {
                return g;
            }
        }
        System.out.println(new Local().get());
    }

    void localEnumFieldAndConstant() {
        int h = 1; // violation 'Unused local variable'
        int A = 1; // violation 'Unused local variable'
        enum Local {
            A;

            static int h = 2;

            int get() {
                return h + A.ordinal();
            }
        }
        System.out.println(Local.A.get());
    }

    void usedAfterShadowingDeclaration() {
        int i = 1;
        class Local {
            int calc(int i) {
                return i;
            }

            int get() {
                return i;
            }
        }
        System.out.println(new Local().get());
    }

    void usedAfterAnonymousClass() {
        int j = 1;
        Object o = new Object() {
            int calc(int j) {
                return j;
            }
        };
        System.out.println(o);
        System.out.println(j);
    }

    void localInterfaceMethodParameter() {
        int k = 1; // violation 'Unused local variable'
        interface Local {
            int calc(int k);
        }
        System.out.println(Local.class);
    }

    void resourceReference() throws Exception {
        AutoCloseable res = null;
        try (res) {
            System.out.println();
        }
    }
}
