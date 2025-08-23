package com.expedia.mobile.egtnl.bucket.android.p128db;

import java.util.List;
import js3.AbstractC37965e;

/* loaded from: classes6.dex */
public interface EvaluatedExperimentDao {
    AbstractC37965e<List<EvaluatedExperimentDbEntity>> getByEvaluatorName(String str);

    void upsert(List<EvaluatedExperimentDbEntity> list);
}
