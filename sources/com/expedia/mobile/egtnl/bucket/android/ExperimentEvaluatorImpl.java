package com.expedia.mobile.egtnl.bucket.android;

import android.annotation.SuppressLint;
import android.util.Log;
import androidx.annotation.NonNull;
import com.expedia.mobile.egtnl.bucket.EvaluationData;
import com.expedia.mobile.egtnl.bucket.ExperimentEvaluator;
import com.expedia.mobile.egtnl.bucket.ExperimentLogger;
import com.expedia.mobile.egtnl.bucket.android.p128db.EvaluatedExperimentDao;
import com.expedia.mobile.egtnl.bucket.android.service.EgTnlService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import js3.AbstractC37961a;
import js3.InterfaceC37962b;
import ks3.InterfaceC41706b;
import ms3.InterfaceC53123a;
import org.jetbrains.annotations.NotNull;
import wt3.C80872a;

/* loaded from: classes6.dex */
public class ExperimentEvaluatorImpl implements ExperimentEvaluator {
    private static final String TAG = "ExperimentEvaluatorImpl";
    private final Map<String, List<Long>> entityToExperimentsMap;
    private volatile Map<String, String> evaluationContext;
    private final EvaluationDataCache evaluationDataCache;
    private final String evaluationOverrides;
    private final List<ExperimentLogger> loggers;
    private final String name;
    private final EgTnlService service;

    public ExperimentEvaluatorImpl(@NonNull String str, Map<String, List<Long>> map, String str2, Map<String, String> map2, List<ExperimentLogger> list, @NonNull InitializationCallback initializationCallback, EgTnlService egTnlService, EvaluatedExperimentDao evaluatedExperimentDao) {
        initializationCallback.onSignal(Signal.DEFAULT_VALUES_INITIALIZED);
        this.name = str;
        this.entityToExperimentsMap = map;
        this.evaluationOverrides = str2;
        this.evaluationContext = map2;
        this.loggers = list;
        this.service = egTnlService;
        this.evaluationDataCache = new EvaluationDataCache(evaluatedExperimentDao, str, initializationCallback);
        downloadAndUpdateEvaluations(initializationCallback);
    }

    @SuppressLint({"CheckResult"})
    private void downloadAndUpdateEvaluations(@NonNull InitializationCallback initializationCallback) {
        AbstractC37961a.m113789b(new InterfaceC53123a() { // from class: com.expedia.mobile.egtnl.bucket.android.c
            @Override // ms3.InterfaceC53123a
            public final void run() throws Exception {
                this.f53379a.downloadToDbAndUpdateCache();
            }
        }).m113794e(C80872a.m255880a()).m113792c(C80872a.m255880a()).mo113791a(networkCompletionObserver(initializationCallback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void downloadToDbAndUpdateCache() throws Exception {
        this.evaluationDataCache.storeDbEntities(this.service.downloadToDb(this.entityToExperimentsMap, this.evaluationContext, this.evaluationOverrides, this.name));
    }

    private void log(EvaluationData evaluationData) {
        Iterator<ExperimentLogger> it = this.loggers.iterator();
        while (it.hasNext()) {
            try {
                it.next().log(evaluationData);
            } catch (Exception e14) {
                Log.e(TAG, "Exception: " + e14);
            }
        }
    }

    private InterfaceC37962b networkCompletionObserver(@NotNull final InitializationCallback initializationCallback) {
        return new InterfaceC37962b() { // from class: com.expedia.mobile.egtnl.bucket.android.ExperimentEvaluatorImpl.1
            private InterfaceC41706b disposable = null;

            @Override // js3.InterfaceC37962b
            public void onComplete() {
                initializationCallback.onSignal(Signal.NETWORK_DATA_RECEIVED);
                InterfaceC41706b interfaceC41706b = this.disposable;
                if (interfaceC41706b != null) {
                    interfaceC41706b.dispose();
                }
            }

            @Override // js3.InterfaceC37962b
            public void onError(Throwable th4) {
                Signal signal = Signal.NETWORK_DATA_FETCH_FAILED;
                signal.setThrowable(th4);
                initializationCallback.onSignal(signal);
                InterfaceC41706b interfaceC41706b = this.disposable;
                if (interfaceC41706b != null) {
                    interfaceC41706b.dispose();
                }
            }

            @Override // js3.InterfaceC37962b
            public void onSubscribe(InterfaceC41706b interfaceC41706b) {
                this.disposable = interfaceC41706b;
            }
        };
    }

    @Override // com.expedia.mobile.egtnl.bucket.ExperimentEvaluator
    public EvaluationData getExperimentEvaluation(long j14) {
        return this.evaluationDataCache.getByExperimentId(Long.valueOf(j14));
    }

    @Override // com.expedia.mobile.egtnl.bucket.ExperimentEvaluator
    public EvaluationData getExperimentEvaluationAndLog(long j14) {
        EvaluationData byExperimentId = this.evaluationDataCache.getByExperimentId(Long.valueOf(j14));
        log(byExperimentId);
        return byExperimentId;
    }

    @Override // com.expedia.mobile.egtnl.bucket.ExperimentEvaluator
    public void logExperiment(EvaluationData evaluationData) {
        log(evaluationData);
    }

    @Override // com.expedia.mobile.egtnl.bucket.ExperimentEvaluator
    public void updateEvaluationContext(Map<String, String> map, @NonNull InitializationCallback initializationCallback) {
        HashMap map2 = new HashMap(this.evaluationContext);
        map2.putAll(map);
        this.evaluationContext = map2;
        downloadAndUpdateEvaluations(initializationCallback);
    }
}
