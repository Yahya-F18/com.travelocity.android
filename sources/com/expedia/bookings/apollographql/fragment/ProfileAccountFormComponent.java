package com.expedia.bookings.apollographql.fragment;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileAccountFormComponent.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJV\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0011J\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b,\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b.\u0010\u0017R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010/\u001a\u0004\b0\u0010\u0019R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u00101\u001a\u0004\b2\u0010\u001b¨\u00063"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileAccountFormComponent;", "Lma/m0;", "", "__typename", "Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent;", "profileFormVerticalComponent", "Lcom/expedia/bookings/apollographql/fragment/ProfileFormBottomSheet;", "profileFormBottomSheet", "Lcom/expedia/bookings/apollographql/fragment/ProfilePushUI;", "profilePushUI", "Lcom/expedia/bookings/apollographql/fragment/ProfilePresentUI;", "profilePresentUI", "Lcom/expedia/bookings/apollographql/fragment/ProfilePopUIToRoot;", "profilePopUIToRoot", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent;Lcom/expedia/bookings/apollographql/fragment/ProfileFormBottomSheet;Lcom/expedia/bookings/apollographql/fragment/ProfilePushUI;Lcom/expedia/bookings/apollographql/fragment/ProfilePresentUI;Lcom/expedia/bookings/apollographql/fragment/ProfilePopUIToRoot;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent;", "component3", "()Lcom/expedia/bookings/apollographql/fragment/ProfileFormBottomSheet;", "component4", "()Lcom/expedia/bookings/apollographql/fragment/ProfilePushUI;", "component5", "()Lcom/expedia/bookings/apollographql/fragment/ProfilePresentUI;", "component6", "()Lcom/expedia/bookings/apollographql/fragment/ProfilePopUIToRoot;", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent;Lcom/expedia/bookings/apollographql/fragment/ProfileFormBottomSheet;Lcom/expedia/bookings/apollographql/fragment/ProfilePushUI;Lcom/expedia/bookings/apollographql/fragment/ProfilePresentUI;Lcom/expedia/bookings/apollographql/fragment/ProfilePopUIToRoot;)Lcom/expedia/bookings/apollographql/fragment/ProfileAccountFormComponent;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "get__typename", "Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent;", "getProfileFormVerticalComponent", "Lcom/expedia/bookings/apollographql/fragment/ProfileFormBottomSheet;", "getProfileFormBottomSheet", "Lcom/expedia/bookings/apollographql/fragment/ProfilePushUI;", "getProfilePushUI", "Lcom/expedia/bookings/apollographql/fragment/ProfilePresentUI;", "getProfilePresentUI", "Lcom/expedia/bookings/apollographql/fragment/ProfilePopUIToRoot;", "getProfilePopUIToRoot", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ProfileAccountFormComponent implements InterfaceC46486m0 {

    @NotNull
    private final String __typename;
    private final ProfileFormBottomSheet profileFormBottomSheet;
    private final ProfileFormVerticalComponent profileFormVerticalComponent;
    private final ProfilePopUIToRoot profilePopUIToRoot;
    private final ProfilePresentUI profilePresentUI;
    private final ProfilePushUI profilePushUI;

    public ProfileAccountFormComponent(@NotNull String __typename, ProfileFormVerticalComponent profileFormVerticalComponent, ProfileFormBottomSheet profileFormBottomSheet, ProfilePushUI profilePushUI, ProfilePresentUI profilePresentUI, ProfilePopUIToRoot profilePopUIToRoot) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.profileFormVerticalComponent = profileFormVerticalComponent;
        this.profileFormBottomSheet = profileFormBottomSheet;
        this.profilePushUI = profilePushUI;
        this.profilePresentUI = profilePresentUI;
        this.profilePopUIToRoot = profilePopUIToRoot;
    }

    public static /* synthetic */ ProfileAccountFormComponent copy$default(ProfileAccountFormComponent profileAccountFormComponent, String str, ProfileFormVerticalComponent profileFormVerticalComponent, ProfileFormBottomSheet profileFormBottomSheet, ProfilePushUI profilePushUI, ProfilePresentUI profilePresentUI, ProfilePopUIToRoot profilePopUIToRoot, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = profileAccountFormComponent.__typename;
        }
        if ((i14 & 2) != 0) {
            profileFormVerticalComponent = profileAccountFormComponent.profileFormVerticalComponent;
        }
        if ((i14 & 4) != 0) {
            profileFormBottomSheet = profileAccountFormComponent.profileFormBottomSheet;
        }
        if ((i14 & 8) != 0) {
            profilePushUI = profileAccountFormComponent.profilePushUI;
        }
        if ((i14 & 16) != 0) {
            profilePresentUI = profileAccountFormComponent.profilePresentUI;
        }
        if ((i14 & 32) != 0) {
            profilePopUIToRoot = profileAccountFormComponent.profilePopUIToRoot;
        }
        ProfilePresentUI profilePresentUI2 = profilePresentUI;
        ProfilePopUIToRoot profilePopUIToRoot2 = profilePopUIToRoot;
        return profileAccountFormComponent.copy(str, profileFormVerticalComponent, profileFormBottomSheet, profilePushUI, profilePresentUI2, profilePopUIToRoot2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    /* renamed from: component2, reason: from getter */
    public final ProfileFormVerticalComponent getProfileFormVerticalComponent() {
        return this.profileFormVerticalComponent;
    }

    /* renamed from: component3, reason: from getter */
    public final ProfileFormBottomSheet getProfileFormBottomSheet() {
        return this.profileFormBottomSheet;
    }

    /* renamed from: component4, reason: from getter */
    public final ProfilePushUI getProfilePushUI() {
        return this.profilePushUI;
    }

    /* renamed from: component5, reason: from getter */
    public final ProfilePresentUI getProfilePresentUI() {
        return this.profilePresentUI;
    }

    /* renamed from: component6, reason: from getter */
    public final ProfilePopUIToRoot getProfilePopUIToRoot() {
        return this.profilePopUIToRoot;
    }

    @NotNull
    public final ProfileAccountFormComponent copy(@NotNull String __typename, ProfileFormVerticalComponent profileFormVerticalComponent, ProfileFormBottomSheet profileFormBottomSheet, ProfilePushUI profilePushUI, ProfilePresentUI profilePresentUI, ProfilePopUIToRoot profilePopUIToRoot) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        return new ProfileAccountFormComponent(__typename, profileFormVerticalComponent, profileFormBottomSheet, profilePushUI, profilePresentUI, profilePopUIToRoot);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileAccountFormComponent)) {
            return false;
        }
        ProfileAccountFormComponent profileAccountFormComponent = (ProfileAccountFormComponent) other;
        return Intrinsics.m123810e(this.__typename, profileAccountFormComponent.__typename) && Intrinsics.m123810e(this.profileFormVerticalComponent, profileAccountFormComponent.profileFormVerticalComponent) && Intrinsics.m123810e(this.profileFormBottomSheet, profileAccountFormComponent.profileFormBottomSheet) && Intrinsics.m123810e(this.profilePushUI, profileAccountFormComponent.profilePushUI) && Intrinsics.m123810e(this.profilePresentUI, profileAccountFormComponent.profilePresentUI) && Intrinsics.m123810e(this.profilePopUIToRoot, profileAccountFormComponent.profilePopUIToRoot);
    }

    public final ProfileFormBottomSheet getProfileFormBottomSheet() {
        return this.profileFormBottomSheet;
    }

    public final ProfileFormVerticalComponent getProfileFormVerticalComponent() {
        return this.profileFormVerticalComponent;
    }

    public final ProfilePopUIToRoot getProfilePopUIToRoot() {
        return this.profilePopUIToRoot;
    }

    public final ProfilePresentUI getProfilePresentUI() {
        return this.profilePresentUI;
    }

    public final ProfilePushUI getProfilePushUI() {
        return this.profilePushUI;
    }

    @NotNull
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        ProfileFormVerticalComponent profileFormVerticalComponent = this.profileFormVerticalComponent;
        int iHashCode2 = (iHashCode + (profileFormVerticalComponent == null ? 0 : profileFormVerticalComponent.hashCode())) * 31;
        ProfileFormBottomSheet profileFormBottomSheet = this.profileFormBottomSheet;
        int iHashCode3 = (iHashCode2 + (profileFormBottomSheet == null ? 0 : profileFormBottomSheet.hashCode())) * 31;
        ProfilePushUI profilePushUI = this.profilePushUI;
        int iHashCode4 = (iHashCode3 + (profilePushUI == null ? 0 : profilePushUI.hashCode())) * 31;
        ProfilePresentUI profilePresentUI = this.profilePresentUI;
        int iHashCode5 = (iHashCode4 + (profilePresentUI == null ? 0 : profilePresentUI.hashCode())) * 31;
        ProfilePopUIToRoot profilePopUIToRoot = this.profilePopUIToRoot;
        return iHashCode5 + (profilePopUIToRoot != null ? profilePopUIToRoot.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProfileAccountFormComponent(__typename=" + this.__typename + ", profileFormVerticalComponent=" + this.profileFormVerticalComponent + ", profileFormBottomSheet=" + this.profileFormBottomSheet + ", profilePushUI=" + this.profilePushUI + ", profilePresentUI=" + this.profilePresentUI + ", profilePopUIToRoot=" + this.profilePopUIToRoot + ")";
    }
}
