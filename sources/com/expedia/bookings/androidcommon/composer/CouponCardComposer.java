package com.expedia.bookings.androidcommon.composer;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.action.AppAction;
import com.expedia.bookings.androidcommon.action.ImpressionAction;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.CouponCardItem;
import com.expedia.bookings.data.sdui.SDUIImpressionEventTracking;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.Map;
import kotlin.C20486m1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import rr1.AbstractC65899b;
import vq1.C78233p;

/* compiled from: CouponCardComposer.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J;\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJG\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u00122\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0015¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/composer/CouponCardComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;", "Lcom/expedia/bookings/androidcommon/uilistitem/CouponCardItem;", "<init>", "()V", "", "event", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "Lkotlin/Function1;", "", "", "onAction", "trackCouponsCreditsEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "block", "Landroidx/compose/ui/Modifier;", "modifier", "", "additionalContextArgs", "Content", "(Lcom/expedia/bookings/androidcommon/uilistitem/CouponCardItem;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class CouponCardComposer extends AbstractBlockComposer<CouponCardItem> {
    public static final int $stable = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$1$lambda$0(CouponCardComposer couponCardComposer, Function1 function1) {
        couponCardComposer.trackCouponsCreditsEvent("VIEW", "Coupons n Credits viewed", "App.LS.Creditredemptionbanner.Viewed", function1);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$10$lambda$9(CouponCardComposer couponCardComposer, Function1 function1, CouponCardItem couponCardItem) {
        couponCardComposer.trackCouponsCreditsEvent(MJExtensionShareKt.SHARE_TRIP_EVENT_CLICK, "Check Airline Credits", "App.LS.Creditredemptionbanner.Checkairlinescredit.Clicked", function1);
        AppAction secondaryLinkAction = couponCardItem.getSecondaryLinkAction();
        if (secondaryLinkAction != null) {
            function1.invoke(secondaryLinkAction);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$4$lambda$3(CouponCardItem couponCardItem, Function1 function1) {
        AppAction action = couponCardItem.getAction();
        if (action != null) {
            function1.invoke(action);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$7$lambda$6(CouponCardComposer couponCardComposer, Function1 function1, CouponCardItem couponCardItem) {
        couponCardComposer.trackCouponsCreditsEvent(MJExtensionShareKt.SHARE_TRIP_EVENT_CLICK, "Check Coupons", "App.LS.Creditredemptionbanner.Checkcoupons.Clicked", function1);
        AppAction primaryLinkAction = couponCardItem.getPrimaryLinkAction();
        if (primaryLinkAction != null) {
            function1.invoke(primaryLinkAction);
        }
        return Unit.f159932a;
    }

    private final void trackCouponsCreditsEvent(String event, String linkName, String referrerId, Function1<Object, Unit> onAction) {
        onAction.invoke(new ImpressionAction(new SDUIImpressionEventTracking(event, linkName, referrerId)));
    }

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((CouponCardItem) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    public void Content(@NotNull final CouponCardItem block, @NotNull Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull final Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(1406895655);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1406895655, i14, -1, "com.expedia.bookings.androidcommon.composer.CouponCardComposer.Content (CouponCardComposer.kt:20)");
        }
        String body = block.getBody();
        AbstractC65899b graphic = block.getGraphic();
        String primaryLinkText = block.getPrimaryLinkText();
        String secondaryLinkText = block.getSecondaryLinkText();
        interfaceC3048a.mo12271u(-931200898);
        int i15 = (57344 & i14) ^ 24576;
        int i16 = (i14 & 7168) ^ 3072;
        boolean z14 = ((i15 > 16384 && interfaceC3048a.mo12268t(this)) || (i14 & 24576) == 16384) | ((i16 > 2048 && interfaceC3048a.mo12268t(onAction)) || (i14 & 3072) == 2048);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: com.expedia.bookings.androidcommon.composer.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CouponCardComposer.Content$lambda$1$lambda$0(this.f47494d, onAction);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        Modifier modifierM245735z = C78233p.m245735z(modifier, "couponsAndCredits", null, false, false, false, null, (Function0) objMo12199O, 62, null);
        interfaceC3048a.mo12271u(-931228716);
        int i17 = (i14 & 14) ^ 6;
        boolean z15 = ((i17 > 4 && interfaceC3048a.mo12268t(block)) || (i14 & 6) == 4) | ((i16 > 2048 && interfaceC3048a.mo12268t(onAction)) || (i14 & 3072) == 2048);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function0() { // from class: com.expedia.bookings.androidcommon.composer.h
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CouponCardComposer.Content$lambda$4$lambda$3(block, onAction);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        Function0 function0 = (Function0) objMo12199O2;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-931222868);
        boolean z16 = ((i15 > 16384 && interfaceC3048a.mo12268t(this)) || (i14 & 24576) == 16384) | ((i16 > 2048 && interfaceC3048a.mo12268t(onAction)) || (i14 & 3072) == 2048) | ((i17 > 4 && interfaceC3048a.mo12268t(block)) || (i14 & 6) == 4);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (z16 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O3 = new Function0() { // from class: com.expedia.bookings.androidcommon.composer.i
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CouponCardComposer.Content$lambda$7$lambda$6(this.f47502d, onAction, block);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        Function0 function02 = (Function0) objMo12199O3;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-931212547);
        boolean z17 = ((i16 > 2048 && interfaceC3048a.mo12268t(onAction)) || (i14 & 3072) == 2048) | ((i15 > 16384 && interfaceC3048a.mo12268t(this)) || (i14 & 24576) == 16384) | ((i17 > 4 && interfaceC3048a.mo12268t(block)) || (i14 & 6) == 4);
        Object objMo12199O4 = interfaceC3048a.mo12199O();
        if (z17 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O4 = new Function0() { // from class: com.expedia.bookings.androidcommon.composer.j
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CouponCardComposer.Content$lambda$10$lambda$9(this.f47506d, onAction, block);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O4);
        }
        interfaceC3048a.mo12262r();
        C20486m1.m59757z(modifierM245735z, null, body, graphic, function0, false, primaryLinkText, secondaryLinkText, null, function02, (Function0) objMo12199O4, null, null, null, null, null, null, null, false, interfaceC3048a, 48, 0, 522528);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
