package s30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.e24;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsMenuItemToggle.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u001b\u001f#B=\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u001d\u0010'R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b*\u0010)\u001a\u0004\b!\u0010\u0010¨\u0006+"}, m122960d2 = {"Ls30/ye;", "Lma/m0;", "Ls30/ye$a;", "disabledMenuItem", "Ls30/ye$b;", "enabledMenuItem", "Lmd0/e24;", "initialStatus", "Ls30/ye$c;", "signal", "", "primary", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ls30/ye$a;Ls30/ye$b;Lmd0/e24;Ls30/ye$c;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ls30/ye$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ls30/ye$a;", "e", "Ls30/ye$b;", "b", "()Ls30/ye$b;", PhoneLaunchActivity.TAG, "Lmd0/e24;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/e24;", "g", "Ls30/ye$c;", "()Ls30/ye$c;", "h", "Ljava/lang/String;", "i", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.ye, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsMenuItemToggle implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final DisabledMenuItem disabledMenuItem;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EnabledMenuItem enabledMenuItem;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final e24 initialStatus;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Signal signal;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primary;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* compiled from: TripsMenuItemToggle.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/ye$a;", "", "", "__typename", "Ls30/co;", "tripsToggleMenuListItem", "<init>", "(Ljava/lang/String;Ls30/co;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/co;", "()Ls30/co;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.ye$a, reason: from toString */
    public static final /* data */ class DisabledMenuItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsToggleMenuListItem tripsToggleMenuListItem;

        public DisabledMenuItem(@NotNull String __typename, @NotNull TripsToggleMenuListItem tripsToggleMenuListItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsToggleMenuListItem, "tripsToggleMenuListItem");
            this.__typename = __typename;
            this.tripsToggleMenuListItem = tripsToggleMenuListItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsToggleMenuListItem getTripsToggleMenuListItem() {
            return this.tripsToggleMenuListItem;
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
            if (!(other instanceof DisabledMenuItem)) {
                return false;
            }
            DisabledMenuItem disabledMenuItem = (DisabledMenuItem) other;
            return Intrinsics.m123810e(this.__typename, disabledMenuItem.__typename) && Intrinsics.m123810e(this.tripsToggleMenuListItem, disabledMenuItem.tripsToggleMenuListItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsToggleMenuListItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisabledMenuItem(__typename=" + this.__typename + ", tripsToggleMenuListItem=" + this.tripsToggleMenuListItem + ")";
        }
    }

    /* compiled from: TripsMenuItemToggle.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/ye$b;", "", "", "__typename", "Ls30/co;", "tripsToggleMenuListItem", "<init>", "(Ljava/lang/String;Ls30/co;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/co;", "()Ls30/co;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.ye$b, reason: from toString */
    public static final /* data */ class EnabledMenuItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsToggleMenuListItem tripsToggleMenuListItem;

        public EnabledMenuItem(@NotNull String __typename, @NotNull TripsToggleMenuListItem tripsToggleMenuListItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsToggleMenuListItem, "tripsToggleMenuListItem");
            this.__typename = __typename;
            this.tripsToggleMenuListItem = tripsToggleMenuListItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsToggleMenuListItem getTripsToggleMenuListItem() {
            return this.tripsToggleMenuListItem;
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
            if (!(other instanceof EnabledMenuItem)) {
                return false;
            }
            EnabledMenuItem enabledMenuItem = (EnabledMenuItem) other;
            return Intrinsics.m123810e(this.__typename, enabledMenuItem.__typename) && Intrinsics.m123810e(this.tripsToggleMenuListItem, enabledMenuItem.tripsToggleMenuListItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsToggleMenuListItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "EnabledMenuItem(__typename=" + this.__typename + ", tripsToggleMenuListItem=" + this.tripsToggleMenuListItem + ")";
        }
    }

    /* compiled from: TripsMenuItemToggle.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/ye$c;", "", "", "__typename", "Ls30/fm;", "tripsSignal", "<init>", "(Ljava/lang/String;Ls30/fm;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/fm;", "()Ls30/fm;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.ye$c, reason: from toString */
    public static final /* data */ class Signal {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsSignal tripsSignal;

        public Signal(@NotNull String __typename, @NotNull TripsSignal tripsSignal) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsSignal, "tripsSignal");
            this.__typename = __typename;
            this.tripsSignal = tripsSignal;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsSignal getTripsSignal() {
            return this.tripsSignal;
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
            if (!(other instanceof Signal)) {
                return false;
            }
            Signal signal = (Signal) other;
            return Intrinsics.m123810e(this.__typename, signal.__typename) && Intrinsics.m123810e(this.tripsSignal, signal.tripsSignal);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsSignal.hashCode();
        }

        @NotNull
        public String toString() {
            return "Signal(__typename=" + this.__typename + ", tripsSignal=" + this.tripsSignal + ")";
        }
    }

    public TripsMenuItemToggle(DisabledMenuItem disabledMenuItem, EnabledMenuItem enabledMenuItem, @NotNull e24 initialStatus, Signal signal, @NotNull String primary, @NotNull String text) {
        Intrinsics.checkNotNullParameter(initialStatus, "initialStatus");
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(text, "text");
        this.disabledMenuItem = disabledMenuItem;
        this.enabledMenuItem = enabledMenuItem;
        this.initialStatus = initialStatus;
        this.signal = signal;
        this.primary = primary;
        this.text = text;
    }

    /* renamed from: a, reason: from getter */
    public final DisabledMenuItem getDisabledMenuItem() {
        return this.disabledMenuItem;
    }

    /* renamed from: b, reason: from getter */
    public final EnabledMenuItem getEnabledMenuItem() {
        return this.enabledMenuItem;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final e24 getInitialStatus() {
        return this.initialStatus;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    /* renamed from: e, reason: from getter */
    public final Signal getSignal() {
        return this.signal;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsMenuItemToggle)) {
            return false;
        }
        TripsMenuItemToggle tripsMenuItemToggle = (TripsMenuItemToggle) other;
        return Intrinsics.m123810e(this.disabledMenuItem, tripsMenuItemToggle.disabledMenuItem) && Intrinsics.m123810e(this.enabledMenuItem, tripsMenuItemToggle.enabledMenuItem) && this.initialStatus == tripsMenuItemToggle.initialStatus && Intrinsics.m123810e(this.signal, tripsMenuItemToggle.signal) && Intrinsics.m123810e(this.primary, tripsMenuItemToggle.primary) && Intrinsics.m123810e(this.text, tripsMenuItemToggle.text);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        DisabledMenuItem disabledMenuItem = this.disabledMenuItem;
        int iHashCode = (disabledMenuItem == null ? 0 : disabledMenuItem.hashCode()) * 31;
        EnabledMenuItem enabledMenuItem = this.enabledMenuItem;
        int iHashCode2 = (((iHashCode + (enabledMenuItem == null ? 0 : enabledMenuItem.hashCode())) * 31) + this.initialStatus.hashCode()) * 31;
        Signal signal = this.signal;
        return ((((iHashCode2 + (signal != null ? signal.hashCode() : 0)) * 31) + this.primary.hashCode()) * 31) + this.text.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsMenuItemToggle(disabledMenuItem=" + this.disabledMenuItem + ", enabledMenuItem=" + this.enabledMenuItem + ", initialStatus=" + this.initialStatus + ", signal=" + this.signal + ", primary=" + this.primary + ", text=" + this.text + ")";
    }
}
