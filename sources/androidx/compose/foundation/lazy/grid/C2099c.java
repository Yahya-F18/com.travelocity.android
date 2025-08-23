package androidx.compose.foundation.lazy.grid;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* compiled from: LazyGridSpan.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0013\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000b\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0014"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/c;", "", "", "packedValue", "b", "(J)J", "", PhoneLaunchActivity.TAG, "(J)Ljava/lang/String;", "", "e", "(J)I", "other", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JLjava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "d", "currentLineSpan", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
/* renamed from: androidx.compose.foundation.lazy.grid.c */
/* loaded from: classes.dex */
public final class C2099c {

    /* renamed from: a, reason: from kotlin metadata */
    public final long packedValue;

    public /* synthetic */ C2099c(long j14) {
        this.packedValue = j14;
    }

    /* renamed from: a */
    public static final /* synthetic */ C2099c m7817a(long j14) {
        return new C2099c(j14);
    }

    /* renamed from: c */
    public static boolean m7819c(long j14, Object obj) {
        return (obj instanceof C2099c) && j14 == ((C2099c) obj).getPackedValue();
    }

    /* renamed from: d */
    public static final int m7820d(long j14) {
        return (int) j14;
    }

    /* renamed from: e */
    public static int m7821e(long j14) {
        return Long.hashCode(j14);
    }

    /* renamed from: f */
    public static String m7822f(long j14) {
        return "GridItemSpan(packedValue=" + j14 + ')';
    }

    public boolean equals(Object obj) {
        return m7819c(this.packedValue, obj);
    }

    /* renamed from: g, reason: from getter */
    public final /* synthetic */ long getPackedValue() {
        return this.packedValue;
    }

    public int hashCode() {
        return m7821e(this.packedValue);
    }

    public String toString() {
        return m7822f(this.packedValue);
    }

    /* renamed from: b */
    public static long m7818b(long j14) {
        return j14;
    }
}
