package com.expedia.cars.components;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.C3274k;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3323l;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.cars.common.CarsInteraction;
import com.expedia.cars.common.TripsSaveItemVMProviderKt;
import com.expedia.cars.components.CarOfferCardKt;
import com.expedia.cars.utils.CarFeaturesList;
import com.expedia.cars.utils.OfferCardTestingTags;
import com.expedia.cars.utils.ResourceExtensionsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kb2.TripsSaveItemVM;
import ke.Image;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.wn3;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p607t1.C71327f;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import s30.TripsSaveItem;
import sb3.EGDSCardContent;
import tl.CarAction;
import tl.CarAnalytics;
import tl.CarOfferBadge;
import tl.CarOfferCard;
import tl.CarOfferVendorLocationInfo;
import tl.CarsRichText;
import tl.OfferPriceSummary;
import tl.VehicleDetails;

/* compiled from: CarOfferCard.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001as\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042(\u0010\u000b\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\u00062\b\b\u0002\u0010\r\u001a\u00020\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001ag\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\u000e2(\u0010\u000b\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\u0006H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a;\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\u000eH\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a'\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a3\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00042\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\u000e2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a!\u0010\u001d\u001a\u00020\n2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001f\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001f\u0010 \u001a5\u0010&\u001a\u00020\n2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010#H\u0007¢\u0006\u0004\b&\u0010'\u001a!\u0010(\u001a\u00020\n2\u0006\u0010$\u001a\u00020#2\b\u0010%\u001a\u0004\u0018\u00010#H\u0007¢\u0006\u0004\b(\u0010)\u001a\u001d\u0010-\u001a\u00020\n2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*H\u0007¢\u0006\u0004\b-\u0010.\u001a!\u0010/\u001a\u00020\n2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b/\u00100\u001a\u001d\u00103\u001a\u00020\n2\f\u00102\u001a\b\u0012\u0004\u0012\u0002010*H\u0007¢\u0006\u0004\b3\u0010.\u001a\u0017\u00104\u001a\u00020\n2\u0006\u00102\u001a\u000201H\u0003¢\u0006\u0004\b4\u00105\u001a/\u0010:\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u00107\u001a\u0004\u0018\u0001062\b\b\u0002\u00109\u001a\u000208H\u0007¢\u0006\u0004\b:\u0010;¨\u0006<"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Ltl/c3;", "data", "Lkotlin/Function4;", "Ltl/c3$f;", "Ltl/j;", "", "", "onClick", "", "isCaliforniaPriceEnabled", "Lkotlin/Function1;", "Lcom/expedia/cars/common/CarsInteraction;", "interaction", "CarOfferCard", "(Landroidx/compose/ui/Modifier;ILtl/c3;Lkotlin/jvm/functions/Function4;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lsb3/d;", "cardContent", "(ILtl/c3;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;II)Lsb3/d;", "ContentBox", "(ILtl/c3;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "ContentRow", "(ILtl/c3;ZLandroidx/compose/runtime/a;I)V", "cardData", "TripSaveItem", "(Ltl/c3;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "VehicleDetailsImage", "(ILtl/c3;Landroidx/compose/runtime/a;II)V", "RecommendationPrice", "(Ltl/c3;ZLandroidx/compose/runtime/a;I)V", "Ltl/ma;", "vehicle", "Ltl/v3;", "pickupLoc", "dropOffLoc", "VehicleDetails", "(ILtl/ma;Ltl/v3;Ltl/v3;Landroidx/compose/runtime/a;II)V", "VendorLocation", "(Ltl/v3;Ltl/v3;Landroidx/compose/runtime/a;I)V", "", "Ltl/c3$g;", "offerBadges", "OfferBadges", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "VehicleHeader", "(ILtl/ma;Landroidx/compose/runtime/a;II)V", "Ltl/ma$a;", C20314k.a.f69536h, "CarFeatures", "FeatureItem", "(Ltl/ma$a;Landroidx/compose/runtime/a;I)V", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Landroidx/compose/ui/layout/l;", "contentScale", "PopulateImage", "(Landroidx/compose/ui/Modifier;Lke/c2;Landroidx/compose/ui/layout/l;Landroidx/compose/runtime/a;II)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarOfferCardKt {

    /* compiled from: CarOfferCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.components.CarOfferCardKt$cardContent$1 */
    public static final class C132111 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ CarOfferCard $data;
        final /* synthetic */ int $index;
        final /* synthetic */ Function1<CarsInteraction, Unit> $interaction;
        final /* synthetic */ boolean $isCaliforniaPriceEnabled;
        final /* synthetic */ Function4<CarOfferCard.InfositeURL, CarAnalytics, String, String, Unit> $onClick;

        /* JADX WARN: Multi-variable type inference failed */
        public C132111(int i14, CarOfferCard carOfferCard, boolean z14, Function1<? super CarsInteraction, Unit> function1, Function4<? super CarOfferCard.InfositeURL, ? super CarAnalytics, ? super String, ? super String, Unit> function4) {
            this.$index = i14;
            this.$data = carOfferCard;
            this.$isCaliforniaPriceEnabled = z14;
            this.$interaction = function1;
            this.$onClick = function4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$1$lambda$0(Function4 function4, CarOfferCard carOfferCard) {
            CarOfferCard.InfositeURL infositeURL = carOfferCard.getInfositeURL();
            CarAction.Analytics analytics = carOfferCard.getAction().getCarAction().getAnalytics();
            function4.invoke(infositeURL, analytics != null ? analytics.getCarAnalytics() : null, carOfferCard.getDetailsContext().getCarOfferToken(), carOfferCard.getMultiItemPriceToken());
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2(CarOfferCard carOfferCard, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String accessibilityString = carOfferCard.getAccessibilityString();
            if (accessibilityString == null) {
                accessibilityString = "";
            }
            C77035t.m241632d0(semantics, accessibilityString);
            C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
            C77035t.m241600E0(semantics, 10.0f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(876770596, i14, -1, "com.expedia.cars.components.cardContent.<anonymous> (CarOfferCard.kt:103)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            int i15 = this.$index;
            final CarOfferCard carOfferCard = this.$data;
            boolean z14 = this.$isCaliforniaPriceEnabled;
            Function1<CarsInteraction, Unit> function1 = this.$interaction;
            final Function4<CarOfferCard.InfositeURL, CarAnalytics, String, String, Unit> function4 = this.$onClick;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            CarOfferCardKt.ContentBox(i15, carOfferCard, z14, function1, interfaceC3048a, CarOfferCard.f294343t << 3);
            Modifier modifierMo7509j = c2024l.mo7509j(companion);
            interfaceC3048a.mo12271u(-2128461862);
            boolean zMo12268t = interfaceC3048a.mo12268t(function4) | interfaceC3048a.mo12203Q(carOfferCard);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.cars.components.z2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CarOfferCardKt.C132111.invoke$lambda$4$lambda$1$lambda$0(function4, carOfferCard);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C2258n.m8471d(modifierMo7509j, false, null, null, (Function0) objMo12199O, 7, null), OfferCardTestingTags.COMPONENT_OFFER_CARD_SELECTION);
            interfaceC3048a.mo12271u(-2128449274);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(carOfferCard);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.cars.components.a3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarOfferCardKt.C132111.invoke$lambda$4$lambda$3$lambda$2(carOfferCard, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            BoxKt.m7200a(C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O2, 1, null), interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public static final void CarFeatures(@NotNull final List<VehicleDetails.Attribute> attributes, InterfaceC3048a interfaceC3048a, final int i14) {
        Icon icon;
        Icon icon2;
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1449508389);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(attributes) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1449508389, i15, -1, "com.expedia.cars.components.CarFeatures (CarOfferCard.kt:382)");
            }
            interfaceC3048aMo12172C.mo12271u(-1545237768);
            int i16 = 48;
            if (!attributes.isEmpty()) {
                InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(-1545233316);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.cars.components.k2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CarOfferCardKt.CarFeatures$lambda$59$lambda$58((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM15206a = C3519q2.m15206a(FocusableKt.m6657c(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), false, null, 3, null), OfferCardTestingTags.FEATURES);
                C18518c c18518c = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(modifierM15206a, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i17), 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i17), 5, null);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i17)), cVarM12806i, interfaceC3048aMo12172C, 48);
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
                interfaceC3048aMo12172C.mo12271u(368775808);
                ArrayList arrayList = new ArrayList();
                for (Object obj : attributes) {
                    Set<String> features_row_set = CarFeaturesList.INSTANCE.getFEATURES_ROW_SET();
                    VehicleDetails.Icon icon3 = ((VehicleDetails.Attribute) obj).getIcon();
                    if (CollectionsKt.m123339k0(features_row_set, (icon3 == null || (icon2 = icon3.getIcon()) == null) ? null : icon2.getId())) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    FeatureItem((VehicleDetails.Attribute) it.next(), interfaceC3048aMo12172C, VehicleDetails.Attribute.f294913c);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
            }
            interfaceC3048aMo12172C.mo12262r();
            ArrayList<VehicleDetails.Attribute> arrayList2 = new ArrayList();
            for (Object obj2 : attributes) {
                Set<String> features_column_set = CarFeaturesList.INSTANCE.getFEATURES_COLUMN_SET();
                VehicleDetails.Icon icon4 = ((VehicleDetails.Attribute) obj2).getIcon();
                if (CollectionsKt.m123339k0(features_column_set, (icon4 == null || (icon = icon4.getIcon()) == null) ? null : icon.getId())) {
                    arrayList2.add(obj2);
                }
            }
            for (VehicleDetails.Attribute attribute : arrayList2) {
                Modifier.Companion companion3 = Modifier.INSTANCE;
                C18518c c18518c2 = C18518c.f60317a;
                int i18 = C18518c.f60318b;
                Modifier modifierM7350m = C1998d1.m7350m(companion3, 0.0f, c18518c2.m48517z5(interfaceC3048aMo12172C, i18), 1, null);
                interfaceC3048aMo12172C.mo12271u(368787775);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: com.expedia.cars.components.l2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return CarOfferCardKt.CarFeatures$lambda$67$lambda$65$lambda$64((InterfaceC77038w) obj3);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM6657c = FocusableKt.m6657c(C77028m.m241498f(modifierM7350m, false, (Function1) objMo12199O2, 1, null), false, null, 3, null);
                InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(C2008g.f10113a.m7434o(c18518c2.m48112A5(interfaceC3048aMo12172C, i18)), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, i16);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6657c);
                InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b2, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                C2038p1 c2038p12 = C2038p1.f10238a;
                FeatureItem(attribute, interfaceC3048aMo12172C, VehicleDetails.Attribute.f294913c);
                interfaceC3048aMo12172C.mo12244l();
                i16 = 48;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.m2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return CarOfferCardKt.CarFeatures$lambda$68(attributes, i14, (InterfaceC3048a) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarFeatures$lambda$59$lambda$58(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 4.0f);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarFeatures$lambda$67$lambda$65$lambda$64(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 5.0f);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarFeatures$lambda$68(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        CarFeatures(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CarOfferCard(androidx.compose.p019ui.Modifier r24, int r25, @org.jetbrains.annotations.NotNull final tl.CarOfferCard r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function4<? super tl.CarOfferCard.InfositeURL, ? super tl.CarAnalytics, ? super java.lang.String, ? super java.lang.String, kotlin.Unit> r27, boolean r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.cars.common.CarsInteraction, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.CarOfferCardKt.CarOfferCard(androidx.compose.ui.Modifier, int, tl.c3, kotlin.jvm.functions.Function4, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarOfferCard$lambda$1(Modifier modifier, int i14, CarOfferCard carOfferCard, Function4 function4, boolean z14, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        CarOfferCard(modifier, i14, carOfferCard, function4, z14, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ContentBox(final int i14, final CarOfferCard carOfferCard, final boolean z14, final Function1<? super CarsInteraction, Unit> function1, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1546523032);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= (i15 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(carOfferCard) : interfaceC3048aMo12172C.mo12203Q(carOfferCard) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1546523032, i16, -1, "com.expedia.cars.components.ContentBox (CarOfferCard.kt:135)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM13892a = C3274k.m13892a(C2043r1.m7573h(companion, 0.0f, 1, null), 1.0f);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM13892a);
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
            int i17 = CarOfferCard.f294343t;
            ContentRow(i14, carOfferCard, z14, interfaceC3048aMo12172C, (i16 & 14) | (i17 << 3) | (i16 & 112) | (i16 & 896));
            Modifier modifierMo7508d = c2024l.mo7508d(C1882e.m6778d(companion, Color.INSTANCE.m13137g(), null, 2, null), companion2.m12811n());
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierMo7508d, c18518c.m48461s5(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, c18518c.m48477u5(interfaceC3048aMo12172C, i18), 6, null);
            interfaceC3048aMo12172C.mo12271u(-1266735076);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion4.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.x1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarOfferCardKt.ContentBox$lambda$7$lambda$3$lambda$2((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            interfaceC3048aMo12172C.mo12271u(-1243737389);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion4.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.cars.components.y1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarOfferCardKt.ContentBox$lambda$7$lambda$6$lambda$5$lambda$4((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            TripSaveItem(carOfferCard, function1, C77028m.m241498f(companion, false, (Function1) objMo12199O2, 1, null), interfaceC3048aMo12172C, i17 | ((i16 >> 3) & 14) | ((i16 >> 6) & 112));
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.z1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarOfferCardKt.ContentBox$lambda$8(i14, carOfferCard, z14, function1, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContentBox$lambda$7$lambda$3$lambda$2(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 9.0f);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContentBox$lambda$7$lambda$6$lambda$5$lambda$4(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 1.0f);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContentBox$lambda$8(int i14, CarOfferCard carOfferCard, boolean z14, Function1 function1, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        ContentBox(i14, carOfferCard, z14, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    private static final void ContentRow(final int i14, final CarOfferCard carOfferCard, final boolean z14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1073028844);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= (i15 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(carOfferCard) : interfaceC3048aMo12172C.mo12203Q(carOfferCard) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1073028844, i16, -1, "com.expedia.cars.components.ContentRow (CarOfferCard.kt:163)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(modifierM7573h, c18518c.m48517z5(interfaceC3048aMo12172C, i17));
            interfaceC3048aMo12172C.mo12271u(1894283236);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.f2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarOfferCardKt.ContentRow$lambda$10$lambda$9((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7348k, false, (Function1) objMo12199O, 1, null);
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion3.m12806i();
            C2008g c2008g = C2008g.f10113a;
            int i18 = i16;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(1698820175);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.cars.components.h2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarOfferCardKt.ContentRow$lambda$14$lambda$12$lambda$11((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f2 = C77028m.m241498f(companion, false, (Function1) objMo12199O2, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7434o(c18518c.m48461s5(interfaceC3048aMo12172C, i17)), companion3.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(294362941);
            if (!carOfferCard.m229650g().isEmpty()) {
                OfferBadges(carOfferCard.m229650g(), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i19 = CarOfferCard.f294343t;
            VehicleDetailsImage(i14, carOfferCard, interfaceC3048aMo12172C, (i18 & 14) | (i19 << 3) | (i18 & 112), 0);
            int i24 = i18 >> 3;
            RecommendationPrice(carOfferCard, z14, interfaceC3048aMo12172C, (i24 & 112) | i19 | (i24 & 14));
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.i2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarOfferCardKt.ContentRow$lambda$15(i14, carOfferCard, z14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContentRow$lambda$10$lambda$9(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 1.0f);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContentRow$lambda$14$lambda$12$lambda$11(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContentRow$lambda$15(int i14, CarOfferCard carOfferCard, boolean z14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        ContentRow(i14, carOfferCard, z14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    private static final void FeatureItem(final VehicleDetails.Attribute attribute, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Icon icon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(719680113);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(attribute) : interfaceC3048aMo12172C.mo12203Q(attribute) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(719680113, i15, -1, "com.expedia.cars.components.FeatureItem (CarOfferCard.kt:421)");
            }
            VehicleDetails.Icon icon2 = attribute.getIcon();
            String description = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getDescription();
            final String str = description + " " + attribute.getText();
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(1442627116);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.s2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarOfferCardKt.FeatureItem$lambda$70$lambda$69((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(companion, true, (Function1) objMo12199O);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241497e);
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
            VehicleDetails.Icon icon3 = attribute.getIcon();
            Icon icon4 = icon3 != null ? icon3.getIcon() : null;
            interfaceC3048aMo12172C.mo12271u(-1396814033);
            if (icon4 != null) {
                C18470y.m46500a(ResourceExtensionsKt.toLocalResId(icon4.getToken(), null, C18515R.drawable.icon__image, interfaceC3048aMo12172C, 0, 1), EnumC59867a.f237976g, null, "", Integer.valueOf(C18515R.color.fill_default), interfaceC3048aMo12172C, 3120, 4);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7587v(companion, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            String text = attribute.getText();
            AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
            interfaceC3048aMo12172C.mo12271u(-1396796520);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(str);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.cars.components.t2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarOfferCardKt.FeatureItem$lambda$74$lambda$73$lambda$72(str, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
            C18465v0.m46468a(text, cVar, C77028m.m241498f(companion, false, (Function1) objMo12199O2, 1, null), 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 56);
            interfaceC3048aMo12172C = interfaceC3048a2;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.u2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarOfferCardKt.FeatureItem$lambda$75(attribute, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeatureItem$lambda$70$lambda$69(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 6.0f);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeatureItem$lambda$74$lambda$73$lambda$72(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeatureItem$lambda$75(VehicleDetails.Attribute attribute, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        FeatureItem(attribute, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void OfferBadges(@NotNull final List<CarOfferCard.OfferBadge> offerBadges, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(offerBadges, "offerBadges");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1003625398);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(offerBadges) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1003625398, i15, -1, "com.expedia.cars.components.OfferBadges (CarOfferCard.kt:316)");
            }
            if (!offerBadges.isEmpty()) {
                C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b));
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, OfferCardTestingTags.DEAL_BADGE_COMPONENT);
                interfaceC3048aMo12172C.mo12271u(2066667619);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.cars.components.d2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CarOfferCardKt.OfferBadges$lambda$44$lambda$43((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                int i16 = 0;
                Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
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
                interfaceC3048aMo12172C.mo12271u(-760388815);
                for (Object obj : offerBadges) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        C41063f.m123537x();
                    }
                    interfaceC3048aMo12172C.mo12271u(-760386690);
                    CarOfferBadge carOfferBadge = ((CarOfferCard.OfferBadge) obj).getCarOfferBadge();
                    Modifier modifierM7350m = C1998d1.m7350m(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null);
                    int i18 = i16;
                    String text = carOfferBadge.getText();
                    CarOfferBadge.Icon icon = carOfferBadge.getIcon();
                    DealBadgeKt.DealBadge(modifierM7350m, text, icon != null ? icon.getIcon() : null, wn3.valueOf(carOfferBadge.getTheme()), i18, interfaceC3048aMo12172C, 0, 0);
                    interfaceC3048aMo12172C.mo12262r();
                    i16 = i17;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.e2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return CarOfferCardKt.OfferBadges$lambda$48(offerBadges, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OfferBadges$lambda$44$lambda$43(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 1.0f);
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OfferBadges$lambda$48(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        OfferBadges(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void PopulateImage(androidx.compose.p019ui.Modifier r21, ke.Image r22, androidx.compose.p019ui.layout.InterfaceC3323l r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.CarOfferCardKt.PopulateImage(androidx.compose.ui.Modifier, ke.c2, androidx.compose.ui.layout.l, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PopulateImage$lambda$76(Modifier modifier, Image image, InterfaceC3323l interfaceC3323l, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        PopulateImage(modifier, image, interfaceC3323l, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final void RecommendationPrice(@NotNull final CarOfferCard data, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(965431228);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(data) : interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(965431228, i15, -1, "com.expedia.cars.components.RecommendationPrice (CarOfferCard.kt:255)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(306906467);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.a2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarOfferCardKt.RecommendationPrice$lambda$29$lambda$28((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7573h, false, (Function1) objMo12199O, 1, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, C2043r1.m7573h(companion, 0.0f, 1, null), 1.0f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e);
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
            List<CarOfferCard.ActionableConfidenceMessage> listM229646c = data.m229646c();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM229646c, 10));
            Iterator<T> it = listM229646c.iterator();
            while (it.hasNext()) {
                arrayList.add(((CarOfferCard.ActionableConfidenceMessage) it.next()).getCarPhrase());
            }
            Modifier.Companion companion4 = Modifier.INSTANCE;
            PaymentInfoMessagesKt.PaymentInfoMessages(companion4, arrayList, interfaceC3048aMo12172C, 6, 0);
            CarOfferCard.Image image = data.getVendor().getImage();
            SupplierRecommendationKt.SupplierRecommendation(companion4, image != null ? image.getImage() : null, data.getReview(), interfaceC3048aMo12172C, (CarOfferCard.Review.f294382e << 6) | 6, 0);
            interfaceC3048aMo12172C.mo12244l();
            C2008g.m mVarM7420a = C2008g.f10113a.m7420a();
            Modifier modifierM7569d = C2043r1.m7569d(companion4, 0.0f, 1, null);
            InterfaceC3070c.Companion companion5 = InterfaceC3070c.INSTANCE;
            Modifier modifierMo7513c = c2038p1.mo7513c(modifierM7569d, companion5.m12798a());
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(mVarM7420a, companion5.m12808k(), interfaceC3048aMo12172C, 6);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7513c);
            InterfaceC3377c.Companion companion6 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a3 = companion6.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion6.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion6.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion6.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion6.m14362f());
            Modifier modifierMo7548c = C2044s.f10280a.mo7548c(companion4, companion5.m12807j());
            OfferPriceSummary offerPriceSummary = data.getPriceSummary().getOfferPriceSummary();
            List<CarOfferCard.PriceBadge> listM229652i = data.m229652i();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM229652i, 10));
            Iterator<T> it4 = listM229652i.iterator();
            while (it4.hasNext()) {
                arrayList2.add(((CarOfferCard.PriceBadge) it4.next()).getCarOfferBadge());
            }
            PriceComponentKt.PriceComponent(modifierMo7548c, offerPriceSummary, arrayList2, z14, interfaceC3048aMo12172C, (OfferPriceSummary.f294413n << 3) | ((i15 << 6) & 7168), 0);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.b2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarOfferCardKt.RecommendationPrice$lambda$35(data, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendationPrice$lambda$29$lambda$28(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 2.0f);
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecommendationPrice$lambda$35(CarOfferCard carOfferCard, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        RecommendationPrice(carOfferCard, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final void TripSaveItem(final CarOfferCard carOfferCard, final Function1<? super CarsInteraction, Unit> function1, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        CarOfferCard.TripsSaveItem tripsSaveItem;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(580306587);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(carOfferCard) : interfaceC3048aMo12172C.mo12203Q(carOfferCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(580306587, i15, -1, "com.expedia.cars.components.TripSaveItem (CarOfferCard.kt:194)");
            }
            CarOfferCard.TripsSaveItemWrapper tripsSaveItemWrapper = carOfferCard.getTripsSaveItemWrapper();
            TripsSaveItem tripsSaveItem2 = (tripsSaveItemWrapper == null || (tripsSaveItem = tripsSaveItemWrapper.getTripsSaveItem()) == null) ? null : tripsSaveItem.getTripsSaveItem();
            if (tripsSaveItem2 != null) {
                TripsSaveItemVM tripsSaveItemVM = (TripsSaveItemVM) ((Function1) interfaceC3048aMo12172C.mo12231e(TripsSaveItemVMProviderKt.getLocalTripsSaveItemVMProvider())).invoke(tripsSaveItem2);
                interfaceC3048aMo12172C.mo12271u(-440033485);
                if (tripsSaveItemVM != null) {
                    CarsSaveItemKt.CarsTripSaveItem(tripsSaveItemVM, modifier, function1, interfaceC3048aMo12172C, ((i15 << 3) & 896) | TripsSaveItemVM.f151658p | ((i15 >> 3) & 112));
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.c2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarOfferCardKt.TripSaveItem$lambda$18(carOfferCard, function1, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TripSaveItem$lambda$18(CarOfferCard carOfferCard, Function1 function1, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        TripSaveItem(carOfferCard, function1, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void VehicleDetails(int i14, @NotNull final VehicleDetails vehicle, @NotNull final CarOfferVendorLocationInfo pickupLoc, CarOfferVendorLocationInfo carOfferVendorLocationInfo, InterfaceC3048a interfaceC3048a, final int i15, final int i16) {
        int i17;
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Intrinsics.checkNotNullParameter(pickupLoc, "pickupLoc");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1386019431);
        int i18 = i16 & 1;
        if (i18 != 0) {
            i17 = i15 | 6;
        } else if ((i15 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i17 = i15;
        }
        if ((i16 & 2) != 0) {
            i17 |= 48;
        } else if ((i15 & 48) == 0) {
            i17 |= (i15 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(vehicle) : interfaceC3048aMo12172C.mo12203Q(vehicle) ? 32 : 16;
        }
        if ((i16 & 4) != 0) {
            i17 |= 384;
        } else if ((i15 & 384) == 0) {
            i17 |= (i15 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(pickupLoc) : interfaceC3048aMo12172C.mo12203Q(pickupLoc) ? 256 : 128;
        }
        int i19 = i16 & 8;
        if (i19 != 0) {
            i17 |= 3072;
        } else if ((i15 & 3072) == 0) {
            i17 |= (i15 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(carOfferVendorLocationInfo) : interfaceC3048aMo12172C.mo12203Q(carOfferVendorLocationInfo) ? 2048 : 1024;
        }
        if ((i17 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i18 != 0) {
                i14 = 0;
            }
            if (i19 != 0) {
                carOfferVendorLocationInfo = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1386019431, i17, -1, "com.expedia.cars.components.VehicleDetails (CarOfferCard.kt:297)");
            }
            VehicleHeader(i14, vehicle, interfaceC3048aMo12172C, (i17 & 14) | (VehicleDetails.f294906j << 3) | (i17 & 112), 0);
            CarFeatures(vehicle.m230094a(), interfaceC3048aMo12172C, 0);
            int i24 = CarOfferVendorLocationInfo.f295378g;
            int i25 = i17 >> 6;
            VendorLocation(pickupLoc, carOfferVendorLocationInfo, interfaceC3048aMo12172C, (i24 << 3) | (i25 & 14) | i24 | (i25 & 112));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final int i26 = i14;
        final CarOfferVendorLocationInfo carOfferVendorLocationInfo2 = carOfferVendorLocationInfo;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.v2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarOfferCardKt.VehicleDetails$lambda$36(i26, vehicle, pickupLoc, carOfferVendorLocationInfo2, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VehicleDetails$lambda$36(int i14, VehicleDetails vehicleDetails, CarOfferVendorLocationInfo carOfferVendorLocationInfo, CarOfferVendorLocationInfo carOfferVendorLocationInfo2, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        VehicleDetails(i14, vehicleDetails, carOfferVendorLocationInfo, carOfferVendorLocationInfo2, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    public static final void VehicleDetailsImage(int i14, @NotNull final CarOfferCard data, InterfaceC3048a interfaceC3048a, final int i15, final int i16) {
        int i17;
        int i18;
        int i19;
        CarOfferVendorLocationInfo carOfferVendorLocationInfo;
        InterfaceC3048a interfaceC3048a2;
        CarOfferVendorLocationInfo carOfferVendorLocationInfo2;
        final int i24;
        InterfaceC3048a interfaceC3048a3;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1225106504);
        int i25 = i16 & 1;
        if (i25 != 0) {
            i18 = i15 | 6;
            i17 = i14;
        } else if ((i15 & 6) == 0) {
            i17 = i14;
            i18 = (interfaceC3048aMo12172C.mo12283y(i17) ? 4 : 2) | i15;
        } else {
            i17 = i14;
            i18 = i15;
        }
        if ((i16 & 2) != 0) {
            i18 |= 48;
        } else if ((i15 & 48) == 0) {
            i18 |= (i15 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(data) : interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i18 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            i24 = i17;
            interfaceC3048a3 = interfaceC3048aMo12172C;
        } else {
            int i26 = i25 != 0 ? 0 : i17;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1225106504, i18, -1, "com.expedia.cars.components.VehicleDetailsImage (CarOfferCard.kt:208)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7561E = C2043r1.m7561E(companion, null, false, 3, null);
            interfaceC3048aMo12172C.mo12271u(-636621500);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.v1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarOfferCardKt.VehicleDetailsImage$lambda$20$lambda$19((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7561E, false, (Function1) objMo12199O, 1, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion3.m12809l(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(C2038p1.f10238a, C2043r1.m7561E(companion, null, false, 3, null), 1.0f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            VehicleDetails vehicleDetails = data.getVehicle().getVehicleDetails();
            CarOfferVendorLocationInfo carOfferVendorLocationInfo3 = data.getTripLocations().getPickUpLocation().getCarOfferVendorLocationInfo();
            CarOfferCard.DropOffLocation dropOffLocation = data.getTripLocations().getDropOffLocation();
            if (dropOffLocation != null) {
                CarOfferVendorLocationInfo carOfferVendorLocationInfo4 = dropOffLocation.getCarOfferVendorLocationInfo();
                i19 = i18;
                carOfferVendorLocationInfo = carOfferVendorLocationInfo3;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                carOfferVendorLocationInfo2 = carOfferVendorLocationInfo4;
            } else {
                i19 = i18;
                carOfferVendorLocationInfo = carOfferVendorLocationInfo3;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                carOfferVendorLocationInfo2 = null;
            }
            int i27 = (i19 & 14) | (VehicleDetails.f294906j << 3);
            int i28 = CarOfferVendorLocationInfo.f295378g;
            VehicleDetails(i26, vehicleDetails, carOfferVendorLocationInfo, carOfferVendorLocationInfo2, interfaceC3048a2, i27 | (i28 << 6) | (i28 << 9), 0);
            i24 = i26;
            interfaceC3048a2.mo12244l();
            Modifier modifierM7561E2 = C2043r1.m7561E(companion, null, false, 3, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7424e(), companion3.m12808k(), interfaceC3048a2, 6);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a2, modifierM7561E2);
            Function0<InterfaceC3377c> function0M14357a3 = companion4.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion4.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion4.m14362f());
            interfaceC3048a2.mo12271u(584464521);
            VehicleDetails.Image image = data.getVehicle().getVehicleDetails().getImage();
            C18518c c18518c = C18518c.f60317a;
            int i29 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(C2043r1.m7587v(C3519q2.m15206a(C1998d1.m7351n(companion, c18518c.m48112A5(interfaceC3048a2, i29), c18518c.m48477u5(interfaceC3048a2, i29), c18518c.m48112A5(interfaceC3048a2, i29), c18518c.m48112A5(interfaceC3048a2, i29)), OfferCardTestingTags.VEHICLE_IMAGE), c18518c.m48151F4(interfaceC3048a2, i29)), c18518c.m48143E4(interfaceC3048a2, i29));
            interfaceC3048a2.mo12271u(-622981930);
            Object objMo12199O2 = interfaceC3048a2.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.cars.components.g2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarOfferCardKt.m42200x7f85d32c((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O2);
            }
            interfaceC3048a2.mo12262r();
            InterfaceC3048a interfaceC3048a4 = interfaceC3048a2;
            PopulateImage(C77028m.m241495c(modifierM7348k, (Function1) objMo12199O2), image != null ? image.getImage() : null, null, interfaceC3048a4, 0, 4);
            interfaceC3048a3 = interfaceC3048a4;
            Unit unit = Unit.f159932a;
            interfaceC3048a3.mo12262r();
            interfaceC3048a3.mo12244l();
            interfaceC3048a3.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a3.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.r2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarOfferCardKt.VehicleDetailsImage$lambda$27(i24, data, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VehicleDetailsImage$lambda$20$lambda$19(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 1.0f);
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: VehicleDetailsImage$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22 */
    public static final Unit m42200x7f85d32c(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VehicleDetailsImage$lambda$27(int i14, CarOfferCard carOfferCard, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        VehicleDetailsImage(i14, carOfferCard, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    public static final void VehicleHeader(int i14, @NotNull final VehicleDetails vehicle, InterfaceC3048a interfaceC3048a, final int i15, final int i16) {
        int i17;
        int i18;
        final int i19;
        EnumC52075c enumC52075cValueOf;
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(927446610);
        int i24 = i16 & 1;
        if (i24 != 0) {
            i18 = i15 | 6;
            i17 = i14;
        } else if ((i15 & 6) == 0) {
            i17 = i14;
            i18 = (interfaceC3048aMo12172C.mo12283y(i17) ? 4 : 2) | i15;
        } else {
            i17 = i14;
            i18 = i15;
        }
        if ((i16 & 2) != 0) {
            i18 |= 48;
        } else if ((i15 & 48) == 0) {
            i18 |= (i15 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(vehicle) : interfaceC3048aMo12172C.mo12203Q(vehicle) ? 32 : 16;
        }
        if ((i18 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            i19 = i17;
        } else {
            i19 = i24 != 0 ? 0 : i17;
            if (C3049b.m12463J()) {
                C3049b.m12472S(927446610, i18, -1, "com.expedia.cars.components.VehicleHeader (CarOfferCard.kt:342)");
            }
            VehicleDetails.EcoFriendlyFuel ecoFriendlyFuel = vehicle.getEcoFriendlyFuel();
            CarsRichText carsRichText = ecoFriendlyFuel != null ? ecoFriendlyFuel.getCarsRichText() : null;
            interfaceC3048aMo12172C.mo12271u(-1028365245);
            if (carsRichText != null) {
                String value = carsRichText.getValue();
                String theme = carsRichText.getTheme();
                if (theme == null || StringsKt.m130339n0(theme)) {
                    enumC52075cValueOf = EnumC52075c.f208134e;
                } else {
                    String theme2 = carsRichText.getTheme();
                    Intrinsics.m123812g(theme2);
                    String upperCase = theme2.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    enumC52075cValueOf = EnumC52075c.valueOf(upperCase);
                }
                EnumC52075c enumC52075c = enumC52075cValueOf;
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(1428881659);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.cars.components.w2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CarOfferCardKt.VehicleHeader$lambda$51$lambda$50$lambda$49((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                PaymentInfoMessagesKt.ConfidenceMessage(value, FocusableKt.m6657c(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), false, null, 3, null), enumC52075c, interfaceC3048aMo12172C, 0, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            String category = vehicle.getCategory();
            AbstractC52073a.e eVar = new AbstractC52073a.e(EnumC52076d.f208150g, EnumC52075c.f208135f, 0, null, 12, null);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "carsCardType-" + i19);
            interfaceC3048aMo12172C.mo12271u(-1028344522);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.cars.components.x2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarOfferCardKt.VehicleHeader$lambda$53$lambda$52((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(category, eVar, FocusableKt.m6657c(C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O2, 1, null), false, null, 3, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.e.f208129f << 3, 56);
            String description = vehicle.getDescription();
            if (description != null) {
                AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
                Modifier modifierM15206a2 = C3519q2.m15206a(companion2, "carsCardName-" + i19);
                interfaceC3048aMo12172C.mo12271u(1428906019);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion3.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: com.expedia.cars.components.y2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CarOfferCardKt.VehicleHeader$lambda$56$lambda$55$lambda$54((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(description, cVar, FocusableKt.m6657c(C77028m.m241498f(modifierM15206a2, false, (Function1) objMo12199O3, 1, null), false, null, 3, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.w1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarOfferCardKt.VehicleHeader$lambda$57(i19, vehicle, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VehicleHeader$lambda$51$lambda$50$lambda$49(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 1.0f);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VehicleHeader$lambda$53$lambda$52(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 2.0f);
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VehicleHeader$lambda$56$lambda$55$lambda$54(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 3.0f);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VehicleHeader$lambda$57(int i14, VehicleDetails vehicleDetails, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        VehicleHeader(i14, vehicleDetails, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    public static final void VendorLocation(@NotNull final CarOfferVendorLocationInfo pickupLoc, final CarOfferVendorLocationInfo carOfferVendorLocationInfo, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(pickupLoc, "pickupLoc");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-898830255);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(pickupLoc) : interfaceC3048aMo12172C.mo12203Q(pickupLoc) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(carOfferVendorLocationInfo) : interfaceC3048aMo12172C.mo12203Q(carOfferVendorLocationInfo) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-898830255, i15, -1, "com.expedia.cars.components.VendorLocation (CarOfferCard.kt:306)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7350m = C1998d1.m7350m(companion, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null);
            interfaceC3048aMo12172C.mo12271u(377325988);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.o2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarOfferCardKt.VendorLocation$lambda$38$lambda$37((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7350m, false, (Function1) objMo12199O, 1, null);
            int i16 = CarOfferVendorLocationInfo.f295378g;
            LocationInfoKt.LocationInfo(pickupLoc, modifierM241498f, interfaceC3048aMo12172C, (i15 & 14) | i16, 0);
            if (carOfferVendorLocationInfo != null) {
                C2049t1.m7612a(C2043r1.m7574i(companion, C71327f.m223050a(C18515R.dimen.list__2__icon__spacing_between, interfaceC3048aMo12172C, 0)), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(-572674397);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: com.expedia.cars.components.p2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CarOfferCardKt.VendorLocation$lambda$41$lambda$40$lambda$39((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                LocationInfoKt.LocationInfo(carOfferVendorLocationInfo, C77028m.m241498f(modifierM7350m, false, (Function1) objMo12199O2, 1, null), interfaceC3048aMo12172C, i16, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.q2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarOfferCardKt.VendorLocation$lambda$42(pickupLoc, carOfferVendorLocationInfo, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VendorLocation$lambda$38$lambda$37(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 7.0f);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VendorLocation$lambda$41$lambda$40$lambda$39(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 8.0f);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VendorLocation$lambda$42(CarOfferVendorLocationInfo carOfferVendorLocationInfo, CarOfferVendorLocationInfo carOfferVendorLocationInfo2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        VendorLocation(carOfferVendorLocationInfo, carOfferVendorLocationInfo2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final EGDSCardContent cardContent(int i14, CarOfferCard carOfferCard, boolean z14, Function1<? super CarsInteraction, Unit> function1, Function4<? super CarOfferCard.InfositeURL, ? super CarAnalytics, ? super String, ? super String, Unit> function4, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        interfaceC3048a.mo12271u(14817797);
        if ((i16 & 1) != 0) {
            i14 = 0;
        }
        int i17 = i14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(14817797, i15, -1, "com.expedia.cars.components.cardContent (CarOfferCard.kt:102)");
        }
        EGDSCardContent eGDSCardContent = new EGDSCardContent(true, null, C76975c.m241308e(876770596, true, new C132111(i17, carOfferCard, z14, function1, function4), interfaceC3048a, 54), 2, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSCardContent;
    }
}
