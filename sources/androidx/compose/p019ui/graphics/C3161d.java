package androidx.compose.p019ui.graphics;

import android.graphics.ColorFilter;
import android.graphics.ColorMatrixColorFilter;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidColorFilter.android.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a&\u0010\t\u001a\u00060\u0001j\u0002`\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001e\u0010\r\u001a\u00060\u0001j\u0002`\b2\u0006\u0010\f\u001a\u00020\u000bH\u0000ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0010\u001a\u00020\u000b2\n\u0010\u000f\u001a\u00060\u0001j\u0002`\bH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u000f\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014*\f\b\u0000\u0010\u0015\"\u00020\u00012\u00020\u0001\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/ui/graphics/j0;", "Landroid/graphics/ColorFilter;", "d", "(Landroidx/compose/ui/graphics/j0;)Landroid/graphics/ColorFilter;", "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/ui/graphics/w;", "blendMode", "Landroidx/compose/ui/graphics/NativeColorFilter;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JI)Landroid/graphics/ColorFilter;", "Landroidx/compose/ui/graphics/k0;", "colorMatrix", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "([F)Landroid/graphics/ColorFilter;", "filter", "b", "(Landroid/graphics/ColorFilter;)[F", "", "e", "()Z", "NativeColorFilter", "ui-graphics_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.graphics.d */
/* loaded from: classes.dex */
public final class C3161d {
    @NotNull
    /* renamed from: a */
    public static final ColorFilter m13255a(@NotNull float[] fArr) {
        return new ColorMatrixColorFilter(fArr);
    }

    @NotNull
    /* renamed from: b */
    public static final float[] m13256b(@NotNull ColorFilter colorFilter) {
        if ((colorFilter instanceof ColorMatrixColorFilter) && m13259e()) {
            return C3198m0.f18188a.m13491a((ColorMatrixColorFilter) colorFilter);
        }
        throw new IllegalArgumentException("Unable to obtain ColorMatrix from Android ColorMatrixColorFilter. This method was invoked on an unsupported Android version");
    }

    @NotNull
    /* renamed from: c */
    public static final ColorFilter m13257c(long j14, int i14) {
        return C3243y.f18351a.m13756a(j14, i14);
    }

    @NotNull
    /* renamed from: d */
    public static final ColorFilter m13258d(@NotNull C3186j0 c3186j0) {
        return c3186j0.getNativeColorFilter();
    }

    /* renamed from: e */
    public static final boolean m13259e() {
        return true;
    }
}
