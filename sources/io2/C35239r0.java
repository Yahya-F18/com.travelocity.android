package io2;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2738f2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import ge.EgdsHeading;
import ge.EgdsStylizedText;
import io.ably.lib.transport.Defaults;
import io2.C35239r0;
import iz2.InterfaceC35841c;
import java.util.Iterator;
import java.util.List;
import ke.ClickstreamAnalyticsData;
import ke.HttpURI;
import ke.UiLinkAction;
import ke.Uri;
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
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.uh1;
import md0.um0;
import md3.AbstractC52073a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p275h1.AbstractC31158c;
import p479oj.IconFragment;
import p479oj.LoyaltyRewardsFlightDelayBannerActionFragment;
import p479oj.LoyaltyRewardsFlightDelayBannerFragment;
import p479oj.LoyaltyRewardsFlightDelayContentFragment;
import p479oj.LoyaltyRewardsFlightDelayFragment;
import p479oj.LoyaltyRewardsFlightDelayHeadingFragment;
import p479oj.LoyaltyRewardsFlightDelaySheetCardFragment;
import p479oj.LoyaltyRewardsFlightDelaySheetFragment;
import p479oj.LoyaltyRewardsFlightDelayToolbarFragment;
import p607t1.C71326e;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import q30.UILinkActionFragment;
import qq1.C62919e0;
import qq1.C62931l;
import qr1.C62963h;
import rz2.C66903q;
import s72.C68031g;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import sb3.EnumC68180e;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import wp1.C80145a;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: RewardsActivityFlightDelayBenefit.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a[\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a;\u0010\u0017\u001a\u00020\t2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a/\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\rH\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a/\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\rH\u0003¢\u0006\u0004\b\u001d\u0010\u001c\u001aQ\u0010\"\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\b2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u00142\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\rH\u0003¢\u0006\u0004\b\"\u0010#\u001a\u001f\u0010%\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020$2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b%\u0010&\u001a/\u0010(\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010'2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\rH\u0003¢\u0006\u0004\b(\u0010)\u001a/\u0010*\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010'2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\rH\u0003¢\u0006\u0004\b*\u0010)\u001a?\u0010,\u001a\u00020\t2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\t0\r2\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\r2\b\b\u0002\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b,\u0010-\u001a\u000f\u0010.\u001a\u00020\u000bH\u0003¢\u0006\u0004\b.\u0010/\u001a'\u00101\u001a\u00020\u0000*\u00020\u00002\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\u0007H\u0002¢\u0006\u0004\b1\u00102¨\u00065²\u0006\u000e\u00103\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00104\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Luz2/d;", "Lmj/b$b;", "result", "Liz2/c;", "refreshDataAction", "Lkotlin/Function1;", "", "", "onClick", "", "hasSentImpression", "Lkotlin/Function0;", "onImpressionSent", "s", "(Landroidx/compose/ui/Modifier;Luz2/d;Liz2/c;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "title", "U", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "", "Loj/n2$a;", "contentItems", "O", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Loj/d2;", "data", "K", "(Landroidx/compose/ui/Modifier;Loj/d2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "I", "toolbarTitle", "Loj/d3$a;", "contents", "onDismiss", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lge/c9;", "D", "(Lge/c9;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Loj/t2;", "z", "(Landroidx/compose/ui/Modifier;Loj/t2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "x", "content", "F", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "b0", "(Landroidx/compose/runtime/a;I)Z", "onVisibilityChanged", "a0", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "dialogVisible", "isVisible", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: io2.r0 */
/* loaded from: classes2.dex */
public final class C35239r0 {

    /* compiled from: RewardsActivityFlightDelayBenefit.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: io2.r0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<LoyaltyRewardsFlightDelaySheetFragment.Content> f134507d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f134508e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f134509f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f134510g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74589u f134511h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<LoyaltyRewardsFlightDelaySheetFragment.Content> list, Modifier modifier, Function1<? super String, Unit> function1, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u) {
            this.f134507d = list;
            this.f134508e = modifier;
            this.f134509f = function1;
            this.f134510g = interfaceC74590v;
            this.f134511h = interfaceC74589u;
        }

        /* renamed from: h */
        public static final Unit m105453h(String str, ClickstreamAnalyticsData clickstreamAnalyticsData, Function1 function1, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u) {
            if (str != null) {
                function1.invoke(str);
            }
            if (clickstreamAnalyticsData != null) {
                C80145a.m253206e(C80145a.f331080a, clickstreamAnalyticsData, interfaceC74590v, interfaceC74589u, null, 8, null);
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m105454g(InterfaceC3048a interfaceC3048a, int i14) {
            final InterfaceC74589u interfaceC74589u;
            final Function1<String, Unit> function1;
            final InterfaceC74590v interfaceC74590v;
            Object obj;
            UiLinkAction uiLinkAction;
            UiLinkAction.Resource resource;
            Uri uri;
            HttpURI httpURI;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2060247943, i14, -1, "com.eg.shareduicomponents.rewardsactivity.v2.components.RewardsFDBBottomSheet.<anonymous> (RewardsActivityFlightDelayBenefit.kt:309)");
            }
            List<LoyaltyRewardsFlightDelaySheetFragment.Content> list = this.f134507d;
            if (list != null) {
                Modifier modifier = this.f134508e;
                Function1<String, Unit> function12 = this.f134509f;
                InterfaceC74590v interfaceC74590v2 = this.f134510g;
                InterfaceC74589u interfaceC74589u2 = this.f134511h;
                C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b));
                Modifier modifierM7573h = C2043r1.m7573h(ScrollKt.m6667f(modifier, ScrollKt.m6664c(0, interfaceC3048a, 0, 1), false, null, false, 14, null), 0.0f, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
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
                interfaceC3048a.mo12271u(-2043965840);
                for (LoyaltyRewardsFlightDelaySheetFragment.Content content : list) {
                    EgdsStylizedText egdsStylizedText = content.getLoyaltyRewardsFlightDelaySheetContentFragment().getEgdsStylizedText();
                    interfaceC3048a.mo12271u(-2043963610);
                    if (egdsStylizedText != null) {
                        C35239r0.m105401D(egdsStylizedText, modifier, interfaceC3048a, 0);
                    }
                    interfaceC3048a.mo12262r();
                    LoyaltyRewardsFlightDelaySheetCardFragment loyaltyRewardsFlightDelaySheetCardFragment = content.getLoyaltyRewardsFlightDelaySheetContentFragment().getLoyaltyRewardsFlightDelaySheetCardFragment();
                    interfaceC3048a.mo12271u(-2043950889);
                    if (loyaltyRewardsFlightDelaySheetCardFragment != null) {
                        LoyaltyRewardsFlightDelaySheetCardFragment.Action action = loyaltyRewardsFlightDelaySheetCardFragment.getAction();
                        final String value = (action == null || (uiLinkAction = action.getUiLinkAction()) == null || (resource = uiLinkAction.getResource()) == null || (uri = resource.getUri()) == null || (httpURI = uri.getHttpURI()) == null) ? null : httpURI.getValue();
                        LoyaltyRewardsFlightDelaySheetCardFragment.InteractionAnalytics interactionAnalytics = loyaltyRewardsFlightDelaySheetCardFragment.getInteractionAnalytics();
                        final ClickstreamAnalyticsData clickstreamAnalyticsData = interactionAnalytics != null ? interactionAnalytics.getClickstreamAnalyticsData() : null;
                        interfaceC3048a.mo12271u(1817771368);
                        boolean zMo12268t = interfaceC3048a.mo12268t(value) | interfaceC3048a.mo12268t(function12) | interfaceC3048a.mo12203Q(clickstreamAnalyticsData) | interfaceC3048a.mo12203Q(interfaceC74590v2) | interfaceC3048a.mo12203Q(interfaceC74589u2);
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            interfaceC74589u = interfaceC74589u2;
                            function1 = function12;
                            interfaceC74590v = interfaceC74590v2;
                            obj = new Function0() { // from class: io2.q0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C35239r0.a.m105453h(value, clickstreamAnalyticsData, function1, interfaceC74590v, interfaceC74589u);
                                }
                            };
                            interfaceC3048a.mo12187I(obj);
                        } else {
                            interfaceC74589u = interfaceC74589u2;
                            obj = objMo12199O;
                            function1 = function12;
                            interfaceC74590v = interfaceC74590v2;
                        }
                        interfaceC3048a.mo12262r();
                        C35239r0.m105449x(modifier, loyaltyRewardsFlightDelaySheetCardFragment, (Function0) obj, interfaceC3048a, 0);
                    } else {
                        interfaceC74589u = interfaceC74589u2;
                        function1 = function12;
                        interfaceC74590v = interfaceC74590v2;
                    }
                    interfaceC3048a.mo12262r();
                    function12 = function1;
                    interfaceC74590v2 = interfaceC74590v;
                    interfaceC74589u2 = interfaceC74589u;
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m105454g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RewardsActivityFlightDelayBenefit.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: io2.r0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f134512d;

        /* renamed from: e */
        public final /* synthetic */ LoyaltyRewardsFlightDelaySheetCardFragment f134513e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f134514f;

        public b(Modifier modifier, LoyaltyRewardsFlightDelaySheetCardFragment loyaltyRewardsFlightDelaySheetCardFragment, Function0<Unit> function0) {
            this.f134512d = modifier;
            this.f134513e = loyaltyRewardsFlightDelaySheetCardFragment;
            this.f134514f = function0;
        }

        /* renamed from: a */
        public final void m105455a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-132726612, i14, -1, "com.eg.shareduicomponents.rewardsactivity.v2.components.RewardsFDBBottomSheetCard.<anonymous>.<anonymous> (RewardsActivityFlightDelayBenefit.kt:457)");
            }
            C35239r0.m105451z(this.f134512d, this.f134513e, this.f134514f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m105455a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RewardsActivityFlightDelayBenefit.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: io2.r0$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f134515d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f134516e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f134517f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f134518g;

        /* renamed from: h */
        public final /* synthetic */ C2738f2 f134519h;

        /* JADX WARN: Multi-variable type inference failed */
        public c(String str, Function0<Unit> function0, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Modifier modifier, C2738f2 c2738f2) {
            this.f134515d = str;
            this.f134516e = function0;
            this.f134517f = function2;
            this.f134518g = modifier;
            this.f134519h = c2738f2;
        }

        /* renamed from: a */
        public final void m105456a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(908175009, i14, -1, "com.eg.shareduicomponents.rewardsactivity.v2.components.RewardsFDBBottomSheetWrapper.<anonymous> (RewardsActivityFlightDelayBenefit.kt:488)");
            }
            C87004d.m273024e(new AbstractC7990d.f(this.f134515d, this.f134516e, "Close button", null, null, null, true, this.f134517f, 56, null), C3519q2.m15206a(this.f134518g, "RewardsFDBBottomSheet"), this.f134519h, true, false, false, null, interfaceC3048a, 224256 | AbstractC7990d.f.f41048q | (C2738f2.f14586e << 6), 64);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m105456a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RewardsActivityFlightDelayBenefit.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: io2.r0$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f134520d;

        /* renamed from: e */
        public final /* synthetic */ LoyaltyRewardsFlightDelayBannerFragment f134521e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f134522f;

        public d(Modifier modifier, LoyaltyRewardsFlightDelayBannerFragment loyaltyRewardsFlightDelayBannerFragment, Function0<Unit> function0) {
            this.f134520d = modifier;
            this.f134521e = loyaltyRewardsFlightDelayBannerFragment;
            this.f134522f = function0;
        }

        /* renamed from: a */
        public final void m105457a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2071783625, i14, -1, "com.eg.shareduicomponents.rewardsactivity.v2.components.RewardsFDBCard.<anonymous> (RewardsActivityFlightDelayBenefit.kt:288)");
            }
            C35239r0.m105408K(this.f134520d, this.f134521e, this.f134522f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m105457a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RewardsActivityFlightDelayBenefit.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: io2.r0$e */
    public static final class e implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Boolean, Unit> f134523d;

        /* compiled from: RewardsActivityFlightDelayBenefit.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.rewardsactivity.v2.components.RewardsActivityFlightDelayBenefitKt$isElementVisible$1$1$1", m123675f = "RewardsActivityFlightDelayBenefit.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: io2.r0$e$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f134524d;

            /* renamed from: e */
            public final /* synthetic */ Function1<Boolean, Unit> f134525e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f134526f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super Boolean, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f134525e = function1;
                this.f134526f = interfaceC53449i1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f134525e, this.f134526f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f134524d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.f134525e.invoke(Boxing.m123669a(e.m105460i(this.f134526f)));
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public e(Function1<? super Boolean, Unit> function1) {
            this.f134523d = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final boolean m105460i(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            return interfaceC53449i1.getValue().booleanValue();
        }

        /* renamed from: k */
        private static final void m105461k(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
            interfaceC53449i1.setValue(Boolean.valueOf(z14));
        }

        /* renamed from: m */
        public static final Unit m105462m(InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w layoutCoordinates) {
            Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
            InterfaceC3348w interfaceC3348wMo14055k0 = layoutCoordinates.mo14055k0();
            m105461k(interfaceC53449i1, interfaceC3348wMo14055k0 != null ? C3350x.m14158c(interfaceC3348wMo14055k0).m61941z(C3350x.m14158c(layoutCoordinates)) : false);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final Modifier m105463h(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(1274699405);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1274699405, i14, -1, "com.eg.shareduicomponents.rewardsactivity.v2.components.isElementVisible.<anonymous> (RewardsActivityFlightDelayBenefit.kt:513)");
            }
            interfaceC3048a.mo12271u(-943509214);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            Boolean boolValueOf = Boolean.valueOf(m105460i(interfaceC53449i1));
            interfaceC3048a.mo12271u(-943507127);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f134523d);
            Function1<Boolean, Unit> function1 = this.f134523d;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new a(function1, interfaceC53449i1, null);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(boolValueOf, (Function2) objMo12199O2, interfaceC3048a, 0);
            interfaceC3048a.mo12271u(-943504585);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: io2.s0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35239r0.e.m105462m(interfaceC53449i1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(composed, (Function1) objMo12199O3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM14150a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m105463h(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* renamed from: A */
    public static final Unit m105398A(LoyaltyRewardsFlightDelaySheetCardFragment loyaltyRewardsFlightDelaySheetCardFragment, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, String.valueOf(loyaltyRewardsFlightDelaySheetCardFragment != null ? loyaltyRewardsFlightDelaySheetCardFragment.getAccessibility() : null));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m105399B(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m105400C(Modifier modifier, LoyaltyRewardsFlightDelaySheetCardFragment loyaltyRewardsFlightDelaySheetCardFragment, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105451z(modifier, loyaltyRewardsFlightDelaySheetCardFragment, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m105401D(final EgdsStylizedText egdsStylizedText, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1118416224);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsStylizedText) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1118416224, i15, -1, "com.eg.shareduicomponents.rewardsactivity.v2.components.RewardsFDBBottomSheetContent (RewardsActivityFlightDelayBenefit.kt:358)");
            }
            C18465v0.m46468a(egdsStylizedText.getText(), C62919e0.m195863j(egdsStylizedText, null, 0, 3, null), C3519q2.m15206a(modifier, "RewardsFDBBottomSheetContent"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f208120e << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: io2.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35239r0.m105402E(egdsStylizedText, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m105402E(EgdsStylizedText egdsStylizedText, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105401D(egdsStylizedText, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m105403F(final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23, java.lang.String r24, final androidx.compose.p019ui.Modifier r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io2.C35239r0.m105403F(kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: G */
    public static final Unit m105404G() {
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m105405H(Function2 function2, Function0 function0, String str, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m105403F(function2, function0, str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m105406I(final Modifier modifier, final LoyaltyRewardsFlightDelayBannerFragment loyaltyRewardsFlightDelayBannerFragment, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2004480838);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(loyaltyRewardsFlightDelayBannerFragment) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2004480838, i15, -1, "com.eg.shareduicomponents.rewardsactivity.v2.components.RewardsFDBCard (RewardsActivityFlightDelayBenefit.kt:278)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(true, EnumC68180e.f272738d, C76975c.m241308e(2071783625, true, new d(modifier, loyaltyRewardsFlightDelayBannerFragment, function0), interfaceC3048aMo12172C, 54)), null, null, null, EnumC68178c.f272728e, false, false, 110, null), C3519q2.m15206a(C2043r1.m7573h(modifier, 0.0f, 1, null), "RewardsFDBComponentCard"), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: io2.l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35239r0.m105407J(modifier, loyaltyRewardsFlightDelayBannerFragment, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m105407J(Modifier modifier, LoyaltyRewardsFlightDelayBannerFragment loyaltyRewardsFlightDelayBannerFragment, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105406I(modifier, loyaltyRewardsFlightDelayBannerFragment, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [i2.k, java.lang.Object, java.lang.String] */
    /* renamed from: K */
    public static final void m105408K(Modifier modifier, final LoyaltyRewardsFlightDelayBannerFragment loyaltyRewardsFlightDelayBannerFragment, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        int i16;
        ?? r132;
        final Modifier modifier2;
        EnumC59867a enumC59867aM213507b;
        LoyaltyRewardsFlightDelayBannerFragment.TriggerIcon triggerIcon;
        boolean z14;
        Integer numM195972m;
        EnumC59867a enumC59867aM213507b2;
        LoyaltyRewardsFlightDelayBannerFragment.Icon icon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1923609705);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(loyaltyRewardsFlightDelayBannerFragment) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1923609705, i15, -1, "com.eg.shareduicomponents.rewardsactivity.v2.components.RewardsFDBCardContent (RewardsActivityFlightDelayBenefit.kt:212)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(modifier, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(-1862078529);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(loyaltyRewardsFlightDelayBannerFragment);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: io2.o0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35239r0.m105409L(loyaltyRewardsFlightDelayBannerFragment, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7573h, false, (Function1) objMo12199O, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM8471d = C2258n.m8471d(C1998d1.m7352o(modifierM241498f, c18518c.m48112A5(interfaceC3048aMo12172C, i17), c18518c.m48112A5(interfaceC3048aMo12172C, i17), 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 4, null), false, null, C77024i.m241438h(C77024i.INSTANCE.m241445a()), function0, 3, null);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion.m12806i();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM8471d);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            IconFragment iconFragment = (loyaltyRewardsFlightDelayBannerFragment == null || (icon = loyaltyRewardsFlightDelayBannerFragment.getIcon()) == null) ? null : icon.getIconFragment();
            interfaceC3048aMo12172C.mo12271u(404929144);
            if (m105427b0(interfaceC3048aMo12172C, 0)) {
                String token = iconFragment != null ? iconFragment.getToken() : null;
                interfaceC3048aMo12172C.mo12271u(404930421);
                if (token == null) {
                    numM195972m = null;
                    i16 = 1;
                    z14 = false;
                } else {
                    i16 = 1;
                    z14 = false;
                    numM195972m = C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1);
                }
                interfaceC3048aMo12172C.mo12262r();
                if (numM195972m == null) {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    r132 = z14;
                } else {
                    AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(numM195972m.intValue(), interfaceC3048aMo12172C, 0);
                    uh1 size = iconFragment.getSize();
                    if (size == null || (enumC59867aM213507b2 = C68031g.m213507b(size)) == null) {
                        enumC59867aM213507b2 = EnumC59867a.f237977h;
                    }
                    C18470y.m46501b(abstractC31158cM223049c, enumC59867aM213507b2, C3519q2.m15206a(modifier, "RewardsFDBComponentCardLeadingIcon"), iconFragment.getDescription(), null, interfaceC3048aMo12172C, 0, 16);
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    Unit unit = Unit.f159932a;
                    r132 = z14;
                }
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                i16 = 1;
                r132 = 0;
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM7352o = C1998d1.m7352o(modifier, c18518c.m48128C5(interfaceC3048a2, i17), 0.0f, 0.0f, 0.0f, 14, null);
            interfaceC3048a2.mo12271u(404946780);
            Object objMo12199O2 = interfaceC3048a2.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: io2.p0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35239r0.m105410M((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O2);
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM241498f2 = C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O2, i16, r132);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7421b(), companion.m12808k(), interfaceC3048a2, 6);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM241498f2);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            LoyaltyRewardsFlightDelayBannerFragment.Title title = loyaltyRewardsFlightDelayBannerFragment != null ? loyaltyRewardsFlightDelayBannerFragment.getTitle() : r132;
            interfaceC3048a2.mo12271u(-1072783304);
            if (title != null) {
                C18465v0.m46468a(title.getEgdsStylizedText().getText(), C62919e0.m195863j(title.getEgdsStylizedText(), r132, 0, 3, r132), C3519q2.m15206a(modifier, "RewardsFDBComponentCardTitle"), 0, 0, null, interfaceC3048a2, AbstractC52073a.f208120e << 3, 56);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            LoyaltyRewardsFlightDelayBannerFragment.Subtitle subtitle = loyaltyRewardsFlightDelayBannerFragment != null ? loyaltyRewardsFlightDelayBannerFragment.getSubtitle() : r132;
            interfaceC3048a2.mo12271u(-1072772605);
            if (subtitle != null) {
                C18465v0.m46468a(subtitle.getEgdsStylizedText().getText(), C62919e0.m195863j(subtitle.getEgdsStylizedText(), r132, 0, 3, r132), C3519q2.m15206a(modifier, "RewardsFDBComponentCardSubTitle"), 0, 0, null, interfaceC3048a2, AbstractC52073a.f208120e << 3, 56);
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            modifier2 = modifier;
            C2049t1.m7612a(InterfaceC2035o1.m7538e(c2038p1, modifier2, 1.0f, false, 2, null), interfaceC3048a2, 0);
            IconFragment iconFragment2 = (loyaltyRewardsFlightDelayBannerFragment == null || (triggerIcon = loyaltyRewardsFlightDelayBannerFragment.getTriggerIcon()) == null) ? r132 : triggerIcon.getIconFragment();
            String token2 = iconFragment2 != null ? iconFragment2.getToken() : r132;
            interfaceC3048a2.mo12271u(404975445);
            Integer numM195972m2 = r132;
            if (token2 != null) {
                numM195972m2 = C62963h.m195972m(token2, r132, interfaceC3048a2, 0, i16);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(404976275);
            if (numM195972m2 != null) {
                AbstractC31158c abstractC31158cM223049c2 = C71326e.m223049c(numM195972m2.intValue(), interfaceC3048a2, 0);
                uh1 size2 = iconFragment2.getSize();
                if (size2 == null || (enumC59867aM213507b = C68031g.m213507b(size2)) == null) {
                    enumC59867aM213507b = EnumC59867a.f237977h;
                }
                C18470y.m46501b(abstractC31158cM223049c2, enumC59867aM213507b, C3519q2.m15206a(modifier2, "RewardsFDBComponentCardTriggerIcon"), iconFragment2.getDescription(), null, interfaceC3048a2, 0, 16);
                Unit unit4 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: io2.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35239r0.m105411N(modifier2, loyaltyRewardsFlightDelayBannerFragment, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public static final Unit m105409L(LoyaltyRewardsFlightDelayBannerFragment loyaltyRewardsFlightDelayBannerFragment, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, String.valueOf(loyaltyRewardsFlightDelayBannerFragment != null ? loyaltyRewardsFlightDelayBannerFragment.getAccessibility() : null));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m105410M(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m105411N(Modifier modifier, LoyaltyRewardsFlightDelayBannerFragment loyaltyRewardsFlightDelayBannerFragment, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105408K(modifier, loyaltyRewardsFlightDelayBannerFragment, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final void m105412O(final List<LoyaltyRewardsFlightDelayFragment.Content> list, Function1<? super String, Unit> function1, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Object obj;
        final List<LoyaltyRewardsFlightDelaySheetFragment.Content> list2;
        LoyaltyRewardsFlightDelayBannerFragment loyaltyRewardsFlightDelayBannerFragment;
        InterfaceC74590v interfaceC74590v;
        InterfaceC74589u interfaceC74589u;
        final InterfaceC53449i1 interfaceC53449i1;
        Modifier modifier2;
        InterfaceC3048a interfaceC3048a2;
        UILinkActionFragment uILinkActionFragment;
        UILinkActionFragment.Resource resource;
        LoyaltyRewardsFlightDelaySheetFragment.Toolbar toolbar;
        LoyaltyRewardsFlightDelayToolbarFragment loyaltyRewardsFlightDelayToolbarFragment;
        LoyaltyRewardsFlightDelaySheetFragment.ImpressionAnalytics impressionAnalytics;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048a3;
        final Function1<? super String, Unit> function12 = function1;
        Modifier modifier4 = modifier;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1507175532);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier4) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier4;
            interfaceC3048a3 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1507175532, i16, -1, "com.eg.shareduicomponents.rewardsactivity.v2.components.RewardsFDBContents (RewardsActivityFlightDelayBenefit.kt:142)");
            }
            interfaceC3048aMo12172C.mo12271u(353197789);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            String str = null;
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final InterfaceC74589u interfaceC74589u2 = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    LoyaltyRewardsFlightDelayContentFragment loyaltyRewardsFlightDelayContentFragment = ((LoyaltyRewardsFlightDelayFragment.Content) it.next()).getLoyaltyRewardsFlightDelayContentFragment();
                    LoyaltyRewardsFlightDelayHeadingFragment loyaltyRewardsFlightDelayHeadingFragment = loyaltyRewardsFlightDelayContentFragment.getLoyaltyRewardsFlightDelayHeadingFragment();
                    String heading = loyaltyRewardsFlightDelayHeadingFragment != null ? loyaltyRewardsFlightDelayHeadingFragment.getHeading() : str;
                    interfaceC3048aMo12172C.mo12271u(353208327);
                    if (heading != null) {
                        m105418U(heading, modifier4, interfaceC3048aMo12172C, (i16 >> 3) & 112);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    LoyaltyRewardsFlightDelayBannerFragment loyaltyRewardsFlightDelayBannerFragment2 = loyaltyRewardsFlightDelayContentFragment.getLoyaltyRewardsFlightDelayBannerFragment();
                    interfaceC3048aMo12172C.mo12271u(353214917);
                    if (loyaltyRewardsFlightDelayBannerFragment2 == null) {
                        interfaceC74590v = tracking;
                        interfaceC74589u = interfaceC74589u2;
                        modifier2 = modifier4;
                        interfaceC53449i1 = interfaceC53449i12;
                        interfaceC3048a2 = interfaceC3048aMo12172C;
                    } else {
                        LoyaltyRewardsFlightDelayBannerFragment.Action action = loyaltyRewardsFlightDelayBannerFragment2.getAction();
                        LoyaltyRewardsFlightDelayBannerActionFragment loyaltyRewardsFlightDelayBannerActionFragment = action != null ? action.getLoyaltyRewardsFlightDelayBannerActionFragment() : str;
                        LoyaltyRewardsFlightDelayBannerFragment.InteractionAnalytics interactionAnalytics = loyaltyRewardsFlightDelayBannerFragment2.getInteractionAnalytics();
                        ClickstreamAnalyticsData clickstreamAnalyticsData = interactionAnalytics != null ? interactionAnalytics.getClickstreamAnalyticsData() : str;
                        LoyaltyRewardsFlightDelaySheetFragment loyaltyRewardsFlightDelaySheetFragment = loyaltyRewardsFlightDelayBannerActionFragment != null ? loyaltyRewardsFlightDelayBannerActionFragment.getLoyaltyRewardsFlightDelaySheetFragment() : str;
                        ClickstreamAnalyticsData clickstreamAnalyticsData2 = (loyaltyRewardsFlightDelaySheetFragment == null || (impressionAnalytics = loyaltyRewardsFlightDelaySheetFragment.getImpressionAnalytics()) == null) ? str : impressionAnalytics.getClickstreamAnalyticsData();
                        String strValueOf = String.valueOf((loyaltyRewardsFlightDelaySheetFragment == null || (toolbar = loyaltyRewardsFlightDelaySheetFragment.getToolbar()) == null || (loyaltyRewardsFlightDelayToolbarFragment = toolbar.getLoyaltyRewardsFlightDelayToolbarFragment()) == null) ? str : loyaltyRewardsFlightDelayToolbarFragment.getTitle());
                        List<LoyaltyRewardsFlightDelaySheetFragment.Content> listM180163a = loyaltyRewardsFlightDelaySheetFragment != null ? loyaltyRewardsFlightDelaySheetFragment.m180163a() : str;
                        String value = (loyaltyRewardsFlightDelayBannerActionFragment == null || (uILinkActionFragment = loyaltyRewardsFlightDelayBannerActionFragment.getUILinkActionFragment()) == null || (resource = uILinkActionFragment.getResource()) == null) ? str : resource.getValue();
                        interfaceC3048aMo12172C.mo12271u(-1002260368);
                        boolean zMo12203Q = ((i16 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(listM180163a) | interfaceC3048aMo12172C.mo12203Q(clickstreamAnalyticsData2) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(interfaceC74589u2) | interfaceC3048aMo12172C.mo12203Q(clickstreamAnalyticsData) | interfaceC3048aMo12172C.mo12268t(value);
                        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            List<LoyaltyRewardsFlightDelaySheetFragment.Content> list3 = listM180163a;
                            final String str2 = value;
                            list2 = list3;
                            final Function1<? super String, Unit> function13 = function12;
                            final ClickstreamAnalyticsData clickstreamAnalyticsData3 = clickstreamAnalyticsData;
                            final ClickstreamAnalyticsData clickstreamAnalyticsData4 = clickstreamAnalyticsData2;
                            loyaltyRewardsFlightDelayBannerFragment = loyaltyRewardsFlightDelayBannerFragment2;
                            obj = new Function0() { // from class: io2.i0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C35239r0.m105413P(list2, clickstreamAnalyticsData4, clickstreamAnalyticsData3, str2, interfaceC53449i12, tracking, interfaceC74589u2, function13);
                                }
                            };
                            interfaceC74590v = tracking;
                            interfaceC74589u = interfaceC74589u2;
                            interfaceC53449i1 = interfaceC53449i12;
                            interfaceC3048aMo12172C.mo12187I(obj);
                        } else {
                            list2 = listM180163a;
                            interfaceC74590v = tracking;
                            obj = objMo12199O2;
                            loyaltyRewardsFlightDelayBannerFragment = loyaltyRewardsFlightDelayBannerFragment2;
                            interfaceC74589u = interfaceC74589u2;
                            interfaceC53449i1 = interfaceC53449i12;
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        int i17 = (i16 >> 6) & 14;
                        m105406I(modifier4, loyaltyRewardsFlightDelayBannerFragment, (Function0) obj, interfaceC3048aMo12172C, i17);
                        interfaceC3048aMo12172C.mo12271u(115702067);
                        if (m105416S(interfaceC53449i1)) {
                            interfaceC3048aMo12172C.mo12271u(-1002220238);
                            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                            if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O3 = new Function0() { // from class: io2.j0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return C35239r0.m105414Q(interfaceC53449i1);
                                    }
                                };
                                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                            }
                            interfaceC3048aMo12172C.mo12262r();
                            function12 = function1;
                            modifier2 = modifier4;
                            interfaceC3048a2 = interfaceC3048aMo12172C;
                            m105447v(modifier2, strValueOf, list2, function12, (Function0) objMo12199O3, interfaceC3048a2, i17 | 24576 | ((i16 << 6) & 7168));
                        } else {
                            function12 = function1;
                            modifier2 = modifier4;
                            interfaceC3048a2 = interfaceC3048aMo12172C;
                        }
                        interfaceC3048a2.mo12262r();
                    }
                    interfaceC3048a2.mo12262r();
                    modifier4 = modifier2;
                    interfaceC3048aMo12172C = interfaceC3048a2;
                    interfaceC53449i12 = interfaceC53449i1;
                    tracking = interfaceC74590v;
                    interfaceC74589u2 = interfaceC74589u;
                    str = null;
                }
            }
            modifier3 = modifier4;
            interfaceC3048a3 = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a3.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: io2.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C35239r0.m105415R(list, function12, modifier3, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: P */
    public static final Unit m105413P(List list, ClickstreamAnalyticsData clickstreamAnalyticsData, ClickstreamAnalyticsData clickstreamAnalyticsData2, String str, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, Function1 function1) {
        if (list != null) {
            m105417T(interfaceC53449i1, true);
            if (clickstreamAnalyticsData != null) {
                C80145a.m253206e(C80145a.f331080a, clickstreamAnalyticsData, interfaceC74590v, interfaceC74589u, null, 8, null);
            }
        } else {
            if (clickstreamAnalyticsData2 != null) {
                C80145a.m253206e(C80145a.f331080a, clickstreamAnalyticsData2, interfaceC74590v, interfaceC74589u, null, 8, null);
            }
            if (str != null) {
                function1.invoke(str);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m105414Q(InterfaceC53449i1 interfaceC53449i1) {
        m105417T(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m105415R(List list, Function1 function1, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105412O(list, function1, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final boolean m105416S(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: T */
    public static final void m105417T(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: U */
    public static final void m105418U(final String str, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1240397720);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1240397720, i15, -1, "com.eg.shareduicomponents.rewardsactivity.v2.components.RewardsFDBTitle (RewardsActivityFlightDelayBenefit.kt:127)");
            }
            C62931l.m195906b(C3519q2.m15206a(modifier, "RewardsFDBComponentTitle"), new EgdsHeading(str, um0.f202304k), null, null, 0, interfaceC3048aMo12172C, 0, 28);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: io2.n0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35239r0.m105419V(str, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: V */
    public static final Unit m105419V(String str, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105418U(str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Modifier m105425a0(Modifier modifier, Function1<? super Boolean, Unit> function1) {
        return C3093f.m12880c(modifier, null, new e(function1), 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /* renamed from: b0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean m105427b0(androidx.compose.runtime.InterfaceC3048a r3, int r4) {
        /*
            r0 = 2049479023(0x7a28916f, float:2.188139E35)
            r3.mo12271u(r0)
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto L12
            r1 = -1
            java.lang.String r2 = "com.eg.shareduicomponents.rewardsactivity.v2.components.shouldShowIcon (RewardsActivityFlightDelayBenefit.kt:507)"
            androidx.compose.runtime.C3049b.m12472S(r0, r4, r1, r2)
        L12:
            n0.u1 r4 = androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt.m14819f()
            java.lang.Object r4 = r3.mo12231e(r4)
            android.content.res.Configuration r4 = (android.content.res.Configuration) r4
            float r4 = r4.fontScale
            r0 = 1071225242(0x3fd9999a, float:1.7)
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 < 0) goto L2e
            r4 = 0
            ko2.d r0 = ko2.C41024e.m122892a(r3, r4)
            ko2.d r1 = ko2.EnumC41023d.f159815d
            if (r0 == r1) goto L2f
        L2e:
            r4 = 1
        L2f:
            boolean r0 = androidx.compose.runtime.C3049b.m12463J()
            if (r0 == 0) goto L38
            androidx.compose.runtime.C3049b.m12471R()
        L38:
            r3.mo12262r()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io2.C35239r0.m105427b0(androidx.compose.runtime.a, int):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0116  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m105444s(androidx.compose.p019ui.Modifier r18, @org.jetbrains.annotations.NotNull uz2.AbstractC76863d<p433mj.LoyaltyRewardsFlightDelayQuery.Data> r19, iz2.InterfaceC35841c r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r21, final boolean r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 682
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io2.C35239r0.m105444s(androidx.compose.ui.Modifier, uz2.d, iz2.c, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m105445t(boolean z14, ClickstreamAnalyticsData clickstreamAnalyticsData, Function0 function0, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, boolean z15) {
        if (!z14) {
            if (clickstreamAnalyticsData != null) {
                C80145a.m253206e(C80145a.f331080a, clickstreamAnalyticsData, interfaceC74590v, interfaceC74589u, null, 8, null);
            }
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m105446u(Modifier modifier, AbstractC76863d abstractC76863d, InterfaceC35841c interfaceC35841c, Function1 function1, boolean z14, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m105444s(modifier, abstractC76863d, interfaceC35841c, function1, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m105447v(final Modifier modifier, final String str, final List<LoyaltyRewardsFlightDelaySheetFragment.Content> list, final Function1<? super String, Unit> function1, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1215682093);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1215682093, i15, -1, "com.eg.shareduicomponents.rewardsactivity.v2.components.RewardsFDBBottomSheet (RewardsActivityFlightDelayBenefit.kt:301)");
            }
            m105403F(C76975c.m241308e(-2060247943, true, new a(list, modifier, function1, ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking(), (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T())), interfaceC3048aMo12172C, 54), function0, str, modifier, interfaceC3048aMo12172C, ((i15 >> 9) & 112) | 6 | ((i15 << 3) & 896) | ((i15 << 9) & 7168), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: io2.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35239r0.m105448w(modifier, str, list, function1, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m105448w(Modifier modifier, String str, List list, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105447v(modifier, str, list, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m105449x(final Modifier modifier, final LoyaltyRewardsFlightDelaySheetCardFragment loyaltyRewardsFlightDelaySheetCardFragment, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1584371219);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(loyaltyRewardsFlightDelaySheetCardFragment) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1584371219, i15, -1, "com.eg.shareduicomponents.rewardsactivity.v2.components.RewardsFDBBottomSheetCard (RewardsActivityFlightDelayBenefit.kt:441)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "RewardsFDBBottomSheetCardContainer");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-132726612, true, new b(modifier, loyaltyRewardsFlightDelaySheetCardFragment, function0), interfaceC3048aMo12172C, 54), 2, null), null, null, null, EnumC68178c.f272728e, false, false, 110, null), C3519q2.m15206a(C2043r1.m7573h(modifier, 0.0f, 1, null), "RewardsFDBBottomSheetCard"), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: io2.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35239r0.m105450y(modifier, loyaltyRewardsFlightDelaySheetCardFragment, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m105450y(Modifier modifier, LoyaltyRewardsFlightDelaySheetCardFragment loyaltyRewardsFlightDelaySheetCardFragment, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105449x(modifier, loyaltyRewardsFlightDelaySheetCardFragment, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [i2.k, java.lang.Object, java.lang.String] */
    /* renamed from: z */
    public static final void m105451z(Modifier modifier, final LoyaltyRewardsFlightDelaySheetCardFragment loyaltyRewardsFlightDelaySheetCardFragment, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        int i16;
        ?? r132;
        final Modifier modifier2;
        EnumC59867a enumC59867aM213507b;
        LoyaltyRewardsFlightDelaySheetCardFragment.TriggerIcon triggerIcon;
        boolean z14;
        Integer numM195972m;
        EnumC59867a enumC59867aM213507b2;
        LoyaltyRewardsFlightDelaySheetCardFragment.Icon icon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1359268346);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(loyaltyRewardsFlightDelaySheetCardFragment) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1359268346, i15, -1, "com.eg.shareduicomponents.rewardsactivity.v2.components.RewardsFDBBottomSheetCardContent (RewardsActivityFlightDelayBenefit.kt:374)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(modifier, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(modifierM7573h, c18518c.m48128C5(interfaceC3048aMo12172C, i17));
            interfaceC3048aMo12172C.mo12271u(425693261);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(loyaltyRewardsFlightDelaySheetCardFragment);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: io2.e0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35239r0.m105398A(loyaltyRewardsFlightDelaySheetCardFragment, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(C77028m.m241498f(modifierM7348k, false, (Function1) objMo12199O, 1, null), false, null, C77024i.m241438h(C77024i.INSTANCE.m241445a()), function0, 3, null);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion.m12806i();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM8471d);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            IconFragment iconFragment = (loyaltyRewardsFlightDelaySheetCardFragment == null || (icon = loyaltyRewardsFlightDelaySheetCardFragment.getIcon()) == null) ? null : icon.getIconFragment();
            interfaceC3048aMo12172C.mo12271u(331145430);
            if (m105427b0(interfaceC3048aMo12172C, 0)) {
                String token = iconFragment != null ? iconFragment.getToken() : null;
                interfaceC3048aMo12172C.mo12271u(331146659);
                if (token == null) {
                    numM195972m = null;
                    i16 = 1;
                    z14 = false;
                } else {
                    i16 = 1;
                    z14 = false;
                    numM195972m = C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1);
                }
                interfaceC3048aMo12172C.mo12262r();
                if (numM195972m == null) {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    r132 = z14;
                } else {
                    AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(numM195972m.intValue(), interfaceC3048aMo12172C, 0);
                    uh1 size = iconFragment.getSize();
                    if (size == null || (enumC59867aM213507b2 = C68031g.m213507b(size)) == null) {
                        enumC59867aM213507b2 = EnumC59867a.f237977h;
                    }
                    C18470y.m46501b(abstractC31158cM223049c, enumC59867aM213507b2, C3519q2.m15206a(modifier, "RewardsFDBBottomSheetCardLeadingIcon"), iconFragment.getDescription(), null, interfaceC3048aMo12172C, 0, 16);
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    Unit unit = Unit.f159932a;
                    r132 = z14;
                }
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                i16 = 1;
                r132 = 0;
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM7352o = C1998d1.m7352o(modifier, c18518c.m48128C5(interfaceC3048a2, i17), 0.0f, 0.0f, 0.0f, 14, null);
            interfaceC3048a2.mo12271u(331164554);
            Object objMo12199O2 = interfaceC3048a2.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: io2.f0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35239r0.m105399B((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O2);
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O2, i16, r132);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7421b(), companion.m12808k(), interfaceC3048a2, 6);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM241498f);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            LoyaltyRewardsFlightDelaySheetCardFragment.Title title = loyaltyRewardsFlightDelaySheetCardFragment != null ? loyaltyRewardsFlightDelaySheetCardFragment.getTitle() : r132;
            interfaceC3048a2.mo12271u(-1873418391);
            if (title != null) {
                C18465v0.m46468a(title.getEgdsStylizedText().getText(), C62919e0.m195863j(title.getEgdsStylizedText(), r132, 0, 3, r132), C3519q2.m15206a(modifier, "RewardsFDBBottomSheetCardTitle"), 0, 0, null, interfaceC3048a2, AbstractC52073a.f208120e << 3, 56);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            LoyaltyRewardsFlightDelaySheetCardFragment.Subtitle subtitle = loyaltyRewardsFlightDelaySheetCardFragment != null ? loyaltyRewardsFlightDelaySheetCardFragment.getSubtitle() : r132;
            interfaceC3048a2.mo12271u(-1873407028);
            if (subtitle != null) {
                C18465v0.m46468a(subtitle.getEgdsStylizedText().getText(), C62919e0.m195863j(subtitle.getEgdsStylizedText(), r132, 0, 3, r132), C3519q2.m15206a(modifier, "RewardsFDBBottomSheetCardSubtitle"), 0, 0, null, interfaceC3048a2, AbstractC52073a.f208120e << 3, 56);
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            modifier2 = modifier;
            C2049t1.m7612a(InterfaceC2035o1.m7538e(c2038p1, modifier2, 1.0f, false, 2, null), interfaceC3048a2, 0);
            IconFragment iconFragment2 = (loyaltyRewardsFlightDelaySheetCardFragment == null || (triggerIcon = loyaltyRewardsFlightDelaySheetCardFragment.getTriggerIcon()) == null) ? r132 : triggerIcon.getIconFragment();
            String token2 = iconFragment2 != null ? iconFragment2.getToken() : r132;
            interfaceC3048a2.mo12271u(331194723);
            Integer numM195972m2 = r132;
            if (token2 != null) {
                numM195972m2 = C62963h.m195972m(token2, r132, interfaceC3048a2, 0, i16);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(331196000);
            if (numM195972m2 != null) {
                AbstractC31158c abstractC31158cM223049c2 = C71326e.m223049c(numM195972m2.intValue(), interfaceC3048a2, 0);
                uh1 size2 = iconFragment2.getSize();
                if (size2 == null || (enumC59867aM213507b = C68031g.m213507b(size2)) == null) {
                    enumC59867aM213507b = EnumC59867a.f237977h;
                }
                C18470y.m46501b(abstractC31158cM223049c2, enumC59867aM213507b, C3519q2.m15206a(modifier2, "RewardsFDBBottomSheetCardTriggerIcon"), iconFragment2.getDescription(), null, interfaceC3048a2, 0, 16);
                Unit unit4 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: io2.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35239r0.m105400C(modifier2, loyaltyRewardsFlightDelaySheetCardFragment, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
