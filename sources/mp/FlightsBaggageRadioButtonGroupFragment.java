package mp;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import ge.EgdsRadioButton;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsBaggageRadioButtonGroupFragment.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u001a\u001eBI\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\u0018\u0010\u000fR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b\u001f\u0010\u000f¨\u0006$"}, m122960d2 = {"Lmp/y3;", "Lma/m0;", "", "Lmp/y3$a;", "baggageRadioButtons", "", "errorMessage", "groupName", PillElement.JSON_PROPERTY_LABEL, "Lmp/y3$b;", UrlParamsAndKeys.optionsParam, "selected", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "h", "i", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mp.y3, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsBaggageRadioButtonGroupFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<BaggageRadioButton> baggageRadioButtons;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String errorMessage;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String groupName;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String label;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Option> options;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String selected;

    /* compiled from: FlightsBaggageRadioButtonGroupFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/y3$a;", "", "", "__typename", "Lmp/q3;", "flightsBaggageRadioButtonFragment", "<init>", "(Ljava/lang/String;Lmp/q3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/q3;", "()Lmp/q3;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.y3$a, reason: from toString */
    public static final /* data */ class BaggageRadioButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsBaggageRadioButtonFragment flightsBaggageRadioButtonFragment;

        public BaggageRadioButton(@NotNull String __typename, @NotNull FlightsBaggageRadioButtonFragment flightsBaggageRadioButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsBaggageRadioButtonFragment, "flightsBaggageRadioButtonFragment");
            this.__typename = __typename;
            this.flightsBaggageRadioButtonFragment = flightsBaggageRadioButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsBaggageRadioButtonFragment getFlightsBaggageRadioButtonFragment() {
            return this.flightsBaggageRadioButtonFragment;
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
            if (!(other instanceof BaggageRadioButton)) {
                return false;
            }
            BaggageRadioButton baggageRadioButton = (BaggageRadioButton) other;
            return Intrinsics.m123810e(this.__typename, baggageRadioButton.__typename) && Intrinsics.m123810e(this.flightsBaggageRadioButtonFragment, baggageRadioButton.flightsBaggageRadioButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsBaggageRadioButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "BaggageRadioButton(__typename=" + this.__typename + ", flightsBaggageRadioButtonFragment=" + this.flightsBaggageRadioButtonFragment + ")";
        }
    }

    /* compiled from: FlightsBaggageRadioButtonGroupFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/y3$b;", "", "", "__typename", "Lge/t6;", "egdsRadioButton", "<init>", "(Ljava/lang/String;Lge/t6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/t6;", "()Lge/t6;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.y3$b, reason: from toString */
    public static final /* data */ class Option {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsRadioButton egdsRadioButton;

        public Option(@NotNull String __typename, @NotNull EgdsRadioButton egdsRadioButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsRadioButton, "egdsRadioButton");
            this.__typename = __typename;
            this.egdsRadioButton = egdsRadioButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsRadioButton getEgdsRadioButton() {
            return this.egdsRadioButton;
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
            return Intrinsics.m123810e(this.__typename, option.__typename) && Intrinsics.m123810e(this.egdsRadioButton, option.egdsRadioButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsRadioButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "Option(__typename=" + this.__typename + ", egdsRadioButton=" + this.egdsRadioButton + ")";
        }
    }

    public FlightsBaggageRadioButtonGroupFragment(@NotNull List<BaggageRadioButton> baggageRadioButtons, String str, @NotNull String groupName, String str2, @NotNull List<Option> options, String str3) {
        Intrinsics.checkNotNullParameter(baggageRadioButtons, "baggageRadioButtons");
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(options, "options");
        this.baggageRadioButtons = baggageRadioButtons;
        this.errorMessage = str;
        this.groupName = groupName;
        this.label = str2;
        this.options = options;
        this.selected = str3;
    }

    @NotNull
    /* renamed from: a */
    public final List<BaggageRadioButton> m166261a() {
        return this.baggageRadioButtons;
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

    /* renamed from: d, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    /* renamed from: e */
    public final List<Option> m166265e() {
        return this.options;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsBaggageRadioButtonGroupFragment)) {
            return false;
        }
        FlightsBaggageRadioButtonGroupFragment flightsBaggageRadioButtonGroupFragment = (FlightsBaggageRadioButtonGroupFragment) other;
        return Intrinsics.m123810e(this.baggageRadioButtons, flightsBaggageRadioButtonGroupFragment.baggageRadioButtons) && Intrinsics.m123810e(this.errorMessage, flightsBaggageRadioButtonGroupFragment.errorMessage) && Intrinsics.m123810e(this.groupName, flightsBaggageRadioButtonGroupFragment.groupName) && Intrinsics.m123810e(this.label, flightsBaggageRadioButtonGroupFragment.label) && Intrinsics.m123810e(this.options, flightsBaggageRadioButtonGroupFragment.options) && Intrinsics.m123810e(this.selected, flightsBaggageRadioButtonGroupFragment.selected);
    }

    /* renamed from: f, reason: from getter */
    public final String getSelected() {
        return this.selected;
    }

    public int hashCode() {
        int iHashCode = this.baggageRadioButtons.hashCode() * 31;
        String str = this.errorMessage;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.groupName.hashCode()) * 31;
        String str2 = this.label;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.options.hashCode()) * 31;
        String str3 = this.selected;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsBaggageRadioButtonGroupFragment(baggageRadioButtons=" + this.baggageRadioButtons + ", errorMessage=" + this.errorMessage + ", groupName=" + this.groupName + ", label=" + this.label + ", options=" + this.options + ", selected=" + this.selected + ")";
    }
}
