package xn2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import j30.TravellerSearchQuery;
import ke.Mark;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l30.HighlightedText;
import l30.TravellerSearchSummary;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qr1.C62959d;
import qr1.C62963h;
import qr1.C62970o;
import qr1.C62974s;
import sb3.EGDSCardAttributes;
import tn2.C73786d;

/* compiled from: TravelerQACardView.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a+\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a1\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a3\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a3\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\u0013\u001a1\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lj30/b$d;", "overlayData", "", "isContentSection", "", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Lj30/b$d;ZLandroidx/compose/runtime/a;II)Lkotlin/Unit;", "", TextNodeElement.JSON_PROPERTY_TEXT, "titleTestTag", "Lmd3/a;", HeadingElement.JSON_PROPERTY_TEXT_STYLE, "isNativePLVCForTravelerQnA", "k", "(Ljava/lang/String;Ljava/lang/String;Lmd3/a;ZLandroidx/compose/runtime/a;II)V", "isNativePLVC", "n", "(Landroidx/compose/ui/Modifier;ZLj30/b$d;ZLandroidx/compose/runtime/a;II)V", "g", "i", "(Landroidx/compose/ui/Modifier;Lj30/b$d;ZZLandroidx/compose/runtime/a;II)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xn2.k */
/* loaded from: classes2.dex */
public final class C83497k {

    /* compiled from: TravelerQACardView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xn2.k$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSCardAttributes f344269d;

        public a(EGDSCardAttributes eGDSCardAttributes) {
            this.f344269d = eGDSCardAttributes;
        }

        /* renamed from: a */
        public final void m263136a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1776131503, i14, -1, "com.eg.shareduicomponents.product.travelerQA.views.TravellerOverlayCardView.<anonymous> (TravelerQACardView.kt:129)");
            }
            C18436j.m46018h(this.f344269d, null, null, interfaceC3048a, EGDSCardAttributes.f272704i, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m263136a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TravelerQACardView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xn2.k$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f344270d;

        /* renamed from: e */
        public final /* synthetic */ boolean f344271e;

        /* renamed from: f */
        public final /* synthetic */ TravellerSearchQuery.Data f344272f;

        /* renamed from: g */
        public final /* synthetic */ boolean f344273g;

        public b(Modifier modifier, boolean z14, TravellerSearchQuery.Data data, boolean z15) {
            this.f344270d = modifier;
            this.f344271e = z14;
            this.f344272f = data;
            this.f344273g = z15;
        }

        /* renamed from: a */
        public final void m263137a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1397107102, i14, -1, "com.eg.shareduicomponents.product.travelerQA.views.TravellerOverlayCardView.<anonymous> (TravelerQACardView.kt:99)");
            }
            C83497k.m263127g(this.f344270d, this.f344271e, this.f344272f, this.f344273g, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m263137a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: f */
    public static final Unit m263126f(Modifier modifier, @NotNull TravellerSearchQuery.Data overlayData, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        InterfaceC3048a interfaceC3048a2;
        Unit unit;
        Intrinsics.checkNotNullParameter(overlayData, "overlayData");
        interfaceC3048a.mo12271u(-1076278447);
        if ((i15 & 1) != 0) {
            modifier = Modifier.INSTANCE;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1076278447, i14, -1, "com.eg.shareduicomponents.product.travelerQA.views.TravelerQAAIContent (TravelerQACardView.kt:53)");
        }
        HighlightedText highlightedTextM232647a = z14 ? C73786d.m232647a(overlayData) : C73786d.m232651e(overlayData);
        String str = z14 ? "TravelerQAAISectionViewContent" : "TravelerQAReviewsSectionContent";
        interfaceC3048a.mo12271u(-84689233);
        if (highlightedTextM232647a == null) {
            unit = null;
            interfaceC3048a2 = interfaceC3048a;
        } else {
            Modifier modifierM15206a = C3519q2.m15206a(modifier, str);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a2 = interfaceC3048a;
            C83473c.m263084b(null, false, highlightedTextM232647a, highlightedTextM232647a.getText(), Integer.MAX_VALUE, interfaceC3048a2, 24576, 3);
            interfaceC3048a2.mo12244l();
            unit = Unit.f159932a;
        }
        interfaceC3048a2.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a2.mo12262r();
        return unit;
    }

    /* renamed from: g */
    public static final void m263127g(Modifier modifier, boolean z14, @NotNull final TravellerSearchQuery.Data overlayData, final boolean z15, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final boolean z16;
        float fM48112A5;
        Intrinsics.checkNotNullParameter(overlayData, "overlayData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(612473211);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i18 = i15 & 2;
        if (i18 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(overlayData) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z15) ? 2048 : 1024;
        }
        int i19 = i16;
        if ((i19 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z16 = z14;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                z14 = true;
            }
            z16 = z14;
            if (C3049b.m12463J()) {
                C3049b.m12472S(612473211, i19, -1, "com.eg.shareduicomponents.product.travelerQA.views.TravelerQAOverlayCardContent (TravelerQACardView.kt:139)");
            }
            C2008g c2008g = C2008g.f10113a;
            if (z15) {
                interfaceC3048aMo12172C.mo12271u(900993265);
                fM48112A5 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
            } else {
                interfaceC3048aMo12172C.mo12271u(900994097);
                fM48112A5 = C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b);
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7434o(fM48112A5), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            int i24 = (i19 >> 3) & 112;
            int i25 = (i19 << 3) & 896;
            m263126f(Modifier.INSTANCE, overlayData, z16, interfaceC3048aMo12172C, i24 | 6 | i25, 0);
            m263129i(null, overlayData, z16, z15, interfaceC3048aMo12172C, i24 | i25 | (i19 & 7168), 1);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xn2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83497k.m263128h(modifier2, z16, overlayData, z15, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m263128h(Modifier modifier, boolean z14, TravellerSearchQuery.Data data, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m263127g(modifier, z14, data, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m263129i(Modifier modifier, @NotNull final TravellerSearchQuery.Data overlayData, final boolean z14, final boolean z15, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        int i17;
        C18518c c18518c;
        final Modifier modifier3;
        TravellerSearchSummary.OnMark onMark;
        TravellerSearchSummary.OnIcon onIcon;
        Intrinsics.checkNotNullParameter(overlayData, "overlayData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2043202507);
        int i18 = i15 & 1;
        if (i18 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(overlayData) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z15) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i18 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(2043202507, i16, -1, "com.eg.shareduicomponents.product.travelerQA.views.TravelerQAOverlayCardFooter (TravelerQACardView.kt:163)");
            }
            TravellerSearchSummary.Graphic graphicM232648b = z14 ? C73786d.m232648b(overlayData) : C73786d.m232653g(overlayData);
            String strM232649c = z14 ? C73786d.m232649c(overlayData) : C73786d.m232654h(overlayData);
            C18518c c18518c2 = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifier4, 0.0f, c18518c2.m48112A5(interfaceC3048aMo12172C, i19), 0.0f, 0.0f, 13, null);
            Modifier modifier5 = modifier4;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            TravellerSearchSummary.Graphic graphic = graphicM232648b;
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Icon icon = (graphic == null || (onIcon = graphic.getOnIcon()) == null) ? null : onIcon.getIcon();
            interfaceC3048aMo12172C.mo12271u(1151041893);
            if (icon == null) {
                c18518c = c18518c2;
                i17 = i19;
            } else {
                i17 = i19;
                c18518c = c18518c2;
                C62963h.m195963d(null, C62963h.m195969j(icon, null, null, 3, null), null, null, z14 ? "TravelerQAOverlayFooterIcon" : "TravelerQAReviewFooterIcon", null, interfaceC3048aMo12172C, C62959d.f251130g << 3, 45);
            }
            interfaceC3048aMo12172C.mo12262r();
            Mark mark = (graphic == null || (onMark = graphic.getOnMark()) == null) ? null : onMark.getMark();
            interfaceC3048aMo12172C.mo12271u(1151050053);
            if (mark != null) {
                C62974s.m195993d(null, C62974s.m196001l(mark, null, 1, null), null, false, z14 ? "TravelerQAOverlayFooterIcon" : "TravelerQAReviewFooterIcon", null, interfaceC3048aMo12172C, C62970o.f251191d << 3, 45);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1151057363);
            if (z15) {
                C2049t1.m7612a(C2043r1.m7557A(Modifier.INSTANCE, c18518c.m48517z5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1151061864);
            if (strM232649c != null) {
                C18465v0.m46468a(strM232649c, new AbstractC52073a.a(EnumC52076d.f208148e, null, 0, null, 14, null), C3519q2.m15206a(Modifier.INSTANCE, z14 ? "TravelerQAOverlayFooterText" : "TravelerQAOverlayReviewFooterText"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.a.f208125f << 3, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xn2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83497k.m263130j(modifier3, overlayData, z14, z15, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m263130j(Modifier modifier, TravellerSearchQuery.Data data, boolean z14, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m263129i(modifier, data, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m263131k(@org.jetbrains.annotations.NotNull final java.lang.String r12, @org.jetbrains.annotations.NotNull final java.lang.String r13, @org.jetbrains.annotations.NotNull final md3.AbstractC52073a r14, boolean r15, androidx.compose.runtime.InterfaceC3048a r16, final int r17, final int r18) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xn2.C83497k.m263131k(java.lang.String, java.lang.String, md3.a, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m263132l(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m263133m(String str, String str2, AbstractC52073a abstractC52073a, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m263131k(str, str2, abstractC52073a, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0179  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m263134n(androidx.compose.p019ui.Modifier r21, boolean r22, @org.jetbrains.annotations.NotNull final j30.TravellerSearchQuery.Data r23, final boolean r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xn2.C83497k.m263134n(androidx.compose.ui.Modifier, boolean, j30.b$d, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final Unit m263135o(Modifier modifier, boolean z14, TravellerSearchQuery.Data data, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m263134n(modifier, z14, data, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
