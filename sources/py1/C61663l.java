package py1;

import android.content.res.Configuration;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21574e;
import io.ably.lib.transport.Defaults;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ly1.C45622e0;
import ly1.EnumC45615c;
import ly1.InterfaceC45644m0;
import ma3.C46540c;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import na3.CarouselFreeScrollVisibleItemStyle;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationGuidanceCarouselFragment;
import p183dn.DestinationGuidanceCarouselItemFragment;
import p307i2.C33529t;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p709wm.DestinationRecommendationGuidanceQuery;
import py1.C61663l;
import qr1.C62963h;
import rz2.C66903q;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vq1.C78226i;
import w12.EnumC78671a;
import xp1.C83574b;

/* compiled from: DestinationGuidanceCarouselContent.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a5\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001a-\u0010\u000e\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001aK\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00042\b\b\u0001\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u000f\u0010\u001a\u001a\u00020\u0019H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u000f\u0010\u001c\u001a\u00020\u0019H\u0003¢\u0006\u0004\b\u001c\u0010\u001b\u001a\u000f\u0010\u001d\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u000f\u0010 \u001a\u00020\u001fH\u0001¢\u0006\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lwm/e$e;", "data", "Lly1/m0;", "linkClickListener", "", "accessibilityButton", "Lkotlin/Function0;", "", "onClickBannerAction", "p", "(Lwm/e$e;Lly1/m0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "Ldn/q1$b;", "carouselItems", "i", "(Ljava/util/List;Lly1/m0;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "categoryName", "", "iconRes", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lke/l;", "analytics", "onItemClicked", "k", "(Ljava/lang/String;ILjava/lang/String;Lke/l;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/graphics/Color;", "t", "(Landroidx/compose/runtime/a;I)J", "u", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/runtime/a;I)I", "", "w", "(Landroidx/compose/runtime/a;I)Z", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: py1.l */
/* loaded from: classes18.dex */
public final class C61663l {

    /* compiled from: DestinationGuidanceCarouselContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: py1.l$a */
    public static final class a implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<DestinationGuidanceCarouselFragment.Item> f245253d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC45644m0 f245254e;

        /* renamed from: f */
        public final /* synthetic */ String f245255f;

        public a(List<DestinationGuidanceCarouselFragment.Item> list, InterfaceC45644m0 interfaceC45644m0, String str) {
            this.f245253d = list;
            this.f245254e = interfaceC45644m0;
            this.f245255f = str;
        }

        /* renamed from: h */
        public static final Unit m192389h(DestinationGuidanceCarouselFragment.Item item, InterfaceC74590v interfaceC74590v, InterfaceC45644m0 interfaceC45644m0) {
            DestinationGuidanceCarouselItemFragment.Action actionM143735o = C45622e0.m143735o(item);
            if (actionM143735o != null) {
                C45622e0.m143643B1(interfaceC74590v, C45622e0.m143741q(actionM143735o));
                String strM143691Z = C45622e0.m143691Z(actionM143735o);
                if (strM143691Z != null) {
                    interfaceC45644m0.onLinkClicked(EnumC45615c.INSTANCE.m143614a(actionM143735o.getUiLinkAction().getTarget()), strM143691Z);
                }
            }
            String strM143712g0 = C45622e0.m143712g0(item);
            if (strM143712g0 == null) {
                strM143712g0 = "";
            }
            InterfaceC74590v.a.m234668b(interfaceC74590v, C61676y.m192432v(strM143712g0), null, 2, null);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m192390g(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1801298417, i15, -1, "com.eg.shareduicomponents.destination.guidance.ChatGPTCarousel.<anonymous> (DestinationGuidanceCarouselContent.kt:154)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
            final DestinationGuidanceCarouselFragment.Item item = this.f245253d.get(i14);
            String strM143721j0 = C45622e0.m143721j0(item);
            interfaceC3048a.mo12271u(1517912693);
            Integer numM195972m = strM143721j0 == null ? null : C62963h.m195972m(strM143721j0, "icon__", interfaceC3048a, 48, 0);
            interfaceC3048a.mo12262r();
            if (numM195972m != null) {
                final InterfaceC45644m0 interfaceC45644m0 = this.f245254e;
                String str = this.f245255f;
                int iIntValue = numM195972m.intValue();
                String strM143712g0 = C45622e0.m143712g0(item);
                if (strM143712g0 == null) {
                    strM143712g0 = "";
                }
                String str2 = strM143712g0;
                String strM143703d0 = C45622e0.m143703d0(item);
                ClientSideAnalytics clientSideAnalyticsM143706e0 = C45622e0.m143706e0(item);
                interfaceC3048a.mo12271u(-210581395);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(item) | interfaceC3048a.mo12203Q(tracking) | interfaceC3048a.mo12203Q(interfaceC45644m0);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: py1.k
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C61663l.a.m192389h(item, tracking, interfaceC45644m0);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C61663l.m192375k(str2, iIntValue, strM143703d0, clientSideAnalyticsM143706e0, (Function0) objMo12199O, str, interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m192390g(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: i */
    public static final void m192373i(@NotNull final List<DestinationGuidanceCarouselFragment.Item> carouselItems, @NotNull final InterfaceC45644m0 linkClickListener, @NotNull final String accessibilityButton, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(carouselItems, "carouselItems");
        Intrinsics.checkNotNullParameter(linkClickListener, "linkClickListener");
        Intrinsics.checkNotNullParameter(accessibilityButton, "accessibilityButton");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(803319016);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(carouselItems) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(linkClickListener) : interfaceC3048aMo12172C.mo12203Q(linkClickListener) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(accessibilityButton) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(803319016, i15, -1, "com.eg.shareduicomponents.destination.guidance.ChatGPTCarousel (DestinationGuidanceCarouselContent.kt:140)");
            }
            int iM192386v = m192386v(interfaceC3048aMo12172C, 0);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C46540c.m146582g(carouselItems.size(), C3519q2.m15206a(C1998d1.m7350m(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), "DestinationGuidanceCarousel"), null, null, new CarouselFreeScrollVisibleItemStyle(iM192386v, iM192386v, iM192386v + 1), null, null, null, false, false, null, null, null, null, C76975c.m241308e(1801298417, true, new a(carouselItems, linkClickListener, accessibilityButton), interfaceC3048aMo12172C, 54), interfaceC3048a2, CarouselFreeScrollVisibleItemStyle.f216068d << 12, 24576, 16364);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: py1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61663l.m192374j(carouselItems, linkClickListener, accessibilityButton, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m192374j(List list, InterfaceC45644m0 interfaceC45644m0, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m192373i(list, interfaceC45644m0, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m192375k(@NotNull final String categoryName, final int i14, final String str, final ClientSideAnalytics clientSideAnalytics, @NotNull final Function0<Unit> onItemClicked, @NotNull final String accessibilityButton, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        long jM192384t;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(onItemClicked, "onItemClicked");
        Intrinsics.checkNotNullParameter(accessibilityButton, "accessibilityButton");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1706669573);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(categoryName) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onItemClicked) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(accessibilityButton) ? 131072 : 65536;
        }
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1706669573, i16, -1, "com.eg.shareduicomponents.destination.guidance.ChatGPTCategoryItem (DestinationGuidanceCarouselContent.kt:190)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Modifier.Companion companion = Modifier.INSTANCE;
            int i17 = i16;
            Modifier modifierM8471d = C2258n.m8471d(C3519q2.m15206a(companion, "DestinationGuidanceCarouselItem"), false, null, null, onItemClicked, 7, null);
            Modifier modifierThen = null;
            String referrerId = clientSideAnalytics != null ? clientSideAnalytics.getReferrerId() : null;
            if (referrerId == null) {
                referrerId = "";
            }
            String str2 = referrerId;
            interfaceC3048aMo12172C.mo12271u(643911979);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: py1.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C61663l.m192376l(clientSideAnalytics, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245677h = C78226i.m245677h(modifierM8471d, str2, false, false, (Function0) objMo12199O, 6, null);
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            interfaceC3048aMo12172C.mo12271u(643919238);
            if (str != null) {
                interfaceC3048aMo12172C.mo12271u(901465487);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                if (objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: py1.h
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C61663l.m192377m((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241497e = C77028m.m241497e(companion, true, (Function1) objMo12199O2);
                interfaceC3048aMo12172C.mo12271u(901467101);
                boolean z14 = ((i17 & 896) == 256) | ((458752 & i17) == 131072);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O3 == companion2.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: py1.i
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C61663l.m192378n(str, accessibilityButton, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                modifierThen = modifierM245677h.then(C77028m.m241495c(modifierM241497e, (Function1) objMo12199O3));
            }
            interfaceC3048aMo12172C.mo12262r();
            if (modifierThen != null) {
                modifierM245677h = modifierThen;
            }
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, bVarM12804g, interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM245677h);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            if (C61676y.m192430t(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(901477600);
                jM192384t = m192385u(interfaceC3048aMo12172C, 0);
            } else {
                interfaceC3048aMo12172C.mo12271u(901478395);
                jM192384t = m192384t(interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            long j14 = jM192384t;
            long jM11283i = C21574e.f74567a.m63399a(interfaceC3048aMo12172C, C21574e.f74568b).m11283i();
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C83574b.m263427b(null, null, j14, jM11283i, c18518c.m48484v4(interfaceC3048aMo12172C, i18), c18518c.m48247R4(interfaceC3048aMo12172C, i18), null, i14, null, interfaceC3048aMo12172C, (i17 << 18) & 29360128, 323);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48517z5(interfaceC3048a2, i18)), interfaceC3048a2, 0);
            C18465v0.m46468a(categoryName, new AbstractC52073a.b(EnumC52076d.f208149f, null, 0, null, 14, null), null, C33529t.INSTANCE.m99605c(), 1, null, interfaceC3048a2, (i17 & 14) | 27648 | (AbstractC52073a.b.f208126f << 3), 36);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: py1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61663l.m192379o(categoryName, i14, str, clientSideAnalytics, onItemClicked, accessibilityButton, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m192376l(ClientSideAnalytics clientSideAnalytics, InterfaceC74590v interfaceC74590v) {
        if (clientSideAnalytics != null) {
            C45622e0.m143643B1(interfaceC74590v, clientSideAnalytics);
        }
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m192377m(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m192378n(String str, String str2, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str + " " + str2);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m192379o(String str, int i14, String str2, ClientSideAnalytics clientSideAnalytics, Function0 function0, String str3, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m192375k(str, i14, str2, clientSideAnalytics, function0, str3, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m192380p(@NotNull final DestinationRecommendationGuidanceQuery.RecommendationCarousel data, @NotNull final InterfaceC45644m0 linkClickListener, @NotNull final String accessibilityButton, @NotNull final Function0<Unit> onClickBannerAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(linkClickListener, "linkClickListener");
        Intrinsics.checkNotNullParameter(accessibilityButton, "accessibilityButton");
        Intrinsics.checkNotNullParameter(onClickBannerAction, "onClickBannerAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-846533787);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(linkClickListener) : interfaceC3048aMo12172C.mo12203Q(linkClickListener) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(accessibilityButton) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClickBannerAction) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-846533787, i16, -1, "com.eg.shareduicomponents.destination.guidance.DestinationGuidanceCarouselContainer (DestinationGuidanceCarouselContent.kt:72)");
            }
            List<DestinationGuidanceCarouselFragment.Item> listM143647D = C45622e0.m143647D(data);
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            if (m192387w(interfaceC3048aMo12172C, 0) && !listM143647D.isEmpty()) {
                final ClientSideAnalytics clientSideAnalytics = data.getAnalytics().getClientSideAnalytics();
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(companion, "DestinationGuidanceContainer");
                String referrerId = clientSideAnalytics.getReferrerId();
                interfaceC3048aMo12172C.mo12271u(-2125700484);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: py1.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C61663l.m192381q(tracking, clientSideAnalytics);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM245677h = C78226i.m245677h(modifierM15206a, referrerId, false, false, (Function0) objMo12199O, 6, null);
                interfaceC3048aMo12172C.mo12271u(-2125696992);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(data);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: py1.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C61663l.m192382r(data, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241497e = C77028m.m241497e(modifierM245677h, true, (Function1) objMo12199O2);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241497e);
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
                interfaceC3048aMo12172C.mo12271u(-1242874081);
                if (C61676y.m192430t(interfaceC3048aMo12172C, 0)) {
                    C18518c c18518c = C18518c.f60317a;
                    int i17 = C18518c.f60318b;
                    C61676y.m192414d(C1998d1.m7349l(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i17), c18518c.m48128C5(interfaceC3048aMo12172C, i17)), true, onClickBannerAction, interfaceC3048aMo12172C, ((i16 >> 3) & 896) | 48, 0);
                    m192373i(listM143647D, linkClickListener, accessibilityButton, interfaceC3048aMo12172C, i16 & 1008);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48493w5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: py1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61663l.m192383s(data, linkClickListener, accessibilityButton, onClickBannerAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m192381q(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics) {
        C45622e0.m143643B1(interfaceC74590v, clientSideAnalytics);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m192382r(DestinationRecommendationGuidanceQuery.RecommendationCarousel recommendationCarousel, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, recommendationCarousel.getAccessibility());
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m192383s(DestinationRecommendationGuidanceQuery.RecommendationCarousel recommendationCarousel, InterfaceC45644m0 interfaceC45644m0, String str, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m192380p(recommendationCarousel, interfaceC45644m0, str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final long m192384t(InterfaceC3048a interfaceC3048a, int i14) {
        long jM47401Zg;
        interfaceC3048a.mo12271u(951798458);
        if (C3049b.m12463J()) {
            C3049b.m12472S(951798458, i14, -1, "com.eg.shareduicomponents.destination.guidance.getIconColor (DestinationGuidanceCarouselContent.kt:231)");
        }
        if (C2654u.m10476a(interfaceC3048a, 0)) {
            interfaceC3048a.mo12271u(384552008);
            jM47401Zg = C18516a.f60310a.m47337X4(interfaceC3048a, C18516a.f60311b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(384605607);
            jM47401Zg = C18516a.f60310a.m47401Zg(interfaceC3048a, C18516a.f60311b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47401Zg;
    }

    /* renamed from: u */
    public static final long m192385u(InterfaceC3048a interfaceC3048a, int i14) {
        long jM47912sn;
        interfaceC3048a.mo12271u(-1977422286);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1977422286, i14, -1, "com.eg.shareduicomponents.destination.guidance.getIconColorRomie (DestinationGuidanceCarouselContent.kt:240)");
        }
        if (C2654u.m10476a(interfaceC3048a, 0)) {
            interfaceC3048a.mo12271u(1194730576);
            jM47912sn = C18516a.f60310a.m47337X4(interfaceC3048a, C18516a.f60311b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1194784423);
            jM47912sn = C18516a.f60310a.m47912sn(interfaceC3048a, C18516a.f60311b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47912sn;
    }

    /* renamed from: v */
    public static final int m192386v(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-562354330);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-562354330, i14, -1, "com.eg.shareduicomponents.destination.guidance.getProperNumberOfIcons (DestinationGuidanceCarouselContent.kt:249)");
        }
        float fM134762p = C42759h.m134762p(((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp);
        int i15 = C42759h.m134761m(fM134762p, C42759h.m134762p((float) 390)) > 0 ? 4 : C42759h.m134761m(fM134762p, C42759h.m134762p((float) 300)) > 0 ? 3 : 2;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return i15;
    }

    /* renamed from: w */
    public static final boolean m192387w(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-457279728);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-457279728, i14, -1, "com.eg.shareduicomponents.destination.guidance.isVariantOfDestinationGuidanceChatGPT (DestinationGuidanceCarouselContent.kt:260)");
        }
        boolean zIsVariant1 = ((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M())).resolveExperimentAndLogCompose(EnumC78671a.f322416L.getId(), interfaceC3048a, AbstractC74583o.$stable << 3).isVariant1();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return zIsVariant1;
    }
}
