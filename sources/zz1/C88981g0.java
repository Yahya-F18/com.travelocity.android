package zz1;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import jo.CollectionTabbedCarouselTileFragment;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n02.InterfaceC53526a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p189du.IncentivesActionLinkFragment;
import p396l2.C42769r;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import r02.C63526g;
import sb3.EnumC68178c;
import vq1.C78233p;
import vq1.ComposableSize;

/* compiled from: DiscoveryPropertyCard.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aW\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a?\u0010\u0010\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a+\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013*\f\b\u0002\u0010\u0015\"\u00020\u00142\u00020\u0014¨\u0006\u0018²\u0006\u000e\u0010\u0016\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0017\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "pageIndex", "", "singleCardIdentifier", "Ljo/i$d;", "offer", "Lkotlin/Function1;", "Lc02/s;", "", "interaction", "Ln02/a;", "onClickStreamEvent", "Landroidx/compose/ui/Modifier;", "modifier", PhoneLaunchActivity.TAG, "(ILjava/lang/String;Ljo/i$d;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "p", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljo/i$d;)V", "q", "(Ljo/i$d;Lkotlin/jvm/functions/Function1;)V", "Lc02/s$j;", "CardClick", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zz1.g0 */
/* loaded from: classes19.dex */
public final class C88981g0 {

    /* compiled from: DiscoveryPropertyCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zz1.g0$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f367952d;

        /* renamed from: e */
        public final /* synthetic */ String f367953e;

        /* renamed from: f */
        public final /* synthetic */ CollectionTabbedCarouselTileFragment.Offer f367954f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC7318s, Unit> f367955g;

        /* renamed from: h */
        public final /* synthetic */ Function1<InterfaceC53526a, Unit> f367956h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(int i14, String str, CollectionTabbedCarouselTileFragment.Offer offer, Function1<? super AbstractC7318s, Unit> function1, Function1<? super InterfaceC53526a, Unit> function12) {
            this.f367952d = i14;
            this.f367953e = str;
            this.f367954f = offer;
            this.f367955g = function1;
            this.f367956h = function12;
        }

        /* renamed from: a */
        public final void m279601a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(950486497, i14, -1, "com.eg.shareduicomponents.discovery.card.DiscoveryPropertyCard.<anonymous> (DiscoveryPropertyCard.kt:73)");
            }
            C88963a0.m279508h(this.f367952d, this.f367953e, this.f367954f, this.f367955g, this.f367956h, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m279601a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: f */
    public static final void m279589f(final int i14, @NotNull final String singleCardIdentifier, @NotNull final CollectionTabbedCarouselTileFragment.Offer offer, @NotNull final Function1<? super AbstractC7318s, Unit> interaction, @NotNull final Function1<? super InterfaceC53526a, Unit> onClickStreamEvent, @NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        int i17;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(singleCardIdentifier, "singleCardIdentifier");
        Intrinsics.checkNotNullParameter(offer, "offer");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(onClickStreamEvent, "onClickStreamEvent");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-894190561);
        if ((i15 & 6) == 0) {
            i16 = i14;
            i17 = (interfaceC3048aMo12172C.mo12283y(i16) ? 4 : 2) | i15;
        } else {
            i16 = i14;
            i17 = i15;
        }
        if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(singleCardIdentifier) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(offer) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(onClickStreamEvent) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i15) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 131072 : 65536;
        }
        if ((74899 & i17) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-894190561, i17, -1, "com.eg.shareduicomponents.discovery.card.DiscoveryPropertyCard (DiscoveryPropertyCard.kt:33)");
            }
            interfaceC3048aMo12172C.mo12271u(240115382);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(240117046);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53434f1 interfaceC53434f12 = (InterfaceC53434f1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7573h = C2043r1.m7573h(modifier, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(240122725);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: zz1.b0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C88981g0.m279598o(interfaceC53434f12, interfaceC53434f1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierM7573h, (Function1) objMo12199O3);
            interfaceC3048aMo12172C.mo12271u(240128181);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(offer);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: zz1.c0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C88981g0.m279591h(offer, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM14150a, false, (Function1) objMo12199O4, 1, null);
            String str = "Discovery Card " + singleCardIdentifier;
            ComposableSize composableSize = new ComposableSize(m279596m(interfaceC53434f12), m279590g(interfaceC53434f1));
            interfaceC3048aMo12172C.mo12271u(240144666);
            int i18 = 57344 & i17;
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(offer) | (i18 == 16384);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function0() { // from class: zz1.d0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C88981g0.m279592i(offer, onClickStreamEvent);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C78233p.m245735z(modifierM241498f, str, composableSize, false, false, true, null, (Function0) objMo12199O5, 44, null), "Discovery Card " + singleCardIdentifier);
            EnumC68178c enumC68178c = EnumC68178c.f272728e;
            interfaceC3048aMo12172C.mo12271u(240154033);
            boolean zMo12203Q3 = ((i17 & 7168) == 2048) | (i18 == 16384) | interfaceC3048aMo12172C.mo12203Q(offer);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new Function0() { // from class: zz1.e0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C88981g0.m279593j(interaction, onClickStreamEvent, offer);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18436j.m46020j(false, modifierM15206a, (Function0) objMo12199O6, null, enumC68178c, false, false, false, null, null, C76975c.m241308e(950486497, true, new a(i16, singleCardIdentifier, offer, interaction, onClickStreamEvent), interfaceC3048aMo12172C, 54), interfaceC3048a2, 24582, 6, 1000);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zz1.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88981g0.m279594k(i14, singleCardIdentifier, offer, interaction, onClickStreamEvent, modifier, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final int m279590g(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: h */
    public static final Unit m279591h(CollectionTabbedCarouselTileFragment.Offer offer, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = offer.getDiscoveryIncentivesMediaTileFragment().getCardLink().getIncentivesActionLinkFragment().getAccessibility();
        if (accessibility != null) {
            C77035t.m241632d0(semantics, accessibility);
        }
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m279592i(CollectionTabbedCarouselTileFragment.Offer offer, Function1 function1) {
        m279600q(offer, function1);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m279593j(Function1 function1, Function1 function12, CollectionTabbedCarouselTileFragment.Offer offer) {
        m279599p(function1, function12, offer);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m279594k(int i14, String str, CollectionTabbedCarouselTileFragment.Offer offer, Function1 function1, Function1 function12, Modifier modifier, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279589f(i14, str, offer, function1, function12, modifier, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m279595l(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: m */
    public static final int m279596m(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: n */
    public static final void m279597n(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: o */
    public static final Unit m279598o(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m279597n(interfaceC53434f1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m279595l(interfaceC53434f12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m279599p(Function1<? super AbstractC7318s, Unit> function1, Function1<? super InterfaceC53526a, Unit> function12, CollectionTabbedCarouselTileFragment.Offer offer) {
        function1.invoke(new AbstractC7318s.j(C63526g.m197798m(offer.getDiscoveryIncentivesMediaTileFragment().getCardLink()), 0, 2, null));
        IncentivesActionLinkFragment.SelectedAnalytics selectedAnalytics = offer.getDiscoveryIncentivesMediaTileFragment().getCardLink().getIncentivesActionLinkFragment().getSelectedAnalytics();
        function12.invoke(new InterfaceC53526a.m(selectedAnalytics != null ? selectedAnalytics.getCollectionClickstreamAnalytics() : null));
    }

    /* renamed from: q */
    public static final void m279600q(CollectionTabbedCarouselTileFragment.Offer offer, Function1<? super InterfaceC53526a, Unit> function1) {
        IncentivesActionLinkFragment.PresentedAnalytics presentedAnalytics = offer.getDiscoveryIncentivesMediaTileFragment().getCardLink().getIncentivesActionLinkFragment().getPresentedAnalytics();
        function1.invoke(new InterfaceC53526a.l(presentedAnalytics != null ? presentedAnalytics.getCollectionClickstreamAnalytics() : null));
    }
}
