package com.onetrust.otpublishers.headless.p157UI.DataModels;

import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19639a;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19646d0;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19648f;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19666x;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19667y;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b;\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BÝ\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\u0006\u0010\u001d\u001a\u00020\u0010\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010!J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0010HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0013HÆ\u0003J\t\u0010E\u001a\u00020\u0015HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010K\u001a\u00020\u0005HÆ\u0003J\t\u0010L\u001a\u00020\u001cHÆ\u0003J\t\u0010M\u001a\u00020\u0010HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u001fHÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010V\u001a\u00020\rHÆ\u0003J\u008f\u0002\u0010W\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u00102\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010X\u001a\u00020\u00132\b\u0010Y\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010Z\u001a\u00020[HÖ\u0001J\t\u0010\\\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u001d\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010%R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010%R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010%R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010%R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010%R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010%R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010.R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010%R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010%R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010%R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010%R\u0013\u0010 \u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010%R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010%R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010%R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010%R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b?\u0010#¨\u0006]"}, m122960d2 = {"Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "", "pcBackgroundColor", "", "vendorListUIProperty", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTVendorListUIProperty;", OTUXParamsKeys.OT_UX_FILTER_COLOR_ON, OTUXParamsKeys.OT_UX_FILTER_COLOR_OFF, "dividerColor", OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR, "toggleThumbOnColor", "toggleThumbOffColor", "confirmMyChoiceProperty", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/ButtonProperty;", "pcButtonTextColor", "vlTitleTextProperty", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/TextProperty;", "pcTextColor", "isGeneralVendorToggleEnabled", "", "searchBarProperty", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/SearchBarProperty;", "iabVendorsTitle", "googleVendorsTitle", "consentLabel", OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR, "pcButtonColor", "vlPageHeaderTitle", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTPageHeaderProperty;", "allowAllToggleTextProperty", "otPCUIProperty", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTPCUIProperty;", OTUXParamsKeys.OT_UX_RIGHT_CHEVRON_COLOR, "(Ljava/lang/String;Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTVendorListUIProperty;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/onetrust/otpublishers/headless/UI/UIProperty/ButtonProperty;Ljava/lang/String;Lcom/onetrust/otpublishers/headless/UI/UIProperty/TextProperty;Ljava/lang/String;ZLcom/onetrust/otpublishers/headless/UI/UIProperty/SearchBarProperty;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTPageHeaderProperty;Lcom/onetrust/otpublishers/headless/UI/UIProperty/TextProperty;Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTPCUIProperty;Ljava/lang/String;)V", "getAllowAllToggleTextProperty", "()Lcom/onetrust/otpublishers/headless/UI/UIProperty/TextProperty;", "getBackButtonColor", "()Ljava/lang/String;", "getConfirmMyChoiceProperty", "()Lcom/onetrust/otpublishers/headless/UI/UIProperty/ButtonProperty;", "getConsentLabel", "getDividerColor", "getFilterOffColor", "getFilterOnColor", "getGoogleVendorsTitle", "getIabVendorsTitle", "()Z", "getOtPCUIProperty", "()Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTPCUIProperty;", "getPcBackgroundColor", "getPcButtonColor", "getPcButtonTextColor", "getPcTextColor", "getRightChevronColor", "getSearchBarProperty", "()Lcom/onetrust/otpublishers/headless/UI/UIProperty/SearchBarProperty;", "getToggleThumbOffColor", "getToggleThumbOnColor", "getToggleTrackColor", "getVendorListUIProperty", "()Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTVendorListUIProperty;", "getVlPageHeaderTitle", "()Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTPageHeaderProperty;", "getVlTitleTextProperty", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: com.onetrust.otpublishers.headless.UI.DataModels.k, reason: from Kotlin metadata and from toString */
/* loaded from: classes11.dex */
public final /* data */ class VendorListData {

    /* renamed from: a, reason: from toString */
    public final String pcBackgroundColor;

    /* renamed from: b, reason: from toString */
    @NotNull
    public final C19646d0 vendorListUIProperty;

    /* renamed from: c, reason: from toString */
    public final String filterOnColor;

    /* renamed from: d, reason: from toString */
    public final String filterOffColor;

    /* renamed from: e, reason: from toString */
    public final String dividerColor;

    /* renamed from: f, reason: from toString */
    public final String toggleTrackColor;

    /* renamed from: g, reason: from toString */
    public final String toggleThumbOnColor;

    /* renamed from: h, reason: from toString */
    public final String toggleThumbOffColor;

    /* renamed from: i, reason: from toString */
    @NotNull
    public final C19648f confirmMyChoiceProperty;

    /* renamed from: j, reason: from toString */
    public final String pcButtonTextColor;

    /* renamed from: k, reason: from toString */
    @NotNull
    public final C19643c vlTitleTextProperty;

    /* renamed from: l, reason: from toString */
    public final String pcTextColor;

    /* renamed from: m, reason: from toString */
    public final boolean isGeneralVendorToggleEnabled;

    /* renamed from: n, reason: from toString */
    @NotNull
    public final C19639a searchBarProperty;

    /* renamed from: o, reason: from toString */
    public final String iabVendorsTitle;

    /* renamed from: p, reason: from toString */
    public final String googleVendorsTitle;

    /* renamed from: q, reason: from toString */
    public final String consentLabel;

    /* renamed from: r, reason: from toString */
    public final String backButtonColor;

    /* renamed from: s, reason: from toString */
    public final String pcButtonColor;

    /* renamed from: t, reason: from toString */
    @NotNull
    public final C19667y vlPageHeaderTitle;

    /* renamed from: u, reason: from toString */
    @NotNull
    public final C19643c allowAllToggleTextProperty;

    /* renamed from: v, reason: from toString */
    public final C19666x otPCUIProperty;

    /* renamed from: w, reason: from toString */
    public final String rightChevronColor;

    public VendorListData(String str, @NotNull C19646d0 vendorListUIProperty, String str2, String str3, String str4, String str5, String str6, String str7, @NotNull C19648f confirmMyChoiceProperty, String str8, @NotNull C19643c vlTitleTextProperty, String str9, boolean z14, @NotNull C19639a searchBarProperty, String str10, String str11, String str12, String str13, String str14, @NotNull C19667y vlPageHeaderTitle, @NotNull C19643c allowAllToggleTextProperty, C19666x c19666x, String str15) {
        Intrinsics.checkNotNullParameter(vendorListUIProperty, "vendorListUIProperty");
        Intrinsics.checkNotNullParameter(confirmMyChoiceProperty, "confirmMyChoiceProperty");
        Intrinsics.checkNotNullParameter(vlTitleTextProperty, "vlTitleTextProperty");
        Intrinsics.checkNotNullParameter(searchBarProperty, "searchBarProperty");
        Intrinsics.checkNotNullParameter(vlPageHeaderTitle, "vlPageHeaderTitle");
        Intrinsics.checkNotNullParameter(allowAllToggleTextProperty, "allowAllToggleTextProperty");
        this.pcBackgroundColor = str;
        this.vendorListUIProperty = vendorListUIProperty;
        this.filterOnColor = str2;
        this.filterOffColor = str3;
        this.dividerColor = str4;
        this.toggleTrackColor = str5;
        this.toggleThumbOnColor = str6;
        this.toggleThumbOffColor = str7;
        this.confirmMyChoiceProperty = confirmMyChoiceProperty;
        this.pcButtonTextColor = str8;
        this.vlTitleTextProperty = vlTitleTextProperty;
        this.pcTextColor = str9;
        this.isGeneralVendorToggleEnabled = z14;
        this.searchBarProperty = searchBarProperty;
        this.iabVendorsTitle = str10;
        this.googleVendorsTitle = str11;
        this.consentLabel = str12;
        this.backButtonColor = str13;
        this.pcButtonColor = str14;
        this.vlPageHeaderTitle = vlPageHeaderTitle;
        this.allowAllToggleTextProperty = allowAllToggleTextProperty;
        this.otPCUIProperty = c19666x;
        this.rightChevronColor = str15;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VendorListData)) {
            return false;
        }
        VendorListData vendorListData = (VendorListData) other;
        return Intrinsics.m123810e(this.pcBackgroundColor, vendorListData.pcBackgroundColor) && Intrinsics.m123810e(this.vendorListUIProperty, vendorListData.vendorListUIProperty) && Intrinsics.m123810e(this.filterOnColor, vendorListData.filterOnColor) && Intrinsics.m123810e(this.filterOffColor, vendorListData.filterOffColor) && Intrinsics.m123810e(this.dividerColor, vendorListData.dividerColor) && Intrinsics.m123810e(this.toggleTrackColor, vendorListData.toggleTrackColor) && Intrinsics.m123810e(this.toggleThumbOnColor, vendorListData.toggleThumbOnColor) && Intrinsics.m123810e(this.toggleThumbOffColor, vendorListData.toggleThumbOffColor) && Intrinsics.m123810e(this.confirmMyChoiceProperty, vendorListData.confirmMyChoiceProperty) && Intrinsics.m123810e(this.pcButtonTextColor, vendorListData.pcButtonTextColor) && Intrinsics.m123810e(this.vlTitleTextProperty, vendorListData.vlTitleTextProperty) && Intrinsics.m123810e(this.pcTextColor, vendorListData.pcTextColor) && this.isGeneralVendorToggleEnabled == vendorListData.isGeneralVendorToggleEnabled && Intrinsics.m123810e(this.searchBarProperty, vendorListData.searchBarProperty) && Intrinsics.m123810e(this.iabVendorsTitle, vendorListData.iabVendorsTitle) && Intrinsics.m123810e(this.googleVendorsTitle, vendorListData.googleVendorsTitle) && Intrinsics.m123810e(this.consentLabel, vendorListData.consentLabel) && Intrinsics.m123810e(this.backButtonColor, vendorListData.backButtonColor) && Intrinsics.m123810e(this.pcButtonColor, vendorListData.pcButtonColor) && Intrinsics.m123810e(this.vlPageHeaderTitle, vendorListData.vlPageHeaderTitle) && Intrinsics.m123810e(this.allowAllToggleTextProperty, vendorListData.allowAllToggleTextProperty) && Intrinsics.m123810e(this.otPCUIProperty, vendorListData.otPCUIProperty) && Intrinsics.m123810e(this.rightChevronColor, vendorListData.rightChevronColor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        String str = this.pcBackgroundColor;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.vendorListUIProperty.hashCode()) * 31;
        String str2 = this.filterOnColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.filterOffColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.dividerColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.toggleTrackColor;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.toggleThumbOnColor;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.toggleThumbOffColor;
        int iHashCode7 = (((iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.confirmMyChoiceProperty.hashCode()) * 31;
        String str8 = this.pcButtonTextColor;
        int iHashCode8 = (((iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31) + this.vlTitleTextProperty.hashCode()) * 31;
        String str9 = this.pcTextColor;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        boolean z14 = this.isGeneralVendorToggleEnabled;
        int i14 = z14;
        if (z14 != 0) {
            i14 = 1;
        }
        int iHashCode10 = (((iHashCode9 + i14) * 31) + this.searchBarProperty.hashCode()) * 31;
        String str10 = this.iabVendorsTitle;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.googleVendorsTitle;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.consentLabel;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.backButtonColor;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.pcButtonColor;
        int iHashCode15 = (((((iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31) + this.vlPageHeaderTitle.hashCode()) * 31) + this.allowAllToggleTextProperty.hashCode()) * 31;
        C19666x c19666x = this.otPCUIProperty;
        int iHashCode16 = (iHashCode15 + (c19666x == null ? 0 : c19666x.hashCode())) * 31;
        String str15 = this.rightChevronColor;
        return iHashCode16 + (str15 != null ? str15.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VendorListData(pcBackgroundColor=" + this.pcBackgroundColor + ", vendorListUIProperty=" + this.vendorListUIProperty + ", filterOnColor=" + this.filterOnColor + ", filterOffColor=" + this.filterOffColor + ", dividerColor=" + this.dividerColor + ", toggleTrackColor=" + this.toggleTrackColor + ", toggleThumbOnColor=" + this.toggleThumbOnColor + ", toggleThumbOffColor=" + this.toggleThumbOffColor + ", confirmMyChoiceProperty=" + this.confirmMyChoiceProperty + ", pcButtonTextColor=" + this.pcButtonTextColor + ", vlTitleTextProperty=" + this.vlTitleTextProperty + ", pcTextColor=" + this.pcTextColor + ", isGeneralVendorToggleEnabled=" + this.isGeneralVendorToggleEnabled + ", searchBarProperty=" + this.searchBarProperty + ", iabVendorsTitle=" + this.iabVendorsTitle + ", googleVendorsTitle=" + this.googleVendorsTitle + ", consentLabel=" + this.consentLabel + ", backButtonColor=" + this.backButtonColor + ", pcButtonColor=" + this.pcButtonColor + ", vlPageHeaderTitle=" + this.vlPageHeaderTitle + ", allowAllToggleTextProperty=" + this.allowAllToggleTextProperty + ", otPCUIProperty=" + this.otPCUIProperty + ", rightChevronColor=" + this.rightChevronColor + ')';
    }
}
