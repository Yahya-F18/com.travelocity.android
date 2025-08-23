package com.expedia.bookings.data.cruise;

import com.expedia.bookings.data.BaseSearchParams;
import com.expedia.bookings.data.SuggestionV4;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: CruiseSearchParams.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0010\u0018\u00002\u00020\u0001:\u0001\u001cB[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0017R(\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/data/cruise/CruiseSearchParams;", "Lcom/expedia/bookings/data/BaseSearchParams;", "cruiseDestination", "", "earliestDepartureDate", "Lorg/joda/time/LocalDate;", "lastDepartureDate", "adults", "", "children", "", "hostName", "additionalParams", "", "<init>", "(Ljava/lang/String;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;ILjava/util/List;Ljava/lang/String;Ljava/util/Map;)V", "getCruiseDestination", "()Ljava/lang/String;", "getEarliestDepartureDate", "()Lorg/joda/time/LocalDate;", "getLastDepartureDate", "getHostName", "setHostName", "(Ljava/lang/String;)V", "getAdditionalParams", "()Ljava/util/Map;", "setAdditionalParams", "(Ljava/util/Map;)V", "Builder", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CruiseSearchParams extends BaseSearchParams {
    private Map<String, String> additionalParams;

    @NotNull
    private final String cruiseDestination;

    @NotNull
    private final LocalDate earliestDepartureDate;
    private String hostName;
    private final LocalDate lastDepartureDate;

    /* compiled from: CruiseSearchParams.kt */
    @Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bJ\u001c\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00032\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u001bJ\u000e\u0010\u001c\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bJ\u001c\u0010\u001d\u001a\u00020\u00002\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u000fJ\u0006\u0010\u001e\u001a\u00020\u0017J\b\u0010\u001f\u001a\u00020\u0017H\u0016J\u0012\u0010 \u001a\u00020\u00012\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\b\u0010#\u001a\u00020\u0017H\u0016J\u000e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0015R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR(\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/data/cruise/CruiseSearchParams$Builder;", "Lcom/expedia/bookings/data/BaseSearchParams$Builder;", "maxStay", "", "maxStartRange", "<init>", "(II)V", "cruiseDestination", "", "hostName", "getHostName", "()Ljava/lang/String;", "setHostName", "(Ljava/lang/String;)V", "additionalParams", "", "getAdditionalParams", "()Ljava/util/Map;", "setAdditionalParams", "(Ljava/util/Map;)V", "build", "Lcom/expedia/bookings/data/cruise/CruiseSearchParams;", "areRequiredParamsFilled", "", "cruiseTravelers", "adults", "children", "", "cruiseHostName", "cruiseAdditionalParams", "hasCruiseDestination", "isOriginSameAsDestination", "destination", "city", "Lcom/expedia/bookings/data/SuggestionV4;", "hasOriginAndDestination", "initWith", "", "anotherParam", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Builder extends BaseSearchParams.Builder {
        private Map<String, String> additionalParams;
        private String cruiseDestination;
        private String hostName;

        public Builder(int i14, int i15) {
            super(i14, i15);
        }

        @Override // com.expedia.bookings.data.BaseSearchParams.Builder
        public boolean areRequiredParamsFilled() {
            return hasCruiseDestination() && hasStart();
        }

        @NotNull
        public final Builder cruiseAdditionalParams(Map<String, String> additionalParams) {
            this.additionalParams = additionalParams;
            return this;
        }

        @NotNull
        public final Builder cruiseDestination(@NotNull String cruiseDestination) {
            Intrinsics.checkNotNullParameter(cruiseDestination, "cruiseDestination");
            this.cruiseDestination = cruiseDestination;
            return this;
        }

        @NotNull
        public final Builder cruiseHostName(@NotNull String hostName) {
            Intrinsics.checkNotNullParameter(hostName, "hostName");
            this.hostName = hostName;
            return this;
        }

        @NotNull
        public final Builder cruiseTravelers(int adults, @NotNull List<Integer> children) {
            Intrinsics.checkNotNullParameter(children, "children");
            setAdults(adults);
            setChildren(children);
            return this;
        }

        @Override // com.expedia.bookings.data.BaseSearchParams.Builder
        @NotNull
        public BaseSearchParams.Builder destination(SuggestionV4 city) {
            throw new UnsupportedOperationException("Operation not supported");
        }

        public final Map<String, String> getAdditionalParams() {
            return this.additionalParams;
        }

        public final String getHostName() {
            return this.hostName;
        }

        public final boolean hasCruiseDestination() {
            String str = this.cruiseDestination;
            return !(str == null || StringsKt.m130339n0(str));
        }

        @Override // com.expedia.bookings.data.BaseSearchParams.Builder
        public boolean hasOriginAndDestination() {
            throw new UnsupportedOperationException("Operation not supported");
        }

        public final void initWith(@NotNull CruiseSearchParams anotherParam) {
            Intrinsics.checkNotNullParameter(anotherParam, "anotherParam");
            this.cruiseDestination = anotherParam.getCruiseDestination();
            setStartDate(anotherParam.getStartDate());
            setEndDate(anotherParam.getEndDate());
            setAdults(anotherParam.getAdults());
            setChildren(anotherParam.getChildren());
            this.hostName = anotherParam.getHostName();
            this.additionalParams = anotherParam.getAdditionalParams();
        }

        @Override // com.expedia.bookings.data.BaseSearchParams.Builder
        public boolean isOriginSameAsDestination() {
            throw new UnsupportedOperationException("Operation not supported");
        }

        public final void setAdditionalParams(Map<String, String> map) {
            this.additionalParams = map;
        }

        public final void setHostName(String str) {
            this.hostName = str;
        }

        @Override // com.expedia.bookings.data.BaseSearchParams.Builder
        @NotNull
        public CruiseSearchParams build() {
            if (!hasCruiseDestination()) {
                throw new IllegalArgumentException("Cruise destination cannot be null or blank");
            }
            LocalDate startDate = getStartDate();
            if (startDate == null) {
                throw new IllegalArgumentException("Earliest departure date cannot be blank");
            }
            String str = this.cruiseDestination;
            if (str == null) {
                str = "";
            }
            return new CruiseSearchParams(str, startDate, getEndDate(), getAdults(), getChildren(), this.hostName, this.additionalParams);
        }
    }

    public /* synthetic */ CruiseSearchParams(String str, LocalDate localDate, LocalDate localDate2, int i14, List list, String str2, Map map, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, localDate, localDate2, i14, list, (i15 & 32) != 0 ? null : str2, (i15 & 64) != 0 ? null : map);
    }

    public final Map<String, String> getAdditionalParams() {
        return this.additionalParams;
    }

    @NotNull
    public final String getCruiseDestination() {
        return this.cruiseDestination;
    }

    @NotNull
    public final LocalDate getEarliestDepartureDate() {
        return this.earliestDepartureDate;
    }

    public final String getHostName() {
        return this.hostName;
    }

    public final LocalDate getLastDepartureDate() {
        return this.lastDepartureDate;
    }

    public final void setAdditionalParams(Map<String, String> map) {
        this.additionalParams = map;
    }

    public final void setHostName(String str) {
        this.hostName = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CruiseSearchParams(@NotNull String cruiseDestination, @NotNull LocalDate earliestDepartureDate, LocalDate localDate, int i14, @NotNull List<Integer> children, String str, Map<String, String> map) {
        super(null, null, i14, children, earliestDepartureDate, localDate);
        Intrinsics.checkNotNullParameter(cruiseDestination, "cruiseDestination");
        Intrinsics.checkNotNullParameter(earliestDepartureDate, "earliestDepartureDate");
        Intrinsics.checkNotNullParameter(children, "children");
        this.cruiseDestination = cruiseDestination;
        this.earliestDepartureDate = earliestDepartureDate;
        this.lastDepartureDate = localDate;
        this.hostName = str;
        this.additionalParams = map;
    }
}
