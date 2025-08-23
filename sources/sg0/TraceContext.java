package sg0;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TraceContext.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0017\u0010\u0013\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\f\u0010\u0007¨\u0006\u0014"}, m122960d2 = {"Lsg0/c;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, ReqResponseLog.KEY_TRACE_ID, "b", "spanId", "I", "samplingPriority", "dd-sdk-android-okhttp_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: sg0.c, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class TraceContext {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String traceId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String spanId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int samplingPriority;

    /* renamed from: a, reason: from getter */
    public final int getSamplingPriority() {
        return this.samplingPriority;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getSpanId() {
        return this.spanId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTraceId() {
        return this.traceId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TraceContext)) {
            return false;
        }
        TraceContext traceContext = (TraceContext) other;
        return Intrinsics.m123810e(this.traceId, traceContext.traceId) && Intrinsics.m123810e(this.spanId, traceContext.spanId) && this.samplingPriority == traceContext.samplingPriority;
    }

    public int hashCode() {
        return (((this.traceId.hashCode() * 31) + this.spanId.hashCode()) * 31) + Integer.hashCode(this.samplingPriority);
    }

    @NotNull
    public String toString() {
        return "TraceContext(traceId=" + this.traceId + ", spanId=" + this.spanId + ", samplingPriority=" + this.samplingPriority + ")";
    }
}
