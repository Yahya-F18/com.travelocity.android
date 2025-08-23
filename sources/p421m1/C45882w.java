package p421m1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* compiled from: PointerEvent.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0014"}, m122960d2 = {"Lm1/w;", "", "", "value", "b", "(J)J", "", PhoneLaunchActivity.TAG, "(J)Ljava/lang/String;", "", "e", "(J)I", "other", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JLjava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "getValue", "()J", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
/* renamed from: m1.w */
/* loaded from: classes.dex */
public final class C45882w {

    /* renamed from: a, reason: from kotlin metadata */
    public final long value;

    public /* synthetic */ C45882w(long j14) {
        this.value = j14;
    }

    /* renamed from: a */
    public static final /* synthetic */ C45882w m144562a(long j14) {
        return new C45882w(j14);
    }

    /* renamed from: c */
    public static boolean m144564c(long j14, Object obj) {
        return (obj instanceof C45882w) && j14 == ((C45882w) obj).getValue();
    }

    /* renamed from: d */
    public static final boolean m144565d(long j14, long j15) {
        return j14 == j15;
    }

    /* renamed from: e */
    public static int m144566e(long j14) {
        return Long.hashCode(j14);
    }

    /* renamed from: f */
    public static String m144567f(long j14) {
        return "PointerId(value=" + j14 + ')';
    }

    public boolean equals(Object obj) {
        return m144564c(this.value, obj);
    }

    /* renamed from: g, reason: from getter */
    public final /* synthetic */ long getValue() {
        return this.value;
    }

    public int hashCode() {
        return m144566e(this.value);
    }

    public String toString() {
        return m144567f(this.value);
    }

    /* renamed from: b */
    public static long m144563b(long j14) {
        return j14;
    }
}
