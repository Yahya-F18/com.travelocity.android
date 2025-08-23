package jm;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import tm.UniversalProfileImpressionAnalyticEvent;

/* compiled from: CommunicationPreferencesMainComponent.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u001d!%B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u0018\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Ljm/p;", "Lma/m0;", "", "__typename", "title", "Ljm/p$b;", "communicationBrandPreferences", "Ljm/p$c;", "sharedGlobalPreferences", "", "Ljm/p$a;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljm/p$b;Ljm/p$c;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "Ljm/p$b;", "b", "()Ljm/p$b;", "g", "Ljm/p$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljm/p$c;", "h", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm.p, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class CommunicationPreferencesMainComponent implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final CommunicationBrandPreferences communicationBrandPreferences;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final SharedGlobalPreferences sharedGlobalPreferences;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Analytic> analytics;

    /* compiled from: CommunicationPreferencesMainComponent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljm/p$a;", "", "", "__typename", "Ltm/n8;", "universalProfileImpressionAnalyticEvent", "<init>", "(Ljava/lang/String;Ltm/n8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/n8;", "()Ltm/n8;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jm.p$a, reason: from toString */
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

    /* compiled from: CommunicationPreferencesMainComponent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljm/p$b;", "", "", "__typename", "Ljm/y;", "communicationPreferencesOptionsComponent", "<init>", "(Ljava/lang/String;Ljm/y;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljm/y;", "()Ljm/y;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jm.p$b, reason: from toString */
    public static final /* data */ class CommunicationBrandPreferences {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CommunicationPreferencesOptionsComponent communicationPreferencesOptionsComponent;

        public CommunicationBrandPreferences(@NotNull String __typename, @NotNull CommunicationPreferencesOptionsComponent communicationPreferencesOptionsComponent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(communicationPreferencesOptionsComponent, "communicationPreferencesOptionsComponent");
            this.__typename = __typename;
            this.communicationPreferencesOptionsComponent = communicationPreferencesOptionsComponent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CommunicationPreferencesOptionsComponent getCommunicationPreferencesOptionsComponent() {
            return this.communicationPreferencesOptionsComponent;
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
            if (!(other instanceof CommunicationBrandPreferences)) {
                return false;
            }
            CommunicationBrandPreferences communicationBrandPreferences = (CommunicationBrandPreferences) other;
            return Intrinsics.m123810e(this.__typename, communicationBrandPreferences.__typename) && Intrinsics.m123810e(this.communicationPreferencesOptionsComponent, communicationBrandPreferences.communicationPreferencesOptionsComponent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.communicationPreferencesOptionsComponent.hashCode();
        }

        @NotNull
        public String toString() {
            return "CommunicationBrandPreferences(__typename=" + this.__typename + ", communicationPreferencesOptionsComponent=" + this.communicationPreferencesOptionsComponent + ")";
        }
    }

    /* compiled from: CommunicationPreferencesMainComponent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljm/p$c;", "", "", "__typename", "Ljm/y;", "communicationPreferencesOptionsComponent", "<init>", "(Ljava/lang/String;Ljm/y;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljm/y;", "()Ljm/y;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jm.p$c, reason: from toString */
    public static final /* data */ class SharedGlobalPreferences {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CommunicationPreferencesOptionsComponent communicationPreferencesOptionsComponent;

        public SharedGlobalPreferences(@NotNull String __typename, @NotNull CommunicationPreferencesOptionsComponent communicationPreferencesOptionsComponent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(communicationPreferencesOptionsComponent, "communicationPreferencesOptionsComponent");
            this.__typename = __typename;
            this.communicationPreferencesOptionsComponent = communicationPreferencesOptionsComponent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CommunicationPreferencesOptionsComponent getCommunicationPreferencesOptionsComponent() {
            return this.communicationPreferencesOptionsComponent;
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
            if (!(other instanceof SharedGlobalPreferences)) {
                return false;
            }
            SharedGlobalPreferences sharedGlobalPreferences = (SharedGlobalPreferences) other;
            return Intrinsics.m123810e(this.__typename, sharedGlobalPreferences.__typename) && Intrinsics.m123810e(this.communicationPreferencesOptionsComponent, sharedGlobalPreferences.communicationPreferencesOptionsComponent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.communicationPreferencesOptionsComponent.hashCode();
        }

        @NotNull
        public String toString() {
            return "SharedGlobalPreferences(__typename=" + this.__typename + ", communicationPreferencesOptionsComponent=" + this.communicationPreferencesOptionsComponent + ")";
        }
    }

    public CommunicationPreferencesMainComponent(@NotNull String __typename, @NotNull String title, CommunicationBrandPreferences communicationBrandPreferences, SharedGlobalPreferences sharedGlobalPreferences, @NotNull List<Analytic> analytics) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.__typename = __typename;
        this.title = title;
        this.communicationBrandPreferences = communicationBrandPreferences;
        this.sharedGlobalPreferences = sharedGlobalPreferences;
        this.analytics = analytics;
    }

    @NotNull
    /* renamed from: a */
    public final List<Analytic> m111209a() {
        return this.analytics;
    }

    /* renamed from: b, reason: from getter */
    public final CommunicationBrandPreferences getCommunicationBrandPreferences() {
        return this.communicationBrandPreferences;
    }

    /* renamed from: c, reason: from getter */
    public final SharedGlobalPreferences getSharedGlobalPreferences() {
        return this.sharedGlobalPreferences;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommunicationPreferencesMainComponent)) {
            return false;
        }
        CommunicationPreferencesMainComponent communicationPreferencesMainComponent = (CommunicationPreferencesMainComponent) other;
        return Intrinsics.m123810e(this.__typename, communicationPreferencesMainComponent.__typename) && Intrinsics.m123810e(this.title, communicationPreferencesMainComponent.title) && Intrinsics.m123810e(this.communicationBrandPreferences, communicationPreferencesMainComponent.communicationBrandPreferences) && Intrinsics.m123810e(this.sharedGlobalPreferences, communicationPreferencesMainComponent.sharedGlobalPreferences) && Intrinsics.m123810e(this.analytics, communicationPreferencesMainComponent.analytics);
    }

    public int hashCode() {
        int iHashCode = ((this.__typename.hashCode() * 31) + this.title.hashCode()) * 31;
        CommunicationBrandPreferences communicationBrandPreferences = this.communicationBrandPreferences;
        int iHashCode2 = (iHashCode + (communicationBrandPreferences == null ? 0 : communicationBrandPreferences.hashCode())) * 31;
        SharedGlobalPreferences sharedGlobalPreferences = this.sharedGlobalPreferences;
        return ((iHashCode2 + (sharedGlobalPreferences != null ? sharedGlobalPreferences.hashCode() : 0)) * 31) + this.analytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "CommunicationPreferencesMainComponent(__typename=" + this.__typename + ", title=" + this.title + ", communicationBrandPreferences=" + this.communicationBrandPreferences + ", sharedGlobalPreferences=" + this.sharedGlobalPreferences + ", analytics=" + this.analytics + ")";
    }
}
