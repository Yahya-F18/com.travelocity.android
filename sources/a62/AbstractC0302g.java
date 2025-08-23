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
import p584rr.FlightListingsLoadedQuery;
import uz2.EGError;

/* compiled from: FlightListingsDomainModels.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0003\f\r\u000eB\u0015\b\u0004\u0012\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001e\u0010\u0005\u001a\u00060\u0003j\u0002`\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0003\u000f\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"La62/g;", "La62/l;", "Lrr/a$b;", "", "Lcom/eg/shareduicomponents/flights/listing/search/shared/LegNumber;", FlightsConstants.LEG_NUMBER, "<init>", "(I)V", "e", "I", "getLegNumber", "()I", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "La62/g$a;", "La62/g$b;", "La62/g$c;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a62.g */
/* loaded from: classes19.dex */
public abstract class AbstractC0302g extends AbstractC0307l<FlightListingsLoadedQuery.Data> {

    /* renamed from: e, reason: from kotlin metadata */
    public final int legNumber;

    /* compiled from: FlightListingsDomainModels.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001e\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R(\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006-"}, m122960d2 = {"La62/g$a;", "La62/g;", "", "Lcom/eg/shareduicomponents/flights/listing/search/shared/LegNumber;", FlightsConstants.LEG_NUMBER, "Lrr/a$b;", "data", "", "", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "", "Luz2/b;", "egErrors", "La62/c;", "sliceInfo", "<init>", "(ILrr/a$b;Ljava/util/Map;Ljava/util/List;La62/c;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PhoneLaunchActivity.TAG, "I", "getLegNumber", "g", "Lrr/a$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lrr/a$b;", "h", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "i", "Ljava/util/List;", "d", "()Ljava/util/List;", "j", "La62/c;", "e", "()La62/c;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a62.g$a, reason: from toString */
    public static final /* data */ class Error extends AbstractC0302g {

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final int legNumber;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final FlightListingsLoadedQuery.Data data;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Object> extensions;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final List<EGError> egErrors;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightListingSliceInfo sliceInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(int i14, FlightListingsLoadedQuery.Data data, @NotNull Map<String, ? extends Object> extensions, List<EGError> list, @NotNull FlightListingSliceInfo sliceInfo) {
            super(i14, null);
            Intrinsics.checkNotNullParameter(extensions, "extensions");
            Intrinsics.checkNotNullParameter(sliceInfo, "sliceInfo");
            this.legNumber = i14;
            this.data = data;
            this.extensions = extensions;
            this.egErrors = list;
            this.sliceInfo = sliceInfo;
        }

        @Override // a62.AbstractC0307l
        @NotNull
        /* renamed from: b */
        public Map<String, Object> mo866b() {
            return this.extensions;
        }

        @Override // a62.AbstractC0307l
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public FlightListingsLoadedQuery.Data mo865a() {
            return this.data;
        }

        /* renamed from: d */
        public List<EGError> m868d() {
            return this.egErrors;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final FlightListingSliceInfo getSliceInfo() {
            return this.sliceInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return this.legNumber == error.legNumber && Intrinsics.m123810e(this.data, error.data) && Intrinsics.m123810e(this.extensions, error.extensions) && Intrinsics.m123810e(this.egErrors, error.egErrors) && Intrinsics.m123810e(this.sliceInfo, error.sliceInfo);
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.legNumber) * 31;
            FlightListingsLoadedQuery.Data data = this.data;
            int iHashCode2 = (((iHashCode + (data == null ? 0 : data.hashCode())) * 31) + this.extensions.hashCode()) * 31;
            List<EGError> list = this.egErrors;
            return ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.sliceInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(legNumber=" + this.legNumber + ", data=" + this.data + ", extensions=" + this.extensions + ", egErrors=" + this.egErrors + ", sliceInfo=" + this.sliceInfo + ")";
        }
    }

    /* compiled from: FlightListingsDomainModels.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u0014"}, m122960d2 = {"La62/g$b;", "La62/g;", "", "Lcom/eg/shareduicomponents/flights/listing/search/shared/LegNumber;", FlightsConstants.LEG_NUMBER, "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PhoneLaunchActivity.TAG, "I", "getLegNumber", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a62.g$b, reason: from toString */
    public static final /* data */ class Loading extends AbstractC0302g {

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final int legNumber;

        public Loading(int i14) {
            super(i14, null);
            this.legNumber = i14;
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
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR(\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"La62/g$c;", "La62/g;", "", "Lcom/eg/shareduicomponents/flights/listing/search/shared/LegNumber;", FlightsConstants.LEG_NUMBER, "Lrr/a$b;", "data", "", "", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "La62/c;", "sliceInfo", "<init>", "(ILrr/a$b;Ljava/util/Map;La62/c;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PhoneLaunchActivity.TAG, "I", "getLegNumber", "g", "Lrr/a$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lrr/a$b;", "h", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "i", "La62/c;", "d", "()La62/c;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a62.g$c, reason: from toString */
    public static final /* data */ class Success extends AbstractC0302g {

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final int legNumber;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final FlightListingsLoadedQuery.Data data;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Object> extensions;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightListingSliceInfo sliceInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(int i14, FlightListingsLoadedQuery.Data data, @NotNull Map<String, ? extends Object> extensions, @NotNull FlightListingSliceInfo sliceInfo) {
            super(i14, null);
            Intrinsics.checkNotNullParameter(extensions, "extensions");
            Intrinsics.checkNotNullParameter(sliceInfo, "sliceInfo");
            this.legNumber = i14;
            this.data = data;
            this.extensions = extensions;
            this.sliceInfo = sliceInfo;
        }

        @Override // a62.AbstractC0307l
        @NotNull
        /* renamed from: b */
        public Map<String, Object> mo866b() {
            return this.extensions;
        }

        @Override // a62.AbstractC0307l
        /* renamed from: c, reason: from getter and merged with bridge method [inline-methods] */
        public FlightListingsLoadedQuery.Data mo865a() {
            return this.data;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final FlightListingSliceInfo getSliceInfo() {
            return this.sliceInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return this.legNumber == success.legNumber && Intrinsics.m123810e(this.data, success.data) && Intrinsics.m123810e(this.extensions, success.extensions) && Intrinsics.m123810e(this.sliceInfo, success.sliceInfo);
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.legNumber) * 31;
            FlightListingsLoadedQuery.Data data = this.data;
            return ((((iHashCode + (data == null ? 0 : data.hashCode())) * 31) + this.extensions.hashCode()) * 31) + this.sliceInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "Success(legNumber=" + this.legNumber + ", data=" + this.data + ", extensions=" + this.extensions + ", sliceInfo=" + this.sliceInfo + ")";
        }
    }

    public /* synthetic */ AbstractC0302g(int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14);
    }

    public AbstractC0302g(int i14) {
        super(i14, null, null, null, 12, null);
        this.legNumber = i14;
    }
}
