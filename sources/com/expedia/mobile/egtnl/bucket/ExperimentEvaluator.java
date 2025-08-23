package com.expedia.mobile.egtnl.bucket;

import com.expedia.mobile.egtnl.bucket.android.InitializationCallback;
import java.util.Map;

/* loaded from: classes6.dex */
public interface ExperimentEvaluator {
    public static final String DEFAULT_NAME = "";

    EvaluationData getExperimentEvaluation(long j14);

    EvaluationData getExperimentEvaluationAndLog(long j14);

    void logExperiment(EvaluationData evaluationData);

    void updateEvaluationContext(Map<String, String> map, InitializationCallback initializationCallback);
}
