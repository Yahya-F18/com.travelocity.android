package tv2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import u90.TripsUISaveItineraryItem;
import u90.TripsUIUnsaveItineraryItem;

/* compiled from: TripsUIMutationBookableItineraryItemPayload.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0006\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0002\n\u000b¨\u0006\f"}, m122960d2 = {"Ltv2/u0;", "", "", "tripId", "<init>", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "()Ljava/lang/String;", "b", "Ltv2/u0$a;", "Ltv2/u0$b;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tv2.u0 */
/* loaded from: classes2.dex */
public abstract class AbstractC74267u0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String tripId;

    /* compiled from: TripsUIMutationBookableItineraryItemPayload.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Ltv2/u0$a;", "Ltv2/u0;", "Lu90/i6$a;", "primer", "<init>", "(Lu90/i6$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Lu90/i6$a;", "()Lu90/i6$a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tv2.u0$a, reason: from toString */
    public static final /* data */ class Save extends AbstractC74267u0 {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUISaveItineraryItem.Primer primer;

        /* JADX WARN: Illegal instructions before constructor call */
        public Save(@NotNull TripsUISaveItineraryItem.Primer primer) {
            Intrinsics.checkNotNullParameter(primer, "primer");
            String tripId = primer.getTripsUISaveTripItemsPrimer().getTripId();
            if (tripId == null) {
                throw new IllegalStateException("tripId cannot be null when saving a bookable item");
            }
            super(tripId, null);
            this.primer = primer;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final TripsUISaveItineraryItem.Primer getPrimer() {
            return this.primer;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Save) && Intrinsics.m123810e(this.primer, ((Save) other).primer);
        }

        public int hashCode() {
            return this.primer.hashCode();
        }

        @NotNull
        public String toString() {
            return "Save(primer=" + this.primer + ")";
        }
    }

    /* compiled from: TripsUIMutationBookableItineraryItemPayload.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Ltv2/u0$b;", "Ltv2/u0;", "Lu90/t6$a;", "primer", "<init>", "(Lu90/t6$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Lu90/t6$a;", "()Lu90/t6$a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tv2.u0$b, reason: from toString */
    public static final /* data */ class Unsave extends AbstractC74267u0 {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIUnsaveItineraryItem.Primer primer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Unsave(@NotNull TripsUIUnsaveItineraryItem.Primer primer) {
            super(primer.getTripsUIUpdateTripItemTripPrimer().getTripContext().getTripsUITripContext().getFromTripId(), null);
            Intrinsics.checkNotNullParameter(primer, "primer");
            this.primer = primer;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final TripsUIUnsaveItineraryItem.Primer getPrimer() {
            return this.primer;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Unsave) && Intrinsics.m123810e(this.primer, ((Unsave) other).primer);
        }

        public int hashCode() {
            return this.primer.hashCode();
        }

        @NotNull
        public String toString() {
            return "Unsave(primer=" + this.primer + ")";
        }
    }

    public /* synthetic */ AbstractC74267u0(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    public AbstractC74267u0(String str) {
        this.tripId = str;
    }
}
