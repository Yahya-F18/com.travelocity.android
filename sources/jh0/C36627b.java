package jh0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import cu3.C20691b;
import fh0.AbstractC27265e;
import fh0.C27269i;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import vh0.ViewEvent;

/* compiled from: SessionEndedMetric.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 )2\u00020\u0001:\u0003\u001f+\u0012B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001a\u0010\u0015J#\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001c2\u0006\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010 J%\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001c2\u0006\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u001eJ\u001b\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020#0\u001cH\u0002¢\u0006\u0004\b$\u0010%J#\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u001c2\u0006\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010\u001eJ\u001d\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001cH\u0002¢\u0006\u0004\b'\u0010%J\u001d\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001cH\u0002¢\u0006\u0004\b(\u0010%J\u001b\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020#0\u001cH\u0002¢\u0006\u0004\b)\u0010%J\u0017\u0010+\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u0002H\u0002¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010/R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u00100R \u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u000202018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00103R \u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020#018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u00103R \u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020#018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00103R\u0014\u00109\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00108R\u0018\u0010;\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010:R\u0018\u0010<\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010:R\u0016\u0010=\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u00100¨\u0006>"}, m122960d2 = {"Ljh0/b;", "", "", "sessionId", "Lfh0/i$c;", "startReason", "", "ntpOffsetAtStartMs", "", "hasTrackBackgroundEventsEnabled", "<init>", "(Ljava/lang/String;Lfh0/i$c;JZ)V", "Lvh0/e;", "rumViewEvent", "g", "(Lvh0/e;)Z", "sdkErrorKind", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)V", PhoneLaunchActivity.TAG, "()V", "Ljh0/b$b;", "missedEventType", "d", "(Ljh0/b$b;)V", "e", "ntpOffsetAtEndMs", "", "n", "(J)Ljava/util/Map;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()J", "ntpOffsetAtEnd", "j", "", "h", "()Ljava/util/Map;", "i", "m", "k", "l", Element.JSON_PROPERTY_KEY, "b", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/String;", "Lfh0/i$c;", "J", "Z", "", "Ljh0/b$c;", "Ljava/util/Map;", "trackedViewsById", "errorKindFrequencies", "missedEventCountByType", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "sessionReplaySkippedFramesCount", "Ljh0/b$c;", "firstTrackedView", "lastTrackedView", "wasStopped", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jh0.b */
/* loaded from: classes17.dex */
public final class C36627b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String sessionId;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C27269i.c startReason;

    /* renamed from: c, reason: from kotlin metadata */
    public final long ntpOffsetAtStartMs;

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean hasTrackBackgroundEventsEnabled;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Map<String, TrackedView> trackedViewsById;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Integer> errorKindFrequencies;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Map<b, Integer> missedEventCountByType;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final AtomicInteger sessionReplaySkippedFramesCount;

    /* renamed from: i, reason: from kotlin metadata */
    public TrackedView firstTrackedView;

    /* renamed from: j, reason: from kotlin metadata */
    public TrackedView lastTrackedView;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean wasStopped;

    /* compiled from: SessionEndedMetric.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0080\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Ljh0/b$b;", "", "<init>", "(Ljava/lang/String;I)V", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", PhoneLaunchActivity.TAG, "g", "h", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: jh0.b$b */
    public enum b {
        ACTION,
        RESOURCE,
        ERROR,
        LONG_TASK;


        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* compiled from: SessionEndedMetric.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ljh0/b$b$a;", "", "<init>", "()V", "Lfh0/e;", "rawEvent", "Ljh0/b$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lfh0/e;)Ljh0/b$b;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: jh0.b$b$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final b m109444a(@NotNull AbstractC27265e rawEvent) {
                Intrinsics.checkNotNullParameter(rawEvent, "rawEvent");
                if (rawEvent instanceof AbstractC27265e.AddError ? true : rawEvent instanceof AbstractC27265e.StopResourceWithError) {
                    return b.ERROR;
                }
                if (rawEvent instanceof AbstractC27265e.StartAction) {
                    return b.ACTION;
                }
                if (rawEvent instanceof AbstractC27265e.StartResource) {
                    return b.RESOURCE;
                }
                if (rawEvent instanceof AbstractC27265e.AddLongTask) {
                    return b.LONG_TASK;
                }
                return null;
            }

            public Companion() {
            }
        }
    }

    /* compiled from: SessionEndedMetric.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0013\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u0016\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Ljh0/b$c;", "", "", "viewUrl", "", "startMs", "durationNs", "", "hasReplay", "<init>", "(Ljava/lang/String;JJZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()J", "Z", "()Z", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: jh0.b$c, reason: from toString */
    public static final /* data */ class TrackedView {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String viewUrl;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final long startMs;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final long durationNs;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean hasReplay;

        public TrackedView(@NotNull String viewUrl, long j14, long j15, boolean z14) {
            Intrinsics.checkNotNullParameter(viewUrl, "viewUrl");
            this.viewUrl = viewUrl;
            this.startMs = j14;
            this.durationNs = j15;
            this.hasReplay = z14;
        }

        /* renamed from: a, reason: from getter */
        public final long getDurationNs() {
            return this.durationNs;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getHasReplay() {
            return this.hasReplay;
        }

        /* renamed from: c, reason: from getter */
        public final long getStartMs() {
            return this.startMs;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getViewUrl() {
            return this.viewUrl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackedView)) {
                return false;
            }
            TrackedView trackedView = (TrackedView) other;
            return Intrinsics.m123810e(this.viewUrl, trackedView.viewUrl) && this.startMs == trackedView.startMs && this.durationNs == trackedView.durationNs && this.hasReplay == trackedView.hasReplay;
        }

        public int hashCode() {
            return (((((this.viewUrl.hashCode() * 31) + Long.hashCode(this.startMs)) * 31) + Long.hashCode(this.durationNs)) * 31) + Boolean.hashCode(this.hasReplay);
        }

        @NotNull
        public String toString() {
            return "TrackedView(viewUrl=" + this.viewUrl + ", startMs=" + this.startMs + ", durationNs=" + this.durationNs + ", hasReplay=" + this.hasReplay + ")";
        }
    }

    /* compiled from: Comparisons.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"<anonymous>", "", "T", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jh0.b$d */
    public static final class d<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t14, T t15) {
            return C20691b.m60631d((Integer) ((Map.Entry) t15).getValue(), (Integer) ((Map.Entry) t14).getValue());
        }
    }

    public C36627b(@NotNull String sessionId, @NotNull C27269i.c startReason, long j14, boolean z14) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(startReason, "startReason");
        this.sessionId = sessionId;
        this.startReason = startReason;
        this.ntpOffsetAtStartMs = j14;
        this.hasTrackBackgroundEventsEnabled = z14;
        this.trackedViewsById = new LinkedHashMap();
        this.errorKindFrequencies = new LinkedHashMap();
        this.missedEventCountByType = new LinkedHashMap();
        this.sessionReplaySkippedFramesCount = new AtomicInteger(0);
    }

    /* renamed from: a */
    public final long m109429a() {
        TrackedView trackedView = this.lastTrackedView;
        if (trackedView == null) {
            return 0L;
        }
        TrackedView trackedView2 = this.firstTrackedView;
        Long lValueOf = trackedView2 != null ? Long.valueOf(TimeUnit.MILLISECONDS.toNanos(trackedView.getStartMs() - trackedView2.getStartMs()) + trackedView.getDurationNs()) : null;
        if (lValueOf != null) {
            return lValueOf.longValue();
        }
        return 0L;
    }

    /* renamed from: b */
    public final String m109430b(String key) {
        return new Regex("[^\\w']+").replace(key, "_");
    }

    /* renamed from: c */
    public final void m109431c(String sdkErrorKind) {
        if (sdkErrorKind == null) {
            sdkErrorKind = "Empty error kind";
        }
        Map<String, Integer> map = this.errorKindFrequencies;
        Integer num = map.get(sdkErrorKind);
        map.put(sdkErrorKind, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
    }

    /* renamed from: d */
    public final void m109432d(@NotNull b missedEventType) {
        Intrinsics.checkNotNullParameter(missedEventType, "missedEventType");
        Map<b, Integer> map = this.missedEventCountByType;
        Integer num = map.get(missedEventType);
        map.put(missedEventType, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
    }

    /* renamed from: e */
    public final void m109433e() {
        this.sessionReplaySkippedFramesCount.incrementAndGet();
    }

    /* renamed from: f */
    public final void m109434f() {
        this.wasStopped = true;
    }

    /* renamed from: g */
    public final boolean m109435g(@NotNull ViewEvent rumViewEvent) {
        String url;
        Intrinsics.checkNotNullParameter(rumViewEvent, "rumViewEvent");
        if (!Intrinsics.m123810e(rumViewEvent.getSession().getId(), this.sessionId)) {
            return false;
        }
        TrackedView trackedView = this.trackedViewsById.get(rumViewEvent.getView().getId());
        if (trackedView == null || (url = trackedView.getViewUrl()) == null) {
            url = rumViewEvent.getView().getUrl();
        }
        String str = url;
        TrackedView trackedView2 = this.trackedViewsById.get(rumViewEvent.getView().getId());
        long startMs = trackedView2 != null ? trackedView2.getStartMs() : rumViewEvent.getDate();
        long timeSpent = rumViewEvent.getView().getTimeSpent();
        Boolean hasReplay = rumViewEvent.getSession().getHasReplay();
        TrackedView trackedView3 = new TrackedView(str, startMs, timeSpent, hasReplay != null ? hasReplay.booleanValue() : false);
        this.trackedViewsById.put(rumViewEvent.getView().getId(), trackedView3);
        if (this.firstTrackedView == null) {
            this.firstTrackedView = trackedView3;
        }
        this.lastTrackedView = trackedView3;
        return true;
    }

    /* renamed from: h */
    public final Map<String, Integer> m109436h() {
        Integer num = this.missedEventCountByType.get(b.ACTION);
        Pair pairM122991a = TuplesKt.m122991a("actions", Integer.valueOf(num != null ? num.intValue() : 0));
        Integer num2 = this.missedEventCountByType.get(b.RESOURCE);
        Pair pairM122991a2 = TuplesKt.m122991a("resources", Integer.valueOf(num2 != null ? num2.intValue() : 0));
        Integer num3 = this.missedEventCountByType.get(b.ERROR);
        Pair pairM122991a3 = TuplesKt.m122991a("errors", Integer.valueOf(num3 != null ? num3.intValue() : 0));
        Integer num4 = this.missedEventCountByType.get(b.LONG_TASK);
        return C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, TuplesKt.m122991a("long_tasks", Integer.valueOf(num4 != null ? num4.intValue() : 0)));
    }

    /* renamed from: i */
    public final Map<String, Long> m109437i(long ntpOffsetAtEnd) {
        return C41077t.m123594n(TuplesKt.m122991a("at_start", Long.valueOf(this.ntpOffsetAtStartMs)), TuplesKt.m122991a("at_end", Long.valueOf(ntpOffsetAtEnd)));
    }

    /* renamed from: j */
    public final Map<String, Object> m109438j(long ntpOffsetAtEnd) {
        return C41077t.m123594n(TuplesKt.m122991a("process_type", "app"), TuplesKt.m122991a("precondition", this.startReason.getAsString()), TuplesKt.m122991a(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, Long.valueOf(m109429a())), TuplesKt.m122991a("was_stopped", Boolean.valueOf(this.wasStopped)), TuplesKt.m122991a("views_count", m109441m()), TuplesKt.m122991a("sdk_errors_count", m109439k()), TuplesKt.m122991a("no_view_events_count", m109436h()), TuplesKt.m122991a("has_background_events_tracking_enabled", Boolean.valueOf(this.hasTrackBackgroundEventsEnabled)), TuplesKt.m122991a("ntp_offset", m109437i(ntpOffsetAtEnd)), TuplesKt.m122991a("sr_skipped_frames_count", Integer.valueOf(this.sessionReplaySkippedFramesCount.get())));
    }

    /* renamed from: k */
    public final Map<String, Object> m109439k() {
        return C41077t.m123594n(TuplesKt.m122991a("total", Integer.valueOf(CollectionsKt.m123334h1(this.errorKindFrequencies.values()))), TuplesKt.m122991a("by_kind", m109440l()));
    }

    /* renamed from: l */
    public final Map<String, Integer> m109440l() {
        List<Map.Entry> listSubList = CollectionsKt.m123330f1(this.errorKindFrequencies.entrySet(), new d()).subList(0, C41123b.m123974l(5, this.errorKindFrequencies.size()));
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(listSubList, 10)), 16));
        for (Map.Entry entry : listSubList) {
            Pair pairM122991a = TuplesKt.m122991a(m109430b((String) entry.getKey()), entry.getValue());
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        return linkedHashMap;
    }

    /* renamed from: m */
    public final Map<String, Object> m109441m() {
        int i14;
        int i15;
        Pair pairM122991a = TuplesKt.m122991a("total", Integer.valueOf(this.trackedViewsById.size()));
        Collection<TrackedView> collectionValues = this.trackedViewsById.values();
        int i16 = 0;
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            i14 = 0;
        } else {
            Iterator<T> it = collectionValues.iterator();
            i14 = 0;
            while (it.hasNext()) {
                if (Intrinsics.m123810e(((TrackedView) it.next()).getViewUrl(), "com/datadog/background/view") && (i14 = i14 + 1) < 0) {
                    C41063f.m123536w();
                }
            }
        }
        Pair pairM122991a2 = TuplesKt.m122991a("background", Integer.valueOf(i14));
        Collection<TrackedView> collectionValues2 = this.trackedViewsById.values();
        if ((collectionValues2 instanceof Collection) && collectionValues2.isEmpty()) {
            i15 = 0;
        } else {
            Iterator<T> it4 = collectionValues2.iterator();
            i15 = 0;
            while (it4.hasNext()) {
                if (Intrinsics.m123810e(((TrackedView) it4.next()).getViewUrl(), "com/datadog/application-launch/view") && (i15 = i15 + 1) < 0) {
                    C41063f.m123536w();
                }
            }
        }
        Pair pairM122991a3 = TuplesKt.m122991a("app_launch", Integer.valueOf(i15));
        Collection<TrackedView> collectionValues3 = this.trackedViewsById.values();
        if (!(collectionValues3 instanceof Collection) || !collectionValues3.isEmpty()) {
            Iterator<T> it5 = collectionValues3.iterator();
            while (it5.hasNext()) {
                if (((TrackedView) it5.next()).getHasReplay() && (i16 = i16 + 1) < 0) {
                    C41063f.m123536w();
                }
            }
        }
        return C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, TuplesKt.m122991a("with_has_replay", Integer.valueOf(i16)));
    }

    @NotNull
    /* renamed from: n */
    public final Map<String, Object> m109442n(long ntpOffsetAtEndMs) {
        return C41077t.m123594n(TuplesKt.m122991a("metric_type", "rum session ended"), TuplesKt.m122991a("rse", m109438j(ntpOffsetAtEndMs)));
    }
}
