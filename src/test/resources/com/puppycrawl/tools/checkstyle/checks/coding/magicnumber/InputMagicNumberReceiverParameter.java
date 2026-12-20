/*
MagicNumber
ignoreNumbers = (default)-1, 0, 1, 2
ignoreHashCodeMethod = true
ignoreAnnotation = (default)false
ignoreFieldDeclaration = (default)false
ignoreAnnotationElementDefaults = (default)true
constantWaiverParentToken = (default)TYPECAST, METHOD_CALL, EXPR, ARRAY_INIT, UNARY_MINUS, \
                            UNARY_PLUS, ELIST, STAR, ASSIGN, PLUS, MINUS, DIV, LITERAL_NEW, \
                            SR, BSR, SL, BXOR, BOR, BAND, BNOT, QUESTION, COLON, EQUAL, NOT_EQUAL, \
                            GE, GT, LE, LT, MOD
tokens = (default)NUM_DOUBLE, NUM_FLOAT, NUM_INT, NUM_LONG


*/

package com.puppycrawl.tools.checkstyle.checks.coding.magicnumber;

public class InputMagicNumberReceiverParameter {

    @Override
    public int hashCode(InputMagicNumberReceiverParameter this) {
        return 42;
    }

    public int magic(InputMagicNumberReceiverParameter this) {
        return 43; // violation ''43' is a magic number'
    }
}

class InputMagicNumberReceiverParameterWithArgument {

    public int hashCode(InputMagicNumberReceiverParameterWithArgument this, int value) {
        return 44; // violation ''44' is a magic number'
    }
}
