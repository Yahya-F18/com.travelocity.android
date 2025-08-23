package androidx.compose.p019ui.graphics;

import com.expedia.bookings.androidcommon.mojo.LayoutFlexConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Matrix.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a2\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0002H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0014\u0010\n\u001a\u00020\t*\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\f"}, m122960d2 = {"Landroidx/compose/ui/graphics/f1;", "m1", "", "row", "m2", LayoutFlexConstants.DIR_VERTICAL, "", "b", "([FI[FI)F", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "([F)Z", "ui-graphics_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.graphics.g1 */
/* loaded from: classes.dex */
public final class C3175g1 {
    /* renamed from: b */
    public static final float m13301b(float[] fArr, int i14, float[] fArr2, int i15) {
        int i16 = i14 * 4;
        return (fArr[i16] * fArr2[i15]) + (fArr[i16 + 1] * fArr2[4 + i15]) + (fArr[i16 + 2] * fArr2[8 + i15]) + (fArr[i16 + 3] * fArr2[12 + i15]);
    }

    /* renamed from: c */
    public static final boolean m13302c(@NotNull float[] fArr) {
        int i14 = 0;
        while (i14 < 4) {
            int i15 = 0;
            while (i15 < 4) {
                if (fArr[(i14 * 4) + i15] != (i14 == i15 ? 1.0f : 0.0f)) {
                    return false;
                }
                i15++;
            }
            i14++;
        }
        return true;
    }
}
