package yr2;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.airbnb.lottie.C8619h;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.p063eg.shareduicomponents.sponsoredcontent.C9479R;
import db3.C21573d;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import js2.AbstractC37958f;
import js2.C37954b;
import ke.ClientSideAnalytics;
import ke.Image;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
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
import ls2.C45147c;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p396l2.C42759h;
import p658v0.C76975c;
import p804z9.C86936e;
import p804z9.C86946o;
import p804z9.InterfaceC86940i;
import p804z9.InterfaceC86942k;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import rz2.C66903q;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import tz2.AbstractC74587s;
import tz2.C74588t;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import vq1.C78226i;
import x20.InterstitialAdQuery;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;
import z20.InterstitialAdContent;

/* compiled from: SponsoredContentInterstitialAd.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aM\u0010\u000b\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a3\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a3\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0019\u0010\u0019\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u000f\u0010\u001b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!\u001a\u000f\u0010#\u001a\u00020\"H\u0001¢\u0006\u0004\b#\u0010$¨\u0006'²\u0006\u000e\u0010&\u001a\u0004\u0018\u00010%8\nX\u008a\u0084\u0002"}, m122960d2 = {"Luz2/d;", "Lx20/d$b;", "result", "Lyr2/b;", "interstitialAdVariants", "Lkotlin/Function1;", "Ljs2/f;", "", "onAction", "Lkotlin/Function0;", "loadingScreenContent", "w", "(Luz2/d;Lyr2/b;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lz20/v0;", "interstitialAdContent", "j", "(Lz20/v0;Lyr2/b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "showImage", "l", "(Lz20/v0;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "p", "(Lz20/v0;Landroidx/compose/runtime/a;I)V", "Lz20/v0$b;", "heroImage", "r", "(Lz20/v0$b;Landroidx/compose/runtime/a;I)V", "t", "(Landroidx/compose/runtime/a;I)V", "Ljs2/b;", "durationRecorder", "Lke/l;", "B", "(Lz20/v0;Ljs2/b;)Lke/l;", "Landroidx/compose/ui/graphics/Color;", "A", "(Landroidx/compose/runtime/a;I)J", "Lcom/airbnb/lottie/h;", "composition", "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yr2.n */
/* loaded from: classes2.dex */
public final class C86004n {

    /* compiled from: SponsoredContentInterstitialAd.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sponsoredcontent.interstitial.SponsoredContentInterstitialAdKt$InterstitialAd$1$1", m123675f = "SponsoredContentInterstitialAd.kt", m123676l = {113}, m123677m = "invokeSuspend")
    /* renamed from: yr2.n$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f354808d;

        /* renamed from: e */
        public final /* synthetic */ String f354809e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC37958f, Unit> f354810f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(String str, Function1<? super AbstractC37958f, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f354809e = str;
            this.f354810f = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f354809e, this.f354810f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f354808d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f354808d = 1;
                if (C84143y0.m264760b(1000L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            String str = this.f354809e;
            if (str != null) {
                this.f354810f.invoke(new AbstractC37958f.BeaconCallback(str));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SponsoredContentInterstitialAd.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yr2.n$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterstitialAdContent f354811d;

        /* renamed from: e */
        public final /* synthetic */ boolean f354812e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC37958f, Unit> f354813f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterstitialAdContent interstitialAdContent, boolean z14, Function1<? super AbstractC37958f, Unit> function1) {
            this.f354811d = interstitialAdContent;
            this.f354812e = z14;
            this.f354813f = function1;
        }

        /* renamed from: a */
        public final void m270105a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1106929018, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.interstitial.InterstitialAd.<anonymous>.<anonymous> (SponsoredContentInterstitialAd.kt:131)");
            }
            C86004n.m270090l(this.f354811d, this.f354812e, this.f354813f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m270105a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final long m270077A(InterfaceC3048a interfaceC3048a, int i14) {
        long jM47984vh;
        interfaceC3048a.mo12271u(-1114720458);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1114720458, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.interstitial.toTextColorTheme (SponsoredContentInterstitialAd.kt:280)");
        }
        if (C2654u.m10476a(interfaceC3048a, 0)) {
            interfaceC3048a.mo12271u(92462831);
            jM47984vh = C18516a.f60310a.m47920t5(interfaceC3048a, C18516a.f60311b);
        } else {
            interfaceC3048a.mo12271u(92463792);
            jM47984vh = C18516a.f60310a.m47984vh(interfaceC3048a, C18516a.f60311b);
        }
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47984vh;
    }

    /* renamed from: B */
    public static final ClientSideAnalytics m270078B(InterstitialAdContent interstitialAdContent, C37954b c37954b) {
        ClientSideAnalytics clientSideAnalytics = interstitialAdContent.getImpressionAnalytics().getClientSideIncludeURLsAnalytics().getClientSideAnalytics();
        if (!c37954b.m113767b("Interstitial")) {
            return clientSideAnalytics;
        }
        return ClientSideAnalytics.m120728b(clientSideAnalytics, null, clientSideAnalytics.getReferrerId() + TypeaheadConstants.DOT_VALUE + c37954b.m113766a("Interstitial"), null, 5, null);
    }

    /* renamed from: j */
    public static final void m270088j(@NotNull final InterstitialAdContent interstitialAdContent, @NotNull final InterstitialAdVariants interstitialAdVariants, @NotNull final Function1<? super AbstractC37958f, Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(interstitialAdContent, "interstitialAdContent");
        Intrinsics.checkNotNullParameter(interstitialAdVariants, "interstitialAdVariants");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1322881990);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(interstitialAdContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interstitialAdVariants) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1322881990, i15, -1, "com.eg.shareduicomponents.sponsoredcontent.interstitial.InterstitialAd (SponsoredContentInterstitialAd.kt:107)");
            }
            boolean withImage = interstitialAdVariants.getWithImage();
            InterstitialAdContent.Beacons beacons = interstitialAdContent.getBeacons();
            String viewabilityBeacon = beacons != null ? beacons.getViewabilityBeacon() : null;
            interfaceC3048aMo12172C.mo12271u(-1275356479);
            boolean zMo12268t = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12268t(viewabilityBeacon);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(viewabilityBeacon, onAction, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(viewabilityBeacon, (Function2) objMo12199O, interfaceC3048aMo12172C, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(C1882e.m6778d(companion, C18516a.f60310a.m47704kp(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7571f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), C42759h.m134762p(c18518c.m48509y5(interfaceC3048aMo12172C, i16) + c18518c.m48128C5(interfaceC3048aMo12172C, i16)), c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 8, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-1106929018, true, new b(interstitialAdContent, withImage, onAction), interfaceC3048aMo12172C, 54), 2, null), null, null, null, EnumC68178c.f272728e, false, false, 110, null), C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "sponsoredContentInterstitialAd"), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i | 48, 4);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yr2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86004n.m270089k(interstitialAdContent, interstitialAdVariants, onAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m270089k(InterstitialAdContent interstitialAdContent, InterstitialAdVariants interstitialAdVariants, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m270088j(interstitialAdContent, interstitialAdVariants, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m270090l(final InterstitialAdContent interstitialAdContent, final boolean z14, final Function1<? super AbstractC37958f, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        int i17;
        int i18;
        Modifier.Companion companion;
        int i19;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-406013881);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(interstitialAdContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        int i24 = i15;
        if ((i24 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-406013881, i24, -1, "com.eg.shareduicomponents.sponsoredcontent.interstitial.InterstitialAdCard (SponsoredContentInterstitialAd.kt:148)");
            }
            final C37954b c37954b = new C37954b();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-1765028359);
            int i25 = i24 & 896;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c37954b) | interfaceC3048aMo12172C.mo12203Q(interstitialAdContent) | (i25 == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: yr2.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C86004n.m270093o(c37954b, interstitialAdContent, function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245677h = C78226i.m245677h(companion2, "Interstitial", false, true, (Function0) objMo12199O, 2, null);
            interfaceC3048aMo12172C.mo12271u(-1765018669);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c37954b) | (i25 == 256) | interfaceC3048aMo12172C.mo12203Q(interstitialAdContent);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: yr2.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C86004n.m270091m(c37954b, function1, interstitialAdContent);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM142520b = C45147c.m142520b(modifierM245677h, (Function0) objMo12199O2);
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM142520b);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(1326092881);
            if (z14) {
                i16 = 0;
                m270096r(interstitialAdContent.getHeroImage(), interfaceC3048aMo12172C, 0);
            } else {
                i16 = 0;
            }
            interfaceC3048aMo12172C.mo12262r();
            C18518c c18518c = C18518c.f60317a;
            int i26 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48112A5(interfaceC3048aMo12172C, i26)), interfaceC3048aMo12172C, i16);
            C2008g.f fVarM7421b = c2008g.m7421b();
            InterfaceC3070c.b bVarM12804g = companion3.m12804g();
            Modifier modifierM7350m = C1998d1.m7350m(companion2, c18518c.m48128C5(interfaceC3048aMo12172C, i26), 0.0f, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(fVarM7421b, bVarM12804g, interfaceC3048aMo12172C, 54);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7350m);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            String heading = interstitialAdContent.getHeading();
            C33519j.Companion companion5 = C33519j.INSTANCE;
            C18400a1.m45685a(null, new EGDSTypographyAttributes(heading, null, false, null, C33519j.m99518h(companion5.m99525a()), 0, 46, null), AbstractC52077e.f.f208203b, interfaceC3048aMo12172C, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.f.f208212k << 6), 1);
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48128C5(interfaceC3048aMo12172C, i26)), interfaceC3048aMo12172C, 0);
            String description = interstitialAdContent.getDescription();
            interfaceC3048aMo12172C.mo12271u(-1223812180);
            if (description == null) {
                i18 = i26;
                i17 = i24;
                companion = companion2;
                i19 = 0;
            } else {
                i17 = i24;
                i18 = i26;
                companion = companion2;
                i19 = 0;
                C2711a4.m10603b(description, C1998d1.m7350m(companion2, c18518c.m48128C5(interfaceC3048aMo12172C, i26), 0.0f, 2, null), m270077A(interfaceC3048aMo12172C, 0), new AbstractC52073a.d(null, null, 0, null, 15, null).mo163777b(interfaceC3048aMo12172C, AbstractC52073a.d.f208128f), null, EnumC52076d.f208148e.getCom.expediagroup.ui.platform.mojo.protocol.model.TextElement.JSON_PROPERTY_WEIGHT java.lang.String(), C21573d.m63398a(), 0L, null, C33519j.m99518h(companion5.m99525a()), 0L, 0, false, 0, 0, null, null, interfaceC3048aMo12172C, 0, 0, 130448);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48136D5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, i19);
            m270094p(interstitialAdContent, interfaceC3048aMo12172C, i17 & 14);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yr2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86004n.m270092n(interstitialAdContent, z14, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m270091m(C37954b c37954b, Function1 function1, InterstitialAdContent interstitialAdContent) {
        C37954b.m113764d(c37954b, 0L, "Interstitial", 1, null);
        function1.invoke(new AbstractC37958f.AdImpressionCallback(m270078B(interstitialAdContent, c37954b)));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m270092n(InterstitialAdContent interstitialAdContent, boolean z14, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m270090l(interstitialAdContent, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m270093o(C37954b c37954b, InterstitialAdContent interstitialAdContent, Function1 function1) {
        List<String> listM271915a;
        C37954b.m113765f(c37954b, 0L, "Interstitial", 1, null);
        InterstitialAdContent.Beacons beacons = interstitialAdContent.getBeacons();
        if (beacons != null && (listM271915a = beacons.m271915a()) != null) {
            Iterator<T> it = listM271915a.iterator();
            while (it.hasNext()) {
                function1.invoke(new AbstractC37958f.BeaconCallback((String) it.next()));
            }
        }
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x013e  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m270094p(final z20.InterstitialAdContent r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yr2.C86004n.m270094p(z20.v0, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: q */
    public static final Unit m270095q(InterstitialAdContent interstitialAdContent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m270094p(interstitialAdContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m270096r(final InterstitialAdContent.HeroImage heroImage, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1432675220);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(heroImage) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1432675220, i15, -1, "com.eg.shareduicomponents.sponsoredcontent.interstitial.InterstitialAdHeroImage (SponsoredContentInterstitialAd.kt:235)");
            }
            if (heroImage == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                Image image = heroImage.getImage();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18399a0.m45666b(new AbstractC62206h.Remote(image.m120543g(), false, null, false, 14, null), C3519q2.m15206a(Modifier.INSTANCE, "interstitialAdHeroImage"), image.m120541e(), new AbstractC62205g.FillMaxWidth(0.0f, 1, null), EnumC62199a.f247569f, null, EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048a2, 1597488, 0, 8096);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yr2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86004n.m270097s(heroImage, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m270097s(InterstitialAdContent.HeroImage heroImage, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m270096r(heroImage, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m270098t(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1052068323);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1052068323, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.interstitial.NoAdDefaultAnimationView (SponsoredContentInterstitialAd.kt:252)");
            }
            InterfaceC86940i interfaceC86940iM272911r = C86946o.m272911r(InterfaceC86942k.e.m272872a(InterfaceC86942k.e.m272873b(C9479R.raw.plane)), null, null, null, null, null, interfaceC3048aMo12172C, 0, 62);
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            C86936e.m272833a(m270099u(interfaceC86940iM272911r), C3519q2.m15206a(companion, "animatedLottieImage"), false, false, null, 0.0f, Integer.MAX_VALUE, false, false, false, null, false, false, null, null, null, false, null, interfaceC3048aMo12172C, 1572912, 0, 262076);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yr2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86004n.m270100v(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final C8619h m270099u(InterfaceC86940i interfaceC86940i) {
        return interfaceC86940i.getValue();
    }

    /* renamed from: v */
    public static final Unit m270100v(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m270098t(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m270101w(@NotNull final AbstractC76863d<InterstitialAdQuery.Data> result, @NotNull final InterstitialAdVariants interstitialAdVariants, Function1<? super AbstractC37958f, Unit> function1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(interstitialAdVariants, "interstitialAdVariants");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1961856090);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(result) : interfaceC3048aMo12172C.mo12203Q(result) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(interstitialAdVariants) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        int i18 = i15 & 8;
        if (i18 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(-2028851515);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: yr2.e
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C86004n.m270102x((AbstractC37958f) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (i18 != 0) {
                function2 = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1961856090, i16, -1, "com.eg.shareduicomponents.sponsoredcontent.interstitial.SponsoredContentInterstitialAd (SponsoredContentInterstitialAd.kt:69)");
            }
            if (result instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(1530247451);
                InterstitialAdQuery.InterstitialAd interstitialAd = ((InterstitialAdQuery.Data) ((AbstractC76863d.Success) result).mo240752a()).getSponsoredContent().getInterstitialAd();
                InterstitialAdContent interstitialAdContent = interstitialAd != null ? interstitialAd.getInterstitialAdContent() : null;
                if (interstitialAdContent != null) {
                    interfaceC3048aMo12172C.mo12271u(1530406047);
                    m270088j(interstitialAdContent, interstitialAdVariants, function1, interfaceC3048aMo12172C, i16 & 1008);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(1530602711);
                    if (function2 != null) {
                        interfaceC3048aMo12172C.mo12271u(1530650017);
                        function2.invoke(interfaceC3048aMo12172C, Integer.valueOf((i16 >> 9) & 14));
                        interfaceC3048aMo12172C.mo12262r();
                    } else {
                        interfaceC3048aMo12172C.mo12271u(1530717597);
                        m270098t(interfaceC3048aMo12172C, 0);
                        interfaceC3048aMo12172C.mo12262r();
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (result instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(1530837629);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(result instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(-2028848263);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(1530878115);
                C74588t.m234663a((InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T()), new AbstractC74587s.Error("SponsoredContentInterstitialAd", "Error fetching interstitial Ad content", null, 4, null));
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Function1<? super AbstractC37958f, Unit> function12 = function1;
        final Function2<? super InterfaceC3048a, ? super Integer, Unit> function22 = function2;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yr2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86004n.m270103y(result, interstitialAdVariants, function12, function22, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m270102x(AbstractC37958f it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m270103y(AbstractC76863d abstractC76863d, InterstitialAdVariants interstitialAdVariants, Function1 function1, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m270101w(abstractC76863d, interstitialAdVariants, function1, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
