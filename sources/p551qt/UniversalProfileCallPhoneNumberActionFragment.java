package p551qt;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import java.util.List;
import ke.TelURI;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import tm.UniversalProfileInteractionAnalyticEvent;

/* compiled from: UniversalProfileCallPhoneNumberActionFragment.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u001a\u001eB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lqt/f;", "Lma/m0;", "", "__typename", "Lqt/f$b;", ULScreensKt.PHONE, "", "Lqt/f$a;", "analytics", "<init>", "(Ljava/lang/String;Lqt/f$b;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Lqt/f$b;", "b", "()Lqt/f$b;", PhoneLaunchActivity.TAG, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qt.f, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class UniversalProfileCallPhoneNumberActionFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Phone phone;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Analytic> analytics;

    /* compiled from: UniversalProfileCallPhoneNumberActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqt/f$a;", "", "", "__typename", "Ltm/o9;", "universalProfileInteractionAnalyticEvent", "<init>", "(Ljava/lang/String;Ltm/o9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/o9;", "()Ltm/o9;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qt.f$a, reason: from toString */
    public static final /* data */ class Analytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UniversalProfileInteractionAnalyticEvent universalProfileInteractionAnalyticEvent;

        public Analytic(@NotNull String __typename, UniversalProfileInteractionAnalyticEvent universalProfileInteractionAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.universalProfileInteractionAnalyticEvent = universalProfileInteractionAnalyticEvent;
        }

        /* renamed from: a, reason: from getter */
        public final UniversalProfileInteractionAnalyticEvent getUniversalProfileInteractionAnalyticEvent() {
            return this.universalProfileInteractionAnalyticEvent;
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
            return Intrinsics.m123810e(this.__typename, analytic.__typename) && Intrinsics.m123810e(this.universalProfileInteractionAnalyticEvent, analytic.universalProfileInteractionAnalyticEvent);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UniversalProfileInteractionAnalyticEvent universalProfileInteractionAnalyticEvent = this.universalProfileInteractionAnalyticEvent;
            return iHashCode + (universalProfileInteractionAnalyticEvent == null ? 0 : universalProfileInteractionAnalyticEvent.hashCode());
        }

        @NotNull
        public String toString() {
            return "Analytic(__typename=" + this.__typename + ", universalProfileInteractionAnalyticEvent=" + this.universalProfileInteractionAnalyticEvent + ")";
        }
    }

    /* compiled from: UniversalProfileCallPhoneNumberActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqt/f$b;", "", "", "__typename", "Lke/w2;", "telURI", "<init>", "(Ljava/lang/String;Lke/w2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/w2;", "()Lke/w2;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qt.f$b, reason: from toString */
    public static final /* data */ class Phone {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TelURI telURI;

        public Phone(@NotNull String __typename, @NotNull TelURI telURI) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(telURI, "telURI");
            this.__typename = __typename;
            this.telURI = telURI;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TelURI getTelURI() {
            return this.telURI;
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
            if (!(other instanceof Phone)) {
                return false;
            }
            Phone phone = (Phone) other;
            return Intrinsics.m123810e(this.__typename, phone.__typename) && Intrinsics.m123810e(this.telURI, phone.telURI);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.telURI.hashCode();
        }

        @NotNull
        public String toString() {
            return "Phone(__typename=" + this.__typename + ", telURI=" + this.telURI + ")";
        }
    }

    public UniversalProfileCallPhoneNumberActionFragment(@NotNull String __typename, @NotNull Phone phone, @NotNull List<Analytic> analytics) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.__typename = __typename;
        this.phone = phone;
        this.analytics = analytics;
    }

    @NotNull
    /* renamed from: a */
    public final List<Analytic> m196195a() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Phone getPhone() {
        return this.phone;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileCallPhoneNumberActionFragment)) {
            return false;
        }
        UniversalProfileCallPhoneNumberActionFragment universalProfileCallPhoneNumberActionFragment = (UniversalProfileCallPhoneNumberActionFragment) other;
        return Intrinsics.m123810e(this.__typename, universalProfileCallPhoneNumberActionFragment.__typename) && Intrinsics.m123810e(this.phone, universalProfileCallPhoneNumberActionFragment.phone) && Intrinsics.m123810e(this.analytics, universalProfileCallPhoneNumberActionFragment.analytics);
    }

    public int hashCode() {
        return (((this.__typename.hashCode() * 31) + this.phone.hashCode()) * 31) + this.analytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "UniversalProfileCallPhoneNumberActionFragment(__typename=" + this.__typename + ", phone=" + this.phone + ", analytics=" + this.analytics + ")";
    }
}
