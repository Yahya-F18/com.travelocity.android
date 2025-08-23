package kl1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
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
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.AbstractC9070a;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.C9098x;
import du3.C23268a;
import ge.EgdsHeading;
import ge.EgdsInlineLink;
import ge.EgdsSpannableText;
import ge.EgdsStandardLink;
import hm1.C32389a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.UiLinkAction;
import kl1.C40789u;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.CustomAccessibilityAction;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import qq1.C62931l;
import re.BookingServicingClientActionFragment;
import re.BookingServicingFlightRefundSummaryCardFragment;
import s72.C68042r;
import tz2.InterfaceC74590v;
import ul1.C75944g;
import xv3.InterfaceC84103o0;
import zk1.C87953g;

/* compiled from: BookingServicingFlightRefundSummaryCard.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001aA\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a@\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0003\u001a\u00020\u00102!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\b0\u0006H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001aB\u0010\u001b\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00192!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\b0\u0006H\u0000¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lre/t5;", "data", "", "useHeading", "Lkotlin/Function1;", "Lre/g3;", "", "onAction", "d", "(Landroidx/compose/ui/Modifier;Lre/t5;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/a;", "action", "j", "(Lcom/eg/shareduicomponents/common/composable/egds/text/egdsSpannableText/a;Lkotlin/jvm/functions/Function1;)V", "Lge/n7;", "Lkotlin/ParameterName;", "name", "textAction", "", "Lv1/e;", "i", "(Lge/n7;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "Lke/s3;", "", "fallBackLabel", "g", "(Lke/s3;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lv1/e;", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kl1.u */
/* loaded from: classes18.dex */
public final class C40789u {

    /* compiled from: BookingServicingFlightRefundSummaryCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.bookingservicingcard.BookingServicingFlightRefundSummaryCardKt$BookingServicingFlightRefundSummaryCard$2$1", m123675f = "BookingServicingFlightRefundSummaryCard.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: kl1.u$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f158640d;

        /* renamed from: e */
        public final /* synthetic */ BookingServicingFlightRefundSummaryCardFragment f158641e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f158642f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(BookingServicingFlightRefundSummaryCardFragment bookingServicingFlightRefundSummaryCardFragment, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f158641e = bookingServicingFlightRefundSummaryCardFragment;
            this.f158642f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f158641e, this.f158642f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f158640d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<BookingServicingFlightRefundSummaryCardFragment.RefundSummaryAnalytic> listM202989c = this.f158641e.m202989c();
            if (listM202989c != null) {
                InterfaceC74590v interfaceC74590v = this.f158642f;
                Iterator<T> it = listM202989c.iterator();
                while (it.hasNext()) {
                    C68042r.m213549l(interfaceC74590v, ((BookingServicingFlightRefundSummaryCardFragment.RefundSummaryAnalytic) it.next()).getClientSideAnalytics());
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BookingServicingFlightRefundSummaryCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kl1.u$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ BookingServicingFlightRefundSummaryCardFragment f158643d;

        /* renamed from: e */
        public final /* synthetic */ Function1<BookingServicingClientActionFragment, Unit> f158644e;

        /* renamed from: f */
        public final /* synthetic */ boolean f158645f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(BookingServicingFlightRefundSummaryCardFragment bookingServicingFlightRefundSummaryCardFragment, Function1<? super BookingServicingClientActionFragment, Unit> function1, boolean z14) {
            this.f158643d = bookingServicingFlightRefundSummaryCardFragment;
            this.f158644e = function1;
            this.f158645f = z14;
        }

        /* renamed from: m */
        public static final Unit m122441m(BookingServicingFlightRefundSummaryCardFragment bookingServicingFlightRefundSummaryCardFragment, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, bookingServicingFlightRefundSummaryCardFragment.getRefundSummaryHeading());
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m122442n(BookingServicingFlightRefundSummaryCardFragment.DescriptionMessage descriptionMessage, final Function1 function1, InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241670w0(clearAndSetSemantics, new C81400d(descriptionMessage.getEgdsSpannableText().getText(), null, null, 6, null));
            C77035t.m241632d0(clearAndSetSemantics, descriptionMessage.getEgdsSpannableText().getText());
            C77035t.m241634e0(clearAndSetSemantics, C40789u.m122435i(descriptionMessage.getEgdsSpannableText(), new Function1() { // from class: kl1.y
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C40789u.b.m122443r(function1, (AbstractC9070a) obj);
                }
            }));
            return Unit.f159932a;
        }

        /* renamed from: r */
        public static final Unit m122443r(Function1 function1, AbstractC9070a action) {
            Intrinsics.checkNotNullParameter(action, "action");
            C40789u.m122436j(action, function1);
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m122444v(Function1 function1, AbstractC9070a action) {
            Intrinsics.checkNotNullParameter(action, "action");
            C40789u.m122436j(action, function1);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m122445k(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: k */
        public final void m122445k(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            int i15 = (i14 & 6) == 0 ? i14 | (interfaceC3048a.mo12268t(padding) ? 4 : 2) : i14;
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(492895239, i15, -1, "com.eg.shareduicomponents.bookingservicing.bookingservicingcard.BookingServicingFlightRefundSummaryCard.<anonymous> (BookingServicingFlightRefundSummaryCard.kt:53)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7347j = C1998d1.m7347j(companion, padding);
            final BookingServicingFlightRefundSummaryCardFragment bookingServicingFlightRefundSummaryCardFragment = this.f158643d;
            final Function1<BookingServicingClientActionFragment, Unit> function1 = this.f158644e;
            boolean z14 = this.f158645f;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "RefundSummaryHeading");
            interfaceC3048a.mo12271u(-100625803);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(bookingServicingFlightRefundSummaryCardFragment);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: kl1.v
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C40789u.b.m122441m(bookingServicingFlightRefundSummaryCardFragment, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C62931l.m195906b(C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), new EgdsHeading(bookingServicingFlightRefundSummaryCardFragment.getRefundSummaryHeading(), um0.f202304k), null, null, 0, interfaceC3048a, 0, 28);
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48120B5(interfaceC3048a2, i16)), interfaceC3048a2, 0);
            List<BookingServicingFlightRefundSummaryCardFragment.DescriptionMessage> listM202987a = bookingServicingFlightRefundSummaryCardFragment.m202987a();
            interfaceC3048a2.mo12271u(-100613589);
            if (listM202987a != null) {
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7434o(c18518c.m48517z5(interfaceC3048a2, i16)), companion2.m12808k(), interfaceC3048a2, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, companion);
                Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                interfaceC3048a2.mo12271u(1002280209);
                for (final BookingServicingFlightRefundSummaryCardFragment.DescriptionMessage descriptionMessage : listM202987a) {
                    if (descriptionMessage.getEgdsSpannableText().m87961d().isEmpty()) {
                        interfaceC3048a2.mo12271u(-957995623);
                        C18465v0.m46468a(descriptionMessage.getEgdsSpannableText().getText(), new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(Modifier.INSTANCE, "RefundSummaryDescription"), 0, 0, null, interfaceC3048a, (AbstractC52073a.c.f208127f << 3) | 384, 56);
                        interfaceC3048a2 = interfaceC3048a;
                        interfaceC3048a2.mo12262r();
                    } else {
                        interfaceC3048a2.mo12271u(-958903582);
                        Modifier modifierM15206a2 = C3519q2.m15206a(Modifier.INSTANCE, "RefundSummaryDescription");
                        interfaceC3048a2.mo12271u(1770187536);
                        boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(descriptionMessage) | interfaceC3048a2.mo12268t(function1);
                        Object objMo12199O2 = interfaceC3048a2.mo12199O();
                        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function1() { // from class: kl1.w
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C40789u.b.m122442n(descriptionMessage, function1, (InterfaceC77038w) obj);
                                }
                            };
                            interfaceC3048a2.mo12187I(objMo12199O2);
                        }
                        interfaceC3048a2.mo12262r();
                        Modifier modifierM241495c = C77028m.m241495c(modifierM15206a2, (Function1) objMo12199O2);
                        EgdsSpannableText egdsSpannableText = descriptionMessage.getEgdsSpannableText();
                        interfaceC3048a2.mo12271u(1770205673);
                        boolean zMo12268t = interfaceC3048a2.mo12268t(function1);
                        Object objMo12199O3 = interfaceC3048a2.mo12199O();
                        if (zMo12268t || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O3 = new Function1() { // from class: kl1.x
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C40789u.b.m122444v(function1, (AbstractC9070a) obj);
                                }
                            };
                            interfaceC3048a2.mo12187I(objMo12199O3);
                        }
                        interfaceC3048a2.mo12262r();
                        C9098x.m35887w(egdsSpannableText, modifierM241495c, null, null, null, null, (Function1) objMo12199O3, interfaceC3048a, 0, 60);
                        interfaceC3048a2 = interfaceC3048a;
                        interfaceC3048a2.mo12262r();
                    }
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12244l();
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            BookingServicingFlightRefundSummaryCardFragment.TotalRefundAmount totalRefundAmount = bookingServicingFlightRefundSummaryCardFragment.getTotalRefundAmount();
            interfaceC3048a2.mo12271u(-100564132);
            if (totalRefundAmount != null) {
                interfaceC3048a2.mo12271u(-100563464);
                if (bookingServicingFlightRefundSummaryCardFragment.getTotalRefundAmount().getBookingServicingBreakdownItemFragment().getName().length() > 0) {
                    C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
                    C87953g.m276661g(totalRefundAmount.getBookingServicingBreakdownItemFragment(), null, z14, interfaceC3048a2, 0, 2);
                }
                interfaceC3048a2.mo12262r();
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            BookingServicingFlightRefundSummaryCardFragment.RefundDetails refundDetails = bookingServicingFlightRefundSummaryCardFragment.getRefundDetails();
            interfaceC3048a2.mo12271u(-100550204);
            if (refundDetails != null) {
                C75944g.m237942r(refundDetails.getBookingServicingPriceDetailsFragment(), null, true, interfaceC3048a2, 384, 2);
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m122430d(androidx.compose.p019ui.Modifier r21, @org.jetbrains.annotations.NotNull final re.BookingServicingFlightRefundSummaryCardFragment r22, boolean r23, kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kl1.C40789u.m122430d(androidx.compose.ui.Modifier, re.t5, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m122431e(BookingServicingClientActionFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m122432f(Modifier modifier, BookingServicingFlightRefundSummaryCardFragment bookingServicingFlightRefundSummaryCardFragment, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m122430d(modifier, bookingServicingFlightRefundSummaryCardFragment, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: g */
    public static final CustomAccessibilityAction m122433g(@NotNull final UiLinkAction action, @NotNull String fallBackLabel, @NotNull final Function1<? super AbstractC9070a, Unit> onAction) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(fallBackLabel, "fallBackLabel");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        String accessibility = action.getAccessibility();
        if (accessibility != null) {
            fallBackLabel = accessibility;
        }
        return new CustomAccessibilityAction(fallBackLabel, new Function0() { // from class: kl1.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C40789u.m122434h(onAction, action));
            }
        });
    }

    /* renamed from: h */
    public static final boolean m122434h(Function1 function1, UiLinkAction uiLinkAction) {
        function1.invoke(new AbstractC9070a.a(uiLinkAction));
        return true;
    }

    @NotNull
    /* renamed from: i */
    public static final List<CustomAccessibilityAction> m122435i(@NotNull EgdsSpannableText data, @NotNull Function1<? super AbstractC9070a, Unit> onAction) {
        EgdsStandardLink egdsStandardLink;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        List<EgdsSpannableText.InlineContent> listM87961d = data.m87961d();
        ArrayList<EgdsSpannableText.InlineContent> arrayList = new ArrayList();
        for (Object obj : listM87961d) {
            EgdsSpannableText.InlineContent inlineContent = (EgdsSpannableText.InlineContent) obj;
            if (inlineContent.getEgdsInlineLink() != null || inlineContent.getEgdsStandardLink() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (EgdsSpannableText.InlineContent inlineContent2 : arrayList) {
            CustomAccessibilityAction customAccessibilityActionM122433g = null;
            if (inlineContent2.getEgdsInlineLink() != null) {
                EgdsInlineLink egdsInlineLink = inlineContent2.getEgdsInlineLink();
                if (egdsInlineLink != null) {
                    customAccessibilityActionM122433g = m122433g(egdsInlineLink.getLinkAction().getUiLinkAction(), egdsInlineLink.getText(), onAction);
                }
            } else if (inlineContent2.getEgdsStandardLink() != null && (egdsStandardLink = inlineContent2.getEgdsStandardLink()) != null) {
                customAccessibilityActionM122433g = m122433g(egdsStandardLink.getLinkAction().getUiLinkAction(), egdsStandardLink.getText(), onAction);
            }
            if (customAccessibilityActionM122433g != null) {
                arrayList2.add(customAccessibilityActionM122433g);
            }
        }
        return arrayList2;
    }

    /* renamed from: j */
    public static final void m122436j(@NotNull AbstractC9070a action, @NotNull Function1<? super BookingServicingClientActionFragment, Unit> onAction) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        if (action instanceof AbstractC9070a.a) {
            onAction.invoke(C32389a.m95912f(((AbstractC9070a.a) action).getLink()));
        }
    }
}
