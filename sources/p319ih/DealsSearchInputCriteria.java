package p319ih;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.fp3;
import org.jetbrains.annotations.NotNull;

/* compiled from: DealsSearchInputCriteria.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0013\u0015B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lih/k1;", "Lma/m0;", "Lih/k1$a;", Constants.PRODUCT_FLIGHT, "<init>", "(Lih/k1$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lih/k1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lih/k1$a;", "b", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ih.k1, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class DealsSearchInputCriteria implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Flight flight;

    /* compiled from: DealsSearchInputCriteria.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lih/k1$a;", "", "", "originAirportCode", "", "Lih/k1$b;", "travelers", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ih.k1$a, reason: from toString */
    public static final /* data */ class Flight {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String originAirportCode;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Traveler> travelers;

        public Flight(String str, @NotNull List<Traveler> travelers) {
            Intrinsics.checkNotNullParameter(travelers, "travelers");
            this.originAirportCode = str;
            this.travelers = travelers;
        }

        /* renamed from: a, reason: from getter */
        public final String getOriginAirportCode() {
            return this.originAirportCode;
        }

        @NotNull
        /* renamed from: b */
        public final List<Traveler> m102944b() {
            return this.travelers;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Flight)) {
                return false;
            }
            Flight flight = (Flight) other;
            return Intrinsics.m123810e(this.originAirportCode, flight.originAirportCode) && Intrinsics.m123810e(this.travelers, flight.travelers);
        }

        public int hashCode() {
            String str = this.originAirportCode;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.travelers.hashCode();
        }

        @NotNull
        public String toString() {
            return "Flight(originAirportCode=" + this.originAirportCode + ", travelers=" + this.travelers + ")";
        }
    }

    /* compiled from: DealsSearchInputCriteria.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lih/k1$b;", "", "Lmd0/fp3;", "type", "", "age", "<init>", "(Lmd0/fp3;Ljava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/fp3;", "b", "()Lmd0/fp3;", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ih.k1$b, reason: from toString */
    public static final /* data */ class Traveler {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final fp3 type;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Integer age;

        public Traveler(@NotNull fp3 type, Integer num) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
            this.age = num;
        }

        /* renamed from: a, reason: from getter */
        public final Integer getAge() {
            return this.age;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final fp3 getType() {
            return this.type;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Traveler)) {
                return false;
            }
            Traveler traveler = (Traveler) other;
            return this.type == traveler.type && Intrinsics.m123810e(this.age, traveler.age);
        }

        public int hashCode() {
            int iHashCode = this.type.hashCode() * 31;
            Integer num = this.age;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        @NotNull
        public String toString() {
            return "Traveler(type=" + this.type + ", age=" + this.age + ")";
        }
    }

    public DealsSearchInputCriteria(Flight flight) {
        this.flight = flight;
    }

    /* renamed from: a, reason: from getter */
    public final Flight getFlight() {
        return this.flight;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DealsSearchInputCriteria) && Intrinsics.m123810e(this.flight, ((DealsSearchInputCriteria) other).flight);
    }

    public int hashCode() {
        Flight flight = this.flight;
        if (flight == null) {
            return 0;
        }
        return flight.hashCode();
    }

    @NotNull
    public String toString() {
        return "DealsSearchInputCriteria(flight=" + this.flight + ")";
    }
}
