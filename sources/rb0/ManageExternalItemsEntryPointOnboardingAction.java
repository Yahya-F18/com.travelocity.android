package rb0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import t50.TripsUISheetToolbar;

/* compiled from: ManageExternalItemsEntryPointOnboardingAction.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u001e\"&\u001c BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\u001c\u0010*R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b \u0010\u0013R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0006¢\u0006\f\n\u0004\b-\u0010!\u001a\u0004\b$\u0010#R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b(\u00100¨\u00061"}, m122960d2 = {"Lrb0/c1;", "Lma/m0;", "Lrb0/c1$a;", "analytics", "", "Lrb0/c1$b;", "illustrations", "Lrb0/c1$c;", "learnMoreButton", "Lrb0/c1$d;", "linkEmailButton", "", "primary", "secondaries", "Lrb0/c1$e;", "toolbar", "<init>", "(Lrb0/c1$a;Ljava/util/List;Lrb0/c1$c;Lrb0/c1$d;Ljava/lang/String;Ljava/util/List;Lrb0/c1$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lrb0/c1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrb0/c1$a;", "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lrb0/c1$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lrb0/c1$c;", "g", "Lrb0/c1$d;", "()Lrb0/c1$d;", "h", "Ljava/lang/String;", "i", "j", "Lrb0/c1$e;", "()Lrb0/c1$e;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rb0.c1, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ManageExternalItemsEntryPointOnboardingAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Analytics analytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Illustration> illustrations;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final LearnMoreButton learnMoreButton;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final LinkEmailButton linkEmailButton;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primary;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> secondaries;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final Toolbar toolbar;

    /* compiled from: ManageExternalItemsEntryPointOnboardingAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrb0/c1$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rb0.c1$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public Analytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, analytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: ManageExternalItemsEntryPointOnboardingAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrb0/c1$b;", "", "", "__typename", "Lrb0/p;", "illustratedContent", "<init>", "(Ljava/lang/String;Lrb0/p;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrb0/p;", "()Lrb0/p;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rb0.c1$b, reason: from toString */
    public static final /* data */ class Illustration {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IllustratedContent illustratedContent;

        public Illustration(@NotNull String __typename, @NotNull IllustratedContent illustratedContent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(illustratedContent, "illustratedContent");
            this.__typename = __typename;
            this.illustratedContent = illustratedContent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IllustratedContent getIllustratedContent() {
            return this.illustratedContent;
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
            if (!(other instanceof Illustration)) {
                return false;
            }
            Illustration illustration = (Illustration) other;
            return Intrinsics.m123810e(this.__typename, illustration.__typename) && Intrinsics.m123810e(this.illustratedContent, illustration.illustratedContent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.illustratedContent.hashCode();
        }

        @NotNull
        public String toString() {
            return "Illustration(__typename=" + this.__typename + ", illustratedContent=" + this.illustratedContent + ")";
        }
    }

    /* compiled from: ManageExternalItemsEntryPointOnboardingAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrb0/c1$c;", "", "", "__typename", "Lrb0/u1;", "manageExternalItemsLearnMoreActionButton", "<init>", "(Ljava/lang/String;Lrb0/u1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrb0/u1;", "()Lrb0/u1;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rb0.c1$c, reason: from toString */
    public static final /* data */ class LearnMoreButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ManageExternalItemsLearnMoreActionButton manageExternalItemsLearnMoreActionButton;

        public LearnMoreButton(@NotNull String __typename, @NotNull ManageExternalItemsLearnMoreActionButton manageExternalItemsLearnMoreActionButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(manageExternalItemsLearnMoreActionButton, "manageExternalItemsLearnMoreActionButton");
            this.__typename = __typename;
            this.manageExternalItemsLearnMoreActionButton = manageExternalItemsLearnMoreActionButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ManageExternalItemsLearnMoreActionButton getManageExternalItemsLearnMoreActionButton() {
            return this.manageExternalItemsLearnMoreActionButton;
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
            if (!(other instanceof LearnMoreButton)) {
                return false;
            }
            LearnMoreButton learnMoreButton = (LearnMoreButton) other;
            return Intrinsics.m123810e(this.__typename, learnMoreButton.__typename) && Intrinsics.m123810e(this.manageExternalItemsLearnMoreActionButton, learnMoreButton.manageExternalItemsLearnMoreActionButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.manageExternalItemsLearnMoreActionButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "LearnMoreButton(__typename=" + this.__typename + ", manageExternalItemsLearnMoreActionButton=" + this.manageExternalItemsLearnMoreActionButton + ")";
        }
    }

    /* compiled from: ManageExternalItemsEntryPointOnboardingAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrb0/c1$d;", "", "", "__typename", "Lrb0/c2;", "manageExternalItemsLinkEmailActionButton", "<init>", "(Ljava/lang/String;Lrb0/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrb0/c2;", "()Lrb0/c2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rb0.c1$d, reason: from toString */
    public static final /* data */ class LinkEmailButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ManageExternalItemsLinkEmailActionButton manageExternalItemsLinkEmailActionButton;

        public LinkEmailButton(@NotNull String __typename, @NotNull ManageExternalItemsLinkEmailActionButton manageExternalItemsLinkEmailActionButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(manageExternalItemsLinkEmailActionButton, "manageExternalItemsLinkEmailActionButton");
            this.__typename = __typename;
            this.manageExternalItemsLinkEmailActionButton = manageExternalItemsLinkEmailActionButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ManageExternalItemsLinkEmailActionButton getManageExternalItemsLinkEmailActionButton() {
            return this.manageExternalItemsLinkEmailActionButton;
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
            if (!(other instanceof LinkEmailButton)) {
                return false;
            }
            LinkEmailButton linkEmailButton = (LinkEmailButton) other;
            return Intrinsics.m123810e(this.__typename, linkEmailButton.__typename) && Intrinsics.m123810e(this.manageExternalItemsLinkEmailActionButton, linkEmailButton.manageExternalItemsLinkEmailActionButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.manageExternalItemsLinkEmailActionButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "LinkEmailButton(__typename=" + this.__typename + ", manageExternalItemsLinkEmailActionButton=" + this.manageExternalItemsLinkEmailActionButton + ")";
        }
    }

    /* compiled from: ManageExternalItemsEntryPointOnboardingAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrb0/c1$e;", "", "", "__typename", "Lt50/g4;", "tripsUISheetToolbar", "<init>", "(Ljava/lang/String;Lt50/g4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/g4;", "()Lt50/g4;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rb0.c1$e, reason: from toString */
    public static final /* data */ class Toolbar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUISheetToolbar tripsUISheetToolbar;

        public Toolbar(@NotNull String __typename, @NotNull TripsUISheetToolbar tripsUISheetToolbar) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUISheetToolbar, "tripsUISheetToolbar");
            this.__typename = __typename;
            this.tripsUISheetToolbar = tripsUISheetToolbar;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUISheetToolbar getTripsUISheetToolbar() {
            return this.tripsUISheetToolbar;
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
            if (!(other instanceof Toolbar)) {
                return false;
            }
            Toolbar toolbar = (Toolbar) other;
            return Intrinsics.m123810e(this.__typename, toolbar.__typename) && Intrinsics.m123810e(this.tripsUISheetToolbar, toolbar.tripsUISheetToolbar);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUISheetToolbar.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toolbar(__typename=" + this.__typename + ", tripsUISheetToolbar=" + this.tripsUISheetToolbar + ")";
        }
    }

    public ManageExternalItemsEntryPointOnboardingAction(@NotNull Analytics analytics, @NotNull List<Illustration> illustrations, @NotNull LearnMoreButton learnMoreButton, @NotNull LinkEmailButton linkEmailButton, @NotNull String primary, @NotNull List<String> secondaries, @NotNull Toolbar toolbar) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(illustrations, "illustrations");
        Intrinsics.checkNotNullParameter(learnMoreButton, "learnMoreButton");
        Intrinsics.checkNotNullParameter(linkEmailButton, "linkEmailButton");
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        this.analytics = analytics;
        this.illustrations = illustrations;
        this.learnMoreButton = learnMoreButton;
        this.linkEmailButton = linkEmailButton;
        this.primary = primary;
        this.secondaries = secondaries;
        this.toolbar = toolbar;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: b */
    public final List<Illustration> m198831b() {
        return this.illustrations;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final LearnMoreButton getLearnMoreButton() {
        return this.learnMoreButton;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final LinkEmailButton getLinkEmailButton() {
        return this.linkEmailButton;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManageExternalItemsEntryPointOnboardingAction)) {
            return false;
        }
        ManageExternalItemsEntryPointOnboardingAction manageExternalItemsEntryPointOnboardingAction = (ManageExternalItemsEntryPointOnboardingAction) other;
        return Intrinsics.m123810e(this.analytics, manageExternalItemsEntryPointOnboardingAction.analytics) && Intrinsics.m123810e(this.illustrations, manageExternalItemsEntryPointOnboardingAction.illustrations) && Intrinsics.m123810e(this.learnMoreButton, manageExternalItemsEntryPointOnboardingAction.learnMoreButton) && Intrinsics.m123810e(this.linkEmailButton, manageExternalItemsEntryPointOnboardingAction.linkEmailButton) && Intrinsics.m123810e(this.primary, manageExternalItemsEntryPointOnboardingAction.primary) && Intrinsics.m123810e(this.secondaries, manageExternalItemsEntryPointOnboardingAction.secondaries) && Intrinsics.m123810e(this.toolbar, manageExternalItemsEntryPointOnboardingAction.toolbar);
    }

    @NotNull
    /* renamed from: f */
    public final List<String> m198835f() {
        return this.secondaries;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final Toolbar getToolbar() {
        return this.toolbar;
    }

    public int hashCode() {
        return (((((((((((this.analytics.hashCode() * 31) + this.illustrations.hashCode()) * 31) + this.learnMoreButton.hashCode()) * 31) + this.linkEmailButton.hashCode()) * 31) + this.primary.hashCode()) * 31) + this.secondaries.hashCode()) * 31) + this.toolbar.hashCode();
    }

    @NotNull
    public String toString() {
        return "ManageExternalItemsEntryPointOnboardingAction(analytics=" + this.analytics + ", illustrations=" + this.illustrations + ", learnMoreButton=" + this.learnMoreButton + ", linkEmailButton=" + this.linkEmailButton + ", primary=" + this.primary + ", secondaries=" + this.secondaries + ", toolbar=" + this.toolbar + ")";
    }
}
