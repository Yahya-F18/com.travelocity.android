package vh3;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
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
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import ma.AbstractC46506w0;
import md0.BookingServicingHeadsUpCriteriaInput;
import md0.BookingServicingStrategyInput;
import md0.EnumC47236cr;
import md0.EnumC50544sr;
import ml1.C52465d2;
import ml1.C52538z;
import p061cj.BookingServicingHeadsUpQuery;
import p211ej.BookingServicingHeadsUpFragment;
import p658v0.C76975c;
import re.BookingServicingClientActionFragment;
import re.BookingServicingFooterFragment;
import re.BookingServicingHeadingFragment;
import re.BookingServicingHeadsUpContentFragment;
import re.BookingServicingHeadsUpSuccessFragment;
import re.BookingServicingToolbarFragment;
import rl1.C65688o;
import rl1.C65690q;
import rz2.C66903q;
import vh3.C77805j;
import xf3.AbstractC82677d;
import xv3.InterfaceC84103o0;

/* compiled from: ReshopSharedHeadsUpScreen.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aO\u0010\f\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0081\u0001\u0010\u001b\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00000\u00162\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u00182\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0018H\u0003¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006 ²\u0006\f\u0010\u0015\u001a\u00020\u00148\nX\u008a\u0084\u0002²\u0006\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "url", "Lkotlin/Function1;", "Lxf3/d;", "", "onAction", "Lmd0/jr;", "queryInput", "Lmd0/nt;", "strategyInput", "Lvh3/m;", "viewModel", "n", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lmd0/jr;Lmd0/nt;Lvh3/m;Landroidx/compose/runtime/a;II)V", "Lre/pe;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lre/g3;", "handleAction", "", "isAppShellTnlEnabled", "Ln0/i1;", "title", "Lkotlin/Function0;", "footer", "content", "i", "(Lre/pe;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLn0/i1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "onQuerySuccess", "Lre/d7;", "headsUpFooter", "shared-heads-up_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vh3.j */
/* loaded from: classes7.dex */
public final class C77805j {

    /* compiled from: ReshopSharedHeadsUpScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.experiences.sharedheadsup.presentation.ReshopSharedHeadsUpScreenKt$ReshopSharedHeadsUpScreen$1$1", m123675f = "ReshopSharedHeadsUpScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: vh3.j$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f318723d;

        /* renamed from: e */
        public final /* synthetic */ C77808m f318724e;

        /* renamed from: f */
        public final /* synthetic */ String f318725f;

        /* renamed from: g */
        public final /* synthetic */ BookingServicingHeadsUpCriteriaInput f318726g;

        /* renamed from: h */
        public final /* synthetic */ BookingServicingStrategyInput f318727h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C77808m c77808m, String str, BookingServicingHeadsUpCriteriaInput bookingServicingHeadsUpCriteriaInput, BookingServicingStrategyInput bookingServicingStrategyInput, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f318724e = c77808m;
            this.f318725f = str;
            this.f318726g = bookingServicingHeadsUpCriteriaInput;
            this.f318727h = bookingServicingStrategyInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f318724e, this.f318725f, this.f318726g, this.f318727h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f318723d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f318724e.createCriteriaInput(this.f318725f, this.f318726g);
            this.f318724e.createStrategy(this.f318725f, this.f318727h);
            this.f318724e.trackScreenStart();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ReshopSharedHeadsUpScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vh3.j$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C77808m f318728d;

        /* renamed from: e */
        public final /* synthetic */ String f318729e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC82677d, Unit> f318730f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<String> f318731g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f318732h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<BookingServicingToolbarFragment> f318733i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53449i1<BookingServicingFooterFragment> f318734j;

        /* compiled from: ReshopSharedHeadsUpScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh3.j$b$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C77808m f318735d;

            /* renamed from: e */
            public final /* synthetic */ Function1<AbstractC82677d, Unit> f318736e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53449i1<String> f318737f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f318738g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC53449i1<BookingServicingToolbarFragment> f318739h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC53449i1<BookingServicingFooterFragment> f318740i;

            /* renamed from: j */
            public final /* synthetic */ String f318741j;

            /* compiled from: ReshopSharedHeadsUpScreen.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: vh3.j$b$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C90249a extends FunctionReferenceImpl implements Function1<BookingServicingClientActionFragment, AbstractC82677d> {
                public C90249a(Object obj) {
                    super(1, obj, C77808m.class, "handleAction", "handleAction(Lcom/bex/graphqlmodels/fragment/BookingServicingClientActionFragment;)Lcom/experiences/common/action/ReshopAction;", 0);
                }

                @Override // kotlin.jvm.functions.Function1
                /* renamed from: r, reason: merged with bridge method [inline-methods] */
                public final AbstractC82677d invoke(BookingServicingClientActionFragment p04) {
                    Intrinsics.checkNotNullParameter(p04, "p0");
                    return ((C77808m) this.receiver).m244687u3(p04);
                }
            }

            /* compiled from: ReshopSharedHeadsUpScreen.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: vh3.j$b$a$b, reason: collision with other inner class name */
            public static final class C90250b implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC53449i1<BookingServicingFooterFragment> f318742d;

                /* renamed from: e */
                public final /* synthetic */ Function1<AbstractC82677d, Unit> f318743e;

                /* renamed from: f */
                public final /* synthetic */ C77808m f318744f;

                /* JADX WARN: Multi-variable type inference failed */
                public C90250b(InterfaceC53449i1<BookingServicingFooterFragment> interfaceC53449i1, Function1<? super AbstractC82677d, Unit> function1, C77808m c77808m) {
                    this.f318742d = interfaceC53449i1;
                    this.f318743e = function1;
                    this.f318744f = c77808m;
                }

                /* renamed from: h */
                public static final Unit m244678h(Function1 function1, C77808m c77808m, BookingServicingClientActionFragment action) {
                    Intrinsics.checkNotNullParameter(action, "action");
                    function1.invoke(c77808m.m244687u3(action));
                    return Unit.f159932a;
                }

                /* renamed from: g */
                public final void m244679g(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-808511199, i14, -1, "com.experiences.sharedheadsup.presentation.ReshopSharedHeadsUpScreen.<anonymous>.<anonymous>.<anonymous> (ReshopSharedHeadsUpScreen.kt:108)");
                    }
                    BookingServicingFooterFragment bookingServicingFooterFragmentM244670w = C77805j.m244670w(this.f318742d);
                    if (bookingServicingFooterFragmentM244670w != null) {
                        final Function1<AbstractC82677d, Unit> function1 = this.f318743e;
                        final C77808m c77808m = this.f318744f;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        C18518c c18518c = C18518c.f60317a;
                        int i15 = C18518c.f60318b;
                        Modifier modifierM7349l = C1998d1.m7349l(companion, c18518c.m48216N5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15));
                        interfaceC3048a.mo12271u(742498209);
                        boolean zMo12268t = interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12203Q(c77808m);
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function1() { // from class: vh3.k
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C77805j.b.a.C90250b.m244678h(function1, c77808m, (BookingServicingClientActionFragment) obj);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        interfaceC3048a.mo12262r();
                        C52538z.m165091c(bookingServicingFooterFragmentM244670w, modifierM7349l, (Function1) objMo12199O, interfaceC3048a, BookingServicingFooterFragment.f256268f, 0);
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    m244679g(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }
            }

            /* compiled from: ReshopSharedHeadsUpScreen.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: vh3.j$b$a$c */
            public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ C77808m f318745d;

                /* renamed from: e */
                public final /* synthetic */ Function1<AbstractC82677d, Unit> f318746e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC53449i1<String> f318747f;

                /* renamed from: g */
                public final /* synthetic */ InterfaceC53449i1<BookingServicingToolbarFragment> f318748g;

                /* renamed from: h */
                public final /* synthetic */ InterfaceC53449i1<BookingServicingFooterFragment> f318749h;

                /* renamed from: i */
                public final /* synthetic */ String f318750i;

                /* JADX WARN: Multi-variable type inference failed */
                public c(C77808m c77808m, Function1<? super AbstractC82677d, Unit> function1, InterfaceC53449i1<String> interfaceC53449i1, InterfaceC53449i1<BookingServicingToolbarFragment> interfaceC53449i12, InterfaceC53449i1<BookingServicingFooterFragment> interfaceC53449i13, String str) {
                    this.f318745d = c77808m;
                    this.f318746e = function1;
                    this.f318747f = interfaceC53449i1;
                    this.f318748g = interfaceC53449i12;
                    this.f318749h = interfaceC53449i13;
                    this.f318750i = str;
                }

                /* renamed from: a */
                public final void m244680a(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(207708928, i14, -1, "com.experiences.sharedheadsup.presentation.ReshopSharedHeadsUpScreen.<anonymous>.<anonymous>.<anonymous> (ReshopSharedHeadsUpScreen.kt:121)");
                    }
                    Modifier modifierM7571f = C2043r1.m7571f(C3519q2.m15206a(Modifier.INSTANCE, "AppShellHeadsUpScreen"), 0.0f, 1, null);
                    C77808m c77808m = this.f318745d;
                    Function1<AbstractC82677d, Unit> function1 = this.f318746e;
                    InterfaceC53449i1<String> interfaceC53449i1 = this.f318747f;
                    InterfaceC53449i1<BookingServicingToolbarFragment> interfaceC53449i12 = this.f318748g;
                    InterfaceC53449i1<BookingServicingFooterFragment> interfaceC53449i13 = this.f318749h;
                    String str = this.f318750i;
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
                    int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7571f);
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
                    C77805j.m244662o(c77808m, function1, interfaceC53449i1, interfaceC53449i12, interfaceC53449i13, str, interfaceC3048a, 0);
                    interfaceC3048a.mo12244l();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    m244680a(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a(C77808m c77808m, Function1<? super AbstractC82677d, Unit> function1, InterfaceC53449i1<String> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, InterfaceC53449i1<BookingServicingToolbarFragment> interfaceC53449i13, InterfaceC53449i1<BookingServicingFooterFragment> interfaceC53449i14, String str) {
                this.f318735d = c77808m;
                this.f318736e = function1;
                this.f318737f = interfaceC53449i1;
                this.f318738g = interfaceC53449i12;
                this.f318739h = interfaceC53449i13;
                this.f318740i = interfaceC53449i14;
                this.f318741j = str;
            }

            /* renamed from: a */
            public final void m244675a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1283541764, i14, -1, "com.experiences.sharedheadsup.presentation.ReshopSharedHeadsUpScreen.<anonymous>.<anonymous> (ReshopSharedHeadsUpScreen.kt:99)");
                }
                if (C77805j.m244667t(this.f318738g)) {
                    BookingServicingToolbarFragment bookingServicingToolbarFragmentM244668u = C77805j.m244668u(this.f318739h);
                    Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "HeadsUpScreen");
                    C77808m c77808m = this.f318735d;
                    interfaceC3048a.mo12271u(1850860164);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(c77808m);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new C90249a(c77808m);
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C77805j.m244656i(bookingServicingToolbarFragmentM244668u, modifierM15206a, (Function1) ((KFunction) objMo12199O), this.f318736e, C77805j.m244667t(this.f318738g), this.f318737f, C76975c.m241308e(-808511199, true, new C90250b(this.f318740i, this.f318736e, this.f318735d), interfaceC3048a, 54), C76975c.m241308e(207708928, true, new c(this.f318735d, this.f318736e, this.f318737f, this.f318739h, this.f318740i, this.f318741j), interfaceC3048a, 54), interfaceC3048a, 14352432 | BookingServicingToolbarFragment.f259198i, 0);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m244675a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(C77808m c77808m, String str, Function1<? super AbstractC82677d, Unit> function1, InterfaceC53449i1<String> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, InterfaceC53449i1<BookingServicingToolbarFragment> interfaceC53449i13, InterfaceC53449i1<BookingServicingFooterFragment> interfaceC53449i14) {
            this.f318728d = c77808m;
            this.f318729e = str;
            this.f318730f = function1;
            this.f318731g = interfaceC53449i1;
            this.f318732h = interfaceC53449i12;
            this.f318733i = interfaceC53449i13;
            this.f318734j = interfaceC53449i14;
        }

        /* renamed from: a */
        public final void m244674a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-140717808, i14, -1, "com.experiences.sharedheadsup.presentation.ReshopSharedHeadsUpScreen.<anonymous> (ReshopSharedHeadsUpScreen.kt:98)");
            }
            C66903q.m209707F(this.f318728d.m244686t3(this.f318729e), C76975c.m241308e(-1283541764, true, new a(this.f318728d, this.f318730f, this.f318731g, this.f318732h, this.f318733i, this.f318734j, this.f318729e), interfaceC3048a, 54), interfaceC3048a, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m244674a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010c  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m244656i(final re.BookingServicingToolbarFragment r22, androidx.compose.p019ui.Modifier r23, final kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, ? extends xf3.AbstractC82677d> r24, final kotlin.jvm.functions.Function1<? super xf3.AbstractC82677d, kotlin.Unit> r25, final boolean r26, final kotlin.InterfaceC53449i1<java.lang.String> r27, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r28, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vh3.C77805j.m244656i(re.pe, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, boolean, n0.i1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m244657j(Function1 function1) {
        function1.invoke(new AbstractC82677d.NavBackAction(null));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m244658k(Function1 function1, Function1 function12, BookingServicingClientActionFragment action) {
        Intrinsics.checkNotNullParameter(action, "action");
        function1.invoke(function12.invoke(action));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m244659l(Function1 function1) {
        function1.invoke(new AbstractC82677d.NavBackAction(null));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m244660m(BookingServicingToolbarFragment bookingServicingToolbarFragment, Modifier modifier, Function1 function1, Function1 function12, boolean z14, InterfaceC53449i1 interfaceC53449i1, Function2 function2, Function2 function22, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m244656i(bookingServicingToolbarFragment, modifier, function1, function12, z14, interfaceC53449i1, function2, function22, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x014a  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m244661n(final java.lang.String r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super xf3.AbstractC82677d, kotlin.Unit> r21, md0.BookingServicingHeadsUpCriteriaInput r22, md0.BookingServicingStrategyInput r23, vh3.C77808m r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 571
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vh3.C77805j.m244661n(java.lang.String, kotlin.jvm.functions.Function1, md0.jr, md0.nt, vh3.m, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final void m244662o(final C77808m c77808m, final Function1<? super AbstractC82677d, Unit> function1, final InterfaceC53449i1<String> interfaceC53449i1, final InterfaceC53449i1<BookingServicingToolbarFragment> interfaceC53449i12, final InterfaceC53449i1<BookingServicingFooterFragment> interfaceC53449i13, String str, InterfaceC3048a interfaceC3048a, int i14) {
        Modifier modifier;
        float f14;
        interfaceC3048a.mo12271u(-169055274);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-169055274, i14, -1, "com.experiences.sharedheadsup.presentation.ReshopSharedHeadsUpScreen.HeadsUpQuery (ReshopSharedHeadsUpScreen.kt:59)");
        }
        BookingServicingHeadsUpCriteriaInput criteriaInput = c77808m.getCriteriaInput();
        interfaceC3048a.mo12271u(-1477898106);
        Unit unit = null;
        if (criteriaInput == null) {
            f14 = 0.0f;
            modifier = null;
        } else {
            BookingServicingStrategyInput strategy = c77808m.getStrategy();
            if (strategy == null) {
                strategy = new BookingServicingStrategyInput(EnumC47236cr.f189344i, AbstractC46506w0.INSTANCE.m146519c(EnumC50544sr.f200996j), null, 4, null);
            }
            Modifier modifierM7571f = C2043r1.m7571f(C3519q2.m15206a(Modifier.INSTANCE, "HeadsUpQuery"), 0.0f, 1, null);
            interfaceC3048a.mo12271u(-300196722);
            boolean zMo12268t = interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12203Q(c77808m);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: vh3.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C77805j.m244663p(function1, c77808m, (BookingServicingClientActionFragment) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function12 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-300193107);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(c77808m);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: vh3.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C77805j.m244664q(interfaceC53449i1, c77808m, interfaceC53449i12, interfaceC53449i13, (BookingServicingHeadsUpQuery.Presentation) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            modifier = null;
            f14 = 0.0f;
            C65690q.m205876b(null, criteriaInput, strategy, null, null, null, false, null, null, null, modifierM7571f, function12, (Function1) objMo12199O2, interfaceC3048a, 0, 6, 1017);
            unit = Unit.f159932a;
        }
        interfaceC3048a.mo12262r();
        if (unit == null) {
            if (str == null) {
                interfaceC3048a.mo12271u(-715192620);
                Modifier modifierM7350m = C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48216N5(interfaceC3048a, C18518c.f60318b), f14, 2, modifier);
                interfaceC3048a.mo12271u(-300159642);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(function1);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: vh3.i
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C77805j.m244665r(function1);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                C52465d2.m164919c(modifierM7350m, (Function0) objMo12199O3, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-714948774);
                C65688o.m205873b(modifier, interfaceC3048a, 0, 1);
                interfaceC3048a.mo12262r();
            }
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    /* renamed from: p */
    public static final Unit m244663p(Function1 function1, C77808m c77808m, BookingServicingClientActionFragment action) {
        Intrinsics.checkNotNullParameter(action, "action");
        function1.invoke(c77808m.m244687u3(action));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m244664q(InterfaceC53449i1 interfaceC53449i1, C77808m c77808m, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, BookingServicingHeadsUpQuery.Presentation presentation) {
        BookingServicingHeadsUpFragment bookingServicingHeadsUpFragment;
        BookingServicingHeadsUpFragment.Content content;
        BookingServicingHeadsUpContentFragment bookingServicingHeadsUpContentFragment;
        BookingServicingHeadsUpSuccessFragment bookingServicingHeadsUpSuccessFragment;
        BookingServicingHeadsUpSuccessFragment.Footer footer;
        BookingServicingHeadsUpFragment bookingServicingHeadsUpFragment2;
        BookingServicingHeadsUpFragment.Content content2;
        BookingServicingHeadsUpContentFragment bookingServicingHeadsUpContentFragment2;
        BookingServicingHeadsUpSuccessFragment bookingServicingHeadsUpSuccessFragment2;
        BookingServicingHeadsUpSuccessFragment.SuccessHeading successHeading;
        BookingServicingHeadingFragment bookingServicingHeadingFragment;
        BookingServicingHeadsUpFragment bookingServicingHeadsUpFragment3;
        BookingServicingHeadsUpFragment.Toolbar toolbar;
        BookingServicingFooterFragment bookingServicingFooterFragment = null;
        m244669v(interfaceC53449i12, (presentation == null || (bookingServicingHeadsUpFragment3 = presentation.getBookingServicingHeadsUpFragment()) == null || (toolbar = bookingServicingHeadsUpFragment3.getToolbar()) == null) ? null : toolbar.getBookingServicingToolbarFragment());
        interfaceC53449i1.setValue(String.valueOf((presentation == null || (bookingServicingHeadsUpFragment2 = presentation.getBookingServicingHeadsUpFragment()) == null || (content2 = bookingServicingHeadsUpFragment2.getContent()) == null || (bookingServicingHeadsUpContentFragment2 = content2.getBookingServicingHeadsUpContentFragment()) == null || (bookingServicingHeadsUpSuccessFragment2 = bookingServicingHeadsUpContentFragment2.getBookingServicingHeadsUpSuccessFragment()) == null || (successHeading = bookingServicingHeadsUpSuccessFragment2.getSuccessHeading()) == null || (bookingServicingHeadingFragment = successHeading.getBookingServicingHeadingFragment()) == null) ? null : bookingServicingHeadingFragment.getHeading()));
        if (presentation != null && (bookingServicingHeadsUpFragment = presentation.getBookingServicingHeadsUpFragment()) != null && (content = bookingServicingHeadsUpFragment.getContent()) != null && (bookingServicingHeadsUpContentFragment = content.getBookingServicingHeadsUpContentFragment()) != null && (bookingServicingHeadsUpSuccessFragment = bookingServicingHeadsUpContentFragment.getBookingServicingHeadsUpSuccessFragment()) != null && (footer = bookingServicingHeadsUpSuccessFragment.getFooter()) != null) {
            bookingServicingFooterFragment = footer.getBookingServicingFooterFragment();
        }
        m244671x(interfaceC53449i13, bookingServicingFooterFragment);
        c77808m.trackUsable();
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m244665r(Function1 function1) {
        function1.invoke(new AbstractC82677d.NavBackAction(null));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m244666s(String str, Function1 function1, BookingServicingHeadsUpCriteriaInput bookingServicingHeadsUpCriteriaInput, BookingServicingStrategyInput bookingServicingStrategyInput, C77808m c77808m, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m244661n(str, function1, bookingServicingHeadsUpCriteriaInput, bookingServicingStrategyInput, c77808m, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final boolean m244667t(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: u */
    public static final BookingServicingToolbarFragment m244668u(InterfaceC53449i1<BookingServicingToolbarFragment> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: v */
    public static final void m244669v(InterfaceC53449i1<BookingServicingToolbarFragment> interfaceC53449i1, BookingServicingToolbarFragment bookingServicingToolbarFragment) {
        interfaceC53449i1.setValue(bookingServicingToolbarFragment);
    }

    /* renamed from: w */
    public static final BookingServicingFooterFragment m244670w(InterfaceC53449i1<BookingServicingFooterFragment> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: x */
    public static final void m244671x(InterfaceC53449i1<BookingServicingFooterFragment> interfaceC53449i1, BookingServicingFooterFragment bookingServicingFooterFragment) {
        interfaceC53449i1.setValue(bookingServicingFooterFragment);
    }
}
