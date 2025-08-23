package com.expedia.packages.udpContainer.view;

import android.content.Context;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.packages.common.udp.handler.LodgingCardCallbackEvents;
import com.expedia.packages.common.udp.handler.LodgingCardInteractionHandler;
import com.expedia.packages.data.PackagesConstants;
import com.expedia.packages.shared.data.PropertyNaturalKey;
import com.expedia.packages.shared.data.ShoppingPathPrimers;
import com.expedia.packages.udp.data.LodgingCardInput;
import com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerEvent;
import com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModel;
import com.expedia.packages.utils.PackagesPropertyNaturalKeyInputUtilsKt;
import kotlin.C20520z;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.PropertyNaturalKeyInput;
import md0.PropertySearchCriteriaInput;
import md0.SearchOfferInput;
import mk.LodgingProductCardQuery;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import tz2.InterfaceC74590v;
import zh2.AbstractC87369h;
import zh2.AbstractC87370i;
import zh2.C87379r;

/* compiled from: PackageLodgingCardView.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackageLodgingCardViewKt$PackageLodgingCardView$1$2 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ C20520z $dialogHelper;
    final /* synthetic */ LodgingCardInput $lodgingCardInput;
    final /* synthetic */ LodgingCardInteractionHandler $lodgingCardInteractionHandler;
    final /* synthetic */ ShoppingPathPrimers $primersData;
    final /* synthetic */ PropertyNaturalKeyInput $propertyNaturalKeyInput;
    final /* synthetic */ PropertySearchCriteriaInput $searchCriteria;
    final /* synthetic */ InterfaceC53449i1<Boolean> $showLodgingErrorView;
    final /* synthetic */ InterfaceC74590v $tracking;
    final /* synthetic */ PackageUDPContainerViewModel $viewModel;

    public PackageLodgingCardViewKt$PackageLodgingCardView$1$2(ShoppingPathPrimers shoppingPathPrimers, LodgingCardInput lodgingCardInput, PropertyNaturalKeyInput propertyNaturalKeyInput, PropertySearchCriteriaInput propertySearchCriteriaInput, LodgingCardInteractionHandler lodgingCardInteractionHandler, C20520z c20520z, InterfaceC74590v interfaceC74590v, Context context, PackageUDPContainerViewModel packageUDPContainerViewModel, InterfaceC53449i1<Boolean> interfaceC53449i1) {
        this.$primersData = shoppingPathPrimers;
        this.$lodgingCardInput = lodgingCardInput;
        this.$propertyNaturalKeyInput = propertyNaturalKeyInput;
        this.$searchCriteria = propertySearchCriteriaInput;
        this.$lodgingCardInteractionHandler = lodgingCardInteractionHandler;
        this.$dialogHelper = c20520z;
        this.$tracking = interfaceC74590v;
        this.$context = context;
        this.$viewModel = packageUDPContainerViewModel;
        this.$showLodgingErrorView = interfaceC53449i1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(AbstractC87369h it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(String str, LodgingProductCardQuery.PropertyInfo propertyInfo) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(propertyInfo, "<unused var>");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5(ShoppingPathPrimers shoppingPathPrimers, LodgingCardInteractionHandler lodgingCardInteractionHandler, C20520z c20520z, LodgingCardInput lodgingCardInput, InterfaceC74590v interfaceC74590v, Context context, final PackageUDPContainerViewModel packageUDPContainerViewModel, AbstractC87370i it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (shoppingPathPrimers != null) {
            lodgingCardInteractionHandler.handleLodgingCardAction(it, c20520z, shoppingPathPrimers, lodgingCardInput, interfaceC74590v, context, new Function1() { // from class: com.expedia.packages.udpContainer.view.k
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PackageLodgingCardViewKt$PackageLodgingCardView$1$2.invoke$lambda$6$lambda$5$lambda$4(packageUDPContainerViewModel, (LodgingCardCallbackEvents) obj);
                }
            });
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5$lambda$4(PackageUDPContainerViewModel packageUDPContainerViewModel, LodgingCardCallbackEvents event) {
        Intrinsics.checkNotNullParameter(event, "event");
        packageUDPContainerViewModel.getAction().invoke(new PackageUDPContainerEvent.LodgingCardInteractionEvents(event));
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
        ShoppingPathPrimers.PropertyPrimers propertyPrimers;
        PropertyNaturalKey propertyNaturalKey;
        ShoppingPathPrimers.PropertyPrimers propertyPrimers2;
        PropertyNaturalKey propertyNaturalKey2;
        ShoppingPathPrimers.PropertyPrimers propertyPrimers3;
        PropertyNaturalKey propertyNaturalKey3;
        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1016362984, i14, -1, "com.expedia.packages.udpContainer.view.PackageLodgingCardView.<anonymous>.<anonymous> (PackageLodgingCardView.kt:59)");
        }
        ShoppingPathPrimers shoppingPathPrimers = this.$primersData;
        String ratePlanId = null;
        String propertyId = (shoppingPathPrimers == null || (propertyPrimers3 = shoppingPathPrimers.getPropertyPrimers()) == null || (propertyNaturalKey3 = propertyPrimers3.getPropertyNaturalKey()) == null) ? null : propertyNaturalKey3.getPropertyId();
        if (propertyId == null) {
            propertyId = "";
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0.Present presentM146518b = companion.m146518b(this.$lodgingCardInput.getShoppingContext());
        AbstractC46506w0.Present presentM146518b2 = companion.m146518b(Boolean.valueOf(this.$propertyNaturalKeyInput != null));
        PropertyNaturalKeyInput dummyKeyInfo = this.$propertyNaturalKeyInput;
        if (dummyKeyInfo == null) {
            dummyKeyInfo = PackagesPropertyNaturalKeyInputUtilsKt.getDummyKeyInfo();
        }
        ShoppingPathPrimers shoppingPathPrimers2 = this.$primersData;
        String roomTypeId = (shoppingPathPrimers2 == null || (propertyPrimers2 = shoppingPathPrimers2.getPropertyPrimers()) == null || (propertyNaturalKey2 = propertyPrimers2.getPropertyNaturalKey()) == null) ? null : propertyNaturalKey2.getRoomTypeId();
        if (roomTypeId == null) {
            roomTypeId = "";
        }
        AbstractC46506w0.Present presentM146518b3 = companion.m146518b(roomTypeId);
        ShoppingPathPrimers shoppingPathPrimers3 = this.$primersData;
        if (shoppingPathPrimers3 != null && (propertyPrimers = shoppingPathPrimers3.getPropertyPrimers()) != null && (propertyNaturalKey = propertyPrimers.getPropertyNaturalKey()) != null) {
            ratePlanId = propertyNaturalKey.getRatePlanId();
        }
        SearchOfferInput searchOfferInput = new SearchOfferInput(null, null, companion.m146518b(ratePlanId != null ? ratePlanId : ""), presentM146518b3, 3, null);
        Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, PackagesConstants.PACKAGE_LODGING_CARD_TEST_TAG);
        String str = propertyId;
        PropertySearchCriteriaInput propertySearchCriteriaInput = this.$searchCriteria;
        final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$showLodgingErrorView;
        InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(1778750843, true, new Function3<Throwable, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udpContainer.view.PackageLodgingCardViewKt$PackageLodgingCardView$1$2.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a2, Integer num) {
                invoke(th4, interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(Throwable it, InterfaceC3048a interfaceC3048a2, int i15) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1778750843, i15, -1, "com.expedia.packages.udpContainer.view.PackageLodgingCardView.<anonymous>.<anonymous>.<anonymous> (PackageLodgingCardView.kt:73)");
                }
                interfaceC53449i1.setValue(Boolean.TRUE);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }, interfaceC3048a, 54);
        interfaceC3048a.mo12271u(-1010243531);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion2.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.packages.udpContainer.view.l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PackageLodgingCardViewKt$PackageLodgingCardView$1$2.invoke$lambda$1$lambda$0((AbstractC87369h) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function1 function1 = (Function1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-1010241719);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == companion2.m12453a()) {
            objMo12199O2 = new Function2() { // from class: com.expedia.packages.udpContainer.view.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackageLodgingCardViewKt$PackageLodgingCardView$1$2.invoke$lambda$3$lambda$2((String) obj, (LodgingProductCardQuery.PropertyInfo) obj2);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        Function2 function2 = (Function2) objMo12199O2;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-1010236716);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$primersData) | interfaceC3048a.mo12203Q(this.$lodgingCardInteractionHandler) | interfaceC3048a.mo12203Q(this.$dialogHelper) | interfaceC3048a.mo12203Q(this.$lodgingCardInput) | interfaceC3048a.mo12203Q(this.$tracking) | interfaceC3048a.mo12203Q(this.$context) | interfaceC3048a.mo12203Q(this.$viewModel);
        final ShoppingPathPrimers shoppingPathPrimers4 = this.$primersData;
        final LodgingCardInteractionHandler lodgingCardInteractionHandler = this.$lodgingCardInteractionHandler;
        final C20520z c20520z = this.$dialogHelper;
        final LodgingCardInput lodgingCardInput = this.$lodgingCardInput;
        final InterfaceC74590v interfaceC74590v = this.$tracking;
        final Context context = this.$context;
        final PackageUDPContainerViewModel packageUDPContainerViewModel = this.$viewModel;
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O3 == companion2.m12453a()) {
            objMo12199O3 = new Function1() { // from class: com.expedia.packages.udpContainer.view.n
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PackageLodgingCardViewKt$PackageLodgingCardView$1$2.invoke$lambda$6$lambda$5(shoppingPathPrimers4, lodgingCardInteractionHandler, c20520z, lodgingCardInput, interfaceC74590v, context, packageUDPContainerViewModel, (AbstractC87370i) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        interfaceC3048a.mo12262r();
        C87379r.m274444b(null, str, propertySearchCriteriaInput, presentM146518b, searchOfferInput, presentM146518b2, dummyKeyInfo, null, null, null, false, interfaceC76973aM241308e, null, null, modifierM15206a, function1, function2, (Function1) objMo12199O3, interfaceC3048a, 0, 1794096, 14209);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
