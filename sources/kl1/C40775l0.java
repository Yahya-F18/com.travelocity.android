package kl1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.AbstractC9070a;
import dd3.AbstractC21640c;
import dd3.AbstractC21641d;
import dd3.AbstractC21644g;
import du3.C23268a;
import ge.EgdsExpandoListItemFragment;
import ge.EgdsHeading;
import java.util.Iterator;
import java.util.List;
import kl1.C40775l0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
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
import p307i2.C33519j;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import qq1.C62931l;
import re.BookingServicingClientActionFragment;
import re.BookingServicingFlightsTripSummaryCardFragment;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xv3.InterfaceC84103o0;

/* compiled from: BookingServicingFlightsTripSummaryCard.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aC\u0010\n\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a7\u0010\f\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\f\u0010\r\u001aM\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a=\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0019²\u0006\u000e\u0010\u0018\u001a\u00020\b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lre/v6;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lre/g3;", "", "onAction", "", "showLoading", "p", "(Lre/v6;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)V", "m", "(Lre/v6;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lre/v6$f;", "tripSummaryExpando", "Ltz2/v;", "tracking", "Lmd0/um0;", "headerStyle", "y", "(Lre/v6$f;Landroidx/compose/ui/Modifier;Lre/v6;Lkotlin/jvm/functions/Function1;Ltz2/v;Lmd0/um0;Landroidx/compose/runtime/a;II)V", "s", "(Landroidx/compose/ui/Modifier;Lre/v6;Lkotlin/jvm/functions/Function1;Lmd0/um0;Landroidx/compose/runtime/a;II)V", "expanded", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kl1.l0 */
/* loaded from: classes18.dex */
public final class C40775l0 {

    /* compiled from: BookingServicingFlightsTripSummaryCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.bookingservicingcard.BookingServicingFlightsTripSummaryCardKt$BookingServicingFlightsTripSummaryCard$2$1", m123675f = "BookingServicingFlightsTripSummaryCard.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: kl1.l0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f158581d;

        /* renamed from: e */
        public final /* synthetic */ BookingServicingFlightsTripSummaryCardFragment f158582e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f158583f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(BookingServicingFlightsTripSummaryCardFragment bookingServicingFlightsTripSummaryCardFragment, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f158582e = bookingServicingFlightsTripSummaryCardFragment;
            this.f158583f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f158582e, this.f158583f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f158581d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<BookingServicingFlightsTripSummaryCardFragment.TripSummaryAnalytic> listM203388f = this.f158582e.m203388f();
            if (listM203388f != null) {
                InterfaceC74590v interfaceC74590v = this.f158583f;
                Iterator<T> it = listM203388f.iterator();
                while (it.hasNext()) {
                    C68042r.m213549l(interfaceC74590v, ((BookingServicingFlightsTripSummaryCardFragment.TripSummaryAnalytic) it.next()).getClientSideAnalytics());
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BookingServicingFlightsTripSummaryCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kl1.l0$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f158584d;

        /* renamed from: e */
        public final /* synthetic */ BookingServicingFlightsTripSummaryCardFragment f158585e;

        /* renamed from: f */
        public final /* synthetic */ Function1<BookingServicingClientActionFragment, Unit> f158586f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f158587g;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, BookingServicingFlightsTripSummaryCardFragment bookingServicingFlightsTripSummaryCardFragment, Function1<? super BookingServicingClientActionFragment, Unit> function1, InterfaceC74590v interfaceC74590v) {
            this.f158584d = modifier;
            this.f158585e = bookingServicingFlightsTripSummaryCardFragment;
            this.f158586f = function1;
            this.f158587g = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m122399a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1955564585, i14, -1, "com.eg.shareduicomponents.bookingservicing.bookingservicingcard.BookingServicingFlightsTripSummaryCard.<anonymous> (BookingServicingFlightsTripSummaryCard.kt:123)");
            }
            Modifier modifier = this.f158584d;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifier, c18518c.m48120B5(interfaceC3048a, i15), 0.0f, c18518c.m48120B5(interfaceC3048a, i15), c18518c.m48120B5(interfaceC3048a, i15), 2, null);
            BookingServicingFlightsTripSummaryCardFragment bookingServicingFlightsTripSummaryCardFragment = this.f158585e;
            Function1<BookingServicingClientActionFragment, Unit> function1 = this.f158586f;
            InterfaceC74590v interfaceC74590v = this.f158587g;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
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
            BookingServicingFlightsTripSummaryCardFragment.TripSummaryExpando tripSummaryExpando = bookingServicingFlightsTripSummaryCardFragment.getTripSummaryExpando();
            if ((tripSummaryExpando != null ? tripSummaryExpando.getEgdsExpandoListItemFragment() : null) != null) {
                interfaceC3048a.mo12271u(-2078792387);
                C40775l0.m122397y(bookingServicingFlightsTripSummaryCardFragment.getTripSummaryExpando(), Modifier.INSTANCE, bookingServicingFlightsTripSummaryCardFragment, function1, interfaceC74590v, null, interfaceC3048a, 48, 32);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-67050041);
                C40775l0.m122391s(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, c18518c.m48120B5(interfaceC3048a, i15), 0.0f, 0.0f, 13, null), bookingServicingFlightsTripSummaryCardFragment, function1, null, interfaceC3048a, 0, 8);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m122399a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BookingServicingFlightsTripSummaryCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kl1.l0$c */
    public static final class c implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ BookingServicingFlightsTripSummaryCardFragment f158588d;

        /* renamed from: e */
        public final /* synthetic */ boolean f158589e;

        /* renamed from: f */
        public final /* synthetic */ Function1<BookingServicingClientActionFragment, Unit> f158590f;

        /* compiled from: BookingServicingFlightsTripSummaryCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: kl1.l0$c$a */
        public static final class a implements Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ BookingServicingFlightsTripSummaryCardFragment f158591d;

            /* renamed from: e */
            public final /* synthetic */ Function1<BookingServicingClientActionFragment, Unit> f158592e;

            /* compiled from: BookingServicingFlightsTripSummaryCard.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.bookingservicingcard.BookingServicingFlightsTripSummaryCardKt$BookingServicingFlightsTripSummaryCardV2$2$3$1$1$1", m123675f = "BookingServicingFlightsTripSummaryCard.kt", m123676l = {}, m123677m = "invokeSuspend")
            @SourceDebugExtension
            /* renamed from: kl1.l0$c$a$a, reason: collision with other inner class name */
            public static final class C89882a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f158593d;

                /* renamed from: e */
                public final /* synthetic */ BookingServicingFlightsTripSummaryCardFragment f158594e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC74590v f158595f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89882a(BookingServicingFlightsTripSummaryCardFragment bookingServicingFlightsTripSummaryCardFragment, InterfaceC74590v interfaceC74590v, Continuation<? super C89882a> continuation) {
                    super(2, continuation);
                    this.f158594e = bookingServicingFlightsTripSummaryCardFragment;
                    this.f158595f = interfaceC74590v;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C89882a(this.f158594e, this.f158595f, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    C23268a.m68194g();
                    if (this.f158593d != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    List<BookingServicingFlightsTripSummaryCardFragment.TripSummaryAnalytic> listM203388f = this.f158594e.m203388f();
                    if (listM203388f != null) {
                        InterfaceC74590v interfaceC74590v = this.f158595f;
                        Iterator<T> it = listM203388f.iterator();
                        while (it.hasNext()) {
                            C68042r.m213549l(interfaceC74590v, ((BookingServicingFlightsTripSummaryCardFragment.TripSummaryAnalytic) it.next()).getClientSideAnalytics());
                        }
                    }
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C89882a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a(BookingServicingFlightsTripSummaryCardFragment bookingServicingFlightsTripSummaryCardFragment, Function1<? super BookingServicingClientActionFragment, Unit> function1) {
                this.f158591d = bookingServicingFlightsTripSummaryCardFragment;
                this.f158592e = function1;
            }

            /* renamed from: a */
            public final void m122401a(InterfaceC2021k EGDSSkeleton, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(EGDSSkeleton, "$this$EGDSSkeleton");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1336072106, i14, -1, "com.eg.shareduicomponents.bookingservicing.bookingservicingcard.BookingServicingFlightsTripSummaryCardV2.<anonymous>.<anonymous> (BookingServicingFlightsTripSummaryCard.kt:79)");
                }
                BookingServicingFlightsTripSummaryCardFragment bookingServicingFlightsTripSummaryCardFragment = this.f158591d;
                if (bookingServicingFlightsTripSummaryCardFragment != null) {
                    Function1<BookingServicingClientActionFragment, Unit> function1 = this.f158592e;
                    Object objMo12231e = interfaceC3048a.mo12231e(C66903q.m209722U());
                    if (objMo12231e == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
                    Boolean bool = Boolean.TRUE;
                    interfaceC3048a.mo12271u(605417617);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(bookingServicingFlightsTripSummaryCardFragment) | interfaceC3048a.mo12203Q(tracking);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new C89882a(bookingServicingFlightsTripSummaryCardFragment, tracking, null);
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C90423g0.m167427g(bool, (Function2) objMo12199O, interfaceC3048a, 6);
                    BookingServicingFlightsTripSummaryCardFragment.TripSummaryExpando tripSummaryExpando = bookingServicingFlightsTripSummaryCardFragment.getTripSummaryExpando();
                    if ((tripSummaryExpando != null ? tripSummaryExpando.getEgdsExpandoListItemFragment() : null) != null) {
                        interfaceC3048a.mo12271u(1588330618);
                        C40775l0.m122397y(bookingServicingFlightsTripSummaryCardFragment.getTripSummaryExpando(), Modifier.INSTANCE, bookingServicingFlightsTripSummaryCardFragment, function1, tracking, null, interfaceC3048a, 48, 32);
                        interfaceC3048a.mo12262r();
                    } else {
                        interfaceC3048a.mo12271u(1588702184);
                        C40775l0.m122391s(Modifier.INSTANCE, bookingServicingFlightsTripSummaryCardFragment, function1, null, interfaceC3048a, 6, 8);
                        interfaceC3048a.mo12262r();
                    }
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, InterfaceC3048a interfaceC3048a, Integer num) {
                m122401a(interfaceC2021k, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(BookingServicingFlightsTripSummaryCardFragment bookingServicingFlightsTripSummaryCardFragment, boolean z14, Function1<? super BookingServicingClientActionFragment, Unit> function1) {
            this.f158588d = bookingServicingFlightsTripSummaryCardFragment;
            this.f158589e = z14;
            this.f158590f = function1;
        }

        /* renamed from: a */
        public final void m122400a(InterfaceC2006f1 unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
            EgdsExpandoListItemFragment egdsExpandoListItemFragment;
            BookingServicingFlightsTripSummaryCardFragment.TripSummaryExpando tripSummaryExpando;
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(683256724, i14, -1, "com.eg.shareduicomponents.bookingservicing.bookingservicingcard.BookingServicingFlightsTripSummaryCardV2.<anonymous> (BookingServicingFlightsTripSummaryCard.kt:62)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7350m = C1998d1.m7350m(companion, c18518c.m48163H0(interfaceC3048a, i15), 0.0f, 2, null);
            float fM48163H0 = c18518c.m48163H0(interfaceC3048a, i15);
            BookingServicingFlightsTripSummaryCardFragment bookingServicingFlightsTripSummaryCardFragment = this.f158588d;
            if (bookingServicingFlightsTripSummaryCardFragment == null || (tripSummaryExpando = bookingServicingFlightsTripSummaryCardFragment.getTripSummaryExpando()) == null || (egdsExpandoListItemFragment = tripSummaryExpando.getEgdsExpandoListItemFragment()) == null || this.f158589e) {
                egdsExpandoListItemFragment = null;
            }
            interfaceC3048a.mo12271u(-155152134);
            C42759h c42759hM134760k = egdsExpandoListItemFragment == null ? null : C42759h.m134760k(c18518c.m48461s5(interfaceC3048a, i15));
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-155154738);
            float fM48163H02 = c42759hM134760k == null ? c18518c.m48163H0(interfaceC3048a, i15) : c42759hM134760k.m134769v();
            interfaceC3048a.mo12262r();
            C18449p0.m46232b(!this.f158589e, new AbstractC21644g.b.Primary(new AbstractC21641d.FromText(new AbstractC52073a.c(null, null, 0, null, 15, null))), C1998d1.m7352o(modifierM7350m, 0.0f, fM48163H02, 0.0f, fM48163H0, 5, null), 0, false, null, new AbstractC21640c.Rounded(c18518c.m48345e1(interfaceC3048a, i15), null), null, C76975c.m241308e(1336072106, true, new a(this.f158588d, this.f158590f), interfaceC3048a, 54), interfaceC3048a, (AbstractC21644g.b.Primary.f74855d << 3) | 100663296 | (AbstractC21640c.Rounded.f74835c << 18), 184);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m122400a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BookingServicingFlightsTripSummaryCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kl1.l0$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f158596d;

        /* renamed from: e */
        public final /* synthetic */ Pair<EgdsExpandoListItemFragment, Boolean> f158597e;

        /* renamed from: f */
        public final /* synthetic */ um0 f158598f;

        public d(Modifier modifier, Pair<EgdsExpandoListItemFragment, Boolean> pair, um0 um0Var) {
            this.f158596d = modifier;
            this.f158597e = pair;
            this.f158598f = um0Var;
        }

        /* renamed from: h */
        public static final Unit m122403h(Pair pair, InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241632d0(clearAndSetSemantics, ((EgdsExpandoListItemFragment) pair.m122970e()).getCollapsedLabel());
            C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241447c());
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m122404g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1783071753, i14, -1, "com.eg.shareduicomponents.bookingservicing.bookingservicingcard.TripSummaryExpandoListContent.<anonymous>.<anonymous>.<anonymous> (BookingServicingFlightsTripSummaryCard.kt:169)");
            }
            Modifier modifier = this.f158596d;
            interfaceC3048a.mo12271u(-910503347);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f158597e);
            final Pair<EgdsExpandoListItemFragment, Boolean> pair = this.f158597e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: kl1.m0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C40775l0.d.m122403h(pair, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C62931l.m195906b(C77028m.m241495c(modifier, (Function1) objMo12199O), new EgdsHeading(this.f158597e.m122970e().getCollapsedLabel(), null), null, this.f158598f, C33519j.INSTANCE.m99530f(), interfaceC3048a, 0, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m122404g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BookingServicingFlightsTripSummaryCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kl1.l0$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f158599d;

        /* renamed from: e */
        public final /* synthetic */ BookingServicingFlightsTripSummaryCardFragment f158600e;

        /* renamed from: f */
        public final /* synthetic */ Function1<BookingServicingClientActionFragment, Unit> f158601f;

        /* JADX WARN: Multi-variable type inference failed */
        public e(Modifier modifier, BookingServicingFlightsTripSummaryCardFragment bookingServicingFlightsTripSummaryCardFragment, Function1<? super BookingServicingClientActionFragment, Unit> function1) {
            this.f158599d = modifier;
            this.f158600e = bookingServicingFlightsTripSummaryCardFragment;
            this.f158601f = function1;
        }

        /* renamed from: h */
        public static final Unit m122406h(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241598D0(semantics, true);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m122407g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1487028968, i14, -1, "com.eg.shareduicomponents.bookingservicing.bookingservicingcard.TripSummaryExpandoListContent.<anonymous>.<anonymous>.<anonymous> (BookingServicingFlightsTripSummaryCard.kt:180)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(this.f158599d, "TripSummaryExpandoListItem");
            interfaceC3048a.mo12271u(-910484437);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: kl1.n0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C40775l0.e.m122406h((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C40775l0.m122391s(C2043r1.m7573h(C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), 0.0f, 1, null), this.f158600e, this.f158601f, null, interfaceC3048a, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m122407g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final boolean m122367A(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: B */
    public static final void m122368B(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: C */
    public static final Unit m122369C(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, "");
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m122370D(BookingServicingFlightsTripSummaryCardFragment.TripSummaryExpando tripSummaryExpando, Modifier modifier, BookingServicingFlightsTripSummaryCardFragment bookingServicingFlightsTripSummaryCardFragment, Function1 function1, InterfaceC74590v interfaceC74590v, um0 um0Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m122397y(tripSummaryExpando, modifier, bookingServicingFlightsTripSummaryCardFragment, function1, interfaceC74590v, um0Var, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m122385m(@org.jetbrains.annotations.NotNull final re.BookingServicingFlightsTripSummaryCardFragment r20, androidx.compose.p019ui.Modifier r21, kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kl1.C40775l0.m122385m(re.v6, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m122386n(BookingServicingClientActionFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m122387o(BookingServicingFlightsTripSummaryCardFragment bookingServicingFlightsTripSummaryCardFragment, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m122385m(bookingServicingFlightsTripSummaryCardFragment, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m122388p(final re.BookingServicingFlightsTripSummaryCardFragment r21, androidx.compose.p019ui.Modifier r22, kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r23, boolean r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kl1.C40775l0.m122388p(re.v6, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m122389q(BookingServicingClientActionFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m122390r(BookingServicingFlightsTripSummaryCardFragment bookingServicingFlightsTripSummaryCardFragment, Modifier modifier, Function1 function1, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m122388p(bookingServicingFlightsTripSummaryCardFragment, modifier, function1, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x068b  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0694  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02de A[EDGE_INSN: B:210:0x02de->B:111:0x02de BREAK  A[LOOP:0: B:86:0x01eb->B:110:0x02d5], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:219:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01f2  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m122391s(final androidx.compose.p019ui.Modifier r27, re.BookingServicingFlightsTripSummaryCardFragment r28, final kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r29, md0.um0 r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 1698
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kl1.C40775l0.m122391s(androidx.compose.ui.Modifier, re.v6, kotlin.jvm.functions.Function1, md0.um0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m122392t(BookingServicingFlightsTripSummaryCardFragment.TripSummaryDescription tripSummaryDescription, final Function1 function1, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241670w0(clearAndSetSemantics, new C81400d(tripSummaryDescription.getEgdsSpannableText().getText(), null, null, 6, null));
        C77035t.m241632d0(clearAndSetSemantics, tripSummaryDescription.getEgdsSpannableText().getText());
        C77035t.m241634e0(clearAndSetSemantics, C40789u.m122435i(tripSummaryDescription.getEgdsSpannableText(), new Function1() { // from class: kl1.k0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C40775l0.m122393u(function1, (AbstractC9070a) obj);
            }
        }));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m122393u(Function1 function1, AbstractC9070a action) {
        Intrinsics.checkNotNullParameter(action, "action");
        C40789u.m122436j(action, function1);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m122394v(Function1 function1, AbstractC9070a action) {
        Intrinsics.checkNotNullParameter(action, "action");
        C40789u.m122436j(action, function1);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m122395w(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m122396x(Modifier modifier, BookingServicingFlightsTripSummaryCardFragment bookingServicingFlightsTripSummaryCardFragment, Function1 function1, um0 um0Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m122391s(modifier, bookingServicingFlightsTripSummaryCardFragment, function1, um0Var, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01da  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m122397y(final re.BookingServicingFlightsTripSummaryCardFragment.TripSummaryExpando r18, final androidx.compose.p019ui.Modifier r19, final re.BookingServicingFlightsTripSummaryCardFragment r20, final kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r21, final tz2.InterfaceC74590v r22, md0.um0 r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kl1.C40775l0.m122397y(re.v6$f, androidx.compose.ui.Modifier, re.v6, kotlin.jvm.functions.Function1, tz2.v, md0.um0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: z */
    public static final Unit m122398z(InterfaceC74590v interfaceC74590v, Pair pair, InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m122368B(interfaceC53449i1, z14);
        if (z14) {
            EgdsExpandoListItemFragment.ExpandAnalytics expandAnalytics = ((EgdsExpandoListItemFragment) pair.m122970e()).getExpandAnalytics();
            C68042r.m213549l(interfaceC74590v, expandAnalytics != null ? expandAnalytics.getClientSideAnalytics() : null);
        } else {
            EgdsExpandoListItemFragment.CollapseAnalytics collapseAnalytics = ((EgdsExpandoListItemFragment) pair.m122970e()).getCollapseAnalytics();
            C68042r.m213549l(interfaceC74590v, collapseAnalytics != null ? collapseAnalytics.getClientSideAnalytics() : null);
        }
        return Unit.f159932a;
    }
}
