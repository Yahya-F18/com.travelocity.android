package androidx.compose.material;

import androidx.compose.foundation.shape.AbstractC2325a;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C76969y1;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: Drawer.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\u000f\u001a\u00020\u000b8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u0006\u0010\u000eR\u0017\u0010\u0013\u001a\u00020\u00108Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0017\u001a\u00020\u00148G¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0018\u001a\u00020\u00108Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\f\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0019"}, m122960d2 = {"Landroidx/compose/material/x0;", "", "<init>", "()V", "Lv/y1;", "", "b", "Lv/y1;", "getAnimationSpec", "()Lv/y1;", "AnimationSpec", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "F", "()F", "Elevation", "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)J", "backgroundColor", "Landroidx/compose/ui/graphics/f2;", "d", "(Landroidx/compose/runtime/a;I)Landroidx/compose/ui/graphics/f2;", "shape", "scrimColor", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.x0 */
/* loaded from: classes.dex */
public final class C2834x0 {

    /* renamed from: a */
    @NotNull
    public static final C2834x0 f15799a = new C2834x0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final C76969y1<Float> AnimationSpec = new C76969y1<>(256, 0, null, 6, null);

    /* renamed from: c, reason: from kotlin metadata */
    public static final float Elevation = C42759h.m134762p(16);

    /* renamed from: d */
    public static final int f15802d = 0;

    @JvmName
    /* renamed from: a */
    public final long m11301a(InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-788676020, i14, -1, "androidx.compose.material.DrawerDefaults.<get-backgroundColor> (Drawer.kt:758)");
        }
        long jM11288n = C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11288n();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return jM11288n;
    }

    /* renamed from: b */
    public final float m11302b() {
        return Elevation;
    }

    @JvmName
    /* renamed from: c */
    public final long m11303c(InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(617225966, i14, -1, "androidx.compose.material.DrawerDefaults.<get-scrimColor> (Drawer.kt:777)");
        }
        long jM13120n = Color.m13120n(C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11283i(), 0.32f, 0.0f, 0.0f, 0.0f, 14, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return jM13120n;
    }

    @JvmName
    @NotNull
    /* renamed from: d */
    public final InterfaceC3172f2 m11304d(InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(2041803618, i14, -1, "androidx.compose.material.DrawerDefaults.<get-shape> (Drawer.kt:770)");
        }
        AbstractC2325a large = C2835x1.f15803a.m11306b(interfaceC3048a, 6).getLarge();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return large;
    }
}
