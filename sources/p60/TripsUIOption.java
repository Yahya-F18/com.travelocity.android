package p60;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import k50.TripsUIClickstreamAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIOption.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0017B3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\rR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0015\u0010 R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b\u0019\u0010\r¨\u0006\""}, m122960d2 = {"Lp60/o2;", "Lma/m0;", "Lp60/o2$a;", "changeAnalytics", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, PillElement.JSON_PROPERTY_LABEL, "", "selected", "value", "<init>", "(Lp60/o2$a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Lp60/o2$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lp60/o2$a;", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "h", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p60.o2, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIOption implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ChangeAnalytics changeAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String identifier;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Boolean selected;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String value;

    /* compiled from: TripsUIOption.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lp60/o2$a;", "", "", "__typename", "Lk50/c;", "tripsUIClickstreamAnalytics", "<init>", "(Ljava/lang/String;Lk50/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lk50/c;", "()Lk50/c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: p60.o2$a, reason: from toString */
    public static final /* data */ class ChangeAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;

        public ChangeAnalytics(@NotNull String __typename, @NotNull TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIClickstreamAnalytics, "tripsUIClickstreamAnalytics");
            this.__typename = __typename;
            this.tripsUIClickstreamAnalytics = tripsUIClickstreamAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIClickstreamAnalytics getTripsUIClickstreamAnalytics() {
            return this.tripsUIClickstreamAnalytics;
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
            if (!(other instanceof ChangeAnalytics)) {
                return false;
            }
            ChangeAnalytics changeAnalytics = (ChangeAnalytics) other;
            return Intrinsics.m123810e(this.__typename, changeAnalytics.__typename) && Intrinsics.m123810e(this.tripsUIClickstreamAnalytics, changeAnalytics.tripsUIClickstreamAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIClickstreamAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ChangeAnalytics(__typename=" + this.__typename + ", tripsUIClickstreamAnalytics=" + this.tripsUIClickstreamAnalytics + ")";
        }
    }

    public TripsUIOption(ChangeAnalytics changeAnalytics, @NotNull String identifier, @NotNull String label, Boolean bool, @NotNull String value) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(value, "value");
        this.changeAnalytics = changeAnalytics;
        this.identifier = identifier;
        this.label = label;
        this.selected = bool;
        this.value = value;
    }

    /* renamed from: a, reason: from getter */
    public final ChangeAnalytics getChangeAnalytics() {
        return this.changeAnalytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: d, reason: from getter */
    public final Boolean getSelected() {
        return this.selected;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIOption)) {
            return false;
        }
        TripsUIOption tripsUIOption = (TripsUIOption) other;
        return Intrinsics.m123810e(this.changeAnalytics, tripsUIOption.changeAnalytics) && Intrinsics.m123810e(this.identifier, tripsUIOption.identifier) && Intrinsics.m123810e(this.label, tripsUIOption.label) && Intrinsics.m123810e(this.selected, tripsUIOption.selected) && Intrinsics.m123810e(this.value, tripsUIOption.value);
    }

    public int hashCode() {
        ChangeAnalytics changeAnalytics = this.changeAnalytics;
        int iHashCode = (((((changeAnalytics == null ? 0 : changeAnalytics.hashCode()) * 31) + this.identifier.hashCode()) * 31) + this.label.hashCode()) * 31;
        Boolean bool = this.selected;
        return ((iHashCode + (bool != null ? bool.hashCode() : 0)) * 31) + this.value.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUIOption(changeAnalytics=" + this.changeAnalytics + ", identifier=" + this.identifier + ", label=" + this.label + ", selected=" + this.selected + ", value=" + this.value + ")";
    }
}
