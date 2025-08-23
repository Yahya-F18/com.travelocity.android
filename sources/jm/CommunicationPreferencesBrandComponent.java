package jm;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStandardMessagingCard;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import tm.UniversalProfilePageViewAnalyticEvent;
import tm.UniversalProfileStandardLink;
import tm.UniversalProfileStandardLinkManageEmail;

/* compiled from: CommunicationPreferencesBrandComponent.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001:\u0006%#*\u001e!4BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010'\u001a\u0004\b#\u0010(R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b \u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b\u001e\u0010.R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b!\u00101R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105¨\u00066"}, m122960d2 = {"Ljm/d;", "Lma/m0;", "", "__typename", "title", "Ljm/d$b;", "bookings", "Ljm/d$f;", "shoppings", "Ljm/d$c;", "commPrefsPrivacyStatement", "Ljm/d$d;", "manageEmailPreferences", "Ljm/d$e;", "messageBanner", "", "Ljm/d$a;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljm/d$b;Ljm/d$f;Ljm/d$c;Ljm/d$d;Ljm/d$e;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "h", "e", "g", PhoneLaunchActivity.TAG, "Ljm/d$b;", "b", "()Ljm/d$b;", "Ljm/d$f;", "()Ljm/d$f;", "Ljm/d$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljm/d$c;", "i", "Ljm/d$d;", "()Ljm/d$d;", "j", "Ljm/d$e;", "()Ljm/d$e;", "k", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm.d, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class CommunicationPreferencesBrandComponent implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Bookings bookings;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Shoppings shoppings;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final CommPrefsPrivacyStatement commPrefsPrivacyStatement;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final ManageEmailPreferences manageEmailPreferences;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final MessageBanner messageBanner;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Analytic> analytics;

    /* compiled from: CommunicationPreferencesBrandComponent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljm/d$a;", "", "", "__typename", "Ltm/za;", "universalProfilePageViewAnalyticEvent", "<init>", "(Ljava/lang/String;Ltm/za;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/za;", "()Ltm/za;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jm.d$a, reason: from toString */
    public static final /* data */ class Analytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UniversalProfilePageViewAnalyticEvent universalProfilePageViewAnalyticEvent;

        public Analytic(@NotNull String __typename, UniversalProfilePageViewAnalyticEvent universalProfilePageViewAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.universalProfilePageViewAnalyticEvent = universalProfilePageViewAnalyticEvent;
        }

        /* renamed from: a, reason: from getter */
        public final UniversalProfilePageViewAnalyticEvent getUniversalProfilePageViewAnalyticEvent() {
            return this.universalProfilePageViewAnalyticEvent;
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
            return Intrinsics.m123810e(this.__typename, analytic.__typename) && Intrinsics.m123810e(this.universalProfilePageViewAnalyticEvent, analytic.universalProfilePageViewAnalyticEvent);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UniversalProfilePageViewAnalyticEvent universalProfilePageViewAnalyticEvent = this.universalProfilePageViewAnalyticEvent;
            return iHashCode + (universalProfilePageViewAnalyticEvent == null ? 0 : universalProfilePageViewAnalyticEvent.hashCode());
        }

        @NotNull
        public String toString() {
            return "Analytic(__typename=" + this.__typename + ", universalProfilePageViewAnalyticEvent=" + this.universalProfilePageViewAnalyticEvent + ")";
        }
    }

    /* compiled from: CommunicationPreferencesBrandComponent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljm/d$b;", "", "", "__typename", "Ljm/y;", "communicationPreferencesOptionsComponent", "<init>", "(Ljava/lang/String;Ljm/y;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljm/y;", "()Ljm/y;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jm.d$b, reason: from toString */
    public static final /* data */ class Bookings {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CommunicationPreferencesOptionsComponent communicationPreferencesOptionsComponent;

        public Bookings(@NotNull String __typename, @NotNull CommunicationPreferencesOptionsComponent communicationPreferencesOptionsComponent) {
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
            if (!(other instanceof Bookings)) {
                return false;
            }
            Bookings bookings = (Bookings) other;
            return Intrinsics.m123810e(this.__typename, bookings.__typename) && Intrinsics.m123810e(this.communicationPreferencesOptionsComponent, bookings.communicationPreferencesOptionsComponent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.communicationPreferencesOptionsComponent.hashCode();
        }

        @NotNull
        public String toString() {
            return "Bookings(__typename=" + this.__typename + ", communicationPreferencesOptionsComponent=" + this.communicationPreferencesOptionsComponent + ")";
        }
    }

    /* compiled from: CommunicationPreferencesBrandComponent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljm/d$c;", "", "", "__typename", "Ltm/dd;", "universalProfileStandardLink", "<init>", "(Ljava/lang/String;Ltm/dd;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/dd;", "()Ltm/dd;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jm.d$c, reason: from toString */
    public static final /* data */ class CommPrefsPrivacyStatement {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileStandardLink universalProfileStandardLink;

        public CommPrefsPrivacyStatement(@NotNull String __typename, @NotNull UniversalProfileStandardLink universalProfileStandardLink) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileStandardLink, "universalProfileStandardLink");
            this.__typename = __typename;
            this.universalProfileStandardLink = universalProfileStandardLink;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileStandardLink getUniversalProfileStandardLink() {
            return this.universalProfileStandardLink;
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
            if (!(other instanceof CommPrefsPrivacyStatement)) {
                return false;
            }
            CommPrefsPrivacyStatement commPrefsPrivacyStatement = (CommPrefsPrivacyStatement) other;
            return Intrinsics.m123810e(this.__typename, commPrefsPrivacyStatement.__typename) && Intrinsics.m123810e(this.universalProfileStandardLink, commPrefsPrivacyStatement.universalProfileStandardLink);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileStandardLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "CommPrefsPrivacyStatement(__typename=" + this.__typename + ", universalProfileStandardLink=" + this.universalProfileStandardLink + ")";
        }
    }

    /* compiled from: CommunicationPreferencesBrandComponent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljm/d$d;", "", "", "__typename", "Ltm/gd;", "universalProfileStandardLinkManageEmail", "<init>", "(Ljava/lang/String;Ltm/gd;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/gd;", "()Ltm/gd;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jm.d$d, reason: from toString */
    public static final /* data */ class ManageEmailPreferences {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileStandardLinkManageEmail universalProfileStandardLinkManageEmail;

        public ManageEmailPreferences(@NotNull String __typename, @NotNull UniversalProfileStandardLinkManageEmail universalProfileStandardLinkManageEmail) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileStandardLinkManageEmail, "universalProfileStandardLinkManageEmail");
            this.__typename = __typename;
            this.universalProfileStandardLinkManageEmail = universalProfileStandardLinkManageEmail;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileStandardLinkManageEmail getUniversalProfileStandardLinkManageEmail() {
            return this.universalProfileStandardLinkManageEmail;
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
            if (!(other instanceof ManageEmailPreferences)) {
                return false;
            }
            ManageEmailPreferences manageEmailPreferences = (ManageEmailPreferences) other;
            return Intrinsics.m123810e(this.__typename, manageEmailPreferences.__typename) && Intrinsics.m123810e(this.universalProfileStandardLinkManageEmail, manageEmailPreferences.universalProfileStandardLinkManageEmail);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileStandardLinkManageEmail.hashCode();
        }

        @NotNull
        public String toString() {
            return "ManageEmailPreferences(__typename=" + this.__typename + ", universalProfileStandardLinkManageEmail=" + this.universalProfileStandardLinkManageEmail + ")";
        }
    }

    /* compiled from: CommunicationPreferencesBrandComponent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljm/d$e;", "", "", "__typename", "Lge/b8;", "egdsStandardMessagingCard", "<init>", "(Ljava/lang/String;Lge/b8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/b8;", "()Lge/b8;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jm.d$e, reason: from toString */
    public static final /* data */ class MessageBanner {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStandardMessagingCard egdsStandardMessagingCard;

        public MessageBanner(@NotNull String __typename, @NotNull EgdsStandardMessagingCard egdsStandardMessagingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStandardMessagingCard, "egdsStandardMessagingCard");
            this.__typename = __typename;
            this.egdsStandardMessagingCard = egdsStandardMessagingCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStandardMessagingCard getEgdsStandardMessagingCard() {
            return this.egdsStandardMessagingCard;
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
            if (!(other instanceof MessageBanner)) {
                return false;
            }
            MessageBanner messageBanner = (MessageBanner) other;
            return Intrinsics.m123810e(this.__typename, messageBanner.__typename) && Intrinsics.m123810e(this.egdsStandardMessagingCard, messageBanner.egdsStandardMessagingCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStandardMessagingCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "MessageBanner(__typename=" + this.__typename + ", egdsStandardMessagingCard=" + this.egdsStandardMessagingCard + ")";
        }
    }

    /* compiled from: CommunicationPreferencesBrandComponent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljm/d$f;", "", "", "__typename", "Ljm/y;", "communicationPreferencesOptionsComponent", "<init>", "(Ljava/lang/String;Ljm/y;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljm/y;", "()Ljm/y;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jm.d$f, reason: from toString */
    public static final /* data */ class Shoppings {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CommunicationPreferencesOptionsComponent communicationPreferencesOptionsComponent;

        public Shoppings(@NotNull String __typename, @NotNull CommunicationPreferencesOptionsComponent communicationPreferencesOptionsComponent) {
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
            if (!(other instanceof Shoppings)) {
                return false;
            }
            Shoppings shoppings = (Shoppings) other;
            return Intrinsics.m123810e(this.__typename, shoppings.__typename) && Intrinsics.m123810e(this.communicationPreferencesOptionsComponent, shoppings.communicationPreferencesOptionsComponent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.communicationPreferencesOptionsComponent.hashCode();
        }

        @NotNull
        public String toString() {
            return "Shoppings(__typename=" + this.__typename + ", communicationPreferencesOptionsComponent=" + this.communicationPreferencesOptionsComponent + ")";
        }
    }

    public CommunicationPreferencesBrandComponent(@NotNull String __typename, @NotNull String title, Bookings bookings, Shoppings shoppings, CommPrefsPrivacyStatement commPrefsPrivacyStatement, ManageEmailPreferences manageEmailPreferences, MessageBanner messageBanner, @NotNull List<Analytic> analytics) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.__typename = __typename;
        this.title = title;
        this.bookings = bookings;
        this.shoppings = shoppings;
        this.commPrefsPrivacyStatement = commPrefsPrivacyStatement;
        this.manageEmailPreferences = manageEmailPreferences;
        this.messageBanner = messageBanner;
        this.analytics = analytics;
    }

    @NotNull
    /* renamed from: a */
    public final List<Analytic> m111070a() {
        return this.analytics;
    }

    /* renamed from: b, reason: from getter */
    public final Bookings getBookings() {
        return this.bookings;
    }

    /* renamed from: c, reason: from getter */
    public final CommPrefsPrivacyStatement getCommPrefsPrivacyStatement() {
        return this.commPrefsPrivacyStatement;
    }

    /* renamed from: d, reason: from getter */
    public final ManageEmailPreferences getManageEmailPreferences() {
        return this.manageEmailPreferences;
    }

    /* renamed from: e, reason: from getter */
    public final MessageBanner getMessageBanner() {
        return this.messageBanner;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommunicationPreferencesBrandComponent)) {
            return false;
        }
        CommunicationPreferencesBrandComponent communicationPreferencesBrandComponent = (CommunicationPreferencesBrandComponent) other;
        return Intrinsics.m123810e(this.__typename, communicationPreferencesBrandComponent.__typename) && Intrinsics.m123810e(this.title, communicationPreferencesBrandComponent.title) && Intrinsics.m123810e(this.bookings, communicationPreferencesBrandComponent.bookings) && Intrinsics.m123810e(this.shoppings, communicationPreferencesBrandComponent.shoppings) && Intrinsics.m123810e(this.commPrefsPrivacyStatement, communicationPreferencesBrandComponent.commPrefsPrivacyStatement) && Intrinsics.m123810e(this.manageEmailPreferences, communicationPreferencesBrandComponent.manageEmailPreferences) && Intrinsics.m123810e(this.messageBanner, communicationPreferencesBrandComponent.messageBanner) && Intrinsics.m123810e(this.analytics, communicationPreferencesBrandComponent.analytics);
    }

    /* renamed from: f, reason: from getter */
    public final Shoppings getShoppings() {
        return this.shoppings;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = ((this.__typename.hashCode() * 31) + this.title.hashCode()) * 31;
        Bookings bookings = this.bookings;
        int iHashCode2 = (iHashCode + (bookings == null ? 0 : bookings.hashCode())) * 31;
        Shoppings shoppings = this.shoppings;
        int iHashCode3 = (iHashCode2 + (shoppings == null ? 0 : shoppings.hashCode())) * 31;
        CommPrefsPrivacyStatement commPrefsPrivacyStatement = this.commPrefsPrivacyStatement;
        int iHashCode4 = (iHashCode3 + (commPrefsPrivacyStatement == null ? 0 : commPrefsPrivacyStatement.hashCode())) * 31;
        ManageEmailPreferences manageEmailPreferences = this.manageEmailPreferences;
        int iHashCode5 = (iHashCode4 + (manageEmailPreferences == null ? 0 : manageEmailPreferences.hashCode())) * 31;
        MessageBanner messageBanner = this.messageBanner;
        return ((iHashCode5 + (messageBanner != null ? messageBanner.hashCode() : 0)) * 31) + this.analytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "CommunicationPreferencesBrandComponent(__typename=" + this.__typename + ", title=" + this.title + ", bookings=" + this.bookings + ", shoppings=" + this.shoppings + ", commPrefsPrivacyStatement=" + this.commPrefsPrivacyStatement + ", manageEmailPreferences=" + this.manageEmailPreferences + ", messageBanner=" + this.messageBanner + ", analytics=" + this.analytics + ")";
    }
}
