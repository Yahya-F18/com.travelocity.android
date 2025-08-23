package p501p1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HitTestResult.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0083@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\r\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0011\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0012"}, m122960d2 = {"Lp1/n;", "", "", "packedValue", "b", "(J)J", "other", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JJ)I", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(J)F", "distance", "", "d", "(J)Z", "isInLayer", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
@SourceDebugExtension
/* renamed from: p1.n */
/* loaded from: classes.dex */
public final class C59287n {
    /* renamed from: a */
    public static final int m185372a(long j14, long j15) {
        boolean zM185375d = m185375d(j14);
        return zM185375d != m185375d(j15) ? zM185375d ? -1 : 1 : (int) Math.signum(m185374c(j14) - m185374c(j15));
    }

    /* renamed from: c */
    public static final float m185374c(long j14) {
        return Float.intBitsToFloat((int) (j14 >> 32));
    }

    /* renamed from: d */
    public static final boolean m185375d(long j14) {
        return ((int) (j14 & 4294967295L)) != 0;
    }

    /* renamed from: b */
    public static long m185373b(long j14) {
        return j14;
    }
}
