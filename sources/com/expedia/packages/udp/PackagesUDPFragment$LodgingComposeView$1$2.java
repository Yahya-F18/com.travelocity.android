package com.expedia.packages.udp;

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
import com.expedia.packages.utils.PackagesPropertyNaturalKeyInputUtilsKt;
import kotlin.C20520z;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.PropertyNaturalKeyInput;
import md0.PropertySearchCriteriaInput;
import md0.SearchOfferInput;
import mk.LodgingProductCardQuery;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import tz2.InterfaceC74590v;
import uz2.EnumC76865f;
import wz2.EnumC81214a;
import zh2.AbstractC87369h;
import zh2.AbstractC87370i;
import zh2.C87379r;

/* compiled from: PackagesUDPFragment.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesUDPFragment$LodgingComposeView$1$2 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ C20520z $dialogHelper;
    final /* synthetic */ PropertySearchCriteriaInput $it;
    final /* synthetic */ LodgingCardInput $lodgingCardInput;
    final /* synthetic */ LodgingCardInteractionHandler $lodgingCardInteractionHandler;
    final /* synthetic */ PropertyNaturalKeyInput $propertyNaturalKeyInput;
    final /* synthetic */ ShoppingPathPrimers $shoppingPathPrimers;
    final /* synthetic */ Ref.ObjectRef<InterfaceC53449i1<Boolean>> $showLodgingErrorView;
    final /* synthetic */ InterfaceC74590v $tracking;
    final /* synthetic */ PackagesUDPFragment this$0;

    public PackagesUDPFragment$LodgingComposeView$1$2(ShoppingPathPrimers shoppingPathPrimers, LodgingCardInput lodgingCardInput, PropertyNaturalKeyInput propertyNaturalKeyInput, PackagesUDPFragment packagesUDPFragment, PropertySearchCriteriaInput propertySearchCriteriaInput, LodgingCardInteractionHandler lodgingCardInteractionHandler, C20520z c20520z, InterfaceC74590v interfaceC74590v, Context context, Ref.ObjectRef<InterfaceC53449i1<Boolean>> objectRef) {
        this.$shoppingPathPrimers = shoppingPathPrimers;
        this.$lodgingCardInput = lodgingCardInput;
        this.$propertyNaturalKeyInput = propertyNaturalKeyInput;
        this.this$0 = packagesUDPFragment;
        this.$it = propertySearchCriteriaInput;
        this.$lodgingCardInteractionHandler = lodgingCardInteractionHandler;
        this.$dialogHelper = c20520z;
        this.$tracking = interfaceC74590v;
        this.$context = context;
        this.$showLodgingErrorView = objectRef;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(AbstractC87369h it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(PackagesUDPFragment packagesUDPFragment, String str, LodgingProductCardQuery.PropertyInfo propertyInfo) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(propertyInfo, "<unused var>");
        packagesUDPFragment.getViewModel().onLodgingCardLoaded();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5(ShoppingPathPrimers shoppingPathPrimers, LodgingCardInteractionHandler lodgingCardInteractionHandler, C20520z c20520z, LodgingCardInput lodgingCardInput, InterfaceC74590v interfaceC74590v, Context context, final PackagesUDPFragment packagesUDPFragment, AbstractC87370i it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (shoppingPathPrimers != null) {
            lodgingCardInteractionHandler.handleLodgingCardAction(it, c20520z, shoppingPathPrimers, lodgingCardInput, interfaceC74590v, context, new Function1() { // from class: com.expedia.packages.udp.t1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PackagesUDPFragment$LodgingComposeView$1$2.invoke$lambda$6$lambda$5$lambda$4(packagesUDPFragment, (LodgingCardCallbackEvents) obj);
                }
            });
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5$lambda$4(PackagesUDPFragment packagesUDPFragment, LodgingCardCallbackEvents event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof LodgingCardCallbackEvents.ChangeRoomButtonClick) {
            packagesUDPFragment.getViewModel().handleLodgingChangeRoomButtonClick(((LodgingCardCallbackEvents.ChangeRoomButtonClick) event).getRatePlan());
        } else if (event instanceof LodgingCardCallbackEvents.FooterButtonActionClick) {
            LodgingCardCallbackEvents.FooterButtonActionClick footerButtonActionClick = (LodgingCardCallbackEvents.FooterButtonActionClick) event;
            packagesUDPFragment.getViewModel().handleLodgingCardFooterButtonClick(footerButtonActionClick.getActionId(), footerButtonActionClick.getMisId());
        } else if (event instanceof LodgingCardCallbackEvents.StayDetailsLinkClick) {
            LodgingCardCallbackEvents.StayDetailsLinkClick stayDetailsLinkClick = (LodgingCardCallbackEvents.StayDetailsLinkClick) event;
            packagesUDPFragment.getViewModel().handleStayDetailsLinkClick(stayDetailsLinkClick.getLinkAction(), stayDetailsLinkClick.getPropertyId());
        } else {
            if (!(event instanceof LodgingCardCallbackEvents.RoomDetailsLinkClick)) {
                throw new NoWhenBranchMatchedException();
            }
            packagesUDPFragment.getViewModel().handleRoomDetailsLinkClick(((LodgingCardCallbackEvents.RoomDetailsLinkClick) event).getRatePlan());
        }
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
            C3049b.m12472S(-1288102148, i14, -1, "com.expedia.packages.udp.PackagesUDPFragment.LodgingComposeView.<anonymous>.<anonymous> (PackagesUDPFragment.kt:1141)");
        }
        ShoppingPathPrimers shoppingPathPrimers = this.$shoppingPathPrimers;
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
        ShoppingPathPrimers shoppingPathPrimers2 = this.$shoppingPathPrimers;
        String roomTypeId = (shoppingPathPrimers2 == null || (propertyPrimers2 = shoppingPathPrimers2.getPropertyPrimers()) == null || (propertyNaturalKey2 = propertyPrimers2.getPropertyNaturalKey()) == null) ? null : propertyNaturalKey2.getRoomTypeId();
        if (roomTypeId == null) {
            roomTypeId = "";
        }
        AbstractC46506w0.Present presentM146518b3 = companion.m146518b(roomTypeId);
        ShoppingPathPrimers shoppingPathPrimers3 = this.$shoppingPathPrimers;
        if (shoppingPathPrimers3 != null && (propertyPrimers = shoppingPathPrimers3.getPropertyPrimers()) != null && (propertyNaturalKey = propertyPrimers.getPropertyNaturalKey()) != null) {
            ratePlanId = propertyNaturalKey.getRatePlanId();
        }
        SearchOfferInput searchOfferInput = new SearchOfferInput(null, null, companion.m146518b(ratePlanId != null ? ratePlanId : ""), presentM146518b3, 3, null);
        Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, PackagesConstants.PACKAGE_LODGING_CARD_TEST_TAG);
        EnumC81214a enumC81214a = this.this$0.getViewModel().isUDPPerformanceImprovementEnabled() ? EnumC81214a.f335356f : EnumC81214a.f335354d;
        EnumC76865f enumC76865f = this.this$0.getViewModel().isUDPPerformanceImprovementEnabled() ? EnumC76865f.f311916h : EnumC76865f.f311913e;
        String str = propertyId;
        PropertySearchCriteriaInput propertySearchCriteriaInput = this.$it;
        final Ref.ObjectRef<InterfaceC53449i1<Boolean>> objectRef = this.$showLodgingErrorView;
        final PackagesUDPFragment packagesUDPFragment = this.this$0;
        InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-681617953, true, new Function3<Throwable, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.udp.PackagesUDPFragment$LodgingComposeView$1$2.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a2, Integer num) {
                invoke(th4, interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(Throwable it, InterfaceC3048a interfaceC3048a2, int i15) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-681617953, i15, -1, "com.expedia.packages.udp.PackagesUDPFragment.LodgingComposeView.<anonymous>.<anonymous>.<anonymous> (PackagesUDPFragment.kt:1160)");
                }
                objectRef.f160328d.setValue(Boolean.TRUE);
                packagesUDPFragment.getViewModel().onLodgingCardLoaded();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }, interfaceC3048a, 54);
        interfaceC3048a.mo12271u(-1595992795);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion2.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.packages.udp.q1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PackagesUDPFragment$LodgingComposeView$1$2.invoke$lambda$1$lambda$0((AbstractC87369h) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function1 function1 = (Function1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-1595990699);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
        final PackagesUDPFragment packagesUDPFragment2 = this.this$0;
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == companion2.m12453a()) {
            objMo12199O2 = new Function2() { // from class: com.expedia.packages.udp.r1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackagesUDPFragment$LodgingComposeView$1$2.invoke$lambda$3$lambda$2(packagesUDPFragment2, (String) obj, (LodgingProductCardQuery.PropertyInfo) obj2);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        Function2 function2 = (Function2) objMo12199O2;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-1595968241);
        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.$shoppingPathPrimers) | interfaceC3048a.mo12203Q(this.$lodgingCardInteractionHandler) | interfaceC3048a.mo12203Q(this.$dialogHelper) | interfaceC3048a.mo12203Q(this.$lodgingCardInput) | interfaceC3048a.mo12203Q(this.$tracking) | interfaceC3048a.mo12203Q(this.$context) | interfaceC3048a.mo12203Q(this.this$0);
        final ShoppingPathPrimers shoppingPathPrimers4 = this.$shoppingPathPrimers;
        final LodgingCardInteractionHandler lodgingCardInteractionHandler = this.$lodgingCardInteractionHandler;
        final C20520z c20520z = this.$dialogHelper;
        final LodgingCardInput lodgingCardInput = this.$lodgingCardInput;
        final InterfaceC74590v interfaceC74590v = this.$tracking;
        final Context context = this.$context;
        final PackagesUDPFragment packagesUDPFragment3 = this.this$0;
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12203Q2 || objMo12199O3 == companion2.m12453a()) {
            objMo12199O3 = new Function1() { // from class: com.expedia.packages.udp.s1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PackagesUDPFragment$LodgingComposeView$1$2.invoke$lambda$6$lambda$5(shoppingPathPrimers4, lodgingCardInteractionHandler, c20520z, lodgingCardInput, interfaceC74590v, context, packagesUDPFragment3, (AbstractC87370i) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        interfaceC3048a.mo12262r();
        C87379r.m274444b(null, str, propertySearchCriteriaInput, presentM146518b, searchOfferInput, presentM146518b2, dummyKeyInfo, enumC81214a, enumC76865f, null, false, interfaceC76973aM241308e, null, null, modifierM15206a, function1, function2, (Function1) objMo12199O3, interfaceC3048a, 0, 221232, 13825);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
