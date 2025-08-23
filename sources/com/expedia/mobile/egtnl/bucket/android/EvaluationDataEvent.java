package com.expedia.mobile.egtnl.bucket.android;

import com.expedia.bookings.engagement.google.telemetry.GoogleEngageTelemetry;
import com.expedia.mobile.egtnl.bucket.EvaluationData;
import com.p063eg.clickstream.api.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EvaluationDataEvent.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004BI\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b¢\u0006\u0002\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001cJ\t\u0010%\u001a\u00020\u000bHÆ\u0003J`\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020\u0006HÖ\u0001J\t\u0010-\u001a\u00020\u000bHÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\r\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0014\u0010\u000f\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001c¨\u0006."}, m122960d2 = {"Lcom/expedia/mobile/egtnl/bucket/android/EvaluationDataEvent;", "Lcom/eg/clickstream/api/Event;", "evaluationData", "Lcom/expedia/mobile/egtnl/bucket/EvaluationData;", "(Lcom/expedia/mobile/egtnl/bucket/EvaluationData;)V", "bucket", "", "id", "", "instance_id", "entity_id", "", "entity_type", "calculation_type", "run_type", GoogleEngageTelemetry.EVENT_TYPE, "(IJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "getBucket", "()I", "getCalculation_type", "()Ljava/lang/String;", "getEntity_id", "getEntity_type", "getEvent_type", "getId", "()J", "getInstance_id", "getRun_type", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(IJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)Lcom/expedia/mobile/egtnl/bucket/android/EvaluationDataEvent;", "equals", "", "other", "", "hashCode", "toString", "egtnl-bucket-android_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class EvaluationDataEvent implements Event {
    private final int bucket;

    @NotNull
    private final String calculation_type;

    @NotNull
    private final String entity_id;

    @NotNull
    private final String entity_type;

    @NotNull
    private final String event_type;
    private final long id;
    private final long instance_id;
    private final Long run_type;

    public EvaluationDataEvent(int i14, long j14, long j15, @NotNull String entity_id, @NotNull String entity_type, @NotNull String calculation_type, Long l14, @NotNull String event_type) {
        Intrinsics.checkNotNullParameter(entity_id, "entity_id");
        Intrinsics.checkNotNullParameter(entity_type, "entity_type");
        Intrinsics.checkNotNullParameter(calculation_type, "calculation_type");
        Intrinsics.checkNotNullParameter(event_type, "event_type");
        this.bucket = i14;
        this.id = j14;
        this.instance_id = j15;
        this.entity_id = entity_id;
        this.entity_type = entity_type;
        this.calculation_type = calculation_type;
        this.run_type = l14;
        this.event_type = event_type;
    }

    public static /* synthetic */ EvaluationDataEvent copy$default(EvaluationDataEvent evaluationDataEvent, int i14, long j14, long j15, String str, String str2, String str3, Long l14, String str4, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = evaluationDataEvent.bucket;
        }
        if ((i15 & 2) != 0) {
            j14 = evaluationDataEvent.id;
        }
        if ((i15 & 4) != 0) {
            j15 = evaluationDataEvent.instance_id;
        }
        if ((i15 & 8) != 0) {
            str = evaluationDataEvent.entity_id;
        }
        if ((i15 & 16) != 0) {
            str2 = evaluationDataEvent.entity_type;
        }
        if ((i15 & 32) != 0) {
            str3 = evaluationDataEvent.calculation_type;
        }
        if ((i15 & 64) != 0) {
            l14 = evaluationDataEvent.run_type;
        }
        if ((i15 & 128) != 0) {
            str4 = evaluationDataEvent.event_type;
        }
        String str5 = str4;
        String str6 = str3;
        String str7 = str;
        long j16 = j15;
        return evaluationDataEvent.copy(i14, j14, j16, str7, str2, str6, l14, str5);
    }

    /* renamed from: component1, reason: from getter */
    public final int getBucket() {
        return this.bucket;
    }

    /* renamed from: component2, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* renamed from: component3, reason: from getter */
    public final long getInstance_id() {
        return this.instance_id;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getEntity_id() {
        return this.entity_id;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getEntity_type() {
        return this.entity_type;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getCalculation_type() {
        return this.calculation_type;
    }

    /* renamed from: component7, reason: from getter */
    public final Long getRun_type() {
        return this.run_type;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getEvent_type() {
        return this.event_type;
    }

    @NotNull
    public final EvaluationDataEvent copy(int bucket, long id4, long instance_id, @NotNull String entity_id, @NotNull String entity_type, @NotNull String calculation_type, Long run_type, @NotNull String event_type) {
        Intrinsics.checkNotNullParameter(entity_id, "entity_id");
        Intrinsics.checkNotNullParameter(entity_type, "entity_type");
        Intrinsics.checkNotNullParameter(calculation_type, "calculation_type");
        Intrinsics.checkNotNullParameter(event_type, "event_type");
        return new EvaluationDataEvent(bucket, id4, instance_id, entity_id, entity_type, calculation_type, run_type, event_type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EvaluationDataEvent)) {
            return false;
        }
        EvaluationDataEvent evaluationDataEvent = (EvaluationDataEvent) other;
        return this.bucket == evaluationDataEvent.bucket && this.id == evaluationDataEvent.id && this.instance_id == evaluationDataEvent.instance_id && Intrinsics.m123810e(this.entity_id, evaluationDataEvent.entity_id) && Intrinsics.m123810e(this.entity_type, evaluationDataEvent.entity_type) && Intrinsics.m123810e(this.calculation_type, evaluationDataEvent.calculation_type) && Intrinsics.m123810e(this.run_type, evaluationDataEvent.run_type) && Intrinsics.m123810e(this.event_type, evaluationDataEvent.event_type);
    }

    public final int getBucket() {
        return this.bucket;
    }

    @NotNull
    public final String getCalculation_type() {
        return this.calculation_type;
    }

    @NotNull
    public final String getEntity_id() {
        return this.entity_id;
    }

    @NotNull
    public final String getEntity_type() {
        return this.entity_type;
    }

    @Override // com.p063eg.clickstream.api.Event
    @NotNull
    public String getEvent_type() {
        return this.event_type;
    }

    public final long getId() {
        return this.id;
    }

    public final long getInstance_id() {
        return this.instance_id;
    }

    public final Long getRun_type() {
        return this.run_type;
    }

    public int hashCode() {
        int iHashCode = ((((((((((Integer.hashCode(this.bucket) * 31) + Long.hashCode(this.id)) * 31) + Long.hashCode(this.instance_id)) * 31) + this.entity_id.hashCode()) * 31) + this.entity_type.hashCode()) * 31) + this.calculation_type.hashCode()) * 31;
        Long l14 = this.run_type;
        return ((iHashCode + (l14 == null ? 0 : l14.hashCode())) * 31) + this.event_type.hashCode();
    }

    @NotNull
    public String toString() {
        return "EvaluationDataEvent(bucket=" + this.bucket + ", id=" + this.id + ", instance_id=" + this.instance_id + ", entity_id=" + this.entity_id + ", entity_type=" + this.entity_type + ", calculation_type=" + this.calculation_type + ", run_type=" + this.run_type + ", event_type=" + this.event_type + ")";
    }

    public /* synthetic */ EvaluationDataEvent(int i14, long j14, long j15, String str, String str2, String str3, Long l14, String str4, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, j14, j15, str, str2, str3, l14, (i15 & 128) != 0 ? "EvaluationData" : str4);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EvaluationDataEvent(@NotNull EvaluationData evaluationData) {
        this(evaluationData.getBucketValue(), evaluationData.getExperimentId(), evaluationData.getInstanceId(), evaluationData.getEntityId(), evaluationData.getEntityTypeName(), evaluationData.getCalculationType(), Long.valueOf(evaluationData.getRunTypeId()), null, 128, null);
        Intrinsics.checkNotNullParameter(evaluationData, "evaluationData");
    }
}
