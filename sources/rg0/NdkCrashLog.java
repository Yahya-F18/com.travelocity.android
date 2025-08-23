package rg0;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19434l;
import com.google.gson.C19435m;
import com.google.gson.C19436n;
import com.google.gson.JsonParseException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: NdkCrashLog.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0080\b\u0018\u0000 #2\u00020\u0001:\u0001\u0015B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010\u001f\u001a\u0004\b!\u0010\u000eR\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b\u0018\u0010\u000e¨\u0006$"}, m122960d2 = {"Lrg0/e;", "", "", "signal", "", "timestamp", "timeSinceAppStartMs", "", "signalName", GrowthMobileProviderImpl.MESSAGE, "stacktrace", "<init>", "(IJLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getSignal", "b", "J", "d", "()J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Long;", "()Ljava/lang/Long;", "Ljava/lang/String;", "e", "getMessage", PhoneLaunchActivity.TAG, "g", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: rg0.e, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class NdkCrashLog {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int signal;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final long timestamp;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Long timeSinceAppStartMs;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String signalName;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String message;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String stacktrace;

    /* compiled from: NdkCrashLog.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000f\u0010\n¨\u0006\u0010"}, m122960d2 = {"Lrg0/e$a;", "", "<init>", "()V", "", "jsonString", "Lrg0/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lrg0/e;", "MESSAGE_KEY_NAME", "Ljava/lang/String;", "SIGNAL_KEY_NAME", "SIGNAL_NAME_KEY_NAME", "STACKTRACE_KEY_NAME", "TIMESTAMP_KEY_NAME", "TIME_SINCE_APP_START_MS_NAME", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: rg0.e$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final NdkCrashLog m204628a(@NotNull String jsonString) throws JsonParseException, IllegalStateException {
            Intrinsics.checkNotNullParameter(jsonString, "jsonString");
            C19435m c19435mM53956k = C19436n.m53978d(jsonString).m53956k();
            int iMo53946i = c19435mM53956k.m53965D("signal").mo53946i();
            long jMo53947m = c19435mM53956k.m53965D("timestamp").mo53947m();
            AbstractC19433k abstractC19433kM53965D = c19435mM53956k.m53965D("time_since_app_start_ms");
            Long lValueOf = null;
            if (abstractC19433kM53965D != null && !(abstractC19433kM53965D instanceof C19434l)) {
                lValueOf = Long.valueOf(abstractC19433kM53965D.mo53947m());
            }
            String strMo53949o = c19435mM53956k.m53965D("signal_name").mo53949o();
            Intrinsics.checkNotNullExpressionValue(strMo53949o, "jsonObject.get(SIGNAL_NAME_KEY_NAME).asString");
            String strMo53949o2 = c19435mM53956k.m53965D(GrowthMobileProviderImpl.MESSAGE).mo53949o();
            Intrinsics.checkNotNullExpressionValue(strMo53949o2, "jsonObject.get(MESSAGE_KEY_NAME).asString");
            String strMo53949o3 = c19435mM53956k.m53965D("stacktrace").mo53949o();
            Intrinsics.checkNotNullExpressionValue(strMo53949o3, "jsonObject.get(STACKTRACE_KEY_NAME).asString");
            return new NdkCrashLog(iMo53946i, jMo53947m, lValueOf, strMo53949o, strMo53949o2, strMo53949o3);
        }

        public Companion() {
        }
    }

    public NdkCrashLog(int i14, long j14, Long l14, @NotNull String signalName, @NotNull String message, @NotNull String stacktrace) {
        Intrinsics.checkNotNullParameter(signalName, "signalName");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(stacktrace, "stacktrace");
        this.signal = i14;
        this.timestamp = j14;
        this.timeSinceAppStartMs = l14;
        this.signalName = signalName;
        this.message = message;
        this.stacktrace = stacktrace;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getSignalName() {
        return this.signalName;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getStacktrace() {
        return this.stacktrace;
    }

    /* renamed from: c, reason: from getter */
    public final Long getTimeSinceAppStartMs() {
        return this.timeSinceAppStartMs;
    }

    /* renamed from: d, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NdkCrashLog)) {
            return false;
        }
        NdkCrashLog ndkCrashLog = (NdkCrashLog) other;
        return this.signal == ndkCrashLog.signal && this.timestamp == ndkCrashLog.timestamp && Intrinsics.m123810e(this.timeSinceAppStartMs, ndkCrashLog.timeSinceAppStartMs) && Intrinsics.m123810e(this.signalName, ndkCrashLog.signalName) && Intrinsics.m123810e(this.message, ndkCrashLog.message) && Intrinsics.m123810e(this.stacktrace, ndkCrashLog.stacktrace);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.signal) * 31) + Long.hashCode(this.timestamp)) * 31;
        Long l14 = this.timeSinceAppStartMs;
        return ((((((iHashCode + (l14 == null ? 0 : l14.hashCode())) * 31) + this.signalName.hashCode()) * 31) + this.message.hashCode()) * 31) + this.stacktrace.hashCode();
    }

    @NotNull
    public String toString() {
        return "NdkCrashLog(signal=" + this.signal + ", timestamp=" + this.timestamp + ", timeSinceAppStartMs=" + this.timeSinceAppStartMs + ", signalName=" + this.signalName + ", message=" + this.message + ", stacktrace=" + this.stacktrace + ")";
    }
}
