package kl1;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import java.util.List;
import kl1.C40776m;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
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
import md0.FlightSearchCriteriaInput;
import md3.AbstractC52077e;
import ml1.C52466e;
import ml1.C52494l;
import ml1.C52501m2;
import p415lq.UIGraphicFragment;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import re.BookingServicingCardElement;
import re.BookingServicingCardFragment;
import re.BookingServicingClientActionFragment;
import s72.C68042r;
import tz2.InterfaceC74590v;
import xv3.InterfaceC84103o0;

/* compiled from: BookingServicingCard.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÍ\u0001\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042<\u0010\u0010\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\n0\t¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00060\b2\u0014\u0010\u0012\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lre/q1;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lre/g3;", "", "callToActionOnClick", "Lkotlin/Function2;", "", "Lml1/l;", "Lkotlin/ParameterName;", "name", "checkboxes", "", "isCheckAll", "onCheckChanged", "Lmd0/uy0;", "onSearchSubmit", "Lkl1/o;", "properties", "Ln0/i1;", "onSearchFormFailure", "onClickLink", "Lkl1/q0;", "onDatesAndTravelersButtonAction", "d", "(Lre/q1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkl1/o;Ln0/i1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kl1.m */
/* loaded from: classes18.dex */
public final class C40776m {

    /* compiled from: BookingServicingCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.bookingservicingcard.BookingServicingCardKt$BookingServicingCard$3$1", m123675f = "BookingServicingCard.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: kl1.m$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f158602d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f158603e;

        /* renamed from: f */
        public final /* synthetic */ BookingServicingCardFragment f158604f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74590v interfaceC74590v, BookingServicingCardFragment bookingServicingCardFragment, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f158603e = interfaceC74590v;
            this.f158604f = bookingServicingCardFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f158603e, this.f158604f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f158602d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC74590v interfaceC74590v = this.f158603e;
            BookingServicingCardFragment.DisplayAnalytics displayAnalytics = this.f158604f.getDisplayAnalytics();
            C68042r.m213549l(interfaceC74590v, displayAnalytics != null ? displayAnalytics.getClientSideAnalytics() : null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BookingServicingCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kl1.m$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ BookingServicingCardFragment f158605d;

        /* renamed from: e */
        public final /* synthetic */ BookingServicingCardProperties f158606e;

        /* renamed from: f */
        public final /* synthetic */ Function1<BookingServicingClientActionFragment, Unit> f158607f;

        /* renamed from: g */
        public final /* synthetic */ Function2<List<C52494l>, Boolean, Unit> f158608g;

        /* renamed from: h */
        public final /* synthetic */ Function1<FlightSearchCriteriaInput, Unit> f158609h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f158610i;

        /* renamed from: j */
        public final /* synthetic */ Function1<BookingServicingClientActionFragment, Unit> f158611j;

        /* renamed from: k */
        public final /* synthetic */ Function1<AbstractC40785q0, Unit> f158612k;

        /* JADX WARN: Multi-variable type inference failed */
        public b(BookingServicingCardFragment bookingServicingCardFragment, BookingServicingCardProperties bookingServicingCardProperties, Function1<? super BookingServicingClientActionFragment, Unit> function1, Function2<? super List<C52494l>, ? super Boolean, Unit> function2, Function1<? super FlightSearchCriteriaInput, Unit> function12, InterfaceC53449i1<Boolean> interfaceC53449i1, Function1<? super BookingServicingClientActionFragment, Unit> function13, Function1<? super AbstractC40785q0, Unit> function14) {
            this.f158605d = bookingServicingCardFragment;
            this.f158606e = bookingServicingCardProperties;
            this.f158607f = function1;
            this.f158608g = function2;
            this.f158609h = function12;
            this.f158610i = interfaceC53449i1;
            this.f158611j = function13;
            this.f158612k = function14;
        }

        /* renamed from: h */
        public static final Unit m122416h(InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241675z(clearAndSetSemantics);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m122417g(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C2008g c2008g;
            Function1<BookingServicingClientActionFragment, Unit> function1;
            int i15;
            Function1<AbstractC40785q0, Unit> function12;
            Intrinsics.checkNotNullParameter(it, "it");
            int i16 = (i14 & 6) == 0 ? i14 | (interfaceC3048a.mo12268t(it) ? 4 : 2) : i14;
            if ((i16 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1142545959, i16, -1, "com.eg.shareduicomponents.bookingservicing.bookingservicingcard.BookingServicingCard.<anonymous> (BookingServicingCard.kt:51)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7347j = C1998d1.m7347j(companion, it);
            BookingServicingCardFragment bookingServicingCardFragment = this.f158605d;
            BookingServicingCardProperties bookingServicingCardProperties = this.f158606e;
            Function1<BookingServicingClientActionFragment, Unit> function13 = this.f158607f;
            Function2<List<C52494l>, Boolean, Unit> function2 = this.f158608g;
            Function1<FlightSearchCriteriaInput, Unit> function14 = this.f158609h;
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f158610i;
            Function1<BookingServicingClientActionFragment, Unit> function15 = this.f158611j;
            Function1<AbstractC40785q0, Unit> function16 = this.f158612k;
            C2008g c2008g2 = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g2.m7427h();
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
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g2.m7426g(), companion2.m12809l(), interfaceC3048a, 54);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            BookingServicingCardFragment.Graphic graphic = bookingServicingCardFragment.getGraphic();
            UIGraphicFragment uIGraphicFragment = graphic != null ? graphic.getUIGraphicFragment() : null;
            interfaceC3048a.mo12271u(158149212);
            if (uIGraphicFragment == null) {
                function12 = function16;
                c2008g = c2008g2;
                function1 = function13;
                i15 = 0;
            } else {
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 0.0f, 11, null), "BookingServicingCardGraphicTestTag");
                interfaceC3048a.mo12271u(-390368657);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: kl1.n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C40776m.b.m122416h((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                c2008g = c2008g2;
                function1 = function13;
                i15 = 0;
                function12 = function16;
                C52501m2.m164997e(uIGraphicFragment, C77028m.m241495c(modifierM15206a, (Function1) objMo12199O), false, interfaceC3048a, 0, 4);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7434o(c18518c.m48517z5(interfaceC3048a, i17)), companion2.m12808k(), interfaceC3048a, i15);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a, i15);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, companion);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            Function1<AbstractC40785q0, Unit> function17 = function12;
            Function1<BookingServicingClientActionFragment, Unit> function18 = function1;
            Function1<FlightSearchCriteriaInput, Unit> function19 = function14;
            C18400a1.m45686b(bookingServicingCardFragment.getTitle(), bookingServicingCardProperties.getCardHeadingStyle(), null, null, true, null, null, 0, interfaceC3048a, (AbstractC52077e.f208154a << 3) | 24576, 236);
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            InterfaceC3321k0 interfaceC3321k0M7539a3 = C2036p.m7539a(c2008g.m7434o(c18518c.m48112A5(interfaceC3048a2, i17)), companion2.m12808k(), interfaceC3048a2, 0);
            int iM167445a4 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a2, companion);
            Function0<InterfaceC3377c> function0M14357a4 = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a4);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7539a3, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion3.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion3.m14362f());
            interfaceC3048a2.mo12271u(945640426);
            for (BookingServicingCardFragment.Content content : bookingServicingCardFragment.m202417b()) {
                Modifier modifierM15206a2 = C3519q2.m15206a(Modifier.INSTANCE, "BookingServicingCardElementTestTag");
                BookingServicingCardElement bookingServicingCardElement = content.getBookingServicingCardElement();
                FlightSearchCriteriaInput criteria = bookingServicingCardProperties.getCriteria();
                Function1<BookingServicingClientActionFragment, Unit> function110 = function18;
                BookingServicingCardCtaData bookingServicingCardCtaData = new BookingServicingCardCtaData(function110, null, 2, null);
                BookingServicingCheckboxesAreaData bookingServicingCheckboxesAreaData = new BookingServicingCheckboxesAreaData(function2);
                Function1<FlightSearchCriteriaInput, Unit> function111 = function19;
                C40768i.m122359h(modifierM15206a2, bookingServicingCardElement, criteria, bookingServicingCardCtaData, bookingServicingCheckboxesAreaData, function111, interfaceC53449i1, function15, null, function17, interfaceC3048a, 6, 256);
                interfaceC3048a2 = interfaceC3048a;
                function18 = function110;
                function19 = function111;
            }
            Function1<BookingServicingClientActionFragment, Unit> function112 = function18;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12244l();
            BookingServicingCardFragment.CallToAction callToAction = bookingServicingCardFragment.getCallToAction();
            interfaceC3048a2.mo12271u(-1396851831);
            if (callToAction != null) {
                C52466e.m164923b(callToAction.getBookingServicingCardCallToActionFragment(), C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048a2, C18518c.f60318b)), null, function112, interfaceC3048a2, 0, 4);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m122417g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0123  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m122411d(@org.jetbrains.annotations.NotNull final re.BookingServicingCardFragment r27, androidx.compose.p019ui.Modifier r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.util.List<ml1.C52494l>, ? super java.lang.Boolean, kotlin.Unit> r30, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super md0.FlightSearchCriteriaInput, kotlin.Unit> r31, @org.jetbrains.annotations.NotNull final kl1.BookingServicingCardProperties r32, kotlin.InterfaceC53449i1<java.lang.Boolean> r33, kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r34, kotlin.jvm.functions.Function1<? super kl1.AbstractC40785q0, kotlin.Unit> r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 623
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kl1.C40776m.m122411d(re.q1, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kl1.o, n0.i1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m122412e(BookingServicingClientActionFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m122413f(AbstractC40785q0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m122414g(BookingServicingCardFragment bookingServicingCardFragment, Modifier modifier, Function1 function1, Function2 function2, Function1 function12, BookingServicingCardProperties bookingServicingCardProperties, InterfaceC53449i1 interfaceC53449i1, Function1 function13, Function1 function14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m122411d(bookingServicingCardFragment, modifier, function1, function2, function12, bookingServicingCardProperties, interfaceC53449i1, function13, function14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
