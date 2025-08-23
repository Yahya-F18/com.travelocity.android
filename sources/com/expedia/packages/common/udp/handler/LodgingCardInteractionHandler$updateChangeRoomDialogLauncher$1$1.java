package com.expedia.packages.common.udp.handler;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.packages.common.udp.handler.LodgingCardCallbackEvents;
import com.expedia.packages.psr.detailsPage.compose.lodging.LoadLodgingChangeRoomContainerKt;
import com.expedia.packages.psr.detailsPage.compose.lodging.LodgingChangeRoomInput;
import com.expedia.packages.shared.data.PropertyNaturalKey;
import com.expedia.packages.shared.data.ShoppingPathPrimers;
import com.expedia.packages.udp.data.LodgingCardInput;
import java.util.List;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.SearchOfferInput;
import md0.vr0;
import s72.C68042r;
import sy.RatePlan;
import tz2.InterfaceC74590v;

/* compiled from: LodgingCardInteractionHandler.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LodgingCardInteractionHandler$updateChangeRoomDialogLauncher$1$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ Function1<LodgingCardCallbackEvents, Unit> $callbackEvents;
    final /* synthetic */ LodgingCardInput $lodgingCardInput;
    final /* synthetic */ ShoppingPathPrimers.PropertyPrimers $propertyPrimers;
    final /* synthetic */ InterfaceC74590v $tracking;

    /* JADX WARN: Multi-variable type inference failed */
    public LodgingCardInteractionHandler$updateChangeRoomDialogLauncher$1$1(LodgingCardInput lodgingCardInput, ShoppingPathPrimers.PropertyPrimers propertyPrimers, InterfaceC74590v interfaceC74590v, Function1<? super LodgingCardCallbackEvents, Unit> function1) {
        this.$lodgingCardInput = lodgingCardInput;
        this.$propertyPrimers = propertyPrimers;
        this.$tracking = interfaceC74590v;
        this.$callbackEvents = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(Function1 function1, InterfaceC74590v interfaceC74590v, RatePlan ratePlan, List list) {
        UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics;
        Intrinsics.checkNotNullParameter(ratePlan, "ratePlan");
        RatePlan.ClientSideAnalytics clientSideAnalytics = ratePlan.getClientSideAnalytics();
        if (clientSideAnalytics != null && (uisPrimeClientSideAnalytics = clientSideAnalytics.getUisPrimeClientSideAnalytics()) != null) {
            C68042r.m213549l(interfaceC74590v, LodgingCardInteractionHandlerKt.getAnalyticsData(uisPrimeClientSideAnalytics.getLinkName(), uisPrimeClientSideAnalytics.getReferrerId(), vr0.f205000g));
        }
        function1.invoke(new LodgingCardCallbackEvents.ChangeRoomButtonClick(ratePlan));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$3(String str) {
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
            C3049b.m12472S(-1587393688, i14, -1, "com.expedia.packages.common.udp.handler.LodgingCardInteractionHandler.updateChangeRoomDialogLauncher.<anonymous>.<anonymous> (LodgingCardInteractionHandler.kt:350)");
        }
        Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        LodgingChangeRoomInput lodgingChangeRoomInput = this.$lodgingCardInput.getLodgingChangeRoomInput();
        PropertyNaturalKey propertyNaturalKey = this.$propertyPrimers.getPropertyNaturalKey();
        String propertyId = propertyNaturalKey != null ? propertyNaturalKey.getPropertyId() : null;
        if (propertyId == null) {
            propertyId = "";
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0.Present presentM146518b = companion.m146518b(this.$lodgingCardInput.getPropertySearchCriteriaInput());
        PropertyNaturalKey propertyNaturalKey2 = this.$propertyPrimers.getPropertyNaturalKey();
        String roomTypeId = propertyNaturalKey2 != null ? propertyNaturalKey2.getRoomTypeId() : null;
        if (roomTypeId == null) {
            roomTypeId = "";
        }
        AbstractC46506w0.Present presentM146518b2 = companion.m146518b(roomTypeId);
        PropertyNaturalKey propertyNaturalKey3 = this.$propertyPrimers.getPropertyNaturalKey();
        String ratePlanId = propertyNaturalKey3 != null ? propertyNaturalKey3.getRatePlanId() : null;
        AbstractC46506w0.Present presentM146518b3 = companion.m146518b(new SearchOfferInput(null, null, companion.m146518b(ratePlanId != null ? ratePlanId : ""), presentM146518b2, 3, null));
        AbstractC46506w0.Present presentM146518b4 = companion.m146518b(this.$lodgingCardInput.getShoppingContext());
        interfaceC3048a.mo12271u(1669307453);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$tracking) | interfaceC3048a.mo12268t(this.$callbackEvents);
        final Function1<LodgingCardCallbackEvents, Unit> function1 = this.$callbackEvents;
        final InterfaceC74590v interfaceC74590v = this.$tracking;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function2() { // from class: com.expedia.packages.common.udp.handler.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LodgingCardInteractionHandler$updateChangeRoomDialogLauncher$1$1.invoke$lambda$2$lambda$1(function1, interfaceC74590v, (RatePlan) obj, (List) obj2);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function2 function2 = (Function2) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1669332256);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function1() { // from class: com.expedia.packages.common.udp.handler.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LodgingCardInteractionHandler$updateChangeRoomDialogLauncher$1$1.invoke$lambda$4$lambda$3((String) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        LoadLodgingChangeRoomContainerKt.LoadLodgingChangeRoomContainer(context, lodgingChangeRoomInput, propertyId, presentM146518b, presentM146518b3, presentM146518b4, function2, (Function1) objMo12199O2, interfaceC3048a, 12582912, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
