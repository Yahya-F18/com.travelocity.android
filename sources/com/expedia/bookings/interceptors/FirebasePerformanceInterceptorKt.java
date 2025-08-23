package com.expedia.bookings.interceptors;

import android.util.Log;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;

/* compiled from: FirebasePerformanceInterceptor.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¨\u0006\u0004"}, m122960d2 = {"log", "", GrowthMobileProviderImpl.MESSAGE, "", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FirebasePerformanceInterceptorKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void log(String str) {
        Log.d(Reflection.m123839c(FirebasePerformanceInterceptor.class).mo123794y(), str);
    }
}
