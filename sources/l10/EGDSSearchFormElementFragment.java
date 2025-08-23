package l10;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j10.EgdsSearchFormDatePickerField;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import n10.EgdsSearchFormLocationField;
import org.jetbrains.annotations.NotNull;
import q10.EgdsSearchFormTravelersField;

/* compiled from: EGDSSearchFormElementFragment.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Ll10/h0;", "Lma/m0;", "", "__typename", "Ln10/a;", "egdsSearchFormLocationField", "Lj10/f0;", "egdsSearchFormDatePickerField", "Lq10/k1;", "egdsSearchFormTravelersField", "<init>", "(Ljava/lang/String;Ln10/a;Lj10/f0;Lq10/k1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Ln10/a;", "b", "()Ln10/a;", PhoneLaunchActivity.TAG, "Lj10/f0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lj10/f0;", "g", "Lq10/k1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lq10/k1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l10.h0, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class EGDSSearchFormElementFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EgdsSearchFormLocationField egdsSearchFormLocationField;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final EgdsSearchFormDatePickerField egdsSearchFormDatePickerField;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final EgdsSearchFormTravelersField egdsSearchFormTravelersField;

    public EGDSSearchFormElementFragment(@NotNull String __typename, EgdsSearchFormLocationField egdsSearchFormLocationField, EgdsSearchFormDatePickerField egdsSearchFormDatePickerField, EgdsSearchFormTravelersField egdsSearchFormTravelersField) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.egdsSearchFormLocationField = egdsSearchFormLocationField;
        this.egdsSearchFormDatePickerField = egdsSearchFormDatePickerField;
        this.egdsSearchFormTravelersField = egdsSearchFormTravelersField;
    }

    /* renamed from: a, reason: from getter */
    public final EgdsSearchFormDatePickerField getEgdsSearchFormDatePickerField() {
        return this.egdsSearchFormDatePickerField;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsSearchFormLocationField getEgdsSearchFormLocationField() {
        return this.egdsSearchFormLocationField;
    }

    /* renamed from: c, reason: from getter */
    public final EgdsSearchFormTravelersField getEgdsSearchFormTravelersField() {
        return this.egdsSearchFormTravelersField;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSSearchFormElementFragment)) {
            return false;
        }
        EGDSSearchFormElementFragment eGDSSearchFormElementFragment = (EGDSSearchFormElementFragment) other;
        return Intrinsics.m123810e(this.__typename, eGDSSearchFormElementFragment.__typename) && Intrinsics.m123810e(this.egdsSearchFormLocationField, eGDSSearchFormElementFragment.egdsSearchFormLocationField) && Intrinsics.m123810e(this.egdsSearchFormDatePickerField, eGDSSearchFormElementFragment.egdsSearchFormDatePickerField) && Intrinsics.m123810e(this.egdsSearchFormTravelersField, eGDSSearchFormElementFragment.egdsSearchFormTravelersField);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        EgdsSearchFormLocationField egdsSearchFormLocationField = this.egdsSearchFormLocationField;
        int iHashCode2 = (iHashCode + (egdsSearchFormLocationField == null ? 0 : egdsSearchFormLocationField.hashCode())) * 31;
        EgdsSearchFormDatePickerField egdsSearchFormDatePickerField = this.egdsSearchFormDatePickerField;
        int iHashCode3 = (iHashCode2 + (egdsSearchFormDatePickerField == null ? 0 : egdsSearchFormDatePickerField.hashCode())) * 31;
        EgdsSearchFormTravelersField egdsSearchFormTravelersField = this.egdsSearchFormTravelersField;
        return iHashCode3 + (egdsSearchFormTravelersField != null ? egdsSearchFormTravelersField.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EGDSSearchFormElementFragment(__typename=" + this.__typename + ", egdsSearchFormLocationField=" + this.egdsSearchFormLocationField + ", egdsSearchFormDatePickerField=" + this.egdsSearchFormDatePickerField + ", egdsSearchFormTravelersField=" + this.egdsSearchFormTravelersField + ")";
    }
}
