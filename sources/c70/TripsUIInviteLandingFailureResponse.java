package c70;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBulletedList;
import java.util.List;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import t50.TripsUIToolbar;

/* compiled from: TripsUIInviteLandingFailureResponse.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u001a\u001e\"\u001c\u0018B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u0018\u0010\u000fR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001c\u0010(¨\u0006)"}, m122960d2 = {"Lc70/c;", "Lma/m0;", "Lc70/c$a;", "impressionAnalytics", "Lc70/c$b;", "navToolbar", "Lc70/c$c;", "nextStepsSection", "", "primary", "", "secondaries", "<init>", "(Lc70/c$a;Lc70/c$b;Lc70/c$c;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lc70/c$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lc70/c$a;", "e", "Lc70/c$b;", "b", "()Lc70/c$b;", PhoneLaunchActivity.TAG, "Lc70/c$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lc70/c$c;", "g", "Ljava/lang/String;", "h", "Ljava/util/List;", "()Ljava/util/List;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c70.c, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIInviteLandingFailureResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final ImpressionAnalytics impressionAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final NavToolbar navToolbar;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final NextStepsSection nextStepsSection;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primary;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> secondaries;

    /* compiled from: TripsUIInviteLandingFailureResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lc70/c$a;", "", "", "__typename", "Lke/n;", "clientSideImpressionEventAnalytics", "<init>", "(Ljava/lang/String;Lke/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/n;", "()Lke/n;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c70.c$a, reason: from toString */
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

    /* compiled from: TripsUIInviteLandingFailureResponse.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lc70/c$b;", "", "Lc70/c$e;", "toolbar", "<init>", "(Lc70/c$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lc70/c$e;", "()Lc70/c$e;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c70.c$b, reason: from toString */
    public static final /* data */ class NavToolbar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Toolbar toolbar;

        public NavToolbar(@NotNull Toolbar toolbar) {
            Intrinsics.checkNotNullParameter(toolbar, "toolbar");
            this.toolbar = toolbar;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Toolbar getToolbar() {
            return this.toolbar;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavToolbar) && Intrinsics.m123810e(this.toolbar, ((NavToolbar) other).toolbar);
        }

        public int hashCode() {
            return this.toolbar.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavToolbar(toolbar=" + this.toolbar + ")";
        }
    }

    /* compiled from: TripsUIInviteLandingFailureResponse.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lc70/c$c;", "", "", "primary", "", "secondaries", "Lc70/c$d;", "textList", "<init>", "(Ljava/lang/String;Ljava/util/List;Lc70/c$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lc70/c$d;", "()Lc70/c$d;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c70.c$c, reason: from toString */
    public static final /* data */ class NextStepsSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String primary;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> secondaries;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final TextList textList;

        public NextStepsSection(@NotNull String primary, @NotNull List<String> secondaries, @NotNull TextList textList) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            Intrinsics.checkNotNullParameter(secondaries, "secondaries");
            Intrinsics.checkNotNullParameter(textList, "textList");
            this.primary = primary;
            this.secondaries = secondaries;
            this.textList = textList;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        @NotNull
        /* renamed from: b */
        public final List<String> m31616b() {
            return this.secondaries;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final TextList getTextList() {
            return this.textList;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NextStepsSection)) {
                return false;
            }
            NextStepsSection nextStepsSection = (NextStepsSection) other;
            return Intrinsics.m123810e(this.primary, nextStepsSection.primary) && Intrinsics.m123810e(this.secondaries, nextStepsSection.secondaries) && Intrinsics.m123810e(this.textList, nextStepsSection.textList);
        }

        public int hashCode() {
            return (((this.primary.hashCode() * 31) + this.secondaries.hashCode()) * 31) + this.textList.hashCode();
        }

        @NotNull
        public String toString() {
            return "NextStepsSection(primary=" + this.primary + ", secondaries=" + this.secondaries + ", textList=" + this.textList + ")";
        }
    }

    /* compiled from: TripsUIInviteLandingFailureResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lc70/c$d;", "", "", "__typename", "Lge/j1;", "egdsBulletedList", "<init>", "(Ljava/lang/String;Lge/j1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/j1;", "()Lge/j1;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c70.c$d, reason: from toString */
    public static final /* data */ class TextList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsBulletedList egdsBulletedList;

        public TextList(@NotNull String __typename, @NotNull EgdsBulletedList egdsBulletedList) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsBulletedList, "egdsBulletedList");
            this.__typename = __typename;
            this.egdsBulletedList = egdsBulletedList;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsBulletedList getEgdsBulletedList() {
            return this.egdsBulletedList;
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
            if (!(other instanceof TextList)) {
                return false;
            }
            TextList textList = (TextList) other;
            return Intrinsics.m123810e(this.__typename, textList.__typename) && Intrinsics.m123810e(this.egdsBulletedList, textList.egdsBulletedList);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsBulletedList.hashCode();
        }

        @NotNull
        public String toString() {
            return "TextList(__typename=" + this.__typename + ", egdsBulletedList=" + this.egdsBulletedList + ")";
        }
    }

    /* compiled from: TripsUIInviteLandingFailureResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lc70/c$e;", "", "", "__typename", "Lt50/w4;", "tripsUIToolbar", "<init>", "(Ljava/lang/String;Lt50/w4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/w4;", "()Lt50/w4;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c70.c$e, reason: from toString */
    public static final /* data */ class Toolbar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIToolbar tripsUIToolbar;

        public Toolbar(@NotNull String __typename, @NotNull TripsUIToolbar tripsUIToolbar) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIToolbar, "tripsUIToolbar");
            this.__typename = __typename;
            this.tripsUIToolbar = tripsUIToolbar;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIToolbar getTripsUIToolbar() {
            return this.tripsUIToolbar;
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
            return Intrinsics.m123810e(this.__typename, toolbar.__typename) && Intrinsics.m123810e(this.tripsUIToolbar, toolbar.tripsUIToolbar);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIToolbar.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toolbar(__typename=" + this.__typename + ", tripsUIToolbar=" + this.tripsUIToolbar + ")";
        }
    }

    public TripsUIInviteLandingFailureResponse(@NotNull ImpressionAnalytics impressionAnalytics, @NotNull NavToolbar navToolbar, @NotNull NextStepsSection nextStepsSection, @NotNull String primary, @NotNull List<String> secondaries) {
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        Intrinsics.checkNotNullParameter(navToolbar, "navToolbar");
        Intrinsics.checkNotNullParameter(nextStepsSection, "nextStepsSection");
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        this.impressionAnalytics = impressionAnalytics;
        this.navToolbar = navToolbar;
        this.nextStepsSection = nextStepsSection;
        this.primary = primary;
        this.secondaries = secondaries;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final NavToolbar getNavToolbar() {
        return this.navToolbar;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final NextStepsSection getNextStepsSection() {
        return this.nextStepsSection;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    /* renamed from: e */
    public final List<String> m31611e() {
        return this.secondaries;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIInviteLandingFailureResponse)) {
            return false;
        }
        TripsUIInviteLandingFailureResponse tripsUIInviteLandingFailureResponse = (TripsUIInviteLandingFailureResponse) other;
        return Intrinsics.m123810e(this.impressionAnalytics, tripsUIInviteLandingFailureResponse.impressionAnalytics) && Intrinsics.m123810e(this.navToolbar, tripsUIInviteLandingFailureResponse.navToolbar) && Intrinsics.m123810e(this.nextStepsSection, tripsUIInviteLandingFailureResponse.nextStepsSection) && Intrinsics.m123810e(this.primary, tripsUIInviteLandingFailureResponse.primary) && Intrinsics.m123810e(this.secondaries, tripsUIInviteLandingFailureResponse.secondaries);
    }

    public int hashCode() {
        return (((((((this.impressionAnalytics.hashCode() * 31) + this.navToolbar.hashCode()) * 31) + this.nextStepsSection.hashCode()) * 31) + this.primary.hashCode()) * 31) + this.secondaries.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUIInviteLandingFailureResponse(impressionAnalytics=" + this.impressionAnalytics + ", navToolbar=" + this.navToolbar + ", nextStepsSection=" + this.nextStepsSection + ", primary=" + this.primary + ", secondaries=" + this.secondaries + ")";
    }
}
