package com.expedia.bookings.androidcommon.trustwidget;

import com.expedia.risk.trustwidget.model.client.ClientConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EFRPayloadConfigurationExt.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, m122960d2 = {"toClientConfig", "Lcom/expedia/risk/trustwidget/model/client/ClientConfig;", "Lcom/expedia/bookings/androidcommon/trustwidget/EFRPayloadConfiguration;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class EFRPayloadConfigurationExtKt {
    @NotNull
    public static final ClientConfig toClientConfig(@NotNull EFRPayloadConfiguration eFRPayloadConfiguration) {
        Intrinsics.checkNotNullParameter(eFRPayloadConfiguration, "<this>");
        return new ClientConfig(eFRPayloadConfiguration.getReportSegment(), eFRPayloadConfiguration.getPlacement(), null);
    }
}
