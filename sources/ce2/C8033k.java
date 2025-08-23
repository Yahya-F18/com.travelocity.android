package ce2;

import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2811s2;
import androidx.compose.material.RippleConfiguration;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.AbstractC7918j1;
import ce2.C8033k;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18460t;
import com.expediagroup.egds.tokens.C18518c;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import du3.C23268a;
import fd2.AbstractC27003b0;
import fd2.C27001a0;
import fd2.LodgingPropertiesCarouselData;
import java.util.List;
import java.util.Map;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import md3.AbstractC52077e;
import nc3.EGDSExpandoListItem;
import org.jetbrains.annotations.NotNull;
import p305i0.RippleAlpha;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p723x0.C81225c;
import pb2.C59845s;
import re2.C65322l;
import re2.ShoppingRangeIndicatorCardData;
import rr1.AbstractC65899b;
import rz2.C66903q;
import sb3.EnumC68177b;
import sr1.C69617b;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import v20.ShoppingBannerFragment;
import xv3.InterfaceC84103o0;

/* compiled from: NestedListingExpandoCardContainer.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aD\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a@\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0003\u001a\u00020\u00022!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a+\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001f\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001aF\u0010$\u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010\"2!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0003¢\u0006\u0004\b$\u0010%\" \u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(\"\u001a\u0010/\u001a\u00020*8AX\u0080\u0004¢\u0006\f\u0012\u0004\b-\u0010.\u001a\u0004\b+\u0010,¨\u00060²\u0006\u000e\u0010\u0012\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lce2/a;", "data", "Lkotlin/Function1;", "Lcd2/j1;", "Lkotlin/ParameterName;", "name", "interaction", "", "onCarouselPropertyCardClick", "n", "(Landroidx/compose/ui/Modifier;Lce2/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "Lnc3/a;", "w", "(Lce2/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Ljava/util/List;", "", "isExpanded", "Lce2/l;", "layout", "j", "(ZLce2/l;Landroidx/compose/runtime/a;I)V", "Lrr1/b;", "graphic", "", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "l", "(Lrr1/b;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "p", "(Landroidx/compose/ui/Modifier;Lrr1/b;Landroidx/compose/runtime/a;I)V", "Lre2/a;", "shoppingRangeIndicatorCardData", "Lfd2/f;", "lodgingPropertiesCarouselData", "h", "(Lre2/a;Lfd2/f;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/Map;", "uisHotelSearchPageIdentityAnalytics", "Landroidx/compose/material/q2;", "B", "(Landroidx/compose/runtime/a;I)Landroidx/compose/material/q2;", "getNoRippleTheme$annotations", "()V", "noRippleTheme", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ce2.k */
/* loaded from: classes19.dex */
public final class C8033k {

    /* renamed from: a */
    @NotNull
    public static final Map<String, String> f41319a = C41077t.m123594n(TuplesKt.m122991a("schema", CarConstants.KEY_PAGE_IDENTITY), TuplesKt.m122991a(RewardsTrackingProviderFactoryKt.EVENTS, RewardsTrackingProviderFactoryKt.ANALYTICS_MICRO_MESSAGES), TuplesKt.m122991a(RewardsTrackingProviderFactoryKt.PAGE_IDENTITY, "{\"funnelLocation\":20,\"lineOfBusiness\":\"H\",\"pageIdentifier\":\"page.Hotel-Search\"}"));

    /* compiled from: NestedListingExpandoCardContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ce2.k$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ NestedListingExpandoCardContainerData f41320d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f41321e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f41322f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(NestedListingExpandoCardContainerData nestedListingExpandoCardContainerData, Function1<? super AbstractC7918j1, Unit> function1, Modifier modifier) {
            this.f41320d = nestedListingExpandoCardContainerData;
            this.f41321e = function1;
            this.f41322f = modifier;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m33067h(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241675z(semantics);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m33068g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1424183588, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.nestedlistingexpando.NestedListingExpandoCardContainer.<anonymous> (NestedListingExpandoCardContainer.kt:70)");
            }
            List listM33062w = C8033k.m33062w(this.f41320d, this.f41321e, interfaceC3048a, 0);
            Modifier modifierM6778d = C1882e.m6778d(C3080h.m12843a(this.f41322f, C18436j.m46035y(interfaceC3048a, 0)), EnumC68177b.f272714f.m213910b(interfaceC3048a, 6), null, 2, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7350m = C1998d1.m7350m(C1998d1.m7352o(modifierM6778d, 0.0f, 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048a, i15), 7, null), c18518c.m48120B5(interfaceC3048a, i15), 0.0f, 2, null);
            interfaceC3048a.mo12271u(2047960104);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ce2.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C8033k.a.m33067h((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18460t.m46397a(listM33062w, C77028m.m241498f(modifierM7350m, false, (Function1) objMo12199O, 1, null), false, false, false, interfaceC3048a, 3456, 16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m33068g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: NestedListingExpandoCardContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.nestedlistingexpando.NestedListingExpandoCardContainerKt$NestedListingExpandoCardContainer$2$1", m123675f = "NestedListingExpandoCardContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ce2.k$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f41323d;

        /* renamed from: e */
        public final /* synthetic */ NestedListingExpandoCardContainerData f41324e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f41325f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(NestedListingExpandoCardContainerData nestedListingExpandoCardContainerData, InterfaceC74590v interfaceC74590v, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f41324e = nestedListingExpandoCardContainerData;
            this.f41325f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f41324e, this.f41325f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f41323d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ClientSideImpressionEventAnalytics impressionAnalytics = this.f41324e.getImpressionAnalytics();
            if (impressionAnalytics != null) {
                this.f41325f.trackEvent(impressionAnalytics.getReferrerId(), impressionAnalytics.getLinkName(), impressionAnalytics.getEvent(), C8033k.f41319a);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: NestedListingExpandoCardContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ce2.k$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ NestedListingExpandoCardContainerData f41326d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f41327e;

        public c(NestedListingExpandoCardContainerData nestedListingExpandoCardContainerData, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f41326d = nestedListingExpandoCardContainerData;
            this.f41327e = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m33069a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-223503036, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.nestedlistingexpando.expandoItems.<anonymous> (NestedListingExpandoCardContainer.kt:112)");
            }
            C8033k.m33049j(C8033k.m33064y(this.f41327e), this.f41326d.getLayout(), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m33069a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: NestedListingExpandoCardContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ce2.k$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ NestedListingExpandoCardContainerData f41328d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f41329e;

        /* JADX WARN: Multi-variable type inference failed */
        public d(NestedListingExpandoCardContainerData nestedListingExpandoCardContainerData, Function1<? super AbstractC7918j1, Unit> function1) {
            this.f41328d = nestedListingExpandoCardContainerData;
            this.f41329e = function1;
        }

        /* renamed from: a */
        public final void m33070a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(703251717, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.nestedlistingexpando.expandoItems.<anonymous> (NestedListingExpandoCardContainer.kt:118)");
            }
            C8033k.m33047h(this.f41328d.getShoppingRangeIndicatorCardData(), this.f41328d.getLodgingPropertiesCarouselData(), this.f41329e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m33070a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m33038A(NestedListingExpandoCardContainerData nestedListingExpandoCardContainerData, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, boolean z14) {
        m33065z(interfaceC53449i1, z14);
        ClientSideAnalytics expandAnalytics = z14 ? nestedListingExpandoCardContainerData.getExpandAnalytics() : nestedListingExpandoCardContainerData.getCollapseAnalytics();
        if (expandAnalytics != null) {
            String referrerId = expandAnalytics.getReferrerId();
            String linkName = expandAnalytics.getLinkName();
            vr0 eventType = expandAnalytics.getEventType();
            interfaceC74590v.trackEvent(referrerId, linkName, eventType != null ? eventType.getRawValue() : null, f41319a);
        }
        return Unit.f159932a;
    }

    @JvmName
    @NotNull
    /* renamed from: B */
    public static final RippleConfiguration m33039B(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-559210199);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-559210199, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.nestedlistingexpando.<get-noRippleTheme> (NestedListingExpandoCardContainer.kt:237)");
        }
        RippleConfiguration rippleConfiguration = new RippleConfiguration(Color.INSTANCE.m13138h(), new RippleAlpha(0.0f, 0.0f, 0.0f, 0.0f), null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return rippleConfiguration;
    }

    /* renamed from: h */
    public static final void m33047h(final ShoppingRangeIndicatorCardData shoppingRangeIndicatorCardData, final LodgingPropertiesCarouselData lodgingPropertiesCarouselData, final Function1<? super AbstractC7918j1, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1326229424);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(shoppingRangeIndicatorCardData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(lodgingPropertiesCarouselData) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1326229424, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.nestedlistingexpando.ExpandoContent (NestedListingExpandoCardContainer.kt:212)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "NestedListingExpandoCardContainer Content");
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
            interfaceC3048aMo12172C.mo12271u(-1992130306);
            if (shoppingRangeIndicatorCardData != null) {
                C65322l.m204346q(C3519q2.m15206a(companion, "NestedListingExpandoCardContainer Shopping Range Card"), shoppingRangeIndicatorCardData, interfaceC3048aMo12172C, 6, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1992120585);
            if (lodgingPropertiesCarouselData != null) {
                C27001a0.m80130I(null, lodgingPropertiesCarouselData, AbstractC27003b0.b.f99004g, 0, null, false, null, function1, interfaceC3048aMo12172C, ((i15 << 15) & 29360128) | 200064, 81);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ce2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C8033k.m33048i(shoppingRangeIndicatorCardData, lodgingPropertiesCarouselData, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m33048i(ShoppingRangeIndicatorCardData shoppingRangeIndicatorCardData, LodgingPropertiesCarouselData lodgingPropertiesCarouselData, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m33047h(shoppingRangeIndicatorCardData, lodgingPropertiesCarouselData, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m33049j(final boolean z14, final NestedListingExpandoLayout nestedListingExpandoLayout, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(248047897);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(nestedListingExpandoLayout) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(248047897, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.nestedlistingexpando.ExpandoLayout (NestedListingExpandoCardContainer.kt:144)");
            }
            ShoppingListingExpandoCardContainerLayout shoppingListingExpandoCardContainer = nestedListingExpandoLayout.getShoppingListingExpandoCardContainer();
            interfaceC3048aMo12172C.mo12271u(1639161039);
            if (shoppingListingExpandoCardContainer != null) {
                m33051l(C69617b.f279035a.m217415a(shoppingListingExpandoCardContainer.getGraphic(), interfaceC3048aMo12172C, C69617b.f279037c << 3), z14 ? shoppingListingExpandoCardContainer.getExpandedLabel() : shoppingListingExpandoCardContainer.getCollapsedLabel(), shoppingListingExpandoCardContainer.getSubtitle(), interfaceC3048aMo12172C, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            ShoppingBannerFragment shoppingBanner = nestedListingExpandoLayout.getShoppingBanner();
            if (shoppingBanner != null) {
                C59845s.m187076k(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), shoppingBanner, false, EnumC68177b.f272714f, null, interfaceC3048aMo12172C, 3456, 16);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ce2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C8033k.m33050k(z14, nestedListingExpandoLayout, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m33050k(boolean z14, NestedListingExpandoLayout nestedListingExpandoLayout, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m33049j(z14, nestedListingExpandoLayout, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m33051l(final AbstractC65899b abstractC65899b, String str, final String str2, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final String str3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-687109738);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(abstractC65899b) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str3 = str;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-687109738, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.nestedlistingexpando.ExpandoTitle (NestedListingExpandoCardContainer.kt:163)");
            }
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48120B5(interfaceC3048aMo12172C, i16));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            m33055p(C3519q2.m15206a(C2038p1.f10238a.mo7513c(companion, companion2.m12806i()), "NestedListingExpandoCardContainer Graphic"), abstractC65899b, interfaceC3048aMo12172C, (i15 << 3) & 112);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7434o(c18518c.m48517z5(interfaceC3048aMo12172C, i16)), companion2.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-940592316);
            if (str == null) {
                str3 = str;
            } else {
                C18400a1.m45686b(str, AbstractC52077e.h.f208223b, C3519q2.m15206a(companion, "NestedListingExpandoCardContainer Title"), null, true, null, null, 0, interfaceC3048aMo12172C, (AbstractC52077e.h.f208232k << 3) | 24960, 232);
                str3 = str;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-940581880);
            if (str2 != null) {
                C18400a1.m45686b(str2, AbstractC52077e.u.f208350b, C3519q2.m15206a(companion, "NestedListingExpandoCardContainer Subtitle"), null, true, null, null, 0, interfaceC3048aMo12172C, (AbstractC52077e.u.f208359k << 3) | 24960, 232);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ce2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C8033k.m33052m(abstractC65899b, str3, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m33052m(AbstractC65899b abstractC65899b, String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m33051l(abstractC65899b, str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m33053n(Modifier modifier, @NotNull final NestedListingExpandoCardContainerData data, @NotNull final Function1<? super AbstractC7918j1, Unit> onCarouselPropertyCardClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onCarouselPropertyCardClick, "onCarouselPropertyCardClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2076385820);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onCarouselPropertyCardClick) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2076385820, i16, -1, "com.eg.shareduicomponents.lodging.propertyListing.nestedlistingexpando.NestedListingExpandoCardContainer (NestedListingExpandoCardContainer.kt:68)");
            }
            C53482q.m167585a(C2811s2.m11177d().m167645d(m33039B(interfaceC3048aMo12172C, 0)), C76975c.m241308e(1424183588, true, new a(data, onCarouselPropertyCardClick, modifier), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C53504v1.f214261i | 48);
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Boolean bool = Boolean.TRUE;
            interfaceC3048aMo12172C.mo12271u(191803638);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new b(data, tracking, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ce2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C8033k.m33054o(modifier2, data, onCarouselPropertyCardClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m33054o(Modifier modifier, NestedListingExpandoCardContainerData nestedListingExpandoCardContainerData, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m33053n(modifier, nestedListingExpandoCardContainerData, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0082  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m33055p(final androidx.compose.p019ui.Modifier r9, rr1.AbstractC65899b r10, androidx.compose.runtime.InterfaceC3048a r11, final int r12) {
        /*
            r0 = -974109851(0xffffffffc5f04365, float:-7688.4243)
            androidx.compose.runtime.a r6 = r11.mo12172C(r0)
            r11 = r12 & 6
            if (r11 != 0) goto L16
            boolean r11 = r6.mo12268t(r9)
            if (r11 == 0) goto L13
            r11 = 4
            goto L14
        L13:
            r11 = 2
        L14:
            r11 = r11 | r12
            goto L17
        L16:
            r11 = r12
        L17:
            r1 = r12 & 48
            if (r1 != 0) goto L27
            boolean r1 = r6.mo12268t(r10)
            if (r1 == 0) goto L24
            r1 = 32
            goto L26
        L24:
            r1 = 16
        L26:
            r11 = r11 | r1
        L27:
            r1 = r11 & 19
            r2 = 18
            if (r1 != r2) goto L3a
            boolean r1 = r6.mo12229d()
            if (r1 != 0) goto L34
            goto L3a
        L34:
            r6.mo12256p()
            r1 = r10
            goto Lad
        L3a:
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto L46
            r1 = -1
            java.lang.String r2 = "com.eg.shareduicomponents.lodging.propertyListing.nestedlistingexpando.SpotlightGraphicVO (NestedListingExpandoCardContainer.kt:194)"
            androidx.compose.runtime.C3049b.m12472S(r0, r11, r1, r2)
        L46:
            boolean r0 = r10 instanceof rr1.IconVO
            if (r0 == 0) goto L82
            r0 = r10
            rr1.c r0 = (rr1.IconVO) r0
            md0.vh1 r1 = r0.getSpotlight()
            if (r1 == 0) goto L82
            r1 = -303779472(0xffffffffede4b170, float:-8.8471364E27)
            r6.mo12271u(r1)
            int r1 = r0.getId()
            md0.vh1 r2 = r0.getSpotlight()
            pc3.b r2 = s72.C68032h.m213510a(r2)
            if (r2 != 0) goto L69
            pc3.b r2 = pc3.EnumC59868b.f237984f
        L69:
            r4 = r2
            java.lang.String r0 = r0.getContentDescription()
            if (r0 != 0) goto L72
            java.lang.String r0 = ""
        L72:
            r5 = r0
            int r11 = r11 << 3
            r7 = r11 & 112(0x70, float:1.57E-43)
            r8 = 4
            r3 = 0
            r2 = r9
            com.expediagroup.egds.components.core.composables.C18472z.m46563a(r1, r2, r3, r4, r5, r6, r7, r8)
            r6.mo12262r()
            r1 = r10
            goto La4
        L82:
            r0 = -303508997(0xffffffffede8d1fb, float:-9.0067966E27)
            r6.mo12271u(r0)
            com.expediagroup.egds.tokens.c r0 = com.expediagroup.egds.tokens.C18518c.f60317a
            int r1 = com.expediagroup.egds.tokens.C18518c.f60318b
            float r0 = r0.m48354f2(r6, r1)
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.C2043r1.m7587v(r9, r0)
            int r11 = r11 >> 3
            r7 = r11 & 14
            r8 = 28
            r3 = 0
            r4 = 0
            r5 = 0
            r1 = r10
            ra2.C63916d.m198792b(r1, r2, r3, r4, r5, r6, r7, r8)
            r6.mo12262r()
        La4:
            boolean r10 = androidx.compose.runtime.C3049b.m12463J()
            if (r10 == 0) goto Lad
            androidx.compose.runtime.C3049b.m12471R()
        Lad:
            n0.i2 r10 = r6.mo12181F()
            if (r10 == 0) goto Lbb
            ce2.d r11 = new ce2.d
            r11.<init>()
            r10.mo12535a(r11)
        Lbb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ce2.C8033k.m33055p(androidx.compose.ui.Modifier, rr1.b, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: q */
    public static final Unit m33056q(Modifier modifier, AbstractC65899b abstractC65899b, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m33055p(modifier, abstractC65899b, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final List<EGDSExpandoListItem> m33062w(final NestedListingExpandoCardContainerData nestedListingExpandoCardContainerData, Function1<? super AbstractC7918j1, Unit> function1, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1145176195);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1145176195, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.nestedlistingexpando.expandoItems (NestedListingExpandoCardContainer.kt:104)");
        }
        Object[] objArr = new Object[0];
        interfaceC3048a.mo12271u(-1359156907);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(nestedListingExpandoCardContainerData);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: ce2.f
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8033k.m33063x(nestedListingExpandoCardContainerData);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048a, 0, 6);
        final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
        boolean zM33064y = m33064y(interfaceC53449i1);
        InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-223503036, true, new c(nestedListingExpandoCardContainerData, interfaceC53449i1), interfaceC3048a, 54);
        InterfaceC76973a interfaceC76973aM241308e2 = C76975c.m241308e(703251717, true, new d(nestedListingExpandoCardContainerData, function1), interfaceC3048a, 54);
        interfaceC3048a.mo12271u(-1359131620);
        boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC53449i1) | interfaceC3048a.mo12203Q(nestedListingExpandoCardContainerData) | interfaceC3048a.mo12203Q(tracking);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function1() { // from class: ce2.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8033k.m33038A(nestedListingExpandoCardContainerData, interfaceC53449i1, tracking, ((Boolean) obj).booleanValue());
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        List<EGDSExpandoListItem> listM123518e = C41062e.m123518e(new EGDSExpandoListItem(interfaceC76973aM241308e, interfaceC76973aM241308e2, zM33064y, (Function1) objMo12199O2));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return listM123518e;
    }

    /* renamed from: x */
    public static final InterfaceC53449i1 m33063x(NestedListingExpandoCardContainerData nestedListingExpandoCardContainerData) {
        Boolean isExpandedByDefault = nestedListingExpandoCardContainerData.getIsExpandedByDefault();
        return C53513x2.m167685f(Boolean.valueOf(isExpandedByDefault != null ? isExpandedByDefault.booleanValue() : false), null, 2, null);
    }

    /* renamed from: y */
    public static final boolean m33064y(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: z */
    public static final void m33065z(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }
}
