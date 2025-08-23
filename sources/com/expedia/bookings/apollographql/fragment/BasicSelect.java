package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BasicSelect.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001:\u0001/BK\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017Jb\u0010\u001a\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0017J\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b%\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b'\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b)\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b*\u0010\u0014R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b,\u0010\u0017R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b-\u0010\u0017R\u0019\u0010\f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b.\u0010\u0017¨\u00060"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/BasicSelect;", "Lma/m0;", "", "Lcom/expedia/bookings/apollographql/fragment/BasicSelect$Option;", UrlParamsAndKeys.optionsParam, "", "required", "readOnly", "disabled", "", "errorMessage", PillElement.JSON_PROPERTY_LABEL, "egdsElementId", "<init>", "(Ljava/util/List;Ljava/lang/Boolean;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/Boolean;", "component3", "()Z", "component4", "component5", "()Ljava/lang/String;", "component6", "component7", "copy", "(Ljava/util/List;Ljava/lang/Boolean;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/apollographql/fragment/BasicSelect;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getOptions", "Ljava/lang/Boolean;", "getRequired", "Z", "getReadOnly", "getDisabled", "Ljava/lang/String;", "getErrorMessage", "getLabel", "getEgdsElementId", "Option", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class BasicSelect implements InterfaceC46486m0 {
    private final boolean disabled;
    private final String egdsElementId;
    private final String errorMessage;

    @NotNull
    private final String label;

    @NotNull
    private final List<Option> options;
    private final boolean readOnly;
    private final Boolean required;

    /* compiled from: BasicSelect.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ.\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/BasicSelect$Option;", "", PillElement.JSON_PROPERTY_LABEL, "", "value", "selected", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getLabel", "()Ljava/lang/String;", "getValue", "getSelected", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/expedia/bookings/apollographql/fragment/BasicSelect$Option;", "equals", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Option {

        @NotNull
        private final String label;
        private final Boolean selected;

        @NotNull
        private final String value;

        public Option(@NotNull String label, @NotNull String value, Boolean bool) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(value, "value");
            this.label = label;
            this.value = value;
            this.selected = bool;
        }

        public static /* synthetic */ Option copy$default(Option option, String str, String str2, Boolean bool, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = option.label;
            }
            if ((i14 & 2) != 0) {
                str2 = option.value;
            }
            if ((i14 & 4) != 0) {
                bool = option.selected;
            }
            return option.copy(str, str2, bool);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        /* renamed from: component3, reason: from getter */
        public final Boolean getSelected() {
            return this.selected;
        }

        @NotNull
        public final Option copy(@NotNull String label, @NotNull String value, Boolean selected) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(value, "value");
            return new Option(label, value, selected);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Option)) {
                return false;
            }
            Option option = (Option) other;
            return Intrinsics.m123810e(this.label, option.label) && Intrinsics.m123810e(this.value, option.value) && Intrinsics.m123810e(this.selected, option.selected);
        }

        @NotNull
        public final String getLabel() {
            return this.label;
        }

        public final Boolean getSelected() {
            return this.selected;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            int iHashCode = ((this.label.hashCode() * 31) + this.value.hashCode()) * 31;
            Boolean bool = this.selected;
            return iHashCode + (bool == null ? 0 : bool.hashCode());
        }

        @NotNull
        public String toString() {
            return "Option(label=" + this.label + ", value=" + this.value + ", selected=" + this.selected + ")";
        }
    }

    public BasicSelect(@NotNull List<Option> options, Boolean bool, boolean z14, boolean z15, String str, @NotNull String label, String str2) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(label, "label");
        this.options = options;
        this.required = bool;
        this.readOnly = z14;
        this.disabled = z15;
        this.errorMessage = str;
        this.label = label;
        this.egdsElementId = str2;
    }

    public static /* synthetic */ BasicSelect copy$default(BasicSelect basicSelect, List list, Boolean bool, boolean z14, boolean z15, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = basicSelect.options;
        }
        if ((i14 & 2) != 0) {
            bool = basicSelect.required;
        }
        if ((i14 & 4) != 0) {
            z14 = basicSelect.readOnly;
        }
        if ((i14 & 8) != 0) {
            z15 = basicSelect.disabled;
        }
        if ((i14 & 16) != 0) {
            str = basicSelect.errorMessage;
        }
        if ((i14 & 32) != 0) {
            str2 = basicSelect.label;
        }
        if ((i14 & 64) != 0) {
            str3 = basicSelect.egdsElementId;
        }
        String str4 = str2;
        String str5 = str3;
        String str6 = str;
        boolean z16 = z14;
        return basicSelect.copy(list, bool, z16, z15, str6, str4, str5);
    }

    @NotNull
    public final List<Option> component1() {
        return this.options;
    }

    /* renamed from: component2, reason: from getter */
    public final Boolean getRequired() {
        return this.required;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getReadOnly() {
        return this.readOnly;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getDisabled() {
        return this.disabled;
    }

    /* renamed from: component5, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component7, reason: from getter */
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    @NotNull
    public final BasicSelect copy(@NotNull List<Option> options, Boolean required, boolean readOnly, boolean disabled, String errorMessage, @NotNull String label, String egdsElementId) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(label, "label");
        return new BasicSelect(options, required, readOnly, disabled, errorMessage, label, egdsElementId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BasicSelect)) {
            return false;
        }
        BasicSelect basicSelect = (BasicSelect) other;
        return Intrinsics.m123810e(this.options, basicSelect.options) && Intrinsics.m123810e(this.required, basicSelect.required) && this.readOnly == basicSelect.readOnly && this.disabled == basicSelect.disabled && Intrinsics.m123810e(this.errorMessage, basicSelect.errorMessage) && Intrinsics.m123810e(this.label, basicSelect.label) && Intrinsics.m123810e(this.egdsElementId, basicSelect.egdsElementId);
    }

    public final boolean getDisabled() {
        return this.disabled;
    }

    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    public final List<Option> getOptions() {
        return this.options;
    }

    public final boolean getReadOnly() {
        return this.readOnly;
    }

    public final Boolean getRequired() {
        return this.required;
    }

    public int hashCode() {
        int iHashCode = this.options.hashCode() * 31;
        Boolean bool = this.required;
        int iHashCode2 = (((((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + Boolean.hashCode(this.readOnly)) * 31) + Boolean.hashCode(this.disabled)) * 31;
        String str = this.errorMessage;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.label.hashCode()) * 31;
        String str2 = this.egdsElementId;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BasicSelect(options=" + this.options + ", required=" + this.required + ", readOnly=" + this.readOnly + ", disabled=" + this.disabled + ", errorMessage=" + this.errorMessage + ", label=" + this.label + ", egdsElementId=" + this.egdsElementId + ")";
    }
}
