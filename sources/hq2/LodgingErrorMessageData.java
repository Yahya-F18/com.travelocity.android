package hq2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j10.EgdsSearchFormDatePickerField;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import n10.EgdsSearchFormLocationField;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingValidationData.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0016\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b\u001c\u0010!¨\u0006\""}, m122960d2 = {"Lhq2/c;", "", "Ln10/a;", "location", "Lj10/f0;", "datePicker", "Lhq2/v;", "softPackages", "Lhq2/d;", "lodgingErrorType", "<init>", "(Ln10/a;Lj10/f0;Lhq2/v;Lhq2/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln10/a;", "b", "()Ln10/a;", "Lj10/f0;", "()Lj10/f0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lhq2/v;", "d", "()Lhq2/v;", "Lhq2/d;", "()Lhq2/d;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hq2.c, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class LodgingErrorMessageData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EgdsSearchFormLocationField location;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EgdsSearchFormDatePickerField datePicker;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final SoftPackagesState softPackages;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final EnumC32725d lodgingErrorType;

    public LodgingErrorMessageData(EgdsSearchFormLocationField egdsSearchFormLocationField, EgdsSearchFormDatePickerField egdsSearchFormDatePickerField, SoftPackagesState softPackagesState, EnumC32725d enumC32725d) {
        this.location = egdsSearchFormLocationField;
        this.datePicker = egdsSearchFormDatePickerField;
        this.softPackages = softPackagesState;
        this.lodgingErrorType = enumC32725d;
    }

    /* renamed from: a, reason: from getter */
    public final EgdsSearchFormDatePickerField getDatePicker() {
        return this.datePicker;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsSearchFormLocationField getLocation() {
        return this.location;
    }

    /* renamed from: c, reason: from getter */
    public final EnumC32725d getLodgingErrorType() {
        return this.lodgingErrorType;
    }

    /* renamed from: d, reason: from getter */
    public final SoftPackagesState getSoftPackages() {
        return this.softPackages;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingErrorMessageData)) {
            return false;
        }
        LodgingErrorMessageData lodgingErrorMessageData = (LodgingErrorMessageData) other;
        return Intrinsics.m123810e(this.location, lodgingErrorMessageData.location) && Intrinsics.m123810e(this.datePicker, lodgingErrorMessageData.datePicker) && Intrinsics.m123810e(this.softPackages, lodgingErrorMessageData.softPackages) && this.lodgingErrorType == lodgingErrorMessageData.lodgingErrorType;
    }

    public int hashCode() {
        EgdsSearchFormLocationField egdsSearchFormLocationField = this.location;
        int iHashCode = (egdsSearchFormLocationField == null ? 0 : egdsSearchFormLocationField.hashCode()) * 31;
        EgdsSearchFormDatePickerField egdsSearchFormDatePickerField = this.datePicker;
        int iHashCode2 = (iHashCode + (egdsSearchFormDatePickerField == null ? 0 : egdsSearchFormDatePickerField.hashCode())) * 31;
        SoftPackagesState softPackagesState = this.softPackages;
        int iHashCode3 = (iHashCode2 + (softPackagesState == null ? 0 : softPackagesState.hashCode())) * 31;
        EnumC32725d enumC32725d = this.lodgingErrorType;
        return iHashCode3 + (enumC32725d != null ? enumC32725d.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LodgingErrorMessageData(location=" + this.location + ", datePicker=" + this.datePicker + ", softPackages=" + this.softPackages + ", lodgingErrorType=" + this.lodgingErrorType + ")";
    }
}
