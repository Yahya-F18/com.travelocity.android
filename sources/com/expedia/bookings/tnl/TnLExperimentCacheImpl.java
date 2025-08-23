package com.expedia.bookings.tnl;

import com.expedia.mobile.egtnl.bucket.EvaluationData;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TnLExperimentCache.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0014\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/tnl/TnLExperimentCacheImpl;", "Lcom/expedia/bookings/tnl/TnLExperimentCache;", "<init>", "()V", "experimentMap", "", "", "", "log", "", "evaluationData", "Lcom/expedia/mobile/egtnl/bucket/EvaluationData;", "getEvaluatedExperiments", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TnLExperimentCacheImpl implements TnLExperimentCache {

    @NotNull
    private Map<Long, Integer> experimentMap = new HashMap();

    @Override // com.expedia.bookings.tnl.TnLExperimentCache
    @NotNull
    public Map<Long, Integer> getEvaluatedExperiments() {
        HashMap map = new HashMap();
        map.putAll(this.experimentMap);
        return map;
    }

    @Override // com.expedia.mobile.egtnl.bucket.ExperimentLogger
    public void log(EvaluationData evaluationData) {
        if (evaluationData != null) {
            this.experimentMap.put(Long.valueOf(evaluationData.getExperimentId()), Integer.valueOf(evaluationData.getBucketValue()));
        }
    }
}
