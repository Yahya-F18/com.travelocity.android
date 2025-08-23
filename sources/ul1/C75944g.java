package ul1;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18454s;
import com.expediagroup.egds.components.core.composables.C18460t;
import com.expediagroup.egds.tokens.C18518c;
import dl2.C22387x1;
import du3.C23268a;
import ge.EgdsExpandoLinkFragment;
import ge.EgdsHeading;
import ge.EgdsTextWrapper;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import ml1.C52519s1;
import nc3.EGDSExpandoListItem;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p587rx.PricePresentation;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import re.BookingServicingPriceDetailsFragment;
import re.BookingServicingTextFragment;
import rz2.C66903q;
import s72.C68042r;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import ul1.C75944g;
import xv3.InterfaceC84103o0;

/* compiled from: BookingServicingPriceDetails.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a'\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a/\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012²\u0006\u000e\u0010\u0011\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0011\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lre/z9;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "", "useExpandoLink", "", "r", "(Lre/z9;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", "Ltz2/v;", "tracking", "g", "(Lre/z9;Landroidx/compose/ui/Modifier;Ltz2/v;Landroidx/compose/runtime/a;I)V", "Lre/z9$b;", "it", "m", "(Lre/z9$b;Lre/z9;Landroidx/compose/ui/Modifier;Ltz2/v;Landroidx/compose/runtime/a;I)V", "expanded", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ul1.g */
/* loaded from: classes18.dex */
public final class C75944g {

    /* compiled from: BookingServicingPriceDetails.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ul1.g$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ BookingServicingPriceDetailsFragment f307737d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f307738e;

        public a(BookingServicingPriceDetailsFragment bookingServicingPriceDetailsFragment, Modifier modifier) {
            this.f307737d = bookingServicingPriceDetailsFragment;
            this.f307738e = modifier;
        }

        /* renamed from: a */
        public final void m237944a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1859793480, i14, -1, "com.eg.shareduicomponents.bookingservicing.originalbookingamount.BookingServicingExpandoLink.<anonymous>.<anonymous> (BookingServicingPriceDetails.kt:85)");
            }
            PricePresentation pricePresentation = this.f307737d.getContent().getPricePresentation();
            Modifier modifier = this.f307738e;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C22387x1.m65517c(pricePresentation, modifier, c18518c.m48120B5(interfaceC3048a, i15), c18518c.m48112A5(interfaceC3048a, i15), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m237944a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BookingServicingPriceDetails.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ul1.g$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f307739d;

        /* renamed from: e */
        public final /* synthetic */ BookingServicingPriceDetailsFragment.CollapsedLabel f307740e;

        public b(String str, BookingServicingPriceDetailsFragment.CollapsedLabel collapsedLabel) {
            this.f307739d = str;
            this.f307740e = collapsedLabel;
        }

        /* renamed from: h */
        public static final Unit m237946h(String str, InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241632d0(clearAndSetSemantics, str);
            C77035t.m241666u0(clearAndSetSemantics, "OriginalBookingAmountCardLoadedTitle");
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m237947g(InterfaceC3048a interfaceC3048a, int i14) {
            Modifier modifierM241495c;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-715729185, i14, -1, "com.eg.shareduicomponents.bookingservicing.originalbookingamount.BookingServicingExpandoList.<anonymous> (BookingServicingPriceDetails.kt:118)");
            }
            interfaceC3048a.mo12271u(1975880137);
            if (this.f307739d.length() > 0) {
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(1975882607);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f307739d);
                final String str = this.f307739d;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: ul1.h
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C75944g.b.m237946h(str, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                modifierM241495c = C77028m.m241495c(companion, (Function1) objMo12199O);
            } else {
                modifierM241495c = Modifier.INSTANCE;
            }
            interfaceC3048a.mo12262r();
            C52519s1.m165036f(this.f307740e.getBookingServicingTextFragment(), C3519q2.m15206a(modifierM241495c, "OriginalBookingAmountCardLoadedTitle"), true, um0.f202306m, 0, interfaceC3048a, 3456, 16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m237947g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BookingServicingPriceDetails.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ul1.g$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ BookingServicingPriceDetailsFragment f307741d;

        public c(BookingServicingPriceDetailsFragment bookingServicingPriceDetailsFragment) {
            this.f307741d = bookingServicingPriceDetailsFragment;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m237949h(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m237950g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1706024574, i14, -1, "com.eg.shareduicomponents.bookingservicing.originalbookingamount.BookingServicingExpandoList.<anonymous> (BookingServicingPriceDetails.kt:134)");
            }
            PricePresentation pricePresentation = this.f307741d.getContent().getPricePresentation();
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(1975905912);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ul1.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C75944g.c.m237949h((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C22387x1.m65517c(pricePresentation, C77028m.m241497e(companion, true, (Function1) objMo12199O), 0.0f, 0.0f, interfaceC3048a, 0, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m237950g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BookingServicingPriceDetails.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.originalbookingamount.BookingServicingPriceDetailsKt$BookingServicingPriceDetails$1$1", m123675f = "BookingServicingPriceDetails.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ul1.g$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f307742d;

        /* renamed from: e */
        public final /* synthetic */ BookingServicingPriceDetailsFragment f307743e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f307744f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(BookingServicingPriceDetailsFragment bookingServicingPriceDetailsFragment, InterfaceC74590v interfaceC74590v, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f307743e = bookingServicingPriceDetailsFragment;
            this.f307744f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f307743e, this.f307744f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f307742d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<BookingServicingPriceDetailsFragment.DisplayAnalytic> listM204216b = this.f307743e.getExpando().m204216b();
            if (listM204216b != null) {
                InterfaceC74590v interfaceC74590v = this.f307744f;
                Iterator<T> it = listM204216b.iterator();
                while (it.hasNext()) {
                    C68042r.m213549l(interfaceC74590v, ((BookingServicingPriceDetailsFragment.DisplayAnalytic) it.next()).getClientSideAnalytics());
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: g */
    public static final void m237931g(final BookingServicingPriceDetailsFragment bookingServicingPriceDetailsFragment, final Modifier modifier, final InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1568080589);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(bookingServicingPriceDetailsFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1568080589, i15, -1, "com.eg.shareduicomponents.bookingservicing.originalbookingamount.BookingServicingExpandoLink (BookingServicingPriceDetails.kt:58)");
            }
            final EgdsExpandoLinkFragment egdsExpandoLinkFragment = bookingServicingPriceDetailsFragment.getExpando().getExpando().getEgdsExpandoLinkFragment();
            if (egdsExpandoLinkFragment != null) {
                interfaceC3048aMo12172C.mo12271u(-449553981);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = C53513x2.m167685f(Boolean.valueOf(egdsExpandoLinkFragment.getExpanded()), null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                String collapsedLabel = egdsExpandoLinkFragment.getCollapsedLabel();
                String expandedLabel = egdsExpandoLinkFragment.getExpandedLabel();
                EnumC72105i enumC72105i = EnumC72105i.f289075f;
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "BookingServicingExpandoLink");
                boolean z14 = !m237933i(interfaceC53449i1);
                interfaceC3048aMo12172C.mo12271u(-449542216);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(egdsExpandoLinkFragment);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: ul1.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C75944g.m237935k(egdsExpandoLinkFragment, interfaceC53449i1, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241497e = C77028m.m241497e(modifierM15206a, z14, (Function1) objMo12199O2);
                boolean zM237933i = m237933i(interfaceC53449i1);
                interfaceC3048aMo12172C.mo12271u(-449530718);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(egdsExpandoLinkFragment);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: ul1.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C75944g.m237932h(interfaceC74590v, egdsExpandoLinkFragment, interfaceC53449i1, ((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18454s.m46351b(collapsedLabel, expandedLabel, enumC72105i, modifierM241497e, true, zM237933i, (Function1) objMo12199O3, C76975c.m241308e(1859793480, true, new a(bookingServicingPriceDetailsFragment, modifier), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 12607872, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ul1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C75944g.m237936l(bookingServicingPriceDetailsFragment, modifier, interfaceC74590v, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m237932h(InterfaceC74590v interfaceC74590v, EgdsExpandoLinkFragment egdsExpandoLinkFragment, InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m237934j(interfaceC53449i1, z14);
        if (z14) {
            EgdsExpandoLinkFragment.ExpandAnalytics expandAnalytics = egdsExpandoLinkFragment.getExpandAnalytics();
            C68042r.m213549l(interfaceC74590v, expandAnalytics != null ? expandAnalytics.getClientSideAnalytics() : null);
        } else {
            EgdsExpandoLinkFragment.CollapseAnalytics collapseAnalytics = egdsExpandoLinkFragment.getCollapseAnalytics();
            C68042r.m213549l(interfaceC74590v, collapseAnalytics != null ? collapseAnalytics.getClientSideAnalytics() : null);
        }
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final boolean m237933i(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: j */
    public static final void m237934j(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: k */
    public static final Unit m237935k(EgdsExpandoLinkFragment egdsExpandoLinkFragment, InterfaceC53449i1 interfaceC53449i1, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String expandedAccessibilityText = m237933i(interfaceC53449i1) ? egdsExpandoLinkFragment.getExpandedAccessibilityText() : egdsExpandoLinkFragment.getCollapsedAccessibilityText();
        if (expandedAccessibilityText == null) {
            expandedAccessibilityText = "";
        }
        C77035t.m241632d0(semantics, expandedAccessibilityText);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m237936l(BookingServicingPriceDetailsFragment bookingServicingPriceDetailsFragment, Modifier modifier, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m237931g(bookingServicingPriceDetailsFragment, modifier, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m237937m(final BookingServicingPriceDetailsFragment.CollapsedLabel collapsedLabel, final BookingServicingPriceDetailsFragment bookingServicingPriceDetailsFragment, Modifier modifier, final InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier modifier2;
        EgdsTextWrapper egdsTextWrapper;
        EgdsHeading egdsHeading;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(699624096);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(collapsedLabel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(bookingServicingPriceDetailsFragment) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(699624096, i15, -1, "com.eg.shareduicomponents.bookingservicing.originalbookingamount.BookingServicingExpandoList (BookingServicingPriceDetails.kt:102)");
            }
            interfaceC3048aMo12172C.mo12271u(-1284273283);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            String collapsedAccessibilityText = null;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.valueOf(bookingServicingPriceDetailsFragment.getExpando().getExpando().getExpanded()), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            EgdsHeading egdsHeading2 = collapsedLabel.getBookingServicingTextFragment().getPrimary().getEgdsTextWrapper().getEgdsHeading();
            String text = egdsHeading2 != null ? egdsHeading2.getText() : null;
            if (text == null) {
                text = "";
            }
            BookingServicingTextFragment.Secondary secondary = collapsedLabel.getBookingServicingTextFragment().getSecondary();
            String text2 = (secondary == null || (egdsTextWrapper = secondary.getEgdsTextWrapper()) == null || (egdsHeading = egdsTextWrapper.getEgdsHeading()) == null) ? null : egdsHeading.getText();
            String str = text + (text2 != null ? text2 : "");
            if (m237938n(interfaceC53449i1)) {
                EgdsExpandoLinkFragment egdsExpandoLinkFragment = bookingServicingPriceDetailsFragment.getExpando().getExpando().getEgdsExpandoLinkFragment();
                if (egdsExpandoLinkFragment != null) {
                    collapsedAccessibilityText = egdsExpandoLinkFragment.getExpandedAccessibilityText();
                }
            } else {
                EgdsExpandoLinkFragment egdsExpandoLinkFragment2 = bookingServicingPriceDetailsFragment.getExpando().getExpando().getEgdsExpandoLinkFragment();
                if (egdsExpandoLinkFragment2 != null) {
                    collapsedAccessibilityText = egdsExpandoLinkFragment2.getCollapsedAccessibilityText();
                }
            }
            if (collapsedAccessibilityText != null) {
                str = collapsedAccessibilityText;
            }
            boolean zM237938n = m237938n(interfaceC53449i1);
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-715729185, true, new b(str, collapsedLabel), interfaceC3048aMo12172C, 54);
            InterfaceC76973a interfaceC76973aM241308e2 = C76975c.m241308e(1706024574, true, new c(bookingServicingPriceDetailsFragment), interfaceC3048aMo12172C, 54);
            interfaceC3048aMo12172C.mo12271u(-1284223111);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(bookingServicingPriceDetailsFragment);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ul1.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C75944g.m237940p(interfaceC74590v, bookingServicingPriceDetailsFragment, interfaceC53449i1, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            modifier2 = modifier;
            C18460t.m46397a(C41062e.m123518e(new EGDSExpandoListItem(interfaceC76973aM241308e, interfaceC76973aM241308e2, zM237938n, (Function1) objMo12199O2)), modifier2, false, false, false, interfaceC3048aMo12172C, ((i15 >> 3) & 112) | 384, 24);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Modifier modifier3 = modifier2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ul1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C75944g.m237941q(collapsedLabel, bookingServicingPriceDetailsFragment, modifier3, interfaceC74590v, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final boolean m237938n(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: o */
    public static final void m237939o(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: p */
    public static final Unit m237940p(InterfaceC74590v interfaceC74590v, BookingServicingPriceDetailsFragment bookingServicingPriceDetailsFragment, InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m237939o(interfaceC53449i1, z14);
        if (z14) {
            BookingServicingPriceDetailsFragment.ExpandAnalytics expandAnalytics = bookingServicingPriceDetailsFragment.getExpando().getExpando().getExpandAnalytics();
            C68042r.m213549l(interfaceC74590v, expandAnalytics != null ? expandAnalytics.getClientSideAnalytics() : null);
        } else {
            BookingServicingPriceDetailsFragment.CollapseAnalytics collapseAnalytics = bookingServicingPriceDetailsFragment.getExpando().getExpando().getCollapseAnalytics();
            C68042r.m213549l(interfaceC74590v, collapseAnalytics != null ? collapseAnalytics.getClientSideAnalytics() : null);
        }
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m237941q(BookingServicingPriceDetailsFragment.CollapsedLabel collapsedLabel, BookingServicingPriceDetailsFragment bookingServicingPriceDetailsFragment, Modifier modifier, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m237937m(collapsedLabel, bookingServicingPriceDetailsFragment, modifier, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m237942r(@NotNull final BookingServicingPriceDetailsFragment data, Modifier modifier, boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final boolean z15;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1474156000);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z15 = z14;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            z15 = i18 != 0 ? false : z14;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1474156000, i16, -1, "com.eg.shareduicomponents.bookingservicing.originalbookingamount.BookingServicingPriceDetails (BookingServicingPriceDetails.kt:33)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            Boolean bool = Boolean.TRUE;
            interfaceC3048aMo12172C.mo12271u(-738578838);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new d(data, tracking, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "BookingServicingPriceDetails");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            interfaceC3048aMo12172C.mo12271u(-886622312);
            BookingServicingPriceDetailsFragment.CollapsedLabel collapsedLabel = data.getExpando().getCollapsedLabel();
            if (z15) {
                interfaceC3048aMo12172C.mo12271u(1902549306);
                m237931g(data, modifier, tracking, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1902639702);
                m237937m(collapsedLabel, data, Modifier.INSTANCE, tracking, interfaceC3048aMo12172C, ((i16 << 3) & 112) | 384);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ul1.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C75944g.m237943s(data, modifier2, z15, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m237943s(BookingServicingPriceDetailsFragment bookingServicingPriceDetailsFragment, Modifier modifier, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m237942r(bookingServicingPriceDetailsFragment, modifier, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
