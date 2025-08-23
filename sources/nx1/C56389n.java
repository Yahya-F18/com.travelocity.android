package nx1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import du3.C23268a;
import hx1.C33268b;
import jx1.AbstractC38409a;
import jx1.DealsSearchFormData;
import jx1.EnumC38412d;
import ke.ClientSideAnalytics;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lx1.AbstractC45586a;
import md0.vr0;
import n10.EgdsSearchFormLocationField;
import nx1.AbstractC56391p;
import nx1.C56389n;
import org.jetbrains.annotations.NotNull;
import ox1.C58505k;
import p658v0.C76975c;
import p662v4.C77246a;
import q10.EGDSBasicTravelerSelectorFragment;
import qx1.C63358p;
import rz2.C66892f0;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xv3.InterfaceC84103o0;
import za3.C87006f;

/* compiled from: DealsSearchForm.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u001a5\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001aa\u0010\u0014\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u00042\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a!\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0003¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0019²\u0006\f\u0010\u0018\u001a\u00020\u00108\nX\u008a\u0084\u0002"}, m122960d2 = {"Lnx1/o;", "uiModel", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Ljx1/a;", "", "onAction", "q", "(Lnx1/o;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ljx1/b;", "dealsSearchFormData", "", "isSearchButtonClicked", "Lkotlin/Function0;", "onSearchButtonClicked", "Ljx1/d;", "", "getErrorMessage", "onNavigateToFullscreen", "w", "(Ljx1/b;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "l", "(Lnx1/o;Ljx1/b;Landroidx/compose/runtime/a;I)V", "fullScreenComponentState", "deal-discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nx1.n */
/* loaded from: classes18.dex */
public final class C56389n {

    /* compiled from: DealsSearchForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: nx1.n$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSBasicTravelerSelectorFragment f223471d;

        /* renamed from: e */
        public final /* synthetic */ DealsSearchFormData f223472e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f223473f;

        /* renamed from: g */
        public final /* synthetic */ C56390o f223474g;

        public a(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment, DealsSearchFormData dealsSearchFormData, InterfaceC74590v interfaceC74590v, C56390o c56390o) {
            this.f223471d = eGDSBasicTravelerSelectorFragment;
            this.f223472e = dealsSearchFormData;
            this.f223473f = interfaceC74590v;
            this.f223474g = c56390o;
        }

        /* renamed from: i */
        public static final Unit m175660i(DealsSearchFormData dealsSearchFormData, C56390o c56390o, InterfaceC74590v interfaceC74590v, EGDSBasicTravelerSelectorFragment basicTravelerSelectorFragment) {
            Intrinsics.checkNotNullParameter(basicTravelerSelectorFragment, "basicTravelerSelectorFragment");
            ClientSideAnalytics clientSideAnalyticsM98564e = C33268b.m98564e(dealsSearchFormData);
            if (clientSideAnalyticsM98564e != null) {
                C68042r.m213549l(interfaceC74590v, clientSideAnalyticsM98564e);
            }
            c56390o.m175681s(basicTravelerSelectorFragment);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m175661k(C56390o c56390o, EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
            c56390o.m175676n();
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m175662h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1261826079, i14, -1, "com.eg.shareduicomponents.dealdiscovery.searchForm.presentation.DealsFullScreenComponent.<anonymous> (DealsSearchForm.kt:166)");
            }
            EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment = this.f223471d;
            interfaceC3048a.mo12271u(1072999506);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f223472e) | interfaceC3048a.mo12203Q(this.f223473f) | interfaceC3048a.mo12203Q(this.f223474g);
            final DealsSearchFormData dealsSearchFormData = this.f223472e;
            final C56390o c56390o = this.f223474g;
            final InterfaceC74590v interfaceC74590v = this.f223473f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: nx1.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C56389n.a.m175660i(dealsSearchFormData, c56390o, interfaceC74590v, (EGDSBasicTravelerSelectorFragment) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1073010710);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f223474g);
            final C56390o c56390o2 = this.f223474g;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: nx1.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C56389n.a.m175661k(c56390o2, (EGDSBasicTravelerSelectorFragment) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C63358p.m197031s(eGDSBasicTravelerSelectorFragment, false, false, function1, (Function1) objMo12199O2, interfaceC3048a, 0, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m175662h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DealsSearchForm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.searchForm.presentation.DealsSearchFormKt$DealsSearchForm$1$1", m123675f = "DealsSearchForm.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: nx1.n$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f223475d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC56391p f223476e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f223477f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC56391p abstractC56391p, InterfaceC74590v interfaceC74590v, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f223476e = abstractC56391p;
            this.f223477f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f223476e, this.f223477f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            UisPrimeClientSideAnalytics impressionAnalytics;
            C23268a.m68194g();
            if (this.f223475d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            DealsSearchFormData dealsSearchFormData = ((AbstractC56391p.c) this.f223476e).getDealsSearchFormData();
            if (dealsSearchFormData != null && (impressionAnalytics = dealsSearchFormData.getImpressionAnalytics()) != null) {
                this.f223477f.trackEvent(impressionAnalytics.getReferrerId(), impressionAnalytics.getLinkName(), vr0.f205001h.getRawValue(), C33268b.m98565f(impressionAnalytics.m120756c()));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DealsSearchForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nx1.n$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f223478a;

        static {
            int[] iArr = new int[EnumC38412d.values().length];
            try {
                iArr[EnumC38412d.f148314e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC38412d.f148313d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f223478a = iArr;
        }
    }

    /* renamed from: l */
    public static final void m175643l(final C56390o c56390o, final DealsSearchFormData dealsSearchFormData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1251986819);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c56390o) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(dealsSearchFormData) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1251986819, i15, -1, "com.eg.shareduicomponents.dealdiscovery.searchForm.presentation.DealsFullScreenComponent (DealsSearchForm.kt:150)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            int i16 = c.f223478a[c56390o.m175671i().getValue().ordinal()];
            if (i16 == 1) {
                interfaceC3048aMo12172C.mo12271u(1083076055);
                EgdsSearchFormLocationField egdsSearchFormLocationFieldM98563d = C33268b.m98563d(dealsSearchFormData);
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "DealsTypeaheadComponent");
                interfaceC3048aMo12172C.mo12271u(1974607038);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(dealsSearchFormData) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(c56390o);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: nx1.k
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C56389n.m175646o(dealsSearchFormData, c56390o, tracking, (AbstractC45586a) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C58505k.m182859h(modifierM15206a, (Function1) objMo12199O, c56390o.m175673k(C66892f0.m209675E(interfaceC3048aMo12172C, 0), egdsSearchFormLocationFieldM98563d), false, interfaceC3048aMo12172C, 3078, 0);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12262r();
            } else if (i16 != 2) {
                interfaceC3048aMo12172C.mo12271u(1084035753);
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048aMo12172C.mo12271u(1081798731);
                EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragmentM175670h = c56390o.m175670h();
                if (eGDSBasicTravelerSelectorFragmentM175670h == null) {
                    c56390o.m175676n();
                    interfaceC3048aMo12172C.mo12262r();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                    InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                    if (interfaceC53450i2Mo12181F != null) {
                        interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nx1.i
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return C56389n.m175644m(c56390o, dealsSearchFormData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                Modifier modifierM15206a2 = C3519q2.m15206a(Modifier.INSTANCE, "DealsFullScreenComponent");
                AbstractC7990d.c cVar = new AbstractC7990d.c(false, C76975c.m241308e(1261826079, true, new a(eGDSBasicTravelerSelectorFragmentM175670h, dealsSearchFormData, tracking, c56390o), interfaceC3048aMo12172C, 54));
                interfaceC3048aMo12172C.mo12271u(1974569639);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c56390o);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: nx1.j
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C56389n.m175645n(c56390o);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C87006f.m273044b(modifierM15206a2, null, (Function0) objMo12199O2, cVar, true, true, interfaceC3048a2, (AbstractC7990d.c.f41033d << 9) | 221190, 2);
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: nx1.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56389n.m175647p(c56390o, dealsSearchFormData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m175644m(C56390o c56390o, DealsSearchFormData dealsSearchFormData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m175643l(c56390o, dealsSearchFormData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m175645n(C56390o c56390o) {
        c56390o.m175676n();
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m175646o(DealsSearchFormData dealsSearchFormData, C56390o c56390o, InterfaceC74590v interfaceC74590v, AbstractC45586a typeaheadAction) {
        Intrinsics.checkNotNullParameter(typeaheadAction, "typeaheadAction");
        if (typeaheadAction instanceof AbstractC45586a.a) {
            ClientSideAnalytics clientSideAnalyticsM98562c = C33268b.m98562c(dealsSearchFormData);
            if (clientSideAnalyticsM98562c != null) {
                C68042r.m213549l(interfaceC74590v, clientSideAnalyticsM98562c);
            }
            c56390o.m175680r(((AbstractC45586a.a) typeaheadAction).getSelectedSuggestions());
        } else {
            if (!(typeaheadAction instanceof AbstractC45586a.b)) {
                throw new NoWhenBranchMatchedException();
            }
            c56390o.m175676n();
        }
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m175647p(C56390o c56390o, DealsSearchFormData dealsSearchFormData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m175643l(c56390o, dealsSearchFormData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m175648q(@NotNull final C56390o uiModel, Modifier modifier, @NotNull final Function1<? super AbstractC38409a, Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Modifier modifier2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(uiModel, "uiModel");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1370852106);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(uiModel) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1370852106, i16, -1, "com.eg.shareduicomponents.dealdiscovery.searchForm.presentation.DealsSearchForm (DealsSearchForm.kt:44)");
            }
            AbstractC56391p abstractC56391p = (AbstractC56391p) C77246a.m242495c(uiModel.m175674l(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            if (abstractC56391p instanceof AbstractC56391p.c) {
                InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
                Unit unit = Unit.f159932a;
                interfaceC3048aMo12172C.mo12271u(-66716553);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(abstractC56391p) | interfaceC3048aMo12172C.mo12203Q(tracking);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new b(abstractC56391p, tracking, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
                interfaceC3048aMo12172C.mo12271u(-66702140);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = uiModel.m175671i();
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-66700172);
                if (m175649r((InterfaceC53449i1) objMo12199O2) != EnumC38412d.f148315f) {
                    m175643l(uiModel, ((AbstractC56391p.c) abstractC56391p).getDealsSearchFormData(), interfaceC3048aMo12172C, i16 & 14);
                }
                interfaceC3048aMo12172C.mo12262r();
                DealsSearchFormData dealsSearchFormData = ((AbstractC56391p.c) abstractC56391p).getDealsSearchFormData();
                boolean zBooleanValue = ((Boolean) C77246a.m242495c(uiModel.m175675m(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue()).booleanValue();
                interfaceC3048aMo12172C.mo12271u(-66675858);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(uiModel) | ((i16 & 896) == 256);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: nx1.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C56389n.m175650s(uiModel, onAction);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                Function0 function0 = (Function0) objMo12199O3;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-66685938);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(uiModel);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: nx1.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C56389n.m175651t(uiModel, (EnumC38412d) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                Function1 function1 = (Function1) objMo12199O4;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-66672583);
                boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(uiModel);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q3 || objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new Function1() { // from class: nx1.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C56389n.m175652u(uiModel, (EnumC38412d) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                interfaceC3048aMo12172C.mo12262r();
                modifier2 = modifier4;
                m175654w(dealsSearchFormData, modifier2, zBooleanValue, function0, function1, (Function1) objMo12199O5, interfaceC3048aMo12172C, i16 & 112, 0);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            } else {
                modifier2 = modifier4;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nx1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56389n.m175653v(uiModel, modifier3, onAction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final EnumC38412d m175649r(InterfaceC53449i1<EnumC38412d> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: s */
    public static final Unit m175650s(C56390o c56390o, Function1 function1) {
        c56390o.m175682t(function1);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final String m175651t(C56390o c56390o, EnumC38412d component) {
        Intrinsics.checkNotNullParameter(component, "component");
        return c.f223478a[component.ordinal()] == 1 ? c56390o.m175672j() : "";
    }

    /* renamed from: u */
    public static final Unit m175652u(C56390o c56390o, EnumC38412d fullscreenState) {
        Intrinsics.checkNotNullParameter(fullscreenState, "fullscreenState");
        c56390o.m175677o(fullscreenState);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m175653v(C56390o c56390o, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m175648q(c56390o, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01f3  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m175654w(final jx1.DealsSearchFormData r26, androidx.compose.p019ui.Modifier r27, final boolean r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super jx1.EnumC38412d, java.lang.String> r30, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super jx1.EnumC38412d, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 841
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nx1.C56389n.m175654w(jx1.b, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x */
    public static final Unit m175655x(Function1 function1) {
        function1.invoke(EnumC38412d.f148314e);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m175656y(Function1 function1) {
        function1.invoke(EnumC38412d.f148313d);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m175657z(DealsSearchFormData dealsSearchFormData, Modifier modifier, boolean z14, Function0 function0, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m175654w(dealsSearchFormData, modifier, z14, function0, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
