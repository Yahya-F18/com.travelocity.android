package androidx.compose.material;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: FloatingActionButton.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\f"}, m122960d2 = {"Landroidx/compose/material/l1;", "", "<init>", "()V", "Ll2/h;", "defaultElevation", "pressedElevation", "hoveredElevation", "focusedElevation", "Landroidx/compose/material/m1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FFFFLandroidx/compose/runtime/a;II)Landroidx/compose/material/m1;", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.l1 */
/* loaded from: classes.dex */
public final class C2772l1 {

    /* renamed from: a */
    @NotNull
    public static final C2772l1 f14963a = new C2772l1();

    @NotNull
    /* renamed from: a */
    public final InterfaceC2777m1 m10953a(float f14, float f15, float f16, float f17, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        if ((i15 & 1) != 0) {
            f14 = C42759h.m134762p(6);
        }
        float f18 = f14;
        if ((i15 & 2) != 0) {
            f15 = C42759h.m134762p(12);
        }
        float f19 = f15;
        if ((i15 & 4) != 0) {
            f16 = C42759h.m134762p(8);
        }
        float f24 = f16;
        if ((i15 & 8) != 0) {
            f17 = C42759h.m134762p(8);
        }
        float f25 = f17;
        if (C3049b.m12463J()) {
            C3049b.m12472S(380403812, i14, -1, "androidx.compose.material.FloatingActionButtonDefaults.elevation (FloatingActionButton.kt:248)");
        }
        boolean z14 = ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12277w(f18)) || (i14 & 6) == 4) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12277w(f19)) || (i14 & 48) == 32) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12277w(f24)) || (i14 & 384) == 256) | ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12277w(f25)) || (i14 & 3072) == 2048);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            C2776m0 c2776m0 = new C2776m0(f18, f19, f24, f25, null);
            interfaceC3048a.mo12187I(c2776m0);
            objMo12199O = c2776m0;
        }
        C2776m0 c2776m02 = (C2776m0) objMo12199O;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c2776m02;
    }
}
