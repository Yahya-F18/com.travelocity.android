package st2;

import android.content.Context;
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
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.C3351x0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import du2.C23265o;
import du3.C23268a;
import gx2.C31010e;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import k50.TripsUIClickstreamAnalytics;
import ke.ClientSideAnalytics;
import ke.Illustration;
import ke.UisPrimeClientSideAnalytics;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C20520z;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.ChatbotIntentValueInput;
import md0.uh1;
import md0.uq4;
import md0.vr0;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import ot2.C58350p;
import p396l2.C42769r;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p773yd.TripsContextualMessagingCard;
import pc3.EnumC59867a;
import pc3.EnumC59869c;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qr1.C62959d;
import qr1.C62963h;
import re.IconFragment;
import rz2.C66903q;
import s72.C68042r;
import st2.C69680f0;
import t50.TripsMessagingCard;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vq1.C78226i;
import wt2.C80871f;
import wt2.InterfaceC80867b;
import wt2.InterfaceC80868c;
import wv2.C80982o;
import wv2.C80987t;
import wv2.TripsUIThirdPartyConsentSheetData;
import x60.TripsUILinkAction;
import xv3.InterfaceC84103o0;
import y40.TripsBabyQuipConsentSheetAction;
import y40.TripsUILinkActionWithUisPrimeAnalytics;
import y40.TripsUITextLinkAction;
import y40.TripsUITextNavigationAction;
import y40.TripsVAInitAction;
import yx2.C86343j;

/* compiled from: TripsMessagingCard.kt */
@Metadata(m122959d1 = {"\u0000®\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001ao\u0010\u0012\u001a\u00020\u00102\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001aC\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001b\u001a\u00020\u001aH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a%\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u001f*\b\u0012\u0004\u0012\u00020\u001e0\tH\u0000¢\u0006\u0004\b \u0010!\u001a'\u0010\"\u001a\u00020\u00102\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\"\u0010#\u001a\u0017\u0010$\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b$\u0010%\u001a'\u0010+\u001a\u0004\u0018\u00010*2\b\u0010'\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(H\u0000¢\u0006\u0004\b+\u0010,\u001ad\u00103\u001a\u00020\u00102\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2'\u00102\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00100.¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0003¢\u0006\u0004\b3\u00104\u001aJ\u00107\u001a\u00020\u00102\b\u00106\u001a\u0004\u0018\u0001052'\u00102\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00100.¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b7\u00108\u001a%\u0010<\u001a\n\u0012\u0004\u0012\u00020;\u0018\u00010\t2\u000e\u0010:\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\t¢\u0006\u0004\b<\u0010=\u001a5\u0010@\u001a\u00020\u00102\b\u0010?\u001a\u0004\u0018\u00010>2\u0006\u0010\u001b\u001a\u00020\u001a2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0007¢\u0006\u0004\b@\u0010A\u001a\u0017\u0010D\u001a\u00020\u00102\u0006\u0010C\u001a\u00020BH\u0007¢\u0006\u0004\bD\u0010E\u001a\u0017\u0010H\u001a\u00020\u00102\u0006\u0010G\u001a\u00020FH\u0007¢\u0006\u0004\bH\u0010I¨\u0006L²\u0006\u000e\u0010\u0019\u001a\u00020\u00188\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0017\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0015\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010J\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010K\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010K\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "heading", GrowthMobileProviderImpl.MESSAGE, "Lt50/b0$b;", "graphic", "Lt50/b0$a;", "analytics", "Lt50/b0$c;", "impressionAnalytics", "", "Lyd/i$a;", "actions", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lwt2/c;", "", "navAction", "l0", "(Ljava/lang/String;Ljava/lang/String;Lt50/b0$b;Lt50/b0$a;Lt50/b0$c;Ljava/util/List;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "isVisible", "", "widthOfTheCardComposed", "", "widthOfTheCardInScreen", "Ltz2/v;", "tracking", "z", "(ZIFLt50/b0$a;Lt50/b0$c;Ltz2/v;Landroidx/compose/runtime/a;I)V", "Lke/m4$a;", "", "D0", "(Ljava/util/List;)Ljava/util/Map;", "e0", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "i0", "(Lt50/b0$b;Landroidx/compose/runtime/a;I)V", "Lre/kx;", "iconFragment", "Lmd0/uh1;", "sizeOverride", "Lqr1/d;", "B0", "(Lre/kx;Lmd0/uh1;)Lqr1/d;", "contextualCardAction", "Lkotlin/Function0;", "Lkotlin/ParameterName;", "name", "dismiss", "chatBotLauncher", "E", "(Ljava/util/List;Lkotlin/jvm/functions/Function3;Ltz2/v;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ly40/k0;", "tripsVAInitAction", "L", "(Ly40/k0;Lkotlin/jvm/functions/Function3;Ltz2/v;Landroidx/compose/runtime/a;I)V", "Ly40/k0$e;", "intentArguments", "Lmd0/oz;", "A0", "(Ljava/util/List;)Ljava/util/List;", "Ly40/d0;", "tripsUITextLinkAction", "Q", "(Ly40/d0;Ltz2/v;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ly40/c;", "tripsBabyQuipConsentSheetAction", "G", "(Ly40/c;Landroidx/compose/runtime/a;I)V", "Ly40/h0;", "tripsUITextNavigationAction", "X", "(Ly40/h0;Landroidx/compose/runtime/a;I)V", "isVisibleState", "showWebView", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: st2.f0 */
/* loaded from: classes2.dex */
public final class C69680f0 {

    /* compiled from: TripsMessagingCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.common.container.TripsMessagingCardKt$CheckCardIsVisibleAndTriggerAnalytics$2$1", m123675f = "TripsMessagingCard.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: st2.f0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f279232d;

        /* renamed from: e */
        public final /* synthetic */ int f279233e;

        /* renamed from: f */
        public final /* synthetic */ float f279234f;

        /* renamed from: g */
        public final /* synthetic */ TripsMessagingCard.ImpressionAnalytics f279235g;

        /* renamed from: h */
        public final /* synthetic */ TripsMessagingCard.Analytics f279236h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f279237i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC74590v f279238j;

        /* renamed from: k */
        public final /* synthetic */ boolean f279239k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14, float f14, TripsMessagingCard.ImpressionAnalytics impressionAnalytics, TripsMessagingCard.Analytics analytics, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC74590v interfaceC74590v, boolean z14, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f279233e = i14;
            this.f279234f = f14;
            this.f279235g = impressionAnalytics;
            this.f279236h = analytics;
            this.f279237i = interfaceC53449i1;
            this.f279238j = interfaceC74590v;
            this.f279239k = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f279233e, this.f279234f, this.f279235g, this.f279236h, this.f279237i, this.f279238j, this.f279239k, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics;
            TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;
            C23268a.m68194g();
            if (this.f279232d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            int i14 = this.f279233e;
            if (i14 > 0 && i14 == this.f279234f && C69680f0.m217560A(this.f279237i)) {
                TripsMessagingCard.ImpressionAnalytics impressionAnalytics = this.f279235g;
                if (impressionAnalytics == null || (tripsUIClickstreamAnalytics = impressionAnalytics.getTripsUIClickstreamAnalytics()) == null) {
                    TripsMessagingCard.Analytics analytics = this.f279236h;
                    if (analytics != null && (uisPrimeClientSideAnalytics = analytics.getUisPrimeClientSideAnalytics()) != null) {
                        this.f279238j.trackEvent(uisPrimeClientSideAnalytics.getReferrerId(), uisPrimeClientSideAnalytics.getLinkName(), vr0.f205001h.getRawValue(), C69680f0.m217567D0(uisPrimeClientSideAnalytics.m120756c()));
                    }
                } else {
                    this.f279238j.track(C23265o.m68182b(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent(), Boxing.m123669a(this.f279239k)), tripsUIClickstreamAnalytics.getPayload());
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsMessagingCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: st2.f0$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUIThirdPartyConsentSheetData f279240d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f279241e;

        public c(TripsUIThirdPartyConsentSheetData c80986s, Function0<Unit> function0) {
            this.f279240d = c80986s;
            this.f279241e = function0;
        }

        /* renamed from: a */
        public final void m217642a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-992056707, i14, -1, "com.eg.shareduicomponents.trips.common.container.ManageBabyQuipConsentSheetAction.<anonymous> (TripsMessagingCard.kt:466)");
            }
            C80982o.m256149A(null, this.f279240d, this.f279241e, null, interfaceC3048a, 0, 9);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m217642a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripsMessagingCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: st2.f0$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<Function0<Unit>, InterfaceC3048a, Integer, Unit> f279242d;

        /* renamed from: e */
        public final /* synthetic */ C20520z f279243e;

        /* JADX WARN: Multi-variable type inference failed */
        public d(Function3<? super Function0<Unit>, ? super InterfaceC3048a, ? super Integer, Unit> function3, C20520z c20520z) {
            this.f279242d = function3;
            this.f279243e = c20520z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m217644h(C20520z c20520z) {
            c20520z.m59847g();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m217645g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1354843534, i14, -1, "com.eg.shareduicomponents.trips.common.container.ManageTripsVAInitAction.<anonymous>.<anonymous>.<anonymous> (TripsMessagingCard.kt:343)");
            }
            Function3<Function0<Unit>, InterfaceC3048a, Integer, Unit> function3 = this.f279242d;
            interfaceC3048a.mo12271u(-2119367394);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f279243e);
            final C20520z c20520z = this.f279243e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: st2.g0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C69680f0.d.m217644h(c20520z);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            function3.invoke((Function0) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m217645g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripsMessagingCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: st2.f0$e */
    public static final class e implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Integer> f279244d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Float> f279245e;

        /* renamed from: f */
        public final /* synthetic */ TripsMessagingCard.Graphic f279246f;

        /* renamed from: g */
        public final /* synthetic */ TripsMessagingCard.Analytics f279247g;

        /* renamed from: h */
        public final /* synthetic */ TripsMessagingCard.ImpressionAnalytics f279248h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74590v f279249i;

        /* renamed from: j */
        public final /* synthetic */ String f279250j;

        /* renamed from: k */
        public final /* synthetic */ String f279251k;

        /* renamed from: l */
        public final /* synthetic */ List<TripsContextualMessagingCard.Action> f279252l;

        /* renamed from: m */
        public final /* synthetic */ Function3<Function0<Unit>, InterfaceC3048a, Integer, Unit> f279253m;

        /* renamed from: n */
        public final /* synthetic */ Function1<InterfaceC80868c, Unit> f279254n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f279255o;

        /* JADX WARN: Multi-variable type inference failed */
        public e(InterfaceC53449i1<Integer> interfaceC53449i1, InterfaceC53449i1<Float> interfaceC53449i12, TripsMessagingCard.Graphic graphic, TripsMessagingCard.Analytics analytics, TripsMessagingCard.ImpressionAnalytics impressionAnalytics, InterfaceC74590v interfaceC74590v, String str, String str2, List<TripsContextualMessagingCard.Action> list, Function3<? super Function0<Unit>, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function1<? super InterfaceC80868c, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i13) {
            this.f279244d = interfaceC53449i1;
            this.f279245e = interfaceC53449i12;
            this.f279246f = graphic;
            this.f279247g = analytics;
            this.f279248h = impressionAnalytics;
            this.f279249i = interfaceC74590v;
            this.f279250j = str;
            this.f279251k = str2;
            this.f279252l = list;
            this.f279253m = function3;
            this.f279254n = function1;
            this.f279255o = interfaceC53449i13;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public static final Unit m217649k(InterfaceC53449i1 interfaceC53449i1, C42769r c42769r) {
            C69680f0.m217621p0(interfaceC53449i1, C42769r.m134846g(c42769r.getPackedValue()));
            return Unit.f159932a;
        }

        /* renamed from: m */
        public static final Unit m217650m(InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w coordinates) {
            Intrinsics.checkNotNullParameter(coordinates, "coordinates");
            C69680f0.m217617n0(interfaceC53449i1, C3350x.m14158c(coordinates).m61937v());
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m217651n(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241640h0(semantics, true);
            return Unit.f159932a;
        }

        /* renamed from: i */
        public final void m217652i(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(it) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1881804469, i15, -1, "com.eg.shareduicomponents.trips.common.container.TripsMessagingCard.<anonymous> (TripsMessagingCard.kt:119)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7347j = C1998d1.m7347j(companion, it);
            interfaceC3048a.mo12271u(-1004285340);
            final InterfaceC53449i1<Integer> interfaceC53449i1 = this.f279244d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new Function1() { // from class: st2.h0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C69680f0.e.m217649k(interfaceC53449i1, (C42769r) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14163a = C3351x0.m14163a(modifierM7347j, (Function1) objMo12199O);
            interfaceC3048a.mo12271u(-1004282521);
            final InterfaceC53449i1<Float> interfaceC53449i12 = this.f279245e;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new Function1() { // from class: st2.i0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C69680f0.e.m217650m(interfaceC53449i12, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierM14163a, (Function1) objMo12199O2);
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion3.m12806i();
            TripsMessagingCard.Graphic graphic = this.f279246f;
            TripsMessagingCard.Analytics analytics = this.f279247g;
            TripsMessagingCard.ImpressionAnalytics impressionAnalytics = this.f279248h;
            InterfaceC74590v interfaceC74590v = this.f279249i;
            String str = this.f279250j;
            String str2 = this.f279251k;
            List<TripsContextualMessagingCard.Action> list = this.f279252l;
            Function3<Function0<Unit>, InterfaceC3048a, Integer, Unit> function3 = this.f279253m;
            Function1<InterfaceC80868c, Unit> function1 = this.f279254n;
            InterfaceC53449i1<Boolean> interfaceC53449i13 = this.f279255o;
            InterfaceC53449i1<Integer> interfaceC53449i14 = this.f279244d;
            InterfaceC53449i1<Float> interfaceC53449i15 = this.f279245e;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM14150a);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C69680f0.m217607i0(graphic, interfaceC3048a, 0);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48120B5(interfaceC3048a, i16), 0.0f, c18518c.m48144E5(interfaceC3048a, i16), 0.0f, 10, null);
            interfaceC3048a.mo12271u(-1433007162);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new Function1() { // from class: st2.j0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C69680f0.e.m217651n((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM7352o, true, (Function1) objMo12199O3);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion3.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM241497e);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C69680f0.m217599e0(str, str2, interfaceC3048a, 0, 0);
            C69680f0.m217568E(list, function3, interfaceC74590v, function1, interfaceC3048a, 48);
            interfaceC3048a.mo12244l();
            C69680f0.m217640z(C69680f0.m217623q0(interfaceC53449i13), C69680f0.m217619o0(interfaceC53449i14), C69680f0.m217615m0(interfaceC53449i15), analytics, impressionAnalytics, interfaceC74590v, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m217652i(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripsMessagingCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: st2.f0$f */
    public static final class f implements Function3<Function0<? extends Unit>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f279256d;

        /* renamed from: e */
        public final /* synthetic */ List<TripsVAInitAction.IntentArgument> f279257e;

        public f(String str, List<TripsVAInitAction.IntentArgument> list) {
            this.f279256d = str;
            this.f279257e = list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m217654h() {
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m217655g(Function0<Unit> dismiss, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(dismiss, "dismiss");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12203Q(dismiss) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1761721790, i15, -1, "com.eg.shareduicomponents.trips.common.container.TripsMessagingCard.<anonymous> (TripsMessagingCard.kt:100)");
            }
            int i16 = i15;
            String str = this.f279256d;
            if (str != null) {
                AbstractC46506w0.Present present = new AbstractC46506w0.Present(C69680f0.m217561A0(this.f279257e));
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Trips Contextual ChatBotMessaging");
                interfaceC3048a.mo12271u(-1433038698);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: st2.k0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C69680f0.f.m217654h();
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C86343j.m271003b(null, str, present, null, null, null, false, null, null, null, C78226i.m245677h(modifierM15206a, "Trip item Contextual Card", false, false, (Function0) objMo12199O, 6, null), dismiss, interfaceC3048a, 0, (i16 << 3) & 112, 1017);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function0, InterfaceC3048a interfaceC3048a, Integer num) {
            m217655g(function0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final boolean m217560A(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: A0 */
    public static final List<ChatbotIntentValueInput> m217561A0(List<TripsVAInitAction.IntentArgument> list) {
        if (list == null) {
            return null;
        }
        List<TripsVAInitAction.IntentArgument> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (TripsVAInitAction.IntentArgument intentArgument : list2) {
            arrayList.add(new ChatbotIntentValueInput(intentArgument.getId(), intentArgument.getValue()));
        }
        return arrayList;
    }

    /* renamed from: B */
    public static final void m217562B(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: B0 */
    public static final C62959d m217563B0(IconFragment iconFragment, uh1 uh1Var) {
        if (iconFragment == null) {
            return null;
        }
        String lowerCase = iconFragment.getId().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str = C41405k.m130413P(lowerCase, "icon__", false, 2, null) ? lowerCase : null;
        if (str == null) {
            str = "icon__" + lowerCase;
        }
        String str2 = str;
        String description = iconFragment.getDescription();
        if (uh1Var == null) {
            uh1Var = uh1.EXTRA_SMALL;
        }
        return new C62959d(str2, description, uh1Var, null, null, null, 56, null);
    }

    /* renamed from: C */
    public static final InterfaceC53418c0 m217564C(InterfaceC53449i1 interfaceC53449i1, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        m217562B(interfaceC53449i1, true);
        return new b();
    }

    /* renamed from: C0 */
    public static /* synthetic */ C62959d m217565C0(IconFragment iconFragment, uh1 uh1Var, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            uh1Var = null;
        }
        return m217563B0(iconFragment, uh1Var);
    }

    /* renamed from: D */
    public static final Unit m217566D(boolean z14, int i14, float f14, TripsMessagingCard.Analytics analytics, TripsMessagingCard.ImpressionAnalytics impressionAnalytics, InterfaceC74590v interfaceC74590v, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m217640z(z14, i14, f14, analytics, impressionAnalytics, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: D0 */
    public static final Map<String, String> m217567D0(@NotNull List<UisPrimeClientSideAnalytics.UisPrimeMessage> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<UisPrimeClientSideAnalytics.UisPrimeMessage> list2 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list2, 10)), 16));
        for (UisPrimeClientSideAnalytics.UisPrimeMessage uisPrimeMessage : list2) {
            Pair pairM122991a = TuplesKt.m122991a(uisPrimeMessage.getSchemaName(), uisPrimeMessage.getMessageContent());
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        return C41077t.m123598r(linkedHashMap, new Pair(RewardsTrackingProviderFactoryKt.EVENTS, RewardsTrackingProviderFactoryKt.ANALYTICS_MICRO_MESSAGES));
    }

    /* renamed from: E */
    public static final void m217568E(final List<TripsContextualMessagingCard.Action> list, final Function3<? super Function0<Unit>, ? super InterfaceC3048a, ? super Integer, Unit> function3, final InterfaceC74590v interfaceC74590v, final Function1<? super InterfaceC80868c, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        TripsContextualMessagingCard.Action action;
        TripsContextualMessagingCard.OnTripsBabyQuipConsentSheetAction onTripsBabyQuipConsentSheetAction;
        TripsContextualMessagingCard.Action action2;
        TripsContextualMessagingCard.OnTripsVAInitAction onTripsVAInitAction;
        TripsContextualMessagingCard.Action action3;
        TripsContextualMessagingCard.OnTripsUITextNavigationAction onTripsUITextNavigationAction;
        TripsContextualMessagingCard.Action action4;
        TripsContextualMessagingCard.OnTripsUITextLinkAction onTripsUITextLinkAction;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(721043666);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(721043666, i15, -1, "com.eg.shareduicomponents.trips.common.container.InlineLinks (TripsMessagingCard.kt:284)");
            }
            TripsUITextLinkAction tripsUITextLinkAction = (list == null || (action4 = (TripsContextualMessagingCard.Action) CollectionsKt.m123365x0(list, 0)) == null || (onTripsUITextLinkAction = action4.getOnTripsUITextLinkAction()) == null) ? null : onTripsUITextLinkAction.getTripsUITextLinkAction();
            TripsUITextNavigationAction tripsUITextNavigationAction = (list == null || (action3 = (TripsContextualMessagingCard.Action) CollectionsKt.m123365x0(list, 0)) == null || (onTripsUITextNavigationAction = action3.getOnTripsUITextNavigationAction()) == null) ? null : onTripsUITextNavigationAction.getTripsUITextNavigationAction();
            TripsVAInitAction tripsVAInitAction = (list == null || (action2 = (TripsContextualMessagingCard.Action) CollectionsKt.m123365x0(list, 0)) == null || (onTripsVAInitAction = action2.getOnTripsVAInitAction()) == null) ? null : onTripsVAInitAction.getTripsVAInitAction();
            TripsBabyQuipConsentSheetAction tripsBabyQuipConsentSheetAction = (list == null || (action = (TripsContextualMessagingCard.Action) CollectionsKt.m123365x0(list, 0)) == null || (onTripsBabyQuipConsentSheetAction = action.getOnTripsBabyQuipConsentSheetAction()) == null) ? null : onTripsBabyQuipConsentSheetAction.getTripsBabyQuipConsentSheetAction();
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48144E5(interfaceC3048aMo12172C, i16));
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(80061275);
            String text = tripsUITextLinkAction != null ? tripsUITextLinkAction.getText() : null;
            if (text != null && !StringsKt.m130339n0(text)) {
                m217580Q(tripsUITextLinkAction, interfaceC74590v, function1, interfaceC3048aMo12172C, (i15 >> 3) & 1008);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(80066053);
            String applicationName = tripsVAInitAction != null ? tripsVAInitAction.getApplicationName() : null;
            if (applicationName != null && !StringsKt.m130339n0(applicationName)) {
                m217575L(tripsVAInitAction, function3, interfaceC74590v, interfaceC3048aMo12172C, i15 & 1008);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(80071140);
            String text2 = tripsBabyQuipConsentSheetAction != null ? tripsBabyQuipConsentSheetAction.getText() : null;
            if (text2 != null && !StringsKt.m130339n0(text2)) {
                m217570G(tripsBabyQuipConsentSheetAction, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(80077143);
            if (tripsUITextNavigationAction != null) {
                interfaceC3048aMo12172C.mo12271u(80077691);
                if (!StringsKt.m130339n0(tripsUITextNavigationAction.getText())) {
                    m217587X(tripsUITextNavigationAction, interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: st2.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69680f0.m217569F(list, function3, interfaceC74590v, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m217569F(List list, Function3 function3, InterfaceC74590v interfaceC74590v, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m217568E(list, function3, interfaceC74590v, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m217570G(@NotNull final TripsBabyQuipConsentSheetAction tripsBabyQuipConsentSheetAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(tripsBabyQuipConsentSheetAction, "tripsBabyQuipConsentSheetAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-280668451);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsBabyQuipConsentSheetAction) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-280668451, i15, -1, "com.eg.shareduicomponents.trips.common.container.ManageBabyQuipConsentSheetAction (TripsMessagingCard.kt:427)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            String text = tripsBabyQuipConsentSheetAction.getText();
            interfaceC3048aMo12172C.mo12271u(529015123);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(529018147);
            final C20475j c20475j = new C20475j();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            TripsUIThirdPartyConsentSheetData c80986sM256201a = C80987t.m256201a(tripsBabyQuipConsentSheetAction.getConsentSheet().getTripsUIThirdPartyConsentSheet());
            final String accessibility = tripsBabyQuipConsentSheetAction.getAccessibility();
            AbstractC72106j.c cVar = new AbstractC72106j.c(text, EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "TripsContextualMessageCardTripsBabyQuipConsentSheetAction");
            interfaceC3048aMo12172C.mo12271u(529031958);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(accessibility);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: st2.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C69680f0.m217571H(accessibility, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O2, 1, null);
            interfaceC3048aMo12172C.mo12271u(529037159);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsBabyQuipConsentSheetAction) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: st2.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C69680f0.m217572I(interfaceC53449i1, tripsBabyQuipConsentSheetAction, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(cVar, modifierM241498f, (Function0) objMo12199O3, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
            interfaceC3048aMo12172C.mo12271u(529051718);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c20475j);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: st2.t
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C69680f0.m217573J(interfaceC53449i1, c20475j);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            Function0 function0 = (Function0) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                C20475j.m59705i(c20475j, new BottomSheetDialogData(function0, C76975c.m241308e(-992056707, true, new c(c80986sM256201a, function0), interfaceC3048aMo12172C, 54), 0, 4, null), false, false, 6, null);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: st2.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69680f0.m217574K(tripsBabyQuipConsentSheetAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m217571H(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        C77035t.m241640h0(semantics, false);
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m217572I(InterfaceC53449i1 interfaceC53449i1, TripsBabyQuipConsentSheetAction tripsBabyQuipConsentSheetAction, InterfaceC74590v interfaceC74590v) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics = tripsBabyQuipConsentSheetAction.getAnalytics().getTripsUIClickstreamAnalytics();
        interfaceC74590v.track(C23265o.m68185e(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent(), null, 1, null), tripsUIClickstreamAnalytics.getPayload());
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m217573J(InterfaceC53449i1 interfaceC53449i1, C20475j c20475j) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        c20475j.m59708g();
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m217574K(TripsBabyQuipConsentSheetAction tripsBabyQuipConsentSheetAction, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m217570G(tripsBabyQuipConsentSheetAction, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m217575L(final TripsVAInitAction tripsVAInitAction, @NotNull final Function3<? super Function0<Unit>, ? super InterfaceC3048a, ? super Integer, Unit> chatBotLauncher, @NotNull final InterfaceC74590v tracking, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(chatBotLauncher, "chatBotLauncher");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1572070162);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsVAInitAction) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(chatBotLauncher) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1572070162, i15, -1, "com.eg.shareduicomponents.trips.common.container.ManageTripsVAInitAction (TripsMessagingCard.kt:319)");
            }
            interfaceC3048aMo12172C.mo12271u(-1266375876);
            final C20520z c20520z = new C20520z();
            c20520z.m59846d(interfaceC3048aMo12172C, C20520z.f70476c);
            interfaceC3048aMo12172C.mo12262r();
            AbstractC72106j.c cVar = new AbstractC72106j.c(String.valueOf(tripsVAInitAction != null ? tripsVAInitAction.getText() : null), EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Trips Contextual Message Card VAInitAction");
            interfaceC3048aMo12172C.mo12271u(-1266366604);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsVAInitAction);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: st2.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C69680f0.m217576M(tripsVAInitAction, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
            interfaceC3048aMo12172C.mo12271u(-1266359011);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c20520z) | ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(tripsVAInitAction) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: st2.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C69680f0.m217577N(c20520z, tripsVAInitAction, chatBotLauncher, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(cVar, modifierM241498f, (Function0) objMo12199O2, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: st2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69680f0.m217579P(tripsVAInitAction, chatBotLauncher, tracking, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: M */
    public static final Unit m217576M(TripsVAInitAction tripsVAInitAction, InterfaceC77038w semantics) {
        String accessibilityVA;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (tripsVAInitAction != null && (accessibilityVA = tripsVAInitAction.getAccessibilityVA()) != null) {
            C77035t.m241632d0(semantics, accessibilityVA);
        }
        C77035t.m241640h0(semantics, false);
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m217577N(C20520z c20520z, TripsVAInitAction tripsVAInitAction, Function3 function3, InterfaceC74590v interfaceC74590v) {
        TripsVAInitAction.Analytics analytics;
        UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics;
        c20520z.m59848h(new FullScreenDialogData(null, null, null, null, null, new Function0() { // from class: st2.v
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C69680f0.m217578O();
            }
        }, C76975c.m241306c(-1354843534, true, new d(function3, c20520z)), 0, null, 414, null));
        if (tripsVAInitAction != null && (analytics = tripsVAInitAction.getAnalytics()) != null && (uisPrimeClientSideAnalytics = analytics.getUisPrimeClientSideAnalytics()) != null) {
            C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(uisPrimeClientSideAnalytics.getLinkName(), uisPrimeClientSideAnalytics.getReferrerId(), vr0.f205001h));
        }
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m217578O() {
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m217579P(TripsVAInitAction tripsVAInitAction, Function3 function3, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m217575L(tripsVAInitAction, function3, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m217580Q(final TripsUITextLinkAction tripsUITextLinkAction, @NotNull final InterfaceC74590v tracking, @NotNull final Function1<? super InterfaceC80868c, Unit> navAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String value;
        TripsUITextLinkAction.Action action;
        TripsUITextLinkAction.Resource resource;
        TripsUITextLinkAction.Action action2;
        TripsUILinkActionWithUisPrimeAnalytics tripsUILinkActionWithUisPrimeAnalytics;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(navAction, "navAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-946950855);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUITextLinkAction) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(navAction) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-946950855, i15, -1, "com.eg.shareduicomponents.trips.common.container.ManageUITextLinkAction (TripsMessagingCard.kt:369)");
            }
            interfaceC3048aMo12172C.mo12271u(1075530632);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            uq4 target = (tripsUITextLinkAction == null || (action2 = tripsUITextLinkAction.getAction()) == null || (tripsUILinkActionWithUisPrimeAnalytics = action2.getTripsUILinkActionWithUisPrimeAnalytics()) == null) ? null : tripsUILinkActionWithUisPrimeAnalytics.getTarget();
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.f160321d = true;
            if (target == uq4.f202407h) {
                booleanRef.f160321d = false;
            }
            AbstractC72106j.c cVar = new AbstractC72106j.c(String.valueOf(tripsUITextLinkAction != null ? tripsUITextLinkAction.getText() : null), EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Trips Contextual Message Card UITextLinkAction");
            interfaceC3048aMo12172C.mo12271u(1075545826);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsUITextLinkAction);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: st2.d0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C69680f0.m217583T(tripsUITextLinkAction, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(cVar, C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O2, 1, null), new Function0() { // from class: st2.e0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C69680f0.m217584U(tripsUITextLinkAction, navAction, booleanRef, interfaceC53449i1, tracking);
                }
            }, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
            if (m217581R(interfaceC53449i1)) {
                if (tripsUITextLinkAction == null || (action = tripsUITextLinkAction.getAction()) == null || (resource = action.getResource()) == null || (value = resource.getValue()) == null) {
                    value = "";
                }
                interfaceC3048aMo12172C.mo12271u(1075592433);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: st2.h
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C69680f0.m217585V(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C31010e.m92440k(value, (Function0) objMo12199O3, interfaceC3048aMo12172C, 48);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: st2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69680f0.m217586W(tripsUITextLinkAction, tracking, navAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final boolean m217581R(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: S */
    public static final void m217582S(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: T */
    public static final Unit m217583T(TripsUITextLinkAction tripsUITextLinkAction, InterfaceC77038w semantics) {
        TripsUITextLinkAction.Action action;
        TripsUILinkActionWithUisPrimeAnalytics tripsUILinkActionWithUisPrimeAnalytics;
        String accessibility;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (tripsUITextLinkAction != null && (action = tripsUITextLinkAction.getAction()) != null && (tripsUILinkActionWithUisPrimeAnalytics = action.getTripsUILinkActionWithUisPrimeAnalytics()) != null && (accessibility = tripsUILinkActionWithUisPrimeAnalytics.getAccessibility()) != null) {
            C77035t.m241632d0(semantics, accessibility);
        }
        C77035t.m241640h0(semantics, false);
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m217584U(TripsUITextLinkAction tripsUITextLinkAction, Function1 function1, Ref.BooleanRef booleanRef, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v) {
        TripsUITextLinkAction.Action action;
        TripsUITextLinkAction.Resource resource;
        String value;
        if (tripsUITextLinkAction != null && (action = tripsUITextLinkAction.getAction()) != null && (resource = action.getResource()) != null && (value = resource.getValue()) != null) {
            String text = tripsUITextLinkAction.getText();
            if (Intrinsics.m123810e(text, "Learn more") || Intrinsics.m123810e(text, "Submit a video")) {
                m217582S(interfaceC53449i1, true);
            } else {
                function1.invoke(new InterfaceC80868c.e(value, booleanRef.f160321d, false, false, false, 28, null));
            }
            UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics = tripsUITextLinkAction.getAction().getTripsUILinkActionWithUisPrimeAnalytics().getAnalytics().getUisPrimeClientSideAnalytics();
            C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(uisPrimeClientSideAnalytics.getLinkName(), uisPrimeClientSideAnalytics.getReferrerId(), vr0.f205001h));
        }
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m217585V(InterfaceC53449i1 interfaceC53449i1) {
        m217582S(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m217586W(TripsUITextLinkAction tripsUITextLinkAction, InterfaceC74590v interfaceC74590v, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m217580Q(tripsUITextLinkAction, interfaceC74590v, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final void m217587X(@NotNull final TripsUITextNavigationAction tripsUITextNavigationAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(tripsUITextNavigationAction, "tripsUITextNavigationAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-81041473);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUITextNavigationAction) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-81041473, i15, -1, "com.eg.shareduicomponents.trips.common.container.ManageUITextNavigationAction (TripsMessagingCard.kt:480)");
            }
            final InterfaceC80867b interfaceC80867b = (InterfaceC80867b) interfaceC3048aMo12172C.mo12231e(C80871f.m255875f());
            interfaceC3048aMo12172C.mo12271u(-1636062526);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            uq4 target = tripsUITextNavigationAction.getAction().getTripsUILinkAction().getTarget();
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            boolean z14 = target != uq4.f202407h;
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048aMo12172C.mo12271u(-1636053197);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = Boolean.valueOf(C58350p.m182604c(context));
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final boolean zBooleanValue = ((Boolean) objMo12199O2).booleanValue();
            interfaceC3048aMo12172C.mo12262r();
            AbstractC72106j.c cVar = new AbstractC72106j.c(tripsUITextNavigationAction.getText(), EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Trips Contextual Message Card UITextNavigationAction");
            interfaceC3048aMo12172C.mo12271u(-1636044374);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsUITextNavigationAction);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: st2.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C69680f0.m217591a0(tripsUITextNavigationAction, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O3, 1, null);
            interfaceC3048aMo12172C.mo12271u(-1636035468);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tripsUITextNavigationAction) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(interfaceC80867b) | interfaceC3048aMo12172C.mo12274v(z14);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                final boolean z15 = z14;
                Function0 function0 = new Function0() { // from class: st2.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C69680f0.m217593b0(tripsUITextNavigationAction, tracking, zBooleanValue, interfaceC80867b, z15, interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function0);
                objMo12199O4 = function0;
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(cVar, modifierM241498f, (Function0) objMo12199O4, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
            if (m217588Y(interfaceC53449i1)) {
                String value = tripsUITextNavigationAction.getAction().getTripsUILinkAction().getResource().getUri().getValue();
                interfaceC3048aMo12172C.mo12271u(-1635999413);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new Function0() { // from class: st2.o
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C69680f0.m217595c0(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                interfaceC3048aMo12172C.mo12262r();
                C31010e.m92440k(value, (Function0) objMo12199O5, interfaceC3048aMo12172C, 48);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: st2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69680f0.m217597d0(tripsUITextNavigationAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Y */
    public static final boolean m217588Y(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: Z */
    public static final void m217589Z(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: a0 */
    public static final Unit m217591a0(TripsUITextNavigationAction tripsUITextNavigationAction, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = tripsUITextNavigationAction.getAction().getTripsUILinkAction().getAccessibility();
        if (accessibility != null) {
            C77035t.m241632d0(semantics, accessibility);
        }
        C77035t.m241640h0(semantics, false);
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m217593b0(TripsUITextNavigationAction tripsUITextNavigationAction, InterfaceC74590v interfaceC74590v, boolean z14, InterfaceC80867b interfaceC80867b, boolean z15, InterfaceC53449i1 interfaceC53449i1) {
        TripsUILinkAction tripsUILinkAction = tripsUITextNavigationAction.getAction().getTripsUILinkAction();
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics = tripsUILinkAction.getAnalytics().getTripsUIClickstreamAnalytics();
        interfaceC74590v.track(C23265o.m68184d(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent(), Boolean.valueOf(z14)), tripsUIClickstreamAnalytics.getPayload());
        String value = tripsUILinkAction.getResource().getUri().getValue();
        String text = tripsUITextNavigationAction.getText();
        if (Intrinsics.m123810e(text, "Learn more") || Intrinsics.m123810e(text, "Submit a video")) {
            m217589Z(interfaceC53449i1, true);
        } else {
            interfaceC80867b.navigate(new InterfaceC80868c.e(value, z15, false, false, false, 28, null));
        }
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m217595c0(InterfaceC53449i1 interfaceC53449i1) {
        m217589Z(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m217597d0(TripsUITextNavigationAction tripsUITextNavigationAction, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m217587X(tripsUITextNavigationAction, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* renamed from: e0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m217599e0(java.lang.String r31, java.lang.String r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: st2.C69680f0.m217599e0(java.lang.String, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f0 */
    public static final Unit m217601f0(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (str != null && str.length() != 0) {
            C77035t.m241632d0(semantics, str);
        }
        C77035t.m241640h0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final Unit m217603g0(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        C77035t.m241640h0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Unit m217605h0(String str, String str2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m217599e0(str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* renamed from: i0 */
    public static final void m217607i0(@NotNull final TripsMessagingCard.Graphic graphic, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        String str;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(graphic, "graphic");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-309488345);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(graphic) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-309488345, i15, -1, "com.eg.shareduicomponents.trips.common.container.StartImage (TripsMessagingCard.kt:233)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-1959498261);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: st2.a0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C69680f0.m217609j0((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(companion, (Function1) objMo12199O);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7350m = C1998d1.m7350m(modifierM241495c, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 0.0f, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7350m);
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
            TripsMessagingCard.OnIcon onIcon = graphic.getOnIcon();
            C62959d c62959dM217565C0 = m217565C0(onIcon != null ? onIcon.getIconFragment() : null, null, 2, null);
            TripsMessagingCard.OnIllustration onIllustration = graphic.getOnIllustration();
            Illustration illustration = onIllustration != null ? onIllustration.getIllustration() : null;
            interfaceC3048aMo12172C.mo12271u(837713067);
            if (illustration == null) {
                i16 = 0;
                str = null;
            } else {
                i16 = 0;
                str = null;
                C18399a0.m45666b(new AbstractC62206h.Remote(illustration.getUrl(), false, null, false, 14, null), C3519q2.m15206a(companion, "Trips Contextual Message Card Illustration"), illustration.getDescription(), new AbstractC62205g.SizeValue(c18518c.m48306Z1(interfaceC3048aMo12172C, i17), c18518c.m48306Z1(interfaceC3048aMo12172C, i17), null), null, null, null, 0, false, null, null, null, null, interfaceC3048aMo12172C, 48, 0, 8176);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            String token = c62959dM217565C0 != null ? c62959dM217565C0.getToken() : str;
            interfaceC3048aMo12172C.mo12271u(837724918);
            ?? M195972m = token == null ? str : C62963h.m195972m(token, str, interfaceC3048aMo12172C, i16, 1);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(837725772);
            if (M195972m != 0) {
                int iIntValue = M195972m.intValue();
                EnumC59867a enumC59867a = EnumC59867a.f237977h;
                Modifier modifierM15206a = C3519q2.m15206a(companion, "Trips Contextual Message Card Icon");
                String contentDescription = c62959dM217565C0.getContentDescription();
                if (contentDescription == null) {
                    contentDescription = "";
                }
                C18470y.m46503d(iIntValue, enumC59867a, modifierM15206a, contentDescription, EnumC59869c.f237993d.m187179b(interfaceC3048aMo12172C, 6), interfaceC3048aMo12172C, 432, 0);
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: st2.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69680f0.m217611k0(graphic, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j0 */
    public static final Unit m217609j0(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final Unit m217611k0(TripsMessagingCard.Graphic graphic, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m217607i0(graphic, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0119  */
    /* renamed from: l0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m217613l0(java.lang.String r20, java.lang.String r21, @org.jetbrains.annotations.NotNull final t50.TripsMessagingCard.Graphic r22, final t50.TripsMessagingCard.Analytics r23, final t50.TripsMessagingCard.ImpressionAnalytics r24, final java.util.List<p773yd.TripsContextualMessagingCard.Action> r25, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super wt2.InterfaceC80868c, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 594
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: st2.C69680f0.m217613l0(java.lang.String, java.lang.String, t50.b0$b, t50.b0$a, t50.b0$c, java.util.List, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m0 */
    public static final float m217615m0(InterfaceC53449i1<Float> interfaceC53449i1) {
        return interfaceC53449i1.getValue().floatValue();
    }

    /* renamed from: n0 */
    public static final void m217617n0(InterfaceC53449i1<Float> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(Float.valueOf(f14));
    }

    /* renamed from: o0 */
    public static final int m217619o0(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: p0 */
    public static final void m217621p0(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: q0 */
    public static final boolean m217623q0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: r0 */
    public static final Unit m217625r0(String str, String str2, TripsMessagingCard.Graphic graphic, TripsMessagingCard.Analytics analytics, TripsMessagingCard.ImpressionAnalytics impressionAnalytics, List list, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m217613l0(str, str2, graphic, analytics, impressionAnalytics, list, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m217640z(final boolean z14, final int i14, final float f14, final TripsMessagingCard.Analytics analytics, final TripsMessagingCard.ImpressionAnalytics impressionAnalytics, final InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        int i17;
        float f15;
        TripsMessagingCard.ImpressionAnalytics impressionAnalytics2;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2094507696);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i17 = i14;
            i16 |= interfaceC3048aMo12172C.mo12283y(i17) ? 32 : 16;
        } else {
            i17 = i14;
        }
        if ((i15 & 384) == 0) {
            f15 = f14;
            i16 |= interfaceC3048aMo12172C.mo12277w(f15) ? 256 : 128;
        } else {
            f15 = f14;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(analytics) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            impressionAnalytics2 = impressionAnalytics;
            i16 |= interfaceC3048aMo12172C.mo12268t(impressionAnalytics2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            impressionAnalytics2 = impressionAnalytics;
        }
        if ((196608 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 131072 : 65536;
        }
        int i18 = i16;
        if ((74899 & i18) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2094507696, i18, -1, "com.eg.shareduicomponents.trips.common.container.CheckCardIsVisibleAndTriggerAnalytics (TripsMessagingCard.kt:162)");
            }
            interfaceC3048aMo12172C.mo12271u(2047164267);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.valueOf(z14), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(2047166400);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: st2.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C69680f0.m217564C(interfaceC53449i1, (C53423d0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167423c(unit, (Function1) objMo12199O2, interfaceC3048aMo12172C, 54);
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048aMo12172C.mo12271u(2047170456);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = Boolean.valueOf(C58350p.m182604c(context));
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            boolean zBooleanValue = ((Boolean) objMo12199O3).booleanValue();
            interfaceC3048aMo12172C.mo12262r();
            Integer numValueOf = Integer.valueOf(i17);
            Float fValueOf = Float.valueOf(f15);
            Boolean boolValueOf = Boolean.valueOf(m217560A(interfaceC53449i1));
            interfaceC3048aMo12172C.mo12271u(2047175662);
            boolean zMo12203Q = ((i18 & 896) == 256) | ((i18 & 112) == 32) | ((57344 & i18) == 16384) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(analytics);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                a aVar = new a(i17, f15, impressionAnalytics2, analytics, interfaceC53449i1, interfaceC74590v, zBooleanValue, null);
                interfaceC3048aMo12172C.mo12187I(aVar);
                objMo12199O4 = aVar;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C90423g0.m167425e(numValueOf, fValueOf, boolValueOf, (Function2) objMo12199O4, interfaceC3048a2, (i18 >> 3) & WebSocketProtocol.PAYLOAD_SHORT);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: st2.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69680f0.m217566D(z14, i14, f14, analytics, impressionAnalytics, interfaceC74590v, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"st2/f0$b", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: st2.f0$b */
    public static final class b implements InterfaceC53418c0 {
        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
        }
    }
}
