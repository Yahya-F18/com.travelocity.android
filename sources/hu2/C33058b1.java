package hu2;

import a03.C0083j;
import android.content.Context;
import android.content.Intent;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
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
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import cd3.EnumC7989c;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18445n0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.avatar.C18407a;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18519d;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import db3.C21573d;
import du3.C23268a;
import e60.TripsItemCardMedia;
import ge.EgdsGraphicText;
import ge.EgdsSpannableText;
import ge.EgdsStandardLink;
import gu2.C30706f;
import gu2.C30739v0;
import gu2.C30747z0;
import java.util.Iterator;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import ke.HttpURI;
import ke.Image;
import ke.UiLinkAction;
import ke.UisPrimeClientSideAnalytics;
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
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma3.C46540c;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import na3.AbstractC53901a;
import na3.CarouselFreeScrollPeekStyle;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import ot2.C58339e;
import ot2.C58349o;
import p275h1.AbstractC31158c;
import p307i2.C33520k;
import p396l2.C42759h;
import p415lq.UIGraphicFragment;
import p60.TripUIExternalRestaurantRecommendationCard;
import p60.TripsUIDisclaimerDialog;
import p60.TripsUIExternalItemIconRating;
import p60.TripsUIExternalItemImageRating;
import p60.TripsUIExternalRating;
import p60.TripsUIExternalRecommendationCardAction;
import p60.TripsUIExternalRecommendationItemAddToItineraryButton;
import p60.TripsUIExternalRecommendationsSearchResultsSuccessResponse;
import p60.TripsUISpotlight;
import p60.TripsUISpotlightCardAvatar;
import p60.TripsUISpotlightCardFooterAction;
import p60.TripsUISpotlightCardMoreInfoTrigger;
import p607t1.C71326e;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import p724x1.SpanStyle;
import pc3.EnumC59867a;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qr1.C62963h;
import rz2.C66892f0;
import rz2.C66903q;
import s72.C68031g;
import s72.C68032h;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import ub3.AbstractC75423c;
import ub3.EnumC75422b;
import x60.TripsItemCardGallery;
import x60.TripsUILinkAction;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;
import za3.C87005e;

/* compiled from: ExternalRecommendationCarousel.kt */
@Metadata(m122959d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\t\u0010\b\u001a\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0016H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\nH\u0003¢\u0006\u0004\b\u001a\u0010\r\u001a\u0017\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u001c\u0010\r\u001a\u001d\u0010 \u001a\u00020\u00022\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0003¢\u0006\u0004\b \u0010!\u001a\u0017\u0010$\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"H\u0003¢\u0006\u0004\b$\u0010%\u001a!\u0010*\u001a\u00020\u00022\u0006\u0010'\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010(H\u0003¢\u0006\u0004\b*\u0010+\u001a\u0017\u0010.\u001a\u00020\u00022\u0006\u0010-\u001a\u00020,H\u0003¢\u0006\u0004\b.\u0010/\u001a\u0017\u00101\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u000200H\u0003¢\u0006\u0004\b1\u00102\u001a\u0017\u00103\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u000200H\u0003¢\u0006\u0004\b3\u00102\u001a\u001f\u00107\u001a\u00020\u00022\u0006\u00105\u001a\u0002042\u0006\u0010\u0001\u001a\u000206H\u0003¢\u0006\u0004\b7\u00108\u001a\u001f\u0010:\u001a\u00020\u00022\u0006\u00105\u001a\u0002042\u0006\u0010\u0001\u001a\u000209H\u0003¢\u0006\u0004\b:\u0010;\u001a%\u0010?\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020<2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00020=H\u0003¢\u0006\u0004\b?\u0010@\u001a%\u0010A\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020<2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00020=H\u0003¢\u0006\u0004\bA\u0010@\u001a'\u0010C\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020<2\u000e\b\u0002\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00020=H\u0003¢\u0006\u0004\bC\u0010D\u001a\u0084\u0001\u0010S\u001a\u00020\u00022\f\u0010F\u001a\b\u0012\u0004\u0012\u00020E0\u001d2\u0012\u0010I\u001a\u000e\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020\u00020G2Q\u0010R\u001aM\u0012\u0013\u0012\u00110K¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(N\u0012.\u0012,\u0012\u0013\u0012\u00110O¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(P\u0012\u0004\u0012\u00020\u00020G¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(Q\u0012\u0004\u0012\u00020\u00020JH\u0003¢\u0006\u0004\bS\u0010T\u001a\u001f\u0010X\u001a\u00020\u00022\u0006\u0010V\u001a\u00020U2\u0006\u0010W\u001a\u00020\nH\u0002¢\u0006\u0004\bX\u0010Y\u001a\u001b\u0010[\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010Z\u001a\u00020O¢\u0006\u0004\b[\u0010\\\u001a\u001f\u0010a\u001a\u00020\u00022\u0006\u0010^\u001a\u00020]2\u0006\u0010`\u001a\u00020_H\u0002¢\u0006\u0004\ba\u0010b\u001a\u001f\u0010c\u001a\u00020\u00022\u0006\u0010^\u001a\u00020]2\u0006\u0010`\u001a\u00020_H\u0002¢\u0006\u0004\bc\u0010b\u001a\u001f\u0010d\u001a\u00020\u00022\u0006\u0010^\u001a\u00020]2\u0006\u0010`\u001a\u00020_H\u0002¢\u0006\u0004\bd\u0010b\u001a\u001f\u0010e\u001a\u00020\u00022\u0006\u0010^\u001a\u00020]2\u0006\u0010`\u001a\u00020_H\u0002¢\u0006\u0004\be\u0010b\"\u001a\u0010h\u001a\u0004\u0018\u00010\n*\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bf\u0010g\"\u001a\u0010k\u001a\u0004\u0018\u00010(*\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bi\u0010j\"\u001a\u0010o\u001a\u0004\u0018\u00010l*\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bm\u0010n\"\u001a\u0010r\u001a\u0004\u0018\u000106*\u0002008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bp\u0010q\"\u001a\u0010u\u001a\u0004\u0018\u000109*\u0002008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bs\u0010t\"\u0018\u0010x\u001a\u00020l*\u0002068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bv\u0010w¨\u0006{²\u0006\u000e\u0010z\u001a\u00020y8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lp60/f2;", "data", "", "f0", "(Lp60/f2;Landroidx/compose/runtime/a;I)V", "Lp60/h;", "card", "X", "(Lp60/h;Landroidx/compose/runtime/a;I)V", "Z", "", "heading", "m0", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lp60/p0;", "rating", "u0", "(Lp60/p0;Landroidx/compose/runtime/a;I)V", "Lp60/f0;", "imageRating", "o0", "(Lp60/f0;Landroidx/compose/runtime/a;I)V", "Lp60/i0;", "s0", "(Lp60/i0;Landroidx/compose/runtime/a;I)V", "ratingText", "w0", "trailingText", "y0", "", "Lp60/h$f;", "list", "A0", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lge/c4;", "egdsGraphicText", "q0", "(Lge/c4;Landroidx/compose/runtime/a;I)V", "Le60/c;", "tripsItemCardMedia", "Lp60/c1;", "addToItineraryButton", "Q", "(Le60/c;Lp60/c1;Landroidx/compose/runtime/a;I)V", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "k0", "(Lke/c2;Landroidx/compose/runtime/a;I)V", "Lp60/f3;", "L", "(Lp60/f3;Landroidx/compose/runtime/a;I)V", "G0", "Landroidx/compose/ui/Modifier;", "modifier", "Lp60/o3;", "T", "(Landroidx/compose/ui/Modifier;Lp60/o3;Landroidx/compose/runtime/a;I)V", "Lp60/g3;", "N", "(Landroidx/compose/ui/Modifier;Lp60/g3;Landroidx/compose/runtime/a;I)V", "Lp60/q;", "Lkotlin/Function0;", "onDismiss", "I0", "(Lp60/q;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Q0", "onClick", "L0", "(Lp60/q;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lp60/q$h;", "secondaries", "Lkotlin/Function1;", "Lke/s3;", "onUILinkAction", "Lkotlin/Function2;", "Lx1/d;", "Lkotlin/ParameterName;", "name", "annotatedString", "", "offset", "clickHandler", "content", "D0", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;I)V", "Landroid/content/Context;", "context", "url", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "(Landroid/content/Context;Ljava/lang/String;)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "e1", "(Lp60/f2;I)Lp60/h;", "Ltz2/v;", "tracking", "Lk50/c;", "clickstreamAnalytics", "h1", "(Ltz2/v;Lk50/c;)V", "i1", "f1", "g1", "Z0", "(Lp60/h;)Ljava/lang/String;", "tripsUILinkAction", "X0", "(Lp60/h;)Lp60/c1;", "addToItinerary", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "c1", "(Lge/c4;)Lcom/bex/graphqlmodels/egds/fragment/Icon;", "uiGraphicFragment", "b1", "(Lp60/f3;)Lp60/o3;", "tripsUISpotlightCardMoreInfoTrigger", "a1", "(Lp60/f3;)Lp60/g3;", "tripsUISpotlightCardAvatar", "Y0", "(Lp60/o3;)Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "", "isRestaurantVisible", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hu2.b1 */
/* loaded from: classes2.dex */
public final class C33058b1 {

    /* compiled from: ExternalRecommendationCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hu2.b1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUISpotlight f124602d;

        public a(TripsUISpotlight tripsUISpotlight) {
            this.f124602d = tripsUISpotlight;
        }

        /* renamed from: a */
        public final void m98112a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(267784428, i14, -1, "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.AISummery.<anonymous> (ExternalRecommendationCarousel.kt:414)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b));
            TripsUISpotlight tripsUISpotlight = this.f124602d;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18465v0.m46468a(tripsUISpotlight.getText(), new AbstractC52073a.b(null, null, 0, null, 15, null), C3519q2.m15206a(companion, "AI Summery Description"), 0, 0, null, interfaceC3048a, (AbstractC52073a.b.f208126f << 3) | 384, 56);
            C33058b1.m98012G0(tripsUISpotlight, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m98112a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ExternalRecommendationCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hu2.b1$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripUIExternalRestaurantRecommendationCard f124603d;

        public b(TripUIExternalRestaurantRecommendationCard tripUIExternalRestaurantRecommendationCard) {
            this.f124603d = tripUIExternalRestaurantRecommendationCard;
        }

        /* renamed from: a */
        public final void m98113a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(62644160, i14, -1, "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.ExternalRecommendationCard.<anonymous> (ExternalRecommendationCarousel.kt:147)");
            }
            C33058b1.m98049Z(this.f124603d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m98113a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ExternalRecommendationCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.ExternalRecommendationCarouselKt$ExternalRecommendationCarousel$2$1$1", m123675f = "ExternalRecommendationCarousel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: hu2.b1$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f124604d;

        /* renamed from: e */
        public final /* synthetic */ TripsUIExternalRecommendationsSearchResultsSuccessResponse f124605e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f124606f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(TripsUIExternalRecommendationsSearchResultsSuccessResponse tripsUIExternalRecommendationsSearchResultsSuccessResponse, InterfaceC74590v interfaceC74590v, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f124605e = tripsUIExternalRecommendationsSearchResultsSuccessResponse;
            this.f124606f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f124605e, this.f124606f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;
            C23268a.m68194g();
            if (this.f124604d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            TripsUIExternalRecommendationsSearchResultsSuccessResponse.ClickstreamAnalytics clickstreamAnalytics = this.f124605e.getClickstreamAnalytics();
            if (clickstreamAnalytics != null && (tripsUIClickstreamAnalytics = clickstreamAnalytics.getTripsUIClickstreamAnalytics()) != null) {
                C33058b1.m98071g1(this.f124606f, tripsUIClickstreamAnalytics);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ExternalRecommendationCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hu2.b1$d */
    public static final class d implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUIExternalRecommendationsSearchResultsSuccessResponse f124607d;

        public d(TripsUIExternalRecommendationsSearchResultsSuccessResponse tripsUIExternalRecommendationsSearchResultsSuccessResponse) {
            this.f124607d = tripsUIExternalRecommendationsSearchResultsSuccessResponse;
        }

        /* renamed from: a */
        public final void m98114a(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-557695143, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.ExternalRecommendationCarousel.<anonymous>.<anonymous> (ExternalRecommendationCarousel.kt:124)");
            }
            TripUIExternalRestaurantRecommendationCard tripUIExternalRestaurantRecommendationCardM98065e1 = C33058b1.m98065e1(this.f124607d, i14);
            if (tripUIExternalRestaurantRecommendationCardM98065e1 != null) {
                C33058b1.m98045X(tripUIExternalRestaurantRecommendationCardM98065e1, interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m98114a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ExternalRecommendationCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hu2.b1$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUIDisclaimerDialog f124608d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f124609e;

        public e(TripsUIDisclaimerDialog tripsUIDisclaimerDialog, Function0<Unit> function0) {
            this.f124608d = tripsUIDisclaimerDialog;
            this.f124609e = function0;
        }

        /* renamed from: a */
        public final void m98115a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1042269609, i14, -1, "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.SummarizedDialog.<anonymous> (ExternalRecommendationCarousel.kt:571)");
            }
            C33058b1.m98032Q0(this.f124608d, this.f124609e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m98115a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A0 */
    public static final void m98000A0(final List<TripUIExternalRestaurantRecommendationCard.Secondary> list, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(246097855);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(246097855, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.Secondaries (ExternalRecommendationCarousel.kt:307)");
            }
            for (final TripUIExternalRestaurantRecommendationCard.Secondary secondary : list) {
                secondary.getTripsUIEnrichedSecondary().getEgdsGraphicText();
                if (secondary.getTripsUIEnrichedSecondary().getEgdsGraphicText() != null) {
                    interfaceC3048aMo12172C.mo12271u(-1429162694);
                    m98093q0(secondary.getTripsUIEnrichedSecondary().getEgdsGraphicText(), interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (secondary.getTripsUIEnrichedSecondary().getEgdsPlainText() != null) {
                    interfaceC3048aMo12172C.mo12271u(-1428931589);
                    String text = secondary.getTripsUIEnrichedSecondary().getEgdsPlainText().getText();
                    AbstractC52073a.b bVar = new AbstractC52073a.b(null, null, 0, null, 15, null);
                    Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Description");
                    interfaceC3048aMo12172C.mo12271u(-1708650867);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(secondary);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: hu2.s
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C33058b1.m98002B0(secondary, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18465v0.m46468a(text, bVar, C77028m.m241497e(modifierM15206a, true, (Function1) objMo12199O), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (secondary.getTripsUIEnrichedSecondary().getTripsTruncatedText() != null) {
                    interfaceC3048aMo12172C.mo12271u(-1428340822);
                    C30747z0.m91784d(secondary.getTripsUIEnrichedSecondary().getTripsTruncatedText(), interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-1428230958);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hu2.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33058b1.m98004C0(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B0 */
    public static final Unit m98002B0(TripUIExternalRestaurantRecommendationCard.Secondary secondary, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, secondary.getTripsUIEnrichedSecondary().getEgdsPlainText().getText());
        return Unit.f159932a;
    }

    /* renamed from: C0 */
    public static final Unit m98004C0(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98000A0(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D0 */
    public static final void m98006D0(final List<TripsUIDisclaimerDialog.Secondary> list, final Function1<? super UiLinkAction, Unit> function1, final Function4<? super C81400d, ? super Function1<? super Integer, Unit>, ? super InterfaceC3048a, ? super Integer, Unit> function4, InterfaceC3048a interfaceC3048a, final int i14) {
        boolean z14;
        int iM257456o;
        Iterator it;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2026179820);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function4) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2026179820, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.SecondariesSpannableText (ExternalRecommendationCarousel.kt:662)");
            }
            SpanStyle spanStyle = new SpanStyle(C18516a.f60310a.m46993Jo(interfaceC3048aMo12172C, C18516a.f60311b), C18519d.f60319a.m48524f(interfaceC3048aMo12172C, C18519d.f60320b), EnumC52076d.f208148e.getCom.expediagroup.ui.platform.mojo.protocol.model.TextElement.JSON_PROPERTY_WEIGHT java.lang.String(), null, null, C21573d.m63398a(), null, 0L, null, null, null, 0L, null, null, null, null, 65496, null);
            boolean z15 = true;
            C81400d.a aVar = new C81400d.a(0, 1, null);
            interfaceC3048aMo12172C.mo12271u(-2026496037);
            Iterator it4 = list.iterator();
            int i16 = 0;
            while (it4.hasNext()) {
                Object next = it4.next();
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                TripsUIDisclaimerDialog.Secondary secondary = (TripsUIDisclaimerDialog.Secondary) next;
                interfaceC3048aMo12172C.mo12271u(-2026494871);
                if (secondary.getEgdsPlainText() != null) {
                    iM257456o = aVar.m257456o(spanStyle);
                    try {
                        z14 = z15;
                        aVar.m257448g(secondary.getEgdsPlainText().getText() + "\n");
                        Unit unit = Unit.f159932a;
                    } finally {
                    }
                } else {
                    z14 = z15;
                    if (secondary.getEgdsSpannableText() != null) {
                        iM257456o = aVar.m257456o(spanStyle);
                        try {
                            aVar.m257448g(secondary.getEgdsSpannableText().getText());
                            Unit unit2 = Unit.f159932a;
                            aVar.m257453l(iM257456o);
                            int i18 = 0;
                            for (Object obj : secondary.getEgdsSpannableText().m87961d()) {
                                int i19 = i18 + 1;
                                if (i18 < 0) {
                                    C41063f.m123537x();
                                }
                                EgdsStandardLink egdsStandardLink = ((EgdsSpannableText.InlineContent) obj).getEgdsStandardLink();
                                interfaceC3048aMo12172C.mo12271u(-1376051162);
                                if (egdsStandardLink == null) {
                                    it = it4;
                                } else {
                                    it = it4;
                                    iM257456o = aVar.m257456o(new SpanStyle(C18516a.f60310a.m46993Jo(interfaceC3048aMo12172C, C18516a.f60311b), C18519d.f60319a.m48524f(interfaceC3048aMo12172C, C18519d.f60320b), EnumC52076d.f208148e.getCom.expediagroup.ui.platform.mojo.protocol.model.TextElement.JSON_PROPERTY_WEIGHT java.lang.String(), null, null, C21573d.m63398a(), null, 0L, null, null, null, 0L, C33520k.INSTANCE.m99541d(), null, null, null, 61400, null));
                                    try {
                                        aVar.m257455n(String.valueOf(i18), egdsStandardLink.getText());
                                        aVar.m257448g(egdsStandardLink.getText());
                                        Unit unit3 = Unit.f159932a;
                                    } finally {
                                    }
                                }
                                interfaceC3048aMo12172C.mo12262r();
                                i18 = i19;
                                it4 = it;
                            }
                        } finally {
                        }
                    }
                }
                Iterator it5 = it4;
                interfaceC3048aMo12172C.mo12262r();
                if (i16 != list.size() - 1) {
                    aVar.m257448g("\n");
                }
                i16 = i17;
                z15 = z14;
                it4 = it5;
            }
            boolean z16 = z15;
            interfaceC3048aMo12172C.mo12262r();
            final C81400d c81400dM257458q = aVar.m257458q();
            interfaceC3048aMo12172C.mo12271u(-2026447070);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(c81400dM257458q) | interfaceC3048aMo12172C.mo12203Q(list) | ((i15 & 112) == 32 ? z16 : false);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: hu2.s0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C33058b1.m98010F0(c81400dM257458q, list, function1, ((Integer) obj2).intValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            function4.invoke(c81400dM257458q, (Function1) objMo12199O, interfaceC3048aMo12172C, Integer.valueOf(i15 & 896));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hu2.t0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C33058b1.m98008E0(list, function1, function4, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: E0 */
    public static final Unit m98008E0(List list, Function1 function1, Function4 function4, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98006D0(list, function1, function4, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F0 */
    public static final Unit m98010F0(C81400d c81400d, List list, Function1 function1, int i14) {
        EgdsStandardLink egdsStandardLink;
        EgdsStandardLink.LinkAction linkAction;
        UiLinkAction uiLinkAction;
        C81400d.Range range = (C81400d.Range) CollectionsKt.firstOrNull(c81400d.m257431i(i14, i14));
        if (range != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                EgdsSpannableText egdsSpannableText = ((TripsUIDisclaimerDialog.Secondary) it.next()).getEgdsSpannableText();
                if (egdsSpannableText != null) {
                    EgdsSpannableText.InlineContent inlineContent = (EgdsSpannableText.InlineContent) CollectionsKt.m123365x0(egdsSpannableText.m87961d(), Integer.parseInt(range.getTag()));
                    if ((inlineContent != null ? inlineContent.getEgdsStandardLink() : null) != null && (egdsStandardLink = inlineContent.getEgdsStandardLink()) != null && (linkAction = egdsStandardLink.getLinkAction()) != null && (uiLinkAction = linkAction.getUiLinkAction()) != null) {
                        function1.invoke(uiLinkAction);
                    }
                }
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: G0 */
    public static final void m98012G0(final TripsUISpotlight tripsUISpotlight, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-390434184);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUISpotlight) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-390434184, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.Summarized (ExternalRecommendationCarousel.kt:434)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i16));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, cVarM12806i, interfaceC3048aMo12172C, 48);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            if (m98056b1(tripsUISpotlight) != null) {
                interfaceC3048aMo12172C.mo12271u(1556862742);
                TripsUISpotlightCardMoreInfoTrigger tripsUISpotlightCardMoreInfoTriggerM98056b1 = m98056b1(tripsUISpotlight);
                if (tripsUISpotlightCardMoreInfoTriggerM98056b1 != null) {
                    m98037T(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), tripsUISpotlightCardMoreInfoTriggerM98056b1, interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (m98053a1(tripsUISpotlight) != null) {
                interfaceC3048aMo12172C.mo12271u(1556872331);
                TripsUISpotlightCardAvatar tripsUISpotlightCardAvatarM98053a1 = m98053a1(tripsUISpotlight);
                if (tripsUISpotlightCardAvatarM98053a1 != null) {
                    m98025N(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), tripsUISpotlightCardAvatarM98053a1, interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1018634879);
                interfaceC3048aMo12172C.mo12262r();
            }
            TripsUISpotlight.Logo logo = tripsUISpotlight.getLogo();
            UIGraphicFragment uIGraphicFragment = logo != null ? logo.getUIGraphicFragment() : null;
            interfaceC3048aMo12172C.mo12271u(1556881399);
            if (uIGraphicFragment != null) {
                C58349o.m182600k(C3519q2.m15206a(C2043r1.m7574i(C2043r1.m7557A(companion, c18518c.m48476u4(interfaceC3048aMo12172C, i16)), c18518c.m48239Q4(interfaceC3048aMo12172C, i16)), "Logo"), false, uIGraphicFragment, interfaceC3048aMo12172C, 0, 2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hu2.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33058b1.m98014H0(tripsUISpotlight, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H0 */
    public static final Unit m98014H0(TripsUISpotlight tripsUISpotlight, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98012G0(tripsUISpotlight, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I0 */
    public static final void m98016I0(final TripsUIDisclaimerDialog tripsUIDisclaimerDialog, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1629282113);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIDisclaimerDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1629282113, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.SummarizedDialog (ExternalRecommendationCarousel.kt:568)");
            }
            AbstractC7990d.c cVar = new AbstractC7990d.c(false, C76975c.m241308e(1042269609, true, new e(tripsUIDisclaimerDialog, function0), interfaceC3048aMo12172C, 54), 1, null);
            EnumC7989c enumC7989c = EnumC7989c.f41017g;
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-55560817);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: hu2.j0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C33058b1.m98018J0(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C87005e.m273033a(cVar, companion, true, enumC7989c, (Function0) objMo12199O, interfaceC3048aMo12172C, AbstractC7990d.c.f41033d | 3504, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hu2.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33058b1.m98020K0(tripsUIDisclaimerDialog, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J0 */
    public static final Unit m98018J0(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: K0 */
    public static final Unit m98020K0(TripsUIDisclaimerDialog tripsUIDisclaimerDialog, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98016I0(tripsUIDisclaimerDialog, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m98021L(final TripsUISpotlight tripsUISpotlight, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(284637275);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUISpotlight) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(284637275, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.AISummery (ExternalRecommendationCarousel.kt:404)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(true, null, C76975c.m241308e(267784428, true, new a(tripsUISpotlight), interfaceC3048aMo12172C, 54), 2, null), EnumC68177b.f272714f, null, null, null, false, false, 124, null), C2043r1.m7573h(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), 0.0f, 1, null), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hu2.z0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33058b1.m98023M(tripsUISpotlight, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* renamed from: L0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m98022L0(final p60.TripsUIDisclaimerDialog r21, kotlin.jvm.functions.Function0<kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hu2.C33058b1.m98022L0(p60.q, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: M */
    public static final Unit m98023M(TripsUISpotlight tripsUISpotlight, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98021L(tripsUISpotlight, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: M0 */
    public static final Unit m98024M0() {
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m98025N(final Modifier modifier, final TripsUISpotlightCardAvatar tripsUISpotlightCardAvatar, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-263324414);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripsUISpotlightCardAvatar) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-263324414, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.CardAvatar (ExternalRecommendationCarousel.kt:523)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            interfaceC3048aMo12172C.mo12271u(-71291380);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12203Q(tripsUISpotlightCardAvatar) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: hu2.d0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C33058b1.m98027O(context, tripsUISpotlightCardAvatar, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifier, false, null, null, (Function0) objMo12199O, 7, null);
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7434o(c18518c.m48517z5(interfaceC3048aMo12172C, i16)), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM8471d);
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
            AbstractC75423c.b bVar = new AbstractC75423c.b(new AbstractC62206h.Remote(tripsUISpotlightCardAvatar.getAvatar().getOnTripsUIImageAvatar().getImage().getImage().m120543g(), false, null, false, 14, null), null, 2, null);
            EnumC75422b enumC75422b = EnumC75422b.f305394j;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18407a.m45697b(bVar, enumC75422b, C3519q2.m15206a(C2043r1.m7587v(companion2, c18518c.m48247R4(interfaceC3048aMo12172C, i16)), "Avatar"), true, interfaceC3048aMo12172C, 3120, 0);
            String linkText = tripsUISpotlightCardAvatar.getLinkText();
            interfaceC3048aMo12172C.mo12271u(-1649567665);
            if (linkText != null) {
                C18465v0.m46468a(linkText, new AbstractC52073a.b(null, EnumC52075c.f208138i, 0, C33520k.INSTANCE.m99541d(), 5, null), C3519q2.m15206a(companion2, "NAME"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 384, 56);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hu2.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33058b1.m98029P(modifier, tripsUISpotlightCardAvatar, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: N0 */
    public static final Unit m98026N0(Function0 function0, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m98027O(Context context, TripsUISpotlightCardAvatar tripsUISpotlightCardAvatar, InterfaceC74590v interfaceC74590v) {
        m98062d1(context, tripsUISpotlightCardAvatar.getAction().getTripsUiLinkAction().getResource().getUri().getValue());
        m98077i1(interfaceC74590v, tripsUISpotlightCardAvatar.getAction().getTripsUiLinkAction().getAnalytics().getTripsUIClickstreamAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: O0 */
    public static final Unit m98028O0(Function0 function0, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m98029P(Modifier modifier, TripsUISpotlightCardAvatar tripsUISpotlightCardAvatar, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98025N(modifier, tripsUISpotlightCardAvatar, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: P0 */
    public static final Unit m98030P0(TripsUIDisclaimerDialog tripsUIDisclaimerDialog, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m98022L0(tripsUIDisclaimerDialog, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m98031Q(final TripsItemCardMedia tripsItemCardMedia, final TripsUIExternalRecommendationItemAddToItineraryButton tripsUIExternalRecommendationItemAddToItineraryButton, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        TripsItemCardGallery.Image image;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-274012033);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsItemCardMedia) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripsUIExternalRecommendationItemAddToItineraryButton) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-274012033, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.CardGalleryImage (ExternalRecommendationCarousel.kt:364)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7573h = C2043r1.m7573h(C2043r1.m7574i(companion, C42759h.m134762p(c18518c.m48151F4(interfaceC3048aMo12172C, i16) + c18518c.m48120B5(interfaceC3048aMo12172C, i16))), 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(-449460879);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: hu2.a1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C33058b1.m98033R((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7573h, false, (Function1) objMo12199O, 1, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            TripsItemCardGallery tripsItemCardGallery = tripsItemCardMedia.getTripsItemCardGallery();
            Image image2 = (tripsItemCardGallery == null || (image = tripsItemCardGallery.getImage()) == null) ? null : image.getImage();
            interfaceC3048aMo12172C.mo12271u(-1464554555);
            if (image2 != null) {
                m98081k0(image2, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            Image image3 = tripsItemCardMedia.getImage();
            interfaceC3048aMo12172C.mo12271u(-1464551995);
            if (image3 != null) {
                m98081k0(image3, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1464549262);
            if (tripsUIExternalRecommendationItemAddToItineraryButton != null) {
                C30739v0.m91733Z(c2024l.mo7508d(C1998d1.m7348k(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i16)), companion2.m12811n()), tripsUIExternalRecommendationItemAddToItineraryButton, C66892f0.m209696u(interfaceC3048aMo12172C, 0), EnumC82438h.f340256j, interfaceC3048aMo12172C, (C0083j.f360e << 6) | 3072, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hu2.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33058b1.m98035S(tripsItemCardMedia, tripsUIExternalRecommendationItemAddToItineraryButton, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Q0 */
    public static final void m98032Q0(final TripsUIDisclaimerDialog tripsUIDisclaimerDialog, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1113817816);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIDisclaimerDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1113817816, i16, -1, "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.SummarizedDialogContent (ExternalRecommendationCarousel.kt:586)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C18465v0.m46468a(tripsUIDisclaimerDialog.getPrimary(), new AbstractC52073a.e(EnumC52076d.f208150g, null, 0, null, 14, null), C3519q2.m15206a(companion, "Heading"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.e.f208129f << 3) | 384, 56);
            List<TripsUIDisclaimerDialog.Secondary> listM186380d = tripsUIDisclaimerDialog.m186380d();
            interfaceC3048aMo12172C.mo12271u(-1560970345);
            if (listM186380d != null) {
                interfaceC3048aMo12172C.mo12271u(233903935);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(context);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: hu2.l0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C33058b1.m98034R0(context, (UiLinkAction) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                m98006D0(listM186380d, (Function1) objMo12199O, C33053a.f124590a.m97994a(), interfaceC3048aMo12172C, 384);
            }
            interfaceC3048aMo12172C.mo12262r();
            m98022L0(tripsUIDisclaimerDialog, function0, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hu2.n0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33058b1.m98036S0(tripsUIDisclaimerDialog, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final Unit m98033R(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 1.0f);
        return Unit.f159932a;
    }

    /* renamed from: R0 */
    public static final Unit m98034R0(Context context, UiLinkAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        m98062d1(context, action.getResource().getUri().getValue());
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m98035S(TripsItemCardMedia tripsItemCardMedia, TripsUIExternalRecommendationItemAddToItineraryButton tripsUIExternalRecommendationItemAddToItineraryButton, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98031Q(tripsItemCardMedia, tripsUIExternalRecommendationItemAddToItineraryButton, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: S0 */
    public static final Unit m98036S0(TripsUIDisclaimerDialog tripsUIDisclaimerDialog, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98032Q0(tripsUIDisclaimerDialog, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final void m98037T(final Modifier modifier, final TripsUISpotlightCardMoreInfoTrigger tripsUISpotlightCardMoreInfoTrigger, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(898952156);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripsUISpotlightCardMoreInfoTrigger) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(898952156, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.CardMoreInfo (ExternalRecommendationCarousel.kt:475)");
            }
            interfaceC3048aMo12172C.mo12271u(-272796554);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7434o(C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            String text = tripsUISpotlightCardMoreInfoTrigger.getTrigger().getTripsMoreInfoTrigger().getText();
            Modifier.Companion companion3 = Modifier.INSTANCE;
            C18465v0.m46468a(text, new AbstractC52073a.a(null, null, 0, null, 15, null), C3519q2.m15206a(c2038p1.mo7511a(companion3, 1.0f, false), "More Info"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.a.f208125f << 3, 56);
            Integer numM195972m = C62963h.m195972m(m98048Y0(tripsUISpotlightCardMoreInfoTrigger).getToken(), "icon__", interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12271u(121420232);
            if (numM195972m != null) {
                int iIntValue = numM195972m.intValue();
                EnumC59867a enumC59867a = EnumC59867a.f237975f;
                interfaceC3048aMo12172C.mo12271u(-982861052);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(tripsUISpotlightCardMoreInfoTrigger);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: hu2.f0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C33058b1.m98039U(interfaceC53449i1, interfaceC74590vM234673a, tripsUISpotlightCardMoreInfoTrigger);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18470y.m46503d(iIntValue, enumC59867a, C3519q2.m15206a(C2258n.m8471d(companion3, false, null, null, (Function0) objMo12199O2, 7, null), "More Info Icon"), m98048Y0(tripsUISpotlightCardMoreInfoTrigger).getDescription(), C18516a.f60310a.m47391Z6(interfaceC3048aMo12172C, C18516a.f60311b), interfaceC3048aMo12172C, 48, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                TripsUIDisclaimerDialog tripsUIDisclaimerDialog = tripsUISpotlightCardMoreInfoTrigger.getDialog().getTripsUIDisclaimerDialog();
                interfaceC3048aMo12172C.mo12271u(-272749717);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: hu2.g0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C33058b1.m98041V(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                m98016I0(tripsUIDisclaimerDialog, (Function0) objMo12199O3, interfaceC3048aMo12172C, 48);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hu2.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33058b1.m98043W(modifier, tripsUISpotlightCardMoreInfoTrigger, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: U */
    public static final Unit m98039U(InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, TripsUISpotlightCardMoreInfoTrigger tripsUISpotlightCardMoreInfoTrigger) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        m98068f1(interfaceC74590v, tripsUISpotlightCardMoreInfoTrigger.getTrigger().getTripsMoreInfoTrigger().getClickstreamAnalytics().getTripsUIClickstreamAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m98041V(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m98043W(Modifier modifier, TripsUISpotlightCardMoreInfoTrigger tripsUISpotlightCardMoreInfoTrigger, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98037T(modifier, tripsUISpotlightCardMoreInfoTrigger, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final void m98045X(@NotNull final TripUIExternalRestaurantRecommendationCard card, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(card, "card");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1420429553);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(card) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1420429553, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.ExternalRecommendationCard (ExternalRecommendationCarousel.kt:137)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(62644160, true, new b(card), interfaceC3048aMo12172C, 54), 2, null), null, null, null, EnumC68178c.f272728e, false, false, 110, null), C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "External Recommendation Card"), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i | 48, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hu2.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33058b1.m98047Y(card, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: X0 */
    public static final TripsUIExternalRecommendationItemAddToItineraryButton m98046X0(TripUIExternalRestaurantRecommendationCard tripUIExternalRestaurantRecommendationCard) {
        TripUIExternalRestaurantRecommendationCard.AddToItineraryButton addToItineraryButton = tripUIExternalRestaurantRecommendationCard.getAddToItineraryButton();
        if (addToItineraryButton != null) {
            return addToItineraryButton.getTripsUIExternalRecommendationItemAddToItineraryButton();
        }
        return null;
    }

    /* renamed from: Y */
    public static final Unit m98047Y(TripUIExternalRestaurantRecommendationCard tripUIExternalRestaurantRecommendationCard, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98045X(tripUIExternalRestaurantRecommendationCard, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Y0 */
    public static final Icon m98048Y0(TripsUISpotlightCardMoreInfoTrigger tripsUISpotlightCardMoreInfoTrigger) {
        return tripsUISpotlightCardMoreInfoTrigger.getTrigger().getTripsMoreInfoTrigger().getIcon().getIcon();
    }

    /* renamed from: Z */
    public static final void m98049Z(final TripUIExternalRestaurantRecommendationCard tripUIExternalRestaurantRecommendationCard, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1532413050);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripUIExternalRestaurantRecommendationCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1532413050, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.ExternalRecommendationCardContent (ExternalRecommendationCarousel.kt:158)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-1478307708);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripUIExternalRestaurantRecommendationCard) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: hu2.u0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C33058b1.m98052a0(tripUIExternalRestaurantRecommendationCard, context, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(companion, false, null, null, (Function0) objMo12199O, 7, null);
            interfaceC3048aMo12172C.mo12271u(-1478293025);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new Function1() { // from class: hu2.v0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C33058b1.m98055b0((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM8471d, false, (Function1) objMo12199O2, 1, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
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
            TripUIExternalRestaurantRecommendationCard.Media media = tripUIExternalRestaurantRecommendationCard.getMedia();
            TripsItemCardMedia tripsItemCardMedia = media != null ? media.getTripsItemCardMedia() : null;
            interfaceC3048aMo12172C.mo12271u(-951463965);
            if (tripsItemCardMedia != null) {
                m98031Q(tripsItemCardMedia, m98046X0(tripUIExternalRestaurantRecommendationCard), interfaceC3048aMo12172C, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(modifierM7573h, c18518c.m48120B5(interfaceC3048aMo12172C, i16));
            interfaceC3048aMo12172C.mo12271u(-951454081);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new Function1() { // from class: hu2.w0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C33058b1.m98058c0((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f2 = C77028m.m241498f(modifierM7348k, false, (Function1) objMo12199O3, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f2);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48517z5(interfaceC3048aMo12172C, i16));
            interfaceC3048aMo12172C.mo12271u(1207158689);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion2.m12453a()) {
                objMo12199O4 = new Function1() { // from class: hu2.x0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C33058b1.m98061d0((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f3 = C77028m.m241498f(companion, false, (Function1) objMo12199O4, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(fVarM7434o, companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f3);
            Function0<InterfaceC3377c> function0M14357a3 = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion4.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion4.m14362f());
            m98085m0(tripUIExternalRestaurantRecommendationCard.getPrimary(), interfaceC3048aMo12172C, 0);
            TripUIExternalRestaurantRecommendationCard.Rating rating = tripUIExternalRestaurantRecommendationCard.getRating();
            TripsUIExternalRating tripsUIExternalRating = rating != null ? rating.getTripsUIExternalRating() : null;
            interfaceC3048aMo12172C.mo12271u(162941920);
            if (tripsUIExternalRating != null) {
                m98101u0(tripsUIExternalRating, interfaceC3048aMo12172C, 0);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            m98000A0(tripUIExternalRestaurantRecommendationCard.m186228h(), interfaceC3048aMo12172C, 0);
            TripUIExternalRestaurantRecommendationCard.SpotlightCard spotlightCard = tripUIExternalRestaurantRecommendationCard.getSpotlightCard();
            TripsUISpotlight tripsUISpotlight = spotlightCard != null ? spotlightCard.getTripsUISpotlight() : null;
            interfaceC3048aMo12172C.mo12271u(162947162);
            if (tripsUISpotlight != null) {
                m98021L(tripsUISpotlight, interfaceC3048aMo12172C, 0);
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hu2.y0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33058b1.m98064e0(tripUIExternalRestaurantRecommendationCard, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Z0 */
    public static final String m98050Z0(TripUIExternalRestaurantRecommendationCard tripUIExternalRestaurantRecommendationCard) {
        TripsUIExternalRecommendationCardAction tripsUIExternalRecommendationCardAction;
        TripsUILinkAction tripsUILinkAction;
        TripsUILinkAction.Resource resource;
        Uri uri;
        HttpURI httpURI;
        TripUIExternalRestaurantRecommendationCard.Action action = tripUIExternalRestaurantRecommendationCard.getAction();
        if (action == null || (tripsUIExternalRecommendationCardAction = action.getTripsUIExternalRecommendationCardAction()) == null || (tripsUILinkAction = tripsUIExternalRecommendationCardAction.getTripsUILinkAction()) == null || (resource = tripsUILinkAction.getResource()) == null || (uri = resource.getUri()) == null || (httpURI = uri.getHttpURI()) == null) {
            return null;
        }
        return httpURI.getValue();
    }

    /* renamed from: a0 */
    public static final Unit m98052a0(TripUIExternalRestaurantRecommendationCard tripUIExternalRestaurantRecommendationCard, Context context, InterfaceC74590v interfaceC74590v) {
        TripsUIExternalRecommendationCardAction tripsUIExternalRecommendationCardAction;
        TripsUILinkAction tripsUILinkAction;
        TripsUILinkAction.Analytics analytics;
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;
        String strM98050Z0 = m98050Z0(tripUIExternalRestaurantRecommendationCard);
        if (strM98050Z0 != null) {
            m98062d1(context, strM98050Z0);
        }
        TripUIExternalRestaurantRecommendationCard.Action action = tripUIExternalRestaurantRecommendationCard.getAction();
        if (action != null && (tripsUIExternalRecommendationCardAction = action.getTripsUIExternalRecommendationCardAction()) != null && (tripsUILinkAction = tripsUIExternalRecommendationCardAction.getTripsUILinkAction()) != null && (analytics = tripsUILinkAction.getAnalytics()) != null && (tripsUIClickstreamAnalytics = analytics.getTripsUIClickstreamAnalytics()) != null) {
            m98074h1(interfaceC74590v, tripsUIClickstreamAnalytics);
        }
        return Unit.f159932a;
    }

    /* renamed from: a1 */
    public static final TripsUISpotlightCardAvatar m98053a1(TripsUISpotlight tripsUISpotlight) {
        TripsUISpotlightCardFooterAction tripsUISpotlightCardFooterAction;
        TripsUISpotlight.FooterAction footerAction = tripsUISpotlight.getFooterAction();
        if (footerAction == null || (tripsUISpotlightCardFooterAction = footerAction.getTripsUISpotlightCardFooterAction()) == null) {
            return null;
        }
        return tripsUISpotlightCardFooterAction.getTripsUISpotlightCardAvatar();
    }

    /* renamed from: b0 */
    public static final Unit m98055b0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: b1 */
    public static final TripsUISpotlightCardMoreInfoTrigger m98056b1(TripsUISpotlight tripsUISpotlight) {
        TripsUISpotlightCardFooterAction tripsUISpotlightCardFooterAction;
        TripsUISpotlight.FooterAction footerAction = tripsUISpotlight.getFooterAction();
        if (footerAction == null || (tripsUISpotlightCardFooterAction = footerAction.getTripsUISpotlightCardFooterAction()) == null) {
            return null;
        }
        return tripsUISpotlightCardFooterAction.getTripsUISpotlightCardMoreInfoTrigger();
    }

    /* renamed from: c0 */
    public static final Unit m98058c0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, -1.0f);
        return Unit.f159932a;
    }

    /* renamed from: c1 */
    public static final Icon m98059c1(EgdsGraphicText egdsGraphicText) {
        UIGraphicFragment.OnIcon onIcon = egdsGraphicText.getGraphic().getUIGraphicFragment().getOnIcon();
        if (onIcon != null) {
            return onIcon.getIcon();
        }
        return null;
    }

    /* renamed from: d0 */
    public static final Unit m98061d0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: d1 */
    public static final void m98062d1(Context context, String str) {
        context.startActivity(new Intent("android.intent.action.VIEW", android.net.Uri.parse(str)));
    }

    /* renamed from: e0 */
    public static final Unit m98064e0(TripUIExternalRestaurantRecommendationCard tripUIExternalRestaurantRecommendationCard, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98049Z(tripUIExternalRestaurantRecommendationCard, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e1 */
    public static final TripUIExternalRestaurantRecommendationCard m98065e1(@NotNull TripsUIExternalRecommendationsSearchResultsSuccessResponse tripsUIExternalRecommendationsSearchResultsSuccessResponse, int i14) {
        Intrinsics.checkNotNullParameter(tripsUIExternalRecommendationsSearchResultsSuccessResponse, "<this>");
        return tripsUIExternalRecommendationsSearchResultsSuccessResponse.m186183a().get(i14).getTripsUIExternalRecommendationSearchResultsCard().getTripUIExternalRestaurantRecommendationCard();
    }

    /* renamed from: f0 */
    public static final void m98067f0(@NotNull final TripsUIExternalRecommendationsSearchResultsSuccessResponse data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1466158648);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1466158648, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.ExternalRecommendationCarousel (ExternalRecommendationCarousel.kt:105)");
            }
            int i16 = i15;
            ScrollState scrollStateM6664c = ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12271u(-1891752025);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-1891747677);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: hu2.q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C33058b1.m98076i0(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM182576b = C58339e.m182576b(companion2, null, (Function0) objMo12199O2, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM182576b);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048aMo12172C.mo12271u(1198842223);
            if (m98070g0(interfaceC53449i1)) {
                interfaceC3048aMo12172C.mo12271u(1198844073);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12203Q(tracking);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new c(data, tracking, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(data, (Function2) objMo12199O3, interfaceC3048aMo12172C, i16 & 14);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C46540c.m146579d(data.m186183a().size(), scrollStateM6664c, C3519q2.m15206a(companion2, "External Recommendation Carousel"), false, false, null, null, null, new CarouselFreeScrollPeekStyle(C18518c.f60317a.m48493w5(interfaceC3048aMo12172C, C18518c.f60318b), null), AbstractC53901a.b.f216058b, null, null, null, null, C76975c.m241308e(-557695143, true, new d(data), interfaceC3048aMo12172C, 54), interfaceC3048a2, (CarouselFreeScrollPeekStyle.f216064d << 24) | 384 | (AbstractC53901a.b.f216059c << 27), 24576, 15608);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hu2.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33058b1.m98079j0(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f1 */
    public static final void m98068f1(InterfaceC74590v interfaceC74590v, TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        interfaceC74590v.track(C30706f.m91649b(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent()), tripsUIClickstreamAnalytics.getPayload());
    }

    /* renamed from: g0 */
    public static final boolean m98070g0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: g1 */
    public static final void m98071g1(InterfaceC74590v interfaceC74590v, TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        interfaceC74590v.track(C30706f.m91655h(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent()), tripsUIClickstreamAnalytics.getPayload());
    }

    /* renamed from: h0 */
    public static final void m98073h0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: h1 */
    public static final void m98074h1(InterfaceC74590v interfaceC74590v, TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        interfaceC74590v.track(C30706f.m91659l(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent()), tripsUIClickstreamAnalytics.getPayload());
    }

    /* renamed from: i0 */
    public static final Unit m98076i0(InterfaceC53449i1 interfaceC53449i1) {
        m98073h0(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: i1 */
    public static final void m98077i1(InterfaceC74590v interfaceC74590v, TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        interfaceC74590v.track(C30706f.m91660m(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent()), tripsUIClickstreamAnalytics.getPayload());
    }

    /* renamed from: j0 */
    public static final Unit m98079j0(TripsUIExternalRecommendationsSearchResultsSuccessResponse tripsUIExternalRecommendationsSearchResultsSuccessResponse, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98067f0(tripsUIExternalRecommendationsSearchResultsSuccessResponse, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final void m98081k0(final Image image, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-31084841);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(image) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-31084841, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.GalleryImage (ExternalRecommendationCarousel.kt:390)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(new AbstractC62206h.Remote(image.m120543g(), false, null, false, 14, null), C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "Card Gallery Image"), null, null, EnumC62199a.f247576m, null, EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048a2, 1597488, 0, 8108);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hu2.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33058b1.m98083l0(image, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l0 */
    public static final Unit m98083l0(Image image, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98081k0(image, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final void m98085m0(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1579019036);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1579019036, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.Heading (ExternalRecommendationCarousel.kt:209)");
            }
            C18465v0.m46468a(str, new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), C3519q2.m15206a(Modifier.INSTANCE, "Heading"), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | 384 | (AbstractC52073a.c.f208127f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hu2.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33058b1.m98087n0(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n0 */
    public static final Unit m98087n0(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98085m0(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o0 */
    public static final void m98089o0(final TripsUIExternalItemIconRating tripsUIExternalItemIconRating, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2144566545);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIExternalItemIconRating) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2144566545, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.IconRating (ExternalRecommendationCarousel.kt:236)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b));
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, cVarM12806i, interfaceC3048aMo12172C, 48);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            String text = tripsUIExternalItemIconRating.getText();
            interfaceC3048aMo12172C.mo12271u(1053076941);
            if (text != null) {
                m98105w0(text, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18445n0.m46170a((float) tripsUIExternalItemIconRating.getRating().getEgdsIconRating().getRating(), null, Intrinsics.m123810e(tripsUIExternalItemIconRating.getRating().getEgdsIconRating().getIcon().getIcon().getToken(), "alternate"), null, interfaceC3048aMo12172C, 0, 10);
            String trailingText = tripsUIExternalItemIconRating.getTrailingText();
            interfaceC3048aMo12172C.mo12271u(1053086295);
            if (trailingText != null) {
                m98109y0(trailingText, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hu2.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33058b1.m98091p0(tripsUIExternalItemIconRating, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p0 */
    public static final Unit m98091p0(TripsUIExternalItemIconRating tripsUIExternalItemIconRating, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98089o0(tripsUIExternalItemIconRating, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q0 */
    public static final void m98093q0(final EgdsGraphicText egdsGraphicText, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1898349397);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsGraphicText) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1898349397, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.IconSecondaryText (ExternalRecommendationCarousel.kt:340)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, cVarM12806i, interfaceC3048aMo12172C, 48);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Icon iconM98059c1 = m98059c1(egdsGraphicText);
            String token = iconM98059c1 != null ? iconM98059c1.getToken() : null;
            interfaceC3048aMo12172C.mo12271u(-1816877100);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1816876322);
            if (numM195972m != null) {
                AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(numM195972m.intValue(), interfaceC3048aMo12172C, 0);
                Icon iconM98059c12 = m98059c1(egdsGraphicText);
                EnumC59867a enumC59867aM213507b = C68031g.m213507b(iconM98059c12 != null ? iconM98059c12.getSize() : null);
                Icon iconM98059c13 = m98059c1(egdsGraphicText);
                C18470y.m46501b(abstractC31158cM223049c, enumC59867aM213507b, null, null, C68032h.m213511b(iconM98059c13 != null ? iconM98059c13.getTheme() : null), interfaceC3048aMo12172C, 0, 12);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(egdsGraphicText.getText(), new AbstractC52073a.b(null, null, 0, null, 15, null), C3519q2.m15206a(companion, "Description"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 384, 56);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hu2.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33058b1.m98095r0(egdsGraphicText, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r0 */
    public static final Unit m98095r0(EgdsGraphicText egdsGraphicText, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98093q0(egdsGraphicText, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s0 */
    public static final void m98097s0(final TripsUIExternalItemImageRating tripsUIExternalItemImageRating, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-668826549);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIExternalItemImageRating) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-668826549, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.ImageRating (ExternalRecommendationCarousel.kt:257)");
            }
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48517z5(interfaceC3048aMo12172C, i16));
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, cVarM12806i, interfaceC3048aMo12172C, 48);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            String text = tripsUIExternalItemImageRating.getText();
            interfaceC3048aMo12172C.mo12271u(234441581);
            if (text != null) {
                m98105w0(text, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18399a0.m45666b(new AbstractC62206h.Remote(tripsUIExternalItemImageRating.getRating().getImage().m120543g(), false, null, false, 12, null), C3519q2.m15206a(companion, "Rating Image"), null, new AbstractC62205g.SizeValue(c18518c.m48128C5(interfaceC3048aMo12172C, i16), C42759h.m134762p(c18518c.m48485v5(interfaceC3048aMo12172C, i16) + c18518c.m48485v5(interfaceC3048aMo12172C, i16)), null), EnumC62199a.f247576m, null, EnumC62201c.f247586d, 0, false, null, null, null, null, interfaceC3048aMo12172C, 1597488, 0, 8100);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            String trailingText = tripsUIExternalItemImageRating.getTrailingText();
            interfaceC3048aMo12172C.mo12271u(234462423);
            if (trailingText != null) {
                m98109y0(trailingText, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hu2.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33058b1.m98099t0(tripsUIExternalItemImageRating, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t0 */
    public static final Unit m98099t0(TripsUIExternalItemImageRating tripsUIExternalItemImageRating, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98097s0(tripsUIExternalItemImageRating, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u0 */
    public static final void m98101u0(final TripsUIExternalRating tripsUIExternalRating, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-486796748);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIExternalRating) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-486796748, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.Rating (ExternalRecommendationCarousel.kt:221)");
            }
            if (tripsUIExternalRating.getTripsUIExternalItemImageRating() != null) {
                interfaceC3048aMo12172C.mo12271u(-1636216212);
                m98097s0(tripsUIExternalRating.getTripsUIExternalItemImageRating(), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (tripsUIExternalRating.getTripsUIExternalItemIconRating() != null) {
                interfaceC3048aMo12172C.mo12271u(-1636071442);
                m98089o0(tripsUIExternalRating.getTripsUIExternalItemIconRating(), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1635982844);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hu2.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33058b1.m98103v0(tripsUIExternalRating, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v0 */
    public static final Unit m98103v0(TripsUIExternalRating tripsUIExternalRating, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98101u0(tripsUIExternalRating, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w0 */
    public static final void m98105w0(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-934140128);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-934140128, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.RatingText (ExternalRecommendationCarousel.kt:287)");
            }
            C18465v0.m46468a(str, new AbstractC52073a.b(EnumC52076d.f208148e, null, 0, null, 14, null), C3519q2.m15206a(Modifier.INSTANCE, "Rating Text"), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | 384 | (AbstractC52073a.b.f208126f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hu2.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33058b1.m98107x0(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x0 */
    public static final Unit m98107x0(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98105w0(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y0 */
    public static final void m98109y0(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1130428508);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1130428508, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.externalRecommendationsSearch.RatingTrailingText (ExternalRecommendationCarousel.kt:297)");
            }
            C18465v0.m46468a(str, new AbstractC52073a.b(EnumC52076d.f208148e, null, 0, null, 14, null), C3519q2.m15206a(Modifier.INSTANCE, "Rating Trailing Text"), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | 384 | (AbstractC52073a.b.f208126f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hu2.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33058b1.m98111z0(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z0 */
    public static final Unit m98111z0(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98109y0(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
