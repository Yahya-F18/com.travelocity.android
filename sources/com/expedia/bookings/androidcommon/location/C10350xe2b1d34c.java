package com.expedia.bookings.androidcommon.location;

import com.google.android.gms.tasks.OnSuccessListener;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LocationProvider.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.expedia.bookings.androidcommon.location.LocationProviderImpl$sam$com_google_android_gms_tasks_OnSuccessListener$0 */
/* loaded from: classes3.dex */
public final class C10350xe2b1d34c implements OnSuccessListener {
    private final /* synthetic */ Function1 function;

    public C10350xe2b1d34c(Function1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.function = function;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final /* synthetic */ void onSuccess(Object obj) {
        this.function.invoke(obj);
    }
}
