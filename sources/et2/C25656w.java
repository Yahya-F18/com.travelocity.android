package et2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import d50.SharedUIAndroid_BabyQuipCarouselQuery;
import et2.C25656w;
import f50.TripsUIBabyQuipCarouselButton;
import ge.EgdsHeading;
import i50.TripsUIMessagingLinkActionCard;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jb3.C36375d;
import k50.TripsUIClickstreamAnalytics;
import k50.TripsUIEGClickstreamEvent;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma3.C46540c;
import md0.um0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import na3.AbstractC53901a;
import na3.CarouselFreeScrollVisibleItemStyle;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qq1.C62931l;
import rz2.C66903q;
import t50.TripsUIButton;
import t50.TripsUILinkActionButton;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import wt2.InterfaceC80868c;
import wv2.C80982o;
import wv2.C80987t;
import wv2.TripsUIThirdPartyConsentSheetData;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: BabyQuipCarousel.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aE\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a1\u0010\u0014\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\b0\u0010H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a1\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\b0\u0010H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a?\u0010 \u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00162\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Luz2/d;", "Ld50/a$e;", "state", "Lkotlin/Function1;", "Lwt2/c;", "", "navAction", "p", "(Landroidx/compose/ui/Modifier;Ln0/d3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ld50/a$a;", "babyQuipCarousel", "r", "(Landroidx/compose/ui/Modifier;Ld50/a$a;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function2;", "", "Lwv2/s;", "onClick", "H", "(Ld50/a$a;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "", "header", "A", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Ld50/a$f;", "exploreButton", "w", "(Ld50/a$f;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Lt50/f3;", "accessibilityText", "C", "(Landroidx/compose/ui/Modifier;Lt50/f3;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: et2.w */
/* loaded from: classes2.dex */
public final class C25656w {

    /* compiled from: BabyQuipCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: et2.w$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUIThirdPartyConsentSheetData f92748d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f92749e;

        public a(TripsUIThirdPartyConsentSheetData tripsUIThirdPartyConsentSheetData, Function0<Unit> function0) {
            this.f92748d = tripsUIThirdPartyConsentSheetData;
            this.f92749e = function0;
        }

        /* renamed from: a */
        public final void m76274a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(807918797, i14, -1, "com.eg.shareduicomponents.trips.babyquip.BabyQuipCarouselSuccess.<anonymous>.<anonymous>.<anonymous> (BabyQuipCarousel.kt:138)");
            }
            C80982o.m256149A(null, this.f92748d, this.f92749e, null, interfaceC3048a, 0, 9);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m76274a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BabyQuipCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: et2.w$b */
    public static final class b implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<BabyQuipCarouselCardData> f92750d;

        /* renamed from: e */
        public final /* synthetic */ Function2<Boolean, TripsUIThirdPartyConsentSheetData, Unit> f92751e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f92752f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<BabyQuipCarouselCardData> list, Function2<? super Boolean, ? super TripsUIThirdPartyConsentSheetData, Unit> function2, InterfaceC74590v interfaceC74590v) {
            this.f92750d = list;
            this.f92751e = function2;
            this.f92752f = interfaceC74590v;
        }

        /* renamed from: h */
        public static final Unit m76276h(Function2 function2, InterfaceC74590v interfaceC74590v, BabyQuipCarouselCardData item) {
            Intrinsics.checkNotNullParameter(item, "item");
            function2.invoke(Boolean.TRUE, C80987t.m256201a(item.getConsentSheet()));
            interfaceC74590v.track(C25634h0.m76216b(item.getAnalytics().getClickstreamEvent().getTripsUIEGClickstreamEvent()), item.getAnalytics().getPayload());
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m76277g(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1641815857, i15, -1, "com.eg.shareduicomponents.trips.babyquip.BabyQuipSuccessCarousel.<anonymous> (BabyQuipCarousel.kt:191)");
            }
            BabyQuipCarouselCardData babyQuipCarouselCardData = this.f92750d.get(i14);
            interfaceC3048a.mo12271u(-1066115185);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f92751e) | interfaceC3048a.mo12203Q(this.f92752f);
            final Function2<Boolean, TripsUIThirdPartyConsentSheetData, Unit> function2 = this.f92751e;
            final InterfaceC74590v interfaceC74590v = this.f92752f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: et2.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C25656w.b.m76276h(function2, interfaceC74590v, (BabyQuipCarouselCardData) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C25627e.m76181e(null, babyQuipCarouselCardData, i14, (Function1) objMo12199O, interfaceC3048a, (i15 << 3) & 896, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m76277g(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m76238A(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1448377160);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1448377160, i15, -1, "com.eg.shareduicomponents.trips.babyquip.BabyQuipCarouselSuccessHeader (BabyQuipCarousel.kt:210)");
            }
            C62931l.m195906b(C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "BabyQuipCarouselHeader"), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), new EgdsHeading(str, um0.f202304k), null, null, 0, interfaceC3048aMo12172C, 0, 28);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: et2.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25656w.m76239B(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m76239B(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m76238A(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m76240C(Modifier modifier, @NotNull final TripsUILinkActionButton exploreButton, final String str, @NotNull final Function1<? super Boolean, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(exploreButton, "exploreButton");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1662656167);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(exploreButton) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1662656167, i16, -1, "com.eg.shareduicomponents.trips.babyquip.BabyQuipExploreButton (BabyQuipCarousel.kt:268)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(1805096256);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(exploreButton) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: et2.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C25656w.m76241D(exploreButton, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167429i((Function0) objMo12199O, interfaceC3048aMo12172C, 0);
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Secondary(EnumC82438h.f340253g), new AbstractC82436f.Leading(C18515R.drawable.icon__open_in_new, null, 2, null), exploreButton.getButton().getTripsUIButton().getPrimary(), false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
            interfaceC3048aMo12172C.mo12271u(1805118938);
            boolean zMo12203Q2 = ((i16 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(exploreButton) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: et2.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C25656w.m76242E(onClick, exploreButton, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(C3519q2.m15206a(modifier3, "BabyQuipCarouselExploreButton"), 0.0f, 1, null), 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            interfaceC3048aMo12172C.mo12271u(1805140240);
            boolean z14 = (i16 & 896) == 256;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: et2.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C25656w.m76243F(str, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, function0, C77028m.m241495c(modifierM7352o, (Function1) objMo12199O3), null, interfaceC3048aMo12172C, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: et2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25656w.m76244G(modifier3, exploreButton, str, onClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m76241D(TripsUILinkActionButton tripsUILinkActionButton, InterfaceC74590v interfaceC74590v) {
        TripsUIClickstreamAnalytics.ClickstreamEvent clickstreamEvent;
        TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent;
        TripsUIButton.ClickstreamAnalytics clickstreamAnalytics = tripsUILinkActionButton.getButton().getTripsUIButton().getClickstreamAnalytics();
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics = clickstreamAnalytics != null ? clickstreamAnalytics.getTripsUIClickstreamAnalytics() : null;
        if (tripsUIClickstreamAnalytics != null && (clickstreamEvent = tripsUIClickstreamAnalytics.getClickstreamEvent()) != null && (tripsUIEGClickstreamEvent = clickstreamEvent.getTripsUIEGClickstreamEvent()) != null) {
            interfaceC74590v.track(C25634h0.m76218d(tripsUIEGClickstreamEvent), tripsUIClickstreamAnalytics.getPayload());
        }
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m76242E(Function1 function1, TripsUILinkActionButton tripsUILinkActionButton, InterfaceC74590v interfaceC74590v) {
        function1.invoke(Boolean.TRUE);
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics = tripsUILinkActionButton.getLinkAction().getTripsUiLinkAction().getAnalytics().getTripsUIClickstreamAnalytics();
        interfaceC74590v.track(C25634h0.m76219e(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent()), tripsUIClickstreamAnalytics.getPayload());
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m76243F(String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
        if (str != null) {
            C77035t.m241632d0(clearAndSetSemantics, str);
        }
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m76244G(Modifier modifier, TripsUILinkActionButton tripsUILinkActionButton, String str, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m76240C(modifier, tripsUILinkActionButton, str, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m76245H(final SharedUIAndroid_BabyQuipCarouselQuery.BabyQuipCarousel babyQuipCarousel, final Function2<? super Boolean, ? super TripsUIThirdPartyConsentSheetData, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1543320179);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(babyQuipCarousel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1543320179, i15, -1, "com.eg.shareduicomponents.trips.babyquip.BabyQuipSuccessCarousel (BabyQuipCarousel.kt:156)");
            }
            LazyListState lazyListStateM7737c = C2079a0.m7737c(0, 0, interfaceC3048aMo12172C, 6, 2);
            List<SharedUIAndroid_BabyQuipCarouselQuery.Item> listM62451b = babyQuipCarousel.getCategoriesCarousel().m62451b();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM62451b, 10));
            Iterator<T> it = listM62451b.iterator();
            while (it.hasNext()) {
                arrayList.add(C25631g.m76193a(((SharedUIAndroid_BabyQuipCarouselQuery.Item) it.next()).getTripsUIBabyQuipCarouselItem()));
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            if (arrayList.isEmpty()) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048aMo12172C.mo12271u(2135448960);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(babyQuipCarousel) | interfaceC3048aMo12172C.mo12203Q(tracking);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: et2.r
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C25656w.m76246I(babyQuipCarousel, tracking);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167429i((Function0) objMo12199O, interfaceC3048aMo12172C, 0);
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "BabyQuipCarouselView");
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C46540c.m146582g(arrayList.size(), C36375d.m108759f(modifierM15206a, c18518c.m48216N5(interfaceC3048aMo12172C, i16), interfaceC3048aMo12172C, 6), lazyListStateM7737c, null, new CarouselFreeScrollVisibleItemStyle(2, 3, 4), null, new AbstractC53901a.a(c18518c.m48216N5(interfaceC3048aMo12172C, i16), null), null, false, false, null, null, null, null, C76975c.m241308e(1641815857, true, new b(arrayList, function2, tracking), interfaceC3048aMo12172C, 54), interfaceC3048a2, (CarouselFreeScrollVisibleItemStyle.f216068d << 12) | 100663296 | (AbstractC53901a.a.f216054e << 18), 24576, 16040);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: et2.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25656w.m76247J(babyQuipCarousel, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m76246I(SharedUIAndroid_BabyQuipCarouselQuery.BabyQuipCarousel babyQuipCarousel, InterfaceC74590v interfaceC74590v) {
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics = babyQuipCarousel.getCategoriesCarousel().getCarousel().getTripsUICarousel().getAnalytics().getTripsUIClickstreamAnalytics();
        interfaceC74590v.track(C25634h0.m76217c(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent()), tripsUIClickstreamAnalytics.getPayload());
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m76247J(SharedUIAndroid_BabyQuipCarouselQuery.BabyQuipCarousel babyQuipCarousel, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m76245H(babyQuipCarousel, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m76263p(Modifier modifier, @NotNull final InterfaceC53426d3<? extends AbstractC76863d<SharedUIAndroid_BabyQuipCarouselQuery.Data>> state, Function1<? super InterfaceC80868c, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        SharedUIAndroid_BabyQuipCarouselQuery.BabyQuipCarousel babyQuipCarousel;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(785725902);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(state) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if ((i15 & 4) != 0) {
                function1 = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(785725902, i16, -1, "com.eg.shareduicomponents.trips.babyquip.BabyQuipCarousel (BabyQuipCarousel.kt:70)");
            }
            AbstractC76863d<SharedUIAndroid_BabyQuipCarouselQuery.Data> value = state.getValue();
            if ((value instanceof AbstractC76863d.Success) && (babyQuipCarousel = ((SharedUIAndroid_BabyQuipCarouselQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getBabyQuipCarousel()) != null) {
                m76265r(modifier, babyQuipCarousel, interfaceC3048aMo12172C, i16 & 14);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        final Function1<? super InterfaceC80868c, Unit> function12 = function1;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: et2.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25656w.m76264q(modifier2, state, function12, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m76264q(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m76263p(modifier, interfaceC53426d3, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m76265r(@NotNull final Modifier modifier, @NotNull final SharedUIAndroid_BabyQuipCarouselQuery.BabyQuipCarousel babyQuipCarousel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        TripsUIThirdPartyConsentSheetData tripsUIThirdPartyConsentSheetData;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(babyQuipCarousel, "babyQuipCarousel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2141987854);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(babyQuipCarousel) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2141987854, i16, -1, "com.eg.shareduicomponents.trips.babyquip.BabyQuipCarouselSuccess (BabyQuipCarousel.kt:88)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "BabyQuipRecommendationsView");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7421b(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 54);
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
            m76238A(babyQuipCarousel.getPrimary(), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(2126666324);
            List<String> listM62447d = babyQuipCarousel.m62447d();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM62447d, 10));
            Iterator<T> it = listM62447d.iterator();
            while (it.hasNext()) {
                ArrayList arrayList2 = arrayList;
                C18465v0.m46468a((String) it.next(), new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null), C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                arrayList2.add(Unit.f159932a);
                arrayList = arrayList2;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(2126676342);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(2126678457);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(2126682694);
            final C20475j c20475j = new C20475j();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(2126686156);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new Function2() { // from class: et2.h
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C25656w.m76268u(interfaceC53449i1, interfaceC53449i12, ((Boolean) obj).booleanValue(), (TripsUIThirdPartyConsentSheetData) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            m76245H(babyQuipCarousel, (Function2) objMo12199O3, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 48);
            SharedUIAndroid_BabyQuipCarouselQuery.ExploreButton exploreButton = babyQuipCarousel.getExploreButton();
            interfaceC3048aMo12172C.mo12271u(2126691814);
            if (exploreButton != null) {
                interfaceC3048aMo12172C.mo12271u(424366103);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O4 == companion2.m12453a()) {
                    objMo12199O4 = new Function2() { // from class: et2.n
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C25656w.m76266s(interfaceC53449i1, interfaceC53449i12, ((Boolean) obj).booleanValue(), (TripsUIThirdPartyConsentSheetData) obj2);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                m76270w(exploreButton, (Function2) objMo12199O4, interfaceC3048aMo12172C, 48);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(2126701237);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c20475j);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O5 == companion2.m12453a()) {
                objMo12199O5 = new Function0() { // from class: et2.o
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C25656w.m76267t(interfaceC53449i1, c20475j);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            Function0 function0 = (Function0) objMo12199O5;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(2126705110);
            if (((Boolean) interfaceC53449i1.getValue()).booleanValue() && (tripsUIThirdPartyConsentSheetData = (TripsUIThirdPartyConsentSheetData) interfaceC53449i12.getValue()) != null) {
                C20475j.m59705i(c20475j, new BottomSheetDialogData(function0, C76975c.m241308e(807918797, true, new a(tripsUIThirdPartyConsentSheetData, function0), interfaceC3048aMo12172C, 54), 0, 4, null), false, false, 6, null);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: et2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25656w.m76269v(modifier, babyQuipCarousel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m76266s(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, boolean z14, TripsUIThirdPartyConsentSheetData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
        interfaceC53449i12.setValue(data);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m76267t(InterfaceC53449i1 interfaceC53449i1, C20475j c20475j) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        c20475j.m59708g();
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m76268u(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, boolean z14, TripsUIThirdPartyConsentSheetData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
        interfaceC53449i12.setValue(data);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m76269v(Modifier modifier, SharedUIAndroid_BabyQuipCarouselQuery.BabyQuipCarousel babyQuipCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m76265r(modifier, babyQuipCarousel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m76270w(@NotNull final SharedUIAndroid_BabyQuipCarouselQuery.ExploreButton exploreButton, @NotNull final Function2<? super Boolean, ? super TripsUIThirdPartyConsentSheetData, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(exploreButton, "exploreButton");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1865323500);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(exploreButton) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1865323500, i15, -1, "com.eg.shareduicomponents.trips.babyquip.BabyQuipCarouselSuccessExploreButton (BabyQuipCarousel.kt:228)");
            }
            String strM76215a = C25634h0.m76215a(exploreButton);
            TripsUIBabyQuipCarouselButton.Action action = exploreButton.getTripsUIBabyQuipCarouselButton().getAction();
            String str = action.get__typename();
            if (Intrinsics.m123810e(str, "TripsUIMessagingLinkActionCard")) {
                interfaceC3048aMo12172C.mo12271u(537137580);
                TripsUIBabyQuipCarouselButton.OnTripsUIMessagingLinkActionCard onTripsUIMessagingLinkActionCard = action.getOnTripsUIMessagingLinkActionCard();
                TripsUIMessagingLinkActionCard tripsUIMessagingLinkActionCard = onTripsUIMessagingLinkActionCard != null ? onTripsUIMessagingLinkActionCard.getTripsUIMessagingLinkActionCard() : null;
                if (tripsUIMessagingLinkActionCard != null) {
                    interfaceC3048aMo12172C.mo12271u(923334091);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(exploreButton) | ((i15 & 112) == 32);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: et2.u
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C25656w.m76271x(onClick, exploreButton, ((Boolean) obj).booleanValue());
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C25632g0.m76202i(null, tripsUIMessagingLinkActionCard, strM76215a, (Function1) objMo12199O, interfaceC3048aMo12172C, 0, 1);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (Intrinsics.m123810e(str, "TripsUILinkActionButton")) {
                interfaceC3048aMo12172C.mo12271u(537725278);
                TripsUIBabyQuipCarouselButton.OnTripsUILinkActionButton onTripsUILinkActionButton = action.getOnTripsUILinkActionButton();
                TripsUILinkActionButton tripsUILinkActionButton = onTripsUILinkActionButton != null ? onTripsUILinkActionButton.getTripsUILinkActionButton() : null;
                if (tripsUILinkActionButton != null) {
                    interfaceC3048aMo12172C.mo12271u(923352491);
                    boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(exploreButton) | ((i15 & 112) == 32);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: et2.v
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C25656w.m76272y(onClick, exploreButton, ((Boolean) obj).booleanValue());
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    m76240C(null, tripsUILinkActionButton, strM76215a, (Function1) objMo12199O2, interfaceC3048aMo12172C, 0, 1);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(538258385);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: et2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25656w.m76273z(exploreButton, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m76271x(Function2 function2, SharedUIAndroid_BabyQuipCarouselQuery.ExploreButton exploreButton, boolean z14) {
        function2.invoke(Boolean.TRUE, C80987t.m256201a(exploreButton.getTripsUIBabyQuipCarouselButton().getConsentSheet().getTripsUIThirdPartyConsentSheet()));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m76272y(Function2 function2, SharedUIAndroid_BabyQuipCarouselQuery.ExploreButton exploreButton, boolean z14) {
        function2.invoke(Boolean.TRUE, C80987t.m256201a(exploreButton.getTripsUIBabyQuipCarouselButton().getConsentSheet().getTripsUIThirdPartyConsentSheet()));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m76273z(SharedUIAndroid_BabyQuipCarouselQuery.ExploreButton exploreButton, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m76270w(exploreButton, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
