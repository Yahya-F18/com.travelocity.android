package w32;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cr.FlightsAncillaryBagUpdateMutation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BagDetailsUpdateResult.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lw32/e;", "", "<init>", "()V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lw32/e$a;", "Lw32/e$b;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w32.e */
/* loaded from: classes19.dex */
public abstract class AbstractC78813e {

    /* compiled from: BagDetailsUpdateResult.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lw32/e$a;", "Lw32/e;", "", GrowthMobileProviderImpl.MESSAGE, "", "Lcr/c$c;", "egcsDisplayAnalytics", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getMessage", "b", "Ljava/util/List;", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w32.e$a, reason: from toString */
    public static final /* data */ class Error extends AbstractC78813e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String message;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<FlightsAncillaryBagUpdateMutation.EgcsDisplayAnalytic> egcsDisplayAnalytics;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(@NotNull String message, List<FlightsAncillaryBagUpdateMutation.EgcsDisplayAnalytic> list) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
            this.egcsDisplayAnalytics = list;
        }

        /* renamed from: a */
        public final List<FlightsAncillaryBagUpdateMutation.EgcsDisplayAnalytic> m247485a() {
            return this.egcsDisplayAnalytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.m123810e(this.message, error.message) && Intrinsics.m123810e(this.egcsDisplayAnalytics, error.egcsDisplayAnalytics);
        }

        public int hashCode() {
            int iHashCode = this.message.hashCode() * 31;
            List<FlightsAncillaryBagUpdateMutation.EgcsDisplayAnalytic> list = this.egcsDisplayAnalytics;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        @NotNull
        public String toString() {
            return "Error(message=" + this.message + ", egcsDisplayAnalytics=" + this.egcsDisplayAnalytics + ")";
        }
    }

    /* compiled from: BagDetailsUpdateResult.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\b¨\u0006\u0015"}, m122960d2 = {"Lw32/e$b;", "Lw32/e;", "", "ancillaryId", "toast", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getAncillaryId", "b", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w32.e$b, reason: from toString */
    public static final /* data */ class Success extends AbstractC78813e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String ancillaryId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String toast;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@NotNull String ancillaryId, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(ancillaryId, "ancillaryId");
            this.ancillaryId = ancillaryId;
            this.toast = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getToast() {
            return this.toast;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.m123810e(this.ancillaryId, success.ancillaryId) && Intrinsics.m123810e(this.toast, success.toast);
        }

        public int hashCode() {
            int iHashCode = this.ancillaryId.hashCode() * 31;
            String str = this.toast;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Success(ancillaryId=" + this.ancillaryId + ", toast=" + this.toast + ")";
        }
    }

    public /* synthetic */ AbstractC78813e(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC78813e() {
    }
}
