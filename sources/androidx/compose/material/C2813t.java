package androidx.compose.material;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p396l2.C42759h;

/* compiled from: Card.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a^\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0082\u0001\u0010\u0015\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0017"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/f2;", "shape", "Landroidx/compose/ui/graphics/Color;", "backgroundColor", "contentColor", "Landroidx/compose/foundation/j;", "border", "Ll2/h;", "elevation", "Lkotlin/Function0;", "", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/f2;JJLandroidx/compose/foundation/j;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "onClick", "", "enabled", "La0/l;", "interactionSource", "b", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/f2;JJLandroidx/compose/foundation/j;FLa0/l;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.t */
/* loaded from: classes.dex */
public final class C2813t {
    /* renamed from: a */
    public static final void m11183a(Modifier modifier, InterfaceC3172f2 interfaceC3172f2, long j14, long j15, BorderStroke borderStroke, float f14, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        if ((i15 & 1) != 0) {
            modifier = Modifier.INSTANCE;
        }
        if ((i15 & 2) != 0) {
            interfaceC3172f2 = C2835x1.f15803a.m11306b(interfaceC3048a, 6).getMedium();
        }
        InterfaceC3172f2 interfaceC3172f22 = interfaceC3172f2;
        long jM11288n = (i15 & 4) != 0 ? C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11288n() : j14;
        long jM11332b = (i15 & 8) != 0 ? C2838y.m11332b(jM11288n, interfaceC3048a, (i14 >> 6) & 14) : j15;
        BorderStroke borderStroke2 = (i15 & 16) != 0 ? null : borderStroke;
        float fM134762p = (i15 & 32) != 0 ? C42759h.m134762p(1) : f14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1956755640, i14, -1, "androidx.compose.material.Card (Card.kt:62)");
        }
        C2774l3.m10993a(modifier, interfaceC3172f22, jM11288n, jM11332b, borderStroke2, fM134762p, function2, interfaceC3048a, i14 & 4194302, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }

    /* renamed from: b */
    public static final void m11184b(@NotNull Function0<Unit> function0, Modifier modifier, boolean z14, InterfaceC3172f2 interfaceC3172f2, long j14, long j15, BorderStroke borderStroke, float f14, InterfaceC0016l interfaceC0016l, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Modifier modifier2 = (i15 & 2) != 0 ? Modifier.INSTANCE : modifier;
        boolean z15 = (i15 & 4) != 0 ? true : z14;
        InterfaceC3172f2 medium = (i15 & 8) != 0 ? C2835x1.f15803a.m11306b(interfaceC3048a, 6).getMedium() : interfaceC3172f2;
        long jM11288n = (i15 & 16) != 0 ? C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11288n() : j14;
        long jM11332b = (i15 & 32) != 0 ? C2838y.m11332b(jM11288n, interfaceC3048a, (i14 >> 12) & 14) : j15;
        BorderStroke borderStroke2 = (i15 & 64) != 0 ? null : borderStroke;
        float fM134762p = (i15 & 128) != 0 ? C42759h.m134762p(1) : f14;
        InterfaceC0016l interfaceC0016l2 = (i15 & 256) == 0 ? interfaceC0016l : null;
        if (C3049b.m12463J()) {
            C3049b.m12472S(778538979, i14, -1, "androidx.compose.material.Card (Card.kt:114)");
        }
        float f15 = fM134762p;
        C2774l3.m10994b(function0, modifier2, z15, medium, jM11288n, jM11332b, borderStroke2, f15, interfaceC0016l2, function2, interfaceC3048a, i14 & 2147483646, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
