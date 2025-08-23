package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookings.apollographql.type.ProfileButtonLayout;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileFormVerticalComponent.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001:\u00056789:BM\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0012J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJb\u0010\u001c\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b'\u0010(R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b*\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b,\u0010\u0014R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b.\u0010\u0016R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b/\u0010\u0012R\"\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u00100\u0012\u0004\b2\u00103\u001a\u0004\b1\u0010\u0019R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u00104\u001a\u0004\b5\u0010\u001b¨\u0006;"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent;", "Lma/m0;", "", "Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$Element;", "elements", "Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$ImpressionAnalytics;", "impressionAnalytics", "Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$Toast;", "toast", "Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$AnchoredButton;", "anchoredButtons", "Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$AnchoredButton1;", "anchoredButton", "Lcom/expedia/bookings/apollographql/type/ProfileButtonLayout;", "anchoredButtonsLayout", "<init>", "(Ljava/util/List;Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$ImpressionAnalytics;Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$Toast;Ljava/util/List;Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$AnchoredButton1;Lcom/expedia/bookings/apollographql/type/ProfileButtonLayout;)V", "component1", "()Ljava/util/List;", "component2", "()Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$ImpressionAnalytics;", "component3", "()Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$Toast;", "component4", "component5", "()Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$AnchoredButton1;", "component6", "()Lcom/expedia/bookings/apollographql/type/ProfileButtonLayout;", "copy", "(Ljava/util/List;Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$ImpressionAnalytics;Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$Toast;Ljava/util/List;Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$AnchoredButton1;Lcom/expedia/bookings/apollographql/type/ProfileButtonLayout;)Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getElements", "Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$ImpressionAnalytics;", "getImpressionAnalytics", "Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$Toast;", "getToast", "getAnchoredButtons", "Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$AnchoredButton1;", "getAnchoredButton", "getAnchoredButton$annotations", "()V", "Lcom/expedia/bookings/apollographql/type/ProfileButtonLayout;", "getAnchoredButtonsLayout", "Element", "ImpressionAnalytics", "Toast", "AnchoredButton", "AnchoredButton1", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ProfileFormVerticalComponent implements InterfaceC46486m0 {
    private final AnchoredButton1 anchoredButton;
    private final List<AnchoredButton> anchoredButtons;
    private final ProfileButtonLayout anchoredButtonsLayout;

    @NotNull
    private final List<Element> elements;
    private final ImpressionAnalytics impressionAnalytics;
    private final Toast toast;

    /* compiled from: ProfileFormVerticalComponent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$AnchoredButton;", "", "__typename", "", "profileButton", "Lcom/expedia/bookings/apollographql/fragment/ProfileButton;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/ProfileButton;)V", "get__typename", "()Ljava/lang/String;", "getProfileButton", "()Lcom/expedia/bookings/apollographql/fragment/ProfileButton;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class AnchoredButton {

        @NotNull
        private final String __typename;

        @NotNull
        private final ProfileButton profileButton;

        public AnchoredButton(@NotNull String __typename, @NotNull ProfileButton profileButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(profileButton, "profileButton");
            this.__typename = __typename;
            this.profileButton = profileButton;
        }

        public static /* synthetic */ AnchoredButton copy$default(AnchoredButton anchoredButton, String str, ProfileButton profileButton, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = anchoredButton.__typename;
            }
            if ((i14 & 2) != 0) {
                profileButton = anchoredButton.profileButton;
            }
            return anchoredButton.copy(str, profileButton);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final ProfileButton getProfileButton() {
            return this.profileButton;
        }

        @NotNull
        public final AnchoredButton copy(@NotNull String __typename, @NotNull ProfileButton profileButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(profileButton, "profileButton");
            return new AnchoredButton(__typename, profileButton);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AnchoredButton)) {
                return false;
            }
            AnchoredButton anchoredButton = (AnchoredButton) other;
            return Intrinsics.m123810e(this.__typename, anchoredButton.__typename) && Intrinsics.m123810e(this.profileButton, anchoredButton.profileButton);
        }

        @NotNull
        public final ProfileButton getProfileButton() {
            return this.profileButton;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.profileButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "AnchoredButton(__typename=" + this.__typename + ", profileButton=" + this.profileButton + ")";
        }
    }

    /* compiled from: ProfileFormVerticalComponent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$AnchoredButton1;", "", "__typename", "", "profileButton", "Lcom/expedia/bookings/apollographql/fragment/ProfileButton;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/ProfileButton;)V", "get__typename", "()Ljava/lang/String;", "getProfileButton", "()Lcom/expedia/bookings/apollographql/fragment/ProfileButton;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class AnchoredButton1 {

        @NotNull
        private final String __typename;

        @NotNull
        private final ProfileButton profileButton;

        public AnchoredButton1(@NotNull String __typename, @NotNull ProfileButton profileButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(profileButton, "profileButton");
            this.__typename = __typename;
            this.profileButton = profileButton;
        }

        public static /* synthetic */ AnchoredButton1 copy$default(AnchoredButton1 anchoredButton1, String str, ProfileButton profileButton, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = anchoredButton1.__typename;
            }
            if ((i14 & 2) != 0) {
                profileButton = anchoredButton1.profileButton;
            }
            return anchoredButton1.copy(str, profileButton);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final ProfileButton getProfileButton() {
            return this.profileButton;
        }

        @NotNull
        public final AnchoredButton1 copy(@NotNull String __typename, @NotNull ProfileButton profileButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(profileButton, "profileButton");
            return new AnchoredButton1(__typename, profileButton);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AnchoredButton1)) {
                return false;
            }
            AnchoredButton1 anchoredButton1 = (AnchoredButton1) other;
            return Intrinsics.m123810e(this.__typename, anchoredButton1.__typename) && Intrinsics.m123810e(this.profileButton, anchoredButton1.profileButton);
        }

        @NotNull
        public final ProfileButton getProfileButton() {
            return this.profileButton;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.profileButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "AnchoredButton1(__typename=" + this.__typename + ", profileButton=" + this.profileButton + ")";
        }
    }

    /* compiled from: ProfileFormVerticalComponent.kt */
    @Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u00108\u001a\u00020\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u001bHÆ\u0003J£\u0001\u0010E\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÆ\u0001J\u0013\u0010F\u001a\u00020G2\b\u0010H\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010I\u001a\u00020JHÖ\u0001J\t\u0010K\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\b6\u00107¨\u0006L"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$Element;", "", "__typename", "", "egdsSectionContainer", "Lcom/expedia/bookings/apollographql/fragment/EgdsSectionContainer;", "primaryButton", "Lcom/expedia/bookings/apollographql/fragment/PrimaryButton;", "emptyState", "Lcom/expedia/bookings/apollographql/fragment/EmptyState;", "errorSummary", "Lcom/expedia/bookings/apollographql/fragment/ErrorSummary;", "paragraph", "Lcom/expedia/bookings/apollographql/fragment/Paragraph;", "basicSelect", "Lcom/expedia/bookings/apollographql/fragment/BasicSelect;", "typeaheadInputField", "Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField;", "slimCard", "Lcom/expedia/bookings/apollographql/fragment/SlimCard;", "formSection", "Lcom/expedia/bookings/apollographql/fragment/FormSection;", "heading", "Lcom/expedia/bookings/apollographql/fragment/Heading;", "messagingCard", "Lcom/expedia/bookings/apollographql/fragment/MessagingCard;", "egdsCheckBoxGroupAPI", "Lcom/expedia/bookings/apollographql/fragment/EgdsCheckBoxGroupAPI;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/EgdsSectionContainer;Lcom/expedia/bookings/apollographql/fragment/PrimaryButton;Lcom/expedia/bookings/apollographql/fragment/EmptyState;Lcom/expedia/bookings/apollographql/fragment/ErrorSummary;Lcom/expedia/bookings/apollographql/fragment/Paragraph;Lcom/expedia/bookings/apollographql/fragment/BasicSelect;Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField;Lcom/expedia/bookings/apollographql/fragment/SlimCard;Lcom/expedia/bookings/apollographql/fragment/FormSection;Lcom/expedia/bookings/apollographql/fragment/Heading;Lcom/expedia/bookings/apollographql/fragment/MessagingCard;Lcom/expedia/bookings/apollographql/fragment/EgdsCheckBoxGroupAPI;)V", "get__typename", "()Ljava/lang/String;", "getEgdsSectionContainer", "()Lcom/expedia/bookings/apollographql/fragment/EgdsSectionContainer;", "getPrimaryButton", "()Lcom/expedia/bookings/apollographql/fragment/PrimaryButton;", "getEmptyState", "()Lcom/expedia/bookings/apollographql/fragment/EmptyState;", "getErrorSummary", "()Lcom/expedia/bookings/apollographql/fragment/ErrorSummary;", "getParagraph", "()Lcom/expedia/bookings/apollographql/fragment/Paragraph;", "getBasicSelect", "()Lcom/expedia/bookings/apollographql/fragment/BasicSelect;", "getTypeaheadInputField", "()Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField;", "getSlimCard", "()Lcom/expedia/bookings/apollographql/fragment/SlimCard;", "getFormSection", "()Lcom/expedia/bookings/apollographql/fragment/FormSection;", "getHeading", "()Lcom/expedia/bookings/apollographql/fragment/Heading;", "getMessagingCard", "()Lcom/expedia/bookings/apollographql/fragment/MessagingCard;", "getEgdsCheckBoxGroupAPI", "()Lcom/expedia/bookings/apollographql/fragment/EgdsCheckBoxGroupAPI;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Element {

        @NotNull
        private final String __typename;
        private final BasicSelect basicSelect;
        private final EgdsCheckBoxGroupAPI egdsCheckBoxGroupAPI;
        private final EgdsSectionContainer egdsSectionContainer;
        private final EmptyState emptyState;
        private final ErrorSummary errorSummary;
        private final FormSection formSection;
        private final Heading heading;
        private final MessagingCard messagingCard;
        private final Paragraph paragraph;
        private final PrimaryButton primaryButton;
        private final SlimCard slimCard;
        private final TypeaheadInputField typeaheadInputField;

        public Element(@NotNull String __typename, EgdsSectionContainer egdsSectionContainer, PrimaryButton primaryButton, EmptyState emptyState, ErrorSummary errorSummary, Paragraph paragraph, BasicSelect basicSelect, TypeaheadInputField typeaheadInputField, SlimCard slimCard, FormSection formSection, Heading heading, MessagingCard messagingCard, EgdsCheckBoxGroupAPI egdsCheckBoxGroupAPI) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsSectionContainer = egdsSectionContainer;
            this.primaryButton = primaryButton;
            this.emptyState = emptyState;
            this.errorSummary = errorSummary;
            this.paragraph = paragraph;
            this.basicSelect = basicSelect;
            this.typeaheadInputField = typeaheadInputField;
            this.slimCard = slimCard;
            this.formSection = formSection;
            this.heading = heading;
            this.messagingCard = messagingCard;
            this.egdsCheckBoxGroupAPI = egdsCheckBoxGroupAPI;
        }

        public static /* synthetic */ Element copy$default(Element element, String str, EgdsSectionContainer egdsSectionContainer, PrimaryButton primaryButton, EmptyState emptyState, ErrorSummary errorSummary, Paragraph paragraph, BasicSelect basicSelect, TypeaheadInputField typeaheadInputField, SlimCard slimCard, FormSection formSection, Heading heading, MessagingCard messagingCard, EgdsCheckBoxGroupAPI egdsCheckBoxGroupAPI, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = element.__typename;
            }
            return element.copy(str, (i14 & 2) != 0 ? element.egdsSectionContainer : egdsSectionContainer, (i14 & 4) != 0 ? element.primaryButton : primaryButton, (i14 & 8) != 0 ? element.emptyState : emptyState, (i14 & 16) != 0 ? element.errorSummary : errorSummary, (i14 & 32) != 0 ? element.paragraph : paragraph, (i14 & 64) != 0 ? element.basicSelect : basicSelect, (i14 & 128) != 0 ? element.typeaheadInputField : typeaheadInputField, (i14 & 256) != 0 ? element.slimCard : slimCard, (i14 & 512) != 0 ? element.formSection : formSection, (i14 & 1024) != 0 ? element.heading : heading, (i14 & 2048) != 0 ? element.messagingCard : messagingCard, (i14 & 4096) != 0 ? element.egdsCheckBoxGroupAPI : egdsCheckBoxGroupAPI);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* renamed from: component10, reason: from getter */
        public final FormSection getFormSection() {
            return this.formSection;
        }

        /* renamed from: component11, reason: from getter */
        public final Heading getHeading() {
            return this.heading;
        }

        /* renamed from: component12, reason: from getter */
        public final MessagingCard getMessagingCard() {
            return this.messagingCard;
        }

        /* renamed from: component13, reason: from getter */
        public final EgdsCheckBoxGroupAPI getEgdsCheckBoxGroupAPI() {
            return this.egdsCheckBoxGroupAPI;
        }

        /* renamed from: component2, reason: from getter */
        public final EgdsSectionContainer getEgdsSectionContainer() {
            return this.egdsSectionContainer;
        }

        /* renamed from: component3, reason: from getter */
        public final PrimaryButton getPrimaryButton() {
            return this.primaryButton;
        }

        /* renamed from: component4, reason: from getter */
        public final EmptyState getEmptyState() {
            return this.emptyState;
        }

        /* renamed from: component5, reason: from getter */
        public final ErrorSummary getErrorSummary() {
            return this.errorSummary;
        }

        /* renamed from: component6, reason: from getter */
        public final Paragraph getParagraph() {
            return this.paragraph;
        }

        /* renamed from: component7, reason: from getter */
        public final BasicSelect getBasicSelect() {
            return this.basicSelect;
        }

        /* renamed from: component8, reason: from getter */
        public final TypeaheadInputField getTypeaheadInputField() {
            return this.typeaheadInputField;
        }

        /* renamed from: component9, reason: from getter */
        public final SlimCard getSlimCard() {
            return this.slimCard;
        }

        @NotNull
        public final Element copy(@NotNull String __typename, EgdsSectionContainer egdsSectionContainer, PrimaryButton primaryButton, EmptyState emptyState, ErrorSummary errorSummary, Paragraph paragraph, BasicSelect basicSelect, TypeaheadInputField typeaheadInputField, SlimCard slimCard, FormSection formSection, Heading heading, MessagingCard messagingCard, EgdsCheckBoxGroupAPI egdsCheckBoxGroupAPI) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new Element(__typename, egdsSectionContainer, primaryButton, emptyState, errorSummary, paragraph, basicSelect, typeaheadInputField, slimCard, formSection, heading, messagingCard, egdsCheckBoxGroupAPI);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Element)) {
                return false;
            }
            Element element = (Element) other;
            return Intrinsics.m123810e(this.__typename, element.__typename) && Intrinsics.m123810e(this.egdsSectionContainer, element.egdsSectionContainer) && Intrinsics.m123810e(this.primaryButton, element.primaryButton) && Intrinsics.m123810e(this.emptyState, element.emptyState) && Intrinsics.m123810e(this.errorSummary, element.errorSummary) && Intrinsics.m123810e(this.paragraph, element.paragraph) && Intrinsics.m123810e(this.basicSelect, element.basicSelect) && Intrinsics.m123810e(this.typeaheadInputField, element.typeaheadInputField) && Intrinsics.m123810e(this.slimCard, element.slimCard) && Intrinsics.m123810e(this.formSection, element.formSection) && Intrinsics.m123810e(this.heading, element.heading) && Intrinsics.m123810e(this.messagingCard, element.messagingCard) && Intrinsics.m123810e(this.egdsCheckBoxGroupAPI, element.egdsCheckBoxGroupAPI);
        }

        public final BasicSelect getBasicSelect() {
            return this.basicSelect;
        }

        public final EgdsCheckBoxGroupAPI getEgdsCheckBoxGroupAPI() {
            return this.egdsCheckBoxGroupAPI;
        }

        public final EgdsSectionContainer getEgdsSectionContainer() {
            return this.egdsSectionContainer;
        }

        public final EmptyState getEmptyState() {
            return this.emptyState;
        }

        public final ErrorSummary getErrorSummary() {
            return this.errorSummary;
        }

        public final FormSection getFormSection() {
            return this.formSection;
        }

        public final Heading getHeading() {
            return this.heading;
        }

        public final MessagingCard getMessagingCard() {
            return this.messagingCard;
        }

        public final Paragraph getParagraph() {
            return this.paragraph;
        }

        public final PrimaryButton getPrimaryButton() {
            return this.primaryButton;
        }

        public final SlimCard getSlimCard() {
            return this.slimCard;
        }

        public final TypeaheadInputField getTypeaheadInputField() {
            return this.typeaheadInputField;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsSectionContainer egdsSectionContainer = this.egdsSectionContainer;
            int iHashCode2 = (iHashCode + (egdsSectionContainer == null ? 0 : egdsSectionContainer.hashCode())) * 31;
            PrimaryButton primaryButton = this.primaryButton;
            int iHashCode3 = (iHashCode2 + (primaryButton == null ? 0 : primaryButton.hashCode())) * 31;
            EmptyState emptyState = this.emptyState;
            int iHashCode4 = (iHashCode3 + (emptyState == null ? 0 : emptyState.hashCode())) * 31;
            ErrorSummary errorSummary = this.errorSummary;
            int iHashCode5 = (iHashCode4 + (errorSummary == null ? 0 : errorSummary.hashCode())) * 31;
            Paragraph paragraph = this.paragraph;
            int iHashCode6 = (iHashCode5 + (paragraph == null ? 0 : paragraph.hashCode())) * 31;
            BasicSelect basicSelect = this.basicSelect;
            int iHashCode7 = (iHashCode6 + (basicSelect == null ? 0 : basicSelect.hashCode())) * 31;
            TypeaheadInputField typeaheadInputField = this.typeaheadInputField;
            int iHashCode8 = (iHashCode7 + (typeaheadInputField == null ? 0 : typeaheadInputField.hashCode())) * 31;
            SlimCard slimCard = this.slimCard;
            int iHashCode9 = (iHashCode8 + (slimCard == null ? 0 : slimCard.hashCode())) * 31;
            FormSection formSection = this.formSection;
            int iHashCode10 = (iHashCode9 + (formSection == null ? 0 : formSection.hashCode())) * 31;
            Heading heading = this.heading;
            int iHashCode11 = (iHashCode10 + (heading == null ? 0 : heading.hashCode())) * 31;
            MessagingCard messagingCard = this.messagingCard;
            int iHashCode12 = (iHashCode11 + (messagingCard == null ? 0 : messagingCard.hashCode())) * 31;
            EgdsCheckBoxGroupAPI egdsCheckBoxGroupAPI = this.egdsCheckBoxGroupAPI;
            return iHashCode12 + (egdsCheckBoxGroupAPI != null ? egdsCheckBoxGroupAPI.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Element(__typename=" + this.__typename + ", egdsSectionContainer=" + this.egdsSectionContainer + ", primaryButton=" + this.primaryButton + ", emptyState=" + this.emptyState + ", errorSummary=" + this.errorSummary + ", paragraph=" + this.paragraph + ", basicSelect=" + this.basicSelect + ", typeaheadInputField=" + this.typeaheadInputField + ", slimCard=" + this.slimCard + ", formSection=" + this.formSection + ", heading=" + this.heading + ", messagingCard=" + this.messagingCard + ", egdsCheckBoxGroupAPI=" + this.egdsCheckBoxGroupAPI + ")";
        }
    }

    /* compiled from: ProfileFormVerticalComponent.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$ImpressionAnalytics;", "", "event", "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getEvent", "()Ljava/lang/String;", "getReferrerId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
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

    /* compiled from: ProfileFormVerticalComponent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileFormVerticalComponent$Toast;", "", "__typename", "", "egdsToast", "Lcom/expedia/bookings/apollographql/fragment/EgdsToast;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/EgdsToast;)V", "get__typename", "()Ljava/lang/String;", "getEgdsToast", "()Lcom/expedia/bookings/apollographql/fragment/EgdsToast;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Toast {

        @NotNull
        private final String __typename;

        @NotNull
        private final EgdsToast egdsToast;

        public Toast(@NotNull String __typename, @NotNull EgdsToast egdsToast) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsToast, "egdsToast");
            this.__typename = __typename;
            this.egdsToast = egdsToast;
        }

        public static /* synthetic */ Toast copy$default(Toast toast, String str, EgdsToast egdsToast, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = toast.__typename;
            }
            if ((i14 & 2) != 0) {
                egdsToast = toast.egdsToast;
            }
            return toast.copy(str, egdsToast);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final EgdsToast getEgdsToast() {
            return this.egdsToast;
        }

        @NotNull
        public final Toast copy(@NotNull String __typename, @NotNull EgdsToast egdsToast) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsToast, "egdsToast");
            return new Toast(__typename, egdsToast);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Toast)) {
                return false;
            }
            Toast toast = (Toast) other;
            return Intrinsics.m123810e(this.__typename, toast.__typename) && Intrinsics.m123810e(this.egdsToast, toast.egdsToast);
        }

        @NotNull
        public final EgdsToast getEgdsToast() {
            return this.egdsToast;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsToast.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toast(__typename=" + this.__typename + ", egdsToast=" + this.egdsToast + ")";
        }
    }

    public ProfileFormVerticalComponent(@NotNull List<Element> elements, ImpressionAnalytics impressionAnalytics, Toast toast, List<AnchoredButton> list, AnchoredButton1 anchoredButton1, ProfileButtonLayout profileButtonLayout) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.elements = elements;
        this.impressionAnalytics = impressionAnalytics;
        this.toast = toast;
        this.anchoredButtons = list;
        this.anchoredButton = anchoredButton1;
        this.anchoredButtonsLayout = profileButtonLayout;
    }

    public static /* synthetic */ ProfileFormVerticalComponent copy$default(ProfileFormVerticalComponent profileFormVerticalComponent, List list, ImpressionAnalytics impressionAnalytics, Toast toast, List list2, AnchoredButton1 anchoredButton1, ProfileButtonLayout profileButtonLayout, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = profileFormVerticalComponent.elements;
        }
        if ((i14 & 2) != 0) {
            impressionAnalytics = profileFormVerticalComponent.impressionAnalytics;
        }
        if ((i14 & 4) != 0) {
            toast = profileFormVerticalComponent.toast;
        }
        if ((i14 & 8) != 0) {
            list2 = profileFormVerticalComponent.anchoredButtons;
        }
        if ((i14 & 16) != 0) {
            anchoredButton1 = profileFormVerticalComponent.anchoredButton;
        }
        if ((i14 & 32) != 0) {
            profileButtonLayout = profileFormVerticalComponent.anchoredButtonsLayout;
        }
        AnchoredButton1 anchoredButton12 = anchoredButton1;
        ProfileButtonLayout profileButtonLayout2 = profileButtonLayout;
        return profileFormVerticalComponent.copy(list, impressionAnalytics, toast, list2, anchoredButton12, profileButtonLayout2);
    }

    @NotNull
    public final List<Element> component1() {
        return this.elements;
    }

    /* renamed from: component2, reason: from getter */
    public final ImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    /* renamed from: component3, reason: from getter */
    public final Toast getToast() {
        return this.toast;
    }

    public final List<AnchoredButton> component4() {
        return this.anchoredButtons;
    }

    /* renamed from: component5, reason: from getter */
    public final AnchoredButton1 getAnchoredButton() {
        return this.anchoredButton;
    }

    /* renamed from: component6, reason: from getter */
    public final ProfileButtonLayout getAnchoredButtonsLayout() {
        return this.anchoredButtonsLayout;
    }

    @NotNull
    public final ProfileFormVerticalComponent copy(@NotNull List<Element> elements, ImpressionAnalytics impressionAnalytics, Toast toast, List<AnchoredButton> anchoredButtons, AnchoredButton1 anchoredButton, ProfileButtonLayout anchoredButtonsLayout) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return new ProfileFormVerticalComponent(elements, impressionAnalytics, toast, anchoredButtons, anchoredButton, anchoredButtonsLayout);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileFormVerticalComponent)) {
            return false;
        }
        ProfileFormVerticalComponent profileFormVerticalComponent = (ProfileFormVerticalComponent) other;
        return Intrinsics.m123810e(this.elements, profileFormVerticalComponent.elements) && Intrinsics.m123810e(this.impressionAnalytics, profileFormVerticalComponent.impressionAnalytics) && Intrinsics.m123810e(this.toast, profileFormVerticalComponent.toast) && Intrinsics.m123810e(this.anchoredButtons, profileFormVerticalComponent.anchoredButtons) && Intrinsics.m123810e(this.anchoredButton, profileFormVerticalComponent.anchoredButton) && this.anchoredButtonsLayout == profileFormVerticalComponent.anchoredButtonsLayout;
    }

    public final AnchoredButton1 getAnchoredButton() {
        return this.anchoredButton;
    }

    public final List<AnchoredButton> getAnchoredButtons() {
        return this.anchoredButtons;
    }

    public final ProfileButtonLayout getAnchoredButtonsLayout() {
        return this.anchoredButtonsLayout;
    }

    @NotNull
    public final List<Element> getElements() {
        return this.elements;
    }

    public final ImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    public final Toast getToast() {
        return this.toast;
    }

    public int hashCode() {
        int iHashCode = this.elements.hashCode() * 31;
        ImpressionAnalytics impressionAnalytics = this.impressionAnalytics;
        int iHashCode2 = (iHashCode + (impressionAnalytics == null ? 0 : impressionAnalytics.hashCode())) * 31;
        Toast toast = this.toast;
        int iHashCode3 = (iHashCode2 + (toast == null ? 0 : toast.hashCode())) * 31;
        List<AnchoredButton> list = this.anchoredButtons;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        AnchoredButton1 anchoredButton1 = this.anchoredButton;
        int iHashCode5 = (iHashCode4 + (anchoredButton1 == null ? 0 : anchoredButton1.hashCode())) * 31;
        ProfileButtonLayout profileButtonLayout = this.anchoredButtonsLayout;
        return iHashCode5 + (profileButtonLayout != null ? profileButtonLayout.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProfileFormVerticalComponent(elements=" + this.elements + ", impressionAnalytics=" + this.impressionAnalytics + ", toast=" + this.toast + ", anchoredButtons=" + this.anchoredButtons + ", anchoredButton=" + this.anchoredButton + ", anchoredButtonsLayout=" + this.anchoredButtonsLayout + ")";
    }

    @Deprecated
    public static /* synthetic */ void getAnchoredButton$annotations() {
    }
}
