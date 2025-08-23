package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.ef3;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingShoppingActionTriggerFragment.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lre/bd;", "Lma/m0;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "actionId", "Lmd0/ef3;", "triggerType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/ef3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, "Lmd0/ef3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/ef3;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.bd, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class BookingServicingShoppingActionTriggerFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String actionId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ef3 triggerType;

    public BookingServicingShoppingActionTriggerFragment(String str, @NotNull String actionId, ef3 ef3Var) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        this.accessibility = str;
        this.actionId = actionId;
        this.triggerType = ef3Var;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getActionId() {
        return this.actionId;
    }

    /* renamed from: c, reason: from getter */
    public final ef3 getTriggerType() {
        return this.triggerType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingShoppingActionTriggerFragment)) {
            return false;
        }
        BookingServicingShoppingActionTriggerFragment bookingServicingShoppingActionTriggerFragment = (BookingServicingShoppingActionTriggerFragment) other;
        return Intrinsics.m123810e(this.accessibility, bookingServicingShoppingActionTriggerFragment.accessibility) && Intrinsics.m123810e(this.actionId, bookingServicingShoppingActionTriggerFragment.actionId) && this.triggerType == bookingServicingShoppingActionTriggerFragment.triggerType;
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.actionId.hashCode()) * 31;
        ef3 ef3Var = this.triggerType;
        return iHashCode + (ef3Var != null ? ef3Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BookingServicingShoppingActionTriggerFragment(accessibility=" + this.accessibility + ", actionId=" + this.actionId + ", triggerType=" + this.triggerType + ")";
    }
}
