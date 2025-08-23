package com.affirm.android.exception;

import com.affirm.android.model.AffirmError;

/* loaded from: classes12.dex */
public class APIException extends AffirmException {
    public APIException(String str, String str2, Integer num, AffirmError affirmError, Throwable th4) {
        super(affirmError, str, str2, num, th4);
    }

    public APIException(String str, Throwable th4) {
        super(null, str, null, null, th4);
    }
}
