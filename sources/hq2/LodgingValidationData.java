package hq2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cp2.EnumC20426g;
import j10.EgdsSearchFormDatePickerField;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q10.EgdsSearchFormTravelersField;

/* compiled from: LodgingValidationData.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0081\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b\u001c\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b#\u0010%\u001a\u0004\b!\u0010&¨\u0006'"}, m122960d2 = {"Lhq2/u;", "", "Lhq2/h;", "locationState", "Lj10/f0;", "datePicker", "Lcp2/g;", "flexibleDatesMode", "Lq10/k1;", "travelerSelectorField", "Lhq2/v;", "softPackages", "<init>", "(Lhq2/h;Lj10/f0;Lcp2/g;Lq10/k1;Lhq2/v;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lhq2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lhq2/h;", "b", "Lj10/f0;", "()Lj10/f0;", "Lcp2/g;", "()Lcp2/g;", "d", "Lq10/k1;", "e", "()Lq10/k1;", "Lhq2/v;", "()Lhq2/v;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hq2.u, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class LodgingValidationData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final LodgingLocationState locationState;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EgdsSearchFormDatePickerField datePicker;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EnumC20426g flexibleDatesMode;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final EgdsSearchFormTravelersField travelerSelectorField;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final SoftPackagesState softPackages;

    public LodgingValidationData(LodgingLocationState lodgingLocationState, EgdsSearchFormDatePickerField egdsSearchFormDatePickerField, EnumC20426g enumC20426g, EgdsSearchFormTravelersField egdsSearchFormTravelersField, SoftPackagesState softPackagesState) {
        this.locationState = lodgingLocationState;
        this.datePicker = egdsSearchFormDatePickerField;
        this.flexibleDatesMode = enumC20426g;
        this.travelerSelectorField = egdsSearchFormTravelersField;
        this.softPackages = softPackagesState;
    }

    /* renamed from: a, reason: from getter */
    public final EgdsSearchFormDatePickerField getDatePicker() {
        return this.datePicker;
    }

    /* renamed from: b, reason: from getter */
    public final EnumC20426g getFlexibleDatesMode() {
        return this.flexibleDatesMode;
    }

    /* renamed from: c, reason: from getter */
    public final LodgingLocationState getLocationState() {
        return this.locationState;
    }

    /* renamed from: d, reason: from getter */
    public final SoftPackagesState getSoftPackages() {
        return this.softPackages;
    }

    /* renamed from: e, reason: from getter */
    public final EgdsSearchFormTravelersField getTravelerSelectorField() {
        return this.travelerSelectorField;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingValidationData)) {
            return false;
        }
        LodgingValidationData lodgingValidationData = (LodgingValidationData) other;
        return Intrinsics.m123810e(this.locationState, lodgingValidationData.locationState) && Intrinsics.m123810e(this.datePicker, lodgingValidationData.datePicker) && this.flexibleDatesMode == lodgingValidationData.flexibleDatesMode && Intrinsics.m123810e(this.travelerSelectorField, lodgingValidationData.travelerSelectorField) && Intrinsics.m123810e(this.softPackages, lodgingValidationData.softPackages);
    }

    public int hashCode() {
        LodgingLocationState lodgingLocationState = this.locationState;
        int iHashCode = (lodgingLocationState == null ? 0 : lodgingLocationState.hashCode()) * 31;
        EgdsSearchFormDatePickerField egdsSearchFormDatePickerField = this.datePicker;
        int iHashCode2 = (iHashCode + (egdsSearchFormDatePickerField == null ? 0 : egdsSearchFormDatePickerField.hashCode())) * 31;
        EnumC20426g enumC20426g = this.flexibleDatesMode;
        int iHashCode3 = (iHashCode2 + (enumC20426g == null ? 0 : enumC20426g.hashCode())) * 31;
        EgdsSearchFormTravelersField egdsSearchFormTravelersField = this.travelerSelectorField;
        int iHashCode4 = (iHashCode3 + (egdsSearchFormTravelersField == null ? 0 : egdsSearchFormTravelersField.hashCode())) * 31;
        SoftPackagesState softPackagesState = this.softPackages;
        return iHashCode4 + (softPackagesState != null ? softPackagesState.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LodgingValidationData(locationState=" + this.locationState + ", datePicker=" + this.datePicker + ", flexibleDatesMode=" + this.flexibleDatesMode + ", travelerSelectorField=" + this.travelerSelectorField + ", softPackages=" + this.softPackages + ")";
    }
}
