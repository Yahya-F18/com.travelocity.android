package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: AnimationSpec.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\b\u0087@\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\r\u0088\u0001\t\u0092\u0001\u00020\b¨\u0006\u000e"}, m122960d2 = {"Lv/r1;", "", "", "offsetMillis", "Lv/s1;", "offsetType", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(II)J", "", "value", "b", "(J)J", "e", "(J)I", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
/* renamed from: v.r1 */
/* loaded from: classes.dex */
public final class C76948r1 {
    /* renamed from: a */
    public static long m241088a(int i14, int i15) {
        return m241089b(i14 * i15);
    }

    /* renamed from: c */
    public static /* synthetic */ long m241090c(int i14, int i15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i16 & 2) != 0) {
            i15 = C76951s1.INSTANCE.m241096a();
        }
        return m241088a(i14, i15);
    }

    /* renamed from: d */
    public static final boolean m241091d(long j14, long j15) {
        return j14 == j15;
    }

    /* renamed from: e */
    public static int m241092e(long j14) {
        return Long.hashCode(j14);
    }

    /* renamed from: b */
    public static long m241089b(long j14) {
        return j14;
    }
}
