package kotlin;

import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import java.util.Locale;
import ke.UiBanner;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p317ic.AffiliatesStatsQuery;
import p378kc.AffiliatesAnalyticsInfo;
import p378kc.AffiliatesCarousel;
import p378kc.AffiliatesLodgingStatsSuccessResponse;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qr1.C62963h;
import ri2.C65483a;
import rz2.C66903q;
import tz2.C74592x;
import tz2.InterfaceC74571c;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75879b;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: ViewStats.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a?\u0010\b\u001a\u00020\u00052\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\b\u0010\t\u001a?\u0010\n\u001a\u00020\u00052\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\n\u0010\t\u001a:\u0010\u0013\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00050\rH\u0001¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lic/i$c;", "state", "Lkotlin/Function0;", "", "onDismiss", "onLink", "n", "(Ln0/d3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "i", "Lkc/gi;", "data", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "url", "onPropertySelected", "r", "(Lkc/gi;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vk1.a1 */
/* loaded from: classes18.dex */
public final class C77902a1 {

    /* compiled from: ViewStats.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.viewstats.ViewStatsKt$ViewStats$1$1", m123675f = "ViewStats.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: vk1.a1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f319114d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f319115e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f319116f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2738f2 c2738f2, Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f319115e = c2738f2;
            this.f319116f = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f319115e, this.f319116f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f319114d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f319115e.m10805e() == EnumC2743g2.Hidden) {
                this.f319116f.invoke();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ViewStats.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vk1.a1$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<AffiliatesStatsQuery.Data>> f319117d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f319118e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f319119f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<AffiliatesStatsQuery.Data>> interfaceC53426d3, Function0<Unit> function0, Function0<Unit> function02) {
            this.f319117d = interfaceC53426d3;
            this.f319118e = function0;
            this.f319119f = function02;
        }

        /* renamed from: a */
        public final void m244893a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2072574910, i14, -1, "com.eg.shareduicomponents.affiliate.viewstats.ViewStats.<anonymous> (ViewStats.kt:67)");
            }
            C77902a1.m244882i(this.f319117d, this.f319118e, this.f319119f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m244893a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: i */
    public static final void m244882i(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<AffiliatesStatsQuery.Data>> state, @NotNull final Function0<Unit> onDismiss, @NotNull final Function0<Unit> onLink, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Icon icon;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onLink, "onLink");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(876510681);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLink) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(876510681, i15, -1, "com.eg.shareduicomponents.affiliate.viewstats.AffiliateViewStats (ViewStats.kt:89)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            int i16 = ((Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenHeightDp;
            final String pointOfSaleUrl = ((InterfaceC74571c) interfaceC3048aMo12172C.mo12231e(C66903q.m209710I())).getPointOfSaleUrl();
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7574i(companion, C42759h.m134762p(C42759h.m134762p(i16) - C18518c.f60317a.m48509y5(interfaceC3048aMo12172C, C18518c.f60318b))), "viewStatsBottomSheetContent");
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
            interfaceC3048aMo12172C.mo12271u(-1942502971);
            int i17 = i15 & 14;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | (i17 == 4) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: vk1.s0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C77902a1.m244884k(interfaceC74590vM234673a, state, onDismiss);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1942497375);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | (i17 == 4) | ((i15 & 896) == 256);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: vk1.t0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C77902a1.m244885l(interfaceC74590vM234673a, state, onLink);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90459r0.m244966n(function0, (Function0) objMo12199O2, interfaceC3048aMo12172C, 0);
            C18452r.m46347a(C1882e.m6778d(companion, C18516a.f60310a.m47271Ug(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), interfaceC3048aMo12172C, 0);
            AbstractC76863d<AffiliatesStatsQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(-87571377);
                C77908c1.m244895b(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(-87444060);
                AffiliatesStatsQuery.Data dataMo240752a = state.getValue().mo240752a();
                Integer numM195972m = null;
                String lowerCase = null;
                AffiliatesStatsQuery.AffiliatesStats affiliatesStats = dataMo240752a != null ? dataMo240752a.getAffiliatesStats() : null;
                if ((affiliatesStats != null ? affiliatesStats.getAffiliatesLodgingStatsSuccessResponse() : null) != null) {
                    interfaceC3048aMo12172C.mo12271u(-87304467);
                    AffiliatesLodgingStatsSuccessResponse affiliatesLodgingStatsSuccessResponse = affiliatesStats.getAffiliatesLodgingStatsSuccessResponse();
                    interfaceC3048aMo12172C.mo12271u(-1942475386);
                    boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12268t(pointOfSaleUrl);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new Function1() { // from class: vk1.u0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C77902a1.m244883j(context, pointOfSaleUrl, (String) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    m244891r(affiliatesLodgingStatsSuccessResponse, (Function1) objMo12199O3, interfaceC3048aMo12172C, 0);
                    C75879b.m237747Q0(interfaceC74590vM234673a, affiliatesStats.getAffiliatesLodgingStatsSuccessResponse());
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    if ((affiliatesStats != null ? affiliatesStats.getAffiliatesStatsFailureResponse() : null) != null) {
                        interfaceC3048aMo12172C.mo12271u(-86792347);
                        UiBanner uiBanner = affiliatesStats.getAffiliatesStatsFailureResponse().getBanner().getUiBanner();
                        UiBanner.Icon icon2 = uiBanner.getIcon();
                        String str = icon2 != null ? icon2.get__typename() : null;
                        UiBanner.Icon icon3 = uiBanner.getIcon();
                        String token = (icon3 == null || (icon = icon3.getIcon()) == null) ? null : icon.getToken();
                        String heading = uiBanner.getHeading();
                        String message = uiBanner.getMessage();
                        interfaceC3048aMo12172C.mo12271u(-1942450142);
                        if (token != null) {
                            if (str != null) {
                                lowerCase = str.toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            }
                            numM195972m = C62963h.m195972m(token, lowerCase, interfaceC3048aMo12172C, 0, 0);
                        }
                        Integer num = numM195972m;
                        interfaceC3048aMo12172C.mo12262r();
                        C77911e.m244901e(heading, message, num, interfaceC3048aMo12172C, 0, 0);
                        C75879b.m237732L0(interfaceC74590vM234673a, affiliatesStats.getAffiliatesStatsFailureResponse());
                        interfaceC3048aMo12172C.mo12262r();
                    } else {
                        interfaceC3048aMo12172C.mo12271u(-86151546);
                        C77911e.m244901e(null, null, null, interfaceC3048aMo12172C, 0, 7);
                        interfaceC3048aMo12172C.mo12262r();
                    }
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-86072186);
                C77911e.m244901e(null, null, null, interfaceC3048aMo12172C, 0, 7);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vk1.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77902a1.m244886m(state, onDismiss, onLink, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m244883j(Context context, String str, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C65483a.m204830c(C65483a.f262433a, context, str + it, true, false, false, false, false, Constants.SWIPE_MIN_DISTANCE, null);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m244884k(InterfaceC74590v interfaceC74590v, InterfaceC53426d3 interfaceC53426d3, Function0 function0) {
        AffiliatesStatsQuery.Data data = (AffiliatesStatsQuery.Data) ((AbstractC76863d) interfaceC53426d3.getValue()).mo240752a();
        C75879b.m237713F(interfaceC74590v, data != null ? data.getAffiliatesStats() : null);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m244885l(InterfaceC74590v interfaceC74590v, InterfaceC53426d3 interfaceC53426d3, Function0 function0) {
        AffiliatesStatsQuery.Data data = (AffiliatesStatsQuery.Data) ((AbstractC76863d) interfaceC53426d3.getValue()).mo240752a();
        C75879b.m237744P0(interfaceC74590v, data != null ? data.getAffiliatesStats() : null);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m244886m(InterfaceC53426d3 interfaceC53426d3, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m244882i(interfaceC53426d3, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m244887n(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<AffiliatesStatsQuery.Data>> state, @NotNull final Function0<Unit> onDismiss, @NotNull final Function0<Unit> onLink, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onLink, "onLink");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2096702584);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLink) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2096702584, i15, -1, "com.eg.shareduicomponents.affiliate.viewstats.ViewStats (ViewStats.kt:46)");
            }
            EnumC2743g2 enumC2743g2 = EnumC2743g2.Expanded;
            interfaceC3048aMo12172C.mo12271u(-388512813);
            int i16 = i15 & 112;
            boolean z14 = i16 == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: vk1.x0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C77902a1.m244888o(onDismiss, (EnumC2743g2) obj));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2738f2 c2738f2M10779j = C2733e2.m10779j(enumC2743g2, null, (Function1) objMo12199O, true, interfaceC3048aMo12172C, 3078, 2);
            EnumC2743g2 enumC2743g2M10805e = c2738f2M10779j.m10805e();
            interfaceC3048aMo12172C.mo12271u(-388506272);
            boolean zMo12203Q = (i16 == 32) | interfaceC3048aMo12172C.mo12203Q(c2738f2M10779j);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new a(c2738f2M10779j, onDismiss, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(enumC2743g2M10805e, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
            if (c2738f2M10779j.m10805e() == enumC2743g2) {
                AbstractC7990d.c cVar = new AbstractC7990d.c(false, C76975c.m241308e(-2072574910, true, new b(state, onDismiss, onLink), interfaceC3048aMo12172C, 54));
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(-388489391);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: vk1.y0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C77902a1.m244889p((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C87004d.m273024e(cVar, C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O3, 1, null), "viewStatsBottomSheet"), c2738f2M10779j, false, false, false, C77915g.f319142a.m244912a(), interfaceC3048aMo12172C, 1600512 | AbstractC7990d.c.f41033d | (C2738f2.f14586e << 6), 32);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vk1.z0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77902a1.m244890q(state, onDismiss, onLink, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final boolean m244888o(Function0 function0, EnumC2743g2 newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        if (newState != EnumC2743g2.Hidden) {
            return true;
        }
        function0.invoke();
        return true;
    }

    /* renamed from: p */
    public static final Unit m244889p(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241645k(semantics);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m244890q(InterfaceC53426d3 interfaceC53426d3, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m244887n(interfaceC53426d3, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m244891r(@NotNull final AffiliatesLodgingStatsSuccessResponse data, @NotNull final Function1<? super String, Unit> onPropertySelected, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AffiliatesAnalyticsInfo affiliatesAnalyticsInfo;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onPropertySelected, "onPropertySelected");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(889754719);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onPropertySelected) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(889754719, i15, -1, "com.eg.shareduicomponents.affiliate.viewstats.ViewStatsDetails (ViewStats.kt:149)");
            }
            AffiliatesLodgingStatsSuccessResponse.AnalyticsInfo analyticsInfo = data.getAnalyticsInfo();
            AffiliatesAnalyticsInfo.AlternateProperties alternateProperties = (analyticsInfo == null || (affiliatesAnalyticsInfo = analyticsInfo.getAffiliatesAnalyticsInfo()) == null) ? null : affiliatesAnalyticsInfo.getAlternateProperties();
            Modifier modifierM7348k = C1998d1.m7348k(ScrollKt.m6667f(Modifier.INSTANCE, ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null), C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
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
            C77922j0.m244923F(data, interfaceC3048aMo12172C, i15 & 14);
            AffiliatesCarousel affiliatesCarousel = alternateProperties != null ? alternateProperties.getAffiliatesCarousel() : null;
            interfaceC3048aMo12172C.mo12271u(-1017644190);
            if (affiliatesCarousel != null) {
                C77949x.m244980K(affiliatesCarousel, onPropertySelected, interfaceC3048aMo12172C, i15 & 112);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vk1.w0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77902a1.m244892s(data, onPropertySelected, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m244892s(AffiliatesLodgingStatsSuccessResponse affiliatesLodgingStatsSuccessResponse, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m244891r(affiliatesLodgingStatsSuccessResponse, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
