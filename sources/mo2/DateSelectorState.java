package mo2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j10.EgdsSearchFormDatePickerField;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DateSelectorState.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000f\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ0\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001b\u001a\u0004\b\u001c\u0010\r¨\u0006\u001d"}, m122960d2 = {"Lmo2/m;", "", "Lj10/f0;", "datePickerField", "", "showErrorMessage", "", "errorMessage", "<init>", "(Lj10/f0;ZLjava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lj10/f0;ZLjava/lang/String;)Lmo2/m;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lj10/f0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lj10/f0;", "b", "Z", "e", "()Z", "Ljava/lang/String;", "d", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mo2.m, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class DateSelectorState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EgdsSearchFormDatePickerField datePickerField;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean showErrorMessage;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String errorMessage;

    public DateSelectorState() {
        this(null, false, null, 7, null);
    }

    /* renamed from: b */
    public static /* synthetic */ DateSelectorState m165515b(DateSelectorState dateSelectorState, EgdsSearchFormDatePickerField egdsSearchFormDatePickerField, boolean z14, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            egdsSearchFormDatePickerField = dateSelectorState.datePickerField;
        }
        if ((i14 & 2) != 0) {
            z14 = dateSelectorState.showErrorMessage;
        }
        if ((i14 & 4) != 0) {
            str = dateSelectorState.errorMessage;
        }
        return dateSelectorState.m165516a(egdsSearchFormDatePickerField, z14, str);
    }

    @NotNull
    /* renamed from: a */
    public final DateSelectorState m165516a(EgdsSearchFormDatePickerField datePickerField, boolean showErrorMessage, @NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        return new DateSelectorState(datePickerField, showErrorMessage, errorMessage);
    }

    /* renamed from: c, reason: from getter */
    public final EgdsSearchFormDatePickerField getDatePickerField() {
        return this.datePickerField;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getShowErrorMessage() {
        return this.showErrorMessage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DateSelectorState)) {
            return false;
        }
        DateSelectorState dateSelectorState = (DateSelectorState) other;
        return Intrinsics.m123810e(this.datePickerField, dateSelectorState.datePickerField) && this.showErrorMessage == dateSelectorState.showErrorMessage && Intrinsics.m123810e(this.errorMessage, dateSelectorState.errorMessage);
    }

    public int hashCode() {
        EgdsSearchFormDatePickerField egdsSearchFormDatePickerField = this.datePickerField;
        return ((((egdsSearchFormDatePickerField == null ? 0 : egdsSearchFormDatePickerField.hashCode()) * 31) + Boolean.hashCode(this.showErrorMessage)) * 31) + this.errorMessage.hashCode();
    }

    @NotNull
    public String toString() {
        return "DateSelectorState(datePickerField=" + this.datePickerField + ", showErrorMessage=" + this.showErrorMessage + ", errorMessage=" + this.errorMessage + ")";
    }

    public DateSelectorState(EgdsSearchFormDatePickerField egdsSearchFormDatePickerField, boolean z14, @NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.datePickerField = egdsSearchFormDatePickerField;
        this.showErrorMessage = z14;
        this.errorMessage = errorMessage;
    }

    public /* synthetic */ DateSelectorState(EgdsSearchFormDatePickerField egdsSearchFormDatePickerField, boolean z14, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : egdsSearchFormDatePickerField, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? "" : str);
    }
}
