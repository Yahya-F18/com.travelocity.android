package lq2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j10.EgdsSearchFormDatePickerField;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicCheckBoxFragment;

/* compiled from: PartialStayState.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0016\b\u0081\b\u0018\u00002\u00020\u0001BI\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJR\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001f\u001a\u0004\b \u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010\u001f\u001a\u0004\b!\u0010\u0011¨\u0006("}, m122960d2 = {"Llq2/s;", "", "Lj10/f0;", "datePickerField", "Lq10/a;", "partialStayCheckBox", "", "partialStayErrorMessageHolder", "", "isPartialStayChecked", "showErrorMessage", "errorMessage", "<init>", "(Lj10/f0;Lq10/a;Ljava/lang/String;Ljava/lang/Boolean;ZLjava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lj10/f0;Lq10/a;Ljava/lang/String;Ljava/lang/Boolean;ZLjava/lang/String;)Llq2/s;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lj10/f0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lj10/f0;", "b", "Lq10/a;", "e", "()Lq10/a;", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "d", "Ljava/lang/Boolean;", "h", "()Ljava/lang/Boolean;", "Z", "g", "()Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq2.s, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class PartialStayState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EgdsSearchFormDatePickerField datePickerField;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EGDSBasicCheckBoxFragment partialStayCheckBox;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String partialStayErrorMessageHolder;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Boolean isPartialStayChecked;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean showErrorMessage;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String errorMessage;

    public PartialStayState() {
        this(null, null, null, null, false, null, 63, null);
    }

    /* renamed from: b */
    public static /* synthetic */ PartialStayState m142333b(PartialStayState partialStayState, EgdsSearchFormDatePickerField egdsSearchFormDatePickerField, EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment, String str, Boolean bool, boolean z14, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            egdsSearchFormDatePickerField = partialStayState.datePickerField;
        }
        if ((i14 & 2) != 0) {
            eGDSBasicCheckBoxFragment = partialStayState.partialStayCheckBox;
        }
        if ((i14 & 4) != 0) {
            str = partialStayState.partialStayErrorMessageHolder;
        }
        if ((i14 & 8) != 0) {
            bool = partialStayState.isPartialStayChecked;
        }
        if ((i14 & 16) != 0) {
            z14 = partialStayState.showErrorMessage;
        }
        if ((i14 & 32) != 0) {
            str2 = partialStayState.errorMessage;
        }
        boolean z15 = z14;
        String str3 = str2;
        return partialStayState.m142334a(egdsSearchFormDatePickerField, eGDSBasicCheckBoxFragment, str, bool, z15, str3);
    }

    @NotNull
    /* renamed from: a */
    public final PartialStayState m142334a(EgdsSearchFormDatePickerField datePickerField, EGDSBasicCheckBoxFragment partialStayCheckBox, @NotNull String partialStayErrorMessageHolder, Boolean isPartialStayChecked, boolean showErrorMessage, @NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(partialStayErrorMessageHolder, "partialStayErrorMessageHolder");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        return new PartialStayState(datePickerField, partialStayCheckBox, partialStayErrorMessageHolder, isPartialStayChecked, showErrorMessage, errorMessage);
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
    public final EGDSBasicCheckBoxFragment getPartialStayCheckBox() {
        return this.partialStayCheckBox;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartialStayState)) {
            return false;
        }
        PartialStayState partialStayState = (PartialStayState) other;
        return Intrinsics.m123810e(this.datePickerField, partialStayState.datePickerField) && Intrinsics.m123810e(this.partialStayCheckBox, partialStayState.partialStayCheckBox) && Intrinsics.m123810e(this.partialStayErrorMessageHolder, partialStayState.partialStayErrorMessageHolder) && Intrinsics.m123810e(this.isPartialStayChecked, partialStayState.isPartialStayChecked) && this.showErrorMessage == partialStayState.showErrorMessage && Intrinsics.m123810e(this.errorMessage, partialStayState.errorMessage);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getPartialStayErrorMessageHolder() {
        return this.partialStayErrorMessageHolder;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getShowErrorMessage() {
        return this.showErrorMessage;
    }

    /* renamed from: h, reason: from getter */
    public final Boolean getIsPartialStayChecked() {
        return this.isPartialStayChecked;
    }

    public int hashCode() {
        EgdsSearchFormDatePickerField egdsSearchFormDatePickerField = this.datePickerField;
        int iHashCode = (egdsSearchFormDatePickerField == null ? 0 : egdsSearchFormDatePickerField.hashCode()) * 31;
        EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment = this.partialStayCheckBox;
        int iHashCode2 = (((iHashCode + (eGDSBasicCheckBoxFragment == null ? 0 : eGDSBasicCheckBoxFragment.hashCode())) * 31) + this.partialStayErrorMessageHolder.hashCode()) * 31;
        Boolean bool = this.isPartialStayChecked;
        return ((((iHashCode2 + (bool != null ? bool.hashCode() : 0)) * 31) + Boolean.hashCode(this.showErrorMessage)) * 31) + this.errorMessage.hashCode();
    }

    @NotNull
    public String toString() {
        return "PartialStayState(datePickerField=" + this.datePickerField + ", partialStayCheckBox=" + this.partialStayCheckBox + ", partialStayErrorMessageHolder=" + this.partialStayErrorMessageHolder + ", isPartialStayChecked=" + this.isPartialStayChecked + ", showErrorMessage=" + this.showErrorMessage + ", errorMessage=" + this.errorMessage + ")";
    }

    public PartialStayState(EgdsSearchFormDatePickerField egdsSearchFormDatePickerField, EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment, @NotNull String partialStayErrorMessageHolder, Boolean bool, boolean z14, @NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(partialStayErrorMessageHolder, "partialStayErrorMessageHolder");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.datePickerField = egdsSearchFormDatePickerField;
        this.partialStayCheckBox = eGDSBasicCheckBoxFragment;
        this.partialStayErrorMessageHolder = partialStayErrorMessageHolder;
        this.isPartialStayChecked = bool;
        this.showErrorMessage = z14;
        this.errorMessage = errorMessage;
    }

    public /* synthetic */ PartialStayState(EgdsSearchFormDatePickerField egdsSearchFormDatePickerField, EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment, String str, Boolean bool, boolean z14, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : egdsSearchFormDatePickerField, (i14 & 2) != 0 ? null : eGDSBasicCheckBoxFragment, (i14 & 4) != 0 ? "" : str, (i14 & 8) != 0 ? null : bool, (i14 & 16) != 0 ? false : z14, (i14 & 32) != 0 ? "" : str2);
    }
}
