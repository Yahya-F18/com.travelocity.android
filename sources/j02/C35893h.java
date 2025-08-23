package j02;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsIconRating;
import jo.DiscoveryHeading;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p307i2.C33529t;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: DiscoveryHeadingCard.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\u001ac\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a1\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a=\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a5\u0010\u001c\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\u001c\u0010\u0015¨\u0006\u001d"}, m122960d2 = {"Ljo/a5;", "data", "", "singleElementIdentifier", "Landroidx/compose/ui/Modifier;", "modifier", "Lmd3/a;", "titleStyle", "subTitleStyle", "highlightStyle", "Lge/i4;", "starRating", "", "shouldFocusIndividualComponents", "", "q", "(Ljo/a5;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lmd3/a;Lmd3/a;Lmd3/a;Lge/i4;ZLandroidx/compose/runtime/a;II)V", "title", "titleAccessibilityLabel", "singleCardIdentifier", "n", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd3/a;Landroidx/compose/runtime/a;I)V", "subTitle", "subTitleAccessibilityLabel", "k", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd3/a;ZLandroidx/compose/runtime/a;I)V", "highlight", "highlightAccessibilityLabel", "h", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: j02.h */
/* loaded from: classes19.dex */
public final class C35893h {
    /* renamed from: h */
    public static final void m107263h(final String str, final String str2, final String str3, final AbstractC52073a abstractC52073a, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1457228752);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC52073a) : interfaceC3048aMo12172C.mo12203Q(abstractC52073a) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1457228752, i15, -1, "com.eg.shareduicomponents.discovery.heading.DiscoveryCardHighlight (DiscoveryHeadingCard.kt:134)");
            }
            if (!(str == null || StringsKt.m130339n0(str))) {
                AbstractC52073a bVar = abstractC52073a == null ? new AbstractC52073a.b(EnumC52076d.f208148e, EnumC52075c.f208134e, 0, null, 12, null) : abstractC52073a;
                Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
                interfaceC3048aMo12172C.mo12271u(531235171);
                boolean z14 = (i15 & 112) == 32;
                int i16 = i15 & 14;
                boolean z15 = (i16 == 4) | z14;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: j02.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C35893h.m107264i(str2, str, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(str, bVar, C3519q2.m15206a(C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O, 1, null), "Discovery Heading highlight " + str3), C33529t.INSTANCE.m99604b(), 1, null, interfaceC3048aMo12172C, i16 | 27648 | (AbstractC52073a.f208120e << 3), 32);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: j02.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35893h.m107265j(str, str2, str3, abstractC52073a, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m107264i(String str, String str2, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (str == null) {
            str = str2;
        }
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m107265j(String str, String str2, String str3, AbstractC52073a abstractC52073a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m107263h(str, str2, str3, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m107266k(final String str, final String str2, final String str3, final AbstractC52073a abstractC52073a, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1322883324);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC52073a) : interfaceC3048aMo12172C.mo12203Q(abstractC52073a) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1322883324, i15, -1, "com.eg.shareduicomponents.discovery.heading.DiscoveryCardSubTitle (DiscoveryHeadingCard.kt:105)");
            }
            if (!(str == null || StringsKt.m130339n0(str))) {
                AbstractC52073a cVar = abstractC52073a == null ? new AbstractC52073a.c(EnumC52076d.f208148e, EnumC52075c.f208134e, 0, null, 12, null) : abstractC52073a;
                Modifier modifierM6657c = FocusableKt.m6657c(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), z14, null, 2, null);
                interfaceC3048aMo12172C.mo12271u(-357935087);
                boolean z15 = (i15 & 112) == 32;
                int i16 = i15 & 14;
                boolean z16 = z15 | (i16 == 4);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z16 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: j02.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C35893h.m107267l(str2, str, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(str, cVar, C3519q2.m15206a(C77028m.m241498f(modifierM6657c, false, (Function1) objMo12199O, 1, null), "Discovery Heading subTitle " + str3), C33529t.INSTANCE.m99604b(), 2, null, interfaceC3048aMo12172C, i16 | 27648 | (AbstractC52073a.f208120e << 3), 32);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: j02.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35893h.m107268m(str, str2, str3, abstractC52073a, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m107267l(String str, String str2, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (str == null) {
            str = str2;
        }
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m107268m(String str, String str2, String str3, AbstractC52073a abstractC52073a, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m107266k(str, str2, str3, abstractC52073a, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m107269n(final String str, final String str2, final String str3, final AbstractC52073a abstractC52073a, InterfaceC3048a interfaceC3048a, final int i14) {
        String str4;
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-683938388);
        if ((i14 & 6) == 0) {
            str4 = str;
            i15 = (interfaceC3048aMo12172C.mo12268t(str4) ? 4 : 2) | i14;
        } else {
            str4 = str;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC52073a) : interfaceC3048aMo12172C.mo12203Q(abstractC52073a) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-683938388, i15, -1, "com.eg.shareduicomponents.discovery.heading.DiscoveryCardTitle (DiscoveryHeadingCard.kt:81)");
            }
            AbstractC52073a dVar = abstractC52073a == null ? new AbstractC52073a.d(EnumC52076d.f208149f, EnumC52075c.f208134e, 0, null, 12, null) : abstractC52073a;
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Discovery Heading title " + str3);
            interfaceC3048aMo12172C.mo12271u(-874671410);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: j02.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35893h.m107270o(str2, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(str4, dVar, C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), C33529t.INSTANCE.m99604b(), 2, null, interfaceC3048aMo12172C, (i15 & 14) | 27648 | (AbstractC52073a.f208120e << 3), 32);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: j02.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35893h.m107271p(str, str2, str3, abstractC52073a, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m107270o(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m107271p(String str, String str2, String str3, AbstractC52073a abstractC52073a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m107269n(str, str2, str3, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b2 A[PHI: r16
  0x00b2: PHI (r16v11 int) = (r16v0 int), (r16v6 int), (r16v7 int) binds: [B:61:0x00b0, B:71:0x00cd, B:70:0x00ca] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012b  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m107272q(@org.jetbrains.annotations.NotNull final jo.DiscoveryHeading r20, @org.jetbrains.annotations.NotNull final java.lang.String r21, androidx.compose.p019ui.Modifier r22, md3.AbstractC52073a r23, md3.AbstractC52073a r24, md3.AbstractC52073a r25, ge.EgdsIconRating r26, boolean r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 694
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j02.C35893h.m107272q(jo.a5, java.lang.String, androidx.compose.ui.Modifier, md3.a, md3.a, md3.a, ge.i4, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: r */
    public static final Unit m107273r(DiscoveryHeading discoveryHeading, String str, Modifier modifier, AbstractC52073a abstractC52073a, AbstractC52073a abstractC52073a2, AbstractC52073a abstractC52073a3, EgdsIconRating egdsIconRating, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m107272q(discoveryHeading, str, modifier, abstractC52073a, abstractC52073a2, abstractC52073a3, egdsIconRating, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
