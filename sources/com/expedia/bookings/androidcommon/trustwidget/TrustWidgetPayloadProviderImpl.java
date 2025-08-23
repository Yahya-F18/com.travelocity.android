package com.expedia.bookings.androidcommon.trustwidget;

import android.content.Context;
import com.expedia.risk.trustwidget.api.TrustWidgetAPI;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TrustWidgetPayloadProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/trustwidget/TrustWidgetPayloadProviderImpl;", "Lcom/expedia/bookings/androidcommon/trustwidget/TrustWidgetPayloadProvider;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getPayload", "", "config", "Lcom/expedia/bookings/androidcommon/trustwidget/EFRPayloadConfiguration;", "(Lcom/expedia/bookings/androidcommon/trustwidget/EFRPayloadConfiguration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TrustWidgetPayloadProviderImpl implements TrustWidgetPayloadProvider {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    public TrustWidgetPayloadProviderImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.expedia.bookings.androidcommon.trustwidget.TrustWidgetPayloadProvider
    public Object getPayload(@NotNull EFRPayloadConfiguration eFRPayloadConfiguration, @NotNull Continuation<? super String> continuation) {
        String cachedTrustPayload = TrustWidgetAPI.getCachedTrustPayload();
        if (cachedTrustPayload != null) {
            return cachedTrustPayload;
        }
        String trustPayloadSync = TrustWidgetAPI.getTrustPayloadSync(EFRPayloadConfigurationExtKt.toClientConfig(eFRPayloadConfiguration), this.context);
        Intrinsics.checkNotNullExpressionValue(trustPayloadSync, "getTrustPayloadSync(...)");
        return trustPayloadSync;
    }
}
