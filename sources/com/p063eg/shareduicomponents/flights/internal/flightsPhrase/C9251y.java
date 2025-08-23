package com.p063eg.shareduicomponents.flights.internal.flightsPhrase;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.C53512x1;
import kotlin.C7423y;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.l81;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p724x1.C81400d;
import p724x1.SpanStyle;

/* compiled from: FlightsPhrasePartUtils.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a-\u0010\u0014\u001a\u00020\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd0/l81;", "style", "Lmd3/c;", "theme", "", "size", "", "b", "(Ljava/lang/String;Lmd0/l81;Lmd3/c;Ljava/lang/Integer;Landroidx/compose/runtime/a;I)V", "it", "Lc2/y;", "fontStyle", "Lx1/d;", "d", "(Ljava/lang/String;ILandroidx/compose/runtime/a;I)Lx1/d;", "", "isBold", "Lmd3/a;", "e", "(Lmd3/c;Ljava/lang/Integer;ZLandroidx/compose/runtime/a;II)Lmd3/a;", "Lmd3/d;", PhoneLaunchActivity.TAG, "(Z)Lmd3/d;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.eg.shareduicomponents.flights.internal.flightsPhrase.y */
/* loaded from: classes19.dex */
public final class C9251y {

    /* compiled from: FlightsPhrasePartUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.flights.internal.flightsPhrase.y$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f45443a;

        static {
            int[] iArr = new int[l81.values().length];
            try {
                iArr[l81.f194881g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l81.f194882h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f45443a = iArr;
        }
    }

    /* renamed from: b */
    public static final void m36323b(@NotNull final String text, final l81 l81Var, final EnumC52075c enumC52075c, final Integer num, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Integer num2;
        Intrinsics.checkNotNullParameter(text, "text");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-571840733);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(text) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(l81Var) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC52075c) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            num2 = num;
            i15 |= interfaceC3048aMo12172C.mo12268t(num2) ? 2048 : 1024;
        } else {
            num2 = num;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-571840733, i16, -1, "com.eg.shareduicomponents.flights.internal.flightsPhrase.FlightsPhraseTextBuilder (FlightsPhrasePartUtils.kt:22)");
            }
            int i17 = l81Var != null ? a.f45443a[l81Var.ordinal()] : -1;
            if (i17 == 1) {
                interfaceC3048aMo12172C.mo12271u(-77735582);
                C18465v0.m46469b(m36325d(text, C7423y.INSTANCE.m31193a(), interfaceC3048aMo12172C, i16 & 14), m36326e(enumC52075c, num, false, interfaceC3048aMo12172C, (i16 >> 6) & WebSocketProtocol.PAYLOAD_SHORT, 4), C3519q2.m15206a(Modifier.INSTANCE, "EmphasisText"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | 384, 56);
                interfaceC3048aMo12172C.mo12262r();
            } else if (i17 != 2) {
                interfaceC3048aMo12172C.mo12271u(-77061208);
                C18465v0.m46468a(text, m36326e(enumC52075c, num2, false, interfaceC3048aMo12172C, (i16 >> 6) & WebSocketProtocol.PAYLOAD_SHORT, 4), C3519q2.m15206a(Modifier.INSTANCE, "StandardText"), 0, 0, null, interfaceC3048aMo12172C, (i16 & 14) | 384 | (AbstractC52073a.f208120e << 3), 56);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-77382492);
                int i18 = i16 >> 6;
                C18465v0.m46468a(text, m36326e(enumC52075c, num, true, interfaceC3048aMo12172C, (i18 & 14) | 384 | (i18 & 112), 0), C3519q2.m15206a(Modifier.INSTANCE, "ImportantText"), 0, 0, null, interfaceC3048aMo12172C, (i16 & 14) | 384 | (AbstractC52073a.f208120e << 3), 56);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.flights.internal.flightsPhrase.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9251y.m36324c(text, l81Var, enumC52075c, num, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m36324c(String str, l81 l81Var, EnumC52075c enumC52075c, Integer num, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36323b(str, l81Var, enumC52075c, num, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: d */
    public static final C81400d m36325d(@NotNull String it, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC3048a.mo12271u(1412202007);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1412202007, i15, -1, "com.eg.shareduicomponents.flights.internal.flightsPhrase.buildAnnotatedText (FlightsPhrasePartUtils.kt:60)");
        }
        C81400d.a aVar = new C81400d.a(0, 1, null);
        int iM257456o = aVar.m257456o(new SpanStyle(0L, 0L, null, C7423y.m31186c(i14), null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65527, null));
        try {
            aVar.m257448g(it);
            Unit unit = Unit.f159932a;
            aVar.m257453l(iM257456o);
            C81400d c81400dM257458q = aVar.m257458q();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return c81400dM257458q;
        } catch (Throwable th4) {
            aVar.m257453l(iM257456o);
            throw th4;
        }
    }

    @NotNull
    /* renamed from: e */
    public static final AbstractC52073a m36326e(EnumC52075c enumC52075c, Integer num, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-1963677660);
        if ((i15 & 4) != 0) {
            z14 = false;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1963677660, i14, -1, "com.eg.shareduicomponents.flights.internal.flightsPhrase.getEGDSTextStyle (FlightsPhrasePartUtils.kt:73)");
        }
        EnumC52076d enumC52076dM36327f = m36327f(z14);
        if (enumC52075c == null) {
            enumC52075c = EnumC52075c.f208134e;
        }
        EnumC52075c enumC52075c2 = enumC52075c;
        AbstractC52073a aVar = (num != null && num.intValue() == 100) ? new AbstractC52073a.a(enumC52076dM36327f, enumC52075c2, 0, null, 12, null) : (num != null && num.intValue() == 200) ? new AbstractC52073a.b(enumC52076dM36327f, enumC52075c2, 0, null, 12, null) : (num != null && num.intValue() == 300) ? new AbstractC52073a.c(enumC52076dM36327f, enumC52075c2, 0, null, 12, null) : (num != null && num.intValue() == 400) ? new AbstractC52073a.d(enumC52076dM36327f, enumC52075c2, 0, null, 12, null) : (num != null && num.intValue() == 500) ? new AbstractC52073a.e(enumC52076dM36327f, enumC52075c2, 0, null, 12, null) : (num != null && num.intValue() == 600) ? new AbstractC52073a.f(enumC52076dM36327f, enumC52075c2, 0, null, 12, null) : (num != null && num.intValue() == 700) ? new AbstractC52073a.g(enumC52076dM36327f, enumC52075c2, 0, null, 12, null) : (num != null && num.intValue() == 800) ? new AbstractC52073a.h(enumC52076dM36327f, enumC52075c2, 0, null, 12, null) : (num != null && num.intValue() == 900) ? new AbstractC52073a.i(enumC52076dM36327f, enumC52075c2, 0, null, 12, null) : new AbstractC52073a.c(enumC52076dM36327f, enumC52075c2, 0, null, 12, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return aVar;
    }

    @NotNull
    /* renamed from: f */
    public static final EnumC52076d m36327f(boolean z14) {
        return z14 ? EnumC52076d.f208150g : EnumC52076d.f208148e;
    }
}
