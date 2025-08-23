package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FormSelectInput.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001:\u0001$B/\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ@\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000fJ\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010\u000fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b#\u0010\u000f¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/FormSelectInput;", "Lma/m0;", "", "Lcom/expedia/bookings/apollographql/fragment/FormSelectInput$Option;", UrlParamsAndKeys.optionsParam, "", "selectLabel", "", "hasError", "egdsElementId", "<init>", "(Ljava/util/List;Ljava/lang/String;ZLjava/lang/String;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "component3", "()Z", "component4", "copy", "(Ljava/util/List;Ljava/lang/String;ZLjava/lang/String;)Lcom/expedia/bookings/apollographql/fragment/FormSelectInput;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getOptions", "Ljava/lang/String;", "getSelectLabel", "Z", "getHasError", "getEgdsElementId", "Option", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class FormSelectInput implements InterfaceC46486m0 {
    private final String egdsElementId;
    private final boolean hasError;

    @NotNull
    private final List<Option> options;

    @NotNull
    private final String selectLabel;

    /* compiled from: FormSelectInput.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\f¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/FormSelectInput$Option;", "", PillElement.JSON_PROPERTY_LABEL, "", "value", "isSelected", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getLabel", "()Ljava/lang/String;", "getValue", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Option {
        private final boolean isSelected;

        @NotNull
        private final String label;

        @NotNull
        private final String value;

        public Option(@NotNull String label, @NotNull String value, boolean z14) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(value, "value");
            this.label = label;
            this.value = value;
            this.isSelected = z14;
        }

        public static /* synthetic */ Option copy$default(Option option, String str, String str2, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = option.label;
            }
            if ((i14 & 2) != 0) {
                str2 = option.value;
            }
            if ((i14 & 4) != 0) {
                z14 = option.isSelected;
            }
            return option.copy(str, str2, z14);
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
        public final boolean getIsSelected() {
            return this.isSelected;
        }

        @NotNull
        public final Option copy(@NotNull String label, @NotNull String value, boolean isSelected) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(value, "value");
            return new Option(label, value, isSelected);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Option)) {
                return false;
            }
            Option option = (Option) other;
            return Intrinsics.m123810e(this.label, option.label) && Intrinsics.m123810e(this.value, option.value) && this.isSelected == option.isSelected;
        }

        @NotNull
        public final String getLabel() {
            return this.label;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return (((this.label.hashCode() * 31) + this.value.hashCode()) * 31) + Boolean.hashCode(this.isSelected);
        }

        public final boolean isSelected() {
            return this.isSelected;
        }

        @NotNull
        public String toString() {
            return "Option(label=" + this.label + ", value=" + this.value + ", isSelected=" + this.isSelected + ")";
        }
    }

    public FormSelectInput(@NotNull List<Option> options, @NotNull String selectLabel, boolean z14, String str) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(selectLabel, "selectLabel");
        this.options = options;
        this.selectLabel = selectLabel;
        this.hasError = z14;
        this.egdsElementId = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FormSelectInput copy$default(FormSelectInput formSelectInput, List list, String str, boolean z14, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = formSelectInput.options;
        }
        if ((i14 & 2) != 0) {
            str = formSelectInput.selectLabel;
        }
        if ((i14 & 4) != 0) {
            z14 = formSelectInput.hasError;
        }
        if ((i14 & 8) != 0) {
            str2 = formSelectInput.egdsElementId;
        }
        return formSelectInput.copy(list, str, z14, str2);
    }

    @NotNull
    public final List<Option> component1() {
        return this.options;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getSelectLabel() {
        return this.selectLabel;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getHasError() {
        return this.hasError;
    }

    /* renamed from: component4, reason: from getter */
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    @NotNull
    public final FormSelectInput copy(@NotNull List<Option> options, @NotNull String selectLabel, boolean hasError, String egdsElementId) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(selectLabel, "selectLabel");
        return new FormSelectInput(options, selectLabel, hasError, egdsElementId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FormSelectInput)) {
            return false;
        }
        FormSelectInput formSelectInput = (FormSelectInput) other;
        return Intrinsics.m123810e(this.options, formSelectInput.options) && Intrinsics.m123810e(this.selectLabel, formSelectInput.selectLabel) && this.hasError == formSelectInput.hasError && Intrinsics.m123810e(this.egdsElementId, formSelectInput.egdsElementId);
    }

    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    public final boolean getHasError() {
        return this.hasError;
    }

    @NotNull
    public final List<Option> getOptions() {
        return this.options;
    }

    @NotNull
    public final String getSelectLabel() {
        return this.selectLabel;
    }

    public int hashCode() {
        int iHashCode = ((((this.options.hashCode() * 31) + this.selectLabel.hashCode()) * 31) + Boolean.hashCode(this.hasError)) * 31;
        String str = this.egdsElementId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "FormSelectInput(options=" + this.options + ", selectLabel=" + this.selectLabel + ", hasError=" + this.hasError + ", egdsElementId=" + this.egdsElementId + ")";
    }
}
