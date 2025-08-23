package nn1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoyaltySaveYourWayViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0010\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lnn1/t1;", "", "", "isLoading", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "<init>", "(Ljava/lang/Boolean;Ljava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Boolean;", "b", "()Ljava/lang/Boolean;", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nn1.t1, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class LoyaltySaveYourWayUIState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Boolean isLoading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Integer index;

    /* JADX WARN: Multi-variable type inference failed */
    public LoyaltySaveYourWayUIState() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a, reason: from getter */
    public final Integer getIndex() {
        return this.index;
    }

    /* renamed from: b, reason: from getter */
    public final Boolean getIsLoading() {
        return this.isLoading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoyaltySaveYourWayUIState)) {
            return false;
        }
        LoyaltySaveYourWayUIState loyaltySaveYourWayUIState = (LoyaltySaveYourWayUIState) other;
        return Intrinsics.m123810e(this.isLoading, loyaltySaveYourWayUIState.isLoading) && Intrinsics.m123810e(this.index, loyaltySaveYourWayUIState.index);
    }

    public int hashCode() {
        Boolean bool = this.isLoading;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.index;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LoyaltySaveYourWayUIState(isLoading=" + this.isLoading + ", index=" + this.index + ")";
    }

    public LoyaltySaveYourWayUIState(Boolean bool, Integer num) {
        this.isLoading = bool;
        this.index = num;
    }

    public /* synthetic */ LoyaltySaveYourWayUIState(Boolean bool, Integer num, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : bool, (i14 & 2) != 0 ? null : num);
    }
}
