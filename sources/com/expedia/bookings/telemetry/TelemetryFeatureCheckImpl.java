package com.expedia.bookings.telemetry;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.services.telemetry.TelemetryFeatureCheck;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TelemetryFeatureCheckImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/telemetry/TelemetryFeatureCheckImpl;", "Lcom/expedia/bookings/services/telemetry/TelemetryFeatureCheck;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "shouldLogToBatchedEndpoint", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TelemetryFeatureCheckImpl implements TelemetryFeatureCheck {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public TelemetryFeatureCheckImpl(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tnLEvaluator = tnLEvaluator;
    }

    @Override // com.expedia.bookings.services.telemetry.TelemetryFeatureCheck
    public boolean shouldLogToBatchedEndpoint() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.USE_BATCHED_ENDPOINT_FOR_TELEMETRY, false, 2, null);
    }
}
