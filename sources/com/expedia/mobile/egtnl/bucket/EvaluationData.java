package com.expedia.mobile.egtnl.bucket;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EvaluationData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003JO\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\u0006\u0010#\u001a\u00020 J\t\u0010$\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014¨\u0006%"}, m122960d2 = {"Lcom/expedia/mobile/egtnl/bucket/EvaluationData;", "", "bucketValue", "", "instanceId", "", "experimentId", "entityTypeName", "", "entityId", "calculationType", "runTypeId", "(IJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getBucketValue", "()I", "getCalculationType", "()Ljava/lang/String;", "getEntityId", "getEntityTypeName", "getExperimentId", "()J", "getInstanceId", "getRunTypeId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "shouldBeLogged", "toString", "egtnl-bucket-android_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class EvaluationData {
    private final int bucketValue;

    @NotNull
    private final String calculationType;

    @NotNull
    private final String entityId;

    @NotNull
    private final String entityTypeName;
    private final long experimentId;
    private final long instanceId;
    private final long runTypeId;

    public EvaluationData(int i14, long j14, long j15, @NotNull String entityTypeName, @NotNull String entityId, @NotNull String calculationType, long j16) {
        Intrinsics.checkNotNullParameter(entityTypeName, "entityTypeName");
        Intrinsics.checkNotNullParameter(entityId, "entityId");
        Intrinsics.checkNotNullParameter(calculationType, "calculationType");
        this.bucketValue = i14;
        this.instanceId = j14;
        this.experimentId = j15;
        this.entityTypeName = entityTypeName;
        this.entityId = entityId;
        this.calculationType = calculationType;
        this.runTypeId = j16;
    }

    public static /* synthetic */ EvaluationData copy$default(EvaluationData evaluationData, int i14, long j14, long j15, String str, String str2, String str3, long j16, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = evaluationData.bucketValue;
        }
        if ((i15 & 2) != 0) {
            j14 = evaluationData.instanceId;
        }
        if ((i15 & 4) != 0) {
            j15 = evaluationData.experimentId;
        }
        if ((i15 & 8) != 0) {
            str = evaluationData.entityTypeName;
        }
        if ((i15 & 16) != 0) {
            str2 = evaluationData.entityId;
        }
        if ((i15 & 32) != 0) {
            str3 = evaluationData.calculationType;
        }
        if ((i15 & 64) != 0) {
            j16 = evaluationData.runTypeId;
        }
        String str4 = str3;
        String str5 = str;
        long j17 = j15;
        return evaluationData.copy(i14, j14, j17, str5, str2, str4, j16);
    }

    /* renamed from: component1, reason: from getter */
    public final int getBucketValue() {
        return this.bucketValue;
    }

    /* renamed from: component2, reason: from getter */
    public final long getInstanceId() {
        return this.instanceId;
    }

    /* renamed from: component3, reason: from getter */
    public final long getExperimentId() {
        return this.experimentId;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getEntityTypeName() {
        return this.entityTypeName;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getEntityId() {
        return this.entityId;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getCalculationType() {
        return this.calculationType;
    }

    /* renamed from: component7, reason: from getter */
    public final long getRunTypeId() {
        return this.runTypeId;
    }

    @NotNull
    public final EvaluationData copy(int bucketValue, long instanceId, long experimentId, @NotNull String entityTypeName, @NotNull String entityId, @NotNull String calculationType, long runTypeId) {
        Intrinsics.checkNotNullParameter(entityTypeName, "entityTypeName");
        Intrinsics.checkNotNullParameter(entityId, "entityId");
        Intrinsics.checkNotNullParameter(calculationType, "calculationType");
        return new EvaluationData(bucketValue, instanceId, experimentId, entityTypeName, entityId, calculationType, runTypeId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EvaluationData)) {
            return false;
        }
        EvaluationData evaluationData = (EvaluationData) other;
        return this.bucketValue == evaluationData.bucketValue && this.instanceId == evaluationData.instanceId && this.experimentId == evaluationData.experimentId && Intrinsics.m123810e(this.entityTypeName, evaluationData.entityTypeName) && Intrinsics.m123810e(this.entityId, evaluationData.entityId) && Intrinsics.m123810e(this.calculationType, evaluationData.calculationType) && this.runTypeId == evaluationData.runTypeId;
    }

    public final int getBucketValue() {
        return this.bucketValue;
    }

    @NotNull
    public final String getCalculationType() {
        return this.calculationType;
    }

    @NotNull
    public final String getEntityId() {
        return this.entityId;
    }

    @NotNull
    public final String getEntityTypeName() {
        return this.entityTypeName;
    }

    public final long getExperimentId() {
        return this.experimentId;
    }

    public final long getInstanceId() {
        return this.instanceId;
    }

    public final long getRunTypeId() {
        return this.runTypeId;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.bucketValue) * 31) + Long.hashCode(this.instanceId)) * 31) + Long.hashCode(this.experimentId)) * 31) + this.entityTypeName.hashCode()) * 31) + this.entityId.hashCode()) * 31) + this.calculationType.hashCode()) * 31) + Long.hashCode(this.runTypeId);
    }

    public final boolean shouldBeLogged() {
        return this.runTypeId == 3 && !Intrinsics.m123810e(this.calculationType, "F");
    }

    @NotNull
    public String toString() {
        return "EvaluationData(bucketValue=" + this.bucketValue + ", instanceId=" + this.instanceId + ", experimentId=" + this.experimentId + ", entityTypeName=" + this.entityTypeName + ", entityId=" + this.entityId + ", calculationType=" + this.calculationType + ", runTypeId=" + this.runTypeId + ")";
    }
}
