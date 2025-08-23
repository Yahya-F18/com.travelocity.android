package com.expedia.analytics.legacy.uisprime;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISPrimeAbacusMetrics.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006 "}, m122960d2 = {"Lcom/expedia/analytics/legacy/uisprime/UISPrimeAbacusMetrics;", "", "experimentId", "", "instanceId", "bucketValue", "entityId", "", "entityTypeId", "calculationType", "<init>", "(IIILjava/lang/String;ILjava/lang/String;)V", "getExperimentId", "()I", "getInstanceId", "getBucketValue", "getEntityId", "()Ljava/lang/String;", "getEntityTypeId", "getCalculationType", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class UISPrimeAbacusMetrics {
    private final int bucketValue;

    @NotNull
    private final String calculationType;

    @NotNull
    private final String entityId;
    private final int entityTypeId;
    private final int experimentId;
    private final int instanceId;

    public UISPrimeAbacusMetrics(int i14, int i15, int i16, @NotNull String entityId, int i17, @NotNull String calculationType) {
        Intrinsics.checkNotNullParameter(entityId, "entityId");
        Intrinsics.checkNotNullParameter(calculationType, "calculationType");
        this.experimentId = i14;
        this.instanceId = i15;
        this.bucketValue = i16;
        this.entityId = entityId;
        this.entityTypeId = i17;
        this.calculationType = calculationType;
    }

    public static /* synthetic */ UISPrimeAbacusMetrics copy$default(UISPrimeAbacusMetrics uISPrimeAbacusMetrics, int i14, int i15, int i16, String str, int i17, String str2, int i18, Object obj) {
        if ((i18 & 1) != 0) {
            i14 = uISPrimeAbacusMetrics.experimentId;
        }
        if ((i18 & 2) != 0) {
            i15 = uISPrimeAbacusMetrics.instanceId;
        }
        if ((i18 & 4) != 0) {
            i16 = uISPrimeAbacusMetrics.bucketValue;
        }
        if ((i18 & 8) != 0) {
            str = uISPrimeAbacusMetrics.entityId;
        }
        if ((i18 & 16) != 0) {
            i17 = uISPrimeAbacusMetrics.entityTypeId;
        }
        if ((i18 & 32) != 0) {
            str2 = uISPrimeAbacusMetrics.calculationType;
        }
        int i19 = i17;
        String str3 = str2;
        return uISPrimeAbacusMetrics.copy(i14, i15, i16, str, i19, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getExperimentId() {
        return this.experimentId;
    }

    /* renamed from: component2, reason: from getter */
    public final int getInstanceId() {
        return this.instanceId;
    }

    /* renamed from: component3, reason: from getter */
    public final int getBucketValue() {
        return this.bucketValue;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getEntityId() {
        return this.entityId;
    }

    /* renamed from: component5, reason: from getter */
    public final int getEntityTypeId() {
        return this.entityTypeId;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getCalculationType() {
        return this.calculationType;
    }

    @NotNull
    public final UISPrimeAbacusMetrics copy(int experimentId, int instanceId, int bucketValue, @NotNull String entityId, int entityTypeId, @NotNull String calculationType) {
        Intrinsics.checkNotNullParameter(entityId, "entityId");
        Intrinsics.checkNotNullParameter(calculationType, "calculationType");
        return new UISPrimeAbacusMetrics(experimentId, instanceId, bucketValue, entityId, entityTypeId, calculationType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UISPrimeAbacusMetrics)) {
            return false;
        }
        UISPrimeAbacusMetrics uISPrimeAbacusMetrics = (UISPrimeAbacusMetrics) other;
        return this.experimentId == uISPrimeAbacusMetrics.experimentId && this.instanceId == uISPrimeAbacusMetrics.instanceId && this.bucketValue == uISPrimeAbacusMetrics.bucketValue && Intrinsics.m123810e(this.entityId, uISPrimeAbacusMetrics.entityId) && this.entityTypeId == uISPrimeAbacusMetrics.entityTypeId && Intrinsics.m123810e(this.calculationType, uISPrimeAbacusMetrics.calculationType);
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

    public final int getEntityTypeId() {
        return this.entityTypeId;
    }

    public final int getExperimentId() {
        return this.experimentId;
    }

    public final int getInstanceId() {
        return this.instanceId;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.experimentId) * 31) + Integer.hashCode(this.instanceId)) * 31) + Integer.hashCode(this.bucketValue)) * 31) + this.entityId.hashCode()) * 31) + Integer.hashCode(this.entityTypeId)) * 31) + this.calculationType.hashCode();
    }

    @NotNull
    public String toString() {
        return "UISPrimeAbacusMetrics(experimentId=" + this.experimentId + ", instanceId=" + this.instanceId + ", bucketValue=" + this.bucketValue + ", entityId=" + this.entityId + ", entityTypeId=" + this.entityTypeId + ", calculationType=" + this.calculationType + ")";
    }

    public /* synthetic */ UISPrimeAbacusMetrics(int i14, int i15, int i16, String str, int i17, String str2, int i18, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, i15, i16, str, (i18 & 16) != 0 ? 1 : i17, (i18 & 32) != 0 ? "B" : str2);
    }
}
