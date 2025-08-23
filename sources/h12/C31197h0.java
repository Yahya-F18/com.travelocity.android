package h12;

import android.content.res.Configuration;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.androidcommon.util.ScreenDimensionProvider;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21571b;
import db3.C21575f;
import g12.DipCardsTypes;
import g12.DipInfoSummaryCard;
import g12.DipPopularToDoCard;
import h12.C31197h0;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import sb3.EnumC68177b;
import sb3.EnumC68178c;

/* compiled from: DipCardContent.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001am\u0010\u000f\u001a\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u000528\u0010\u000e\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00060\bH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001am\u0010\u0012\u001a\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u000528\u0010\u000e\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00060\bH\u0003¢\u0006\u0004\b\u0012\u0010\u0010\u001au\u0010\u0015\u001a\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u000528\u0010\u000e\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00060\bH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001d\u0010\u0018\u001a\u00020\u00172\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"", "Lg12/a;", "tabContentToDisplay", "", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "Lkotlin/Function0;", "", "buttonAction", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "url", "Lke/l;", "analytics", "onCardAction", "p", "(Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "onButtonAction", "l", "", "isTabletLandscape", "h", "(Ljava/util/List;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Lh12/a;", "r", "(Ljava/util/List;)Lh12/a;", "engagement_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: h12.h0 */
/* loaded from: classes19.dex */
public final class C31197h0 {

    /* compiled from: DipCardContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: h12.h0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Cards f116868d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2035o1 f116869e;

        /* renamed from: f */
        public final /* synthetic */ Function2<String, ClientSideAnalytics, Unit> f116870f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Cards cards, InterfaceC2035o1 interfaceC2035o1, Function2<? super String, ? super ClientSideAnalytics, Unit> function2) {
            this.f116868d = cards;
            this.f116869e = interfaceC2035o1;
            this.f116870f = function2;
        }

        /* renamed from: h */
        public static final Unit m93013h(Function2 function2, DipInfoSummaryCard dipInfoSummaryCard) {
            function2.invoke(dipInfoSummaryCard.getDipCardAction(), dipInfoSummaryCard.getDipCardActionAnalytics());
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m93014g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1073939385, i14, -1, "com.eg.shareduicomponents.engagement.dip.ui.DipContentLandscapeDevices.<anonymous>.<anonymous>.<anonymous> (DipCardContent.kt:144)");
            }
            final DipInfoSummaryCard getThereOrVibesCard = this.f116868d.getGetThereOrVibesCard();
            if (getThereOrVibesCard != null) {
                InterfaceC2035o1 interfaceC2035o1 = this.f116869e;
                final Function2<String, ClientSideAnalytics, Unit> function2 = this.f116870f;
                EnumC68177b enumC68177b = EnumC68177b.f272713e;
                long jM13139i = Color.INSTANCE.m13139i();
                EnumC68178c enumC68178c = EnumC68178c.f272728e;
                Modifier modifierM7538e = InterfaceC2035o1.m7538e(interfaceC2035o1, Modifier.INSTANCE, 1.0f, false, 2, null);
                interfaceC3048a.mo12271u(1912135918);
                boolean zMo12268t = interfaceC3048a.mo12268t(function2) | interfaceC3048a.mo12203Q(getThereOrVibesCard);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: h12.g0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C31197h0.a.m93013h(function2, getThereOrVibesCard);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C31230y.m93084Y(getThereOrVibesCard, jM13139i, enumC68177b, enumC68178c, modifierM7538e, (Function0) objMo12199O, interfaceC3048a, 3504);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m93014g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DipCardContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: h12.h0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Cards f116871d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2035o1 f116872e;

        /* renamed from: f */
        public final /* synthetic */ Function2<String, ClientSideAnalytics, Unit> f116873f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Cards cards, InterfaceC2035o1 interfaceC2035o1, Function2<? super String, ? super ClientSideAnalytics, Unit> function2) {
            this.f116871d = cards;
            this.f116872e = interfaceC2035o1;
            this.f116873f = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m93016h(Function2 function2, DipInfoSummaryCard dipInfoSummaryCard) {
            function2.invoke(dipInfoSummaryCard.getDipCardAction(), dipInfoSummaryCard.getDipCardActionAnalytics());
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m93017g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(96816401, i14, -1, "com.eg.shareduicomponents.engagement.dip.ui.DipContentPortraitDevices.<anonymous>.<anonymous>.<anonymous> (DipCardContent.kt:72)");
            }
            final DipInfoSummaryCard getThereOrVibesCard = this.f116871d.getGetThereOrVibesCard();
            if (getThereOrVibesCard != null) {
                InterfaceC2035o1 interfaceC2035o1 = this.f116872e;
                final Function2<String, ClientSideAnalytics, Unit> function2 = this.f116873f;
                EnumC68177b enumC68177b = EnumC68177b.f272713e;
                long jM13139i = Color.INSTANCE.m13139i();
                EnumC68178c enumC68178c = EnumC68178c.f272728e;
                Modifier modifierM7538e = InterfaceC2035o1.m7538e(interfaceC2035o1, Modifier.INSTANCE, 1.0f, false, 2, null);
                interfaceC3048a.mo12271u(-1080799166);
                boolean zMo12268t = interfaceC3048a.mo12268t(function2) | interfaceC3048a.mo12203Q(getThereOrVibesCard);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: h12.i0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C31197h0.b.m93016h(function2, getThereOrVibesCard);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C31230y.m93084Y(getThereOrVibesCard, jM13139i, enumC68177b, enumC68178c, modifierM7538e, (Function0) objMo12199O, interfaceC3048a, 3504);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m93017g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: h */
    public static final void m93001h(final List<DipCardsTypes> list, final String str, final boolean z14, final Function0<Unit> function0, final Function2<? super String, ? super ClientSideAnalytics, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        List<DipCardsTypes> list2;
        int i15;
        C2038p1 c2038p1;
        Modifier.Companion companion;
        int i16;
        Cards cards;
        int i17;
        int i18;
        boolean z15;
        int i19;
        C18518c c18518c;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1843578721);
        if ((i14 & 6) == 0) {
            list2 = list;
            i15 = (interfaceC3048aMo12172C.mo12203Q(list2) ? 4 : 2) | i14;
        } else {
            list2 = list;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1843578721, i15, -1, "com.eg.shareduicomponents.engagement.dip.ui.DipContentLandscapeDevices (DipCardContent.kt:132)");
            }
            Cards cardsM93011r = m93011r(list2);
            float f14 = z14 ? 2.0f : 1.0f;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c2 = C18518c.f60317a;
            int i24 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(companion2, c18518c2.m48144E5(interfaceC3048aMo12172C, i24)), "dipCardLandscapeMode");
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            Modifier modifierM7555a = C2042r0.m7555a(companion2, EnumC2048t0.Max);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion3.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7555a);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2038p1 c2038p12 = C2038p1.f10238a;
            C21575f.m63405d(C21571b.m63344a(interfaceC3048aMo12172C, 0), C76975c.m241308e(1073939385, true, new a(cardsM93011r, c2038p12, function2), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            C2049t1.m7612a(C2043r1.m7557A(companion2, c18518c2.m48120B5(interfaceC3048aMo12172C, i24)), interfaceC3048aMo12172C, 0);
            int i25 = i15;
            final DipInfoSummaryCard weatherCard = cardsM93011r.getWeatherCard();
            interfaceC3048aMo12172C.mo12271u(-914262673);
            if (weatherCard == null) {
                cards = cardsM93011r;
                c2038p1 = c2038p12;
                i17 = i25;
                i16 = 57344;
                c18518c = c18518c2;
                i18 = i24;
                companion = companion2;
                z15 = true;
                i19 = Http2.INITIAL_MAX_FRAME_SIZE;
            } else {
                EnumC68177b enumC68177b = EnumC68177b.f272714f;
                boolean zM10476a = C2654u.m10476a(interfaceC3048aMo12172C, 0);
                Color.Companion companion5 = Color.INSTANCE;
                long jM13139i = zM10476a ? companion5.m13139i() : companion5.m13131a();
                EnumC68178c enumC68178c = EnumC68178c.f272727d;
                c2038p1 = c2038p12;
                Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion2, 1.0f, false, 2, null);
                companion = companion2;
                interfaceC3048aMo12172C.mo12271u(-674778309);
                i16 = 57344;
                boolean zMo12203Q = ((i25 & 57344) == 16384) | interfaceC3048aMo12172C.mo12203Q(weatherCard);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: h12.a0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C31197h0.m93002i(function2, weatherCard);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                Function0 function02 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                cards = cardsM93011r;
                i17 = i25;
                i18 = i24;
                z15 = true;
                i19 = Http2.INITIAL_MAX_FRAME_SIZE;
                c18518c = c18518c2;
                C31230y.m93084Y(weatherCard, jM13139i, enumC68177b, enumC68178c, modifierM7538e, function02, interfaceC3048aMo12172C, 3456);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
            final DipPopularToDoCard thingsToDoCard = cards.getThingsToDoCard();
            interfaceC3048aMo12172C.mo12271u(-914240324);
            if (thingsToDoCard != null) {
                Modifier modifierM7538e2 = InterfaceC2035o1.m7538e(c2038p1, companion, f14, false, 2, null);
                interfaceC3048aMo12172C.mo12271u(-674761509);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(thingsToDoCard) | ((i17 & i16) == i19 ? z15 : false);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: h12.b0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C31197h0.m93003j(function2, thingsToDoCard);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C31230y.m93081V(thingsToDoCard, modifierM7538e2, (Function0) objMo12199O2, interfaceC3048aMo12172C, 0, 0);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
            C31230y.m93114v(str, function0, interfaceC3048aMo12172C, ((i17 >> 3) & 14) | ((i17 >> 6) & 112));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: h12.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31197h0.m93004k(list, str, z14, function0, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m93002i(Function2 function2, DipInfoSummaryCard dipInfoSummaryCard) {
        function2.invoke(dipInfoSummaryCard.getDipCardAction(), dipInfoSummaryCard.getDipCardActionAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m93003j(Function2 function2, DipPopularToDoCard dipPopularToDoCard) {
        function2.invoke(dipPopularToDoCard.getDipCardAction(), dipPopularToDoCard.getDipCardActionAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m93004k(List list, String str, boolean z14, Function0 function0, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m93001h(list, str, z14, function0, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m93005l(final List<DipCardsTypes> list, final String str, final Function0<Unit> function0, final Function2<? super String, ? super ClientSideAnalytics, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        List<DipCardsTypes> list2;
        int i15;
        int i16;
        int i17;
        Modifier.Companion companion;
        Cards cards;
        C18518c c18518c;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1027530091);
        if ((i14 & 6) == 0) {
            list2 = list;
            i15 = (interfaceC3048aMo12172C.mo12203Q(list2) ? 4 : 2) | i14;
        } else {
            list2 = list;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1027530091, i15, -1, "com.eg.shareduicomponents.engagement.dip.ui.DipContentPortraitDevices (DipCardContent.kt:61)");
            }
            Cards cardsM93011r = m93011r(list2);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c2 = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(companion2, c18518c2.m48144E5(interfaceC3048aMo12172C, i18)), "dipCardPortraitMode");
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            Modifier modifierM7555a = C2042r0.m7555a(companion2, EnumC2048t0.Min);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion3.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7555a);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C21575f.m63405d(C21571b.m63344a(interfaceC3048aMo12172C, 0), C76975c.m241308e(96816401, true, new b(cardsM93011r, c2038p1, function2), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            C2049t1.m7612a(C2043r1.m7557A(companion2, c18518c2.m48120B5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
            final DipInfoSummaryCard weatherCard = cardsM93011r.getWeatherCard();
            interfaceC3048aMo12172C.mo12271u(-1649803069);
            if (weatherCard == null) {
                cards = cardsM93011r;
                i17 = i15;
                i16 = i18;
                companion = companion2;
                c18518c = c18518c2;
            } else {
                EnumC68177b enumC68177b = EnumC68177b.f272714f;
                long jM13139i = C2654u.m10476a(interfaceC3048aMo12172C, 0) ? Color.INSTANCE.m13139i() : Color.INSTANCE.m13131a();
                EnumC68178c enumC68178c = EnumC68178c.f272727d;
                i16 = i18;
                Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion2, 1.0f, false, 2, null);
                interfaceC3048aMo12172C.mo12271u(1058484367);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(weatherCard) | ((i15 & 7168) == 2048);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: h12.d0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C31197h0.m93006m(function2, weatherCard);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                i17 = i15;
                companion = companion2;
                cards = cardsM93011r;
                c18518c = c18518c2;
                C31230y.m93084Y(weatherCard, jM13139i, enumC68177b, enumC68178c, modifierM7538e, (Function0) objMo12199O, interfaceC3048aMo12172C, 3456);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            final DipPopularToDoCard thingsToDoCard = cards.getThingsToDoCard();
            interfaceC3048aMo12172C.mo12271u(1628964451);
            if (thingsToDoCard != null) {
                interfaceC3048aMo12172C.mo12271u(-1649779428);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(thingsToDoCard) | ((i17 & 7168) == 2048);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: h12.e0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C31197h0.m93007n(function2, thingsToDoCard);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C31230y.m93081V(thingsToDoCard, null, (Function0) objMo12199O2, interfaceC3048aMo12172C, 0, 2);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            C31230y.m93114v(str, function0, interfaceC3048aMo12172C, (i17 >> 3) & WebSocketProtocol.PAYLOAD_SHORT);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: h12.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31197h0.m93008o(list, str, function0, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m93006m(Function2 function2, DipInfoSummaryCard dipInfoSummaryCard) {
        function2.invoke(dipInfoSummaryCard.getDipCardAction(), dipInfoSummaryCard.getDipCardActionAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m93007n(Function2 function2, DipPopularToDoCard dipPopularToDoCard) {
        function2.invoke(dipPopularToDoCard.getDipCardAction(), dipPopularToDoCard.getDipCardActionAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m93008o(List list, String str, Function0 function0, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m93005l(list, str, function0, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m93009p(@NotNull List<DipCardsTypes> tabContentToDisplay, @NotNull String buttonText, @NotNull Function0<Unit> buttonAction, @NotNull Function2<? super String, ? super ClientSideAnalytics, Unit> onCardAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        List<DipCardsTypes> list;
        String str;
        Function2<? super String, ? super ClientSideAnalytics, Unit> function2;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(tabContentToDisplay, "tabContentToDisplay");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(buttonAction, "buttonAction");
        Intrinsics.checkNotNullParameter(onCardAction, "onCardAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(98692670);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tabContentToDisplay) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(buttonText) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(buttonAction) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCardAction) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            list = tabContentToDisplay;
            str = buttonText;
            function2 = onCardAction;
            function0 = buttonAction;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(98692670, i15, -1, "com.eg.shareduicomponents.engagement.dip.ui.DipDestinationsTabsContent (DipCardContent.kt:33)");
            }
            boolean z14 = C42759h.m134761m(C42759h.m134762p((float) ((Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp), C42759h.m134762p((float) ScreenDimensionProvider.APP_SHELL_EXPANDED_WIDTH_BREAKPOINT)) >= 0;
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-1021082111);
                int i16 = i15 & WebSocketProtocol.PAYLOAD_SHORT;
                int i17 = i15 << 3;
                list = tabContentToDisplay;
                str = buttonText;
                m93001h(list, str, z14, buttonAction, onCardAction, interfaceC3048aMo12172C, i16 | (i17 & 7168) | (i17 & 57344));
                function0 = buttonAction;
                function2 = onCardAction;
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                list = tabContentToDisplay;
                str = buttonText;
                function2 = onCardAction;
                function0 = buttonAction;
                interfaceC3048aMo12172C.mo12271u(-1020809931);
                m93005l(list, str, function0, function2, interfaceC3048aMo12172C, i15 & 8190);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final List<DipCardsTypes> list2 = list;
            final String str2 = str;
            final Function2<? super String, ? super ClientSideAnalytics, Unit> function22 = function2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: h12.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31197h0.m93010q(list2, str2, function0, function22, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m93010q(List list, String str, Function0 function0, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m93009p(list, str, function0, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Cards m93011r(List<DipCardsTypes> list) {
        Object next;
        Object next2;
        Object next3;
        List<DipCardsTypes> list2 = list;
        Iterator<T> it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            DipCardsTypes dipCardsTypes = (DipCardsTypes) next;
            DipInfoSummaryCard dipInfoSummaryCard = dipCardsTypes.getDipInfoSummaryCard();
            if (Intrinsics.m123810e(dipInfoSummaryCard != null ? dipInfoSummaryCard.getDipCardType() : null, "GET_THERE")) {
                break;
            }
            DipInfoSummaryCard dipInfoSummaryCard2 = dipCardsTypes.getDipInfoSummaryCard();
            if (Intrinsics.m123810e(dipInfoSummaryCard2 != null ? dipInfoSummaryCard2.getDipCardType() : null, "VIBES")) {
                break;
            }
        }
        DipCardsTypes dipCardsTypes2 = (DipCardsTypes) next;
        DipInfoSummaryCard dipInfoSummaryCard3 = dipCardsTypes2 != null ? dipCardsTypes2.getDipInfoSummaryCard() : null;
        Iterator<T> it4 = list2.iterator();
        while (true) {
            if (!it4.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it4.next();
            DipInfoSummaryCard dipInfoSummaryCard4 = ((DipCardsTypes) next2).getDipInfoSummaryCard();
            if (Intrinsics.m123810e(dipInfoSummaryCard4 != null ? dipInfoSummaryCard4.getDipCardType() : null, "WEATHER")) {
                break;
            }
        }
        DipCardsTypes dipCardsTypes3 = (DipCardsTypes) next2;
        DipInfoSummaryCard dipInfoSummaryCard5 = dipCardsTypes3 != null ? dipCardsTypes3.getDipInfoSummaryCard() : null;
        Iterator<T> it5 = list2.iterator();
        while (true) {
            if (!it5.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it5.next();
            DipPopularToDoCard dipPopularToDoCard = ((DipCardsTypes) next3).getDipPopularToDoCard();
            if (Intrinsics.m123810e(dipPopularToDoCard != null ? dipPopularToDoCard.getDipCardType() : null, "THINGS_TO_DO")) {
                break;
            }
        }
        DipCardsTypes dipCardsTypes4 = (DipCardsTypes) next3;
        return new Cards(dipInfoSummaryCard3, dipInfoSummaryCard5, dipCardsTypes4 != null ? dipCardsTypes4.getDipPopularToDoCard() : null);
    }
}
