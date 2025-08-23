package t42;

import android.content.res.Resources;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material.C2813t;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3091s;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import as.FlightsExperienceActionButtonFragment;
import as.FlightsTriggerDialogOrSheetAction;
import b52.C6041o;
import b52.DisclaimersCollection;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import dd3.AbstractC21640c;
import dd3.AbstractC21641d;
import dd3.AbstractC21644g;
import e52.AbstractC24049c;
import e52.C24064h;
import e52.FlightsActionAnalytics;
import java.util.List;
import kb3.EnumC39133a;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.mc1;
import md3.AbstractC52077e;
import o62.C57030a;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p185dq.FlightDetailPriceSummary;
import p185dq.FlightsStepperActionFragment;
import p396l2.C42759h;
import p415lq.ClientSideAnalyticsFragment;
import p415lq.FlightsAction;
import p415lq.FlightsAnalytics;
import p415lq.StandardMessagingCard;
import p587rx.PricePresentation;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p760y0.SnapshotStateMap;
import p813zj.FlightsPriceDisplayFragment;
import q42.PriceSummaryFooterModel;
import q42.PriceSummaryFooterStackedModel;
import q42.PriceSummaryStackedFooterAncillaryModel;
import rz2.C66903q;
import s42.PricePresentationDialogModel;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import u52.C74859i;
import w12.EnumC78671a;

/* compiled from: FlightsPriceSummaryFooter.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u001a_\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001aA\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u001aH\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a=\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\u0016H\u0003¢\u0006\u0004\b\u001f\u0010 \u001a7\u0010!\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\u0016H\u0001¢\u0006\u0004\b!\u0010\"\u001a\u001f\u0010#\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b#\u0010$\u001a!\u0010%\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b%\u0010&\u001a\u0017\u0010'\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b'\u0010(\u001a\u0017\u0010)\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b)\u0010(¨\u0006*"}, m122960d2 = {"Lq42/c;", "priceSummaryFooterModel", "Lq42/d;", "priceSummaryFooterStackedModel", "Ls42/a;", "pricePresentationDialogModel", "Le52/h;", "flightsActionHandler", "Lt42/z;", "priceSummaryViewModel", "Ly0/x;", "", "", "priceSummaryPresentationDialogState", "priceSummaryPresentationDialogId", "Lmd0/mc1;", "currentStep", "", "u", "(Lq42/c;Lq42/d;Ls42/a;Le52/h;Lt42/z;Ly0/x;Ljava/lang/String;Lmd0/mc1;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "trackEvent", "C", "(Lq42/d;Le52/h;Lmd0/mc1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lq42/f;", "r", "(Lmd0/mc1;Lq42/f;Landroidx/compose/runtime/a;I)V", "Las/x0;", "linkData", "z", "(Landroidx/compose/ui/Modifier;Las/x0;Le52/h;Lq42/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "K", "(Lq42/c;Le52/h;Lmd0/mc1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "H", "(Lq42/c;Le52/h;Landroidx/compose/runtime/a;I)V", "x", "(Landroidx/compose/ui/Modifier;Lmd0/mc1;Landroidx/compose/runtime/a;II)V", "F", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "P", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: t42.x */
/* loaded from: classes19.dex */
public final class C71643x {

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t42.x$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f287118d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3673l0 c3673l0) {
            super(1);
            this.f287118d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f287118d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: t42.x$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f287119d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f287120e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f287121f;

        /* renamed from: g */
        public final /* synthetic */ PriceSummaryFooterStackedModel f287122g;

        /* renamed from: h */
        public final /* synthetic */ PricePresentationDialogModel f287123h;

        /* renamed from: i */
        public final /* synthetic */ C24064h f287124i;

        /* renamed from: j */
        public final /* synthetic */ mc1 f287125j;

        /* renamed from: k */
        public final /* synthetic */ C71645z f287126k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC74590v f287127l;

        /* renamed from: m */
        public final /* synthetic */ PriceSummaryFooterModel f287128m;

        /* renamed from: n */
        public final /* synthetic */ SnapshotStateMap f287129n;

        /* renamed from: o */
        public final /* synthetic */ String f287130o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, PriceSummaryFooterStackedModel priceSummaryFooterStackedModel, PricePresentationDialogModel pricePresentationDialogModel, C24064h c24064h, mc1 mc1Var, C71645z c71645z, InterfaceC74590v interfaceC74590v, PriceSummaryFooterModel priceSummaryFooterModel, SnapshotStateMap snapshotStateMap, String str) {
            super(2);
            this.f287120e = constraintLayoutScope;
            this.f287121f = function0;
            this.f287122g = priceSummaryFooterStackedModel;
            this.f287123h = pricePresentationDialogModel;
            this.f287124i = c24064h;
            this.f287125j = mc1Var;
            this.f287126k = c71645z;
            this.f287127l = interfaceC74590v;
            this.f287128m = priceSummaryFooterModel;
            this.f287129n = snapshotStateMap;
            this.f287130o = str;
            this.f287119d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            boolean z14;
            int i15;
            StandardMessagingCard standardMessagingCard;
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f287120e.getHelpersHashCode();
            this.f287120e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f287120e;
            interfaceC3048a.mo12271u(234326100);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            interfaceC3048a.mo12271u(700296300);
            PriceSummaryFooterStackedModel priceSummaryFooterStackedModel = this.f287122g;
            if (priceSummaryFooterStackedModel != null) {
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(c18518c.m48115B0(interfaceC3048a, i16));
                long jM47206S3 = C18516a.f60310a.m47206S3(interfaceC3048a, C18516a.f60311b);
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(-1720242605);
                boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15584b);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new c(c3662gM15584b);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM12877b = C3091s.m12877b(constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O), c18518c.m48372h4(interfaceC3048a, i16), C2329e.m8720d(c18518c.m48115B0(interfaceC3048a, i16)), false, 0L, 0L, 24, null);
                interfaceC3048a.mo12271u(-1720222728);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = d.f287132d;
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                z14 = false;
                i15 = helpersHashCode;
                standardMessagingCard = null;
                C2813t.m11183a(C77028m.m241498f(modifierM12877b, false, (Function1) objMo12199O2, 1, null), roundedCornerShapeM8720d, jM47206S3, 0L, null, 0.0f, C76975c.m241308e(31603499, true, new e(priceSummaryFooterStackedModel, this.f287124i, this.f287125j, this.f287126k, this.f287127l), interfaceC3048a, 54), interfaceC3048a, 1572864, 56);
            } else {
                z14 = false;
                i15 = helpersHashCode;
                standardMessagingCard = null;
            }
            interfaceC3048a.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(700354496);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O3 == companion3.m12453a()) {
                objMo12199O3 = f.f287141d;
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o = constraintLayoutScope.m15580o(companion2, c3662gM15584b, (Function1) objMo12199O3);
            C18518c c18518c2 = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM12877b2 = C3091s.m12877b(modifierM15580o, c18518c2.m48316a4(interfaceC3048a, i17), C2329e.m8720d(c18518c2.m48115B0(interfaceC3048a, i17)), false, 0L, 0L, 24, null);
            interfaceC3048a.mo12271u(700367161);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (objMo12199O4 == companion3.m12453a()) {
                objMo12199O4 = g.f287142d;
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            C2813t.m11183a(C77028m.m241498f(modifierM12877b2, z14, (Function1) objMo12199O4, 1, standardMessagingCard), C2329e.m8720d(c18518c2.m48115B0(interfaceC3048a, i17)), C18516a.f60310a.m47206S3(interfaceC3048a, C18516a.f60311b), 0L, null, 0.0f, C76975c.m241308e(2031822950, true, new h(this.f287128m, this.f287124i, this.f287125j, this.f287126k, this.f287127l), interfaceC3048a, 54), interfaceC3048a, 1572864, 56);
            interfaceC3048a.mo12271u(700395728);
            PricePresentationDialogModel pricePresentationDialogModel = this.f287123h;
            if (pricePresentationDialogModel != null) {
                String title = pricePresentationDialogModel.getTitle();
                PricePresentation pricePresentation = pricePresentationDialogModel.getPricePresentation();
                FlightDetailPriceSummary.SignInMessagingCard signInMessagingCard = pricePresentationDialogModel.getSignInMessagingCard();
                StandardMessagingCard standardMessagingCard2 = signInMessagingCard != null ? signInMessagingCard.getStandardMessagingCard() : standardMessagingCard;
                DisclaimersCollection disclaimersCollection = pricePresentationDialogModel.getDisclaimersCollection();
                FlightsAnalytics dismissAnalytics = pricePresentationDialogModel.getDismissAnalytics();
                ClientSideAnalytics displayAnalytics = pricePresentationDialogModel.getDisplayAnalytics();
                SnapshotStateMap snapshotStateMap = this.f287129n;
                String str = this.f287130o;
                interfaceC3048a.mo12271u(-1720153450);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f287124i) | interfaceC3048a.mo12203Q(pricePresentationDialogModel);
                Object objMo12199O5 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O5 == companion3.m12453a()) {
                    objMo12199O5 = new i(this.f287124i, pricePresentationDialogModel);
                    interfaceC3048a.mo12187I(objMo12199O5);
                }
                interfaceC3048a.mo12262r();
                C6041o.m26850x(dismissAnalytics, title, snapshotStateMap, str, pricePresentation, (Function1) objMo12199O5, standardMessagingCard2, this.f287124i, disclaimersCollection, displayAnalytics, interfaceC3048a, 0, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
            if (this.f287120e.getHelpersHashCode() != i15) {
                this.f287121f.invoke();
            }
        }
    }

    /* compiled from: FlightsPriceSummaryFooter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t42.x$c */
    public static final class c implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f287131d;

        public c(C3662g c3662g) {
            this.f287131d = c3662g;
        }

        /* renamed from: a */
        public final void m223568a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f287131d.getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f287131d.getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            constrainAs.m15652s(InterfaceC3691y.INSTANCE.m15789e(0.54f));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m223568a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsPriceSummaryFooter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t42.x$d */
    public static final class d implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final d f287132d = new d();

        /* renamed from: a */
        public final void m223569a(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241600E0(semantics, 1.0f);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m223569a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsPriceSummaryFooter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: t42.x$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PriceSummaryFooterStackedModel f287133d;

        /* renamed from: e */
        public final /* synthetic */ C24064h f287134e;

        /* renamed from: f */
        public final /* synthetic */ mc1 f287135f;

        /* renamed from: g */
        public final /* synthetic */ C71645z f287136g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f287137h;

        /* compiled from: FlightsPriceSummaryFooter.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: t42.x$e$a */
        public static final class a implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ PriceSummaryFooterStackedModel f287138d;

            /* renamed from: e */
            public final /* synthetic */ C71645z f287139e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC74590v f287140f;

            public a(PriceSummaryFooterStackedModel priceSummaryFooterStackedModel, C71645z c71645z, InterfaceC74590v interfaceC74590v) {
                this.f287138d = priceSummaryFooterStackedModel;
                this.f287139e = c71645z;
                this.f287140f = interfaceC74590v;
            }

            /* renamed from: a */
            public final void m223571a() {
                FlightsExperienceActionButtonFragment.ClientAction clientAction;
                FlightsTriggerDialogOrSheetAction flightsTriggerDialogOrSheetAction;
                List<FlightsTriggerDialogOrSheetAction.EgcsAnalytic> listM24846e;
                FlightsExperienceActionButtonFragment priceSummaryStackedFooterSkipToCkoButton = this.f287138d.getPriceSummaryStackedFooterSkipToCkoButton();
                if (priceSummaryStackedFooterSkipToCkoButton == null || (clientAction = priceSummaryStackedFooterSkipToCkoButton.getClientAction()) == null || (flightsTriggerDialogOrSheetAction = clientAction.getFlightsTriggerDialogOrSheetAction()) == null || (listM24846e = flightsTriggerDialogOrSheetAction.m24846e()) == null) {
                    return;
                }
                this.f287139e.m223589y3(listM24846e, this.f287140f);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                m223571a();
                return Unit.f159932a;
            }
        }

        public e(PriceSummaryFooterStackedModel priceSummaryFooterStackedModel, C24064h c24064h, mc1 mc1Var, C71645z c71645z, InterfaceC74590v interfaceC74590v) {
            this.f287133d = priceSummaryFooterStackedModel;
            this.f287134e = c24064h;
            this.f287135f = mc1Var;
            this.f287136g = c71645z;
            this.f287137h = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m223570a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(31603499, i14, -1, "com.eg.shareduicomponents.flights.flightInfoSite.priceSummary.presentation.PriceSummaryLoaded.<anonymous>.<anonymous>.<anonymous> (FlightsPriceSummaryFooter.kt:83)");
            }
            PriceSummaryFooterStackedModel priceSummaryFooterStackedModel = this.f287133d;
            C24064h c24064h = this.f287134e;
            mc1 mc1Var = this.f287135f;
            interfaceC3048a.mo12271u(-903461019);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f287133d) | interfaceC3048a.mo12203Q(this.f287136g) | interfaceC3048a.mo12203Q(this.f287137h);
            PriceSummaryFooterStackedModel priceSummaryFooterStackedModel2 = this.f287133d;
            C71645z c71645z = this.f287136g;
            InterfaceC74590v interfaceC74590v = this.f287137h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(priceSummaryFooterStackedModel2, c71645z, interfaceC74590v);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C71643x.m223525C(priceSummaryFooterStackedModel, c24064h, mc1Var, null, (Function0) objMo12199O, interfaceC3048a, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m223570a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsPriceSummaryFooter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t42.x$f */
    public static final class f implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final f f287141d = new f();

        /* renamed from: a */
        public final void m223572a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m223572a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsPriceSummaryFooter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t42.x$g */
    public static final class g implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final g f287142d = new g();

        /* renamed from: a */
        public final void m223573a(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241600E0(semantics, 0.0f);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            m223573a(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsPriceSummaryFooter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: t42.x$h */
    public static final class h implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PriceSummaryFooterModel f287143d;

        /* renamed from: e */
        public final /* synthetic */ C24064h f287144e;

        /* renamed from: f */
        public final /* synthetic */ mc1 f287145f;

        /* renamed from: g */
        public final /* synthetic */ C71645z f287146g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f287147h;

        /* compiled from: FlightsPriceSummaryFooter.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: t42.x$h$a */
        public static final class a implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ C71645z f287148d;

            /* renamed from: e */
            public final /* synthetic */ PriceSummaryFooterModel f287149e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC74590v f287150f;

            public a(C71645z c71645z, PriceSummaryFooterModel priceSummaryFooterModel, InterfaceC74590v interfaceC74590v) {
                this.f287148d = c71645z;
                this.f287149e = priceSummaryFooterModel;
                this.f287150f = interfaceC74590v;
            }

            /* renamed from: a */
            public final void m223575a() {
                C71645z c71645z = this.f287148d;
                FlightsStepperActionFragment flightsStepperActionFragment = this.f287149e.getPriceSummaryButton().getClientAction().getFlightsStepperActionFragment();
                c71645z.m223588x3(flightsStepperActionFragment != null ? flightsStepperActionFragment.m67074c() : null, this.f287150f);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                m223575a();
                return Unit.f159932a;
            }
        }

        public h(PriceSummaryFooterModel priceSummaryFooterModel, C24064h c24064h, mc1 mc1Var, C71645z c71645z, InterfaceC74590v interfaceC74590v) {
            this.f287143d = priceSummaryFooterModel;
            this.f287144e = c24064h;
            this.f287145f = mc1Var;
            this.f287146g = c71645z;
            this.f287147h = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m223574a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2031822950, i14, -1, "com.eg.shareduicomponents.flights.flightInfoSite.priceSummary.presentation.PriceSummaryLoaded.<anonymous>.<anonymous> (FlightsPriceSummaryFooter.kt:132)");
            }
            PriceSummaryFooterModel priceSummaryFooterModel = this.f287143d;
            C24064h c24064h = this.f287144e;
            mc1 mc1Var = this.f287145f;
            interfaceC3048a.mo12271u(-1720200675);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f287146g) | interfaceC3048a.mo12203Q(this.f287143d) | interfaceC3048a.mo12203Q(this.f287147h);
            C71645z c71645z = this.f287146g;
            PriceSummaryFooterModel priceSummaryFooterModel2 = this.f287143d;
            InterfaceC74590v interfaceC74590v = this.f287147h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(c71645z, priceSummaryFooterModel2, interfaceC74590v);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C71643x.m223533K(priceSummaryFooterModel, c24064h, mc1Var, (Function0) objMo12199O, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m223574a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsPriceSummaryFooter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t42.x$i */
    public static final class i implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C24064h f287151d;

        /* renamed from: e */
        public final /* synthetic */ PricePresentationDialogModel f287152e;

        public i(C24064h c24064h, PricePresentationDialogModel pricePresentationDialogModel) {
            this.f287151d = c24064h;
            this.f287152e = pricePresentationDialogModel;
        }

        /* renamed from: a */
        public final void m223576a(String str) {
            if (str == null || StringsKt.m130339n0(str)) {
                return;
            }
            this.f287151d.mo70884b(new AbstractC24049c.FlightsPriceSummaryDialogMessagingCardClick(new FlightsActionAnalytics(null, this.f287152e.getDisplayAnalytics(), null, 5, null), str));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m223576a(str);
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m223523A(Function0 function0, PriceSummaryFooterStackedModel priceSummaryFooterStackedModel, C24064h c24064h, FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment) {
        ClientSideAnalyticsFragment clientSideAnalyticsFragment;
        ClientSideAnalyticsFragment clientSideAnalyticsFragment2;
        function0.invoke();
        ClientSideAnalytics clientSideAnalyticsM177847g = null;
        if (priceSummaryFooterStackedModel.getSkipToCkoDialog() == null) {
            FlightsExperienceActionButtonFragment.Analytics analytics = flightsExperienceActionButtonFragment.getAnalytics();
            c24064h.mo70884b(new AbstractC24049c.FlightsPriceSummaryNavigateToNextStep(new FlightsActionAnalytics(null, (analytics == null || (clientSideAnalyticsFragment2 = analytics.getClientSideAnalyticsFragment()) == null) ? null : C57030a.m177847g(clientSideAnalyticsFragment2, null, 1, null), null, 5, null), flightsExperienceActionButtonFragment.getClientAction(), null));
        } else {
            FlightsExperienceActionButtonFragment.Analytics analytics2 = flightsExperienceActionButtonFragment.getAnalytics();
            if (analytics2 != null && (clientSideAnalyticsFragment = analytics2.getClientSideAnalyticsFragment()) != null) {
                clientSideAnalyticsM177847g = C57030a.m177847g(clientSideAnalyticsFragment, null, 1, null);
            }
            c24064h.mo70884b(new AbstractC24049c.SkipToCheckoutClick(new FlightsActionAnalytics(null, clientSideAnalyticsM177847g, null, 5, null), priceSummaryFooterStackedModel.getSkipToCkoDialog()));
        }
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m223524B(Modifier modifier, FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment, C24064h c24064h, PriceSummaryFooterStackedModel priceSummaryFooterStackedModel, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m223567z(modifier, flightsExperienceActionButtonFragment, c24064h, priceSummaryFooterStackedModel, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01eb  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m223525C(@org.jetbrains.annotations.NotNull final q42.PriceSummaryFooterStackedModel r20, @org.jetbrains.annotations.NotNull final e52.C24064h r21, @org.jetbrains.annotations.NotNull final md0.mc1 r22, androidx.compose.p019ui.Modifier r23, kotlin.jvm.functions.Function0<kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t42.C71643x.m223525C(q42.d, e52.h, md0.mc1, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: D */
    public static final Unit m223526D() {
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m223527E(PriceSummaryFooterStackedModel priceSummaryFooterStackedModel, C24064h c24064h, mc1 mc1Var, Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m223525C(priceSummaryFooterStackedModel, c24064h, mc1Var, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m223528F(final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1325516424);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1325516424, i15, -1, "com.eg.shareduicomponents.flights.flightInfoSite.priceSummary.presentation.PriceSummaryStackedFooterLoading (FlightsPriceSummaryFooter.kt:594)");
            }
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C18449p0.m46232b(false, new AbstractC21644g.b.Primary(AbstractC21641d.a.f74838a), C1998d1.m7352o(companion2, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 10, null), 0, false, null, new AbstractC21640c.Rounded(c18518c.m48345e1(interfaceC3048aMo12172C, i16), null), null, C71620a.f287026a.m223505c(), interfaceC3048aMo12172C, (AbstractC21644g.b.Primary.f74855d << 3) | 100663302 | (AbstractC21640c.Rounded.f74835c << 18), 184);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: t42.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C71643x.m223529G(modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m223529G(Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m223528F(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m223530H(@NotNull final PriceSummaryFooterModel priceSummaryFooterModel, @NotNull final C24064h flightsActionHandler, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(priceSummaryFooterModel, "priceSummaryFooterModel");
        Intrinsics.checkNotNullParameter(flightsActionHandler, "flightsActionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(59060413);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(priceSummaryFooterModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(flightsActionHandler) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(59060413, i15, -1, "com.eg.shareduicomponents.flights.flightInfoSite.priceSummary.presentation.PriceSummaryTripTotalContent (FlightsPriceSummaryFooter.kt:488)");
            }
            if (((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M())).resolveExperimentAndLog(EnumC78671a.f322515f3.getId()).isControl()) {
                interfaceC3048aMo12172C.mo12271u(1473665157);
                C18400a1.m45686b(priceSummaryFooterModel.getPriceSummaryTripTotal(), AbstractC52077e.h.f208223b, null, null, false, EnumC39133a.f151750h, null, 0, interfaceC3048aMo12172C, (AbstractC52077e.h.f208232k << 3) | 196608, PhoneLaunchActivity.RequestCodeConstants.LEARN_MORE_ABOUT_LOYALTY_REQUEST_CODE);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1473864828);
                FlightsPriceDisplayFragment priceDisplay = priceSummaryFooterModel.getPriceDisplay();
                if (priceDisplay != null) {
                    C74859i.m235141r(priceDisplay, null, interfaceC3048aMo12172C, 0, 2);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            AbstractC72106j.c cVar = new AbstractC72106j.c(priceSummaryFooterModel.getPriceSummaryDetailsLink().getDisplayAction(), EnumC72105i.f289076g, false, false, 0.0f, 1, null, 92, null);
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            interfaceC3048aMo12172C.mo12271u(-645177650);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(priceSummaryFooterModel) | interfaceC3048aMo12172C.mo12203Q(flightsActionHandler);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: t42.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C71643x.m223531I(priceSummaryFooterModel, flightsActionHandler);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(cVar, modifierM7352o, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: t42.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C71643x.m223532J(priceSummaryFooterModel, flightsActionHandler, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m223531I(PriceSummaryFooterModel priceSummaryFooterModel, C24064h c24064h) {
        FlightsAnalytics flightsAnalytics;
        FlightsAction.DisplayAnalytics displayAnalytics = priceSummaryFooterModel.getPriceSummaryDetailsLink().getDisplayAnalytics();
        c24064h.mo70884b(new AbstractC24049c.PriceSummaryDetailsClick(new FlightsActionAnalytics(null, (displayAnalytics == null || (flightsAnalytics = displayAnalytics.getFlightsAnalytics()) == null) ? null : new ClientSideAnalytics(flightsAnalytics.getLinkName(), flightsAnalytics.getReferrerId(), null), null, 5, null)));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m223532J(PriceSummaryFooterModel priceSummaryFooterModel, C24064h c24064h, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m223530H(priceSummaryFooterModel, c24064h, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0274  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m223533K(@org.jetbrains.annotations.NotNull final q42.PriceSummaryFooterModel r27, @org.jetbrains.annotations.NotNull final e52.C24064h r28, @org.jetbrains.annotations.NotNull final md0.mc1 r29, kotlin.jvm.functions.Function0<kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1002
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t42.C71643x.m223533K(q42.c, e52.h, md0.mc1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: L */
    public static final Unit m223534L() {
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m223535M(mc1 mc1Var, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, mc1Var == mc1.f195658i);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m223536N(Function0 function0, C24064h c24064h, PriceSummaryFooterModel priceSummaryFooterModel) {
        ClientSideAnalyticsFragment clientSideAnalyticsFragment;
        function0.invoke();
        FlightsExperienceActionButtonFragment.Analytics analytics = priceSummaryFooterModel.getPriceSummaryButton().getAnalytics();
        ClientSideAnalytics clientSideAnalyticsM177847g = null;
        if (analytics != null && (clientSideAnalyticsFragment = analytics.getClientSideAnalyticsFragment()) != null) {
            clientSideAnalyticsM177847g = C57030a.m177847g(clientSideAnalyticsFragment, null, 1, null);
        }
        c24064h.mo70884b(new AbstractC24049c.FlightsPriceSummaryNavigateToNextStep(new FlightsActionAnalytics(null, clientSideAnalyticsM177847g, null, 5, null), priceSummaryFooterModel.getPriceSummaryButton().getClientAction(), priceSummaryFooterModel.getStepperDialog()));
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m223537O(PriceSummaryFooterModel priceSummaryFooterModel, C24064h c24064h, mc1 mc1Var, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m223533K(priceSummaryFooterModel, c24064h, mc1Var, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final void m223538P(final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(433050176);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(433050176, i15, -1, "com.eg.shareduicomponents.flights.flightInfoSite.priceSummary.presentation.PriceSummaryTripTotalFooterLoading (FlightsPriceSummaryFooter.kt:616)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifier, 0.0f, 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 7, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7352o2 = C1998d1.m7352o(companion2, c18518c.m48120B5(interfaceC3048aMo12172C, i16), c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 12, null);
            AbstractC21641d.a aVar = AbstractC21641d.a.f74838a;
            AbstractC21644g.b.Primary primary = new AbstractC21644g.b.Primary(aVar);
            AbstractC21640c.Rounded rounded = new AbstractC21640c.Rounded(c18518c.m48345e1(interfaceC3048aMo12172C, i16), null);
            C71620a c71620a = C71620a.f287026a;
            Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> function3M223506d = c71620a.m223506d();
            int i17 = (AbstractC21644g.b.Primary.f74855d << 3) | 100663302;
            int i18 = AbstractC21640c.Rounded.f74835c;
            C18449p0.m46232b(false, primary, modifierM7352o2, 0, false, null, rounded, null, function3M223506d, interfaceC3048aMo12172C, i17 | (i18 << 18), 184);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18449p0.m46232b(false, new AbstractC21644g.b.Secondary(aVar), C1998d1.m7352o(companion2, c18518c.m48120B5(interfaceC3048aMo12172C, i16), c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, C42759h.m134762p(c18518c.m48152F5(interfaceC3048aMo12172C, i16) + c18518c.m48517z5(interfaceC3048aMo12172C, i16)), 4, null), 0, false, null, new AbstractC21640c.Rounded(c18518c.m48345e1(interfaceC3048aMo12172C, i16), null), null, c71620a.m223507e(), interfaceC3048a2, (AbstractC21644g.b.Secondary.f74857d << 3) | 100663302 | (i18 << 18), 184);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: t42.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C71643x.m223539Q(modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Q */
    public static final Unit m223539Q(Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m223538P(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m223559r(final mc1 mc1Var, final PriceSummaryStackedFooterAncillaryModel priceSummaryStackedFooterAncillaryModel, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        C2038p1 c2038p1;
        C18518c c18518c;
        int i16;
        float f14;
        Object obj;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-533191737);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(mc1Var) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(priceSummaryStackedFooterAncillaryModel) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-533191737, i15, -1, "com.eg.shareduicomponents.flights.flightInfoSite.priceSummary.presentation.PriceSummaryAncillaryFooter (FlightsPriceSummaryFooter.kt:319)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-1897349534);
            boolean z14 = (i15 & 14) == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: t42.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C71643x.m223560s(mc1Var, (InterfaceC77038w) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null);
            C18518c c18518c2 = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM241498f, c18518c2.m48120B5(interfaceC3048aMo12172C, i17), c18518c2.m48120B5(interfaceC3048aMo12172C, i17), c18518c2.m48120B5(interfaceC3048aMo12172C, i17), 0.0f, 8, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p12 = C2038p1.f10238a;
            String priceSummaryStackedFooterAncillaryCount = priceSummaryStackedFooterAncillaryModel.getPriceSummaryStackedFooterAncillaryCount();
            interfaceC3048aMo12172C.mo12271u(-628562682);
            if (priceSummaryStackedFooterAncillaryCount == null) {
                obj = null;
                c18518c = c18518c2;
                i16 = i17;
                c2038p1 = c2038p12;
                f14 = 0.0f;
            } else {
                Modifier modifierMo7513c = c2038p12.mo7513c(c2038p12.mo7511a(C2043r1.m7573h(companion, 0.0f, 1, null), 1.0f, false), companion2.m12809l());
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7513c);
                Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                c2038p1 = c2038p12;
                c18518c = c18518c2;
                i16 = i17;
                f14 = 0.0f;
                obj = null;
                C18400a1.m45686b(priceSummaryStackedFooterAncillaryCount, AbstractC52077e.i.f208233b, C2044s.f10280a.mo7548c(companion, companion2.m12808k()), null, false, EnumC39133a.f151749g, null, 0, interfaceC3048aMo12172C, (AbstractC52077e.i.f208242k << 3) | 196608, 216);
                interfaceC3048aMo12172C.mo12244l();
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            String priceSummaryStackedFooterPrice = priceSummaryStackedFooterAncillaryModel.getPriceSummaryStackedFooterPrice();
            interfaceC3048aMo12172C.mo12271u(-628545313);
            if (priceSummaryStackedFooterPrice != null) {
                Modifier modifierM7352o2 = C1998d1.m7352o(C2043r1.m7573h(companion, f14, 1, obj), c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 0.0f, 14, null);
                C2038p1 c2038p13 = c2038p1;
                Modifier modifierMo7513c2 = c2038p13.mo7513c(c2038p13.mo7511a(modifierM7352o2, 1.0f, false), companion2.m12809l());
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7513c2);
                Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a3);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
                C18400a1.m45686b(priceSummaryStackedFooterPrice, AbstractC52077e.i.f208233b, C2044s.f10280a.mo7548c(companion, companion2.m12807j()), null, false, EnumC39133a.f151749g, null, 0, interfaceC3048aMo12172C, (AbstractC52077e.i.f208242k << 3) | 196608, 216);
                interfaceC3048aMo12172C.mo12244l();
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: t42.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C71643x.m223561t(mc1Var, priceSummaryStackedFooterAncillaryModel, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m223560s(mc1 mc1Var, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, mc1Var == mc1.f195658i);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m223561t(mc1 mc1Var, PriceSummaryStackedFooterAncillaryModel priceSummaryStackedFooterAncillaryModel, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m223559r(mc1Var, priceSummaryStackedFooterAncillaryModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m223562u(@NotNull final PriceSummaryFooterModel priceSummaryFooterModel, final PriceSummaryFooterStackedModel priceSummaryFooterStackedModel, final PricePresentationDialogModel pricePresentationDialogModel, @NotNull final C24064h flightsActionHandler, @NotNull final C71645z priceSummaryViewModel, @NotNull final SnapshotStateMap<String, Boolean> priceSummaryPresentationDialogState, @NotNull final String priceSummaryPresentationDialogId, @NotNull final mc1 currentStep, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        PriceSummaryFooterStackedModel priceSummaryFooterStackedModel2;
        PricePresentationDialogModel pricePresentationDialogModel2;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(priceSummaryFooterModel, "priceSummaryFooterModel");
        Intrinsics.checkNotNullParameter(flightsActionHandler, "flightsActionHandler");
        Intrinsics.checkNotNullParameter(priceSummaryViewModel, "priceSummaryViewModel");
        Intrinsics.checkNotNullParameter(priceSummaryPresentationDialogState, "priceSummaryPresentationDialogState");
        Intrinsics.checkNotNullParameter(priceSummaryPresentationDialogId, "priceSummaryPresentationDialogId");
        Intrinsics.checkNotNullParameter(currentStep, "currentStep");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-791805074);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(priceSummaryFooterModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            priceSummaryFooterStackedModel2 = priceSummaryFooterStackedModel;
            i15 |= interfaceC3048aMo12172C.mo12203Q(priceSummaryFooterStackedModel2) ? 32 : 16;
        } else {
            priceSummaryFooterStackedModel2 = priceSummaryFooterStackedModel;
        }
        if ((i14 & 384) == 0) {
            pricePresentationDialogModel2 = pricePresentationDialogModel;
            i15 |= interfaceC3048aMo12172C.mo12203Q(pricePresentationDialogModel2) ? 256 : 128;
        } else {
            pricePresentationDialogModel2 = pricePresentationDialogModel;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(flightsActionHandler) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(priceSummaryViewModel) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(priceSummaryPresentationDialogState) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(priceSummaryPresentationDialogId) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(currentStep) ? 8388608 : 4194304;
        }
        if ((4793491 & i15) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-791805074, i15, -1, "com.eg.shareduicomponents.flights.flightInfoSite.priceSummary.presentation.PriceSummaryLoaded (FlightsPriceSummaryFooter.kt:69)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(700793459);
            boolean z14 = (i15 & 29360128) == 8388608;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: t42.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C71643x.m223563v(currentStep, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7573h, false, (Function1) objMo12199O, 1, null);
            interfaceC3048aMo12172C.mo12197N(-270267587);
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O2;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new ConstraintLayoutScope();
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O3;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O4, c3673l0, interfaceC3048aMo12172C, 4544);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C3297c0.m13978a(C77028m.m241498f(modifierM241498f, false, new a(c3673l0), 1, null), C76975c.m241305b(interfaceC3048a2, -819894182, true, new b(constraintLayoutScope, 0, pairM15574j.m122968b(), priceSummaryFooterStackedModel2, pricePresentationDialogModel2, flightsActionHandler, currentStep, priceSummaryViewModel, tracking, priceSummaryFooterModel, priceSummaryPresentationDialogState, priceSummaryPresentationDialogId)), pairM15574j.m122967a(), interfaceC3048a2, 48, 0);
            interfaceC3048a2.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: t42.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C71643x.m223564w(priceSummaryFooterModel, priceSummaryFooterStackedModel, pricePresentationDialogModel, flightsActionHandler, priceSummaryViewModel, priceSummaryPresentationDialogState, priceSummaryPresentationDialogId, currentStep, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m223563v(mc1 mc1Var, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, mc1Var == mc1.f195658i);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m223564w(PriceSummaryFooterModel priceSummaryFooterModel, PriceSummaryFooterStackedModel priceSummaryFooterStackedModel, PricePresentationDialogModel pricePresentationDialogModel, C24064h c24064h, C71645z c71645z, SnapshotStateMap snapshotStateMap, String str, mc1 mc1Var, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m223562u(priceSummaryFooterModel, priceSummaryFooterStackedModel, pricePresentationDialogModel, c24064h, c71645z, snapshotStateMap, str, mc1Var, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m223565x(Modifier modifier, @NotNull final mc1 currentStep, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final Modifier modifier2;
        int i16;
        long jM47696kh;
        long jM47696kh2;
        Intrinsics.checkNotNullParameter(currentStep, "currentStep");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(25266719);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(currentStep) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(25266719, i16, -1, "com.eg.shareduicomponents.flights.flightInfoSite.priceSummary.presentation.PriceSummaryLoading (FlightsPriceSummaryFooter.kt:538)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(modifier3, 0.0f, 1, null);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048aMo12172C.mo12271u(1443440642);
            if (currentStep != mc1.f195658i) {
                Modifier.Companion companion3 = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i18 = C18518c.f60318b;
                float fM48254S3 = c18518c.m48254S3(interfaceC3048aMo12172C, i18);
                RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(c18518c.m48115B0(interfaceC3048aMo12172C, i18));
                if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                    interfaceC3048aMo12172C.mo12271u(1443453704);
                    jM47696kh2 = C18516a.f60310a.m47631i5(interfaceC3048aMo12172C, C18516a.f60311b);
                } else {
                    interfaceC3048aMo12172C.mo12271u(1443454601);
                    jM47696kh2 = C18516a.f60310a.m47696kh(interfaceC3048aMo12172C, C18516a.f60311b);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C71620a.f287026a.m223503a(), 2, null), null, null, null, null, false, false, WebSocketProtocol.PAYLOAD_SHORT, null), C2043r1.m7573h(C3091s.m12877b(companion3, fM48254S3, roundedCornerShapeM8720d, false, jM47696kh2, 0L, 16, null), 0.0f, 1, null), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierMo7508d = c2024l.mo7508d(Modifier.INSTANCE, companion.m12810m());
            C18518c c18518c2 = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierMo7508d, 0.0f, c18518c2.m48152F5(interfaceC3048aMo12172C, i19), 0.0f, c18518c2.m48120B5(interfaceC3048aMo12172C, i19), 5, null);
            float fM48270U3 = c18518c2.m48270U3(interfaceC3048aMo12172C, i19);
            RoundedCornerShape roundedCornerShapeM8720d2 = C2329e.m8720d(c18518c2.m48115B0(interfaceC3048aMo12172C, i19));
            if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(1443488616);
                jM47696kh = C18516a.f60310a.m47631i5(interfaceC3048aMo12172C, C18516a.f60311b);
            } else {
                interfaceC3048aMo12172C.mo12271u(1443489513);
                jM47696kh = C18516a.f60310a.m47696kh(interfaceC3048aMo12172C, C18516a.f60311b);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C71620a.f287026a.m223504b(), 2, null), null, null, null, null, false, false, WebSocketProtocol.PAYLOAD_SHORT, null), C2043r1.m7573h(C3091s.m12877b(modifierM7352o, fM48270U3, roundedCornerShapeM8720d2, false, jM47696kh, 0L, 16, null), 0.0f, 1, null), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: t42.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C71643x.m223566y(modifier2, currentStep, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m223566y(Modifier modifier, mc1 mc1Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m223565x(modifier, mc1Var, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m223567z(final Modifier modifier, final FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment, final C24064h c24064h, final PriceSummaryFooterStackedModel priceSummaryFooterStackedModel, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1692597689);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(flightsExperienceActionButtonFragment) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c24064h) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(priceSummaryFooterStackedModel) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 16384 : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1692597689, i15, -1, "com.eg.shareduicomponents.flights.flightInfoSite.priceSummary.presentation.PriceSummarySkipToCkoButton (FlightsPriceSummaryFooter.kt:373)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(modifier, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7422c(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 6);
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
            String primary = flightsExperienceActionButtonFragment.getPrimary();
            if (primary == null) {
                primary = "";
            }
            AbstractC72106j.c cVar = new AbstractC72106j.c(primary, EnumC72105i.f289076g, false, false, 0.0f, 1, flightsExperienceActionButtonFragment.getAccessibility(), 28, null);
            interfaceC3048aMo12172C.mo12271u(2033030443);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(priceSummaryFooterStackedModel) | ((57344 & i15) == 16384) | interfaceC3048aMo12172C.mo12203Q(c24064h) | interfaceC3048aMo12172C.mo12203Q(flightsExperienceActionButtonFragment);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: t42.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C71643x.m223523A(function0, priceSummaryFooterStackedModel, c24064h, flightsExperienceActionButtonFragment);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(cVar, null, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 10);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: t42.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C71643x.m223524B(modifier, flightsExperienceActionButtonFragment, c24064h, priceSummaryFooterStackedModel, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
