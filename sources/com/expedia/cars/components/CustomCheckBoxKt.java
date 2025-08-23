package com.expedia.cars.components;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import ob3.C57259a;
import p607t1.C71323b;
import p689w1.EnumC78664a;

/* compiled from: CustomCheckBox.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a1\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0011\u0010\u000e\u001a\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ll2/h;", "checkboxSize", "Lw1/a;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "", "enabled", "", "CustomCheckBox-AjpBEmI", "(FLw1/a;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", "CustomCheckBox", "Landroidx/compose/ui/graphics/Color;", "checkboxBackgroundColor", "(Lw1/a;Landroidx/compose/runtime/a;I)J", "checkboxBorderWidth", "(Lw1/a;Landroidx/compose/runtime/a;I)F", "checkboxBorderColor", "isEnabled", "", "colorAlpha", "(ZLandroidx/compose/runtime/a;I)F", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CustomCheckBoxKt {
    /* JADX WARN: Removed duplicated region for block: B:50:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* renamed from: CustomCheckBox-AjpBEmI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m279953CustomCheckBoxAjpBEmI(final float r25, @org.jetbrains.annotations.NotNull final p689w1.EnumC78664a r26, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r27, boolean r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.CustomCheckBoxKt.m279953CustomCheckBoxAjpBEmI(float, w1.a, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CustomCheckBox_AjpBEmI$lambda$0(float f14, EnumC78664a enumC78664a, Modifier modifier, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279953CustomCheckBoxAjpBEmI(f14, enumC78664a, modifier, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    private static final long checkboxBackgroundColor(EnumC78664a enumC78664a, InterfaceC3048a interfaceC3048a, int i14) {
        long jM223039a;
        interfaceC3048a.mo12271u(1274212954);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1274212954, i14, -1, "com.expedia.cars.components.checkboxBackgroundColor (CustomCheckBox.kt:59)");
        }
        if (EnumC78664a.Off != enumC78664a) {
            interfaceC3048a.mo12271u(1835582799);
            jM223039a = C71323b.m223039a(C18515R.color.checkbox__selected__default__background_color, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1835700909);
            jM223039a = C71323b.m223039a(C18515R.color.checkbox__unselected__default__background_color, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM223039a;
    }

    private static final long checkboxBorderColor(EnumC78664a enumC78664a, InterfaceC3048a interfaceC3048a, int i14) {
        long jM223039a;
        interfaceC3048a.mo12271u(-1310605736);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1310605736, i14, -1, "com.expedia.cars.components.checkboxBorderColor (CustomCheckBox.kt:82)");
        }
        if (EnumC78664a.Off != enumC78664a) {
            interfaceC3048a.mo12271u(-1019985647);
            jM223039a = C71323b.m223039a(C18515R.color.checkbox__selected__default__border_color, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1019871505);
            jM223039a = C71323b.m223039a(C18515R.color.checkbox__unselected__default__border_color, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM223039a;
    }

    private static final float checkboxBorderWidth(EnumC78664a enumC78664a, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48305Z0;
        interfaceC3048a.mo12271u(-957713566);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-957713566, i14, -1, "com.expedia.cars.components.checkboxBorderWidth (CustomCheckBox.kt:70)");
        }
        if (EnumC78664a.Off != enumC78664a) {
            interfaceC3048a.mo12271u(-1778547971);
            fM48305Z0 = C18518c.f60317a.m48283W0(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1778480484);
            fM48305Z0 = C18518c.f60317a.m48305Z0(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48305Z0;
    }

    private static final float colorAlpha(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1128272983);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1128272983, i14, -1, "com.expedia.cars.components.colorAlpha (CustomCheckBox.kt:91)");
        }
        float fM178522c = z14 ? 1.0f : C57259a.m178522c(C18515R.fraction.checkbox__disabled__opacity, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM178522c;
    }
}
