package s30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.cr3;
import md0.xx1;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUnsaveItemFromTripAction.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u001c%)B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b\u001a\u0010-¨\u0006."}, m122960d2 = {"Ls30/po;", "Lma/m0;", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Ls30/po$c;", "tripItem", "Ls30/po$a;", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "Ls30/po$b;", "emitSignals", "Lmd0/cr3;", "tripEntity", "<init>", "(Lmd0/xx1;Ls30/po$c;Ls30/po$a;Ljava/util/List;Lmd0/cr3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmd0/xx1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/xx1;", "getLineOfBusiness$annotations", "()V", "e", "Ls30/po$c;", "()Ls30/po$c;", PhoneLaunchActivity.TAG, "Ls30/po$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ls30/po$a;", "g", "Ljava/util/List;", "b", "()Ljava/util/List;", "h", "Lmd0/cr3;", "()Lmd0/cr3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.po, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUnsaveItemFromTripAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final xx1 lineOfBusiness;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripItem tripItem;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Accessibility accessibility;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<EmitSignal> emitSignals;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final cr3 tripEntity;

    /* compiled from: TripsUnsaveItemFromTripAction.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Ls30/po$a;", "", "", PillElement.JSON_PROPERTY_LABEL, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.po$a, reason: from toString */
    public static final /* data */ class Accessibility {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String label;

        public Accessibility(String str) {
            this.label = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Accessibility) && Intrinsics.m123810e(this.label, ((Accessibility) other).label);
        }

        public int hashCode() {
            String str = this.label;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "Accessibility(label=" + this.label + ")";
        }
    }

    /* compiled from: TripsUnsaveItemFromTripAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/po$b;", "", "", "__typename", "Ls30/x9;", "tripsEmitSignal", "<init>", "(Ljava/lang/String;Ls30/x9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/x9;", "()Ls30/x9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.po$b, reason: from toString */
    public static final /* data */ class EmitSignal {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsEmitSignal tripsEmitSignal;

        public EmitSignal(@NotNull String __typename, @NotNull TripsEmitSignal tripsEmitSignal) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsEmitSignal, "tripsEmitSignal");
            this.__typename = __typename;
            this.tripsEmitSignal = tripsEmitSignal;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsEmitSignal getTripsEmitSignal() {
            return this.tripsEmitSignal;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EmitSignal)) {
                return false;
            }
            EmitSignal emitSignal = (EmitSignal) other;
            return Intrinsics.m123810e(this.__typename, emitSignal.__typename) && Intrinsics.m123810e(this.tripsEmitSignal, emitSignal.tripsEmitSignal);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsEmitSignal.hashCode();
        }

        @NotNull
        public String toString() {
            return "EmitSignal(__typename=" + this.__typename + ", tripsEmitSignal=" + this.tripsEmitSignal + ")";
        }
    }

    /* compiled from: TripsUnsaveItemFromTripAction.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\t¨\u0006\u0015"}, m122960d2 = {"Ls30/po$c;", "", "", "tripItemId", "tripViewId", "filter", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.po$c, reason: from toString */
    public static final /* data */ class TripItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String tripItemId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String tripViewId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String filter;

        public TripItem(@NotNull String tripItemId, @NotNull String tripViewId, String str) {
            Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
            Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
            this.tripItemId = tripItemId;
            this.tripViewId = tripViewId;
            this.filter = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getFilter() {
            return this.filter;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getTripItemId() {
            return this.tripItemId;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getTripViewId() {
            return this.tripViewId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TripItem)) {
                return false;
            }
            TripItem tripItem = (TripItem) other;
            return Intrinsics.m123810e(this.tripItemId, tripItem.tripItemId) && Intrinsics.m123810e(this.tripViewId, tripItem.tripViewId) && Intrinsics.m123810e(this.filter, tripItem.filter);
        }

        public int hashCode() {
            int iHashCode = ((this.tripItemId.hashCode() * 31) + this.tripViewId.hashCode()) * 31;
            String str = this.filter;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "TripItem(tripItemId=" + this.tripItemId + ", tripViewId=" + this.tripViewId + ", filter=" + this.filter + ")";
        }
    }

    public TripsUnsaveItemFromTripAction(@NotNull xx1 lineOfBusiness, @NotNull TripItem tripItem, Accessibility accessibility, List<EmitSignal> list, @NotNull cr3 tripEntity) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(tripItem, "tripItem");
        Intrinsics.checkNotNullParameter(tripEntity, "tripEntity");
        this.lineOfBusiness = lineOfBusiness;
        this.tripItem = tripItem;
        this.accessibility = accessibility;
        this.emitSignals = list;
        this.tripEntity = tripEntity;
    }

    /* renamed from: a, reason: from getter */
    public final Accessibility getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b */
    public final List<EmitSignal> m212165b() {
        return this.emitSignals;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final xx1 getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final cr3 getTripEntity() {
        return this.tripEntity;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final TripItem getTripItem() {
        return this.tripItem;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUnsaveItemFromTripAction)) {
            return false;
        }
        TripsUnsaveItemFromTripAction tripsUnsaveItemFromTripAction = (TripsUnsaveItemFromTripAction) other;
        return this.lineOfBusiness == tripsUnsaveItemFromTripAction.lineOfBusiness && Intrinsics.m123810e(this.tripItem, tripsUnsaveItemFromTripAction.tripItem) && Intrinsics.m123810e(this.accessibility, tripsUnsaveItemFromTripAction.accessibility) && Intrinsics.m123810e(this.emitSignals, tripsUnsaveItemFromTripAction.emitSignals) && this.tripEntity == tripsUnsaveItemFromTripAction.tripEntity;
    }

    public int hashCode() {
        int iHashCode = ((this.lineOfBusiness.hashCode() * 31) + this.tripItem.hashCode()) * 31;
        Accessibility accessibility = this.accessibility;
        int iHashCode2 = (iHashCode + (accessibility == null ? 0 : accessibility.hashCode())) * 31;
        List<EmitSignal> list = this.emitSignals;
        return ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.tripEntity.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUnsaveItemFromTripAction(lineOfBusiness=" + this.lineOfBusiness + ", tripItem=" + this.tripItem + ", accessibility=" + this.accessibility + ", emitSignals=" + this.emitSignals + ", tripEntity=" + this.tripEntity + ")";
    }
}
