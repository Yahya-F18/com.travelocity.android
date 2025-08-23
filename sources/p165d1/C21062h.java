package p165d1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import p437n2.C53612b;

/* compiled from: Offset.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\f\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a*\u0010\t\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\"\u001e\u0010\u0010\u001a\u00020\u000b*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r\"\u001e\u0010\u0013\u001a\u00020\u000b*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\r\"\u001e\u0010\u0016\u001a\u00020\u000b*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0014\u0010\r\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0017"}, m122960d2 = {"", "x", "y", "Ld1/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FF)J", "start", "stop", "fraction", "e", "(JJF)J", "", "b", "(J)Z", "isFinite-k-4lQ0M$annotations", "(J)V", "isFinite", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "isSpecified-k-4lQ0M$annotations", "isSpecified", "d", "isUnspecified-k-4lQ0M$annotations", "isUnspecified", "ui-geometry_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: d1.h */
/* loaded from: classes.dex */
public final class C21062h {
    /* renamed from: a */
    public static final long m61909a(float f14, float f15) {
        return C21061g.m61888e((Float.floatToRawIntBits(f15) & 4294967295L) | (Float.floatToRawIntBits(f14) << 32));
    }

    /* renamed from: b */
    public static final boolean m61910b(long j14) {
        long j15 = (j14 & 9187343241974906880L) ^ 9187343241974906880L;
        return (((~j15) & (j15 - 4294967297L)) & (-9223372034707292160L)) == 0;
    }

    /* renamed from: c */
    public static final boolean m61911c(long j14) {
        return (j14 & 9223372034707292159L) != 9205357640488583168L;
    }

    /* renamed from: d */
    public static final boolean m61912d(long j14) {
        return (j14 & 9223372034707292159L) == 9205357640488583168L;
    }

    /* renamed from: e */
    public static final long m61913e(long j14, long j15, float f14) {
        float fM168073b = C53612b.m168073b(Float.intBitsToFloat((int) (j14 >> 32)), Float.intBitsToFloat((int) (j15 >> 32)), f14);
        float fM168073b2 = C53612b.m168073b(Float.intBitsToFloat((int) (j14 & 4294967295L)), Float.intBitsToFloat((int) (j15 & 4294967295L)), f14);
        return C21061g.m61888e((Float.floatToRawIntBits(fM168073b) << 32) | (Float.floatToRawIntBits(fM168073b2) & 4294967295L));
    }
}
