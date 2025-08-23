package qi0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WebViewNativeRumViewsCache.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0002\u000e\bB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000e\u001a\u00020\r2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lqi0/d;", "Lqi0/a;", "", "entriesTtlLimitInMs", "<init>", "(J)V", "browserEventTimestampInMs", "", "b", "(J)Ljava/lang/String;", "", "", "event", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;)V", "Lqi0/d$b;", "entry", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lqi0/d$b;)V", "d", "()V", "J", "Ljava/util/LinkedList;", "Ljava/util/LinkedList;", "getParentViewsHistoryQueue$dd_sdk_android_webview_release", "()Ljava/util/LinkedList;", "parentViewsHistoryQueue", "dd-sdk-android-webview_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: qi0.d */
/* loaded from: classes17.dex */
public final class C62436d implements InterfaceC62433a {

    /* renamed from: d */
    public static final long f248798d = TimeUnit.HOURS.toMillis(2);

    /* renamed from: a, reason: from kotlin metadata */
    public final long entriesTtlLimitInMs;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final LinkedList<ViewEntry> parentViewsHistoryQueue;

    /* compiled from: WebViewNativeRumViewsCache.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0018\u001a\u0004\b\u0012\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lqi0/d$b;", "", "", "viewId", "", "timestamp", "", "hasReplay", "<init>", "(Ljava/lang/String;JZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "J", "()J", "Z", "()Z", "dd-sdk-android-webview_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: qi0.d$b, reason: from toString */
    public static final /* data */ class ViewEntry {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String viewId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final long timestamp;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean hasReplay;

        public ViewEntry(@NotNull String viewId, long j14, boolean z14) {
            Intrinsics.checkNotNullParameter(viewId, "viewId");
            this.viewId = viewId;
            this.timestamp = j14;
            this.hasReplay = z14;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getHasReplay() {
            return this.hasReplay;
        }

        /* renamed from: b, reason: from getter */
        public final long getTimestamp() {
            return this.timestamp;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getViewId() {
            return this.viewId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ViewEntry)) {
                return false;
            }
            ViewEntry viewEntry = (ViewEntry) other;
            return Intrinsics.m123810e(this.viewId, viewEntry.viewId) && this.timestamp == viewEntry.timestamp && this.hasReplay == viewEntry.hasReplay;
        }

        public int hashCode() {
            return (((this.viewId.hashCode() * 31) + Long.hashCode(this.timestamp)) * 31) + Boolean.hashCode(this.hasReplay);
        }

        @NotNull
        public String toString() {
            return "ViewEntry(viewId=" + this.viewId + ", timestamp=" + this.timestamp + ", hasReplay=" + this.hasReplay + ")";
        }
    }

    public C62436d(long j14) {
        this.entriesTtlLimitInMs = j14;
        this.parentViewsHistoryQueue = new LinkedList<>();
    }

    @Override // qi0.InterfaceC62433a
    /* renamed from: a */
    public synchronized void mo194490a(@NotNull Map<String, ? extends Object> event) {
        try {
            Intrinsics.checkNotNullParameter(event, "event");
            Object obj = event.get("view_id");
            String str = obj instanceof String ? (String) obj : null;
            Object obj2 = event.get("view_timestamp");
            Long l14 = obj2 instanceof Long ? (Long) obj2 : null;
            Object obj3 = event.get("view_has_replay");
            Boolean bool = obj3 instanceof Boolean ? (Boolean) obj3 : null;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            if (str != null && !Intrinsics.m123810e(str, RumContext.INSTANCE.m194496a()) && l14 != null) {
                m194497c(new ViewEntry(str, l14.longValue(), zBooleanValue));
            }
            m194498d();
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // qi0.InterfaceC62433a
    /* renamed from: b */
    public synchronized String mo194491b(long browserEventTimestampInMs) {
        try {
            Iterator<ViewEntry> it = this.parentViewsHistoryQueue.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "parentViewsHistoryQueue.iterator()");
            String viewId = null;
            while (it.hasNext()) {
                ViewEntry next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "iterator.next()");
                ViewEntry viewEntry = next;
                if (viewEntry.getTimestamp() <= browserEventTimestampInMs) {
                    if (viewId == null) {
                        viewId = viewEntry.getViewId();
                    }
                    if (viewEntry.getHasReplay()) {
                        return viewEntry.getViewId();
                    }
                }
            }
            return viewId;
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: c */
    public final void m194497c(ViewEntry entry) {
        if (this.parentViewsHistoryQueue.isEmpty() || (!Intrinsics.m123810e(this.parentViewsHistoryQueue.getFirst().getViewId(), entry.getViewId()) && this.parentViewsHistoryQueue.getFirst().getTimestamp() <= entry.getTimestamp())) {
            this.parentViewsHistoryQueue.add(0, entry);
        } else if (Intrinsics.m123810e(this.parentViewsHistoryQueue.getFirst().getViewId(), entry.getViewId())) {
            if (!this.parentViewsHistoryQueue.isEmpty()) {
                this.parentViewsHistoryQueue.remove(0);
            }
            this.parentViewsHistoryQueue.add(0, entry);
        }
    }

    /* renamed from: d */
    public final void m194498d() {
        ViewEntry viewEntryPeekLast = this.parentViewsHistoryQueue.peekLast();
        while (viewEntryPeekLast != null && System.currentTimeMillis() - viewEntryPeekLast.getTimestamp() > this.entriesTtlLimitInMs) {
            this.parentViewsHistoryQueue.remove(viewEntryPeekLast);
            viewEntryPeekLast = this.parentViewsHistoryQueue.peekLast();
        }
        while (this.parentViewsHistoryQueue.size() > 30) {
            this.parentViewsHistoryQueue.remove(r0.size() - 1);
        }
    }

    public /* synthetic */ C62436d(long j14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? f248798d : j14);
    }
}
