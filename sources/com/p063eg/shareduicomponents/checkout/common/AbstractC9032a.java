package com.p063eg.shareduicomponents.checkout.common;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.cars.utils.CarConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import md0.xx1;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutLogEvent.kt */
@Metadata(m122959d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001B\u001d\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\u0003\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\u0004\u0010\bR\u0014\u0010\f\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0016\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\u0082\u0001\u001e\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./01234¨\u00065"}, m122960d2 = {"Lcom/eg/shareduicomponents/checkout/common/a;", "", "", "isFromWebView", "isHybridCheckout", "<init>", "(ZZ)V", "Z", "()Z", "", "getModuleName", "()Ljava/lang/String;", "moduleName", "getType", "type", "getMessage", GrowthMobileProviderImpl.MESSAGE, "getCheckoutSessionId", "checkoutSessionId", "Lmd0/xx1;", "getLineOfBusiness", "()Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lcom/eg/shareduicomponents/checkout/common/AppliedCouponNotAvailableEvent;", "Lcom/eg/shareduicomponents/checkout/common/BreadCrumbLogEvent;", "Lcom/eg/shareduicomponents/checkout/common/ConfirmationPageButtonClickEvent;", "Lcom/eg/shareduicomponents/checkout/common/CouponNullSignInUrl;", "Lcom/eg/shareduicomponents/checkout/common/MessageInvalidInModuleNotificationParamEvent;", "Lcom/eg/shareduicomponents/checkout/common/MessageModuleLinkClickEvent;", "Lcom/eg/shareduicomponents/checkout/common/MessageModuleNotificationTypeNotHandled;", "Lcom/eg/shareduicomponents/checkout/common/MessageModuleTravelAdvisoryClickedEvent;", "Lcom/eg/shareduicomponents/checkout/common/ModalEvent;", "Lcom/eg/shareduicomponents/checkout/common/ModuleErrorEvent;", "Lcom/eg/shareduicomponents/checkout/common/ModuleFullSheetViewedEvent;", "Lcom/eg/shareduicomponents/checkout/common/ModuleInitiatedEvent;", "Lcom/eg/shareduicomponents/checkout/common/ModuleLoadRetryEvent;", "Lcom/eg/shareduicomponents/checkout/common/ModuleLoadedEvent;", "Lcom/eg/shareduicomponents/checkout/common/ModuleNetworkEvent;", "Lcom/eg/shareduicomponents/checkout/common/ModuleNullDataEvent;", "Lcom/eg/shareduicomponents/checkout/common/ModulePresentedEvent;", "Lcom/eg/shareduicomponents/checkout/common/ModuleToggleClickedEvent;", "Lcom/eg/shareduicomponents/checkout/common/ModuleUpdateFailureEvent;", "Lcom/eg/shareduicomponents/checkout/common/ModuleUpdateInitiatedEvent;", "Lcom/eg/shareduicomponents/checkout/common/ModuleUpdateSuccessEvent;", "Lcom/eg/shareduicomponents/checkout/common/ModuleValidationFailedEvent;", "Lcom/eg/shareduicomponents/checkout/common/ModuleValidationSuccessEvent;", "Lcom/eg/shareduicomponents/checkout/common/NavigateToConfirmationScreenEvent;", "Lcom/eg/shareduicomponents/checkout/common/NoInternetFailureEvent;", "Lcom/eg/shareduicomponents/checkout/common/PaymentSelectedFOPMismatch;", "Lcom/eg/shareduicomponents/checkout/common/PaypalWebViewRedirectInitiatedEvent;", "Lcom/eg/shareduicomponents/checkout/common/SessionTokenUpdated;", "Lcom/eg/shareduicomponents/checkout/common/SmartFormCollapsibleModuleInvalidState;", "Lcom/eg/shareduicomponents/checkout/common/SmartFormUnidentifiedField;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.eg.shareduicomponents.checkout.common.a */
/* loaded from: classes18.dex */
public abstract class AbstractC9032a {
    public static final int $stable = 0;
    private final boolean isFromWebView;
    private final boolean isHybridCheckout;

    public /* synthetic */ AbstractC9032a(boolean z14, boolean z15, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, z15);
    }

    @NotNull
    public abstract String getCheckoutSessionId();

    @NotNull
    public abstract xx1 getLineOfBusiness();

    @NotNull
    public abstract String getMessage();

    @NotNull
    public abstract String getModuleName();

    @NotNull
    public abstract String getType();

    /* renamed from: isFromWebView, reason: from getter */
    public final boolean getIsFromWebView() {
        return this.isFromWebView;
    }

    /* renamed from: isHybridCheckout, reason: from getter */
    public final boolean getIsHybridCheckout() {
        return this.isHybridCheckout;
    }

    private AbstractC9032a(boolean z14, boolean z15) {
        this.isFromWebView = z14;
        this.isHybridCheckout = z15;
    }

    public /* synthetic */ AbstractC9032a(boolean z14, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? true : z15, null);
    }
}
