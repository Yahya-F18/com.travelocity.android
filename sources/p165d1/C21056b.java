package p165d1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CornerRadius.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"", "x", "y", "Ld1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FF)J", "ui-geometry_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: d1.b */
/* loaded from: classes.dex */
public final class C21056b {
    /* renamed from: a */
    public static final long m61868a(float f14, float f15) {
        return C21055a.m61859c((Float.floatToRawIntBits(f15) & 4294967295L) | (Float.floatToRawIntBits(f14) << 32));
    }

    /* renamed from: b */
    public static /* synthetic */ long m61869b(float f14, float f15, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            f15 = f14;
        }
        return m61868a(f14, f15);
    }
}
