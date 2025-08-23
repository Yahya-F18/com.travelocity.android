package com.expedia.cars.telemetry;

import com.expedia.cars.telemetry.CarsTelemetryLoggerKt;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarsTelemetryLogger.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\" \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Ln0/u1;", "Lcom/expedia/cars/telemetry/CarsTelemetryLogger;", "LocalCarsLogger", "Ln0/u1;", "getLocalCarsLogger", "()Ln0/u1;", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarsTelemetryLoggerKt {

    @NotNull
    private static final AbstractC53500u1<CarsTelemetryLogger> LocalCarsLogger = C53482q.m167588d(null, new Function0() { // from class: e73.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CarsTelemetryLoggerKt.LocalCarsLogger$lambda$0();
        }
    }, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final CarsTelemetryLogger LocalCarsLogger$lambda$0() {
        throw new IllegalStateException("no logger provider available");
    }

    @NotNull
    public static final AbstractC53500u1<CarsTelemetryLogger> getLocalCarsLogger() {
        return LocalCarsLogger;
    }
}
