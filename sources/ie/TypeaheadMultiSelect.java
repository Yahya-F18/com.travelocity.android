package ie;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeaheadMultiSelect.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001e\u0010\u000b¨\u0006\u001f"}, m122960d2 = {"Lie/y0;", "Lma/m0;", "", "selectedItemHeading", "", "isMultiLocation", "showPills", "clearAllText", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", PhoneLaunchActivity.TAG, "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ie.y0, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class TypeaheadMultiSelect implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String selectedItemHeading;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Boolean isMultiLocation;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean showPills;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String clearAllText;

    public TypeaheadMultiSelect(String str, Boolean bool, boolean z14, String str2) {
        this.selectedItemHeading = str;
        this.isMultiLocation = bool;
        this.showPills = z14;
        this.clearAllText = str2;
    }

    /* renamed from: a, reason: from getter */
    public final String getClearAllText() {
        return this.clearAllText;
    }

    /* renamed from: b, reason: from getter */
    public final String getSelectedItemHeading() {
        return this.selectedItemHeading;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getShowPills() {
        return this.showPills;
    }

    /* renamed from: d, reason: from getter */
    public final Boolean getIsMultiLocation() {
        return this.isMultiLocation;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TypeaheadMultiSelect)) {
            return false;
        }
        TypeaheadMultiSelect typeaheadMultiSelect = (TypeaheadMultiSelect) other;
        return Intrinsics.m123810e(this.selectedItemHeading, typeaheadMultiSelect.selectedItemHeading) && Intrinsics.m123810e(this.isMultiLocation, typeaheadMultiSelect.isMultiLocation) && this.showPills == typeaheadMultiSelect.showPills && Intrinsics.m123810e(this.clearAllText, typeaheadMultiSelect.clearAllText);
    }

    public int hashCode() {
        String str = this.selectedItemHeading;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isMultiLocation;
        int iHashCode2 = (((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + Boolean.hashCode(this.showPills)) * 31;
        String str2 = this.clearAllText;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TypeaheadMultiSelect(selectedItemHeading=" + this.selectedItemHeading + ", isMultiLocation=" + this.isMultiLocation + ", showPills=" + this.showPills + ", clearAllText=" + this.clearAllText + ")";
    }
}
