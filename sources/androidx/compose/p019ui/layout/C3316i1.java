package androidx.compose.p019ui.layout;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import p165d1.C21067m;
import p165d1.C21068n;

/* compiled from: ScaleFactor.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\b\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H\u0087\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\n"}, m122960d2 = {"", "scaleX", "scaleY", "Landroidx/compose/ui/layout/h1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FF)J", "Ld1/m;", "scaleFactor", "b", "(JJ)J", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.layout.i1 */
/* loaded from: classes.dex */
public final class C3316i1 {
    /* renamed from: a */
    public static final long m14085a(float f14, float f15) {
        return C3313h1.m14066a((Float.floatToRawIntBits(f15) & 4294967295L) | (Float.floatToRawIntBits(f14) << 32));
    }

    /* renamed from: b */
    public static final long m14086b(long j14, long j15) {
        return C21068n.m61976a(C21067m.m61968i(j14) * C3313h1.m14067b(j15), C21067m.m61966g(j14) * C3313h1.m14068c(j15));
    }
}
