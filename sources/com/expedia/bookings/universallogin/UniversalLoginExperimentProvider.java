package com.expedia.bookings.universallogin;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import v03.EnumC77014t;
import v03.InterfaceC77015u;

/* compiled from: UniversalLoginExperimentProvider.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J'\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/universallogin/UniversalLoginExperimentProvider;", "Lv03/u;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "egTnLEvaluator", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lv03/t;", "experiment", "Lcom/expedia/bookings/data/tnl/TnLMVTValue;", "getMVTValueFromExperiment", "(Lv03/t;)Lcom/expedia/bookings/data/tnl/TnLMVTValue;", "", "report", "(Lv03/t;)V", "", "shouldReport", "isControl", "(Lv03/t;Z)Z", "isVariant", "", "variantNumber", "isVariantN", "(Lv03/t;IZ)Z", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class UniversalLoginExperimentProvider implements InterfaceC77015u {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator egTnLEvaluator;

    public UniversalLoginExperimentProvider(@NotNull TnLEvaluator egTnLEvaluator) {
        Intrinsics.checkNotNullParameter(egTnLEvaluator, "egTnLEvaluator");
        this.egTnLEvaluator = egTnLEvaluator;
    }

    private final TnLMVTValue getMVTValueFromExperiment(EnumC77014t experiment) {
        return TnLMVTValue.INSTANCE.fromExperimentId(experiment.getExperimentId());
    }

    @Override // v03.InterfaceC77015u
    public boolean isControl(@NotNull EnumC77014t experiment, boolean shouldReport) {
        Intrinsics.checkNotNullParameter(experiment, "experiment");
        TnLMVTValue mVTValueFromExperiment = getMVTValueFromExperiment(experiment);
        if (mVTValueFromExperiment != null) {
            return this.egTnLEvaluator.isControl(mVTValueFromExperiment, shouldReport);
        }
        return true;
    }

    @Override // v03.InterfaceC77015u
    public boolean isVariant(@NotNull EnumC77014t experiment, boolean shouldReport) {
        Intrinsics.checkNotNullParameter(experiment, "experiment");
        TnLMVTValue mVTValueFromExperiment = getMVTValueFromExperiment(experiment);
        if (mVTValueFromExperiment != null) {
            return this.egTnLEvaluator.isVariant(mVTValueFromExperiment, shouldReport);
        }
        return false;
    }

    public boolean isVariantN(@NotNull EnumC77014t experiment, int variantNumber, boolean shouldReport) {
        Intrinsics.checkNotNullParameter(experiment, "experiment");
        TnLMVTValue mVTValueFromExperiment = getMVTValueFromExperiment(experiment);
        if (mVTValueFromExperiment != null) {
            return this.egTnLEvaluator.isVariantNth(mVTValueFromExperiment, variantNumber, shouldReport);
        }
        return false;
    }

    public void report(@NotNull EnumC77014t experiment) {
        Intrinsics.checkNotNullParameter(experiment, "experiment");
        TnLMVTValue mVTValueFromExperiment = getMVTValueFromExperiment(experiment);
        if (mVTValueFromExperiment != null) {
            this.egTnLEvaluator.report(mVTValueFromExperiment);
        }
    }
}
