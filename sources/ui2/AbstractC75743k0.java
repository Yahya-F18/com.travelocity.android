package ui2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.preparecheckout.LodgingNavigateToCheckoutData;
import java.util.List;
import kb2.TripsViewData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.DateRangeInput;
import org.jetbrains.annotations.NotNull;
import re.LodgingPrepareCheckout;
import xi2.TravelerSelectorData;

/* compiled from: OffersInquiry.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m122960d2 = {"Lui2/k0;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lui2/k0$a;", "Lui2/k0$b;", "Lui2/k0$c;", "Lui2/k0$d;", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ui2.k0 */
/* loaded from: classes2.dex */
public abstract class AbstractC75743k0 {

    /* compiled from: OffersInquiry.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lui2/k0$a;", "Lui2/k0;", "Lmd0/lc0;", "input", "<init>", "(Lmd0/lc0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/lc0;", "()Lmd0/lc0;", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ui2.k0$a, reason: from toString */
    public static final /* data */ class DatesChanged extends AbstractC75743k0 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final DateRangeInput input;

        public DatesChanged(DateRangeInput dateRangeInput) {
            super(null);
            this.input = dateRangeInput;
        }

        /* renamed from: a, reason: from getter */
        public final DateRangeInput getInput() {
            return this.input;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DatesChanged) && Intrinsics.m123810e(this.input, ((DatesChanged) other).input);
        }

        public int hashCode() {
            DateRangeInput dateRangeInput = this.input;
            if (dateRangeInput == null) {
                return 0;
            }
            return dateRangeInput.hashCode();
        }

        @NotNull
        public String toString() {
            return "DatesChanged(input=" + this.input + ")";
        }
    }

    /* compiled from: OffersInquiry.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lui2/k0$b;", "Lui2/k0;", "Lkb2/k2;", "tripsViewData", "<init>", "(Lkb2/k2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkb2/k2;", "()Lkb2/k2;", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ui2.k0$b, reason: from toString */
    public static final /* data */ class PropertySaved extends AbstractC75743k0 {

        /* renamed from: b */
        public static final int f306772b = TripsViewData.f151558e;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsViewData tripsViewData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PropertySaved(@NotNull TripsViewData tripsViewData) {
            super(null);
            Intrinsics.checkNotNullParameter(tripsViewData, "tripsViewData");
            this.tripsViewData = tripsViewData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsViewData getTripsViewData() {
            return this.tripsViewData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PropertySaved) && Intrinsics.m123810e(this.tripsViewData, ((PropertySaved) other).tripsViewData);
        }

        public int hashCode() {
            return this.tripsViewData.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropertySaved(tripsViewData=" + this.tripsViewData + ")";
        }
    }

    /* compiled from: OffersInquiry.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0016\u0010\"R$\u0010)\u001a\u0004\u0018\u00010#8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b\u001c\u0010(¨\u0006*"}, m122960d2 = {"Lui2/k0$c;", "Lui2/k0;", "", "propertyId", "Lre/yy$a;", "prepareCheckout", "Lmd0/lc0;", "newDates", "Lcom/eg/shareduicomponents/common/preparecheckout/LodgingNavigateToCheckoutData;", "data", "<init>", "(Ljava/lang/String;Lre/yy$a;Lmd0/lc0;Lcom/eg/shareduicomponents/common/preparecheckout/LodgingNavigateToCheckoutData;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getPropertyId", "b", "Lre/yy$a;", "()Lre/yy$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/lc0;", "getNewDates", "()Lmd0/lc0;", "d", "Lcom/eg/shareduicomponents/common/preparecheckout/LodgingNavigateToCheckoutData;", "()Lcom/eg/shareduicomponents/common/preparecheckout/LodgingNavigateToCheckoutData;", "Lxi2/l;", "e", "Lxi2/l;", "getTravelerData$inquiry_productionRelease", "()Lxi2/l;", "(Lxi2/l;)V", "travelerData", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ui2.k0$c, reason: from toString */
    public static final /* data */ class ReserveRequested extends AbstractC75743k0 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String propertyId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final LodgingPrepareCheckout.Action prepareCheckout;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final DateRangeInput newDates;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final LodgingNavigateToCheckoutData data;

        /* renamed from: e, reason: from kotlin metadata */
        public TravelerSelectorData travelerData;

        public /* synthetic */ ReserveRequested(String str, LodgingPrepareCheckout.Action action, DateRangeInput dateRangeInput, LodgingNavigateToCheckoutData lodgingNavigateToCheckoutData, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, action, (i14 & 4) != 0 ? null : dateRangeInput, (i14 & 8) != 0 ? null : lodgingNavigateToCheckoutData);
        }

        /* renamed from: a, reason: from getter */
        public final LodgingNavigateToCheckoutData getData() {
            return this.data;
        }

        /* renamed from: b, reason: from getter */
        public final LodgingPrepareCheckout.Action getPrepareCheckout() {
            return this.prepareCheckout;
        }

        /* renamed from: c */
        public final void m237325c(TravelerSelectorData travelerSelectorData) {
            this.travelerData = travelerSelectorData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReserveRequested)) {
                return false;
            }
            ReserveRequested reserveRequested = (ReserveRequested) other;
            return Intrinsics.m123810e(this.propertyId, reserveRequested.propertyId) && Intrinsics.m123810e(this.prepareCheckout, reserveRequested.prepareCheckout) && Intrinsics.m123810e(this.newDates, reserveRequested.newDates) && Intrinsics.m123810e(this.data, reserveRequested.data);
        }

        public int hashCode() {
            int iHashCode = this.propertyId.hashCode() * 31;
            LodgingPrepareCheckout.Action action = this.prepareCheckout;
            int iHashCode2 = (iHashCode + (action == null ? 0 : action.hashCode())) * 31;
            DateRangeInput dateRangeInput = this.newDates;
            int iHashCode3 = (iHashCode2 + (dateRangeInput == null ? 0 : dateRangeInput.hashCode())) * 31;
            LodgingNavigateToCheckoutData lodgingNavigateToCheckoutData = this.data;
            return iHashCode3 + (lodgingNavigateToCheckoutData != null ? lodgingNavigateToCheckoutData.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ReserveRequested(propertyId=" + this.propertyId + ", prepareCheckout=" + this.prepareCheckout + ", newDates=" + this.newDates + ", data=" + this.data + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReserveRequested(@NotNull String propertyId, LodgingPrepareCheckout.Action action, DateRangeInput dateRangeInput, LodgingNavigateToCheckoutData lodgingNavigateToCheckoutData) {
            super(null);
            Intrinsics.checkNotNullParameter(propertyId, "propertyId");
            this.propertyId = propertyId;
            this.prepareCheckout = action;
            this.newDates = dateRangeInput;
            this.data = lodgingNavigateToCheckoutData;
        }
    }

    /* compiled from: OffersInquiry.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000eR\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lui2/k0$d;", "Lui2/k0;", "", "adults", "", "children", "", "travelingWithPets", "<init>", "(ILjava/util/List;Z)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ui2.k0$d, reason: from toString */
    public static final /* data */ class TravelersChanged extends AbstractC75743k0 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int adults;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<Integer> children;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean travelingWithPets;

        public TravelersChanged(int i14, List<Integer> list, boolean z14) {
            super(null);
            this.adults = i14;
            this.children = list;
            this.travelingWithPets = z14;
        }

        /* renamed from: a, reason: from getter */
        public final int getAdults() {
            return this.adults;
        }

        /* renamed from: b */
        public final List<Integer> m237327b() {
            return this.children;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getTravelingWithPets() {
            return this.travelingWithPets;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TravelersChanged)) {
                return false;
            }
            TravelersChanged travelersChanged = (TravelersChanged) other;
            return this.adults == travelersChanged.adults && Intrinsics.m123810e(this.children, travelersChanged.children) && this.travelingWithPets == travelersChanged.travelingWithPets;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.adults) * 31;
            List<Integer> list = this.children;
            return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + Boolean.hashCode(this.travelingWithPets);
        }

        @NotNull
        public String toString() {
            return "TravelersChanged(adults=" + this.adults + ", children=" + this.children + ", travelingWithPets=" + this.travelingWithPets + ")";
        }
    }

    public /* synthetic */ AbstractC75743k0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC75743k0() {
    }
}
