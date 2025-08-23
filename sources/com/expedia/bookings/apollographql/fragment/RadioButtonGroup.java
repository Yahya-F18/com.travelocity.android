package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: RadioButtonGroup.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001fB)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ8\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0011\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001e\u0010\r¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/RadioButtonGroup;", "Lma/m0;", "", "Lcom/expedia/bookings/apollographql/fragment/RadioButtonGroup$Option;", UrlParamsAndKeys.optionsParam, "", "selected", "egdsElementId", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "component3", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/apollographql/fragment/RadioButtonGroup;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getOptions", "Ljava/lang/String;", "getSelected", "getEgdsElementId", "Option", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class RadioButtonGroup implements InterfaceC46486m0 {
    private final String egdsElementId;

    @NotNull
    private final List<Option> options;
    private final String selected;

    /* compiled from: RadioButtonGroup.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/RadioButtonGroup$Option;", "", "__typename", "", "profileRadioButton", "Lcom/expedia/bookings/apollographql/fragment/ProfileRadioButton;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/ProfileRadioButton;)V", "get__typename", "()Ljava/lang/String;", "getProfileRadioButton", "()Lcom/expedia/bookings/apollographql/fragment/ProfileRadioButton;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Option {

        @NotNull
        private final String __typename;
        private final ProfileRadioButton profileRadioButton;

        public Option(@NotNull String __typename, ProfileRadioButton profileRadioButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.profileRadioButton = profileRadioButton;
        }

        public static /* synthetic */ Option copy$default(Option option, String str, ProfileRadioButton profileRadioButton, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = option.__typename;
            }
            if ((i14 & 2) != 0) {
                profileRadioButton = option.profileRadioButton;
            }
            return option.copy(str, profileRadioButton);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* renamed from: component2, reason: from getter */
        public final ProfileRadioButton getProfileRadioButton() {
            return this.profileRadioButton;
        }

        @NotNull
        public final Option copy(@NotNull String __typename, ProfileRadioButton profileRadioButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new Option(__typename, profileRadioButton);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Option)) {
                return false;
            }
            Option option = (Option) other;
            return Intrinsics.m123810e(this.__typename, option.__typename) && Intrinsics.m123810e(this.profileRadioButton, option.profileRadioButton);
        }

        public final ProfileRadioButton getProfileRadioButton() {
            return this.profileRadioButton;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            ProfileRadioButton profileRadioButton = this.profileRadioButton;
            return iHashCode + (profileRadioButton == null ? 0 : profileRadioButton.hashCode());
        }

        @NotNull
        public String toString() {
            return "Option(__typename=" + this.__typename + ", profileRadioButton=" + this.profileRadioButton + ")";
        }
    }

    public RadioButtonGroup(@NotNull List<Option> options, String str, String str2) {
        Intrinsics.checkNotNullParameter(options, "options");
        this.options = options;
        this.selected = str;
        this.egdsElementId = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RadioButtonGroup copy$default(RadioButtonGroup radioButtonGroup, List list, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = radioButtonGroup.options;
        }
        if ((i14 & 2) != 0) {
            str = radioButtonGroup.selected;
        }
        if ((i14 & 4) != 0) {
            str2 = radioButtonGroup.egdsElementId;
        }
        return radioButtonGroup.copy(list, str, str2);
    }

    @NotNull
    public final List<Option> component1() {
        return this.options;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSelected() {
        return this.selected;
    }

    /* renamed from: component3, reason: from getter */
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    @NotNull
    public final RadioButtonGroup copy(@NotNull List<Option> options, String selected, String egdsElementId) {
        Intrinsics.checkNotNullParameter(options, "options");
        return new RadioButtonGroup(options, selected, egdsElementId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RadioButtonGroup)) {
            return false;
        }
        RadioButtonGroup radioButtonGroup = (RadioButtonGroup) other;
        return Intrinsics.m123810e(this.options, radioButtonGroup.options) && Intrinsics.m123810e(this.selected, radioButtonGroup.selected) && Intrinsics.m123810e(this.egdsElementId, radioButtonGroup.egdsElementId);
    }

    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    @NotNull
    public final List<Option> getOptions() {
        return this.options;
    }

    public final String getSelected() {
        return this.selected;
    }

    public int hashCode() {
        int iHashCode = this.options.hashCode() * 31;
        String str = this.selected;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.egdsElementId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RadioButtonGroup(options=" + this.options + ", selected=" + this.selected + ", egdsElementId=" + this.egdsElementId + ")";
    }
}
