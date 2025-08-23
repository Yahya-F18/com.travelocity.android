package z42;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c52.FlightsJourneySummaryHeadingData;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.tokens.C18518c;
import dd3.EnumC21639b;
import dd3.EnumC21643f;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FlightsJourneySummaryLoadingContainer.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a-\u0010\u0006\u001a\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u000f\u0010\b\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"", "tripType", "", "Lc52/d;", "list", "", "e", "(Ljava/lang/String;Ljava/util/List;Landroidx/compose/runtime/a;II)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z42.o0 */
/* loaded from: classes19.dex */
public final class C86820o0 {

    /* compiled from: FlightsJourneySummaryLoadingContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: z42.o0$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<FlightsJourneySummaryHeadingData> f358465d;

        /* renamed from: e */
        public final /* synthetic */ String f358466e;

        public a(List<FlightsJourneySummaryHeadingData> list, String str) {
            this.f358465d = list;
            this.f358466e = str;
        }

        /* renamed from: a */
        public final void m272556a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            FlightsJourneySummaryHeadingData flightsJourneySummaryHeadingData;
            String str;
            float fM48128C5;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-360489880, i14, -1, "com.eg.shareduicomponents.flights.flightsinfosite.journeysummary.FlightsJourneySummaryLoadingContainer.<anonymous> (FlightsJourneySummaryLoadingContainer.kt:31)");
            }
            Modifier modifierM7348k = C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048a2, C18518c.f60318b));
            List<FlightsJourneySummaryHeadingData> list = this.f358465d;
            String str2 = this.f358466e;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a2, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7348k);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Unit unit = null;
            List<FlightsJourneySummaryHeadingData> list2 = (list == null || list.isEmpty()) ? null : list;
            interfaceC3048a2.mo12271u(487493838);
            if (list2 != null) {
                interfaceC3048a2.mo12271u(487494599);
                int i16 = 0;
                for (Object obj : list2) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        C41063f.m123537x();
                    }
                    FlightsJourneySummaryHeadingData flightsJourneySummaryHeadingData2 = (FlightsJourneySummaryHeadingData) obj;
                    C86807i.m272541k(flightsJourneySummaryHeadingData2, interfaceC3048a2, 0);
                    if ((flightsJourneySummaryHeadingData2 != null ? flightsJourneySummaryHeadingData2.getCollapsedLabel() : null) != null) {
                        interfaceC3048a2.mo12271u(-828362367);
                        int i18 = i16;
                        C86806h0.m272467T(null, null, null, i18, str2, null, flightsJourneySummaryHeadingData2, interfaceC3048a, 438, 32);
                        i15 = i18;
                        interfaceC3048a2 = interfaceC3048a;
                        flightsJourneySummaryHeadingData = flightsJourneySummaryHeadingData2;
                        str = str2;
                        interfaceC3048a2.mo12262r();
                    } else {
                        i15 = i16;
                        flightsJourneySummaryHeadingData = flightsJourneySummaryHeadingData2;
                        str = str2;
                        interfaceC3048a2.mo12271u(-827942069);
                        Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a2, C18518c.f60318b), 0.0f, 0.0f, 13, null), "FlightsJourneySummaryLoadingSkeleton");
                        InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                        int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
                        InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
                        Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM15206a);
                        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                        Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
                        if (interfaceC3048a2.mo12178E() == null) {
                            C53447i.m167447c();
                        }
                        interfaceC3048a2.mo12250n();
                        if (interfaceC3048a2.getInserting()) {
                            interfaceC3048a2.mo12213V(function0M14357a2);
                        } else {
                            interfaceC3048a2.mo12241j();
                        }
                        InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
                        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion2.m14361e());
                        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                        Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                        if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                            interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                            interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                        }
                        C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                        C2024l c2024l = C2024l.f10204a;
                        C18449p0.m46231a(EnumC21643f.f74847e, EnumC21639b.f74831e, null, interfaceC3048a2, 54, 4);
                        interfaceC3048a2.mo12244l();
                        interfaceC3048a2.mo12262r();
                    }
                    interfaceC3048a2.mo12271u(487530200);
                    if (list2.size() > 1 && i15 < list2.size() - 1) {
                        Modifier.Companion companion3 = Modifier.INSTANCE;
                        if ((flightsJourneySummaryHeadingData != null ? flightsJourneySummaryHeadingData.getCollapsedLabel() : null) != null) {
                            interfaceC3048a2.mo12271u(-827127389);
                            fM48128C5 = C18518c.f60317a.m48517z5(interfaceC3048a2, C18518c.f60318b);
                            interfaceC3048a2.mo12262r();
                        } else {
                            interfaceC3048a2.mo12271u(-827030173);
                            fM48128C5 = C18518c.f60317a.m48128C5(interfaceC3048a2, C18518c.f60318b);
                            interfaceC3048a2.mo12262r();
                        }
                        C18452r.m46347a(C3519q2.m15206a(C1998d1.m7352o(companion3, 0.0f, fM48128C5, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048a2, C18518c.f60318b), 5, null), "FlightsJourneySummaryEGDSDivider"), interfaceC3048a2, 0);
                    }
                    interfaceC3048a2.mo12262r();
                    str2 = str;
                    i16 = i17;
                }
                interfaceC3048a2.mo12262r();
                unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(487492868);
            if (unit == null) {
                C86820o0.m272551c(interfaceC3048a2, 0);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m272556a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final void m272551c(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1335442074);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1335442074, i14, -1, "com.eg.shareduicomponents.flights.flightsinfosite.journeysummary.FlightsJourneySummaryEmptyLoadingContainer (FlightsJourneySummaryLoadingContainer.kt:81)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7574i = C2043r1.m7574i(C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i15), 0.0f, 0.0f, 13, null), "FlightsJourneySummaryLoadingSkeleton"), c18518c.m48509y5(interfaceC3048aMo12172C, i15));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7574i);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            EnumC21643f enumC21643f = EnumC21643f.f74846d;
            EnumC21639b enumC21639b = EnumC21639b.f74831e;
            C18449p0.m46231a(enumC21643f, enumC21639b, null, interfaceC3048aMo12172C, 54, 4);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i15)), interfaceC3048aMo12172C, 0);
            C18449p0.m46231a(EnumC21643f.f74847e, enumC21639b, null, interfaceC3048aMo12172C, 54, 4);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: z42.n0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86820o0.m272552d(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m272552d(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m272551c(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m272553e(final java.lang.String r20, java.util.List<c52.FlightsJourneySummaryHeadingData> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            r0 = r20
            r1 = r23
            r2 = r24
            r3 = 3567654(0x367026, float:4.999348E-39)
            r4 = r22
            androidx.compose.runtime.a r15 = r4.mo12172C(r3)
            r4 = r2 & 1
            if (r4 == 0) goto L16
            r4 = r1 | 6
            goto L26
        L16:
            r4 = r1 & 6
            if (r4 != 0) goto L25
            boolean r4 = r15.mo12268t(r0)
            if (r4 == 0) goto L22
            r4 = 4
            goto L23
        L22:
            r4 = 2
        L23:
            r4 = r4 | r1
            goto L26
        L25:
            r4 = r1
        L26:
            r5 = r2 & 2
            if (r5 == 0) goto L2f
            r4 = r4 | 48
        L2c:
            r6 = r21
            goto L41
        L2f:
            r6 = r1 & 48
            if (r6 != 0) goto L2c
            r6 = r21
            boolean r7 = r15.mo12203Q(r6)
            if (r7 == 0) goto L3e
            r7 = 32
            goto L40
        L3e:
            r7 = 16
        L40:
            r4 = r4 | r7
        L41:
            r7 = r4 & 19
            r8 = 18
            if (r7 != r8) goto L53
            boolean r7 = r15.mo12229d()
            if (r7 != 0) goto L4e
            goto L53
        L4e:
            r15.mo12256p()
            r3 = r6
            goto L9c
        L53:
            r7 = 0
            if (r5 == 0) goto L58
            r5 = r7
            goto L59
        L58:
            r5 = r6
        L59:
            boolean r6 = androidx.compose.runtime.C3049b.m12463J()
            if (r6 == 0) goto L65
            r6 = -1
            java.lang.String r8 = "com.eg.shareduicomponents.flights.flightsinfosite.journeysummary.FlightsJourneySummaryLoadingContainer (FlightsJourneySummaryLoadingContainer.kt:25)"
            androidx.compose.runtime.C3049b.m12472S(r3, r4, r6, r8)
        L65:
            sb3.c r8 = sb3.EnumC68178c.f272728e
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.p019ui.Modifier.INSTANCE
            r4 = 0
            r6 = 1
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.layout.C2043r1.m7573h(r3, r4, r6, r7)
            z42.o0$a r4 = new z42.o0$a
            r4.<init>(r5, r0)
            r7 = 54
            r9 = -360489880(0xffffffffea835c68, float:-7.940283E25)
            v0.a r14 = p658v0.C76975c.m241308e(r9, r6, r4, r15, r7)
            r17 = 6
            r18 = 1004(0x3ec, float:1.407E-42)
            r4 = 0
            r6 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r16 = 24630(0x6036, float:3.4514E-41)
            r19 = r5
            r5 = r3
            r3 = r19
            com.expediagroup.egds.components.core.composables.C18436j.m46020j(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            boolean r4 = androidx.compose.runtime.C3049b.m12463J()
            if (r4 == 0) goto L9c
            androidx.compose.runtime.C3049b.m12471R()
        L9c:
            n0.i2 r4 = r15.mo12181F()
            if (r4 == 0) goto Laa
            z42.m0 r5 = new z42.m0
            r5.<init>()
            r4.mo12535a(r5)
        Laa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z42.C86820o0.m272553e(java.lang.String, java.util.List, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m272554f(String str, List list, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m272553e(str, list, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
