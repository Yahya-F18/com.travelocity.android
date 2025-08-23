package wd2;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.AmenityData;
import cd2.PerkData;
import ce3.C8037a0;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import ge3.EnumC29778b;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import p307i2.C33529t;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qr1.C62959d;
import qr1.C62963h;
import wc3.AbstractC79166b;

/* compiled from: LodgingAmenitiesSectionView.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u001aC\u0010\n\u001a\u00020\t2\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\r\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a!\u0010\u0010\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"", "Lcd2/a;", Constants.HOTEL_FILTER_AMENITIES_KEY, "Lcd2/i1;", "perks", "Landroidx/compose/ui/Modifier;", "modifier", "", "isCar", "", "j", "(Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", "perkData", "s", "(Lcd2/i1;Landroidx/compose/runtime/a;I)V", "amenityData", "n", "(Lcd2/a;ZLandroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wd2.l */
/* loaded from: classes19.dex */
public final class C79243l {

    /* compiled from: LodgingAmenitiesSectionView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wd2.l$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<PerkData> f326523d;

        /* renamed from: e */
        public final /* synthetic */ List<AmenityData> f326524e;

        /* renamed from: f */
        public final /* synthetic */ boolean f326525f;

        public a(List<PerkData> list, List<AmenityData> list2, boolean z14) {
            this.f326523d = list;
            this.f326524e = list2;
            this.f326525f = z14;
        }

        /* renamed from: a */
        public final void m249780a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1542188940, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.AmenitiesSectionView.<anonymous> (LodgingAmenitiesSectionView.kt:48)");
            }
            List<PerkData> list = this.f326523d;
            interfaceC3048a.mo12271u(817574484);
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    C79243l.m249775s((PerkData) it.next(), interfaceC3048a, 0);
                }
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            List<AmenityData> list2 = this.f326524e;
            if (list2 != null) {
                boolean z14 = this.f326525f;
                Iterator<T> it4 = list2.iterator();
                while (it4.hasNext()) {
                    C79243l.m249770n((AmenityData) it4.next(), z14, interfaceC3048a, C62959d.f251130g);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m249780a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m249766j(final java.util.List<cd2.AmenityData> r17, final java.util.List<cd2.PerkData> r18, androidx.compose.p019ui.Modifier r19, boolean r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.C79243l.m249766j(java.util.List, java.util.List, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m249767k(List list, List list2, Modifier modifier, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m249766j(list, list2, modifier, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m249768l(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m249769m(List list, List list2, Modifier modifier, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m249766j(list, list2, modifier, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m249770n(final AmenityData amenityData, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier modifierM241495c;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2010989210);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(amenityData) : interfaceC3048aMo12172C.mo12203Q(amenityData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2010989210, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.Amenity (LodgingAmenitiesSectionView.kt:67)");
            }
            if (amenityData != null) {
                InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
                C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM6657c = FocusableKt.m6657c(companion, true, null, 2, null);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, cVarM12806i, interfaceC3048aMo12172C, 48);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6657c);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                if (z14) {
                    interfaceC3048aMo12172C.mo12271u(2099432302);
                    interfaceC3048aMo12172C.mo12271u(1591745409);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(amenityData);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: wd2.h
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C79243l.m249773q(amenityData, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    modifierM241495c = C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(2099660803);
                    interfaceC3048aMo12172C.mo12271u(1591753121);
                    boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(amenityData);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: wd2.i
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C79243l.m249771o(amenityData, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    modifierM241495c = C77028m.m241495c(companion, (Function1) objMo12199O2);
                    interfaceC3048aMo12172C.mo12262r();
                }
                C62963h.m195963d(modifierM241495c, amenityData.getIcon(), null, null, null, null, interfaceC3048aMo12172C, C62959d.f251130g << 3, 60);
                String text = amenityData.getText();
                AbstractC52073a.b bVar = new AbstractC52073a.b(null, null, 0, null, 15, null);
                int iM99604b = C33529t.INSTANCE.m99604b();
                Modifier modifierM15206a = C3519q2.m15206a(companion, "SRPCardAmenityText");
                interfaceC3048aMo12172C.mo12271u(1591771992);
                boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(amenityData);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: wd2.j
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C79243l.m249772p(amenityData, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(text, bVar, C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O3, 1, null), iM99604b, 2, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 27648, 32);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wd2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79243l.m249774r(amenityData, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m249771o(AmenityData amenityData, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        String contentDescription = amenityData.getIcon().getContentDescription();
        if (contentDescription == null) {
            contentDescription = "";
        }
        C77035t.m241632d0(clearAndSetSemantics, contentDescription);
        C77035t.m241666u0(clearAndSetSemantics, "SRPCardAmenityIcon");
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m249772p(AmenityData amenityData, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, amenityData.getText());
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m249773q(AmenityData amenityData, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String contentDescription = amenityData.getIcon().getContentDescription();
        if (contentDescription == null) {
            contentDescription = "";
        }
        C77035t.m241632d0(semantics, contentDescription);
        C77035t.m241666u0(semantics, "SRPCardAmenityIcon");
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m249774r(AmenityData amenityData, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m249770n(amenityData, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m249775s(final PerkData perkData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1830388764);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(perkData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1830388764, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.Perk (LodgingAmenitiesSectionView.kt:54)");
            }
            if (perkData == null || perkData.getTheme() == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wd2.f
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C79243l.m249776t(perkData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Integer numM195972m = C62963h.m195972m(perkData.getGraphic(), null, interfaceC3048aMo12172C, 0, 1);
            AbstractC79166b.a aVar = numM195972m != null ? new AbstractC79166b.a(numM195972m.intValue(), null, null, 6, null) : null;
            EnumC29778b theme = perkData.getTheme();
            String text = perkData.getText();
            String accessibility = perkData.getAccessibility();
            if (accessibility == null) {
                accessibility = perkData.getText();
            }
            C8037a0.m33082e(theme, null, text, aVar, accessibility, interfaceC3048aMo12172C, AbstractC79166b.a.f326108e << 9, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: wd2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79243l.m249777u(perkData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m249776t(PerkData perkData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m249775s(perkData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m249777u(PerkData perkData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m249775s(perkData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
