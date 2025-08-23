package di2;

import af2.FooterMessageData;
import af2.GuestRating;
import af2.GuestRatingSection;
import af2.ProductAmenity;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.LodgingCardData;
import cd3.AbstractC7990d;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18435i0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import di2.C22001r0;
import ge.EgdsGraphicText;
import ge.EgdsHeading;
import ge.EgdsPlainText;
import ge.EgdsStandardBadge;
import ge.EgdsStylizedText;
import gi2.C30153a;
import io.ably.lib.transport.Defaults;
import iq1.C35325f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCard;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import qq1.C62919e0;
import qq1.C62928j;
import qq1.C62931l;
import qr1.C62959d;
import qr1.C62963h;
import vb3.EnumC77608b;
import vq1.C78226i;
import xc3.EnumC82459c;
import xc3.EnumC82460d;
import za3.C87004d;
import zh2.AbstractC87370i;
import zh2.EnumC87377p;

/* compiled from: LodgingProductSummarySection.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u001aZ\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062#\b\u0002\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aX\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\bH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001aX\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\bH\u0007¢\u0006\u0004\b\u0014\u0010\u0013\u001aH\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062#\b\u0002\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\bH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\u001c\u001a\u00020\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001f\u0010 \u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b \u0010!\u001a\u001d\u0010$\u001a\u00020\r2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\"H\u0003¢\u0006\u0004\b$\u0010%\u001a\u0017\u0010(\u001a\u00020\r2\u0006\u0010'\u001a\u00020&H\u0001¢\u0006\u0004\b(\u0010)\u001a\u0017\u0010,\u001a\u00020\r2\u0006\u0010+\u001a\u00020*H\u0001¢\u0006\u0004\b,\u0010-¨\u0006."}, m122960d2 = {"Lcd2/k;", "card", "Lzh2/p;", "lodgingProductCardType", "Landroidx/compose/ui/Modifier;", "modifier", "Loy/c1$u0;", "shoppingJoinListContainer", "Lkotlin/Function1;", "Lzh2/i;", "Lkotlin/ParameterName;", "name", "interaction", "", "lodgingProductCardInteractions", "C", "(Lcd2/k;Lzh2/p;Landroidx/compose/ui/Modifier;Loy/c1$u0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "lodgingProductCard", "t", "(Landroidx/compose/ui/Modifier;Lcd2/k;Lzh2/p;Loy/c1$u0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "A", "Laf2/h;", "guestRatingSection", Defaults.ABLY_VERSION_PARAM, "(Laf2/h;Loy/c1$u0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "Laf2/y;", Constants.HOTEL_FILTER_AMENITIES_KEY, "n", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Laf2/f;", "footerMessage", "p", "(Laf2/f;Lzh2/p;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function0;", "onCloseClick", "H", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Loy/c1$d0;", GrowthMobileProviderImpl.MESSAGE, "F", "(Loy/c1$d0;Landroidx/compose/runtime/a;I)V", "", TextNodeElement.JSON_PROPERTY_TEXT, "y", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: di2.r0 */
/* loaded from: classes19.dex */
public final class C22001r0 {

    /* compiled from: LodgingProductSummarySection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: di2.r0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ProductAmenity> f76045d;

        public a(List<ProductAmenity> list) {
            this.f76045d = list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m64571i(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m64572k(InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m64573h(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1079974559, i14, -1, "com.eg.shareduicomponents.lodgingProductCard.summary.AmenitiesSectionView.<anonymous> (LodgingProductSummarySection.kt:279)");
            }
            List<ProductAmenity> list = this.f76045d;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (ProductAmenity productAmenity : list) {
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(companion, "LodgingProductCardSummaryAmenities");
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(modifierM15206a, 0.0f, c18518c.m48112A5(interfaceC3048a2, i15), 0.0f, 0.0f, 13, null);
                interfaceC3048a2.mo12271u(-716879322);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion2.m12453a()) {
                    objMo12199O = new Function1() { // from class: di2.p0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C22001r0.a.m64571i((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM241497e = C77028m.m241497e(modifierM7352o, true, (Function1) objMo12199O);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7434o(c18518c.m48112A5(interfaceC3048a2, i15)), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048a2, 48);
                int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM241497e);
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                interfaceC3048a2.mo12271u(718984197);
                Object objMo12199O2 = interfaceC3048a2.mo12199O();
                if (objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: di2.q0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C22001r0.a.m64572k((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O2);
                }
                interfaceC3048a2.mo12262r();
                C62963h.m195963d(C77028m.m241495c(companion, (Function1) objMo12199O2), productAmenity.getIcon(), null, null, null, null, interfaceC3048a2, C62959d.f251130g << 3, 60);
                String text = productAmenity.getText();
                if (text == null) {
                    text = "";
                }
                interfaceC3048a2 = interfaceC3048a;
                C18465v0.m46468a(text, new AbstractC52073a.b(null, null, 0, null, 15, null), null, 0, 1, null, interfaceC3048a2, (AbstractC52073a.b.f208126f << 3) | 24576, 44);
                interfaceC3048a.mo12244l();
                arrayList.add(Unit.f159932a);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m64573h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingProductSummarySection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: di2.r0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C20475j f76046d;

        public b(C20475j c20475j) {
            this.f76046d = c20475j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m64575h(C20475j c20475j) {
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m64576g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1575437208, i14, -1, "com.eg.shareduicomponents.lodgingProductCard.summary.FooterMessageItemView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LodgingProductSummarySection.kt:342)");
            }
            interfaceC3048a.mo12271u(1155496571);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f76046d);
            final C20475j c20475j = this.f76046d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: di2.s0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C22001r0.b.m64575h(c20475j);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C22001r0.m64540H((Function0) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m64576g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingProductSummarySection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: di2.r0$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ GuestRatingSection f76047d;

        /* renamed from: e */
        public final /* synthetic */ LodgingCard.ShoppingJoinListContainer f76048e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC87370i, Unit> f76049f;

        /* JADX WARN: Multi-variable type inference failed */
        public c(GuestRatingSection guestRatingSection, LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer, Function1<? super AbstractC87370i, Unit> function1) {
            this.f76047d = guestRatingSection;
            this.f76048e = shoppingJoinListContainer;
            this.f76049f = function1;
        }

        /* renamed from: a */
        public final void m64577a(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-609925601, i14, -1, "com.eg.shareduicomponents.lodgingProductCard.summary.GuestRatingSection.<anonymous> (LodgingProductSummarySection.kt:253)");
            }
            EgdsStandardBadge badge = this.f76047d.getBadge();
            interfaceC3048a.mo12271u(-1806125131);
            if (badge == null) {
                interfaceC3048a2 = interfaceC3048a;
            } else {
                interfaceC3048a2 = interfaceC3048a;
                C35325f.m105605c(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048a, C18518c.f60318b), 0.0f, 11, null), badge, EnumC77608b.f316456j, interfaceC3048a2, 384, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            GuestRatingSection guestRatingSection = this.f76047d;
            LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer = this.f76048e;
            Function1<AbstractC87370i, Unit> function1 = this.f76049f;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a2, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a2.mo12271u(-1559627713);
            Iterator<T> it = guestRatingSection.m2527b().iterator();
            while (it.hasNext()) {
                C22006u.m64580c((GuestRating) it.next(), shoppingJoinListContainer, function1, interfaceC3048a2, 0, 0);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m64577a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingProductSummarySection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: di2.r0$d */
    public /* synthetic */ class d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f76050a;

        static {
            int[] iArr = new int[EnumC87377p.values().length];
            try {
                iArr[EnumC87377p.f361756d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC87377p.f361757e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f76050a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x016e  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m64533A(androidx.compose.p019ui.Modifier r25, @org.jetbrains.annotations.NotNull final cd2.LodgingCardData r26, @org.jetbrains.annotations.NotNull final zh2.EnumC87377p r27, p497oy.LodgingCard.ShoppingJoinListContainer r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super zh2.AbstractC87370i, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 894
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: di2.C22001r0.m64533A(androidx.compose.ui.Modifier, cd2.k, zh2.p, oy.c1$u0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: B */
    public static final Unit m64534B(Modifier modifier, LodgingCardData lodgingCardData, EnumC87377p enumC87377p, LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m64533A(modifier, lodgingCardData, enumC87377p, shoppingJoinListContainer, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m64535C(@org.jetbrains.annotations.NotNull final cd2.LodgingCardData r16, @org.jetbrains.annotations.NotNull final zh2.EnumC87377p r17, androidx.compose.p019ui.Modifier r18, p497oy.LodgingCard.ShoppingJoinListContainer r19, kotlin.jvm.functions.Function1<? super zh2.AbstractC87370i, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: di2.C22001r0.m64535C(cd2.k, zh2.p, androidx.compose.ui.Modifier, oy.c1$u0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: D */
    public static final Unit m64536D(AbstractC87370i it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m64537E(LodgingCardData lodgingCardData, EnumC87377p enumC87377p, Modifier modifier, LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m64535C(lodgingCardData, enumC87377p, modifier, shoppingJoinListContainer, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m64538F(@NotNull final LodgingCard.Message message, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(message, "message");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(943158989);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(message) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(943158989, i15, -1, "com.eg.shareduicomponents.lodgingProductCard.summary.Message (LodgingProductSummarySection.kt:390)");
            }
            EgdsPlainText egdsPlainText = message.getEgdsTextWrapper().getEgdsPlainText();
            interfaceC3048aMo12172C.mo12271u(1400432580);
            if (egdsPlainText != null) {
                C18465v0.m46468a(egdsPlainText.getText(), new AbstractC52073a.c(EnumC52076d.f208148e, EnumC52075c.f208135f, 0, null, 12, null), C3519q2.m15206a(Modifier.INSTANCE, "LodgingProductCardSummaryMessages"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            EgdsGraphicText egdsGraphicText = message.getEgdsTextWrapper().getEgdsGraphicText();
            interfaceC3048aMo12172C.mo12271u(1400444821);
            if (egdsGraphicText != null) {
                C62928j.m195884k(C3519q2.m15206a(Modifier.INSTANCE, "LodgingProductCardSummaryMessages"), 0.0f, egdsGraphicText, new AbstractC52073a.c(EnumC52076d.f208148e, EnumC52075c.f208135f, 0, null, 12, null), null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 9) | 6, 18);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            EgdsStylizedText egdsStylizedText = message.getEgdsTextWrapper().getEgdsStylizedText();
            if (egdsStylizedText != null) {
                C62919e0.m195855b(C3519q2.m15206a(Modifier.INSTANCE, "EGDSStylizedText"), egdsStylizedText, 0, 0, 0, interfaceC3048aMo12172C, 6, 28);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: di2.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22001r0.m64539G(message, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m64539G(LodgingCard.Message message, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64538F(message, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m64540H(final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(145652146);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(145652146, i15, -1, "com.eg.shareduicomponents.lodgingProductCard.summary.ProductPoliciesBottomSheet (LodgingProductSummarySection.kt:358)");
            }
            EnumC2743g2 enumC2743g2 = EnumC2743g2.Expanded;
            C2738f2 c2738f2M10779j = C2733e2.m10779j(enumC2743g2, null, null, false, interfaceC3048aMo12172C, 6, 14);
            if (c2738f2M10779j.m10805e() == enumC2743g2) {
                C87004d.m273023d(new AbstractC7990d.b(function0, null, false, C21966a.f75961a.m64482a(), 2, null), C3519q2.m15206a(Modifier.INSTANCE, "ProductSummaryPoliciesSectionBottomSheet"), c2738f2M10779j, false, null, interfaceC3048aMo12172C, AbstractC7990d.b.f41029f | 48 | (C2738f2.f14586e << 6), 24);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            } else {
                function0.invoke();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: di2.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22001r0.m64541I(function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m64541I(Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64540H(function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m64556n(final java.util.List<af2.ProductAmenity> r16, androidx.compose.p019ui.Modifier r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) {
        /*
            r0 = r16
            r1 = r19
            r2 = r20
            r3 = -1461623833(0xffffffffa8e163e7, float:-2.5023344E-14)
            r4 = r18
            androidx.compose.runtime.a r12 = r4.mo12172C(r3)
            r4 = r2 & 1
            if (r4 == 0) goto L16
            r4 = r1 | 6
            goto L26
        L16:
            r4 = r1 & 6
            if (r4 != 0) goto L25
            boolean r4 = r12.mo12203Q(r0)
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
            r6 = r17
            goto L41
        L2f:
            r6 = r1 & 48
            if (r6 != 0) goto L2c
            r6 = r17
            boolean r7 = r12.mo12268t(r6)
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
            boolean r7 = r12.mo12229d()
            if (r7 != 0) goto L4e
            goto L53
        L4e:
            r12.mo12256p()
            r15 = r6
            goto L98
        L53:
            if (r5 == 0) goto L59
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.p019ui.Modifier.INSTANCE
            r15 = r5
            goto L5a
        L59:
            r15 = r6
        L5a:
            boolean r5 = androidx.compose.runtime.C3049b.m12463J()
            if (r5 == 0) goto L66
            r5 = -1
            java.lang.String r6 = "com.eg.shareduicomponents.lodgingProductCard.summary.AmenitiesSectionView (LodgingProductSummarySection.kt:273)"
            androidx.compose.runtime.C3049b.m12472S(r3, r4, r5, r6)
        L66:
            java.lang.String r3 = "LodgingProductCardChangeActionContainer"
            androidx.compose.ui.Modifier r4 = androidx.compose.p019ui.platform.C3519q2.m15206a(r15, r3)
            com.expediagroup.egds.tokens.c r3 = com.expediagroup.egds.tokens.C18518c.f60317a
            int r5 = com.expediagroup.egds.tokens.C18518c.f60318b
            float r7 = r3.m48112A5(r12, r5)
            di2.r0$a r3 = new di2.r0$a
            r3.<init>(r0)
            r5 = 54
            r6 = 1079974559(0x405f1a9f, float:3.4859998)
            r8 = 1
            v0.a r11 = p658v0.C76975c.m241308e(r6, r8, r3, r12, r5)
            r13 = 12582912(0xc00000, float:1.7632415E-38)
            r14 = 118(0x76, float:1.65E-43)
            r5 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            com.google.accompanist.flowlayout.FlowKt.m49505b(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto L98
            androidx.compose.runtime.C3049b.m12471R()
        L98:
            n0.i2 r3 = r12.mo12181F()
            if (r3 == 0) goto La6
            di2.f0 r4 = new di2.f0
            r4.<init>()
            r3.mo12535a(r4)
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: di2.C22001r0.m64556n(java.util.List, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final Unit m64557o(List list, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m64556n(list, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m64558p(@NotNull final FooterMessageData footerMessage, @NotNull final EnumC87377p lodgingProductCardType, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        AbstractC52073a aVar;
        InterfaceC3048a interfaceC3048a3;
        Intrinsics.checkNotNullParameter(footerMessage, "footerMessage");
        Intrinsics.checkNotNullParameter(lodgingProductCardType, "lodgingProductCardType");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1436300384);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(footerMessage) : interfaceC3048aMo12172C.mo12203Q(footerMessage) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(lodgingProductCardType) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a3 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1436300384, i15, -1, "com.eg.shareduicomponents.lodgingProductCard.summary.FooterMessageItemView (LodgingProductSummarySection.kt:306)");
            }
            interfaceC3048aMo12172C.mo12271u(1881921795);
            final C20475j c20475j = new C20475j();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            if (footerMessage.getMark() == null) {
                interfaceC3048aMo12172C.mo12271u(-1789894918);
                String text = footerMessage.getText();
                int i16 = d.f76050a[lodgingProductCardType.ordinal()];
                if (i16 == 1) {
                    aVar = new AbstractC52073a.a(null, footerMessage.getStyle().getValue(), 0, null, 13, null);
                } else {
                    if (i16 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    aVar = new AbstractC52073a.c(null, footerMessage.getStyle().getValue(), 0, null, 13, null);
                }
                C18465v0.m46468a(text, aVar, C3519q2.m15206a(Modifier.INSTANCE, "LodgingProductCardSummaryFooterMessage"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | 384, 56);
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048aMo12172C.mo12271u(-1789335833);
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(companion, "ProductSummaryPoliciesSectionContainer");
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
                Modifier modifierM15206a2 = C3519q2.m15206a(companion, "LodgingProductCardSummaryFooterMessage");
                interfaceC3048aMo12172C.mo12271u(854785223);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion3.m12453a()) {
                    objMo12199O = new Function0() { // from class: di2.m0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C22001r0.m64559q();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM245677h = C78226i.m245677h(modifierM15206a2, "PRODUCT_SUMMARY_EVENT_ACTION_LOCATION", false, true, (Function0) objMo12199O, 2, null);
                String text2 = footerMessage.getText();
                EnumC82459c enumC82459c = EnumC82459c.f340385f;
                EnumC82460d enumC82460dM89983a = C30153a.m89983a(footerMessage.getStyle().getValue());
                interfaceC3048aMo12172C.mo12271u(854794221);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c20475j);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion3.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: di2.n0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C22001r0.m64560r(c20475j);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18435i0.m46004a(modifierM245677h, text2, null, enumC82460dM89983a, enumC82459c, false, (Function0) objMo12199O2, interfaceC3048aMo12172C, 221184, 4);
                InterfaceC3048a interfaceC3048a4 = interfaceC3048aMo12172C;
                interfaceC3048a4.mo12244l();
                interfaceC3048a4.mo12262r();
                interfaceC3048a2 = interfaceC3048a4;
            }
            interfaceC3048a3 = interfaceC3048a2;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
                interfaceC3048a3 = interfaceC3048a2;
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a3.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: di2.o0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22001r0.m64561s(footerMessage, lodgingProductCardType, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m64559q() {
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m64560r(C20475j c20475j) {
        C20475j.m59705i(c20475j, new BottomSheetDialogData(null, C76975c.m241306c(-1575437208, true, new b(c20475j)), 0, 5, null), false, false, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m64561s(FooterMessageData footerMessageData, EnumC87377p enumC87377p, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64558p(footerMessageData, enumC87377p, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x016e  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m64562t(androidx.compose.p019ui.Modifier r23, @org.jetbrains.annotations.NotNull final cd2.LodgingCardData r24, @org.jetbrains.annotations.NotNull final zh2.EnumC87377p r25, p497oy.LodgingCard.ShoppingJoinListContainer r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super zh2.AbstractC87370i, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 1177
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: di2.C22001r0.m64562t(androidx.compose.ui.Modifier, cd2.k, zh2.p, oy.c1$u0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u */
    public static final Unit m64563u(Modifier modifier, LodgingCardData lodgingCardData, EnumC87377p enumC87377p, LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m64562t(modifier, lodgingCardData, enumC87377p, shoppingJoinListContainer, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m64564v(@org.jetbrains.annotations.NotNull final af2.GuestRatingSection r22, p497oy.LodgingCard.ShoppingJoinListContainer r23, kotlin.jvm.functions.Function1<? super zh2.AbstractC87370i, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: di2.C22001r0.m64564v(af2.h, oy.c1$u0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final Unit m64565w(AbstractC87370i it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m64566x(GuestRatingSection guestRatingSection, LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m64564v(guestRatingSection, shoppingJoinListContainer, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m64567y(@NotNull final String text, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(text, "text");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(154604224);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(text) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(154604224, i15, -1, "com.eg.shareduicomponents.lodgingProductCard.summary.Heading (LodgingProductSummarySection.kt:420)");
            }
            C62931l.m195906b(C3519q2.m15206a(Modifier.INSTANCE, "LodgingProductCardSummaryHeading"), new EgdsHeading(text, um0.f202305l), null, null, 0, interfaceC3048aMo12172C, 6, 28);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: di2.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22001r0.m64568z(text, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m64568z(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64567y(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
