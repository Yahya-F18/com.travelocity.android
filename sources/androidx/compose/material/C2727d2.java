package androidx.compose.material;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C76914j;
import kotlin.C76927m0;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: ModalBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00108Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0011\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0013"}, m122960d2 = {"Landroidx/compose/material/d2;", "", "<init>", "()V", "Ll2/h;", "b", "F", "()F", "Elevation", "Lv/i;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lv/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lv/i;", "AnimationSpec", "Landroidx/compose/ui/graphics/Color;", "(Landroidx/compose/runtime/a;I)J", "scrimColor", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.d2 */
/* loaded from: classes.dex */
public final class C2727d2 {

    /* renamed from: a */
    @NotNull
    public static final C2727d2 f14470a = new C2727d2();

    /* renamed from: b, reason: from kotlin metadata */
    public static final float Elevation = C42759h.m134762p(16);

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC76910i<Float> AnimationSpec = C76914j.m240974n(300, 0, C76927m0.m241042d(), 2, null);

    /* renamed from: d */
    public static final int f14473d = 8;

    @NotNull
    /* renamed from: a */
    public final InterfaceC76910i<Float> m10756a() {
        return AnimationSpec;
    }

    /* renamed from: b */
    public final float m10757b() {
        return Elevation;
    }

    @JvmName
    /* renamed from: c */
    public final long m10758c(InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-112572414, i14, -1, "androidx.compose.material.ModalBottomSheetDefaults.<get-scrimColor> (ModalBottomSheet.kt:539)");
        }
        long jM13120n = Color.m13120n(C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11283i(), 0.32f, 0.0f, 0.0f, 0.0f, 14, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return jM13120n;
    }
}
