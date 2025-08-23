package com.p063eg.shareduicomponents.destination.besttimetogo;

import android.content.res.Resources;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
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
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.C9098x;
import com.p063eg.shareduicomponents.destination.C9142R;
import com.p063eg.shareduicomponents.destination.besttimetogo.C9214z;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import ge.EgdsGraphicText;
import ge.EgdsPlainText;
import ge.EgdsSpannableText;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import ly1.C45622e0;
import ly1.EnumC45615c;
import ly1.ExternalDestinationAnalyticsData;
import ly1.InterfaceC45644m0;
import md0.uh1;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p183dn.BestTimeToGoMessagingCard;
import p183dn.BestTimeToGoMonthlyHistoricalForecast;
import p183dn.BestTimeToGoMonthlyHotelPricingCard;
import p183dn.DestinationRecommendationAnalytics;
import p183dn.DestinationRecommendationIcon;
import p607t1.C71326e;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p709wm.DestinationBestTimeToGoQuery;
import pc3.EnumC59867a;
import qr1.C62963h;
import rz2.C66903q;
import s72.C68031g;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vq1.C78226i;
import w12.EnumC78671a;
import za3.C87006f;

/* compiled from: DestinationBestTimeToGoContent.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a1\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\f\u001a\u00020\u0006*\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000e\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a)\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a7\u0010$\u001a\u00020\b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b$\u0010%\u001aM\u0010+\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020&2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010'\u001a\u00020\u00062\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\b0(2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\b0(H\u0007¢\u0006\u0004\b+\u0010,\u001a\u0017\u0010.\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020-H\u0007¢\u0006\u0004\b.\u0010/\u001a\u0017\u00102\u001a\u00020\b2\u0006\u00101\u001a\u000200H\u0007¢\u0006\u0004\b2\u00103\u001a%\u00106\u001a\u00020\b2\u0006\u00105\u001a\u0002042\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\b0(H\u0007¢\u0006\u0004\b6\u00107¨\u00068"}, m122960d2 = {"Lwm/c$a;", "data", "Lly1/m0;", "linkClickListener", "Lly1/f0;", "externalAnalyticsData", "", "isHighLevelLodgingEnabled", "", "F", "(Lwm/c$a;Lly1/m0;Lly1/f0;ZLandroidx/compose/runtime/a;I)V", "Ldn/q$a;", "f0", "(Ldn/q$a;)Z", "g0", "(Landroidx/compose/runtime/a;I)Z", "", "title", "Y", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lwm/c$f;", NotificationMessage.NOTIF_KEY_SUB_TITLE, "a0", "(Lwm/c$f;Landroidx/compose/runtime/a;I)V", "action", "x", "(Ldn/q$a;Lly1/m0;Lly1/f0;Landroidx/compose/runtime/a;I)V", "Ldn/a;", "card", "A", "(Ldn/a;Landroidx/compose/runtime/a;I)V", "", "Ldn/q$b;", "hotelCardList", "Lcom/eg/shareduicomponents/destination/besttimetogo/j1;", "destinationBestTimeToGoViewModel", "I", "(Ljava/util/List;Lcom/eg/shareduicomponents/destination/besttimetogo/j1;Lly1/m0;Lly1/f0;Landroidx/compose/runtime/a;I)V", "Ldn/w;", "shouldShowLegalSheet", "Lkotlin/Function0;", "onCloseSheet", "onClickSheet", "M", "(Ldn/w;Lly1/m0;Lly1/f0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Ldn/w$h;", "Q", "(Ldn/w$h;Landroidx/compose/runtime/a;I)V", "Ldn/w$c;", "body", "T", "(Ldn/w$c;Landroidx/compose/runtime/a;I)V", "Ldn/w$g;", "legalSheet", "V", "(Ldn/w$g;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.eg.shareduicomponents.destination.besttimetogo.z */
/* loaded from: classes18.dex */
public final class C9214z {

    /* compiled from: DestinationBestTimeToGoContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.destination.besttimetogo.z$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ BestTimeToGoMonthlyHistoricalForecast.Action f45327d;

        public a(BestTimeToGoMonthlyHistoricalForecast.Action action) {
            this.f45327d = action;
        }

        /* renamed from: a */
        public final void m36223a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(268691617, i14, -1, "com.eg.shareduicomponents.destination.besttimetogo.Action.<anonymous> (DestinationBestTimeToGoContent.kt:206)");
            }
            C9214z.m36164A(this.f45327d.getBestTimeToGoMessagingCard(), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m36223a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationBestTimeToGoContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.destination.besttimetogo.z$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ BestTimeToGoMonthlyHistoricalForecast.MonthlyHotelCard f45328d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC45644m0 f45329e;

        /* renamed from: f */
        public final /* synthetic */ ExternalDestinationAnalyticsData f45330f;

        /* renamed from: g */
        public final /* synthetic */ C9180j1 f45331g;

        public b(BestTimeToGoMonthlyHistoricalForecast.MonthlyHotelCard monthlyHotelCard, InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, C9180j1 c9180j1) {
            this.f45328d = monthlyHotelCard;
            this.f45329e = interfaceC45644m0;
            this.f45330f = externalDestinationAnalyticsData;
            this.f45331g = c9180j1;
        }

        /* renamed from: i */
        public static final Unit m36226i(C9180j1 c9180j1) {
            c9180j1.m36158f(false);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m36227k(C9180j1 c9180j1) {
            c9180j1.m36158f(true);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m36228h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(26442311, i14, -1, "com.eg.shareduicomponents.destination.besttimetogo.HotelAction.<anonymous> (DestinationBestTimeToGoContent.kt:289)");
            }
            BestTimeToGoMonthlyHotelPricingCard bestTimeToGoMonthlyHotelPricingCard = this.f45328d.getBestTimeToGoMonthlyHotelPricingCard();
            InterfaceC45644m0 interfaceC45644m0 = this.f45329e;
            ExternalDestinationAnalyticsData externalDestinationAnalyticsData = this.f45330f;
            boolean zM36154b = this.f45331g.m36154b();
            interfaceC3048a.mo12271u(-440885877);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f45331g);
            final C9180j1 c9180j1 = this.f45331g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.eg.shareduicomponents.destination.besttimetogo.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C9214z.b.m36226i(c9180j1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-440882774);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f45331g);
            final C9180j1 c9180j12 = this.f45331g;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.eg.shareduicomponents.destination.besttimetogo.b0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C9214z.b.m36227k(c9180j12);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C9214z.m36176M(bestTimeToGoMonthlyHotelPricingCard, interfaceC45644m0, externalDestinationAnalyticsData, zM36154b, function0, (Function0) objMo12199O2, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m36228h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationBestTimeToGoContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.destination.besttimetogo.z$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ BestTimeToGoMonthlyHotelPricingCard f45332d;

        /* renamed from: e */
        public final /* synthetic */ boolean f45333e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f45334f;

        public c(BestTimeToGoMonthlyHotelPricingCard bestTimeToGoMonthlyHotelPricingCard, boolean z14, Function0<Unit> function0) {
            this.f45332d = bestTimeToGoMonthlyHotelPricingCard;
            this.f45333e = z14;
            this.f45334f = function0;
        }

        /* renamed from: h */
        public static final Unit m36230h(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m36231g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            BestTimeToGoMonthlyHotelPricingCard.LegalSheet legalSheet;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1650711282, i14, -1, "com.eg.shareduicomponents.destination.besttimetogo.HotelActionCard.<anonymous>.<anonymous> (DestinationBestTimeToGoContent.kt:326)");
            }
            BestTimeToGoMonthlyHotelPricingCard.PriceSection priceSection = this.f45332d.getPriceSection();
            interfaceC3048a.mo12271u(-999892063);
            if (priceSection != null) {
                C9214z.m36180Q(priceSection, interfaceC3048a, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            if (this.f45333e && (legalSheet = this.f45332d.getLegalSheet()) != null) {
                final Function0<Unit> function0 = this.f45334f;
                interfaceC3048a.mo12271u(-1970814289);
                boolean zMo12268t = interfaceC3048a.mo12268t(function0);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.eg.shareduicomponents.destination.besttimetogo.c0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C9214z.c.m36230h(function0);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C9214z.m36185V(legalSheet, (Function0) objMo12199O, interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m36231g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationBestTimeToGoContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.destination.besttimetogo.z$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ BestTimeToGoMessagingCard f45335d;

        public d(BestTimeToGoMessagingCard bestTimeToGoMessagingCard) {
            this.f45335d = bestTimeToGoMessagingCard;
        }

        /* renamed from: a */
        public final void m36232a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(233108951, i14, -1, "com.eg.shareduicomponents.destination.besttimetogo.HotelActionCard.<anonymous>.<anonymous>.<anonymous> (DestinationBestTimeToGoContent.kt:354)");
            }
            C9214z.m36164A(this.f45335d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m36232a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationBestTimeToGoContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.destination.besttimetogo.z$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ BestTimeToGoMonthlyHotelPricingCard.LegalSheet f45336d;

        public e(BestTimeToGoMonthlyHotelPricingCard.LegalSheet legalSheet) {
            this.f45336d = legalSheet;
        }

        /* renamed from: a */
        public final void m36233a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(247621050, i14, -1, "com.eg.shareduicomponents.destination.besttimetogo.LegalSheetComponent.<anonymous> (DestinationBestTimeToGoContent.kt:474)");
            }
            String closeText = this.f45336d.getCloseText();
            if (closeText != null) {
                C18400a1.m45685a(null, new EGDSTypographyAttributes(closeText, null, false, null, null, 0, 62, null), AbstractC52077e.u.f208350b, interfaceC3048a, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.u.f208359k << 6), 1);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m36233a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m36164A(final BestTimeToGoMessagingCard bestTimeToGoMessagingCard, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        uh1 size;
        C18518c c18518c;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048a3;
        long jM47571g;
        uh1 size2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(704272923);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(bestTimeToGoMessagingCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a3 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(704272923, i15, -1, "com.eg.shareduicomponents.destination.besttimetogo.ActionCard (DestinationBestTimeToGoContent.kt:227)");
            }
            uh1 uh1Var = uh1.MEDIUM;
            BestTimeToGoMessagingCard.Graphic graphic = bestTimeToGoMessagingCard.getGraphic();
            DestinationRecommendationIcon destinationRecommendationIcon = graphic != null ? graphic.getDestinationRecommendationIcon() : null;
            if (destinationRecommendationIcon == null || (size = destinationRecommendationIcon.getSize()) == null) {
                size = uh1Var;
            }
            EnumC59867a enumC59867aM213507b = C68031g.m213507b(size);
            String token = destinationRecommendationIcon != null ? destinationRecommendationIcon.getToken() : null;
            interfaceC3048aMo12172C.mo12271u(912113006);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12262r();
            BestTimeToGoMessagingCard.RightIcon rightIcon = bestTimeToGoMessagingCard.getRightIcon();
            DestinationRecommendationIcon destinationRecommendationIcon2 = rightIcon != null ? rightIcon.getDestinationRecommendationIcon() : null;
            if (destinationRecommendationIcon2 != null && (size2 = destinationRecommendationIcon2.getSize()) != null) {
                uh1Var = size2;
            }
            EnumC59867a enumC59867aM213507b2 = C68031g.m213507b(uh1Var);
            String token2 = destinationRecommendationIcon2 != null ? destinationRecommendationIcon2.getToken() : null;
            interfaceC3048aMo12172C.mo12271u(912119374);
            Integer numM195972m2 = token2 == null ? null : C62963h.m195972m(token2, null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(912122149);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(bestTimeToGoMessagingCard);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.eg.shareduicomponents.destination.besttimetogo.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C9214z.m36165B(bestTimeToGoMessagingCard, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(companion, (Function1) objMo12199O);
            interfaceC3048aMo12172C.mo12271u(912124867);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.eg.shareduicomponents.destination.besttimetogo.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C9214z.m36166C((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM241495c, true, (Function1) objMo12199O2);
            C18518c c18518c2 = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7348k(modifierM241497e, c18518c2.m48120B5(interfaceC3048aMo12172C, i17)), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(-1161453104);
            if (numM195972m == null || numM195972m.intValue() == 0) {
                c18518c = c18518c2;
                i16 = i17;
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                    interfaceC3048aMo12172C.mo12271u(-1161450135);
                    jM47571g = C18516a.f60310a.m47491d(interfaceC3048aMo12172C, C18516a.f60311b);
                } else {
                    interfaceC3048aMo12172C.mo12271u(-1161449271);
                    jM47571g = C18516a.f60310a.m47571g(interfaceC3048aMo12172C, C18516a.f60311b);
                }
                interfaceC3048aMo12172C.mo12262r();
                c18518c = c18518c2;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                i16 = i17;
                C18470y.m46503d(numM195972m.intValue(), enumC59867aM213507b, C3519q2.m15206a(companion, "BestTimeToGoActionCardLeftIcon"), null, jM47571g, interfaceC3048a2, 384, 8);
                C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48120B5(interfaceC3048a2, i16)), interfaceC3048a2, 0);
            }
            interfaceC3048a2.mo12262r();
            String message = bestTimeToGoMessagingCard.getMessage();
            AbstractC52077e.i iVar = AbstractC52077e.i.f208233b;
            interfaceC3048a2.mo12271u(-1161432919);
            Object objMo12199O3 = interfaceC3048a2.mo12199O();
            if (objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new Function1() { // from class: com.eg.shareduicomponents.destination.besttimetogo.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C9214z.m36167D((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O3);
            }
            interfaceC3048a2.mo12262r();
            InterfaceC3048a interfaceC3048a4 = interfaceC3048a2;
            Integer num = numM195972m2;
            C18400a1.m45686b(message, iVar, InterfaceC2035o1.m7538e(c2038p1, C77028m.m241495c(companion, (Function1) objMo12199O3), 1.0f, false, 2, null), null, true, null, null, 0, interfaceC3048a4, (AbstractC52077e.i.f208242k << 3) | 24576, 232);
            interfaceC3048a3 = interfaceC3048a4;
            interfaceC3048a3.mo12271u(-1161428793);
            if (num != null && num.intValue() != 0) {
                C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48120B5(interfaceC3048a3, i16)), interfaceC3048a3, 0);
                C18470y.m46501b(C71326e.m223049c(num.intValue(), interfaceC3048a3, 0), enumC59867aM213507b2, C3519q2.m15206a(companion, "BestTimeToGoActionCardRightIcon"), null, null, interfaceC3048a3, 384, 24);
                interfaceC3048a3 = interfaceC3048a3;
            }
            interfaceC3048a3.mo12262r();
            interfaceC3048a3.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a3.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.destination.besttimetogo.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9214z.m36168E(bestTimeToGoMessagingCard, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m36165B(BestTimeToGoMessagingCard bestTimeToGoMessagingCard, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, bestTimeToGoMessagingCard.getMessage());
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m36166C(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m36167D(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241666u0(clearAndSetSemantics, "BestTimeToGoActionCardMessage");
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m36168E(BestTimeToGoMessagingCard bestTimeToGoMessagingCard, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m36164A(bestTimeToGoMessagingCard, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r3v26, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v3, types: [T, java.util.ArrayList, java.util.Collection] */
    /* renamed from: F */
    public static final void m36169F(@NotNull final DestinationBestTimeToGoQuery.BestTimeToGo data, @NotNull InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        InterfaceC3048a interfaceC3048a2;
        final InterfaceC45644m0 linkClickListener = interfaceC45644m0;
        final ExternalDestinationAnalyticsData externalDestinationAnalyticsData2 = externalDestinationAnalyticsData;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(linkClickListener, "linkClickListener");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-386482686);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(linkClickListener) : interfaceC3048aMo12172C.mo12203Q(linkClickListener) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(externalDestinationAnalyticsData2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-386482686, i16, -1, "com.eg.shareduicomponents.destination.besttimetogo.DestinationBestTimeToGoContainer (DestinationBestTimeToGoContent.kt:89)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final DestinationRecommendationAnalytics destinationRecommendationAnalytics = data.getImpression().getDestinationRecommendationAnalytics();
            Modifier.Companion companion = Modifier.INSTANCE;
            String referrerId = destinationRecommendationAnalytics.getReferrerId();
            interfaceC3048aMo12172C.mo12271u(-1400107047);
            int i17 = i16 & 896;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(destinationRecommendationAnalytics) | (i17 == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.eg.shareduicomponents.destination.besttimetogo.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C9214z.m36170G(tracking, destinationRecommendationAnalytics, externalDestinationAnalyticsData2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C78226i.m245677h(companion, referrerId, false, false, (Function0) objMo12199O, 6, null), "BestTimeToGoContainer");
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
            m36188Y(data.getTitle(), interfaceC3048aMo12172C, 0);
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
            m36191a0(data.getSubtitle(), interfaceC3048aMo12172C, 0);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
            BestTimeToGoMonthlyHistoricalForecast bestTimeToGoMonthlyHistoricalForecast = data.getMonthlyHistoricalForecast().getBestTimeToGoMonthlyHistoricalForecast();
            interfaceC3048aMo12172C.mo12271u(-123759020);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new C9180j1();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            C9180j1 c9180j1 = (C9180j1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            DestinationBestTimeToGoGraphKt.m36106t(bestTimeToGoMonthlyHistoricalForecast.getDescription(), bestTimeToGoMonthlyHistoricalForecast.getMonthsForecast(), externalDestinationAnalyticsData2, c9180j1, interfaceC3048a2, i17 | 3072);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.f160328d = bestTimeToGoMonthlyHistoricalForecast.m66350a();
            float fM48144E5 = c18518c.m48144E5(interfaceC3048a2, i18);
            interfaceC3048a2.mo12271u(-123741540);
            if (m36203g0(interfaceC3048a2, 0) && z14) {
                float fM48128C5 = c18518c.m48128C5(interfaceC3048a2, i18);
                List<BestTimeToGoMonthlyHistoricalForecast.MonthlyHotelCard> listM66358b = bestTimeToGoMonthlyHistoricalForecast.getMonthsForecast().m66358b();
                if (listM66358b == null) {
                    externalDestinationAnalyticsData2 = externalDestinationAnalyticsData;
                } else {
                    Iterable iterable = (Iterable) objectRef.f160328d;
                    ?? arrayList = new ArrayList();
                    for (Object obj : iterable) {
                        if (m36201f0((BestTimeToGoMonthlyHistoricalForecast.Action) obj)) {
                            arrayList.add(obj);
                        }
                    }
                    objectRef.f160328d = arrayList;
                    int i19 = i16 << 3;
                    externalDestinationAnalyticsData2 = externalDestinationAnalyticsData;
                    m36172I(listM66358b, c9180j1, linkClickListener, externalDestinationAnalyticsData2, interfaceC3048a2, (i19 & 7168) | (i19 & 896) | 48);
                    linkClickListener = linkClickListener;
                    interfaceC3048a2 = interfaceC3048a2;
                }
                fM48144E5 = fM48128C5;
            } else {
                externalDestinationAnalyticsData2 = externalDestinationAnalyticsData;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-123719737);
            if (!((Collection) objectRef.f160328d).isEmpty()) {
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, fM48144E5), interfaceC3048a2, 0);
                int iM123529p = C41063f.m123529p((List) objectRef.f160328d);
                int i24 = 0;
                for (Object obj2 : (Iterable) objectRef.f160328d) {
                    int i25 = i24 + 1;
                    if (i24 < 0) {
                        C41063f.m123537x();
                    }
                    m36220x((BestTimeToGoMonthlyHistoricalForecast.Action) obj2, linkClickListener, externalDestinationAnalyticsData2, interfaceC3048a2, i16 & 1008);
                    interfaceC3048a2.mo12271u(-123707764);
                    if (iM123529p != i24) {
                        C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
                    }
                    interfaceC3048a2.mo12262r();
                    i24 = i25;
                }
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final ExternalDestinationAnalyticsData externalDestinationAnalyticsData3 = externalDestinationAnalyticsData2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.destination.besttimetogo.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return C9214z.m36171H(data, linkClickListener, externalDestinationAnalyticsData3, z14, i14, (InterfaceC3048a) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m36170G(InterfaceC74590v interfaceC74590v, DestinationRecommendationAnalytics destinationRecommendationAnalytics, ExternalDestinationAnalyticsData externalDestinationAnalyticsData) {
        C45622e0.m143640A1(interfaceC74590v, destinationRecommendationAnalytics, externalDestinationAnalyticsData);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m36171H(DestinationBestTimeToGoQuery.BestTimeToGo bestTimeToGo, InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m36169F(bestTimeToGo, interfaceC45644m0, externalDestinationAnalyticsData, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m36172I(final List<BestTimeToGoMonthlyHistoricalForecast.MonthlyHotelCard> list, final C9180j1 c9180j1, final InterfaceC45644m0 interfaceC45644m0, final ExternalDestinationAnalyticsData externalDestinationAnalyticsData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-190908554);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c9180j1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC45644m0) : interfaceC3048aMo12172C.mo12203Q(interfaceC45644m0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(externalDestinationAnalyticsData) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-190908554, i15, -1, "com.eg.shareduicomponents.destination.besttimetogo.HotelAction (DestinationBestTimeToGoContent.kt:280)");
            }
            BestTimeToGoMonthlyHistoricalForecast.MonthlyHotelCard monthlyHotelCard = list.get(c9180j1.m36153a());
            final ClientSideAnalytics clientSideAnalyticsM143736o0 = C45622e0.m143736o0(monthlyHotelCard);
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            EGDSCardAttributes eGDSCardAttributes = new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(26442311, true, new b(monthlyHotelCard, interfaceC45644m0, externalDestinationAnalyticsData, c9180j1), interfaceC3048aMo12172C, 54), 2, null), null, null, null, EnumC68178c.f272728e, false, false, 110, null);
            Modifier modifierM7350m = C1998d1.m7350m(C3519q2.m15206a(companion, "BestTimeToGoHotelAction"), c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 2, null);
            String referrerId = clientSideAnalyticsM143736o0 != null ? clientSideAnalyticsM143736o0.getReferrerId() : null;
            if (referrerId == null) {
                referrerId = "";
            }
            String str = referrerId;
            interfaceC3048aMo12172C.mo12271u(1658484788);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(clientSideAnalyticsM143736o0) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.eg.shareduicomponents.destination.besttimetogo.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C9214z.m36173J(clientSideAnalyticsM143736o0, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245677h = C78226i.m245677h(modifierM7350m, str, false, false, (Function0) objMo12199O, 6, null);
            interfaceC3048aMo12172C.mo12271u(1658478226);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.eg.shareduicomponents.destination.besttimetogo.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C9214z.m36174K();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46018h(eGDSCardAttributes, modifierM245677h, (Function0) objMo12199O2, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i | 384, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.destination.besttimetogo.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9214z.m36175L(list, c9180j1, interfaceC45644m0, externalDestinationAnalyticsData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m36173J(ClientSideAnalytics clientSideAnalytics, InterfaceC74590v interfaceC74590v) {
        if (clientSideAnalytics != null) {
            C45622e0.m143643B1(interfaceC74590v, clientSideAnalytics);
        }
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m36174K() {
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m36175L(List list, C9180j1 c9180j1, InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36172I(list, c9180j1, interfaceC45644m0, externalDestinationAnalyticsData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final void m36176M(@NotNull final BestTimeToGoMonthlyHotelPricingCard card, @NotNull final InterfaceC45644m0 linkClickListener, final ExternalDestinationAnalyticsData externalDestinationAnalyticsData, final boolean z14, @NotNull final Function0<Unit> onCloseSheet, @NotNull final Function0<Unit> onClickSheet, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(linkClickListener, "linkClickListener");
        Intrinsics.checkNotNullParameter(onCloseSheet, "onCloseSheet");
        Intrinsics.checkNotNullParameter(onClickSheet, "onClickSheet");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2098865254);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(card) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(linkClickListener) : interfaceC3048aMo12172C.mo12203Q(linkClickListener) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(externalDestinationAnalyticsData) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCloseSheet) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClickSheet) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2098865254, i15, -1, "com.eg.shareduicomponents.destination.besttimetogo.HotelActionCard (DestinationBestTimeToGoContent.kt:319)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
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
            EnumC68178c enumC68178c = EnumC68178c.f272727d;
            boolean z15 = true;
            EGDSCardAttributes eGDSCardAttributes = new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(1650711282, true, new c(card, z14, onCloseSheet), interfaceC3048aMo12172C, 54), 2, null), null, null, null, enumC68178c, false, false, 110, null);
            Modifier modifierM7555a = C2042r0.m7555a(C3519q2.m15206a(companion, "BestTimeToGoHotelActionCardPrice"), EnumC2048t0.Min);
            interfaceC3048aMo12172C.mo12271u(-1257373122);
            boolean zMo12203Q = ((458752 & i15) == 131072) | interfaceC3048aMo12172C.mo12203Q(card) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.eg.shareduicomponents.destination.besttimetogo.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C9214z.m36177N(onClickSheet, card, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i16 = EGDSCardAttributes.f272704i;
            int i17 = i15;
            C18436j.m46018h(eGDSCardAttributes, modifierM7555a, (Function0) objMo12199O, interfaceC3048aMo12172C, i16 | 48, 0);
            C18452r.m46347a(C2043r1.m7573h(companion, 0.0f, 1, null), interfaceC3048aMo12172C, 6);
            BestTimeToGoMonthlyHotelPricingCard.ActionSection actionSection = card.getActionSection();
            BestTimeToGoMessagingCard bestTimeToGoMessagingCard = actionSection != null ? actionSection.getBestTimeToGoMessagingCard() : null;
            interfaceC3048aMo12172C.mo12271u(-1257358270);
            if (bestTimeToGoMessagingCard != null) {
                EGDSCardAttributes eGDSCardAttributes2 = new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(233108951, true, new d(bestTimeToGoMessagingCard), interfaceC3048aMo12172C, 54), 2, null), null, null, null, enumC68178c, false, false, 110, null);
                Modifier modifierM15206a = C3519q2.m15206a(companion, "BestTimeToGoHotelActionCardLink");
                interfaceC3048aMo12172C.mo12271u(-999854923);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(card) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i17 & 896) == 256);
                if ((i17 & 112) != 32 && ((i17 & 64) == 0 || !interfaceC3048aMo12172C.mo12203Q(linkClickListener))) {
                    z15 = false;
                }
                boolean z16 = zMo12203Q2 | z15;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z16 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.eg.shareduicomponents.destination.besttimetogo.k
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C9214z.m36178O(card, tracking, externalDestinationAnalyticsData, linkClickListener);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18436j.m46018h(eGDSCardAttributes2, modifierM15206a, (Function0) objMo12199O2, interfaceC3048aMo12172C, i16 | 48, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.destination.besttimetogo.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9214z.m36179P(card, linkClickListener, externalDestinationAnalyticsData, z14, onCloseSheet, onClickSheet, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: N */
    public static final Unit m36177N(Function0 function0, BestTimeToGoMonthlyHotelPricingCard bestTimeToGoMonthlyHotelPricingCard, InterfaceC74590v interfaceC74590v) {
        ClientSideAnalytics clientSideAnalyticsM143671P;
        function0.invoke();
        BestTimeToGoMonthlyHotelPricingCard.PriceSection priceSection = bestTimeToGoMonthlyHotelPricingCard.getPriceSection();
        if (priceSection != null && (clientSideAnalyticsM143671P = C45622e0.m143671P(priceSection)) != null) {
            C45622e0.m143643B1(interfaceC74590v, clientSideAnalyticsM143671P);
        }
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m36178O(BestTimeToGoMonthlyHotelPricingCard bestTimeToGoMonthlyHotelPricingCard, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, InterfaceC45644m0 interfaceC45644m0) {
        BestTimeToGoMessagingCard.Action actionM143680T0;
        DestinationRecommendationAnalytics destinationRecommendationAnalyticsM143669O;
        BestTimeToGoMonthlyHotelPricingCard.ActionSection actionSection = bestTimeToGoMonthlyHotelPricingCard.getActionSection();
        if (actionSection != null && (destinationRecommendationAnalyticsM143669O = C45622e0.m143669O(actionSection)) != null) {
            C45622e0.m143640A1(interfaceC74590v, destinationRecommendationAnalyticsM143669O, externalDestinationAnalyticsData);
        }
        BestTimeToGoMonthlyHotelPricingCard.ActionSection actionSection2 = bestTimeToGoMonthlyHotelPricingCard.getActionSection();
        if (actionSection2 != null && (actionM143680T0 = C45622e0.m143680T0(actionSection2)) != null) {
            interfaceC45644m0.onLinkClicked(EnumC45615c.INSTANCE.m143614a(actionM143680T0.getTarget()), actionM143680T0.getResource().getValue());
        }
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m36179P(BestTimeToGoMonthlyHotelPricingCard bestTimeToGoMonthlyHotelPricingCard, InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, boolean z14, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36176M(bestTimeToGoMonthlyHotelPricingCard, interfaceC45644m0, externalDestinationAnalyticsData, z14, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m36180Q(@NotNull final BestTimeToGoMonthlyHotelPricingCard.PriceSection card, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        int i16;
        uh1 size;
        long jM47198Rl;
        Intrinsics.checkNotNullParameter(card, "card");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1191451641);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(card) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1191451641, i15, -1, "com.eg.shareduicomponents.destination.besttimetogo.HotelPriceContent (DestinationBestTimeToGoContent.kt:378)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7348k(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i17)), 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(-2128033297);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(card);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.eg.shareduicomponents.destination.besttimetogo.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C9214z.m36181R(card, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM7573h, (Function1) objMo12199O);
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241495c);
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
            EgdsGraphicText egdsGraphicText = card.getHeader().getEgdsGraphicText();
            interfaceC3048aMo12172C.mo12271u(222621866);
            if (egdsGraphicText == null) {
                i16 = 0;
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048aMo12172C, 6);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                i16 = 0;
                C18400a1.m45686b(egdsGraphicText.getText(), AbstractC52077e.i.f208233b, C1998d1.m7352o(C3519q2.m15206a(companion, "BestTimeToGoHotelPriceContentHeader"), 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null), null, true, null, null, 0, interfaceC3048a2, (AbstractC52077e.i.f208242k << 3) | 24576, 232);
                Icon iconM143694a0 = C45622e0.m143694a0(card.getHeader());
                String token = iconM143694a0 != null ? iconM143694a0.getToken() : null;
                interfaceC3048a2.mo12271u(603750197);
                Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048a2, 0, 1);
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12271u(603749326);
                if (numM195972m == null) {
                    numM195972m = C62963h.m195972m("icon__info_outline", null, interfaceC3048a2, 6, 1);
                }
                interfaceC3048a2.mo12262r();
                Icon iconM143694a02 = C45622e0.m143694a0(card.getHeader());
                if (iconM143694a02 == null || (size = iconM143694a02.getSize()) == null) {
                    size = uh1.EXTRA_SMALL;
                }
                interfaceC3048a2.mo12271u(603756593);
                if (numM195972m != null && numM195972m.intValue() != 0) {
                    if (C2654u.m10476a(interfaceC3048a2, 0)) {
                        interfaceC3048a2.mo12271u(603760305);
                        jM47198Rl = C18516a.f60310a.m47491d(interfaceC3048a2, C18516a.f60311b);
                    } else {
                        interfaceC3048a2.mo12271u(603761170);
                        jM47198Rl = C18516a.f60310a.m47198Rl(interfaceC3048a2, C18516a.f60311b);
                    }
                    interfaceC3048a2.mo12262r();
                    C18470y.m46502c(C71326e.m223049c(numM195972m.intValue(), interfaceC3048a2, 0), C68031g.m213507b(size), jM47198Rl, C1998d1.m7352o(C3519q2.m15206a(companion, "BestTimeToGoHotelPriceContentInfoIcon"), c18518c.m48517z5(interfaceC3048a2, i17), c18518c.m48517z5(interfaceC3048a2, i17), 0.0f, 0.0f, 12, null), null, interfaceC3048a2, 0, 16);
                    interfaceC3048a2 = interfaceC3048a2;
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12244l();
            }
            interfaceC3048a2.mo12262r();
            m36183T(card.getBody(), interfaceC3048a2, i16);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.destination.besttimetogo.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9214z.m36182S(card, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final Unit m36181R(BestTimeToGoMonthlyHotelPricingCard.PriceSection priceSection, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, priceSection.getDescription());
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m36182S(BestTimeToGoMonthlyHotelPricingCard.PriceSection priceSection, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m36180Q(priceSection, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final void m36183T(@NotNull final BestTimeToGoMonthlyHotelPricingCard.Body body, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EgdsPlainText egdsPlainText;
        Intrinsics.checkNotNullParameter(body, "body");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1943448395);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(body) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1943448395, i15, -1, "com.eg.shareduicomponents.destination.besttimetogo.HotelPriceContentBody (DestinationBestTimeToGoContent.kt:429)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 6);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            String strM143748s0 = C45622e0.m143748s0(body);
            if (strM143748s0 == null) {
                strM143748s0 = C45622e0.m143664L0(body);
            }
            C18465v0.m46468a(strM143748s0, new AbstractC52073a.d(EnumC52076d.f208150g, null, 0, null, 14, null), C3519q2.m15206a(companion, "BestTimeToGoHotelPriceContentPrice"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 3) | 384, 56);
            List<EgdsSpannableText.InlineContent> listM143745r0 = C45622e0.m143745r0(body);
            interfaceC3048aMo12172C.mo12271u(-253102694);
            if (listM143745r0 != null) {
                interfaceC3048aMo12172C.mo12271u(-253101619);
                if (listM143745r0.size() > 1 && (egdsPlainText = listM143745r0.get(1).getEgdsPlainText()) != null) {
                    C18465v0.m46468a(egdsPlainText.getText(), new AbstractC52073a.b(null, null, 0, null, 15, null), C1998d1.m7352o(C3519q2.m15206a(companion, "BestTimeToGoHotelPriceContentBody"), 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.destination.besttimetogo.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9214z.m36184U(body, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: U */
    public static final Unit m36184U(BestTimeToGoMonthlyHotelPricingCard.Body body, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36183T(body, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final void m36185V(@NotNull final BestTimeToGoMonthlyHotelPricingCard.LegalSheet legalSheet, @NotNull final Function0<Unit> onCloseSheet, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(legalSheet, "legalSheet");
        Intrinsics.checkNotNullParameter(onCloseSheet, "onCloseSheet");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1104032150);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(legalSheet) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCloseSheet) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1104032150, i15, -1, "com.eg.shareduicomponents.destination.besttimetogo.LegalSheetComponent (DestinationBestTimeToGoContent.kt:463)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(627769711);
            boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(legalSheet);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.eg.shareduicomponents.destination.besttimetogo.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C9214z.m36186W(tracking, legalSheet, onCloseSheet);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C87006f.m273043a(C2043r1.m7571f(C3519q2.m15206a(Modifier.INSTANCE, "BestTimeToGoHotelPriceLegalSheet"), 0.0f, 1, null), null, null, new AbstractC7990d.e("", (Function0) objMo12199O, C71330i.m223057b(C9142R.string.close_legalsheet, interfaceC3048aMo12172C, 0), null, null, null, false, C76975c.m241308e(247621050, true, new e(legalSheet), interfaceC3048aMo12172C, 54), Constants.SWIPE_MIN_DISTANCE, null), false, interfaceC3048aMo12172C, (AbstractC7990d.e.f41035o << 9) | 24582, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.destination.besttimetogo.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9214z.m36187X(legalSheet, onCloseSheet, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: W */
    public static final Unit m36186W(InterfaceC74590v interfaceC74590v, BestTimeToGoMonthlyHotelPricingCard.LegalSheet legalSheet, Function0 function0) {
        C45622e0.m143643B1(interfaceC74590v, C45622e0.m143657I(legalSheet));
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m36187X(BestTimeToGoMonthlyHotelPricingCard.LegalSheet legalSheet, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36185V(legalSheet, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final void m36188Y(String str, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2059242177);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2059242177, i15, -1, "com.eg.shareduicomponents.destination.besttimetogo.MainTitle (DestinationBestTimeToGoContent.kt:166)");
            }
            str2 = str;
            C18400a1.m45686b(str2, AbstractC52077e.g.f208213b, C3519q2.m15206a(C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), "BestTimeToGoTitle"), null, true, null, null, 0, interfaceC3048aMo12172C, (i15 & 14) | 24576 | (AbstractC52077e.g.f208222k << 3), 232);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.destination.besttimetogo.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9214z.m36189Z(str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Z */
    public static final Unit m36189Z(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m36188Y(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final void m36191a0(final DestinationBestTimeToGoQuery.Subtitle subtitle, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1216078253);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(subtitle) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1216078253, i15, -1, "com.eg.shareduicomponents.destination.besttimetogo.Subtitle (DestinationBestTimeToGoContent.kt:178)");
            }
            final EgdsSpannableText egdsSpannableText = subtitle.getEgdsSpannableText();
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), "BestTimeToGoSubtitle");
            interfaceC3048aMo12172C.mo12271u(1714234421);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function1() { // from class: com.eg.shareduicomponents.destination.besttimetogo.t
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C9214z.m36193b0((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM15206a, true, (Function1) objMo12199O);
            interfaceC3048aMo12172C.mo12271u(1714235705);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(egdsSpannableText);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.eg.shareduicomponents.destination.besttimetogo.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C9214z.m36195c0(egdsSpannableText, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM241497e, (Function1) objMo12199O2);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C9098x.m35887w(egdsSpannableText, null, null, new AbstractC52073a.c(null, null, 0, null, 15, null), null, null, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 9, 118);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.destination.besttimetogo.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9214z.m36197d0(subtitle, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: b0 */
    public static final Unit m36193b0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m36195c0(EgdsSpannableText egdsSpannableText, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, egdsSpannableText.getText());
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m36197d0(DestinationBestTimeToGoQuery.Subtitle subtitle, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36191a0(subtitle, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final boolean m36201f0(BestTimeToGoMonthlyHistoricalForecast.Action action) {
        DestinationRecommendationIcon destinationRecommendationIcon;
        BestTimeToGoMessagingCard.Graphic graphic = action.getBestTimeToGoMessagingCard().getGraphic();
        return !Intrinsics.m123810e((graphic == null || (destinationRecommendationIcon = graphic.getDestinationRecommendationIcon()) == null) ? null : destinationRecommendationIcon.getId(), "lob_hotels");
    }

    /* renamed from: g0 */
    public static final boolean m36203g0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-276253271);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-276253271, i14, -1, "com.eg.shareduicomponents.destination.besttimetogo.isVariantOfBestTimeToGoLodgingPricingAverages (DestinationBestTimeToGoContent.kt:159)");
        }
        boolean zIsVariant1 = ((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M())).resolveExperimentAndLogCompose(EnumC78671a.f322381E.getId(), interfaceC3048a, AbstractC74583o.$stable << 3).isVariant1();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return zIsVariant1;
    }

    /* renamed from: x */
    public static final void m36220x(final BestTimeToGoMonthlyHistoricalForecast.Action action, final InterfaceC45644m0 interfaceC45644m0, final ExternalDestinationAnalyticsData externalDestinationAnalyticsData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1205146899);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(action) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC45644m0) : interfaceC3048aMo12172C.mo12203Q(interfaceC45644m0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(externalDestinationAnalyticsData) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1205146899, i15, -1, "com.eg.shareduicomponents.destination.besttimetogo.Action (DestinationBestTimeToGoContent.kt:200)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            EGDSCardAttributes eGDSCardAttributes = new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(268691617, true, new a(action), interfaceC3048aMo12172C, 54), 2, null), null, null, null, EnumC68178c.f272728e, false, false, 110, null);
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), "BestTimeToGoAction");
            interfaceC3048aMo12172C.mo12271u(1130444875);
            boolean z14 = false;
            boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(action) | interfaceC3048aMo12172C.mo12203Q(tracking);
            if ((i15 & 112) == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(interfaceC45644m0))) {
                z14 = true;
            }
            boolean z15 = zMo12203Q | z14;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.eg.shareduicomponents.destination.besttimetogo.w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C9214z.m36221y(action, tracking, externalDestinationAnalyticsData, interfaceC45644m0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46018h(eGDSCardAttributes, modifierM15206a, (Function0) objMo12199O, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.destination.besttimetogo.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9214z.m36222z(action, interfaceC45644m0, externalDestinationAnalyticsData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m36221y(BestTimeToGoMonthlyHistoricalForecast.Action action, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, InterfaceC45644m0 interfaceC45644m0) {
        DestinationRecommendationAnalytics destinationRecommendationAnalyticsM143673Q = C45622e0.m143673Q(action);
        if (destinationRecommendationAnalyticsM143673Q != null) {
            C45622e0.m143640A1(interfaceC74590v, destinationRecommendationAnalyticsM143673Q, externalDestinationAnalyticsData);
        }
        BestTimeToGoMessagingCard.Action actionM143678S0 = C45622e0.m143678S0(action);
        if (actionM143678S0 != null) {
            interfaceC45644m0.onLinkClicked(EnumC45615c.INSTANCE.m143614a(actionM143678S0.getTarget()), actionM143678S0.getResource().getValue());
        }
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m36222z(BestTimeToGoMonthlyHistoricalForecast.Action action, InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36220x(action, interfaceC45644m0, externalDestinationAnalyticsData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
