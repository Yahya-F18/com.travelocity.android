package c42;

import as.FlightsSeatMapGridDetailsFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import h42.FlightsInfoSiteErrorModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p582rp.FlightsJourneySeatMapCabinSectionsSuccessFragment;

/* compiled from: SeatDetailsModel.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lc42/b;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Lc42/b$a;", "Lc42/b$b;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c42.b */
/* loaded from: classes19.dex */
public abstract class AbstractC7502b {

    /* compiled from: SeatDetailsModel.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u0015\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lc42/b$a;", "Lc42/b;", "Las/b5;", "seatMapGridDetail", "", "cabinClass", "", "Lrp/g$d;", "analytics", "<init>", "(Las/b5;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Las/b5;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Las/b5;", "b", "Ljava/lang/String;", "Ljava/util/List;", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c42.b$a, reason: from toString */
    public static final /* data */ class SeatCellData extends AbstractC7502b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsSeatMapGridDetailsFragment seatMapGridDetail;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String cabinClass;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<FlightsJourneySeatMapCabinSectionsSuccessFragment.EgcsDisplayAnalytic> analytics;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SeatCellData(@NotNull FlightsSeatMapGridDetailsFragment seatMapGridDetail, @NotNull String cabinClass, @NotNull List<FlightsJourneySeatMapCabinSectionsSuccessFragment.EgcsDisplayAnalytic> analytics) {
            super(null);
            Intrinsics.checkNotNullParameter(seatMapGridDetail, "seatMapGridDetail");
            Intrinsics.checkNotNullParameter(cabinClass, "cabinClass");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.seatMapGridDetail = seatMapGridDetail;
            this.cabinClass = cabinClass;
            this.analytics = analytics;
        }

        @NotNull
        /* renamed from: a */
        public final List<FlightsJourneySeatMapCabinSectionsSuccessFragment.EgcsDisplayAnalytic> m31407a() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getCabinClass() {
            return this.cabinClass;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final FlightsSeatMapGridDetailsFragment getSeatMapGridDetail() {
            return this.seatMapGridDetail;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SeatCellData)) {
                return false;
            }
            SeatCellData seatCellData = (SeatCellData) other;
            return Intrinsics.m123810e(this.seatMapGridDetail, seatCellData.seatMapGridDetail) && Intrinsics.m123810e(this.cabinClass, seatCellData.cabinClass) && Intrinsics.m123810e(this.analytics, seatCellData.analytics);
        }

        public int hashCode() {
            return (((this.seatMapGridDetail.hashCode() * 31) + this.cabinClass.hashCode()) * 31) + this.analytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeatCellData(seatMapGridDetail=" + this.seatMapGridDetail + ", cabinClass=" + this.cabinClass + ", analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: SeatDetailsModel.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lc42/b$b;", "Lc42/b;", "Lh42/c;", "errorMessaging", "<init>", "(Lh42/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lh42/c;", "()Lh42/c;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c42.b$b, reason: from toString */
    public static final /* data */ class SeatCellDataFailure extends AbstractC7502b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsInfoSiteErrorModel errorMessaging;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SeatCellDataFailure(@NotNull FlightsInfoSiteErrorModel errorMessaging) {
            super(null);
            Intrinsics.checkNotNullParameter(errorMessaging, "errorMessaging");
            this.errorMessaging = errorMessaging;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsInfoSiteErrorModel getErrorMessaging() {
            return this.errorMessaging;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SeatCellDataFailure) && Intrinsics.m123810e(this.errorMessaging, ((SeatCellDataFailure) other).errorMessaging);
        }

        public int hashCode() {
            return this.errorMessaging.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeatCellDataFailure(errorMessaging=" + this.errorMessaging + ")";
        }
    }

    public /* synthetic */ AbstractC7502b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC7502b() {
    }
}
