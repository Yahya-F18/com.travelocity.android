package com.expedia.mobile.egtnl.bucket.android.p128db;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.AbstractC4742k;
import androidx.room.AbstractC4758x;
import androidx.room.C4723a0;
import androidx.room.C4731e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import js3.AbstractC37965e;
import p665v7.C77325a;
import p665v7.C77326b;
import p767y7.InterfaceC84915k;

/* loaded from: classes6.dex */
public final class EvaluatedExperimentDao_Impl implements EvaluatedExperimentDao {
    private final AbstractC4758x __db;
    private final AbstractC4742k<EvaluatedExperimentDbEntity> __insertionAdapterOfEvaluatedExperimentDbEntity;

    public EvaluatedExperimentDao_Impl(@NonNull AbstractC4758x abstractC4758x) {
        this.__db = abstractC4758x;
        this.__insertionAdapterOfEvaluatedExperimentDbEntity = new AbstractC4742k<EvaluatedExperimentDbEntity>(abstractC4758x) { // from class: com.expedia.mobile.egtnl.bucket.android.db.EvaluatedExperimentDao_Impl.1
            @Override // androidx.room.AbstractC4737h0
            @NonNull
            public String createQuery() {
                return "INSERT OR REPLACE INTO `evaluated_experiment` (`evaluator_name`,`experiment_id`,`multi_experiment_id`,`bucket_value`,`instance_id`,`calculation_type`,`run_type_id`,`entity_type_name`,`entity_id`,`time_millis`) VALUES (?,?,?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.AbstractC4742k
            public void bind(@NonNull InterfaceC84915k interfaceC84915k, EvaluatedExperimentDbEntity evaluatedExperimentDbEntity) {
                if (evaluatedExperimentDbEntity.getEvaluatorName() == null) {
                    interfaceC84915k.mo22650L(1);
                } else {
                    interfaceC84915k.mo22656i(1, evaluatedExperimentDbEntity.getEvaluatorName());
                }
                interfaceC84915k.mo22648G(2, evaluatedExperimentDbEntity.getExperimentId());
                if (evaluatedExperimentDbEntity.getMultiExperimentId() == null) {
                    interfaceC84915k.mo22650L(3);
                } else {
                    interfaceC84915k.mo22648G(3, evaluatedExperimentDbEntity.getMultiExperimentId().longValue());
                }
                interfaceC84915k.mo22648G(4, evaluatedExperimentDbEntity.getBucketValue());
                interfaceC84915k.mo22648G(5, evaluatedExperimentDbEntity.getInstanceId());
                if (evaluatedExperimentDbEntity.getCalculationType() == null) {
                    interfaceC84915k.mo22650L(6);
                } else {
                    interfaceC84915k.mo22656i(6, evaluatedExperimentDbEntity.getCalculationType());
                }
                interfaceC84915k.mo22648G(7, evaluatedExperimentDbEntity.getRunTypeId());
                if (evaluatedExperimentDbEntity.getEntityTypeName() == null) {
                    interfaceC84915k.mo22650L(8);
                } else {
                    interfaceC84915k.mo22656i(8, evaluatedExperimentDbEntity.getEntityTypeName());
                }
                if (evaluatedExperimentDbEntity.getEntityId() == null) {
                    interfaceC84915k.mo22650L(9);
                } else {
                    interfaceC84915k.mo22656i(9, evaluatedExperimentDbEntity.getEntityId());
                }
                interfaceC84915k.mo22648G(10, evaluatedExperimentDbEntity.getTimeMillis());
            }
        };
    }

    @NonNull
    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.expedia.mobile.egtnl.bucket.android.p128db.EvaluatedExperimentDao
    public AbstractC37965e<List<EvaluatedExperimentDbEntity>> getByEvaluatorName(String str) {
        final C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT * FROM evaluated_experiment WHERE evaluator_name = ?", 1);
        if (str == null) {
            c4723a0M22647b.mo22650L(1);
        } else {
            c4723a0M22647b.mo22656i(1, str);
        }
        return C4731e0.m22716a(new Callable<List<EvaluatedExperimentDbEntity>>() { // from class: com.expedia.mobile.egtnl.bucket.android.db.EvaluatedExperimentDao_Impl.2
            public void finalize() {
                c4723a0M22647b.release();
            }

            @Override // java.util.concurrent.Callable
            public List<EvaluatedExperimentDbEntity> call() throws Exception {
                String str2 = null;
                Cursor cursorM242635c = C77326b.m242635c(EvaluatedExperimentDao_Impl.this.__db, c4723a0M22647b, false, null);
                try {
                    int iM242632d = C77325a.m242632d(cursorM242635c, "evaluator_name");
                    int iM242632d2 = C77325a.m242632d(cursorM242635c, "experiment_id");
                    int iM242632d3 = C77325a.m242632d(cursorM242635c, "multi_experiment_id");
                    int iM242632d4 = C77325a.m242632d(cursorM242635c, "bucket_value");
                    int iM242632d5 = C77325a.m242632d(cursorM242635c, "instance_id");
                    int iM242632d6 = C77325a.m242632d(cursorM242635c, "calculation_type");
                    int iM242632d7 = C77325a.m242632d(cursorM242635c, "run_type_id");
                    int iM242632d8 = C77325a.m242632d(cursorM242635c, "entity_type_name");
                    int iM242632d9 = C77325a.m242632d(cursorM242635c, "entity_id");
                    int iM242632d10 = C77325a.m242632d(cursorM242635c, "time_millis");
                    ArrayList arrayList = new ArrayList(cursorM242635c.getCount());
                    while (cursorM242635c.moveToNext()) {
                        EvaluatedExperimentDbEntity evaluatedExperimentDbEntity = new EvaluatedExperimentDbEntity(cursorM242635c.isNull(iM242632d) ? str2 : cursorM242635c.getString(iM242632d));
                        int i14 = iM242632d3;
                        evaluatedExperimentDbEntity.setExperimentId(cursorM242635c.getLong(iM242632d2));
                        evaluatedExperimentDbEntity.setMultiExperimentId(cursorM242635c.isNull(i14) ? null : Long.valueOf(cursorM242635c.getLong(i14)));
                        evaluatedExperimentDbEntity.setBucketValue(cursorM242635c.getInt(iM242632d4));
                        evaluatedExperimentDbEntity.setInstanceId(cursorM242635c.getLong(iM242632d5));
                        evaluatedExperimentDbEntity.setCalculationType(cursorM242635c.isNull(iM242632d6) ? null : cursorM242635c.getString(iM242632d6));
                        evaluatedExperimentDbEntity.setRunTypeId(cursorM242635c.getLong(iM242632d7));
                        evaluatedExperimentDbEntity.setEntityTypeName(cursorM242635c.isNull(iM242632d8) ? null : cursorM242635c.getString(iM242632d8));
                        evaluatedExperimentDbEntity.setEntityId(cursorM242635c.isNull(iM242632d9) ? null : cursorM242635c.getString(iM242632d9));
                        evaluatedExperimentDbEntity.setTimeMillis(cursorM242635c.getLong(iM242632d10));
                        arrayList.add(evaluatedExperimentDbEntity);
                        iM242632d3 = i14;
                        str2 = null;
                    }
                    return arrayList;
                } finally {
                    cursorM242635c.close();
                }
            }
        });
    }

    @Override // com.expedia.mobile.egtnl.bucket.android.p128db.EvaluatedExperimentDao
    public void upsert(List<EvaluatedExperimentDbEntity> list) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfEvaluatedExperimentDbEntity.insert(list);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }
}
