package com.expedia.bookings.apollographql.fragment;

import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileFormBottomSheet.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001e\u001fB\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\f¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileFormBottomSheet;", "Lma/m0;", "", "Lcom/expedia/bookings/apollographql/fragment/ProfileFormBottomSheet$BottomSheetElement;", "bottomSheetElements", "Lcom/expedia/bookings/apollographql/fragment/ProfileFormBottomSheet$ImpressionAnalytics;", "impressionAnalytics", "<init>", "(Ljava/util/List;Lcom/expedia/bookings/apollographql/fragment/ProfileFormBottomSheet$ImpressionAnalytics;)V", "component1", "()Ljava/util/List;", "component2", "()Lcom/expedia/bookings/apollographql/fragment/ProfileFormBottomSheet$ImpressionAnalytics;", "copy", "(Ljava/util/List;Lcom/expedia/bookings/apollographql/fragment/ProfileFormBottomSheet$ImpressionAnalytics;)Lcom/expedia/bookings/apollographql/fragment/ProfileFormBottomSheet;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getBottomSheetElements", "Lcom/expedia/bookings/apollographql/fragment/ProfileFormBottomSheet$ImpressionAnalytics;", "getImpressionAnalytics", "BottomSheetElement", "ImpressionAnalytics", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ProfileFormBottomSheet implements InterfaceC46486m0 {

    @NotNull
    private final List<BottomSheetElement> bottomSheetElements;
    private final ImpressionAnalytics impressionAnalytics;

    /* compiled from: ProfileFormBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000fHÆ\u0003J[\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006."}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileFormBottomSheet$BottomSheetElement;", "", "__typename", "", "heading", "Lcom/expedia/bookings/apollographql/fragment/Heading;", "errorSummary", "Lcom/expedia/bookings/apollographql/fragment/ErrorSummary;", "basicSelect", "Lcom/expedia/bookings/apollographql/fragment/BasicSelect;", "textInputField", "Lcom/expedia/bookings/apollographql/fragment/TextInputField;", "primaryButton", "Lcom/expedia/bookings/apollographql/fragment/PrimaryButton;", "secondaryButton", "Lcom/expedia/bookings/apollographql/fragment/SecondaryButton;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/Heading;Lcom/expedia/bookings/apollographql/fragment/ErrorSummary;Lcom/expedia/bookings/apollographql/fragment/BasicSelect;Lcom/expedia/bookings/apollographql/fragment/TextInputField;Lcom/expedia/bookings/apollographql/fragment/PrimaryButton;Lcom/expedia/bookings/apollographql/fragment/SecondaryButton;)V", "get__typename", "()Ljava/lang/String;", "getHeading", "()Lcom/expedia/bookings/apollographql/fragment/Heading;", "getErrorSummary", "()Lcom/expedia/bookings/apollographql/fragment/ErrorSummary;", "getBasicSelect", "()Lcom/expedia/bookings/apollographql/fragment/BasicSelect;", "getTextInputField", "()Lcom/expedia/bookings/apollographql/fragment/TextInputField;", "getPrimaryButton", "()Lcom/expedia/bookings/apollographql/fragment/PrimaryButton;", "getSecondaryButton", "()Lcom/expedia/bookings/apollographql/fragment/SecondaryButton;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class BottomSheetElement {

        @NotNull
        private final String __typename;
        private final BasicSelect basicSelect;
        private final ErrorSummary errorSummary;
        private final Heading heading;
        private final PrimaryButton primaryButton;
        private final SecondaryButton secondaryButton;
        private final TextInputField textInputField;

        public BottomSheetElement(@NotNull String __typename, Heading heading, ErrorSummary errorSummary, BasicSelect basicSelect, TextInputField textInputField, PrimaryButton primaryButton, SecondaryButton secondaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.heading = heading;
            this.errorSummary = errorSummary;
            this.basicSelect = basicSelect;
            this.textInputField = textInputField;
            this.primaryButton = primaryButton;
            this.secondaryButton = secondaryButton;
        }

        public static /* synthetic */ BottomSheetElement copy$default(BottomSheetElement bottomSheetElement, String str, Heading heading, ErrorSummary errorSummary, BasicSelect basicSelect, TextInputField textInputField, PrimaryButton primaryButton, SecondaryButton secondaryButton, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = bottomSheetElement.__typename;
            }
            if ((i14 & 2) != 0) {
                heading = bottomSheetElement.heading;
            }
            if ((i14 & 4) != 0) {
                errorSummary = bottomSheetElement.errorSummary;
            }
            if ((i14 & 8) != 0) {
                basicSelect = bottomSheetElement.basicSelect;
            }
            if ((i14 & 16) != 0) {
                textInputField = bottomSheetElement.textInputField;
            }
            if ((i14 & 32) != 0) {
                primaryButton = bottomSheetElement.primaryButton;
            }
            if ((i14 & 64) != 0) {
                secondaryButton = bottomSheetElement.secondaryButton;
            }
            PrimaryButton primaryButton2 = primaryButton;
            SecondaryButton secondaryButton2 = secondaryButton;
            TextInputField textInputField2 = textInputField;
            ErrorSummary errorSummary2 = errorSummary;
            return bottomSheetElement.copy(str, heading, errorSummary2, basicSelect, textInputField2, primaryButton2, secondaryButton2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* renamed from: component2, reason: from getter */
        public final Heading getHeading() {
            return this.heading;
        }

        /* renamed from: component3, reason: from getter */
        public final ErrorSummary getErrorSummary() {
            return this.errorSummary;
        }

        /* renamed from: component4, reason: from getter */
        public final BasicSelect getBasicSelect() {
            return this.basicSelect;
        }

        /* renamed from: component5, reason: from getter */
        public final TextInputField getTextInputField() {
            return this.textInputField;
        }

        /* renamed from: component6, reason: from getter */
        public final PrimaryButton getPrimaryButton() {
            return this.primaryButton;
        }

        /* renamed from: component7, reason: from getter */
        public final SecondaryButton getSecondaryButton() {
            return this.secondaryButton;
        }

        @NotNull
        public final BottomSheetElement copy(@NotNull String __typename, Heading heading, ErrorSummary errorSummary, BasicSelect basicSelect, TextInputField textInputField, PrimaryButton primaryButton, SecondaryButton secondaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new BottomSheetElement(__typename, heading, errorSummary, basicSelect, textInputField, primaryButton, secondaryButton);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BottomSheetElement)) {
                return false;
            }
            BottomSheetElement bottomSheetElement = (BottomSheetElement) other;
            return Intrinsics.m123810e(this.__typename, bottomSheetElement.__typename) && Intrinsics.m123810e(this.heading, bottomSheetElement.heading) && Intrinsics.m123810e(this.errorSummary, bottomSheetElement.errorSummary) && Intrinsics.m123810e(this.basicSelect, bottomSheetElement.basicSelect) && Intrinsics.m123810e(this.textInputField, bottomSheetElement.textInputField) && Intrinsics.m123810e(this.primaryButton, bottomSheetElement.primaryButton) && Intrinsics.m123810e(this.secondaryButton, bottomSheetElement.secondaryButton);
        }

        public final BasicSelect getBasicSelect() {
            return this.basicSelect;
        }

        public final ErrorSummary getErrorSummary() {
            return this.errorSummary;
        }

        public final Heading getHeading() {
            return this.heading;
        }

        public final PrimaryButton getPrimaryButton() {
            return this.primaryButton;
        }

        public final SecondaryButton getSecondaryButton() {
            return this.secondaryButton;
        }

        public final TextInputField getTextInputField() {
            return this.textInputField;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            Heading heading = this.heading;
            int iHashCode2 = (iHashCode + (heading == null ? 0 : heading.hashCode())) * 31;
            ErrorSummary errorSummary = this.errorSummary;
            int iHashCode3 = (iHashCode2 + (errorSummary == null ? 0 : errorSummary.hashCode())) * 31;
            BasicSelect basicSelect = this.basicSelect;
            int iHashCode4 = (iHashCode3 + (basicSelect == null ? 0 : basicSelect.hashCode())) * 31;
            TextInputField textInputField = this.textInputField;
            int iHashCode5 = (iHashCode4 + (textInputField == null ? 0 : textInputField.hashCode())) * 31;
            PrimaryButton primaryButton = this.primaryButton;
            int iHashCode6 = (iHashCode5 + (primaryButton == null ? 0 : primaryButton.hashCode())) * 31;
            SecondaryButton secondaryButton = this.secondaryButton;
            return iHashCode6 + (secondaryButton != null ? secondaryButton.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "BottomSheetElement(__typename=" + this.__typename + ", heading=" + this.heading + ", errorSummary=" + this.errorSummary + ", basicSelect=" + this.basicSelect + ", textInputField=" + this.textInputField + ", primaryButton=" + this.primaryButton + ", secondaryButton=" + this.secondaryButton + ")";
        }
    }

    /* compiled from: ProfileFormBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileFormBottomSheet$ImpressionAnalytics;", "", "event", "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getEvent", "()Ljava/lang/String;", "getReferrerId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ImpressionAnalytics {

        @NotNull
        private final String event;

        @NotNull
        private final String referrerId;

        public ImpressionAnalytics(@NotNull String event, @NotNull String referrerId) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            this.event = event;
            this.referrerId = referrerId;
        }

        public static /* synthetic */ ImpressionAnalytics copy$default(ImpressionAnalytics impressionAnalytics, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = impressionAnalytics.event;
            }
            if ((i14 & 2) != 0) {
                str2 = impressionAnalytics.referrerId;
            }
            return impressionAnalytics.copy(str, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getEvent() {
            return this.event;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        @NotNull
        public final ImpressionAnalytics copy(@NotNull String event, @NotNull String referrerId) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            return new ImpressionAnalytics(event, referrerId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImpressionAnalytics)) {
                return false;
            }
            ImpressionAnalytics impressionAnalytics = (ImpressionAnalytics) other;
            return Intrinsics.m123810e(this.event, impressionAnalytics.event) && Intrinsics.m123810e(this.referrerId, impressionAnalytics.referrerId);
        }

        @NotNull
        public final String getEvent() {
            return this.event;
        }

        @NotNull
        public final String getReferrerId() {
            return this.referrerId;
        }

        public int hashCode() {
            return (this.event.hashCode() * 31) + this.referrerId.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytics(event=" + this.event + ", referrerId=" + this.referrerId + ")";
        }
    }

    public ProfileFormBottomSheet(@NotNull List<BottomSheetElement> bottomSheetElements, ImpressionAnalytics impressionAnalytics) {
        Intrinsics.checkNotNullParameter(bottomSheetElements, "bottomSheetElements");
        this.bottomSheetElements = bottomSheetElements;
        this.impressionAnalytics = impressionAnalytics;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProfileFormBottomSheet copy$default(ProfileFormBottomSheet profileFormBottomSheet, List list, ImpressionAnalytics impressionAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = profileFormBottomSheet.bottomSheetElements;
        }
        if ((i14 & 2) != 0) {
            impressionAnalytics = profileFormBottomSheet.impressionAnalytics;
        }
        return profileFormBottomSheet.copy(list, impressionAnalytics);
    }

    @NotNull
    public final List<BottomSheetElement> component1() {
        return this.bottomSheetElements;
    }

    /* renamed from: component2, reason: from getter */
    public final ImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    public final ProfileFormBottomSheet copy(@NotNull List<BottomSheetElement> bottomSheetElements, ImpressionAnalytics impressionAnalytics) {
        Intrinsics.checkNotNullParameter(bottomSheetElements, "bottomSheetElements");
        return new ProfileFormBottomSheet(bottomSheetElements, impressionAnalytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileFormBottomSheet)) {
            return false;
        }
        ProfileFormBottomSheet profileFormBottomSheet = (ProfileFormBottomSheet) other;
        return Intrinsics.m123810e(this.bottomSheetElements, profileFormBottomSheet.bottomSheetElements) && Intrinsics.m123810e(this.impressionAnalytics, profileFormBottomSheet.impressionAnalytics);
    }

    @NotNull
    public final List<BottomSheetElement> getBottomSheetElements() {
        return this.bottomSheetElements;
    }

    public final ImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    public int hashCode() {
        int iHashCode = this.bottomSheetElements.hashCode() * 31;
        ImpressionAnalytics impressionAnalytics = this.impressionAnalytics;
        return iHashCode + (impressionAnalytics == null ? 0 : impressionAnalytics.hashCode());
    }

    @NotNull
    public String toString() {
        return "ProfileFormBottomSheet(bottomSheetElements=" + this.bottomSheetElements + ", impressionAnalytics=" + this.impressionAnalytics + ")";
    }
}
