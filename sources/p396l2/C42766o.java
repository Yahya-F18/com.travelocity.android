package p396l2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import p165d1.C21061g;
import p165d1.C21062h;

/* compiled from: IntOffset.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\b\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H\u0087\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\n\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H\u0087\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\t\u001a\u0016\u0010\u000b\u001a\u00020\u0003*\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\r"}, m122960d2 = {"", "x", "y", "Ll2/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(II)J", "Ld1/g;", "offset", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JJ)J", "b", "d", "(J)J", "ui-unit_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l2.o */
/* loaded from: classes.dex */
public final class C42766o {
    /* renamed from: a */
    public static final long m134819a(int i14, int i15) {
        return C42765n.m134805e((i15 & 4294967295L) | (i14 << 32));
    }

    /* renamed from: b */
    public static final long m134820b(long j14, long j15) {
        return C21062h.m61909a(C21061g.m61896m(j14) - C42765n.m134810j(j15), C21061g.m61897n(j14) - C42765n.m134811k(j15));
    }

    /* renamed from: c */
    public static final long m134821c(long j14, long j15) {
        return C21062h.m61909a(C21061g.m61896m(j14) + C42765n.m134810j(j15), C21061g.m61897n(j14) + C42765n.m134811k(j15));
    }

    /* renamed from: d */
    public static final long m134822d(long j14) {
        return C42765n.m134805e((Math.round(C21061g.m61897n(j14)) & 4294967295L) | (Math.round(C21061g.m61896m(j14)) << 32));
    }
}
