package com.expedia.bookings.tnl;

import com.expedia.bookings.utils.DateTimeSource;
import com.expedia.mobile.egtnl.bucket.ExperimentEvaluator;
import com.expedia.mobile.egtnl.bucket.android.ExperimentApplication;
import com.expedia.mobile.egtnl.bucket.android.InitializationCallback;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xt3.InterfaceC83974a;

/* compiled from: TnLSDKAdapter.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001BG\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0015¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0015¢\u0006\u0004\b\u001d\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u0018¢\u0006\u0004\b\u001e\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\"R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010#R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010$R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010%R\u0016\u0010&\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/tnl/TnLSdkAdapter;", "", "Lcom/expedia/bookings/tnl/ExperimentsProvider;", "experimentsProvider", "Lcom/expedia/mobile/egtnl/bucket/android/InitializationCallback;", "initializationCallback", "Lcom/expedia/bookings/tnl/EvaluationContextProvider;", "evaluationContextProvider", "Lcom/expedia/bookings/tnl/ExperimentOverridesCacher;", "experimentOverridesCacher", "Lcom/expedia/bookings/utils/DateTimeSource;", "dateTimeSource", "Lxt3/a;", "Lcom/expedia/mobile/egtnl/bucket/android/ExperimentApplication;", "experimentApplicationProvider", "Lcom/expedia/bookings/tnl/TnLExperimentCache;", "tnLExperimentCache", "<init>", "(Lcom/expedia/bookings/tnl/ExperimentsProvider;Lcom/expedia/mobile/egtnl/bucket/android/InitializationCallback;Lcom/expedia/bookings/tnl/EvaluationContextProvider;Lcom/expedia/bookings/tnl/ExperimentOverridesCacher;Lcom/expedia/bookings/utils/DateTimeSource;Lxt3/a;Lcom/expedia/bookings/tnl/TnLExperimentCache;)V", "", "name", "", "internalInitEvaluator", "(Ljava/lang/String;)V", "Lcom/expedia/mobile/egtnl/bucket/ExperimentEvaluator;", "internalGetEvaluator", "()Lcom/expedia/mobile/egtnl/bucket/ExperimentEvaluator;", "initEvaluator", "()V", "updateOverrides", "getEvaluator", "Lcom/expedia/bookings/tnl/ExperimentsProvider;", "Lcom/expedia/mobile/egtnl/bucket/android/InitializationCallback;", "Lcom/expedia/bookings/tnl/EvaluationContextProvider;", "Lcom/expedia/bookings/tnl/ExperimentOverridesCacher;", "Lcom/expedia/bookings/utils/DateTimeSource;", "Lxt3/a;", "Lcom/expedia/bookings/tnl/TnLExperimentCache;", "experimentEvaluator", "Lcom/expedia/mobile/egtnl/bucket/ExperimentEvaluator;", "lock", "Ljava/lang/Object;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class TnLSdkAdapter {

    @NotNull
    private final DateTimeSource dateTimeSource;

    @NotNull
    private final EvaluationContextProvider evaluationContextProvider;

    @NotNull
    private final InterfaceC83974a<ExperimentApplication> experimentApplicationProvider;
    private ExperimentEvaluator experimentEvaluator;

    @NotNull
    private final ExperimentOverridesCacher experimentOverridesCacher;

    @NotNull
    private final ExperimentsProvider experimentsProvider;

    @NotNull
    private final InitializationCallback initializationCallback;

    @NotNull
    private final Object lock;

    @NotNull
    private final TnLExperimentCache tnLExperimentCache;

    public TnLSdkAdapter(@NotNull ExperimentsProvider experimentsProvider, @NotNull InitializationCallback initializationCallback, @NotNull EvaluationContextProvider evaluationContextProvider, @NotNull ExperimentOverridesCacher experimentOverridesCacher, @NotNull DateTimeSource dateTimeSource, @NotNull InterfaceC83974a<ExperimentApplication> experimentApplicationProvider, @NotNull TnLExperimentCache tnLExperimentCache) {
        Intrinsics.checkNotNullParameter(experimentsProvider, "experimentsProvider");
        Intrinsics.checkNotNullParameter(initializationCallback, "initializationCallback");
        Intrinsics.checkNotNullParameter(evaluationContextProvider, "evaluationContextProvider");
        Intrinsics.checkNotNullParameter(experimentOverridesCacher, "experimentOverridesCacher");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Intrinsics.checkNotNullParameter(experimentApplicationProvider, "experimentApplicationProvider");
        Intrinsics.checkNotNullParameter(tnLExperimentCache, "tnLExperimentCache");
        this.experimentsProvider = experimentsProvider;
        this.initializationCallback = initializationCallback;
        this.evaluationContextProvider = evaluationContextProvider;
        this.experimentOverridesCacher = experimentOverridesCacher;
        this.dateTimeSource = dateTimeSource;
        this.experimentApplicationProvider = experimentApplicationProvider;
        this.tnLExperimentCache = tnLExperimentCache;
        this.lock = new Object();
    }

    private final ExperimentEvaluator internalGetEvaluator() {
        if (this.experimentEvaluator == null) {
            synchronized (this.lock) {
                try {
                    if (this.experimentEvaluator == null) {
                        internalInitEvaluator$default(this, null, 1, null);
                    }
                    Unit unit = Unit.f159932a;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        ExperimentEvaluator experimentEvaluator = this.experimentEvaluator;
        if (experimentEvaluator != null) {
            return experimentEvaluator;
        }
        Intrinsics.m123828w("experimentEvaluator");
        return null;
    }

    private final void internalInitEvaluator(String name) throws NoSuchFieldException, SecurityException {
        Map<String, String> mapFetchOverrides = this.experimentOverridesCacher.fetchOverrides();
        ArrayList arrayList = new ArrayList(mapFetchOverrides.size());
        for (Map.Entry<String, String> entry : mapFetchOverrides.entrySet()) {
            arrayList.add(((Object) entry.getKey()) + "|-1|" + ((Object) entry.getValue()));
        }
        String strE0 = CollectionsKt.m123302E0(arrayList, ";", null, null, 0, null, null, 62, null);
        ExperimentApplication experimentApplication = this.experimentApplicationProvider.get();
        Map<String, List<Long>> mapProvideDuaidToExperimentMap = this.experimentsProvider.provideDuaidToExperimentMap();
        Map<String, String> mapBuild = this.evaluationContextProvider.build();
        TnLExperimentCache tnLExperimentCache = this.tnLExperimentCache;
        Intrinsics.m123813h(tnLExperimentCache, "null cannot be cast to non-null type com.expedia.mobile.egtnl.bucket.ExperimentLogger");
        this.experimentEvaluator = experimentApplication.getExperimentEvaluator(name, mapProvideDuaidToExperimentMap, strE0, mapBuild, C41063f.m123533t(tnLExperimentCache), this.initializationCallback);
    }

    public static /* synthetic */ void internalInitEvaluator$default(TnLSdkAdapter tnLSdkAdapter, String str, int i14, Object obj) throws NoSuchFieldException, SecurityException {
        if ((i14 & 1) != 0) {
            str = null;
        }
        tnLSdkAdapter.internalInitEvaluator(str);
    }

    @NotNull
    public final ExperimentEvaluator getEvaluator() {
        return internalGetEvaluator();
    }

    public final void initEvaluator() {
        getEvaluator();
    }

    public final void updateOverrides() throws NoSuchFieldException, SecurityException {
        internalInitEvaluator(String.valueOf(this.dateTimeSource.instant().toEpochMilli()));
    }
}
