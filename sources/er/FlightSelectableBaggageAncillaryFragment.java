package er;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.EnumC46789an;
import md0.bz0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightSelectableBaggageAncillaryFragment.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001cBI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001a\u0010%R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001e\u0010(R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\u001f\u001a\u0004\b!\u0010\u0011R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b#\u0010\u0011¨\u0006+"}, m122960d2 = {"Ler/a;", "Lma/m0;", "Lmd0/an;", "baggageType", "", "errorMessage", "groupName", "Lmd0/bz0;", "optionType", "", "Ler/a$a;", UrlParamsAndKeys.optionsParam, "selected", "subHeading", "<init>", "(Lmd0/an;Ljava/lang/String;Ljava/lang/String;Lmd0/bz0;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmd0/an;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/an;", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Lmd0/bz0;", "()Lmd0/bz0;", "h", "Ljava/util/List;", "()Ljava/util/List;", "i", "j", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: er.a, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightSelectableBaggageAncillaryFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC46789an baggageType;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String errorMessage;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String groupName;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final bz0 optionType;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Option> options;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String selected;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String subHeading;

    /* compiled from: FlightSelectableBaggageAncillaryFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ler/a$a;", "", "", "__typename", "Ler/d;", "flightSelectableBaggageAncillaryOptionFragment", "<init>", "(Ljava/lang/String;Ler/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ler/d;", "()Ler/d;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: er.a$a, reason: from toString */
    public static final /* data */ class Option {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightSelectableBaggageAncillaryOptionFragment flightSelectableBaggageAncillaryOptionFragment;

        public Option(@NotNull String __typename, @NotNull FlightSelectableBaggageAncillaryOptionFragment flightSelectableBaggageAncillaryOptionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightSelectableBaggageAncillaryOptionFragment, "flightSelectableBaggageAncillaryOptionFragment");
            this.__typename = __typename;
            this.flightSelectableBaggageAncillaryOptionFragment = flightSelectableBaggageAncillaryOptionFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightSelectableBaggageAncillaryOptionFragment getFlightSelectableBaggageAncillaryOptionFragment() {
            return this.flightSelectableBaggageAncillaryOptionFragment;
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
            if (!(other instanceof Option)) {
                return false;
            }
            Option option = (Option) other;
            return Intrinsics.m123810e(this.__typename, option.__typename) && Intrinsics.m123810e(this.flightSelectableBaggageAncillaryOptionFragment, option.flightSelectableBaggageAncillaryOptionFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightSelectableBaggageAncillaryOptionFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Option(__typename=" + this.__typename + ", flightSelectableBaggageAncillaryOptionFragment=" + this.flightSelectableBaggageAncillaryOptionFragment + ")";
        }
    }

    public FlightSelectableBaggageAncillaryFragment(@NotNull EnumC46789an baggageType, String str, @NotNull String groupName, @NotNull bz0 optionType, @NotNull List<Option> options, String str2, @NotNull String subHeading) {
        Intrinsics.checkNotNullParameter(baggageType, "baggageType");
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(optionType, "optionType");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(subHeading, "subHeading");
        this.baggageType = baggageType;
        this.errorMessage = str;
        this.groupName = groupName;
        this.optionType = optionType;
        this.options = options;
        this.selected = str2;
        this.subHeading = subHeading;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC46789an getBaggageType() {
        return this.baggageType;
    }

    /* renamed from: b, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getGroupName() {
        return this.groupName;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final bz0 getOptionType() {
        return this.optionType;
    }

    @NotNull
    /* renamed from: e */
    public final List<Option> m75578e() {
        return this.options;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightSelectableBaggageAncillaryFragment)) {
            return false;
        }
        FlightSelectableBaggageAncillaryFragment flightSelectableBaggageAncillaryFragment = (FlightSelectableBaggageAncillaryFragment) other;
        return this.baggageType == flightSelectableBaggageAncillaryFragment.baggageType && Intrinsics.m123810e(this.errorMessage, flightSelectableBaggageAncillaryFragment.errorMessage) && Intrinsics.m123810e(this.groupName, flightSelectableBaggageAncillaryFragment.groupName) && this.optionType == flightSelectableBaggageAncillaryFragment.optionType && Intrinsics.m123810e(this.options, flightSelectableBaggageAncillaryFragment.options) && Intrinsics.m123810e(this.selected, flightSelectableBaggageAncillaryFragment.selected) && Intrinsics.m123810e(this.subHeading, flightSelectableBaggageAncillaryFragment.subHeading);
    }

    /* renamed from: f, reason: from getter */
    public final String getSelected() {
        return this.selected;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getSubHeading() {
        return this.subHeading;
    }

    public int hashCode() {
        int iHashCode = this.baggageType.hashCode() * 31;
        String str = this.errorMessage;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.groupName.hashCode()) * 31) + this.optionType.hashCode()) * 31) + this.options.hashCode()) * 31;
        String str2 = this.selected;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.subHeading.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightSelectableBaggageAncillaryFragment(baggageType=" + this.baggageType + ", errorMessage=" + this.errorMessage + ", groupName=" + this.groupName + ", optionType=" + this.optionType + ", options=" + this.options + ", selected=" + this.selected + ", subHeading=" + this.subHeading + ")";
    }
}
