package androidx.compose.material;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;

/* compiled from: Snackbar.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0007\u001a\u00020\u00048Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00048Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\n"}, m122960d2 = {"Landroidx/compose/material/e3;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)J", "backgroundColor", "b", "primaryActionColor", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material.e3 */
/* loaded from: classes.dex */
public final class C2734e3 {

    /* renamed from: a */
    @NotNull
    public static final C2734e3 f14574a = new C2734e3();

    @JvmName
    /* renamed from: a */
    public final long m10787a(InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(1630911716, i14, -1, "androidx.compose.material.SnackbarDefaults.<get-backgroundColor> (Snackbar.kt:204)");
        }
        C2835x1 c2835x1 = C2835x1.f15803a;
        long jM279780compositeOverOWjLjI = ColorKt.m279780compositeOverOWjLjI(Color.m13120n(c2835x1.m11305a(interfaceC3048a, 6).m11283i(), 0.8f, 0.0f, 0.0f, 0.0f, 14, null), c2835x1.m11305a(interfaceC3048a, 6).m11288n());
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return jM279780compositeOverOWjLjI;
    }

    @JvmName
    /* renamed from: b */
    public final long m10788b(InterfaceC3048a interfaceC3048a, int i14) {
        long jM11285k;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-810329402, i14, -1, "androidx.compose.material.SnackbarDefaults.<get-primaryActionColor> (Snackbar.kt:224)");
        }
        Colors colorsM11305a = C2835x1.f15803a.m11305a(interfaceC3048a, 6);
        if (colorsM11305a.m11289o()) {
            jM11285k = ColorKt.m279780compositeOverOWjLjI(Color.m13120n(colorsM11305a.m11288n(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null), colorsM11305a.m11284j());
        } else {
            jM11285k = colorsM11305a.m11285k();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return jM11285k;
    }
}
