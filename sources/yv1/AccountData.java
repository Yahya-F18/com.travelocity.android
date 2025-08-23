package yv1;

import com.appsflyer.AdRevenueScheme;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md.DashBoardAccountQuery;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesAccountDashboardNavigatorSuccessResponse;
import p699wb.CreditCardAccountPlacementQuery;
import qw1.ProfileCompletenessState;
import re.TravelerProfileSummaryResponse;
import tm.UniversalProfileDashboard;

/* compiled from: AccountData.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u001a\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\"\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b$\u0010,¨\u0006-"}, m122960d2 = {"Lyv1/d;", "", "Ltm/a5;", "dashboard", "Lwb/o$d;", AdRevenueScheme.PLACEMENT, "Lre/wd0;", "travelerProfile", "Lkc/i1;", "affiliatesAccountDashboard", "Lmd/a$i;", "publicProfile", "Lqw1/t;", "profileCompletenessState", "<init>", "(Ltm/a5;Lwb/o$d;Lre/wd0;Lkc/i1;Lmd/a$i;Lqw1/t;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltm/a5;", "b", "()Ltm/a5;", "Lwb/o$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwb/o$d;", "Lre/wd0;", "e", "()Lre/wd0;", "d", "Lkc/i1;", "()Lkc/i1;", "Lmd/a$i;", "getPublicProfile", "()Lmd/a$i;", PhoneLaunchActivity.TAG, "Lqw1/t;", "()Lqw1/t;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yv1.d, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class AccountData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final UniversalProfileDashboard dashboard;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final CreditCardAccountPlacementQuery.CreditCardAccountPlacement placement;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final TravelerProfileSummaryResponse travelerProfile;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final AffiliatesAccountDashboardNavigatorSuccessResponse affiliatesAccountDashboard;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final DashBoardAccountQuery.OnUniversalProfileDashboardComponent publicProfile;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ProfileCompletenessState profileCompletenessState;

    public AccountData(@NotNull UniversalProfileDashboard dashboard, CreditCardAccountPlacementQuery.CreditCardAccountPlacement creditCardAccountPlacement, TravelerProfileSummaryResponse travelerProfileSummaryResponse, AffiliatesAccountDashboardNavigatorSuccessResponse affiliatesAccountDashboardNavigatorSuccessResponse, DashBoardAccountQuery.OnUniversalProfileDashboardComponent onUniversalProfileDashboardComponent, ProfileCompletenessState profileCompletenessState) {
        Intrinsics.checkNotNullParameter(dashboard, "dashboard");
        this.dashboard = dashboard;
        this.placement = creditCardAccountPlacement;
        this.travelerProfile = travelerProfileSummaryResponse;
        this.affiliatesAccountDashboard = affiliatesAccountDashboardNavigatorSuccessResponse;
        this.publicProfile = onUniversalProfileDashboardComponent;
        this.profileCompletenessState = profileCompletenessState;
    }

    /* renamed from: a, reason: from getter */
    public final AffiliatesAccountDashboardNavigatorSuccessResponse getAffiliatesAccountDashboard() {
        return this.affiliatesAccountDashboard;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final UniversalProfileDashboard getDashboard() {
        return this.dashboard;
    }

    /* renamed from: c, reason: from getter */
    public final CreditCardAccountPlacementQuery.CreditCardAccountPlacement getPlacement() {
        return this.placement;
    }

    /* renamed from: d, reason: from getter */
    public final ProfileCompletenessState getProfileCompletenessState() {
        return this.profileCompletenessState;
    }

    /* renamed from: e, reason: from getter */
    public final TravelerProfileSummaryResponse getTravelerProfile() {
        return this.travelerProfile;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountData)) {
            return false;
        }
        AccountData accountData = (AccountData) other;
        return Intrinsics.m123810e(this.dashboard, accountData.dashboard) && Intrinsics.m123810e(this.placement, accountData.placement) && Intrinsics.m123810e(this.travelerProfile, accountData.travelerProfile) && Intrinsics.m123810e(this.affiliatesAccountDashboard, accountData.affiliatesAccountDashboard) && Intrinsics.m123810e(this.publicProfile, accountData.publicProfile) && Intrinsics.m123810e(this.profileCompletenessState, accountData.profileCompletenessState);
    }

    public int hashCode() {
        int iHashCode = this.dashboard.hashCode() * 31;
        CreditCardAccountPlacementQuery.CreditCardAccountPlacement creditCardAccountPlacement = this.placement;
        int iHashCode2 = (iHashCode + (creditCardAccountPlacement == null ? 0 : creditCardAccountPlacement.hashCode())) * 31;
        TravelerProfileSummaryResponse travelerProfileSummaryResponse = this.travelerProfile;
        int iHashCode3 = (iHashCode2 + (travelerProfileSummaryResponse == null ? 0 : travelerProfileSummaryResponse.hashCode())) * 31;
        AffiliatesAccountDashboardNavigatorSuccessResponse affiliatesAccountDashboardNavigatorSuccessResponse = this.affiliatesAccountDashboard;
        int iHashCode4 = (iHashCode3 + (affiliatesAccountDashboardNavigatorSuccessResponse == null ? 0 : affiliatesAccountDashboardNavigatorSuccessResponse.hashCode())) * 31;
        DashBoardAccountQuery.OnUniversalProfileDashboardComponent onUniversalProfileDashboardComponent = this.publicProfile;
        int iHashCode5 = (iHashCode4 + (onUniversalProfileDashboardComponent == null ? 0 : onUniversalProfileDashboardComponent.hashCode())) * 31;
        ProfileCompletenessState profileCompletenessState = this.profileCompletenessState;
        return iHashCode5 + (profileCompletenessState != null ? profileCompletenessState.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AccountData(dashboard=" + this.dashboard + ", placement=" + this.placement + ", travelerProfile=" + this.travelerProfile + ", affiliatesAccountDashboard=" + this.affiliatesAccountDashboard + ", publicProfile=" + this.publicProfile + ", profileCompletenessState=" + this.profileCompletenessState + ")";
    }
}
