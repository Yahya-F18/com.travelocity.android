package androidx.compose.p019ui.graphics;

import android.graphics.RenderEffect;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;

/* compiled from: AndroidRenderEffect.android.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ$\u0010\u0010\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/ui/graphics/z1;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/t1;", "inputRenderEffect", "", "radiusX", "radiusY", "Landroidx/compose/ui/graphics/k2;", "edgeTreatment", "Landroid/graphics/RenderEffect;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/t1;FFI)Landroid/graphics/RenderEffect;", "Ld1/g;", "offset", "b", "(Landroidx/compose/ui/graphics/t1;J)Landroid/graphics/RenderEffect;", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.graphics.z1 */
/* loaded from: classes.dex */
public final class C3248z1 {

    /* renamed from: a */
    @NotNull
    public static final C3248z1 f18355a = new C3248z1();

    @NotNull
    /* renamed from: a */
    public final RenderEffect m13767a(AbstractC3223t1 inputRenderEffect, float radiusX, float radiusY, int edgeTreatment) {
        return inputRenderEffect == null ? RenderEffect.createBlurEffect(radiusX, radiusY, C3221t.m13576a(edgeTreatment)) : RenderEffect.createBlurEffect(radiusX, radiusY, inputRenderEffect.m13590a(), C3221t.m13576a(edgeTreatment));
    }

    @NotNull
    /* renamed from: b */
    public final RenderEffect m13768b(AbstractC3223t1 inputRenderEffect, long offset) {
        return inputRenderEffect == null ? RenderEffect.createOffsetEffect(C21061g.m61896m(offset), C21061g.m61897n(offset)) : RenderEffect.createOffsetEffect(C21061g.m61896m(offset), C21061g.m61897n(offset), inputRenderEffect.m13590a());
    }
}
