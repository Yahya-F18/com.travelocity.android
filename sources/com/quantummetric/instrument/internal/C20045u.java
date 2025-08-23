package com.quantummetric.instrument.internal;

import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.graphics.InterfaceC3202n0;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import kotlin.FontWeight;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p396l2.C42773v;
import p724x1.TextStyle;

/* renamed from: com.quantummetric.instrument.internal.u */
/* loaded from: classes11.dex */
public final class C20045u {
    /* renamed from: a */
    public static final Integer m57487a(@NotNull Object obj) {
        if (C20029j.m57347e(obj)) {
            return Integer.valueOf(ColorKt.m279789toArgb8_81llA(((InterfaceC3202n0) obj).mo10608a()));
        }
        return null;
    }

    /* renamed from: a */
    public static final void m57488a(@NotNull C19929ay c19929ay, @NotNull TextStyle textStyle) {
        int iM279789toArgb8_81llA = ColorKt.m279789toArgb8_81llA(textStyle.m257816h());
        c19929ay.f66823G = iM279789toArgb8_81llA;
        if (iM279789toArgb8_81llA == 0) {
            c19929ay.f66823G = DefaultPolylineConfiguration.color;
        }
        FontWeight fontWeightM257823o = textStyle.m257823o();
        if (fontWeightM257823o == null) {
            fontWeightM257823o = FontWeight.INSTANCE.m31078d();
        }
        c19929ay.f66824H = fontWeightM257823o.m31074s();
        c19929ay.f66825I = textStyle.m257818j();
        c19929ay.m56364b(C42773v.m134866h(textStyle.m257820l()));
        C33519j c33519jM257834z = textStyle.m257834z();
        if (c33519jM257834z != null) {
            c19929ay.m56365b(C33519j.m99523m(c33519jM257834z.getValue()));
        }
    }
}
