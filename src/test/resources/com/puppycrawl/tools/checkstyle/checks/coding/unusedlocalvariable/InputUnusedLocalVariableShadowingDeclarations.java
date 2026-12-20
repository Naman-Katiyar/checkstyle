/*
UnusedLocalVariable
allowUnnamedVariables = false
jdkVersion = (default)22

*/

package com.puppycrawl.tools.checkstyle.checks.coding.unusedlocalvariable;

import java.util.function.Function;

public class InputUnusedLocalVariableShadowingDeclarations {

    void methodParameter() {
        int a = 1; // violation 'Unused local variable'
        Object o = new Object() {
            int calc(int a) {
                return a;
            }
        };
        System.out.println(o);
    }

    void localClassMethodParameter() {
        int b = 1; // violation 'Unused local variable'
        class Local {
            int calc(int b) {
                return b;
            }
        }
        System.out.println(new Local());
    }

    void localClassConstructorParameter() {
        int b = 1; // violation 'Unused local variable'
        class Local {
            Local(int b) {
                System.out.println(b);
            }
        }
        System.out.println(new Local(2));
    }

    void lambdaParameter() {
        int c = 1; // violation 'Unused local variable'
        Object o = new Object() {
            Function<Integer, Integer> fn = c -> c;
        };
        System.out.println(o);
    }

    void catchParameter() {
        int d = 1; // violation 'Unused local variable'
        Object o = new Object() {
            void m() {
                try {
                    System.out.println();
                }
                catch (RuntimeException d) {
                    System.out.println(d);
                }
            }
        };
        System.out.println(o);
    }

    void resource() {
        int e = 1; // violation 'Unused local variable'
        Object o = new Object() {
            void m() throws Exception {
                try (AutoCloseable e = null) {
                    System.out.println(e);
                }
            }
        };
        System.out.println(o);
    }

    void recordComponent() {
        int f = 1; // violation 'Unused local variable'
        record Point(int f) {
            int get() {
                return f;
            }
        }
        System.out.println(new Point(2).get());
    }
}
