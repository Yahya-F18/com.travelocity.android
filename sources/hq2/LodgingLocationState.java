package hq2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n10.EgdsSearchFormLocationField;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingLocationState.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0013\b\u0081\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJH\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0010R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010!\u001a\u0004\b\u001e\u0010#¨\u0006$"}, m122960d2 = {"Lhq2/h;", "", "Ln10/a;", "locationField", "", "showErrorMessage", "", "errorMessage", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "suggestion", "deviceLocationSuggestion", "<init>", "(Ln10/a;ZLjava/lang/String;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln10/a;ZLjava/lang/String;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;)Lhq2/h;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ln10/a;", "e", "()Ln10/a;", "b", "Z", PhoneLaunchActivity.TAG, "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "g", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hq2.h, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class LodgingLocationState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EgdsSearchFormLocationField locationField;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean showErrorMessage;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String errorMessage;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final SuggestionV4 suggestion;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final SuggestionV4 deviceLocationSuggestion;

    public LodgingLocationState() {
        this(null, false, null, null, null, 31, null);
    }

    /* renamed from: b */
    public static /* synthetic */ LodgingLocationState m96981b(LodgingLocationState lodgingLocationState, EgdsSearchFormLocationField egdsSearchFormLocationField, boolean z14, String str, SuggestionV4 suggestionV4, SuggestionV4 suggestionV42, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            egdsSearchFormLocationField = lodgingLocationState.locationField;
        }
        if ((i14 & 2) != 0) {
            z14 = lodgingLocationState.showErrorMessage;
        }
        if ((i14 & 4) != 0) {
            str = lodgingLocationState.errorMessage;
        }
        if ((i14 & 8) != 0) {
            suggestionV4 = lodgingLocationState.suggestion;
        }
        if ((i14 & 16) != 0) {
            suggestionV42 = lodgingLocationState.deviceLocationSuggestion;
        }
        SuggestionV4 suggestionV43 = suggestionV42;
        String str2 = str;
        return lodgingLocationState.m96982a(egdsSearchFormLocationField, z14, str2, suggestionV4, suggestionV43);
    }

    @NotNull
    /* renamed from: a */
    public final LodgingLocationState m96982a(EgdsSearchFormLocationField locationField, boolean showErrorMessage, @NotNull String errorMessage, SuggestionV4 suggestion, SuggestionV4 deviceLocationSuggestion) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        return new LodgingLocationState(locationField, showErrorMessage, errorMessage, suggestion, deviceLocationSuggestion);
    }

    /* renamed from: c, reason: from getter */
    public final SuggestionV4 getDeviceLocationSuggestion() {
        return this.deviceLocationSuggestion;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: e, reason: from getter */
    public final EgdsSearchFormLocationField getLocationField() {
        return this.locationField;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingLocationState)) {
            return false;
        }
        LodgingLocationState lodgingLocationState = (LodgingLocationState) other;
        return Intrinsics.m123810e(this.locationField, lodgingLocationState.locationField) && this.showErrorMessage == lodgingLocationState.showErrorMessage && Intrinsics.m123810e(this.errorMessage, lodgingLocationState.errorMessage) && Intrinsics.m123810e(this.suggestion, lodgingLocationState.suggestion) && Intrinsics.m123810e(this.deviceLocationSuggestion, lodgingLocationState.deviceLocationSuggestion);
    }

    /* renamed from: f, reason: from getter */
    public final boolean getShowErrorMessage() {
        return this.showErrorMessage;
    }

    /* renamed from: g, reason: from getter */
    public final SuggestionV4 getSuggestion() {
        return this.suggestion;
    }

    public int hashCode() {
        EgdsSearchFormLocationField egdsSearchFormLocationField = this.locationField;
        int iHashCode = (((((egdsSearchFormLocationField == null ? 0 : egdsSearchFormLocationField.hashCode()) * 31) + Boolean.hashCode(this.showErrorMessage)) * 31) + this.errorMessage.hashCode()) * 31;
        SuggestionV4 suggestionV4 = this.suggestion;
        int iHashCode2 = (iHashCode + (suggestionV4 == null ? 0 : suggestionV4.hashCode())) * 31;
        SuggestionV4 suggestionV42 = this.deviceLocationSuggestion;
        return iHashCode2 + (suggestionV42 != null ? suggestionV42.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LodgingLocationState(locationField=" + this.locationField + ", showErrorMessage=" + this.showErrorMessage + ", errorMessage=" + this.errorMessage + ", suggestion=" + this.suggestion + ", deviceLocationSuggestion=" + this.deviceLocationSuggestion + ")";
    }

    public LodgingLocationState(EgdsSearchFormLocationField egdsSearchFormLocationField, boolean z14, @NotNull String errorMessage, SuggestionV4 suggestionV4, SuggestionV4 suggestionV42) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.locationField = egdsSearchFormLocationField;
        this.showErrorMessage = z14;
        this.errorMessage = errorMessage;
        this.suggestion = suggestionV4;
        this.deviceLocationSuggestion = suggestionV42;
    }

    public /* synthetic */ LodgingLocationState(EgdsSearchFormLocationField egdsSearchFormLocationField, boolean z14, String str, SuggestionV4 suggestionV4, SuggestionV4 suggestionV42, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : egdsSearchFormLocationField, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? "" : str, (i14 & 8) != 0 ? null : suggestionV4, (i14 & 16) != 0 ? null : suggestionV42);
    }
}
