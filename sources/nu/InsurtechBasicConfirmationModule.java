package nu;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechButtonFragment;

/* compiled from: InsurtechBasicConfirmationModule.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u0019\u001d\u001b$\u0017B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0017\u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lnu/a;", "Lma/m0;", "Lnu/a$a;", "confirmationDetails", "Lnu/a$c;", "heading", "Lnu/a$e;", "primaryAction", "Lnu/a$b;", "displayAnalytics", "<init>", "(Lnu/a$a;Lnu/a$c;Lnu/a$e;Lnu/a$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lnu/a$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lnu/a$a;", "e", "Lnu/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lnu/a$c;", PhoneLaunchActivity.TAG, "Lnu/a$e;", "()Lnu/a$e;", "g", "Lnu/a$b;", "b", "()Lnu/a$b;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nu.a, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class InsurtechBasicConfirmationModule implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final ConfirmationDetails confirmationDetails;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Heading heading;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final PrimaryAction primaryAction;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final DisplayAnalytics displayAnalytics;

    /* compiled from: InsurtechBasicConfirmationModule.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lnu/a$a;", "", "", "__typename", "Lnu/m2;", "insurtechPurchaseConfirmationDetails", "<init>", "(Ljava/lang/String;Lnu/m2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lnu/m2;", "()Lnu/m2;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nu.a$a, reason: from toString */
    public static final /* data */ class ConfirmationDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechPurchaseConfirmationDetails insurtechPurchaseConfirmationDetails;

        public ConfirmationDetails(@NotNull String __typename, @NotNull InsurtechPurchaseConfirmationDetails insurtechPurchaseConfirmationDetails) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechPurchaseConfirmationDetails, "insurtechPurchaseConfirmationDetails");
            this.__typename = __typename;
            this.insurtechPurchaseConfirmationDetails = insurtechPurchaseConfirmationDetails;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechPurchaseConfirmationDetails getInsurtechPurchaseConfirmationDetails() {
            return this.insurtechPurchaseConfirmationDetails;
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
            if (!(other instanceof ConfirmationDetails)) {
                return false;
            }
            ConfirmationDetails confirmationDetails = (ConfirmationDetails) other;
            return Intrinsics.m123810e(this.__typename, confirmationDetails.__typename) && Intrinsics.m123810e(this.insurtechPurchaseConfirmationDetails, confirmationDetails.insurtechPurchaseConfirmationDetails);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechPurchaseConfirmationDetails.hashCode();
        }

        @NotNull
        public String toString() {
            return "ConfirmationDetails(__typename=" + this.__typename + ", insurtechPurchaseConfirmationDetails=" + this.insurtechPurchaseConfirmationDetails + ")";
        }
    }

    /* compiled from: InsurtechBasicConfirmationModule.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lnu/a$b;", "", "", "__typename", "Lnu/a$d;", "onInsurtechAnalyticsData", "<init>", "(Ljava/lang/String;Lnu/a$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lnu/a$d;", "()Lnu/a$d;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nu.a$b, reason: from toString */
    public static final /* data */ class DisplayAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnInsurtechAnalyticsData onInsurtechAnalyticsData;

        public DisplayAnalytics(@NotNull String __typename, @NotNull OnInsurtechAnalyticsData onInsurtechAnalyticsData) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onInsurtechAnalyticsData, "onInsurtechAnalyticsData");
            this.__typename = __typename;
            this.onInsurtechAnalyticsData = onInsurtechAnalyticsData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnInsurtechAnalyticsData getOnInsurtechAnalyticsData() {
            return this.onInsurtechAnalyticsData;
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
            if (!(other instanceof DisplayAnalytics)) {
                return false;
            }
            DisplayAnalytics displayAnalytics = (DisplayAnalytics) other;
            return Intrinsics.m123810e(this.__typename, displayAnalytics.__typename) && Intrinsics.m123810e(this.onInsurtechAnalyticsData, displayAnalytics.onInsurtechAnalyticsData);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onInsurtechAnalyticsData.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayAnalytics(__typename=" + this.__typename + ", onInsurtechAnalyticsData=" + this.onInsurtechAnalyticsData + ")";
        }
    }

    /* compiled from: InsurtechBasicConfirmationModule.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lnu/a$c;", "", "", "__typename", "Lnu/h;", "insurtechBasicHeading", "<init>", "(Ljava/lang/String;Lnu/h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lnu/h;", "()Lnu/h;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nu.a$c, reason: from toString */
    public static final /* data */ class Heading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechBasicHeading insurtechBasicHeading;

        public Heading(@NotNull String __typename, @NotNull InsurtechBasicHeading insurtechBasicHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechBasicHeading, "insurtechBasicHeading");
            this.__typename = __typename;
            this.insurtechBasicHeading = insurtechBasicHeading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechBasicHeading getInsurtechBasicHeading() {
            return this.insurtechBasicHeading;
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
            if (!(other instanceof Heading)) {
                return false;
            }
            Heading heading = (Heading) other;
            return Intrinsics.m123810e(this.__typename, heading.__typename) && Intrinsics.m123810e(this.insurtechBasicHeading, heading.insurtechBasicHeading);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechBasicHeading.hashCode();
        }

        @NotNull
        public String toString() {
            return "Heading(__typename=" + this.__typename + ", insurtechBasicHeading=" + this.insurtechBasicHeading + ")";
        }
    }

    /* compiled from: InsurtechBasicConfirmationModule.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lnu/a$d;", "", "", "__typename", "Lnu/q;", "insurtechClickstreamAnalytics", "<init>", "(Ljava/lang/String;Lnu/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lnu/q;", "()Lnu/q;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nu.a$d, reason: from toString */
    public static final /* data */ class OnInsurtechAnalyticsData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final InsurtechClickstreamAnalytics insurtechClickstreamAnalytics;

        public OnInsurtechAnalyticsData(@NotNull String __typename, InsurtechClickstreamAnalytics insurtechClickstreamAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.insurtechClickstreamAnalytics = insurtechClickstreamAnalytics;
        }

        /* renamed from: a, reason: from getter */
        public final InsurtechClickstreamAnalytics getInsurtechClickstreamAnalytics() {
            return this.insurtechClickstreamAnalytics;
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
            if (!(other instanceof OnInsurtechAnalyticsData)) {
                return false;
            }
            OnInsurtechAnalyticsData onInsurtechAnalyticsData = (OnInsurtechAnalyticsData) other;
            return Intrinsics.m123810e(this.__typename, onInsurtechAnalyticsData.__typename) && Intrinsics.m123810e(this.insurtechClickstreamAnalytics, onInsurtechAnalyticsData.insurtechClickstreamAnalytics);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            InsurtechClickstreamAnalytics insurtechClickstreamAnalytics = this.insurtechClickstreamAnalytics;
            return iHashCode + (insurtechClickstreamAnalytics == null ? 0 : insurtechClickstreamAnalytics.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnInsurtechAnalyticsData(__typename=" + this.__typename + ", insurtechClickstreamAnalytics=" + this.insurtechClickstreamAnalytics + ")";
        }
    }

    /* compiled from: InsurtechBasicConfirmationModule.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lnu/a$e;", "", "", "__typename", "Lku/y0;", "insurtechButtonFragment", "<init>", "(Ljava/lang/String;Lku/y0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/y0;", "()Lku/y0;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nu.a$e, reason: from toString */
    public static final /* data */ class PrimaryAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechButtonFragment insurtechButtonFragment;

        public PrimaryAction(@NotNull String __typename, @NotNull InsurtechButtonFragment insurtechButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechButtonFragment, "insurtechButtonFragment");
            this.__typename = __typename;
            this.insurtechButtonFragment = insurtechButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechButtonFragment getInsurtechButtonFragment() {
            return this.insurtechButtonFragment;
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
            if (!(other instanceof PrimaryAction)) {
                return false;
            }
            PrimaryAction primaryAction = (PrimaryAction) other;
            return Intrinsics.m123810e(this.__typename, primaryAction.__typename) && Intrinsics.m123810e(this.insurtechButtonFragment, primaryAction.insurtechButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrimaryAction(__typename=" + this.__typename + ", insurtechButtonFragment=" + this.insurtechButtonFragment + ")";
        }
    }

    public InsurtechBasicConfirmationModule(@NotNull ConfirmationDetails confirmationDetails, Heading heading, PrimaryAction primaryAction, DisplayAnalytics displayAnalytics) {
        Intrinsics.checkNotNullParameter(confirmationDetails, "confirmationDetails");
        this.confirmationDetails = confirmationDetails;
        this.heading = heading;
        this.primaryAction = primaryAction;
        this.displayAnalytics = displayAnalytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ConfirmationDetails getConfirmationDetails() {
        return this.confirmationDetails;
    }

    /* renamed from: b, reason: from getter */
    public final DisplayAnalytics getDisplayAnalytics() {
        return this.displayAnalytics;
    }

    /* renamed from: c, reason: from getter */
    public final Heading getHeading() {
        return this.heading;
    }

    /* renamed from: d, reason: from getter */
    public final PrimaryAction getPrimaryAction() {
        return this.primaryAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsurtechBasicConfirmationModule)) {
            return false;
        }
        InsurtechBasicConfirmationModule insurtechBasicConfirmationModule = (InsurtechBasicConfirmationModule) other;
        return Intrinsics.m123810e(this.confirmationDetails, insurtechBasicConfirmationModule.confirmationDetails) && Intrinsics.m123810e(this.heading, insurtechBasicConfirmationModule.heading) && Intrinsics.m123810e(this.primaryAction, insurtechBasicConfirmationModule.primaryAction) && Intrinsics.m123810e(this.displayAnalytics, insurtechBasicConfirmationModule.displayAnalytics);
    }

    public int hashCode() {
        int iHashCode = this.confirmationDetails.hashCode() * 31;
        Heading heading = this.heading;
        int iHashCode2 = (iHashCode + (heading == null ? 0 : heading.hashCode())) * 31;
        PrimaryAction primaryAction = this.primaryAction;
        int iHashCode3 = (iHashCode2 + (primaryAction == null ? 0 : primaryAction.hashCode())) * 31;
        DisplayAnalytics displayAnalytics = this.displayAnalytics;
        return iHashCode3 + (displayAnalytics != null ? displayAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InsurtechBasicConfirmationModule(confirmationDetails=" + this.confirmationDetails + ", heading=" + this.heading + ", primaryAction=" + this.primaryAction + ", displayAnalytics=" + this.displayAnalytics + ")";
    }
}
