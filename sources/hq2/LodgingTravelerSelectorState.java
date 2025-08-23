package hq2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q10.EgdsSearchFormTravelersField;

/* compiled from: LodgingTravelerSelectorState.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000f\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ0\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\r¨\u0006\u001d"}, m122960d2 = {"Lhq2/t;", "", "Lq10/k1;", "travelerSelectorField", "", "showErrorMessage", "", "errorMessage", "<init>", "(Lq10/k1;ZLjava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lq10/k1;ZLjava/lang/String;)Lhq2/t;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lq10/k1;", "e", "()Lq10/k1;", "b", "Z", "d", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hq2.t, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class LodgingTravelerSelectorState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EgdsSearchFormTravelersField travelerSelectorField;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean showErrorMessage;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String errorMessage;

    public LodgingTravelerSelectorState() {
        this(null, false, null, 7, null);
    }

    /* renamed from: b */
    public static /* synthetic */ LodgingTravelerSelectorState m97111b(LodgingTravelerSelectorState lodgingTravelerSelectorState, EgdsSearchFormTravelersField egdsSearchFormTravelersField, boolean z14, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            egdsSearchFormTravelersField = lodgingTravelerSelectorState.travelerSelectorField;
        }
        if ((i14 & 2) != 0) {
            z14 = lodgingTravelerSelectorState.showErrorMessage;
        }
        if ((i14 & 4) != 0) {
            str = lodgingTravelerSelectorState.errorMessage;
        }
        return lodgingTravelerSelectorState.m97112a(egdsSearchFormTravelersField, z14, str);
    }

    @NotNull
    /* renamed from: a */
    public final LodgingTravelerSelectorState m97112a(EgdsSearchFormTravelersField travelerSelectorField, boolean showErrorMessage, @NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        return new LodgingTravelerSelectorState(travelerSelectorField, showErrorMessage, errorMessage);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getShowErrorMessage() {
        return this.showErrorMessage;
    }

    /* renamed from: e, reason: from getter */
    public final EgdsSearchFormTravelersField getTravelerSelectorField() {
        return this.travelerSelectorField;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingTravelerSelectorState)) {
            return false;
        }
        LodgingTravelerSelectorState lodgingTravelerSelectorState = (LodgingTravelerSelectorState) other;
        return Intrinsics.m123810e(this.travelerSelectorField, lodgingTravelerSelectorState.travelerSelectorField) && this.showErrorMessage == lodgingTravelerSelectorState.showErrorMessage && Intrinsics.m123810e(this.errorMessage, lodgingTravelerSelectorState.errorMessage);
    }

    public int hashCode() {
        EgdsSearchFormTravelersField egdsSearchFormTravelersField = this.travelerSelectorField;
        return ((((egdsSearchFormTravelersField == null ? 0 : egdsSearchFormTravelersField.hashCode()) * 31) + Boolean.hashCode(this.showErrorMessage)) * 31) + this.errorMessage.hashCode();
    }

    @NotNull
    public String toString() {
        return "LodgingTravelerSelectorState(travelerSelectorField=" + this.travelerSelectorField + ", showErrorMessage=" + this.showErrorMessage + ", errorMessage=" + this.errorMessage + ")";
    }

    public LodgingTravelerSelectorState(EgdsSearchFormTravelersField egdsSearchFormTravelersField, boolean z14, @NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.travelerSelectorField = egdsSearchFormTravelersField;
        this.showErrorMessage = z14;
        this.errorMessage = errorMessage;
    }

    public /* synthetic */ LodgingTravelerSelectorState(EgdsSearchFormTravelersField egdsSearchFormTravelersField, boolean z14, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : egdsSearchFormTravelersField, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? "" : str);
    }
}
