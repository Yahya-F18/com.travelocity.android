package ub0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ib0.TripsUIBulkFlexibleChangeDateSelector;
import k50.TripsUIClickstreamAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import t50.TripsUISecondaryButton;

/* compiled from: TripsUIBulkFlexibleChangeDatesButton.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001:\u0004\u0019\u0017\"&B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0017\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Lub0/p;", "Lma/m0;", "Lub0/p$c;", "impressionAnalytics", "Lub0/p$d;", "impressionClickstreamAnalytics", "Lub0/p$a;", "button", "Lub0/p$b;", "dateSelector", "<init>", "(Lub0/p$c;Lub0/p$d;Lub0/p$a;Lub0/p$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lub0/p$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lub0/p$c;", "getImpressionAnalytics$annotations", "()V", "e", "Lub0/p$d;", "()Lub0/p$d;", PhoneLaunchActivity.TAG, "Lub0/p$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lub0/p$a;", "g", "Lub0/p$b;", "b", "()Lub0/p$b;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ub0.p, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIBulkFlexibleChangeDatesButton implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final ImpressionAnalytics impressionAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final ImpressionClickstreamAnalytics impressionClickstreamAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Button button;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final DateSelector dateSelector;

    /* compiled from: TripsUIBulkFlexibleChangeDatesButton.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lub0/p$a;", "", "", "__typename", "Lt50/e4;", "tripsUISecondaryButton", "<init>", "(Ljava/lang/String;Lt50/e4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/e4;", "()Lt50/e4;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ub0.p$a, reason: from toString */
    public static final /* data */ class Button {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUISecondaryButton tripsUISecondaryButton;

        public Button(@NotNull String __typename, @NotNull TripsUISecondaryButton tripsUISecondaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUISecondaryButton, "tripsUISecondaryButton");
            this.__typename = __typename;
            this.tripsUISecondaryButton = tripsUISecondaryButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUISecondaryButton getTripsUISecondaryButton() {
            return this.tripsUISecondaryButton;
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
            if (!(other instanceof Button)) {
                return false;
            }
            Button button = (Button) other;
            return Intrinsics.m123810e(this.__typename, button.__typename) && Intrinsics.m123810e(this.tripsUISecondaryButton, button.tripsUISecondaryButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUISecondaryButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "Button(__typename=" + this.__typename + ", tripsUISecondaryButton=" + this.tripsUISecondaryButton + ")";
        }
    }

    /* compiled from: TripsUIBulkFlexibleChangeDatesButton.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lub0/p$b;", "", "", "__typename", "Lib0/a;", "tripsUIBulkFlexibleChangeDateSelector", "<init>", "(Ljava/lang/String;Lib0/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lib0/a;", "()Lib0/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ub0.p$b, reason: from toString */
    public static final /* data */ class DateSelector {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIBulkFlexibleChangeDateSelector tripsUIBulkFlexibleChangeDateSelector;

        public DateSelector(@NotNull String __typename, @NotNull TripsUIBulkFlexibleChangeDateSelector tripsUIBulkFlexibleChangeDateSelector) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIBulkFlexibleChangeDateSelector, "tripsUIBulkFlexibleChangeDateSelector");
            this.__typename = __typename;
            this.tripsUIBulkFlexibleChangeDateSelector = tripsUIBulkFlexibleChangeDateSelector;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIBulkFlexibleChangeDateSelector getTripsUIBulkFlexibleChangeDateSelector() {
            return this.tripsUIBulkFlexibleChangeDateSelector;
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
            if (!(other instanceof DateSelector)) {
                return false;
            }
            DateSelector dateSelector = (DateSelector) other;
            return Intrinsics.m123810e(this.__typename, dateSelector.__typename) && Intrinsics.m123810e(this.tripsUIBulkFlexibleChangeDateSelector, dateSelector.tripsUIBulkFlexibleChangeDateSelector);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIBulkFlexibleChangeDateSelector.hashCode();
        }

        @NotNull
        public String toString() {
            return "DateSelector(__typename=" + this.__typename + ", tripsUIBulkFlexibleChangeDateSelector=" + this.tripsUIBulkFlexibleChangeDateSelector + ")";
        }
    }

    /* compiled from: TripsUIBulkFlexibleChangeDatesButton.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lub0/p$c;", "", "", "__typename", "Lke/n;", "clientSideImpressionEventAnalytics", "<init>", "(Ljava/lang/String;Lke/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/n;", "()Lke/n;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ub0.p$c, reason: from toString */
    public static final /* data */ class ImpressionAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;

        public ImpressionAnalytics(@NotNull String __typename, @NotNull ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideImpressionEventAnalytics, "clientSideImpressionEventAnalytics");
            this.__typename = __typename;
            this.clientSideImpressionEventAnalytics = clientSideImpressionEventAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideImpressionEventAnalytics getClientSideImpressionEventAnalytics() {
            return this.clientSideImpressionEventAnalytics;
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
            if (!(other instanceof ImpressionAnalytics)) {
                return false;
            }
            ImpressionAnalytics impressionAnalytics = (ImpressionAnalytics) other;
            return Intrinsics.m123810e(this.__typename, impressionAnalytics.__typename) && Intrinsics.m123810e(this.clientSideImpressionEventAnalytics, impressionAnalytics.clientSideImpressionEventAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideImpressionEventAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytics(__typename=" + this.__typename + ", clientSideImpressionEventAnalytics=" + this.clientSideImpressionEventAnalytics + ")";
        }
    }

    /* compiled from: TripsUIBulkFlexibleChangeDatesButton.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lub0/p$d;", "", "", "__typename", "Lk50/c;", "tripsUIClickstreamAnalytics", "<init>", "(Ljava/lang/String;Lk50/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lk50/c;", "()Lk50/c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ub0.p$d, reason: from toString */
    public static final /* data */ class ImpressionClickstreamAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;

        public ImpressionClickstreamAnalytics(@NotNull String __typename, @NotNull TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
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
            if (!(other instanceof ImpressionClickstreamAnalytics)) {
                return false;
            }
            ImpressionClickstreamAnalytics impressionClickstreamAnalytics = (ImpressionClickstreamAnalytics) other;
            return Intrinsics.m123810e(this.__typename, impressionClickstreamAnalytics.__typename) && Intrinsics.m123810e(this.tripsUIClickstreamAnalytics, impressionClickstreamAnalytics.tripsUIClickstreamAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIClickstreamAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionClickstreamAnalytics(__typename=" + this.__typename + ", tripsUIClickstreamAnalytics=" + this.tripsUIClickstreamAnalytics + ")";
        }
    }

    public TripsUIBulkFlexibleChangeDatesButton(@NotNull ImpressionAnalytics impressionAnalytics, @NotNull ImpressionClickstreamAnalytics impressionClickstreamAnalytics, @NotNull Button button, @NotNull DateSelector dateSelector) {
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        Intrinsics.checkNotNullParameter(impressionClickstreamAnalytics, "impressionClickstreamAnalytics");
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(dateSelector, "dateSelector");
        this.impressionAnalytics = impressionAnalytics;
        this.impressionClickstreamAnalytics = impressionClickstreamAnalytics;
        this.button = button;
        this.dateSelector = dateSelector;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Button getButton() {
        return this.button;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final DateSelector getDateSelector() {
        return this.dateSelector;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final ImpressionClickstreamAnalytics getImpressionClickstreamAnalytics() {
        return this.impressionClickstreamAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIBulkFlexibleChangeDatesButton)) {
            return false;
        }
        TripsUIBulkFlexibleChangeDatesButton tripsUIBulkFlexibleChangeDatesButton = (TripsUIBulkFlexibleChangeDatesButton) other;
        return Intrinsics.m123810e(this.impressionAnalytics, tripsUIBulkFlexibleChangeDatesButton.impressionAnalytics) && Intrinsics.m123810e(this.impressionClickstreamAnalytics, tripsUIBulkFlexibleChangeDatesButton.impressionClickstreamAnalytics) && Intrinsics.m123810e(this.button, tripsUIBulkFlexibleChangeDatesButton.button) && Intrinsics.m123810e(this.dateSelector, tripsUIBulkFlexibleChangeDatesButton.dateSelector);
    }

    public int hashCode() {
        return (((((this.impressionAnalytics.hashCode() * 31) + this.impressionClickstreamAnalytics.hashCode()) * 31) + this.button.hashCode()) * 31) + this.dateSelector.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUIBulkFlexibleChangeDatesButton(impressionAnalytics=" + this.impressionAnalytics + ", impressionClickstreamAnalytics=" + this.impressionClickstreamAnalytics + ", button=" + this.button + ", dateSelector=" + this.dateSelector + ")";
    }
}
