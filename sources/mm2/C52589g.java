package mm2;

import androidx.compose.foundation.layout.C1998d1;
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
import bt.UserGeneratedContentExperienceScoreRating;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import d00.ProductRatingSummaryQuery;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import okhttp3.internal.p482ws.WebSocketProtocol;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import rz2.C66903q;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xv3.InterfaceC84103o0;

/* compiled from: GuestExperienceScore.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a#\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ld00/c$e;", "experienceScoreInfo", "", "m", "(Landroidx/compose/ui/Modifier;Ld00/c$e;Landroidx/compose/runtime/a;II)V", "g", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mm2.g */
/* loaded from: classes2.dex */
public final class C52589g {

    /* compiled from: GuestExperienceScore.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.guestexperiencescore.GuestExperienceScoreKt$GuestExperienceScore$5$1", m123675f = "GuestExperienceScore.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: mm2.g$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f210568d;

        /* renamed from: e */
        public final /* synthetic */ ClientSideImpressionEventAnalytics f210569e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f210570f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f210569e = clientSideImpressionEventAnalytics;
            this.f210570f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f210569e, this.f210570f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f210568d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics = this.f210569e;
            if (clientSideImpressionEventAnalytics != null) {
                String referrerId = clientSideImpressionEventAnalytics.getReferrerId();
                String event = this.f210569e.getEvent();
                InterfaceC74590v.a.m234672f(this.f210570f, referrerId, this.f210569e.getLinkName(), event, null, 8, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: g */
    public static final void m165194g(Modifier modifier, final ProductRatingSummaryQuery.ExperienceScoreInfo experienceScoreInfo, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        ProductRatingSummaryQuery.Primary primary;
        ProductRatingSummaryQuery.ExperienceScoreRating experienceScoreRating;
        final UserGeneratedContentExperienceScoreRating userGeneratedContentExperienceScoreRating;
        List<String> listM29835c;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-355347736);
        int i17 = i15 & 1;
        if (i17 != 0) {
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(experienceScoreInfo) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-355347736, i16, -1, "com.eg.shareduicomponents.product.guestexperiencescore.GuestExperienceScore (GuestExperienceScore.kt:48)");
            }
            if (experienceScoreInfo == null || (primary = experienceScoreInfo.getPrimary()) == null || (experienceScoreRating = primary.getExperienceScoreRating()) == null || (userGeneratedContentExperienceScoreRating = experienceScoreRating.getUserGeneratedContentExperienceScoreRating()) == null) {
                final Modifier modifier5 = modifier4;
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mm2.b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C52589g.m165196i(modifier5, experienceScoreInfo, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            String secondary = userGeneratedContentExperienceScoreRating.getSecondary();
            if ((secondary == null || StringsKt.m130339n0(secondary)) && ((listM29835c = userGeneratedContentExperienceScoreRating.m29835c()) == null || listM29835c.isEmpty())) {
                final Modifier modifier6 = modifier4;
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F2 != null) {
                    interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: mm2.c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C52589g.m165197j(modifier6, experienceScoreInfo, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier modifierM7352o = C1998d1.m7352o(modifier4, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            modifier3 = modifier4;
            interfaceC3048aMo12172C.mo12271u(-2094499630);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function1() { // from class: mm2.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C52589g.m165198k((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM7352o, true, (Function1) objMo12199O);
            interfaceC3048aMo12172C.mo12271u(-2094498228);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(userGeneratedContentExperienceScoreRating);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: mm2.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C52589g.m165199l(userGeneratedContentExperienceScoreRating, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM241497e, (Function1) objMo12199O2);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241495c);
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
            String secondary2 = userGeneratedContentExperienceScoreRating.getSecondary();
            String str = (secondary2 == null || secondary2.length() <= 0) ? null : secondary2;
            interfaceC3048aMo12172C.mo12271u(881599431);
            if (str != null) {
                C18400a1.m45685a(C3519q2.m15206a(Modifier.INSTANCE, "GEX_SCORE_TITLE"), new EGDSTypographyAttributes(str, null, true, null, null, 0, 58, null), AbstractC52077e.i.f208233b, interfaceC3048aMo12172C, (AbstractC52077e.i.f208242k << 6) | (EGDSTypographyAttributes.f58720g << 3) | 6, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            List<String> listM29835c2 = userGeneratedContentExperienceScoreRating.m29835c();
            interfaceC3048aMo12172C.mo12271u(881612014);
            if (listM29835c2 != null) {
                Iterator<T> it = listM29835c2.iterator();
                while (it.hasNext()) {
                    InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                    C18465v0.m46468a((String) it.next(), new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(Modifier.INSTANCE, "GEX_SCORE_DESCRIPTION"), 0, 0, null, interfaceC3048a2, (AbstractC52073a.c.f208127f << 3) | 384, 56);
                    interfaceC3048aMo12172C = interfaceC3048a2;
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            ProductRatingSummaryQuery.ImpressionAnalytics impressionAnalytics = experienceScoreInfo.getImpressionAnalytics();
            ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics = impressionAnalytics != null ? impressionAnalytics.getClientSideImpressionEventAnalytics() : null;
            interfaceC3048aMo12172C.mo12271u(-2094461114);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(clientSideImpressionEventAnalytics) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new a(clientSideImpressionEventAnalytics, interfaceC74590vM234673a, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(clientSideImpressionEventAnalytics, (Function2) objMo12199O3, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F3 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F3 != null) {
            interfaceC53450i2Mo12181F3.mo12535a(new Function2() { // from class: mm2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52589g.m165195h(modifier3, experienceScoreInfo, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m165195h(Modifier modifier, ProductRatingSummaryQuery.ExperienceScoreInfo experienceScoreInfo, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m165194g(modifier, experienceScoreInfo, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m165196i(Modifier modifier, ProductRatingSummaryQuery.ExperienceScoreInfo experienceScoreInfo, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m165194g(modifier, experienceScoreInfo, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m165197j(Modifier modifier, ProductRatingSummaryQuery.ExperienceScoreInfo experienceScoreInfo, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m165194g(modifier, experienceScoreInfo, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m165198k(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m165199l(UserGeneratedContentExperienceScoreRating userGeneratedContentExperienceScoreRating, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        String secondary = userGeneratedContentExperienceScoreRating.getSecondary();
        List<String> listM29835c = userGeneratedContentExperienceScoreRating.m29835c();
        C77035t.m241632d0(clearAndSetSemantics, secondary + " " + (listM29835c != null ? CollectionsKt.m123302E0(listM29835c, " ", null, null, 0, null, null, 62, null) : null));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m165200m(final Modifier modifier, final ProductRatingSummaryQuery.ExperienceScoreInfo experienceScoreInfo, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(514799821);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(experienceScoreInfo) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(514799821, i16, -1, "com.eg.shareduicomponents.product.guestexperiencescore.GuestExperienceScoreContainer (GuestExperienceScore.kt:35)");
            }
            if (experienceScoreInfo != null) {
                m165194g(modifier, experienceScoreInfo, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mm2.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52589g.m165201n(modifier, experienceScoreInfo, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m165201n(Modifier modifier, ProductRatingSummaryQuery.ExperienceScoreInfo experienceScoreInfo, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m165200m(modifier, experienceScoreInfo, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
