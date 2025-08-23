package androidx.compose.p019ui.graphics;

import android.graphics.Matrix;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidMatrixConversions.android.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001c\u0010\u0006\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\b"}, m122960d2 = {"Landroidx/compose/ui/graphics/f1;", "Landroid/graphics/Matrix;", "matrix", "", "b", "([FLandroid/graphics/Matrix;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/graphics/Matrix;[F)V", "ui-graphics_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.graphics.i */
/* loaded from: classes.dex */
public final class C3181i {
    /* renamed from: a */
    public static final void m13362a(@NotNull Matrix matrix, @NotNull float[] fArr) {
        float f14 = fArr[0];
        float f15 = fArr[1];
        float f16 = fArr[2];
        float f17 = fArr[3];
        float f18 = fArr[4];
        float f19 = fArr[5];
        float f24 = fArr[6];
        float f25 = fArr[7];
        float f26 = fArr[8];
        float f27 = fArr[12];
        float f28 = fArr[13];
        float f29 = fArr[15];
        fArr[0] = f14;
        fArr[1] = f18;
        fArr[2] = f27;
        fArr[3] = f15;
        fArr[4] = f19;
        fArr[5] = f28;
        fArr[6] = f17;
        fArr[7] = f25;
        fArr[8] = f29;
        matrix.setValues(fArr);
        fArr[0] = f14;
        fArr[1] = f15;
        fArr[2] = f16;
        fArr[3] = f17;
        fArr[4] = f18;
        fArr[5] = f19;
        fArr[6] = f24;
        fArr[7] = f25;
        fArr[8] = f26;
    }

    /* renamed from: b */
    public static final void m13363b(@NotNull float[] fArr, @NotNull Matrix matrix) {
        matrix.getValues(fArr);
        float f14 = fArr[0];
        float f15 = fArr[1];
        float f16 = fArr[2];
        float f17 = fArr[3];
        float f18 = fArr[4];
        float f19 = fArr[5];
        float f24 = fArr[6];
        float f25 = fArr[7];
        float f26 = fArr[8];
        fArr[0] = f14;
        fArr[1] = f17;
        fArr[2] = 0.0f;
        fArr[3] = f24;
        fArr[4] = f15;
        fArr[5] = f18;
        fArr[6] = 0.0f;
        fArr[7] = f25;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = f16;
        fArr[13] = f19;
        fArr[14] = 0.0f;
        fArr[15] = f26;
    }
}
