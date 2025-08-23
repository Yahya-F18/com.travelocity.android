package com.google.android.play.core.review;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import hm3.C32395a;
import java.util.Locale;

/* compiled from: com.google.android.play:review@@2.0.1 */
/* loaded from: classes10.dex */
public class ReviewException extends ApiException {
    public ReviewException(int i14) {
        super(new Status(i14, String.format(Locale.getDefault(), "Review Error(%d): %s", Integer.valueOf(i14), C32395a.m95946a(i14))));
    }

    /* renamed from: a */
    public int m52208a() {
        return super.getStatusCode();
    }
}
