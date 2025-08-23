package androidx.compose.p019ui.graphics;

import android.graphics.DashPathEffect;
import android.graphics.PathEffect;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidPathEffect.android.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/ui/graphics/m1;", "Landroid/graphics/PathEffect;", "b", "(Landroidx/compose/ui/graphics/m1;)Landroid/graphics/PathEffect;", "", "intervals", "", "phase", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "([FF)Landroidx/compose/ui/graphics/m1;", "ui-graphics_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.graphics.n */
/* loaded from: classes.dex */
public final class C3201n {
    @NotNull
    /* renamed from: a */
    public static final InterfaceC3199m1 m13496a(@NotNull float[] fArr, float f14) {
        return new C3197m(new DashPathEffect(fArr, f14));
    }

    @NotNull
    /* renamed from: b */
    public static final PathEffect m13497b(@NotNull InterfaceC3199m1 interfaceC3199m1) {
        Intrinsics.m123813h(interfaceC3199m1, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidPathEffect");
        return ((C3197m) interfaceC3199m1).getNativePathEffect();
    }
}
