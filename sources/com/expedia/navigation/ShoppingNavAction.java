package com.expedia.navigation;

import com.expedia.bookings.utils.Constants;
import com.expedia.data.SnackbarModel;
import com.expedia.data.UniversalFilterParams;
import com.expedia.data.UniversalSearchParams;
import com.expedia.data.lodging.LodgingSearchParams;
import com.p063eg.shareduicomponents.common.preparecheckout.LodgingNavigateToCheckoutData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: ShoppingNavAction.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u000e\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u000e\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f¨\u0006 "}, m122960d2 = {"Lcom/expedia/navigation/ShoppingNavAction;", "", "<init>", "()V", "NavigateNoAction", "NavigateBack", "NavigateBackToLegacySRP", "NavigateToProductSearchResults", "NavigateToProductSearchFilters", "NavigateToProductDetails", "NavigateToLink", "NavigateToSignInSignUp", "NavigateToDeeplink", "NavigateToMerchWebView", "NavigateToWebViewWithStringTitle", "ShowSnackbar", "NavigateToCheckout", "NavigateToProductDetailsFromPDP", "Lcom/expedia/navigation/ShoppingNavAction$NavigateBack;", "Lcom/expedia/navigation/ShoppingNavAction$NavigateBackToLegacySRP;", "Lcom/expedia/navigation/ShoppingNavAction$NavigateNoAction;", "Lcom/expedia/navigation/ShoppingNavAction$NavigateToCheckout;", "Lcom/expedia/navigation/ShoppingNavAction$NavigateToDeeplink;", "Lcom/expedia/navigation/ShoppingNavAction$NavigateToLink;", "Lcom/expedia/navigation/ShoppingNavAction$NavigateToMerchWebView;", "Lcom/expedia/navigation/ShoppingNavAction$NavigateToProductDetails;", "Lcom/expedia/navigation/ShoppingNavAction$NavigateToProductDetailsFromPDP;", "Lcom/expedia/navigation/ShoppingNavAction$NavigateToProductSearchFilters;", "Lcom/expedia/navigation/ShoppingNavAction$NavigateToProductSearchResults;", "Lcom/expedia/navigation/ShoppingNavAction$NavigateToSignInSignUp;", "Lcom/expedia/navigation/ShoppingNavAction$NavigateToWebViewWithStringTitle;", "Lcom/expedia/navigation/ShoppingNavAction$ShowSnackbar;", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class ShoppingNavAction {
    public static final int $stable = 0;

    /* compiled from: ShoppingNavAction.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/navigation/ShoppingNavAction$NavigateBack;", "Lcom/expedia/navigation/ShoppingNavAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class NavigateBack extends ShoppingNavAction {
        public static final int $stable = 0;

        @NotNull
        public static final NavigateBack INSTANCE = new NavigateBack();

        private NavigateBack() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NavigateBack);
        }

        public int hashCode() {
            return 1463770216;
        }

        @NotNull
        public String toString() {
            return "NavigateBack";
        }
    }

    /* compiled from: ShoppingNavAction.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/navigation/ShoppingNavAction$NavigateBackToLegacySRP;", "Lcom/expedia/navigation/ShoppingNavAction;", "lodgingSearchParams", "Lcom/expedia/data/lodging/LodgingSearchParams;", "universalFilterParams", "Lcom/expedia/data/UniversalFilterParams;", "<init>", "(Lcom/expedia/data/lodging/LodgingSearchParams;Lcom/expedia/data/UniversalFilterParams;)V", "getLodgingSearchParams", "()Lcom/expedia/data/lodging/LodgingSearchParams;", "getUniversalFilterParams", "()Lcom/expedia/data/UniversalFilterParams;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class NavigateBackToLegacySRP extends ShoppingNavAction {
        public static final int $stable = 8;

        @NotNull
        private final LodgingSearchParams lodgingSearchParams;
        private final UniversalFilterParams universalFilterParams;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateBackToLegacySRP(@NotNull LodgingSearchParams lodgingSearchParams, UniversalFilterParams universalFilterParams) {
            super(null);
            Intrinsics.checkNotNullParameter(lodgingSearchParams, "lodgingSearchParams");
            this.lodgingSearchParams = lodgingSearchParams;
            this.universalFilterParams = universalFilterParams;
        }

        public static /* synthetic */ NavigateBackToLegacySRP copy$default(NavigateBackToLegacySRP navigateBackToLegacySRP, LodgingSearchParams lodgingSearchParams, UniversalFilterParams universalFilterParams, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                lodgingSearchParams = navigateBackToLegacySRP.lodgingSearchParams;
            }
            if ((i14 & 2) != 0) {
                universalFilterParams = navigateBackToLegacySRP.universalFilterParams;
            }
            return navigateBackToLegacySRP.copy(lodgingSearchParams, universalFilterParams);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final LodgingSearchParams getLodgingSearchParams() {
            return this.lodgingSearchParams;
        }

        /* renamed from: component2, reason: from getter */
        public final UniversalFilterParams getUniversalFilterParams() {
            return this.universalFilterParams;
        }

        @NotNull
        public final NavigateBackToLegacySRP copy(@NotNull LodgingSearchParams lodgingSearchParams, UniversalFilterParams universalFilterParams) {
            Intrinsics.checkNotNullParameter(lodgingSearchParams, "lodgingSearchParams");
            return new NavigateBackToLegacySRP(lodgingSearchParams, universalFilterParams);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigateBackToLegacySRP)) {
                return false;
            }
            NavigateBackToLegacySRP navigateBackToLegacySRP = (NavigateBackToLegacySRP) other;
            return Intrinsics.m123810e(this.lodgingSearchParams, navigateBackToLegacySRP.lodgingSearchParams) && Intrinsics.m123810e(this.universalFilterParams, navigateBackToLegacySRP.universalFilterParams);
        }

        @NotNull
        public final LodgingSearchParams getLodgingSearchParams() {
            return this.lodgingSearchParams;
        }

        public final UniversalFilterParams getUniversalFilterParams() {
            return this.universalFilterParams;
        }

        public int hashCode() {
            int iHashCode = this.lodgingSearchParams.hashCode() * 31;
            UniversalFilterParams universalFilterParams = this.universalFilterParams;
            return iHashCode + (universalFilterParams == null ? 0 : universalFilterParams.hashCode());
        }

        @NotNull
        public String toString() {
            return "NavigateBackToLegacySRP(lodgingSearchParams=" + this.lodgingSearchParams + ", universalFilterParams=" + this.universalFilterParams + ")";
        }
    }

    /* compiled from: ShoppingNavAction.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/navigation/ShoppingNavAction$NavigateNoAction;", "Lcom/expedia/navigation/ShoppingNavAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class NavigateNoAction extends ShoppingNavAction {
        public static final int $stable = 0;

        @NotNull
        public static final NavigateNoAction INSTANCE = new NavigateNoAction();

        private NavigateNoAction() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NavigateNoAction);
        }

        public int hashCode() {
            return 1053889112;
        }

        @NotNull
        public String toString() {
            return "NavigateNoAction";
        }
    }

    /* compiled from: ShoppingNavAction.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/navigation/ShoppingNavAction$NavigateToCheckout;", "Lcom/expedia/navigation/ShoppingNavAction;", "lodgingNavigateToCheckoutData", "Lcom/eg/shareduicomponents/common/preparecheckout/LodgingNavigateToCheckoutData;", "<init>", "(Lcom/eg/shareduicomponents/common/preparecheckout/LodgingNavigateToCheckoutData;)V", "getLodgingNavigateToCheckoutData", "()Lcom/eg/shareduicomponents/common/preparecheckout/LodgingNavigateToCheckoutData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class NavigateToCheckout extends ShoppingNavAction {
        public static final int $stable = LodgingNavigateToCheckoutData.f44842p;

        @NotNull
        private final LodgingNavigateToCheckoutData lodgingNavigateToCheckoutData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToCheckout(@NotNull LodgingNavigateToCheckoutData lodgingNavigateToCheckoutData) {
            super(null);
            Intrinsics.checkNotNullParameter(lodgingNavigateToCheckoutData, "lodgingNavigateToCheckoutData");
            this.lodgingNavigateToCheckoutData = lodgingNavigateToCheckoutData;
        }

        public static /* synthetic */ NavigateToCheckout copy$default(NavigateToCheckout navigateToCheckout, LodgingNavigateToCheckoutData lodgingNavigateToCheckoutData, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                lodgingNavigateToCheckoutData = navigateToCheckout.lodgingNavigateToCheckoutData;
            }
            return navigateToCheckout.copy(lodgingNavigateToCheckoutData);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final LodgingNavigateToCheckoutData getLodgingNavigateToCheckoutData() {
            return this.lodgingNavigateToCheckoutData;
        }

        @NotNull
        public final NavigateToCheckout copy(@NotNull LodgingNavigateToCheckoutData lodgingNavigateToCheckoutData) {
            Intrinsics.checkNotNullParameter(lodgingNavigateToCheckoutData, "lodgingNavigateToCheckoutData");
            return new NavigateToCheckout(lodgingNavigateToCheckoutData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavigateToCheckout) && Intrinsics.m123810e(this.lodgingNavigateToCheckoutData, ((NavigateToCheckout) other).lodgingNavigateToCheckoutData);
        }

        @NotNull
        public final LodgingNavigateToCheckoutData getLodgingNavigateToCheckoutData() {
            return this.lodgingNavigateToCheckoutData;
        }

        public int hashCode() {
            return this.lodgingNavigateToCheckoutData.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigateToCheckout(lodgingNavigateToCheckoutData=" + this.lodgingNavigateToCheckoutData + ")";
        }
    }

    /* compiled from: ShoppingNavAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u000e¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/navigation/ShoppingNavAction$NavigateToDeeplink;", "Lcom/expedia/navigation/ShoppingNavAction;", "url", "", "shouldPlayAnimation", "", Constants.OPEN_LAUNCH_SCREEN_ON_BACK, Constants.SAVE_PREVIOUS_HOTEL_PAGE, "isInternalDeepLink", "<init>", "(Ljava/lang/String;ZZZZ)V", "getUrl", "()Ljava/lang/String;", "getShouldPlayAnimation", "()Z", "getOpenLaunchScreenOnBack", "getSavePreviousHotelPage", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class NavigateToDeeplink extends ShoppingNavAction {
        public static final int $stable = 0;
        private final boolean isInternalDeepLink;
        private final boolean openLaunchScreenOnBack;
        private final boolean savePreviousHotelPage;
        private final boolean shouldPlayAnimation;

        @NotNull
        private final String url;

        public /* synthetic */ NavigateToDeeplink(String str, boolean z14, boolean z15, boolean z16, boolean z17, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? false : z15, (i14 & 8) != 0 ? false : z16, (i14 & 16) != 0 ? false : z17);
        }

        public static /* synthetic */ NavigateToDeeplink copy$default(NavigateToDeeplink navigateToDeeplink, String str, boolean z14, boolean z15, boolean z16, boolean z17, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = navigateToDeeplink.url;
            }
            if ((i14 & 2) != 0) {
                z14 = navigateToDeeplink.shouldPlayAnimation;
            }
            if ((i14 & 4) != 0) {
                z15 = navigateToDeeplink.openLaunchScreenOnBack;
            }
            if ((i14 & 8) != 0) {
                z16 = navigateToDeeplink.savePreviousHotelPage;
            }
            if ((i14 & 16) != 0) {
                z17 = navigateToDeeplink.isInternalDeepLink;
            }
            boolean z18 = z17;
            boolean z19 = z15;
            return navigateToDeeplink.copy(str, z14, z19, z16, z18);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getShouldPlayAnimation() {
            return this.shouldPlayAnimation;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getOpenLaunchScreenOnBack() {
            return this.openLaunchScreenOnBack;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getSavePreviousHotelPage() {
            return this.savePreviousHotelPage;
        }

        /* renamed from: component5, reason: from getter */
        public final boolean getIsInternalDeepLink() {
            return this.isInternalDeepLink;
        }

        @NotNull
        public final NavigateToDeeplink copy(@NotNull String url, boolean shouldPlayAnimation, boolean openLaunchScreenOnBack, boolean savePreviousHotelPage, boolean isInternalDeepLink) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new NavigateToDeeplink(url, shouldPlayAnimation, openLaunchScreenOnBack, savePreviousHotelPage, isInternalDeepLink);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigateToDeeplink)) {
                return false;
            }
            NavigateToDeeplink navigateToDeeplink = (NavigateToDeeplink) other;
            return Intrinsics.m123810e(this.url, navigateToDeeplink.url) && this.shouldPlayAnimation == navigateToDeeplink.shouldPlayAnimation && this.openLaunchScreenOnBack == navigateToDeeplink.openLaunchScreenOnBack && this.savePreviousHotelPage == navigateToDeeplink.savePreviousHotelPage && this.isInternalDeepLink == navigateToDeeplink.isInternalDeepLink;
        }

        public final boolean getOpenLaunchScreenOnBack() {
            return this.openLaunchScreenOnBack;
        }

        public final boolean getSavePreviousHotelPage() {
            return this.savePreviousHotelPage;
        }

        public final boolean getShouldPlayAnimation() {
            return this.shouldPlayAnimation;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return (((((((this.url.hashCode() * 31) + Boolean.hashCode(this.shouldPlayAnimation)) * 31) + Boolean.hashCode(this.openLaunchScreenOnBack)) * 31) + Boolean.hashCode(this.savePreviousHotelPage)) * 31) + Boolean.hashCode(this.isInternalDeepLink);
        }

        public final boolean isInternalDeepLink() {
            return this.isInternalDeepLink;
        }

        @NotNull
        public String toString() {
            return "NavigateToDeeplink(url=" + this.url + ", shouldPlayAnimation=" + this.shouldPlayAnimation + ", openLaunchScreenOnBack=" + this.openLaunchScreenOnBack + ", savePreviousHotelPage=" + this.savePreviousHotelPage + ", isInternalDeepLink=" + this.isInternalDeepLink + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToDeeplink(@NotNull String url, boolean z14, boolean z15, boolean z16, boolean z17) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.shouldPlayAnimation = z14;
            this.openLaunchScreenOnBack = z15;
            this.savePreviousHotelPage = z16;
            this.isInternalDeepLink = z17;
        }
    }

    /* compiled from: ShoppingNavAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/navigation/ShoppingNavAction$NavigateToLink;", "Lcom/expedia/navigation/ShoppingNavAction;", "url", "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class NavigateToLink extends ShoppingNavAction {
        public static final int $stable = 0;

        @NotNull
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToLink(@NotNull String url) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        public static /* synthetic */ NavigateToLink copy$default(NavigateToLink navigateToLink, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = navigateToLink.url;
            }
            return navigateToLink.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        public final NavigateToLink copy(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new NavigateToLink(url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavigateToLink) && Intrinsics.m123810e(this.url, ((NavigateToLink) other).url);
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigateToLink(url=" + this.url + ")";
        }
    }

    /* compiled from: ShoppingNavAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/navigation/ShoppingNavAction$NavigateToMerchWebView;", "Lcom/expedia/navigation/ShoppingNavAction;", "title", "", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getUrl", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class NavigateToMerchWebView extends ShoppingNavAction {
        public static final int $stable = 0;

        @NotNull
        private final String title;

        @NotNull
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToMerchWebView(@NotNull String title, @NotNull String url) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(url, "url");
            this.title = title;
            this.url = url;
        }

        public static /* synthetic */ NavigateToMerchWebView copy$default(NavigateToMerchWebView navigateToMerchWebView, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = navigateToMerchWebView.title;
            }
            if ((i14 & 2) != 0) {
                str2 = navigateToMerchWebView.url;
            }
            return navigateToMerchWebView.copy(str, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        public final NavigateToMerchWebView copy(@NotNull String title, @NotNull String url) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(url, "url");
            return new NavigateToMerchWebView(title, url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigateToMerchWebView)) {
                return false;
            }
            NavigateToMerchWebView navigateToMerchWebView = (NavigateToMerchWebView) other;
            return Intrinsics.m123810e(this.title, navigateToMerchWebView.title) && Intrinsics.m123810e(this.url, navigateToMerchWebView.url);
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return (this.title.hashCode() * 31) + this.url.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigateToMerchWebView(title=" + this.title + ", url=" + this.url + ")";
        }
    }

    /* compiled from: ShoppingNavAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/navigation/ShoppingNavAction$NavigateToProductDetails;", "Lcom/expedia/navigation/ShoppingNavAction;", "tnlIsNativePDP", "", "url", "", "imageUrl", "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "getTnlIsNativePDP", "()Z", "getUrl", "()Ljava/lang/String;", "getImageUrl", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class NavigateToProductDetails extends ShoppingNavAction {
        public static final int $stable = 0;
        private final String imageUrl;
        private final boolean tnlIsNativePDP;

        @NotNull
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToProductDetails(boolean z14, @NotNull String url, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.tnlIsNativePDP = z14;
            this.url = url;
            this.imageUrl = str;
        }

        public static /* synthetic */ NavigateToProductDetails copy$default(NavigateToProductDetails navigateToProductDetails, boolean z14, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = navigateToProductDetails.tnlIsNativePDP;
            }
            if ((i14 & 2) != 0) {
                str = navigateToProductDetails.url;
            }
            if ((i14 & 4) != 0) {
                str2 = navigateToProductDetails.imageUrl;
            }
            return navigateToProductDetails.copy(z14, str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getTnlIsNativePDP() {
            return this.tnlIsNativePDP;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* renamed from: component3, reason: from getter */
        public final String getImageUrl() {
            return this.imageUrl;
        }

        @NotNull
        public final NavigateToProductDetails copy(boolean tnlIsNativePDP, @NotNull String url, String imageUrl) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new NavigateToProductDetails(tnlIsNativePDP, url, imageUrl);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigateToProductDetails)) {
                return false;
            }
            NavigateToProductDetails navigateToProductDetails = (NavigateToProductDetails) other;
            return this.tnlIsNativePDP == navigateToProductDetails.tnlIsNativePDP && Intrinsics.m123810e(this.url, navigateToProductDetails.url) && Intrinsics.m123810e(this.imageUrl, navigateToProductDetails.imageUrl);
        }

        public final String getImageUrl() {
            return this.imageUrl;
        }

        public final boolean getTnlIsNativePDP() {
            return this.tnlIsNativePDP;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            int iHashCode = ((Boolean.hashCode(this.tnlIsNativePDP) * 31) + this.url.hashCode()) * 31;
            String str = this.imageUrl;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "NavigateToProductDetails(tnlIsNativePDP=" + this.tnlIsNativePDP + ", url=" + this.url + ", imageUrl=" + this.imageUrl + ")";
        }
    }

    /* compiled from: ShoppingNavAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/navigation/ShoppingNavAction$NavigateToProductDetailsFromPDP;", "Lcom/expedia/navigation/ShoppingNavAction;", "url", "", "imageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getImageUrl", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class NavigateToProductDetailsFromPDP extends ShoppingNavAction {
        public static final int $stable = 0;
        private final String imageUrl;

        @NotNull
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToProductDetailsFromPDP(@NotNull String url, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.imageUrl = str;
        }

        public static /* synthetic */ NavigateToProductDetailsFromPDP copy$default(NavigateToProductDetailsFromPDP navigateToProductDetailsFromPDP, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = navigateToProductDetailsFromPDP.url;
            }
            if ((i14 & 2) != 0) {
                str2 = navigateToProductDetailsFromPDP.imageUrl;
            }
            return navigateToProductDetailsFromPDP.copy(str, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* renamed from: component2, reason: from getter */
        public final String getImageUrl() {
            return this.imageUrl;
        }

        @NotNull
        public final NavigateToProductDetailsFromPDP copy(@NotNull String url, String imageUrl) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new NavigateToProductDetailsFromPDP(url, imageUrl);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigateToProductDetailsFromPDP)) {
                return false;
            }
            NavigateToProductDetailsFromPDP navigateToProductDetailsFromPDP = (NavigateToProductDetailsFromPDP) other;
            return Intrinsics.m123810e(this.url, navigateToProductDetailsFromPDP.url) && Intrinsics.m123810e(this.imageUrl, navigateToProductDetailsFromPDP.imageUrl);
        }

        public final String getImageUrl() {
            return this.imageUrl;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            int iHashCode = this.url.hashCode() * 31;
            String str = this.imageUrl;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "NavigateToProductDetailsFromPDP(url=" + this.url + ", imageUrl=" + this.imageUrl + ")";
        }
    }

    /* compiled from: ShoppingNavAction.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/navigation/ShoppingNavAction$NavigateToProductSearchFilters;", "Lcom/expedia/navigation/ShoppingNavAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class NavigateToProductSearchFilters extends ShoppingNavAction {
        public static final int $stable = 0;

        @NotNull
        public static final NavigateToProductSearchFilters INSTANCE = new NavigateToProductSearchFilters();

        private NavigateToProductSearchFilters() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NavigateToProductSearchFilters);
        }

        public int hashCode() {
            return 990501088;
        }

        @NotNull
        public String toString() {
            return "NavigateToProductSearchFilters";
        }
    }

    /* compiled from: ShoppingNavAction.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/navigation/ShoppingNavAction$NavigateToProductSearchResults;", "Lcom/expedia/navigation/ShoppingNavAction;", "universalSearchParams", "Lcom/expedia/data/UniversalSearchParams;", "<init>", "(Lcom/expedia/data/UniversalSearchParams;)V", "getUniversalSearchParams", "()Lcom/expedia/data/UniversalSearchParams;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class NavigateToProductSearchResults extends ShoppingNavAction {
        public static final int $stable = 8;

        @NotNull
        private final UniversalSearchParams universalSearchParams;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToProductSearchResults(@NotNull UniversalSearchParams universalSearchParams) {
            super(null);
            Intrinsics.checkNotNullParameter(universalSearchParams, "universalSearchParams");
            this.universalSearchParams = universalSearchParams;
        }

        public static /* synthetic */ NavigateToProductSearchResults copy$default(NavigateToProductSearchResults navigateToProductSearchResults, UniversalSearchParams universalSearchParams, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                universalSearchParams = navigateToProductSearchResults.universalSearchParams;
            }
            return navigateToProductSearchResults.copy(universalSearchParams);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final UniversalSearchParams getUniversalSearchParams() {
            return this.universalSearchParams;
        }

        @NotNull
        public final NavigateToProductSearchResults copy(@NotNull UniversalSearchParams universalSearchParams) {
            Intrinsics.checkNotNullParameter(universalSearchParams, "universalSearchParams");
            return new NavigateToProductSearchResults(universalSearchParams);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavigateToProductSearchResults) && Intrinsics.m123810e(this.universalSearchParams, ((NavigateToProductSearchResults) other).universalSearchParams);
        }

        @NotNull
        public final UniversalSearchParams getUniversalSearchParams() {
            return this.universalSearchParams;
        }

        public int hashCode() {
            return this.universalSearchParams.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigateToProductSearchResults(universalSearchParams=" + this.universalSearchParams + ")";
        }
    }

    /* compiled from: ShoppingNavAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/navigation/ShoppingNavAction$NavigateToSignInSignUp;", "Lcom/expedia/navigation/ShoppingNavAction;", "uri", "", "<init>", "(Ljava/lang/String;)V", "getUri", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class NavigateToSignInSignUp extends ShoppingNavAction {
        public static final int $stable = 0;

        @NotNull
        private final String uri;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToSignInSignUp(@NotNull String uri) {
            super(null);
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.uri = uri;
        }

        public static /* synthetic */ NavigateToSignInSignUp copy$default(NavigateToSignInSignUp navigateToSignInSignUp, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = navigateToSignInSignUp.uri;
            }
            return navigateToSignInSignUp.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getUri() {
            return this.uri;
        }

        @NotNull
        public final NavigateToSignInSignUp copy(@NotNull String uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            return new NavigateToSignInSignUp(uri);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavigateToSignInSignUp) && Intrinsics.m123810e(this.uri, ((NavigateToSignInSignUp) other).uri);
        }

        @NotNull
        public final String getUri() {
            return this.uri;
        }

        public int hashCode() {
            return this.uri.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigateToSignInSignUp(uri=" + this.uri + ")";
        }
    }

    /* compiled from: ShoppingNavAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/navigation/ShoppingNavAction$NavigateToWebViewWithStringTitle;", "Lcom/expedia/navigation/ShoppingNavAction;", "title", "", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getUrl", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class NavigateToWebViewWithStringTitle extends ShoppingNavAction {
        public static final int $stable = 0;

        @NotNull
        private final String title;

        @NotNull
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToWebViewWithStringTitle(@NotNull String title, @NotNull String url) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(url, "url");
            this.title = title;
            this.url = url;
        }

        public static /* synthetic */ NavigateToWebViewWithStringTitle copy$default(NavigateToWebViewWithStringTitle navigateToWebViewWithStringTitle, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = navigateToWebViewWithStringTitle.title;
            }
            if ((i14 & 2) != 0) {
                str2 = navigateToWebViewWithStringTitle.url;
            }
            return navigateToWebViewWithStringTitle.copy(str, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        public final NavigateToWebViewWithStringTitle copy(@NotNull String title, @NotNull String url) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(url, "url");
            return new NavigateToWebViewWithStringTitle(title, url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigateToWebViewWithStringTitle)) {
                return false;
            }
            NavigateToWebViewWithStringTitle navigateToWebViewWithStringTitle = (NavigateToWebViewWithStringTitle) other;
            return Intrinsics.m123810e(this.title, navigateToWebViewWithStringTitle.title) && Intrinsics.m123810e(this.url, navigateToWebViewWithStringTitle.url);
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return (this.title.hashCode() * 31) + this.url.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigateToWebViewWithStringTitle(title=" + this.title + ", url=" + this.url + ")";
        }
    }

    /* compiled from: ShoppingNavAction.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u000b¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/navigation/ShoppingNavAction$ShowSnackbar;", "Lcom/expedia/navigation/ShoppingNavAction;", "Lcom/expedia/data/SnackbarModel;", "snackbarModel", "Ll2/h;", "bottomMargin", "<init>", "(Lcom/expedia/data/SnackbarModel;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()Lcom/expedia/data/SnackbarModel;", "component2-D9Ej5fM", "()F", "component2", "copy-3ABfNKs", "(Lcom/expedia/data/SnackbarModel;F)Lcom/expedia/navigation/ShoppingNavAction$ShowSnackbar;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/data/SnackbarModel;", "getSnackbarModel", "F", "getBottomMargin-D9Ej5fM", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final /* data */ class ShowSnackbar extends ShoppingNavAction {
        public static final int $stable = 0;
        private final float bottomMargin;

        @NotNull
        private final SnackbarModel snackbarModel;

        public /* synthetic */ ShowSnackbar(SnackbarModel snackbarModel, float f14, DefaultConstructorMarker defaultConstructorMarker) {
            this(snackbarModel, f14);
        }

        /* renamed from: copy-3ABfNKs$default, reason: not valid java name */
        public static /* synthetic */ ShowSnackbar m280017copy3ABfNKs$default(ShowSnackbar showSnackbar, SnackbarModel snackbarModel, float f14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                snackbarModel = showSnackbar.snackbarModel;
            }
            if ((i14 & 2) != 0) {
                f14 = showSnackbar.bottomMargin;
            }
            return showSnackbar.m280019copy3ABfNKs(snackbarModel, f14);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final SnackbarModel getSnackbarModel() {
            return this.snackbarModel;
        }

        /* renamed from: component2-D9Ej5fM, reason: not valid java name and from getter */
        public final float getBottomMargin() {
            return this.bottomMargin;
        }

        @NotNull
        /* renamed from: copy-3ABfNKs, reason: not valid java name */
        public final ShowSnackbar m280019copy3ABfNKs(@NotNull SnackbarModel snackbarModel, float bottomMargin) {
            Intrinsics.checkNotNullParameter(snackbarModel, "snackbarModel");
            return new ShowSnackbar(snackbarModel, bottomMargin, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowSnackbar)) {
                return false;
            }
            ShowSnackbar showSnackbar = (ShowSnackbar) other;
            return Intrinsics.m123810e(this.snackbarModel, showSnackbar.snackbarModel) && C42759h.m134764r(this.bottomMargin, showSnackbar.bottomMargin);
        }

        /* renamed from: getBottomMargin-D9Ej5fM, reason: not valid java name */
        public final float m280020getBottomMarginD9Ej5fM() {
            return this.bottomMargin;
        }

        @NotNull
        public final SnackbarModel getSnackbarModel() {
            return this.snackbarModel;
        }

        public int hashCode() {
            return (this.snackbarModel.hashCode() * 31) + C42759h.m134765t(this.bottomMargin);
        }

        @NotNull
        public String toString() {
            return "ShowSnackbar(snackbarModel=" + this.snackbarModel + ", bottomMargin=" + C42759h.m134766u(this.bottomMargin) + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private ShowSnackbar(SnackbarModel snackbarModel, float f14) {
            super(null);
            Intrinsics.checkNotNullParameter(snackbarModel, "snackbarModel");
            this.snackbarModel = snackbarModel;
            this.bottomMargin = f14;
        }

        public /* synthetic */ ShowSnackbar(SnackbarModel snackbarModel, float f14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(snackbarModel, (i14 & 2) != 0 ? C42759h.m134762p(0) : f14, null);
        }
    }

    public /* synthetic */ ShoppingNavAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ShoppingNavAction() {
    }
}
