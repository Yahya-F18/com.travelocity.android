package com.expedia.bookings.launch.coupon;

import android.content.Context;
import android.view.View;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.creditcard.application.data.model.CreditCardApplicationEvent;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponCardViewModel.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÂ\u0003J\t\u0010\u0019\u001a\u00020\bHÂ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÂ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÂ\u0003J]\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/launch/coupon/CouponCardViewModel;", "Landroid/view/View$OnClickListener;", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "couponCardOmnitureTracking", "Lcom/expedia/bookings/launch/coupon/CouponCardOmnitureTracking;", "webViewLauncher", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "bodyString", "linkString", CreditCardApplicationEvent.Navigate.WEB_VIEW_TITLE, "couponURL", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/launch/coupon/CouponCardOmnitureTracking;Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBodyString", "()Ljava/lang/String;", "getLinkString", "onClick", "", Defaults.ABLY_VERSION_PARAM, "Landroid/view/View;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CouponCardViewModel implements View.OnClickListener {
    public static final int $stable = 8;

    @NotNull
    private final String bodyString;

    @NotNull
    private final CouponCardOmnitureTracking couponCardOmnitureTracking;

    @NotNull
    private final String couponURL;
    private final String linkName;

    @NotNull
    private final String linkString;
    private final String referrerId;

    @NotNull
    private final EGWebViewLauncher webViewLauncher;

    @NotNull
    private final String webViewTitle;

    public CouponCardViewModel(String str, String str2, @NotNull CouponCardOmnitureTracking couponCardOmnitureTracking, @NotNull EGWebViewLauncher webViewLauncher, @NotNull String bodyString, @NotNull String linkString, @NotNull String webViewTitle, @NotNull String couponURL) {
        Intrinsics.checkNotNullParameter(couponCardOmnitureTracking, "couponCardOmnitureTracking");
        Intrinsics.checkNotNullParameter(webViewLauncher, "webViewLauncher");
        Intrinsics.checkNotNullParameter(bodyString, "bodyString");
        Intrinsics.checkNotNullParameter(linkString, "linkString");
        Intrinsics.checkNotNullParameter(webViewTitle, "webViewTitle");
        Intrinsics.checkNotNullParameter(couponURL, "couponURL");
        this.linkName = str;
        this.referrerId = str2;
        this.couponCardOmnitureTracking = couponCardOmnitureTracking;
        this.webViewLauncher = webViewLauncher;
        this.bodyString = bodyString;
        this.linkString = linkString;
        this.webViewTitle = webViewTitle;
        this.couponURL = couponURL;
    }

    /* renamed from: component1, reason: from getter */
    private final String getLinkName() {
        return this.linkName;
    }

    /* renamed from: component2, reason: from getter */
    private final String getReferrerId() {
        return this.referrerId;
    }

    /* renamed from: component3, reason: from getter */
    private final CouponCardOmnitureTracking getCouponCardOmnitureTracking() {
        return this.couponCardOmnitureTracking;
    }

    /* renamed from: component4, reason: from getter */
    private final EGWebViewLauncher getWebViewLauncher() {
        return this.webViewLauncher;
    }

    /* renamed from: component7, reason: from getter */
    private final String getWebViewTitle() {
        return this.webViewTitle;
    }

    /* renamed from: component8, reason: from getter */
    private final String getCouponURL() {
        return this.couponURL;
    }

    public static /* synthetic */ CouponCardViewModel copy$default(CouponCardViewModel couponCardViewModel, String str, String str2, CouponCardOmnitureTracking couponCardOmnitureTracking, EGWebViewLauncher eGWebViewLauncher, String str3, String str4, String str5, String str6, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = couponCardViewModel.linkName;
        }
        if ((i14 & 2) != 0) {
            str2 = couponCardViewModel.referrerId;
        }
        if ((i14 & 4) != 0) {
            couponCardOmnitureTracking = couponCardViewModel.couponCardOmnitureTracking;
        }
        if ((i14 & 8) != 0) {
            eGWebViewLauncher = couponCardViewModel.webViewLauncher;
        }
        if ((i14 & 16) != 0) {
            str3 = couponCardViewModel.bodyString;
        }
        if ((i14 & 32) != 0) {
            str4 = couponCardViewModel.linkString;
        }
        if ((i14 & 64) != 0) {
            str5 = couponCardViewModel.webViewTitle;
        }
        if ((i14 & 128) != 0) {
            str6 = couponCardViewModel.couponURL;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str3;
        String str10 = str4;
        return couponCardViewModel.copy(str, str2, couponCardOmnitureTracking, eGWebViewLauncher, str9, str10, str7, str8);
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getBodyString() {
        return this.bodyString;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getLinkString() {
        return this.linkString;
    }

    @NotNull
    public final CouponCardViewModel copy(String linkName, String referrerId, @NotNull CouponCardOmnitureTracking couponCardOmnitureTracking, @NotNull EGWebViewLauncher webViewLauncher, @NotNull String bodyString, @NotNull String linkString, @NotNull String webViewTitle, @NotNull String couponURL) {
        Intrinsics.checkNotNullParameter(couponCardOmnitureTracking, "couponCardOmnitureTracking");
        Intrinsics.checkNotNullParameter(webViewLauncher, "webViewLauncher");
        Intrinsics.checkNotNullParameter(bodyString, "bodyString");
        Intrinsics.checkNotNullParameter(linkString, "linkString");
        Intrinsics.checkNotNullParameter(webViewTitle, "webViewTitle");
        Intrinsics.checkNotNullParameter(couponURL, "couponURL");
        return new CouponCardViewModel(linkName, referrerId, couponCardOmnitureTracking, webViewLauncher, bodyString, linkString, webViewTitle, couponURL);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CouponCardViewModel)) {
            return false;
        }
        CouponCardViewModel couponCardViewModel = (CouponCardViewModel) other;
        return Intrinsics.m123810e(this.linkName, couponCardViewModel.linkName) && Intrinsics.m123810e(this.referrerId, couponCardViewModel.referrerId) && Intrinsics.m123810e(this.couponCardOmnitureTracking, couponCardViewModel.couponCardOmnitureTracking) && Intrinsics.m123810e(this.webViewLauncher, couponCardViewModel.webViewLauncher) && Intrinsics.m123810e(this.bodyString, couponCardViewModel.bodyString) && Intrinsics.m123810e(this.linkString, couponCardViewModel.linkString) && Intrinsics.m123810e(this.webViewTitle, couponCardViewModel.webViewTitle) && Intrinsics.m123810e(this.couponURL, couponCardViewModel.couponURL);
    }

    @NotNull
    public final String getBodyString() {
        return this.bodyString;
    }

    @NotNull
    public final String getLinkString() {
        return this.linkString;
    }

    public int hashCode() {
        String str = this.linkName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.referrerId;
        return ((((((((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.couponCardOmnitureTracking.hashCode()) * 31) + this.webViewLauncher.hashCode()) * 31) + this.bodyString.hashCode()) * 31) + this.linkString.hashCode()) * 31) + this.webViewTitle.hashCode()) * 31) + this.couponURL.hashCode();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v14) {
        Intrinsics.checkNotNullParameter(v14, "v");
        EGWebViewLauncher eGWebViewLauncher = this.webViewLauncher;
        Context context = v14.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        EGWebViewLauncher.DefaultImpls.launchWebViewActivityWithStringTitle$default(eGWebViewLauncher, context, this.webViewTitle, this.couponURL, null, false, false, false, false, false, false, 1008, null);
        this.couponCardOmnitureTracking.trackCouponCardViewClick(this.linkName, this.referrerId);
    }

    @NotNull
    public String toString() {
        return "CouponCardViewModel(linkName=" + this.linkName + ", referrerId=" + this.referrerId + ", couponCardOmnitureTracking=" + this.couponCardOmnitureTracking + ", webViewLauncher=" + this.webViewLauncher + ", bodyString=" + this.bodyString + ", linkString=" + this.linkString + ", webViewTitle=" + this.webViewTitle + ", couponURL=" + this.couponURL + ")";
    }
}
