package com.expedia.packages.psr.detailsPage.compose.lodging;

import android.content.Context;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.packages.psr.detailsPage.p131vm.PackageDetailsPageEvent;
import com.expedia.packages.psr.detailsPage.p131vm.PackageDetailsPageState;
import com.expedia.packages.shared.data.PropertyNaturalKey;
import java.util.List;
import kotlin.C20520z;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.PropertySearchCriteriaInput;
import md0.SearchOfferInput;
import md0.ShoppingContextInput;
import sy.RatePlan;
import tz2.InterfaceC74590v;

/* compiled from: LoadLodgingContainer.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expedia.packages.psr.detailsPage.compose.lodging.LoadLodgingContainerKt$LoadLodgingContainer$updateChangeRoomDialogLauncher$1 */
/* loaded from: classes6.dex */
public final class C16669xda9061b2 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ Function1<PackageDetailsPageEvent, Unit> $action;
    final /* synthetic */ Context $context;
    final /* synthetic */ C20520z $dialogHelper;
    final /* synthetic */ PropertyNaturalKey $propertyNaturalKey;
    final /* synthetic */ PropertySearchCriteriaInput $searchCriteriaInput;
    final /* synthetic */ SearchOfferInput $searchOfferInput;
    final /* synthetic */ ShoppingContextInput $shoppingContextInput;
    final /* synthetic */ PackageDetailsPageState $state;
    final /* synthetic */ InterfaceC74590v $tracking;

    /* JADX WARN: Multi-variable type inference failed */
    public C16669xda9061b2(Context context, PackageDetailsPageState packageDetailsPageState, PropertyNaturalKey propertyNaturalKey, PropertySearchCriteriaInput propertySearchCriteriaInput, SearchOfferInput searchOfferInput, ShoppingContextInput shoppingContextInput, Function1<? super PackageDetailsPageEvent, Unit> function1, InterfaceC74590v interfaceC74590v, C20520z c20520z) {
        this.$context = context;
        this.$state = packageDetailsPageState;
        this.$propertyNaturalKey = propertyNaturalKey;
        this.$searchCriteriaInput = propertySearchCriteriaInput;
        this.$searchOfferInput = searchOfferInput;
        this.$shoppingContextInput = shoppingContextInput;
        this.$action = function1;
        this.$tracking = interfaceC74590v;
        this.$dialogHelper = c20520z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(InterfaceC74590v interfaceC74590v, final Function1 function1, final C20520z c20520z, RatePlan ratePlan, List list) {
        Intrinsics.checkNotNullParameter(ratePlan, "ratePlan");
        LoadLodgingContainerKt.handleChangeRoomReserveButton(ratePlan, list, new Function1() { // from class: com.expedia.packages.psr.detailsPage.compose.lodging.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C16669xda9061b2.invoke$lambda$3$lambda$2$lambda$0(function1, (PackageDetailsPageEvent) obj);
            }
        }, interfaceC74590v, new Function0() { // from class: com.expedia.packages.psr.detailsPage.compose.lodging.u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C16669xda9061b2.invoke$lambda$3$lambda$2$lambda$1(c20520z);
            }
        });
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2$lambda$0(Function1 function1, PackageDetailsPageEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2$lambda$1(C20520z c20520z) {
        LoadLodgingContainerKt.LoadLodgingContainer$hideDialogHelper(c20520z);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6(final C20520z c20520z, final Function1 function1, String str) {
        LoadLodgingContainerKt.handleChangeRoomError(new Function0() { // from class: com.expedia.packages.psr.detailsPage.compose.lodging.v
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C16669xda9061b2.invoke$lambda$7$lambda$6$lambda$4(c20520z);
            }
        }, new Function1() { // from class: com.expedia.packages.psr.detailsPage.compose.lodging.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C16669xda9061b2.invoke$lambda$7$lambda$6$lambda$5(function1, (PackageDetailsPageEvent) obj);
            }
        }, str);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6$lambda$4(C20520z c20520z) {
        LoadLodgingContainerKt.LoadLodgingContainer$hideDialogHelper(c20520z);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6$lambda$5(Function1 function1, PackageDetailsPageEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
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
            C3049b.m12472S(1997288609, i14, -1, "com.expedia.packages.psr.detailsPage.compose.lodging.LoadLodgingContainer.updateChangeRoomDialogLauncher.<anonymous> (LoadLodgingContainer.kt:111)");
        }
        Context context = this.$context;
        LodgingChangeRoomInput lodgingChangeRoomInput = this.$state.getLodgingChangeRoomInput();
        PropertyNaturalKey propertyNaturalKey = this.$propertyNaturalKey;
        String propertyId = propertyNaturalKey != null ? propertyNaturalKey.getPropertyId() : null;
        if (propertyId == null) {
            propertyId = "";
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0.Present presentM146518b = companion.m146518b(this.$searchCriteriaInput);
        AbstractC46506w0.Present presentM146518b2 = companion.m146518b(this.$searchOfferInput);
        AbstractC46506w0.Present presentM146518b3 = companion.m146518b(this.$shoppingContextInput);
        interfaceC3048a.mo12271u(2127268265);
        boolean zMo12268t = interfaceC3048a.mo12268t(this.$action) | interfaceC3048a.mo12203Q(this.$tracking) | interfaceC3048a.mo12203Q(this.$dialogHelper);
        final InterfaceC74590v interfaceC74590v = this.$tracking;
        final Function1<PackageDetailsPageEvent, Unit> function1 = this.$action;
        final C20520z c20520z = this.$dialogHelper;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function2() { // from class: com.expedia.packages.psr.detailsPage.compose.lodging.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C16669xda9061b2.invoke$lambda$3$lambda$2(interfaceC74590v, function1, c20520z, (RatePlan) obj, (List) obj2);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function2 function2 = (Function2) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(2127280791);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$dialogHelper) | interfaceC3048a.mo12268t(this.$action);
        final C20520z c20520z2 = this.$dialogHelper;
        final Function1<PackageDetailsPageEvent, Unit> function12 = this.$action;
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function1() { // from class: com.expedia.packages.psr.detailsPage.compose.lodging.s
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C16669xda9061b2.invoke$lambda$7$lambda$6(c20520z2, function12, (String) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        LoadLodgingChangeRoomContainerKt.LoadLodgingChangeRoomContainer(context, lodgingChangeRoomInput, propertyId, presentM146518b, presentM146518b2, presentM146518b3, function2, (Function1) objMo12199O2, interfaceC3048a, 0, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
