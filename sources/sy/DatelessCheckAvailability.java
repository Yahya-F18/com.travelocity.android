package sy;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DatelessCheckAvailability.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lsy/k2;", "Lma/m0;", "Lsy/k2$a;", "checkAvailabilityButton", "<init>", "(Lsy/k2$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lsy/k2$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lsy/k2$a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.k2, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class DatelessCheckAvailability implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final CheckAvailabilityButton checkAvailabilityButton;

    /* compiled from: DatelessCheckAvailability.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lsy/k2$a;", "", "", "primary", Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.k2$a, reason: from toString */
    public static final /* data */ class CheckAvailabilityButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String primary;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String accessibility;

        public CheckAvailabilityButton(String str, String str2) {
            this.primary = str;
            this.accessibility = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: b, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckAvailabilityButton)) {
                return false;
            }
            CheckAvailabilityButton checkAvailabilityButton = (CheckAvailabilityButton) other;
            return Intrinsics.m123810e(this.primary, checkAvailabilityButton.primary) && Intrinsics.m123810e(this.accessibility, checkAvailabilityButton.accessibility);
        }

        public int hashCode() {
            String str = this.primary;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.accessibility;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CheckAvailabilityButton(primary=" + this.primary + ", accessibility=" + this.accessibility + ")";
        }
    }

    public DatelessCheckAvailability(@NotNull CheckAvailabilityButton checkAvailabilityButton) {
        Intrinsics.checkNotNullParameter(checkAvailabilityButton, "checkAvailabilityButton");
        this.checkAvailabilityButton = checkAvailabilityButton;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final CheckAvailabilityButton getCheckAvailabilityButton() {
        return this.checkAvailabilityButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DatelessCheckAvailability) && Intrinsics.m123810e(this.checkAvailabilityButton, ((DatelessCheckAvailability) other).checkAvailabilityButton);
    }

    public int hashCode() {
        return this.checkAvailabilityButton.hashCode();
    }

    @NotNull
    public String toString() {
        return "DatelessCheckAvailability(checkAvailabilityButton=" + this.checkAvailabilityButton + ")";
    }
}
