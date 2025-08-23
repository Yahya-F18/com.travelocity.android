package a62;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p584rr.FlightListingsLoadingQuery;
import uz2.EGError;

/* compiled from: FlightListingsDomainModels.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u000b\u000f\tB\u001f\b\u0004\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001e\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\t\u0010\u000e\u0082\u0001\u0003\u0010\u0011\u0012¨\u0006\u0013"}, m122960d2 = {"La62/i;", "", "", "Lcom/eg/shareduicomponents/flights/listing/search/shared/LegNumber;", FlightsConstants.LEG_NUMBER, "Lrr/b$b;", "data", "<init>", "(ILrr/b$b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "()I", "Lrr/b$b;", "()Lrr/b$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "La62/i$a;", "La62/i$b;", "La62/i$c;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a62.i */
/* loaded from: classes19.dex */
public abstract class AbstractC0304i {

    /* renamed from: a, reason: from kotlin metadata */
    public final int legNumber;

    /* renamed from: b, reason: from kotlin metadata */
    public final FlightListingsLoadingQuery.Data data;

    /* compiled from: FlightListingsDomainModels.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR%\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"La62/i$a;", "La62/i;", "", "Lcom/eg/shareduicomponents/flights/listing/search/shared/LegNumber;", FlightsConstants.LEG_NUMBER, "Lrr/b$b;", "data", "", "", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "", "Luz2/b;", "egErrors", "<init>", "(ILrr/b$b;Ljava/util/Map;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "b", "d", "Lrr/b$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrr/b$b;", "e", "Ljava/util/Map;", "getExtensions", "()Ljava/util/Map;", PhoneLaunchActivity.TAG, "Ljava/util/List;", "getEgErrors", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a62.i$a, reason: from toString */
    public static final /* data */ class Error extends AbstractC0304i {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int legNumber;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final FlightListingsLoadingQuery.Data data;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Object> extensions;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final List<EGError> egErrors;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(int i14, FlightListingsLoadingQuery.Data data, @NotNull Map<String, ? extends Object> extensions, List<EGError> list) {
            super(i14, data, null);
            Intrinsics.checkNotNullParameter(extensions, "extensions");
            this.legNumber = i14;
            this.data = data;
            this.extensions = extensions;
            this.egErrors = list;
        }

        @Override // a62.AbstractC0304i
        /* renamed from: a, reason: from getter */
        public FlightListingsLoadingQuery.Data getData() {
            return this.data;
        }

        @Override // a62.AbstractC0304i
        /* renamed from: b, reason: from getter */
        public int getLegNumber() {
            return this.legNumber;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return this.legNumber == error.legNumber && Intrinsics.m123810e(this.data, error.data) && Intrinsics.m123810e(this.extensions, error.extensions) && Intrinsics.m123810e(this.egErrors, error.egErrors);
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.legNumber) * 31;
            FlightListingsLoadingQuery.Data data = this.data;
            int iHashCode2 = (((iHashCode + (data == null ? 0 : data.hashCode())) * 31) + this.extensions.hashCode()) * 31;
            List<EGError> list = this.egErrors;
            return iHashCode2 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Error(legNumber=" + this.legNumber + ", data=" + this.data + ", extensions=" + this.extensions + ", egErrors=" + this.egErrors + ")";
        }
    }

    /* compiled from: FlightListingsDomainModels.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u0014"}, m122960d2 = {"La62/i$b;", "La62/i;", "", "Lcom/eg/shareduicomponents/flights/listing/search/shared/LegNumber;", FlightsConstants.LEG_NUMBER, "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "b", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a62.i$b, reason: from toString */
    public static final /* data */ class Loading extends AbstractC0304i {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int legNumber;

        /* JADX WARN: Multi-variable type inference failed */
        public Loading(int i14) {
            super(i14, null, 0 == true ? 1 : 0);
            this.legNumber = i14;
        }

        @Override // a62.AbstractC0304i
        /* renamed from: b, reason: from getter */
        public int getLegNumber() {
            return this.legNumber;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Loading) && this.legNumber == ((Loading) other).legNumber;
        }

        public int hashCode() {
            return Integer.hashCode(this.legNumber);
        }

        @NotNull
        public String toString() {
            return "Loading(legNumber=" + this.legNumber + ")";
        }
    }

    /* compiled from: FlightListingsDomainModels.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR%\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"La62/i$c;", "La62/i;", "", "Lcom/eg/shareduicomponents/flights/listing/search/shared/LegNumber;", FlightsConstants.LEG_NUMBER, "Lrr/b$b;", "data", "", "", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "<init>", "(ILrr/b$b;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "b", "d", "Lrr/b$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrr/b$b;", "e", "Ljava/util/Map;", "getExtensions", "()Ljava/util/Map;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a62.i$c, reason: from toString */
    public static final /* data */ class Success extends AbstractC0304i {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int legNumber;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final FlightListingsLoadingQuery.Data data;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Object> extensions;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(int i14, FlightListingsLoadingQuery.Data data, @NotNull Map<String, ? extends Object> extensions) {
            super(i14, data, null);
            Intrinsics.checkNotNullParameter(extensions, "extensions");
            this.legNumber = i14;
            this.data = data;
            this.extensions = extensions;
        }

        @Override // a62.AbstractC0304i
        /* renamed from: a, reason: from getter */
        public FlightListingsLoadingQuery.Data getData() {
            return this.data;
        }

        @Override // a62.AbstractC0304i
        /* renamed from: b, reason: from getter */
        public int getLegNumber() {
            return this.legNumber;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return this.legNumber == success.legNumber && Intrinsics.m123810e(this.data, success.data) && Intrinsics.m123810e(this.extensions, success.extensions);
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.legNumber) * 31;
            FlightListingsLoadingQuery.Data data = this.data;
            return ((iHashCode + (data == null ? 0 : data.hashCode())) * 31) + this.extensions.hashCode();
        }

        @NotNull
        public String toString() {
            return "Success(legNumber=" + this.legNumber + ", data=" + this.data + ", extensions=" + this.extensions + ")";
        }
    }

    public /* synthetic */ AbstractC0304i(int i14, FlightListingsLoadingQuery.Data data, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, data);
    }

    /* renamed from: a, reason: from getter */
    public FlightListingsLoadingQuery.Data getData() {
        return this.data;
    }

    /* renamed from: b, reason: from getter */
    public int getLegNumber() {
        return this.legNumber;
    }

    public AbstractC0304i(int i14, FlightListingsLoadingQuery.Data data) {
        this.legNumber = i14;
        this.data = data;
    }
}
