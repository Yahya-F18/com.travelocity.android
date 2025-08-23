package kb2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import za2.AbstractC86999s;

/* compiled from: TripsValidatedInputVM.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0011\b\u0081\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0018\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b \u0010\u000f¨\u0006!"}, m122960d2 = {"Lkb2/j1;", "", "", "egdsElementId", PillElement.JSON_PROPERTY_LABEL, "placeholder", "", "required", "", "Lza2/s;", "validations", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Z", "()Z", "e", "Ljava/util/List;", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.j1, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TripsMultiLineInputVM {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String egdsElementId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String label;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String placeholder;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean required;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<AbstractC86999s> validations;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String value;

    /* JADX WARN: Multi-variable type inference failed */
    public TripsMultiLineInputVM(@NotNull String egdsElementId, String str, String str2, boolean z14, List<? extends AbstractC86999s> list, String str3) {
        Intrinsics.checkNotNullParameter(egdsElementId, "egdsElementId");
        this.egdsElementId = egdsElementId;
        this.label = str;
        this.placeholder = str2;
        this.required = z14;
        this.validations = list;
        this.value = str3;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    /* renamed from: b, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: c, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getRequired() {
        return this.required;
    }

    /* renamed from: e */
    public final List<AbstractC86999s> m116714e() {
        return this.validations;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsMultiLineInputVM)) {
            return false;
        }
        TripsMultiLineInputVM tripsMultiLineInputVM = (TripsMultiLineInputVM) other;
        return Intrinsics.m123810e(this.egdsElementId, tripsMultiLineInputVM.egdsElementId) && Intrinsics.m123810e(this.label, tripsMultiLineInputVM.label) && Intrinsics.m123810e(this.placeholder, tripsMultiLineInputVM.placeholder) && this.required == tripsMultiLineInputVM.required && Intrinsics.m123810e(this.validations, tripsMultiLineInputVM.validations) && Intrinsics.m123810e(this.value, tripsMultiLineInputVM.value);
    }

    /* renamed from: f, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = this.egdsElementId.hashCode() * 31;
        String str = this.label;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.placeholder;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.required)) * 31;
        List<AbstractC86999s> list = this.validations;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.value;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsMultiLineInputVM(egdsElementId=" + this.egdsElementId + ", label=" + this.label + ", placeholder=" + this.placeholder + ", required=" + this.required + ", validations=" + this.validations + ", value=" + this.value + ")";
    }
}
