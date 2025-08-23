package com.expedia.account.input;

import androidx.annotation.NonNull;

/* loaded from: classes3.dex */
public class InputValidator {
    private InputRule mRule;

    public InputValidator(@NonNull InputRule inputRule) {
        this.mRule = inputRule;
    }

    private int basicCheck(String str) {
        int iEvaluateInput = this.mRule.evaluateInput(str);
        if (iEvaluateInput == 0) {
            return 1;
        }
        if (iEvaluateInput != 1) {
            return iEvaluateInput != 2 ? -1 : 3;
        }
        return 2;
    }

    public int onFocusChanged(String str, boolean z14) {
        int iBasicCheck = basicCheck(str);
        if (z14 || iBasicCheck != 1) {
            return iBasicCheck;
        }
        return 3;
    }

    public int onNewText(String str) {
        return basicCheck(str);
    }
}
