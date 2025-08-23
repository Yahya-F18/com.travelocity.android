package com.p063eg.shareduicomponents.identity.common;

import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.auth.api.phone.SmsRetriever;
import com.google.android.gms.auth.api.phone.SmsRetrieverClient;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SmsRetrieverWrapper.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/eg/shareduicomponents/identity/common/g1;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/google/android/gms/auth/api/phone/SmsRetrieverClient;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/android/gms/auth/api/phone/SmsRetrieverClient;", "Landroid/content/Context;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.eg.shareduicomponents.identity.common.g1 */
/* loaded from: classes19.dex */
public final class C9280g1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    public C9280g1(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @NotNull
    /* renamed from: a */
    public final SmsRetrieverClient m36440a() {
        SmsRetrieverClient client = SmsRetriever.getClient(this.context);
        Intrinsics.checkNotNullExpressionValue(client, "getClient(...)");
        return client;
    }
}
