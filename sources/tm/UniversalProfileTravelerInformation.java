package tm;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileTravelerInformation.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001:\u0006\u001e!\u001c#+/BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001c\u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b#\u0010(R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00061"}, m122960d2 = {"Ltm/zd;", "Lma/m0;", "Ltm/zd$e;", "heading", "Ltm/zd$c;", "basicInformation", "Ltm/zd$d;", "contactInformation", "Ltm/zd$f;", "moreDetails", "Ltm/zd$a;", "additionalTravelers", "", "Ltm/zd$b;", "analytics", "<init>", "(Ltm/zd$e;Ltm/zd$c;Ltm/zd$d;Ltm/zd$f;Ltm/zd$a;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ltm/zd$e;", "e", "()Ltm/zd$e;", "Ltm/zd$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ltm/zd$c;", PhoneLaunchActivity.TAG, "Ltm/zd$d;", "()Ltm/zd$d;", "g", "Ltm/zd$f;", "()Ltm/zd$f;", "h", "Ltm/zd$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ltm/zd$a;", "i", "Ljava/util/List;", "b", "()Ljava/util/List;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm.zd, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class UniversalProfileTravelerInformation implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Heading heading;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final BasicInformation basicInformation;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContactInformation contactInformation;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final MoreDetails moreDetails;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final AdditionalTravelers additionalTravelers;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Analytic> analytics;

    /* compiled from: UniversalProfileTravelerInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/zd$a;", "", "", "__typename", "Ltm/d1;", "universalProfileAdditionalTravelers", "<init>", "(Ljava/lang/String;Ltm/d1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/d1;", "()Ltm/d1;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.zd$a, reason: from toString */
    public static final /* data */ class AdditionalTravelers {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileAdditionalTravelers universalProfileAdditionalTravelers;

        public AdditionalTravelers(@NotNull String __typename, @NotNull UniversalProfileAdditionalTravelers universalProfileAdditionalTravelers) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileAdditionalTravelers, "universalProfileAdditionalTravelers");
            this.__typename = __typename;
            this.universalProfileAdditionalTravelers = universalProfileAdditionalTravelers;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileAdditionalTravelers getUniversalProfileAdditionalTravelers() {
            return this.universalProfileAdditionalTravelers;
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
            if (!(other instanceof AdditionalTravelers)) {
                return false;
            }
            AdditionalTravelers additionalTravelers = (AdditionalTravelers) other;
            return Intrinsics.m123810e(this.__typename, additionalTravelers.__typename) && Intrinsics.m123810e(this.universalProfileAdditionalTravelers, additionalTravelers.universalProfileAdditionalTravelers);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileAdditionalTravelers.hashCode();
        }

        @NotNull
        public String toString() {
            return "AdditionalTravelers(__typename=" + this.__typename + ", universalProfileAdditionalTravelers=" + this.universalProfileAdditionalTravelers + ")";
        }
    }

    /* compiled from: UniversalProfileTravelerInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/zd$b;", "", "", "__typename", "Ltm/n8;", "universalProfileImpressionAnalyticEvent", "<init>", "(Ljava/lang/String;Ltm/n8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/n8;", "()Ltm/n8;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.zd$b, reason: from toString */
    public static final /* data */ class Analytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UniversalProfileImpressionAnalyticEvent universalProfileImpressionAnalyticEvent;

        public Analytic(@NotNull String __typename, UniversalProfileImpressionAnalyticEvent universalProfileImpressionAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.universalProfileImpressionAnalyticEvent = universalProfileImpressionAnalyticEvent;
        }

        /* renamed from: a, reason: from getter */
        public final UniversalProfileImpressionAnalyticEvent getUniversalProfileImpressionAnalyticEvent() {
            return this.universalProfileImpressionAnalyticEvent;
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
            if (!(other instanceof Analytic)) {
                return false;
            }
            Analytic analytic = (Analytic) other;
            return Intrinsics.m123810e(this.__typename, analytic.__typename) && Intrinsics.m123810e(this.universalProfileImpressionAnalyticEvent, analytic.universalProfileImpressionAnalyticEvent);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UniversalProfileImpressionAnalyticEvent universalProfileImpressionAnalyticEvent = this.universalProfileImpressionAnalyticEvent;
            return iHashCode + (universalProfileImpressionAnalyticEvent == null ? 0 : universalProfileImpressionAnalyticEvent.hashCode());
        }

        @NotNull
        public String toString() {
            return "Analytic(__typename=" + this.__typename + ", universalProfileImpressionAnalyticEvent=" + this.universalProfileImpressionAnalyticEvent + ")";
        }
    }

    /* compiled from: UniversalProfileTravelerInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/zd$c;", "", "", "__typename", "Ltm/p8;", "universalProfileInformation", "<init>", "(Ljava/lang/String;Ltm/p8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/p8;", "()Ltm/p8;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.zd$c, reason: from toString */
    public static final /* data */ class BasicInformation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileInformation universalProfileInformation;

        public BasicInformation(@NotNull String __typename, @NotNull UniversalProfileInformation universalProfileInformation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileInformation, "universalProfileInformation");
            this.__typename = __typename;
            this.universalProfileInformation = universalProfileInformation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileInformation getUniversalProfileInformation() {
            return this.universalProfileInformation;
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
            if (!(other instanceof BasicInformation)) {
                return false;
            }
            BasicInformation basicInformation = (BasicInformation) other;
            return Intrinsics.m123810e(this.__typename, basicInformation.__typename) && Intrinsics.m123810e(this.universalProfileInformation, basicInformation.universalProfileInformation);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileInformation.hashCode();
        }

        @NotNull
        public String toString() {
            return "BasicInformation(__typename=" + this.__typename + ", universalProfileInformation=" + this.universalProfileInformation + ")";
        }
    }

    /* compiled from: UniversalProfileTravelerInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/zd$d;", "", "", "__typename", "Ltm/p8;", "universalProfileInformation", "<init>", "(Ljava/lang/String;Ltm/p8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/p8;", "()Ltm/p8;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.zd$d, reason: from toString */
    public static final /* data */ class ContactInformation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileInformation universalProfileInformation;

        public ContactInformation(@NotNull String __typename, @NotNull UniversalProfileInformation universalProfileInformation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileInformation, "universalProfileInformation");
            this.__typename = __typename;
            this.universalProfileInformation = universalProfileInformation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileInformation getUniversalProfileInformation() {
            return this.universalProfileInformation;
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
            if (!(other instanceof ContactInformation)) {
                return false;
            }
            ContactInformation contactInformation = (ContactInformation) other;
            return Intrinsics.m123810e(this.__typename, contactInformation.__typename) && Intrinsics.m123810e(this.universalProfileInformation, contactInformation.universalProfileInformation);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileInformation.hashCode();
        }

        @NotNull
        public String toString() {
            return "ContactInformation(__typename=" + this.__typename + ", universalProfileInformation=" + this.universalProfileInformation + ")";
        }
    }

    /* compiled from: UniversalProfileTravelerInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/zd$e;", "", "", "__typename", "Ltm/j8;", "universalProfileHeading", "<init>", "(Ljava/lang/String;Ltm/j8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/j8;", "()Ltm/j8;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.zd$e, reason: from toString */
    public static final /* data */ class Heading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileHeading universalProfileHeading;

        public Heading(@NotNull String __typename, @NotNull UniversalProfileHeading universalProfileHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileHeading, "universalProfileHeading");
            this.__typename = __typename;
            this.universalProfileHeading = universalProfileHeading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileHeading getUniversalProfileHeading() {
            return this.universalProfileHeading;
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
            return Intrinsics.m123810e(this.__typename, heading.__typename) && Intrinsics.m123810e(this.universalProfileHeading, heading.universalProfileHeading);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileHeading.hashCode();
        }

        @NotNull
        public String toString() {
            return "Heading(__typename=" + this.__typename + ", universalProfileHeading=" + this.universalProfileHeading + ")";
        }
    }

    /* compiled from: UniversalProfileTravelerInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/zd$f;", "", "", "__typename", "Ltm/ga;", "universalProfileMoreDetails", "<init>", "(Ljava/lang/String;Ltm/ga;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/ga;", "()Ltm/ga;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.zd$f, reason: from toString */
    public static final /* data */ class MoreDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileMoreDetails universalProfileMoreDetails;

        public MoreDetails(@NotNull String __typename, @NotNull UniversalProfileMoreDetails universalProfileMoreDetails) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileMoreDetails, "universalProfileMoreDetails");
            this.__typename = __typename;
            this.universalProfileMoreDetails = universalProfileMoreDetails;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileMoreDetails getUniversalProfileMoreDetails() {
            return this.universalProfileMoreDetails;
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
            if (!(other instanceof MoreDetails)) {
                return false;
            }
            MoreDetails moreDetails = (MoreDetails) other;
            return Intrinsics.m123810e(this.__typename, moreDetails.__typename) && Intrinsics.m123810e(this.universalProfileMoreDetails, moreDetails.universalProfileMoreDetails);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileMoreDetails.hashCode();
        }

        @NotNull
        public String toString() {
            return "MoreDetails(__typename=" + this.__typename + ", universalProfileMoreDetails=" + this.universalProfileMoreDetails + ")";
        }
    }

    public UniversalProfileTravelerInformation(Heading heading, @NotNull BasicInformation basicInformation, @NotNull ContactInformation contactInformation, MoreDetails moreDetails, AdditionalTravelers additionalTravelers, @NotNull List<Analytic> analytics) {
        Intrinsics.checkNotNullParameter(basicInformation, "basicInformation");
        Intrinsics.checkNotNullParameter(contactInformation, "contactInformation");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.heading = heading;
        this.basicInformation = basicInformation;
        this.contactInformation = contactInformation;
        this.moreDetails = moreDetails;
        this.additionalTravelers = additionalTravelers;
        this.analytics = analytics;
    }

    /* renamed from: a, reason: from getter */
    public final AdditionalTravelers getAdditionalTravelers() {
        return this.additionalTravelers;
    }

    @NotNull
    /* renamed from: b */
    public final List<Analytic> m232214b() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final BasicInformation getBasicInformation() {
        return this.basicInformation;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final ContactInformation getContactInformation() {
        return this.contactInformation;
    }

    /* renamed from: e, reason: from getter */
    public final Heading getHeading() {
        return this.heading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileTravelerInformation)) {
            return false;
        }
        UniversalProfileTravelerInformation universalProfileTravelerInformation = (UniversalProfileTravelerInformation) other;
        return Intrinsics.m123810e(this.heading, universalProfileTravelerInformation.heading) && Intrinsics.m123810e(this.basicInformation, universalProfileTravelerInformation.basicInformation) && Intrinsics.m123810e(this.contactInformation, universalProfileTravelerInformation.contactInformation) && Intrinsics.m123810e(this.moreDetails, universalProfileTravelerInformation.moreDetails) && Intrinsics.m123810e(this.additionalTravelers, universalProfileTravelerInformation.additionalTravelers) && Intrinsics.m123810e(this.analytics, universalProfileTravelerInformation.analytics);
    }

    /* renamed from: f, reason: from getter */
    public final MoreDetails getMoreDetails() {
        return this.moreDetails;
    }

    public int hashCode() {
        Heading heading = this.heading;
        int iHashCode = (((((heading == null ? 0 : heading.hashCode()) * 31) + this.basicInformation.hashCode()) * 31) + this.contactInformation.hashCode()) * 31;
        MoreDetails moreDetails = this.moreDetails;
        int iHashCode2 = (iHashCode + (moreDetails == null ? 0 : moreDetails.hashCode())) * 31;
        AdditionalTravelers additionalTravelers = this.additionalTravelers;
        return ((iHashCode2 + (additionalTravelers != null ? additionalTravelers.hashCode() : 0)) * 31) + this.analytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "UniversalProfileTravelerInformation(heading=" + this.heading + ", basicInformation=" + this.basicInformation + ", contactInformation=" + this.contactInformation + ", moreDetails=" + this.moreDetails + ", additionalTravelers=" + this.additionalTravelers + ", analytics=" + this.analytics + ")";
    }
}
