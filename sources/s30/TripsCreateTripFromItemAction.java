package s30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.zl2;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsCreateTripFromItemAction.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001:\f\u001b\u0015\u001c\u0013\u0017\u001d\u001e\u0019\u001f !\"B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006#"}, m122960d2 = {"Ls30/h6;", "Lma/m0;", "", "", "inputIds", "Ls30/h6$i;", "saveItemInput", "<init>", "(Ljava/util/List;Ls30/h6$i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Ls30/h6$i;", "b", "()Ls30/h6$i;", "i", PhoneLaunchActivity.TAG, "j", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "k", "l", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.h6, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsCreateTripFromItemAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> inputIds;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final SaveItemInput saveItemInput;

    /* compiled from: TripsCreateTripFromItemAction.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0017\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001d\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010#\u001a\u0004\b \u0010$¨\u0006%"}, m122960d2 = {"Ls30/h6$a;", "", "", "__typename", "Ls30/h6$f;", "onTripsSaveActivityAttributes", "Ls30/h6$g;", "onTripsSaveStayAttributes", "Ls30/pj;", "tripsSaveCarOfferAttributes", "Ls30/kl;", "tripsSavePackageAttributes", "<init>", "(Ljava/lang/String;Ls30/h6$f;Ls30/h6$g;Ls30/pj;Ls30/kl;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Ls30/h6$f;", "()Ls30/h6$f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ls30/h6$g;", "()Ls30/h6$g;", "d", "Ls30/pj;", "()Ls30/pj;", "Ls30/kl;", "()Ls30/kl;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.h6$a, reason: from toString */
    public static final /* data */ class Attributes {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnTripsSaveActivityAttributes onTripsSaveActivityAttributes;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnTripsSaveStayAttributes onTripsSaveStayAttributes;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final TripsSaveCarOfferAttributes tripsSaveCarOfferAttributes;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final TripsSavePackageAttributes tripsSavePackageAttributes;

        public Attributes(@NotNull String __typename, OnTripsSaveActivityAttributes onTripsSaveActivityAttributes, OnTripsSaveStayAttributes onTripsSaveStayAttributes, TripsSaveCarOfferAttributes tripsSaveCarOfferAttributes, TripsSavePackageAttributes tripsSavePackageAttributes) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onTripsSaveActivityAttributes = onTripsSaveActivityAttributes;
            this.onTripsSaveStayAttributes = onTripsSaveStayAttributes;
            this.tripsSaveCarOfferAttributes = tripsSaveCarOfferAttributes;
            this.tripsSavePackageAttributes = tripsSavePackageAttributes;
        }

        /* renamed from: a, reason: from getter */
        public final OnTripsSaveActivityAttributes getOnTripsSaveActivityAttributes() {
            return this.onTripsSaveActivityAttributes;
        }

        /* renamed from: b, reason: from getter */
        public final OnTripsSaveStayAttributes getOnTripsSaveStayAttributes() {
            return this.onTripsSaveStayAttributes;
        }

        /* renamed from: c, reason: from getter */
        public final TripsSaveCarOfferAttributes getTripsSaveCarOfferAttributes() {
            return this.tripsSaveCarOfferAttributes;
        }

        /* renamed from: d, reason: from getter */
        public final TripsSavePackageAttributes getTripsSavePackageAttributes() {
            return this.tripsSavePackageAttributes;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Attributes)) {
                return false;
            }
            Attributes attributes = (Attributes) other;
            return Intrinsics.m123810e(this.__typename, attributes.__typename) && Intrinsics.m123810e(this.onTripsSaveActivityAttributes, attributes.onTripsSaveActivityAttributes) && Intrinsics.m123810e(this.onTripsSaveStayAttributes, attributes.onTripsSaveStayAttributes) && Intrinsics.m123810e(this.tripsSaveCarOfferAttributes, attributes.tripsSaveCarOfferAttributes) && Intrinsics.m123810e(this.tripsSavePackageAttributes, attributes.tripsSavePackageAttributes);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnTripsSaveActivityAttributes onTripsSaveActivityAttributes = this.onTripsSaveActivityAttributes;
            int iHashCode2 = (iHashCode + (onTripsSaveActivityAttributes == null ? 0 : onTripsSaveActivityAttributes.hashCode())) * 31;
            OnTripsSaveStayAttributes onTripsSaveStayAttributes = this.onTripsSaveStayAttributes;
            int iHashCode3 = (iHashCode2 + (onTripsSaveStayAttributes == null ? 0 : onTripsSaveStayAttributes.hashCode())) * 31;
            TripsSaveCarOfferAttributes tripsSaveCarOfferAttributes = this.tripsSaveCarOfferAttributes;
            int iHashCode4 = (iHashCode3 + (tripsSaveCarOfferAttributes == null ? 0 : tripsSaveCarOfferAttributes.hashCode())) * 31;
            TripsSavePackageAttributes tripsSavePackageAttributes = this.tripsSavePackageAttributes;
            return iHashCode4 + (tripsSavePackageAttributes != null ? tripsSavePackageAttributes.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Attributes(__typename=" + this.__typename + ", onTripsSaveActivityAttributes=" + this.onTripsSaveActivityAttributes + ", onTripsSaveStayAttributes=" + this.onTripsSaveStayAttributes + ", tripsSaveCarOfferAttributes=" + this.tripsSaveCarOfferAttributes + ", tripsSavePackageAttributes=" + this.tripsSavePackageAttributes + ")";
        }
    }

    /* compiled from: TripsCreateTripFromItemAction.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\f¨\u0006\u0015"}, m122960d2 = {"Ls30/h6$b;", "", "", "day", "month", "year", "<init>", "(III)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.h6$b, reason: from toString */
    public static final /* data */ class CheckInDate {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int day;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int month;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int year;

        public CheckInDate(int i14, int i15, int i16) {
            this.day = i14;
            this.month = i15;
            this.year = i16;
        }

        /* renamed from: a, reason: from getter */
        public final int getDay() {
            return this.day;
        }

        /* renamed from: b, reason: from getter */
        public final int getMonth() {
            return this.month;
        }

        /* renamed from: c, reason: from getter */
        public final int getYear() {
            return this.year;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckInDate)) {
                return false;
            }
            CheckInDate checkInDate = (CheckInDate) other;
            return this.day == checkInDate.day && this.month == checkInDate.month && this.year == checkInDate.year;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.day) * 31) + Integer.hashCode(this.month)) * 31) + Integer.hashCode(this.year);
        }

        @NotNull
        public String toString() {
            return "CheckInDate(day=" + this.day + ", month=" + this.month + ", year=" + this.year + ")";
        }
    }

    /* compiled from: TripsCreateTripFromItemAction.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\f¨\u0006\u0015"}, m122960d2 = {"Ls30/h6$c;", "", "", "day", "month", "year", "<init>", "(III)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.h6$c, reason: from toString */
    public static final /* data */ class CheckoutDate {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int day;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int month;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int year;

        public CheckoutDate(int i14, int i15, int i16) {
            this.day = i14;
            this.month = i15;
            this.year = i16;
        }

        /* renamed from: a, reason: from getter */
        public final int getDay() {
            return this.day;
        }

        /* renamed from: b, reason: from getter */
        public final int getMonth() {
            return this.month;
        }

        /* renamed from: c, reason: from getter */
        public final int getYear() {
            return this.year;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckoutDate)) {
                return false;
            }
            CheckoutDate checkoutDate = (CheckoutDate) other;
            return this.day == checkoutDate.day && this.month == checkoutDate.month && this.year == checkoutDate.year;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.day) * 31) + Integer.hashCode(this.month)) * 31) + Integer.hashCode(this.year);
        }

        @NotNull
        public String toString() {
            return "CheckoutDate(day=" + this.day + ", month=" + this.month + ", year=" + this.year + ")";
        }
    }

    /* compiled from: TripsCreateTripFromItemAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ls30/h6$d;", "", "Ls30/h6$e;", "end", "Ls30/h6$j;", "start", "<init>", "(Ls30/h6$e;Ls30/h6$j;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ls30/h6$e;", "()Ls30/h6$e;", "b", "Ls30/h6$j;", "()Ls30/h6$j;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.h6$d, reason: from toString */
    public static final /* data */ class DateRange {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final End end;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Start start;

        public DateRange(@NotNull End end, @NotNull Start start) {
            Intrinsics.checkNotNullParameter(end, "end");
            Intrinsics.checkNotNullParameter(start, "start");
            this.end = end;
            this.start = start;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final End getEnd() {
            return this.end;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Start getStart() {
            return this.start;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DateRange)) {
                return false;
            }
            DateRange dateRange = (DateRange) other;
            return Intrinsics.m123810e(this.end, dateRange.end) && Intrinsics.m123810e(this.start, dateRange.start);
        }

        public int hashCode() {
            return (this.end.hashCode() * 31) + this.start.hashCode();
        }

        @NotNull
        public String toString() {
            return "DateRange(end=" + this.end + ", start=" + this.start + ")";
        }
    }

    /* compiled from: TripsCreateTripFromItemAction.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\f¨\u0006\u0015"}, m122960d2 = {"Ls30/h6$e;", "", "", "day", "month", "year", "<init>", "(III)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.h6$e, reason: from toString */
    public static final /* data */ class End {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int day;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int month;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int year;

        public End(int i14, int i15, int i16) {
            this.day = i14;
            this.month = i15;
            this.year = i16;
        }

        /* renamed from: a, reason: from getter */
        public final int getDay() {
            return this.day;
        }

        /* renamed from: b, reason: from getter */
        public final int getMonth() {
            return this.month;
        }

        /* renamed from: c, reason: from getter */
        public final int getYear() {
            return this.year;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof End)) {
                return false;
            }
            End end = (End) other;
            return this.day == end.day && this.month == end.month && this.year == end.year;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.day) * 31) + Integer.hashCode(this.month)) * 31) + Integer.hashCode(this.year);
        }

        @NotNull
        public String toString() {
            return "End(day=" + this.day + ", month=" + this.month + ", year=" + this.year + ")";
        }
    }

    /* compiled from: TripsCreateTripFromItemAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, m122960d2 = {"Ls30/h6$f;", "", "Ls30/h6$d;", "dateRange", "", "regionId", "<init>", "(Ls30/h6$d;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ls30/h6$d;", "()Ls30/h6$d;", "b", "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.h6$f, reason: from toString */
    public static final /* data */ class OnTripsSaveActivityAttributes {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final DateRange dateRange;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String regionId;

        public OnTripsSaveActivityAttributes(DateRange dateRange, String str) {
            this.dateRange = dateRange;
            this.regionId = str;
        }

        /* renamed from: a, reason: from getter */
        public final DateRange getDateRange() {
            return this.dateRange;
        }

        /* renamed from: b, reason: from getter */
        public final String getRegionId() {
            return this.regionId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnTripsSaveActivityAttributes)) {
                return false;
            }
            OnTripsSaveActivityAttributes onTripsSaveActivityAttributes = (OnTripsSaveActivityAttributes) other;
            return Intrinsics.m123810e(this.dateRange, onTripsSaveActivityAttributes.dateRange) && Intrinsics.m123810e(this.regionId, onTripsSaveActivityAttributes.regionId);
        }

        public int hashCode() {
            DateRange dateRange = this.dateRange;
            int iHashCode = (dateRange == null ? 0 : dateRange.hashCode()) * 31;
            String str = this.regionId;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnTripsSaveActivityAttributes(dateRange=" + this.dateRange + ", regionId=" + this.regionId + ")";
        }
    }

    /* compiled from: TripsCreateTripFromItemAction.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u000eR\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 ¨\u0006!"}, m122960d2 = {"Ls30/h6$g;", "", "Ls30/h6$b;", "checkInDate", "Ls30/h6$c;", "checkoutDate", "", "regionId", "", "Ls30/h6$h;", "roomConfiguration", "<init>", "(Ls30/h6$b;Ls30/h6$c;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ls30/h6$b;", "()Ls30/h6$b;", "b", "Ls30/h6$c;", "()Ls30/h6$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.h6$g, reason: from toString */
    public static final /* data */ class OnTripsSaveStayAttributes {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final CheckInDate checkInDate;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final CheckoutDate checkoutDate;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String regionId;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final List<RoomConfiguration> roomConfiguration;

        public OnTripsSaveStayAttributes(CheckInDate checkInDate, CheckoutDate checkoutDate, String str, List<RoomConfiguration> list) {
            this.checkInDate = checkInDate;
            this.checkoutDate = checkoutDate;
            this.regionId = str;
            this.roomConfiguration = list;
        }

        /* renamed from: a, reason: from getter */
        public final CheckInDate getCheckInDate() {
            return this.checkInDate;
        }

        /* renamed from: b, reason: from getter */
        public final CheckoutDate getCheckoutDate() {
            return this.checkoutDate;
        }

        /* renamed from: c, reason: from getter */
        public final String getRegionId() {
            return this.regionId;
        }

        /* renamed from: d */
        public final List<RoomConfiguration> m211355d() {
            return this.roomConfiguration;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnTripsSaveStayAttributes)) {
                return false;
            }
            OnTripsSaveStayAttributes onTripsSaveStayAttributes = (OnTripsSaveStayAttributes) other;
            return Intrinsics.m123810e(this.checkInDate, onTripsSaveStayAttributes.checkInDate) && Intrinsics.m123810e(this.checkoutDate, onTripsSaveStayAttributes.checkoutDate) && Intrinsics.m123810e(this.regionId, onTripsSaveStayAttributes.regionId) && Intrinsics.m123810e(this.roomConfiguration, onTripsSaveStayAttributes.roomConfiguration);
        }

        public int hashCode() {
            CheckInDate checkInDate = this.checkInDate;
            int iHashCode = (checkInDate == null ? 0 : checkInDate.hashCode()) * 31;
            CheckoutDate checkoutDate = this.checkoutDate;
            int iHashCode2 = (iHashCode + (checkoutDate == null ? 0 : checkoutDate.hashCode())) * 31;
            String str = this.regionId;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            List<RoomConfiguration> list = this.roomConfiguration;
            return iHashCode3 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnTripsSaveStayAttributes(checkInDate=" + this.checkInDate + ", checkoutDate=" + this.checkoutDate + ", regionId=" + this.regionId + ", roomConfiguration=" + this.roomConfiguration + ")";
        }
    }

    /* compiled from: TripsCreateTripFromItemAction.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\f¨\u0006\u0016"}, m122960d2 = {"Ls30/h6$h;", "", "", "", "childAges", "numberOfAdults", "<init>", "(Ljava/util/List;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "I", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.h6$h, reason: from toString */
    public static final /* data */ class RoomConfiguration {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Integer> childAges;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int numberOfAdults;

        public RoomConfiguration(@NotNull List<Integer> childAges, int i14) {
            Intrinsics.checkNotNullParameter(childAges, "childAges");
            this.childAges = childAges;
            this.numberOfAdults = i14;
        }

        @NotNull
        /* renamed from: a */
        public final List<Integer> m211356a() {
            return this.childAges;
        }

        /* renamed from: b, reason: from getter */
        public final int getNumberOfAdults() {
            return this.numberOfAdults;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RoomConfiguration)) {
                return false;
            }
            RoomConfiguration roomConfiguration = (RoomConfiguration) other;
            return Intrinsics.m123810e(this.childAges, roomConfiguration.childAges) && this.numberOfAdults == roomConfiguration.numberOfAdults;
        }

        public int hashCode() {
            return (this.childAges.hashCode() * 31) + Integer.hashCode(this.numberOfAdults);
        }

        @NotNull
        public String toString() {
            return "RoomConfiguration(childAges=" + this.childAges + ", numberOfAdults=" + this.numberOfAdults + ")";
        }
    }

    /* compiled from: TripsCreateTripFromItemAction.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f¨\u0006 "}, m122960d2 = {"Ls30/h6$i;", "", "Ls30/h6$a;", C20314k.a.f69536h, "", "itemId", "Lmd0/zl2;", "pageLocation", "Ls30/h6$k;", "subscriptionAttributes", "<init>", "(Ls30/h6$a;Ljava/lang/String;Lmd0/zl2;Ls30/h6$k;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ls30/h6$a;", "()Ls30/h6$a;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/zl2;", "()Lmd0/zl2;", "d", "Ls30/h6$k;", "()Ls30/h6$k;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.h6$i, reason: from toString */
    public static final /* data */ class SaveItemInput {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Attributes attributes;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String itemId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final zl2 pageLocation;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final SubscriptionAttributes subscriptionAttributes;

        public SaveItemInput(Attributes attributes, @NotNull String itemId, zl2 zl2Var, SubscriptionAttributes subscriptionAttributes) {
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            this.attributes = attributes;
            this.itemId = itemId;
            this.pageLocation = zl2Var;
            this.subscriptionAttributes = subscriptionAttributes;
        }

        /* renamed from: a, reason: from getter */
        public final Attributes getAttributes() {
            return this.attributes;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getItemId() {
            return this.itemId;
        }

        /* renamed from: c, reason: from getter */
        public final zl2 getPageLocation() {
            return this.pageLocation;
        }

        /* renamed from: d, reason: from getter */
        public final SubscriptionAttributes getSubscriptionAttributes() {
            return this.subscriptionAttributes;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SaveItemInput)) {
                return false;
            }
            SaveItemInput saveItemInput = (SaveItemInput) other;
            return Intrinsics.m123810e(this.attributes, saveItemInput.attributes) && Intrinsics.m123810e(this.itemId, saveItemInput.itemId) && this.pageLocation == saveItemInput.pageLocation && Intrinsics.m123810e(this.subscriptionAttributes, saveItemInput.subscriptionAttributes);
        }

        public int hashCode() {
            Attributes attributes = this.attributes;
            int iHashCode = (((attributes == null ? 0 : attributes.hashCode()) * 31) + this.itemId.hashCode()) * 31;
            zl2 zl2Var = this.pageLocation;
            int iHashCode2 = (iHashCode + (zl2Var == null ? 0 : zl2Var.hashCode())) * 31;
            SubscriptionAttributes subscriptionAttributes = this.subscriptionAttributes;
            return iHashCode2 + (subscriptionAttributes != null ? subscriptionAttributes.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SaveItemInput(attributes=" + this.attributes + ", itemId=" + this.itemId + ", pageLocation=" + this.pageLocation + ", subscriptionAttributes=" + this.subscriptionAttributes + ")";
        }
    }

    /* compiled from: TripsCreateTripFromItemAction.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\f¨\u0006\u0015"}, m122960d2 = {"Ls30/h6$j;", "", "", "day", "month", "year", "<init>", "(III)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.h6$j, reason: from toString */
    public static final /* data */ class Start {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int day;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int month;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int year;

        public Start(int i14, int i15, int i16) {
            this.day = i14;
            this.month = i15;
            this.year = i16;
        }

        /* renamed from: a, reason: from getter */
        public final int getDay() {
            return this.day;
        }

        /* renamed from: b, reason: from getter */
        public final int getMonth() {
            return this.month;
        }

        /* renamed from: c, reason: from getter */
        public final int getYear() {
            return this.year;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Start)) {
                return false;
            }
            Start start = (Start) other;
            return this.day == start.day && this.month == start.month && this.year == start.year;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.day) * 31) + Integer.hashCode(this.month)) * 31) + Integer.hashCode(this.year);
        }

        @NotNull
        public String toString() {
            return "Start(day=" + this.day + ", month=" + this.month + ", year=" + this.year + ")";
        }
    }

    /* compiled from: TripsCreateTripFromItemAction.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Ls30/h6$k;", "", "", "anchorPrice", "", "Ls30/h6$l;", "subscriptionInputs", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.h6$k, reason: from toString */
    public static final /* data */ class SubscriptionAttributes {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String anchorPrice;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<SubscriptionInput> subscriptionInputs;

        public SubscriptionAttributes(String str, List<SubscriptionInput> list) {
            this.anchorPrice = str;
            this.subscriptionInputs = list;
        }

        /* renamed from: a, reason: from getter */
        public final String getAnchorPrice() {
            return this.anchorPrice;
        }

        /* renamed from: b */
        public final List<SubscriptionInput> m211366b() {
            return this.subscriptionInputs;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SubscriptionAttributes)) {
                return false;
            }
            SubscriptionAttributes subscriptionAttributes = (SubscriptionAttributes) other;
            return Intrinsics.m123810e(this.anchorPrice, subscriptionAttributes.anchorPrice) && Intrinsics.m123810e(this.subscriptionInputs, subscriptionAttributes.subscriptionInputs);
        }

        public int hashCode() {
            String str = this.anchorPrice;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            List<SubscriptionInput> list = this.subscriptionInputs;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SubscriptionAttributes(anchorPrice=" + this.anchorPrice + ", subscriptionInputs=" + this.subscriptionInputs + ")";
        }
    }

    /* compiled from: TripsCreateTripFromItemAction.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Ls30/h6$l;", "", "", Element.JSON_PROPERTY_KEY, "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.h6$l, reason: from toString */
    public static final /* data */ class SubscriptionInput {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String key;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public SubscriptionInput(@NotNull String key, @NotNull String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.key = key;
            this.value = value;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SubscriptionInput)) {
                return false;
            }
            SubscriptionInput subscriptionInput = (SubscriptionInput) other;
            return Intrinsics.m123810e(this.key, subscriptionInput.key) && Intrinsics.m123810e(this.value, subscriptionInput.value);
        }

        public int hashCode() {
            return (this.key.hashCode() * 31) + this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubscriptionInput(key=" + this.key + ", value=" + this.value + ")";
        }
    }

    public TripsCreateTripFromItemAction(@NotNull List<String> inputIds, SaveItemInput saveItemInput) {
        Intrinsics.checkNotNullParameter(inputIds, "inputIds");
        this.inputIds = inputIds;
        this.saveItemInput = saveItemInput;
    }

    @NotNull
    /* renamed from: a */
    public final List<String> m211332a() {
        return this.inputIds;
    }

    /* renamed from: b, reason: from getter */
    public final SaveItemInput getSaveItemInput() {
        return this.saveItemInput;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsCreateTripFromItemAction)) {
            return false;
        }
        TripsCreateTripFromItemAction tripsCreateTripFromItemAction = (TripsCreateTripFromItemAction) other;
        return Intrinsics.m123810e(this.inputIds, tripsCreateTripFromItemAction.inputIds) && Intrinsics.m123810e(this.saveItemInput, tripsCreateTripFromItemAction.saveItemInput);
    }

    public int hashCode() {
        int iHashCode = this.inputIds.hashCode() * 31;
        SaveItemInput saveItemInput = this.saveItemInput;
        return iHashCode + (saveItemInput == null ? 0 : saveItemInput.hashCode());
    }

    @NotNull
    public String toString() {
        return "TripsCreateTripFromItemAction(inputIds=" + this.inputIds + ", saveItemInput=" + this.saveItemInput + ")";
    }
}
