package com.affirm.android.exception;

import com.affirm.android.model.AffirmError;

/* loaded from: classes12.dex */
public class PermissionException extends AffirmException {
    public PermissionException(String str, String str2, Integer num, AffirmError affirmError) {
        super(affirmError, str, str2, num);
    }
}
