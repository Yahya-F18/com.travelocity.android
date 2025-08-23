package com.expedia.mobile.egtnl.bucket.android;

import androidx.annotation.NonNull;
import com.expedia.mobile.egtnl.bucket.EvaluatedExperimentV2;
import com.expedia.mobile.egtnl.bucket.android.p128db.EvaluatedExperimentDbEntity;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.function.ToIntFunction;

/* loaded from: classes6.dex */
public class ResponseConverter {
    public static List<EvaluatedExperimentDbEntity> convertResponseToDbEntities(Map<String, Map<String, List<EvaluatedExperimentV2>>> map, Map<String, List<Long>> map2, @NonNull String str) {
        int iSum = map2.values().stream().mapToInt(new ToIntFunction() { // from class: com.expedia.mobile.egtnl.bucket.android.d
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ((List) obj).size();
            }
        }).sum();
        ArrayList arrayList = new ArrayList(iSum);
        HashSet hashSet = new HashSet(iSum);
        for (Map.Entry<String, Map<String, List<EvaluatedExperimentV2>>> entry : map.entrySet()) {
            String key = entry.getKey();
            for (Map.Entry<String, List<EvaluatedExperimentV2>> entry2 : entry.getValue().entrySet()) {
                String key2 = entry2.getKey();
                for (EvaluatedExperimentV2 evaluatedExperimentV2 : entry2.getValue()) {
                    if (!"F".equals(evaluatedExperimentV2.getCalculationType())) {
                        EvaluatedExperimentDbEntity evaluatedExperimentDbEntity = new EvaluatedExperimentDbEntity(str);
                        evaluatedExperimentDbEntity.setExperimentId(evaluatedExperimentV2.getExperimentId());
                        evaluatedExperimentDbEntity.setBucketValue(evaluatedExperimentV2.getBucketValue());
                        evaluatedExperimentDbEntity.setInstanceId(evaluatedExperimentV2.getInstanceId());
                        evaluatedExperimentDbEntity.setEntityTypeName(key2);
                        evaluatedExperimentDbEntity.setEntityId(key);
                        evaluatedExperimentDbEntity.setCalculationType(evaluatedExperimentV2.getCalculationType());
                        evaluatedExperimentDbEntity.setRunTypeId(evaluatedExperimentV2.getRunTypeId());
                        evaluatedExperimentDbEntity.setTimeMillis(System.currentTimeMillis());
                        evaluatedExperimentDbEntity.setMultiExperimentId(evaluatedExperimentV2.getMultiExperimentId());
                        arrayList.add(evaluatedExperimentDbEntity);
                        hashSet.add(Long.valueOf(evaluatedExperimentV2.getExperimentId()));
                        if (evaluatedExperimentV2.getMultiExperimentId() != null) {
                            hashSet.add(evaluatedExperimentV2.getMultiExperimentId());
                        }
                    }
                }
            }
        }
        for (Map.Entry<String, List<Long>> entry3 : map2.entrySet()) {
            String key3 = entry3.getKey();
            for (Long l14 : entry3.getValue()) {
                if (!hashSet.contains(l14)) {
                    arrayList.add(DataHelper.experimentEvaluationFailureDbEntity(key3, l14.longValue(), str));
                }
            }
        }
        return arrayList;
    }
}
