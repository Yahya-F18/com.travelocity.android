package i33;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sb3.Option;

/* compiled from: SelectViewModel.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001d\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010\u001fR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\"\u0010%R\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b!\u0010&\u001a\u0004\b'\u0010(R#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b \u0010*¨\u0006+"}, m122960d2 = {"Li33/p0;", "", "", PillElement.JSON_PROPERTY_LABEL, "errorMessage", "", "enabled", "required", "readOnly", "", "Lsb3/t;", UrlParamsAndKeys.optionsParam, "selectedOption", "Lkotlin/Function1;", "", "onOptionSelected", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZZLjava/util/List;Lsb3/t;Lkotlin/jvm/functions/Function1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Z", "()Z", "d", "g", "e", PhoneLaunchActivity.TAG, "Ljava/util/List;", "()Ljava/util/List;", "Lsb3/t;", "h", "()Lsb3/t;", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i33.p0, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class SelectViewModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String label;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String errorMessage;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean enabled;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean required;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean readOnly;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Option> options;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Option selectedOption;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<Option, Unit> onOptionSelected;

    /* JADX WARN: Multi-variable type inference failed */
    public SelectViewModel(String str, String str2, boolean z14, boolean z15, boolean z16, @NotNull List<Option> options, Option option, @NotNull Function1<? super Option, Unit> onOptionSelected) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(onOptionSelected, "onOptionSelected");
        this.label = str;
        this.errorMessage = str2;
        this.enabled = z14;
        this.required = z15;
        this.readOnly = z16;
        this.options = options;
        this.selectedOption = option;
        this.onOptionSelected = onOptionSelected;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* renamed from: b, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: c, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    /* renamed from: d */
    public final Function1<Option, Unit> m99748d() {
        return this.onOptionSelected;
    }

    @NotNull
    /* renamed from: e */
    public final List<Option> m99749e() {
        return this.options;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectViewModel)) {
            return false;
        }
        SelectViewModel selectViewModel = (SelectViewModel) other;
        return Intrinsics.m123810e(this.label, selectViewModel.label) && Intrinsics.m123810e(this.errorMessage, selectViewModel.errorMessage) && this.enabled == selectViewModel.enabled && this.required == selectViewModel.required && this.readOnly == selectViewModel.readOnly && Intrinsics.m123810e(this.options, selectViewModel.options) && Intrinsics.m123810e(this.selectedOption, selectViewModel.selectedOption) && Intrinsics.m123810e(this.onOptionSelected, selectViewModel.onOptionSelected);
    }

    /* renamed from: f, reason: from getter */
    public final boolean getReadOnly() {
        return this.readOnly;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getRequired() {
        return this.required;
    }

    /* renamed from: h, reason: from getter */
    public final Option getSelectedOption() {
        return this.selectedOption;
    }

    public int hashCode() {
        String str = this.label;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.errorMessage;
        int iHashCode2 = (((((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.required)) * 31) + Boolean.hashCode(this.readOnly)) * 31) + this.options.hashCode()) * 31;
        Option option = this.selectedOption;
        return ((iHashCode2 + (option != null ? option.hashCode() : 0)) * 31) + this.onOptionSelected.hashCode();
    }

    @NotNull
    public String toString() {
        return "SelectViewModel(label=" + this.label + ", errorMessage=" + this.errorMessage + ", enabled=" + this.enabled + ", required=" + this.required + ", readOnly=" + this.readOnly + ", options=" + this.options + ", selectedOption=" + this.selectedOption + ", onOptionSelected=" + this.onOptionSelected + ")";
    }
}
