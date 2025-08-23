package hq2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import defpackage.C28661g0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.PropertySearchCriteriaInput;
import md0.zl2;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingInputFormParams.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b,\b\u0087\b\u0018\u00002\u00020\u0001B»\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJÄ\u0001\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001aHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010%\u001a\u00020\u00022\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b+\u0010)R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b-\u0010)R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b0\u00102\u001a\u0004\b3\u00104R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b,\u00107R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b8\u0010'\u001a\u0004\b9\u0010)R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b3\u0010'\u001a\u0004\b:\u0010)R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010'\u001a\u0004\b;\u0010)R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b<\u0010'\u001a\u0004\b=\u0010)R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b:\u0010'\u001a\u0004\b>\u0010)R\u0017\u0010\u0014\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b=\u0010?\u001a\u0004\b<\u0010!R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b9\u0010'\u001a\u0004\b@\u0010)R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b>\u0010A\u001a\u0004\b.\u0010#R\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b+\u0010B\u001a\u0004\b8\u0010CR\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b-\u0010D\u001a\u0004\b5\u0010E¨\u0006F"}, m122960d2 = {"Lhq2/f;", "", "", "supportDataChangeCallback", "isLodgingSearchFormCalledFromHome", "isPopularDestinationsOn", "Lhq2/s;", "lodgingSupportFallbackConfig", "Lmd0/w23;", "propertySearchCriteriaInput", "", "", "features", "Lg0;", "productSelectorData", "isFlexibilityDateEnabled", "useCustomInputTextFeatures", "isTypeaheadAutoOpen", "usePlayback", "isFullScreen", "toolbarTitle", "isRecentSearchesWithNights", "", "formId", "Lmd0/zl2;", "pageLocation", "Lhq2/m;", "paddings", "<init>", "(ZZZLhq2/s;Lmd0/w23;Ljava/util/List;Lg0;ZZZZZLjava/lang/String;ZILmd0/zl2;Lhq2/m;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZZZLhq2/s;Lmd0/w23;Ljava/util/List;Lg0;ZZZZZLjava/lang/String;ZILmd0/zl2;Lhq2/m;)Lhq2/f;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "i", "()Z", "b", "o", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "p", "d", "Lhq2/s;", "e", "()Lhq2/s;", "Lmd0/w23;", "h", "()Lmd0/w23;", PhoneLaunchActivity.TAG, "Ljava/util/List;", "()Ljava/util/List;", "g", "m", "k", "r", "j", "l", "n", "Ljava/lang/String;", "q", "I", "Lmd0/zl2;", "()Lmd0/zl2;", "Lhq2/m;", "()Lhq2/m;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hq2.f, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class LodgingInputFormParams {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean supportDataChangeCallback;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isLodgingSearchFormCalledFromHome;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isPopularDestinationsOn;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final LodgingSupportFallbackConfig lodgingSupportFallbackConfig;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final PropertySearchCriteriaInput propertySearchCriteriaInput;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> features;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean isFlexibilityDateEnabled;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean useCustomInputTextFeatures;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final boolean isTypeaheadAutoOpen;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final boolean usePlayback;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final boolean isFullScreen;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final String toolbarTitle;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final boolean isRecentSearchesWithNights;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final int formId;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final zl2 pageLocation;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @NotNull
    public final LodgingSearchFormPaddings paddings;

    public LodgingInputFormParams() {
        this(false, false, false, null, null, null, null, false, false, false, false, false, null, false, 0, null, null, 131071, null);
    }

    /* renamed from: b */
    public static /* synthetic */ LodgingInputFormParams m96962b(LodgingInputFormParams lodgingInputFormParams, boolean z14, boolean z15, boolean z16, LodgingSupportFallbackConfig lodgingSupportFallbackConfig, PropertySearchCriteriaInput propertySearchCriteriaInput, List list, C28661g0 c28661g0, boolean z17, boolean z18, boolean z19, boolean z24, boolean z25, String str, boolean z26, int i14, zl2 zl2Var, LodgingSearchFormPaddings lodgingSearchFormPaddings, int i15, Object obj) {
        C28661g0 c28661g02;
        LodgingSearchFormPaddings lodgingSearchFormPaddings2;
        zl2 zl2Var2;
        boolean z27;
        LodgingInputFormParams lodgingInputFormParams2;
        int i16;
        boolean z28;
        boolean z29;
        LodgingSupportFallbackConfig lodgingSupportFallbackConfig2;
        PropertySearchCriteriaInput propertySearchCriteriaInput2;
        List list2;
        C28661g0 c28661g03;
        boolean z34;
        boolean z35;
        boolean z36;
        boolean z37;
        boolean z38;
        String str2;
        boolean z39;
        boolean z44 = (i15 & 1) != 0 ? lodgingInputFormParams.supportDataChangeCallback : z14;
        boolean z45 = (i15 & 2) != 0 ? lodgingInputFormParams.isLodgingSearchFormCalledFromHome : z15;
        boolean z46 = (i15 & 4) != 0 ? lodgingInputFormParams.isPopularDestinationsOn : z16;
        LodgingSupportFallbackConfig lodgingSupportFallbackConfig3 = (i15 & 8) != 0 ? lodgingInputFormParams.lodgingSupportFallbackConfig : lodgingSupportFallbackConfig;
        PropertySearchCriteriaInput propertySearchCriteriaInput3 = (i15 & 16) != 0 ? lodgingInputFormParams.propertySearchCriteriaInput : propertySearchCriteriaInput;
        List list3 = (i15 & 32) != 0 ? lodgingInputFormParams.features : list;
        if ((i15 & 64) != 0) {
            lodgingInputFormParams.getClass();
            c28661g02 = null;
        } else {
            c28661g02 = c28661g0;
        }
        boolean z47 = (i15 & 128) != 0 ? lodgingInputFormParams.isFlexibilityDateEnabled : z17;
        boolean z48 = (i15 & 256) != 0 ? lodgingInputFormParams.useCustomInputTextFeatures : z18;
        boolean z49 = (i15 & 512) != 0 ? lodgingInputFormParams.isTypeaheadAutoOpen : z19;
        boolean z54 = (i15 & 1024) != 0 ? lodgingInputFormParams.usePlayback : z24;
        boolean z55 = (i15 & 2048) != 0 ? lodgingInputFormParams.isFullScreen : z25;
        String str3 = (i15 & 4096) != 0 ? lodgingInputFormParams.toolbarTitle : str;
        boolean z56 = (i15 & Segment.SIZE) != 0 ? lodgingInputFormParams.isRecentSearchesWithNights : z26;
        boolean z57 = z44;
        int i17 = (i15 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? lodgingInputFormParams.formId : i14;
        zl2 zl2Var3 = (i15 & 32768) != 0 ? lodgingInputFormParams.pageLocation : zl2Var;
        if ((i15 & 65536) != 0) {
            zl2Var2 = zl2Var3;
            lodgingSearchFormPaddings2 = lodgingInputFormParams.paddings;
            i16 = i17;
            z28 = z45;
            z29 = z46;
            lodgingSupportFallbackConfig2 = lodgingSupportFallbackConfig3;
            propertySearchCriteriaInput2 = propertySearchCriteriaInput3;
            list2 = list3;
            c28661g03 = c28661g02;
            z34 = z47;
            z35 = z48;
            z36 = z49;
            z37 = z54;
            z38 = z55;
            str2 = str3;
            z39 = z56;
            z27 = z57;
            lodgingInputFormParams2 = lodgingInputFormParams;
        } else {
            lodgingSearchFormPaddings2 = lodgingSearchFormPaddings;
            zl2Var2 = zl2Var3;
            z27 = z57;
            lodgingInputFormParams2 = lodgingInputFormParams;
            i16 = i17;
            z28 = z45;
            z29 = z46;
            lodgingSupportFallbackConfig2 = lodgingSupportFallbackConfig3;
            propertySearchCriteriaInput2 = propertySearchCriteriaInput3;
            list2 = list3;
            c28661g03 = c28661g02;
            z34 = z47;
            z35 = z48;
            z36 = z49;
            z37 = z54;
            z38 = z55;
            str2 = str3;
            z39 = z56;
        }
        return lodgingInputFormParams2.m96963a(z27, z28, z29, lodgingSupportFallbackConfig2, propertySearchCriteriaInput2, list2, c28661g03, z34, z35, z36, z37, z38, str2, z39, i16, zl2Var2, lodgingSearchFormPaddings2);
    }

    @NotNull
    /* renamed from: a */
    public final LodgingInputFormParams m96963a(boolean supportDataChangeCallback, boolean isLodgingSearchFormCalledFromHome, boolean isPopularDestinationsOn, @NotNull LodgingSupportFallbackConfig lodgingSupportFallbackConfig, PropertySearchCriteriaInput propertySearchCriteriaInput, @NotNull List<String> features, C28661g0 productSelectorData, boolean isFlexibilityDateEnabled, boolean useCustomInputTextFeatures, boolean isTypeaheadAutoOpen, boolean usePlayback, boolean isFullScreen, @NotNull String toolbarTitle, boolean isRecentSearchesWithNights, int formId, @NotNull zl2 pageLocation, @NotNull LodgingSearchFormPaddings paddings) {
        Intrinsics.checkNotNullParameter(lodgingSupportFallbackConfig, "lodgingSupportFallbackConfig");
        Intrinsics.checkNotNullParameter(features, "features");
        Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        Intrinsics.checkNotNullParameter(paddings, "paddings");
        return new LodgingInputFormParams(supportDataChangeCallback, isLodgingSearchFormCalledFromHome, isPopularDestinationsOn, lodgingSupportFallbackConfig, propertySearchCriteriaInput, features, productSelectorData, isFlexibilityDateEnabled, useCustomInputTextFeatures, isTypeaheadAutoOpen, usePlayback, isFullScreen, toolbarTitle, isRecentSearchesWithNights, formId, pageLocation, paddings);
    }

    @NotNull
    /* renamed from: c */
    public final List<String> m96964c() {
        return this.features;
    }

    /* renamed from: d, reason: from getter */
    public final int getFormId() {
        return this.formId;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final LodgingSupportFallbackConfig getLodgingSupportFallbackConfig() {
        return this.lodgingSupportFallbackConfig;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingInputFormParams)) {
            return false;
        }
        LodgingInputFormParams lodgingInputFormParams = (LodgingInputFormParams) other;
        return this.supportDataChangeCallback == lodgingInputFormParams.supportDataChangeCallback && this.isLodgingSearchFormCalledFromHome == lodgingInputFormParams.isLodgingSearchFormCalledFromHome && this.isPopularDestinationsOn == lodgingInputFormParams.isPopularDestinationsOn && Intrinsics.m123810e(this.lodgingSupportFallbackConfig, lodgingInputFormParams.lodgingSupportFallbackConfig) && Intrinsics.m123810e(this.propertySearchCriteriaInput, lodgingInputFormParams.propertySearchCriteriaInput) && Intrinsics.m123810e(this.features, lodgingInputFormParams.features) && Intrinsics.m123810e(null, null) && this.isFlexibilityDateEnabled == lodgingInputFormParams.isFlexibilityDateEnabled && this.useCustomInputTextFeatures == lodgingInputFormParams.useCustomInputTextFeatures && this.isTypeaheadAutoOpen == lodgingInputFormParams.isTypeaheadAutoOpen && this.usePlayback == lodgingInputFormParams.usePlayback && this.isFullScreen == lodgingInputFormParams.isFullScreen && Intrinsics.m123810e(this.toolbarTitle, lodgingInputFormParams.toolbarTitle) && this.isRecentSearchesWithNights == lodgingInputFormParams.isRecentSearchesWithNights && this.formId == lodgingInputFormParams.formId && this.pageLocation == lodgingInputFormParams.pageLocation && Intrinsics.m123810e(this.paddings, lodgingInputFormParams.paddings);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final LodgingSearchFormPaddings getPaddings() {
        return this.paddings;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final zl2 getPageLocation() {
        return this.pageLocation;
    }

    /* renamed from: h, reason: from getter */
    public final PropertySearchCriteriaInput getPropertySearchCriteriaInput() {
        return this.propertySearchCriteriaInput;
    }

    public int hashCode() {
        int iHashCode = ((((((Boolean.hashCode(this.supportDataChangeCallback) * 31) + Boolean.hashCode(this.isLodgingSearchFormCalledFromHome)) * 31) + Boolean.hashCode(this.isPopularDestinationsOn)) * 31) + this.lodgingSupportFallbackConfig.hashCode()) * 31;
        PropertySearchCriteriaInput propertySearchCriteriaInput = this.propertySearchCriteriaInput;
        return ((((((((((((((((((((((iHashCode + (propertySearchCriteriaInput == null ? 0 : propertySearchCriteriaInput.hashCode())) * 31) + this.features.hashCode()) * 961) + Boolean.hashCode(this.isFlexibilityDateEnabled)) * 31) + Boolean.hashCode(this.useCustomInputTextFeatures)) * 31) + Boolean.hashCode(this.isTypeaheadAutoOpen)) * 31) + Boolean.hashCode(this.usePlayback)) * 31) + Boolean.hashCode(this.isFullScreen)) * 31) + this.toolbarTitle.hashCode()) * 31) + Boolean.hashCode(this.isRecentSearchesWithNights)) * 31) + Integer.hashCode(this.formId)) * 31) + this.pageLocation.hashCode()) * 31) + this.paddings.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final boolean getSupportDataChangeCallback() {
        return this.supportDataChangeCallback;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String getToolbarTitle() {
        return this.toolbarTitle;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getUseCustomInputTextFeatures() {
        return this.useCustomInputTextFeatures;
    }

    /* renamed from: l, reason: from getter */
    public final boolean getUsePlayback() {
        return this.usePlayback;
    }

    /* renamed from: m, reason: from getter */
    public final boolean getIsFlexibilityDateEnabled() {
        return this.isFlexibilityDateEnabled;
    }

    /* renamed from: n, reason: from getter */
    public final boolean getIsFullScreen() {
        return this.isFullScreen;
    }

    /* renamed from: o, reason: from getter */
    public final boolean getIsLodgingSearchFormCalledFromHome() {
        return this.isLodgingSearchFormCalledFromHome;
    }

    /* renamed from: p, reason: from getter */
    public final boolean getIsPopularDestinationsOn() {
        return this.isPopularDestinationsOn;
    }

    /* renamed from: q, reason: from getter */
    public final boolean getIsRecentSearchesWithNights() {
        return this.isRecentSearchesWithNights;
    }

    /* renamed from: r, reason: from getter */
    public final boolean getIsTypeaheadAutoOpen() {
        return this.isTypeaheadAutoOpen;
    }

    @NotNull
    public String toString() {
        return "LodgingInputFormParams(supportDataChangeCallback=" + this.supportDataChangeCallback + ", isLodgingSearchFormCalledFromHome=" + this.isLodgingSearchFormCalledFromHome + ", isPopularDestinationsOn=" + this.isPopularDestinationsOn + ", lodgingSupportFallbackConfig=" + this.lodgingSupportFallbackConfig + ", propertySearchCriteriaInput=" + this.propertySearchCriteriaInput + ", features=" + this.features + ", productSelectorData=" + ((Object) null) + ", isFlexibilityDateEnabled=" + this.isFlexibilityDateEnabled + ", useCustomInputTextFeatures=" + this.useCustomInputTextFeatures + ", isTypeaheadAutoOpen=" + this.isTypeaheadAutoOpen + ", usePlayback=" + this.usePlayback + ", isFullScreen=" + this.isFullScreen + ", toolbarTitle=" + this.toolbarTitle + ", isRecentSearchesWithNights=" + this.isRecentSearchesWithNights + ", formId=" + this.formId + ", pageLocation=" + this.pageLocation + ", paddings=" + this.paddings + ")";
    }

    public LodgingInputFormParams(boolean z14, boolean z15, boolean z16, @NotNull LodgingSupportFallbackConfig lodgingSupportFallbackConfig, PropertySearchCriteriaInput propertySearchCriteriaInput, @NotNull List<String> features, C28661g0 c28661g0, boolean z17, boolean z18, boolean z19, boolean z24, boolean z25, @NotNull String toolbarTitle, boolean z26, int i14, @NotNull zl2 pageLocation, @NotNull LodgingSearchFormPaddings paddings) {
        Intrinsics.checkNotNullParameter(lodgingSupportFallbackConfig, "lodgingSupportFallbackConfig");
        Intrinsics.checkNotNullParameter(features, "features");
        Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        Intrinsics.checkNotNullParameter(paddings, "paddings");
        this.supportDataChangeCallback = z14;
        this.isLodgingSearchFormCalledFromHome = z15;
        this.isPopularDestinationsOn = z16;
        this.lodgingSupportFallbackConfig = lodgingSupportFallbackConfig;
        this.propertySearchCriteriaInput = propertySearchCriteriaInput;
        this.features = features;
        this.isFlexibilityDateEnabled = z17;
        this.useCustomInputTextFeatures = z18;
        this.isTypeaheadAutoOpen = z19;
        this.usePlayback = z24;
        this.isFullScreen = z25;
        this.toolbarTitle = toolbarTitle;
        this.isRecentSearchesWithNights = z26;
        this.formId = i14;
        this.pageLocation = pageLocation;
        this.paddings = paddings;
    }

    public /* synthetic */ LodgingInputFormParams(boolean z14, boolean z15, boolean z16, LodgingSupportFallbackConfig lodgingSupportFallbackConfig, PropertySearchCriteriaInput propertySearchCriteriaInput, List list, C28661g0 c28661g0, boolean z17, boolean z18, boolean z19, boolean z24, boolean z25, String str, boolean z26, int i14, zl2 zl2Var, LodgingSearchFormPaddings lodgingSearchFormPaddings, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        LodgingSearchFormPaddings lodgingSearchFormPaddings2;
        boolean z27;
        String str2;
        boolean z28 = (i15 & 1) != 0 ? false : z14;
        boolean z29 = (i15 & 2) != 0 ? false : z15;
        boolean z34 = (i15 & 4) != 0 ? false : z16;
        LodgingSupportFallbackConfig lodgingSupportFallbackConfig2 = (i15 & 8) != 0 ? new LodgingSupportFallbackConfig(false, false, false, 7, null) : lodgingSupportFallbackConfig;
        PropertySearchCriteriaInput propertySearchCriteriaInput2 = (i15 & 16) != 0 ? null : propertySearchCriteriaInput;
        List listM123527n = (i15 & 32) != 0 ? C41063f.m123527n() : list;
        C28661g0 c28661g02 = (i15 & 64) != 0 ? null : c28661g0;
        boolean z35 = (i15 & 128) != 0 ? false : z17;
        boolean z36 = (i15 & 256) != 0 ? true : z18;
        boolean z37 = (i15 & 512) != 0 ? false : z19;
        boolean z38 = (i15 & 1024) != 0 ? false : z24;
        boolean z39 = (i15 & 2048) != 0 ? true : z25;
        String str3 = (i15 & 4096) != 0 ? "" : str;
        boolean z44 = (i15 & Segment.SIZE) != 0 ? true : z26;
        int i16 = (i15 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? 0 : i14;
        zl2 zl2Var2 = (i15 & 32768) != 0 ? zl2.f207716l : zl2Var;
        if ((i15 & 65536) != 0) {
            str2 = str3;
            z27 = z28;
            lodgingSearchFormPaddings2 = new LodgingSearchFormPaddings(null, null, 3, null);
        } else {
            lodgingSearchFormPaddings2 = lodgingSearchFormPaddings;
            z27 = z28;
            str2 = str3;
        }
        this(z27, z29, z34, lodgingSupportFallbackConfig2, propertySearchCriteriaInput2, listM123527n, c28661g02, z35, z36, z37, z38, z39, str2, z44, i16, zl2Var2, lodgingSearchFormPaddings2);
    }
}
