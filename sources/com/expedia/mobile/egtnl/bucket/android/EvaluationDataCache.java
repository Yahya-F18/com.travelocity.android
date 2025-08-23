package com.expedia.mobile.egtnl.bucket.android;

import android.annotation.SuppressLint;
import com.expedia.mobile.egtnl.bucket.EvaluationData;
import com.expedia.mobile.egtnl.bucket.android.p128db.EvaluatedExperimentDao;
import com.expedia.mobile.egtnl.bucket.android.p128db.EvaluatedExperimentDbEntity;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import js3.InterfaceC37967g;
import ks3.InterfaceC41706b;
import wt3.C80872a;

/* loaded from: classes6.dex */
class EvaluationDataCache {
    private volatile Map<Long, EvaluationData> map = new HashMap();

    @SuppressLint({"CheckResult"})
    public EvaluationDataCache(EvaluatedExperimentDao evaluatedExperimentDao, String str, InitializationCallback initializationCallback) {
        evaluatedExperimentDao.getByEvaluatorName(str).m113804e(C80872a.m255880a()).m113802c(C80872a.m255880a()).mo113801a(cacheCompletionObserver(initializationCallback));
    }

    /* renamed from: a */
    public static /* synthetic */ void m44277a(Map map, EvaluatedExperimentDbEntity evaluatedExperimentDbEntity) {
        EvaluationData evaluationData = new EvaluationData(evaluatedExperimentDbEntity.getBucketValue(), evaluatedExperimentDbEntity.getInstanceId(), evaluatedExperimentDbEntity.getExperimentId(), evaluatedExperimentDbEntity.getEntityTypeName(), evaluatedExperimentDbEntity.getEntityId(), evaluatedExperimentDbEntity.getCalculationType(), evaluatedExperimentDbEntity.getRunTypeId());
        if (evaluatedExperimentDbEntity.getMultiExperimentId() != null) {
            map.put(evaluatedExperimentDbEntity.getMultiExperimentId(), evaluationData);
        } else {
            map.put(Long.valueOf(evaluatedExperimentDbEntity.getExperimentId()), evaluationData);
        }
    }

    private InterfaceC37967g<List<EvaluatedExperimentDbEntity>> cacheCompletionObserver(final InitializationCallback initializationCallback) {
        return new InterfaceC37967g<List<EvaluatedExperimentDbEntity>>() { // from class: com.expedia.mobile.egtnl.bucket.android.EvaluationDataCache.1
            private InterfaceC41706b disposable = null;

            @Override // js3.InterfaceC37967g
            public void onError(Throwable th4) {
                Signal signal = Signal.CACHE_INITIALIZATION_FAILED;
                signal.setThrowable(th4);
                initializationCallback.onSignal(signal);
                InterfaceC41706b interfaceC41706b = this.disposable;
                if (interfaceC41706b != null) {
                    interfaceC41706b.dispose();
                }
            }

            @Override // js3.InterfaceC37967g
            public void onSubscribe(InterfaceC41706b interfaceC41706b) {
                this.disposable = interfaceC41706b;
            }

            @Override // js3.InterfaceC37967g
            public void onSuccess(List<EvaluatedExperimentDbEntity> list) {
                EvaluationDataCache.this.storeDbEntities(list);
                initializationCallback.onSignal(Signal.CACHE_INITIALIZED);
                InterfaceC41706b interfaceC41706b = this.disposable;
                if (interfaceC41706b != null) {
                    interfaceC41706b.dispose();
                }
            }
        };
    }

    public EvaluationData getByExperimentId(Long l14) {
        Map<Long, EvaluationData> map = this.map;
        return map.containsKey(l14) ? map.get(l14) : DataHelper.unavailableEvaluationData(l14.longValue());
    }

    public void storeDbEntities(List<EvaluatedExperimentDbEntity> list) {
        final HashMap map = new HashMap(list.size());
        list.forEach(new Consumer() { // from class: com.expedia.mobile.egtnl.bucket.android.a
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                EvaluationDataCache.m44277a(map, (EvaluatedExperimentDbEntity) obj);
            }
        });
        this.map = map;
    }
}
