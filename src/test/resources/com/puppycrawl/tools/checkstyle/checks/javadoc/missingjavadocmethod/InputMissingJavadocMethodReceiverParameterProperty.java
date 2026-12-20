/*
MissingJavadocMethod
minLineCount = (default)-1
allowedAnnotations = (default)Override
scope = (default)public
allowMissingPropertyJavadoc = true
tokens = (default)METHOD_DEF , CTOR_DEF , ANNOTATION_FIELD_DEF , COMPACT_CTOR_DEF
excludeScope = (default)(null)
ignoreMethodNamesRegex = (default)(null)

*/

package com.puppycrawl.tools.checkstyle.checks.javadoc.missingjavadocmethod;

public class InputMissingJavadocMethodReceiverParameterProperty {

    private int value;

    public int getValue(InputMissingJavadocMethodReceiverParameterProperty this) {
        return value;
    }

    public void setValue(InputMissingJavadocMethodReceiverParameterProperty this, int value) {
        this.value = value;
    }
}
