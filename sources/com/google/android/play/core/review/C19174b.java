package com.google.android.play.core.review;

import android.content.Context;
import androidx.annotation.NonNull;

/* compiled from: com.google.android.play:review@@2.0.1 */
/* renamed from: com.google.android.play.core.review.b */
/* loaded from: classes10.dex */
public class C19174b {
    @NonNull
    /* renamed from: a */
    public static InterfaceC19173a m52213a(@NonNull Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return new C19176d(new C19181i(context));
    }
}
