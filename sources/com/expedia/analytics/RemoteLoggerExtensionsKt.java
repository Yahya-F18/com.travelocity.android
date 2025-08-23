package com.expedia.analytics;

import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.android.foundation.remotelogger.model.GlobalProperties;
import com.expedia.bookings.androidcommon.remotelogger.ExpediaGlobalProperties;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.mobile.egtnl.bucket.EvaluationData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.C41082y;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: RemoteLoggerExtensions.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a+\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006\"\u00020\u0007¢\u0006\u0002\u0010\b\u001a*\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002\u001a$\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002\u001a\u0012\u0010\u0015\u001a\u00020\u0014*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0011\u001a\u001e\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u0018*\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u0011¨\u0006\u001a"}, m122960d2 = {"addExperimentsToGlobalPropertiesIfRunning", "", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "tnlEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "experiments", "", "Lcom/expedia/bookings/data/tnl/TnLMVTValue;", "(Lcom/expedia/android/foundation/remotelogger/RemoteLogger;Lcom/expedia/bookings/tnl/TnLEvaluator;[Lcom/expedia/bookings/data/tnl/TnLMVTValue;)V", "getUpdatedRunningExperimentIdToEvaluationResult", "", "", "Lcom/expedia/bookings/androidcommon/remotelogger/ExpediaGlobalProperties$Experiments$EvaluationResult;", "globalProperties", "Lcom/expedia/bookings/androidcommon/remotelogger/ExpediaGlobalProperties;", "runningExperimentsEvaluationData", "", "Lcom/expedia/mobile/egtnl/bucket/EvaluationData;", "getUpdatedRunningExperiments", "", "Lcom/expedia/bookings/androidcommon/remotelogger/ExpediaGlobalProperties$Experiment;", "fromEvaluationData", "Lcom/expedia/bookings/androidcommon/remotelogger/ExpediaGlobalProperties$Experiment$Companion;", "evaluationData", "Lkotlin/Pair;", "Lcom/expedia/bookings/androidcommon/remotelogger/ExpediaGlobalProperties$Experiments$Companion;", "analytics_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class RemoteLoggerExtensionsKt {
    public static final void addExperimentsToGlobalPropertiesIfRunning(@NotNull RemoteLogger remoteLogger, @NotNull TnLEvaluator tnlEvaluator, @NotNull TnLMVTValue... experiments) {
        Intrinsics.checkNotNullParameter(remoteLogger, "<this>");
        Intrinsics.checkNotNullParameter(tnlEvaluator, "tnlEvaluator");
        Intrinsics.checkNotNullParameter(experiments, "experiments");
        GlobalProperties globalProperties = remoteLogger.getGlobalProperties();
        if (globalProperties instanceof ExpediaGlobalProperties) {
            ArrayList arrayList = new ArrayList(experiments.length);
            for (TnLMVTValue tnLMVTValue : experiments) {
                arrayList.add(TnLEvaluator.DefaultImpls.getEvaluationData$default(tnlEvaluator, tnLMVTValue, false, 2, null));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((EvaluationData) obj).getInstanceId() > 0) {
                    arrayList2.add(obj);
                }
            }
            ExpediaGlobalProperties expediaGlobalProperties = (ExpediaGlobalProperties) globalProperties;
            ExpediaGlobalProperties expediaGlobalPropertiesCopy$default = ExpediaGlobalProperties.copy$default(expediaGlobalProperties, null, null, getUpdatedRunningExperiments(expediaGlobalProperties, arrayList2), new ExpediaGlobalProperties.Experiments(getUpdatedRunningExperimentIdToEvaluationResult(expediaGlobalProperties, arrayList2)), 3, null);
            expediaGlobalPropertiesCopy$default.setApp(globalProperties.getApp());
            expediaGlobalPropertiesCopy$default.setDevice(globalProperties.getDevice());
            expediaGlobalPropertiesCopy$default.setRemoteLoggerSdk(globalProperties.getRemoteLoggerSdk());
            remoteLogger.updateGlobalProperties(expediaGlobalPropertiesCopy$default);
        }
    }

    @NotNull
    public static final ExpediaGlobalProperties.Experiment fromEvaluationData(@NotNull ExpediaGlobalProperties.Experiment.Companion companion, @NotNull EvaluationData evaluationData) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(evaluationData, "evaluationData");
        return new ExpediaGlobalProperties.Experiment(evaluationData.getExperimentId(), evaluationData.getInstanceId(), evaluationData.getBucketValue());
    }

    private static final Map<Long, ExpediaGlobalProperties.Experiments.EvaluationResult> getUpdatedRunningExperimentIdToEvaluationResult(ExpediaGlobalProperties expediaGlobalProperties, List<EvaluationData> list) {
        Map<Long, ExpediaGlobalProperties.Experiments.EvaluationResult> mapM123589B = C41077t.m123589B(expediaGlobalProperties.getExperiments().getRunning());
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Pair<Long, ExpediaGlobalProperties.Experiments.EvaluationResult> pairFromEvaluationData = fromEvaluationData(ExpediaGlobalProperties.Experiments.INSTANCE, (EvaluationData) it.next());
            mapM123589B.put(pairFromEvaluationData.m122970e(), pairFromEvaluationData.m122971f());
        }
        return mapM123589B;
    }

    private static final Set<ExpediaGlobalProperties.Experiment> getUpdatedRunningExperiments(ExpediaGlobalProperties expediaGlobalProperties, List<EvaluationData> list) {
        Set setU1 = CollectionsKt.m123360u1(expediaGlobalProperties.getRunningExperiments());
        ArrayList arrayList = new ArrayList();
        for (Object obj : setU1) {
            ExpediaGlobalProperties.Experiment experiment = (ExpediaGlobalProperties.Experiment) obj;
            List<EvaluationData> list2 = list;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(Long.valueOf(((EvaluationData) it.next()).getExperimentId()));
            }
            if (!arrayList2.contains(Long.valueOf(experiment.getId()))) {
                arrayList.add(obj);
            }
        }
        Set setV1 = CollectionsKt.m123362v1(arrayList);
        List<EvaluationData> list3 = list;
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list3, 10));
        Iterator<T> it4 = list3.iterator();
        while (it4.hasNext()) {
            arrayList3.add(fromEvaluationData(ExpediaGlobalProperties.Experiment.INSTANCE, (EvaluationData) it4.next()));
        }
        return C41082y.m123637m(setV1, arrayList3);
    }

    @NotNull
    public static final Pair<Long, ExpediaGlobalProperties.Experiments.EvaluationResult> fromEvaluationData(@NotNull ExpediaGlobalProperties.Experiments.Companion companion, @NotNull EvaluationData evaluationData) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(evaluationData, "evaluationData");
        return new Pair<>(Long.valueOf(evaluationData.getExperimentId()), new ExpediaGlobalProperties.Experiments.EvaluationResult(evaluationData.getInstanceId(), evaluationData.getBucketValue()));
    }
}
