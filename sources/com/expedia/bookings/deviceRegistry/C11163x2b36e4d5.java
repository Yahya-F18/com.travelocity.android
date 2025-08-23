package com.expedia.bookings.deviceRegistry;

import com.google.android.gms.tasks.OnSuccessListener;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FirebasePushTokenService.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.expedia.bookings.deviceRegistry.FirebasePushTokenService$sam$com_google_android_gms_tasks_OnSuccessListener$0 */
/* loaded from: classes4.dex */
public final class C11163x2b36e4d5 implements OnSuccessListener {
    private final /* synthetic */ Function1 function;

    public C11163x2b36e4d5(Function1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.function = function;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final /* synthetic */ void onSuccess(Object obj) {
        this.function.invoke(obj);
    }
}
