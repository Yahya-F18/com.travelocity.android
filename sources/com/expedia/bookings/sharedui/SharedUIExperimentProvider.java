package com.expedia.bookings.sharedui;

import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import pz2.EnumC61722i;
import pz2.EnumC61723j;
import pz2.InterfaceC61714a;
import pz2.InterfaceC61717d;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;
import w12.EnumC78671a;

/* compiled from: SharedUIExperimentProvider.kt */
@Metadata(m122959d1 = {"\u00009\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\f\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/sharedui/SharedUIExperimentProvider;", "Ltz2/o;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "egTnLEvaluator", "Ltz2/u;", "telemetryProvider", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Ltz2/u;)V", "", "experimentId", "Lpz2/a;", "bucketValue", "com/expedia/bookings/sharedui/SharedUIExperimentProvider$experiment$1", "experiment", "(Ljava/lang/String;Lpz2/a;)Lcom/expedia/bookings/sharedui/SharedUIExperimentProvider$experiment$1;", "Lpz2/d;", "resolve", "(Ljava/lang/String;)Lpz2/d;", "", "log", "(Lpz2/d;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class SharedUIExperimentProvider extends AbstractC74583o {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator egTnLEvaluator;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedUIExperimentProvider(@NotNull TnLEvaluator egTnLEvaluator, @NotNull InterfaceC74589u telemetryProvider) {
        super(telemetryProvider, CollectionsKt.m123319V0(EnumC78671a.INSTANCE.m247023a(), EnumC61723j.INSTANCE.m192524a()));
        Intrinsics.checkNotNullParameter(egTnLEvaluator, "egTnLEvaluator");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        this.egTnLEvaluator = egTnLEvaluator;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.expedia.bookings.sharedui.SharedUIExperimentProvider$experiment$1] */
    private final C126291 experiment(String experimentId, InterfaceC61714a bucketValue) {
        return new InterfaceC61717d(experimentId, bucketValue) { // from class: com.expedia.bookings.sharedui.SharedUIExperimentProvider.experiment.1
            private final InterfaceC61714a bucketValue;
            private final String experimentId;

            {
                this.experimentId = experimentId;
                this.bucketValue = bucketValue;
            }

            @Override // pz2.InterfaceC61717d
            public InterfaceC61714a getBucketValue() {
                return this.bucketValue;
            }

            @Override // pz2.InterfaceC61717d
            public String getExperimentId() {
                return this.experimentId;
            }

            @Override // pz2.InterfaceC61717d
            public boolean isControl() {
                return InterfaceC61717d.a.m192510a(this);
            }

            @Deprecated
            public boolean isUndetermined() {
                return InterfaceC61717d.a.m192511b(this);
            }

            @Override // pz2.InterfaceC61717d
            public boolean isVariant1() {
                return InterfaceC61717d.a.m192512c(this);
            }

            @Override // pz2.InterfaceC61717d
            public boolean isVariant2() {
                return InterfaceC61717d.a.m192513d(this);
            }

            @Override // pz2.InterfaceC61717d
            public boolean isVariant3() {
                return InterfaceC61717d.a.m192514e(this);
            }

            public boolean isVariant4() {
                return InterfaceC61717d.a.m192515f(this);
            }
        };
    }

    @Override // pz2.AbstractC61720g
    public void log(@NotNull InterfaceC61717d experiment) {
        Intrinsics.checkNotNullParameter(experiment, "experiment");
        Long lQ = StringsKt.m130275q(experiment.getExperimentId());
        if (lQ != null) {
            this.egTnLEvaluator.evaluateAndLog(lQ.longValue());
        }
    }

    @Override // pz2.AbstractC61720g
    @NotNull
    public InterfaceC61717d resolve(@NotNull String experimentId) {
        Intrinsics.checkNotNullParameter(experimentId, "experimentId");
        Long lQ = StringsKt.m130275q(experimentId);
        if (lQ != null) {
            C126291 c126291Experiment = experiment(experimentId, SharedUIExperimentProviderKt.toVariant(this.egTnLEvaluator.evaluate(lQ.longValue()).getBucketValue()));
            if (c126291Experiment != null) {
                return c126291Experiment;
            }
        }
        return experiment(experimentId, EnumC61722i.f245439f);
    }
}
