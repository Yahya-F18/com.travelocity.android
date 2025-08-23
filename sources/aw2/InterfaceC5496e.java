package aw2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import e60.TripsUICommentsAndVotesSheetPrimer;
import e60.TripsUICommentsAndVotesSheetToolbar;
import k90.TripsUICommentsAndVotesFailureResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import za2.ClientSideAnalytics;

/* compiled from: TripItemCommentsAndVotes.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m122960d2 = {"Law2/e;", "", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Law2/e$a;", "Law2/e$b;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: aw2.e */
/* loaded from: classes2.dex */
public interface InterfaceC5496e {

    /* compiled from: TripItemCommentsAndVotes.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0016\u0013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Law2/e$a;", "Law2/e;", "Law2/e$a$b;", "sheet", "Law2/e$a$a;", "trigger", "<init>", "(Law2/e$a$b;Law2/e$a$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Law2/e$a$b;", "()Law2/e$a$b;", "b", "Law2/e$a$a;", "()Law2/e$a$a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: aw2.e$a, reason: from toString */
    public static final /* data */ class Comments implements InterfaceC5496e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CommentsSheet sheet;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Action trigger;

        /* compiled from: TripItemCommentsAndVotes.kt */
        @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u0017\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u0012R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010!R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001a\u0010$R\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b\u001f\u0010$¨\u0006&"}, m122960d2 = {"Law2/e$a$a;", "", "", "id", Constants.HOTEL_FILTER_ACCESSIBILITY, "timestamp", "", "count", "Lh1/c;", IconElement.JSON_PROPERTY_ICON, "Lza2/a;", "analytics", "impressionAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILh1/c;Lza2/a;Lza2/a;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getId", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getTimestamp", "d", "I", "e", "Lh1/c;", "()Lh1/c;", PhoneLaunchActivity.TAG, "Lza2/a;", "()Lza2/a;", "g", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: aw2.e$a$a, reason: collision with other inner class name and from toString */
        public static final /* data */ class Action {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String id;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final String accessibility;

            /* renamed from: c, reason: from kotlin metadata and from toString */
            @NotNull
            public final String timestamp;

            /* renamed from: d, reason: from kotlin metadata and from toString */
            public final int count;

            /* renamed from: e, reason: from kotlin metadata and from toString */
            public final AbstractC31158c icon;

            /* renamed from: f, reason: from kotlin metadata and from toString */
            @NotNull
            public final ClientSideAnalytics analytics;

            /* renamed from: g, reason: from kotlin metadata and from toString */
            public final ClientSideAnalytics impressionAnalytics;

            public Action(@NotNull String id4, @NotNull String accessibility, @NotNull String timestamp, int i14, AbstractC31158c abstractC31158c, @NotNull ClientSideAnalytics analytics, ClientSideAnalytics clientSideAnalytics) {
                Intrinsics.checkNotNullParameter(id4, "id");
                Intrinsics.checkNotNullParameter(accessibility, "accessibility");
                Intrinsics.checkNotNullParameter(timestamp, "timestamp");
                Intrinsics.checkNotNullParameter(analytics, "analytics");
                this.id = id4;
                this.accessibility = accessibility;
                this.timestamp = timestamp;
                this.count = i14;
                this.icon = abstractC31158c;
                this.analytics = analytics;
                this.impressionAnalytics = clientSideAnalytics;
            }

            @NotNull
            /* renamed from: a, reason: from getter */
            public final String getAccessibility() {
                return this.accessibility;
            }

            @NotNull
            /* renamed from: b, reason: from getter */
            public final ClientSideAnalytics getAnalytics() {
                return this.analytics;
            }

            /* renamed from: c, reason: from getter */
            public final int getCount() {
                return this.count;
            }

            /* renamed from: d, reason: from getter */
            public final AbstractC31158c getIcon() {
                return this.icon;
            }

            /* renamed from: e, reason: from getter */
            public final ClientSideAnalytics getImpressionAnalytics() {
                return this.impressionAnalytics;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Action)) {
                    return false;
                }
                Action action = (Action) other;
                return Intrinsics.m123810e(this.id, action.id) && Intrinsics.m123810e(this.accessibility, action.accessibility) && Intrinsics.m123810e(this.timestamp, action.timestamp) && this.count == action.count && Intrinsics.m123810e(this.icon, action.icon) && Intrinsics.m123810e(this.analytics, action.analytics) && Intrinsics.m123810e(this.impressionAnalytics, action.impressionAnalytics);
            }

            public int hashCode() {
                int iHashCode = ((((((this.id.hashCode() * 31) + this.accessibility.hashCode()) * 31) + this.timestamp.hashCode()) * 31) + Integer.hashCode(this.count)) * 31;
                AbstractC31158c abstractC31158c = this.icon;
                int iHashCode2 = (((iHashCode + (abstractC31158c == null ? 0 : abstractC31158c.hashCode())) * 31) + this.analytics.hashCode()) * 31;
                ClientSideAnalytics clientSideAnalytics = this.impressionAnalytics;
                return iHashCode2 + (clientSideAnalytics != null ? clientSideAnalytics.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "Action(id=" + this.id + ", accessibility=" + this.accessibility + ", timestamp=" + this.timestamp + ", count=" + this.count + ", icon=" + this.icon + ", analytics=" + this.analytics + ", impressionAnalytics=" + this.impressionAnalytics + ")";
            }
        }

        /* compiled from: TripItemCommentsAndVotes.kt */
        @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0018\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Law2/e$a$b;", "", "Le60/l1;", "primer", "Le60/n1;", "commentsAndVotesSheetToolbar", "Lk90/o;", "fallback", "<init>", "(Le60/l1;Le60/n1;Lk90/o;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Le60/l1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Le60/l1;", "b", "Le60/n1;", "()Le60/n1;", "Lk90/o;", "()Lk90/o;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: aw2.e$a$b, reason: from toString */
        public static final /* data */ class CommentsSheet {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final TripsUICommentsAndVotesSheetPrimer primer;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final TripsUICommentsAndVotesSheetToolbar commentsAndVotesSheetToolbar;

            /* renamed from: c, reason: from kotlin metadata and from toString */
            @NotNull
            public final TripsUICommentsAndVotesFailureResponse fallback;

            public CommentsSheet(@NotNull TripsUICommentsAndVotesSheetPrimer primer, @NotNull TripsUICommentsAndVotesSheetToolbar commentsAndVotesSheetToolbar, @NotNull TripsUICommentsAndVotesFailureResponse fallback) {
                Intrinsics.checkNotNullParameter(primer, "primer");
                Intrinsics.checkNotNullParameter(commentsAndVotesSheetToolbar, "commentsAndVotesSheetToolbar");
                Intrinsics.checkNotNullParameter(fallback, "fallback");
                this.primer = primer;
                this.commentsAndVotesSheetToolbar = commentsAndVotesSheetToolbar;
                this.fallback = fallback;
            }

            @NotNull
            /* renamed from: a, reason: from getter */
            public final TripsUICommentsAndVotesSheetToolbar getCommentsAndVotesSheetToolbar() {
                return this.commentsAndVotesSheetToolbar;
            }

            @NotNull
            /* renamed from: b, reason: from getter */
            public final TripsUICommentsAndVotesFailureResponse getFallback() {
                return this.fallback;
            }

            @NotNull
            /* renamed from: c, reason: from getter */
            public final TripsUICommentsAndVotesSheetPrimer getPrimer() {
                return this.primer;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CommentsSheet)) {
                    return false;
                }
                CommentsSheet commentsSheet = (CommentsSheet) other;
                return Intrinsics.m123810e(this.primer, commentsSheet.primer) && Intrinsics.m123810e(this.commentsAndVotesSheetToolbar, commentsSheet.commentsAndVotesSheetToolbar) && Intrinsics.m123810e(this.fallback, commentsSheet.fallback);
            }

            public int hashCode() {
                return (((this.primer.hashCode() * 31) + this.commentsAndVotesSheetToolbar.hashCode()) * 31) + this.fallback.hashCode();
            }

            @NotNull
            public String toString() {
                return "CommentsSheet(primer=" + this.primer + ", commentsAndVotesSheetToolbar=" + this.commentsAndVotesSheetToolbar + ", fallback=" + this.fallback + ")";
            }
        }

        public Comments(@NotNull CommentsSheet sheet, @NotNull Action trigger) {
            Intrinsics.checkNotNullParameter(sheet, "sheet");
            Intrinsics.checkNotNullParameter(trigger, "trigger");
            this.sheet = sheet;
            this.trigger = trigger;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CommentsSheet getSheet() {
            return this.sheet;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Action getTrigger() {
            return this.trigger;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Comments)) {
                return false;
            }
            Comments comments = (Comments) other;
            return Intrinsics.m123810e(this.sheet, comments.sheet) && Intrinsics.m123810e(this.trigger, comments.trigger);
        }

        public int hashCode() {
            return (this.sheet.hashCode() * 31) + this.trigger.hashCode();
        }

        @NotNull
        public String toString() {
            return "Comments(sheet=" + this.sheet + ", trigger=" + this.trigger + ")";
        }
    }

    /* compiled from: TripItemCommentsAndVotes.kt */
    @Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u000bB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ8\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\"R\u0011\u0010$\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b#\u0010\u000fR\u0011\u0010'\u001a\u00020%8F¢\u0006\u0006\u001a\u0004\b \u0010&R\u0011\u0010)\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b(\u0010\u0012R\u0011\u0010-\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006."}, m122960d2 = {"Law2/e$b;", "Law2/e;", "", "isChecked", "Law2/e$b$a;", "checked", "unchecked", "Law2/e$b$a$a;", "action", "<init>", "(ZLaw2/e$b$a;Law2/e$b$a;Law2/e$b$a$a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLaw2/e$b$a;Law2/e$b$a;Law2/e$b$a$a;)Law2/e$b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "h", "()Z", "b", "Law2/e$b$a;", "getChecked", "()Law2/e$b$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getUnchecked", "d", "Law2/e$b$a$a;", "()Law2/e$b$a$a;", "e", "contentDescription", "Lza2/a;", "()Lza2/a;", "analytics", PhoneLaunchActivity.TAG, "count", "Lh1/c;", "g", "()Lh1/c;", IconElement.JSON_PROPERTY_ICON, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: aw2.e$b, reason: from toString */
    public static final /* data */ class Votes implements InterfaceC5496e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean isChecked;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Vote checked;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Vote unchecked;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Vote.Action action;

        /* compiled from: TripItemCommentsAndVotes.kt */
        @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0014B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b\u0014\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Law2/e$b$a;", "", "", "count", "Lh1/c;", IconElement.JSON_PROPERTY_ICON, "", "contentDescription", "Lza2/a;", "analytics", "<init>", "(ILh1/c;Ljava/lang/String;Lza2/a;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lh1/c;", "d", "()Lh1/c;", "Ljava/lang/String;", "Lza2/a;", "()Lza2/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: aw2.e$b$a, reason: from toString */
        public static final /* data */ class Vote {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            public final int count;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final AbstractC31158c icon;

            /* renamed from: c, reason: from kotlin metadata and from toString */
            @NotNull
            public final String contentDescription;

            /* renamed from: d, reason: from kotlin metadata and from toString */
            @NotNull
            public final ClientSideAnalytics analytics;

            /* compiled from: TripItemCommentsAndVotes.kt */
            @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Law2/e$b$a$a;", "", "", "itemId", "tripId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: aw2.e$b$a$a, reason: collision with other inner class name and from toString */
            public static final /* data */ class Action {

                /* renamed from: a, reason: from kotlin metadata and from toString */
                @NotNull
                public final String itemId;

                /* renamed from: b, reason: from kotlin metadata and from toString */
                @NotNull
                public final String tripId;

                public Action(@NotNull String itemId, @NotNull String tripId) {
                    Intrinsics.checkNotNullParameter(itemId, "itemId");
                    Intrinsics.checkNotNullParameter(tripId, "tripId");
                    this.itemId = itemId;
                    this.tripId = tripId;
                }

                @NotNull
                /* renamed from: a, reason: from getter */
                public final String getItemId() {
                    return this.itemId;
                }

                @NotNull
                /* renamed from: b, reason: from getter */
                public final String getTripId() {
                    return this.tripId;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Action)) {
                        return false;
                    }
                    Action action = (Action) other;
                    return Intrinsics.m123810e(this.itemId, action.itemId) && Intrinsics.m123810e(this.tripId, action.tripId);
                }

                public int hashCode() {
                    return (this.itemId.hashCode() * 31) + this.tripId.hashCode();
                }

                @NotNull
                public String toString() {
                    return "Action(itemId=" + this.itemId + ", tripId=" + this.tripId + ")";
                }
            }

            public Vote(int i14, @NotNull AbstractC31158c icon, @NotNull String contentDescription, @NotNull ClientSideAnalytics analytics) {
                Intrinsics.checkNotNullParameter(icon, "icon");
                Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
                Intrinsics.checkNotNullParameter(analytics, "analytics");
                this.count = i14;
                this.icon = icon;
                this.contentDescription = contentDescription;
                this.analytics = analytics;
            }

            @NotNull
            /* renamed from: a, reason: from getter */
            public final ClientSideAnalytics getAnalytics() {
                return this.analytics;
            }

            @NotNull
            /* renamed from: b, reason: from getter */
            public final String getContentDescription() {
                return this.contentDescription;
            }

            /* renamed from: c, reason: from getter */
            public final int getCount() {
                return this.count;
            }

            @NotNull
            /* renamed from: d, reason: from getter */
            public final AbstractC31158c getIcon() {
                return this.icon;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Vote)) {
                    return false;
                }
                Vote vote = (Vote) other;
                return this.count == vote.count && Intrinsics.m123810e(this.icon, vote.icon) && Intrinsics.m123810e(this.contentDescription, vote.contentDescription) && Intrinsics.m123810e(this.analytics, vote.analytics);
            }

            public int hashCode() {
                return (((((Integer.hashCode(this.count) * 31) + this.icon.hashCode()) * 31) + this.contentDescription.hashCode()) * 31) + this.analytics.hashCode();
            }

            @NotNull
            public String toString() {
                return "Vote(count=" + this.count + ", icon=" + this.icon + ", contentDescription=" + this.contentDescription + ", analytics=" + this.analytics + ")";
            }
        }

        public Votes(boolean z14, @NotNull Vote checked, @NotNull Vote unchecked, @NotNull Vote.Action action) {
            Intrinsics.checkNotNullParameter(checked, "checked");
            Intrinsics.checkNotNullParameter(unchecked, "unchecked");
            Intrinsics.checkNotNullParameter(action, "action");
            this.isChecked = z14;
            this.checked = checked;
            this.unchecked = unchecked;
            this.action = action;
        }

        /* renamed from: b */
        public static /* synthetic */ Votes m25266b(Votes votes, boolean z14, Vote vote, Vote vote2, Vote.Action action, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = votes.isChecked;
            }
            if ((i14 & 2) != 0) {
                vote = votes.checked;
            }
            if ((i14 & 4) != 0) {
                vote2 = votes.unchecked;
            }
            if ((i14 & 8) != 0) {
                action = votes.action;
            }
            return votes.m25267a(z14, vote, vote2, action);
        }

        @NotNull
        /* renamed from: a */
        public final Votes m25267a(boolean isChecked, @NotNull Vote checked, @NotNull Vote unchecked, @NotNull Vote.Action action) {
            Intrinsics.checkNotNullParameter(checked, "checked");
            Intrinsics.checkNotNullParameter(unchecked, "unchecked");
            Intrinsics.checkNotNullParameter(action, "action");
            return new Votes(isChecked, checked, unchecked, action);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Vote.Action getAction() {
            return this.action;
        }

        @NotNull
        /* renamed from: d */
        public final ClientSideAnalytics m25269d() {
            return (this.isChecked ? this.checked : this.unchecked).getAnalytics();
        }

        @NotNull
        /* renamed from: e */
        public final String m25270e() {
            return (this.isChecked ? this.checked : this.unchecked).getContentDescription();
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Votes)) {
                return false;
            }
            Votes votes = (Votes) other;
            return this.isChecked == votes.isChecked && Intrinsics.m123810e(this.checked, votes.checked) && Intrinsics.m123810e(this.unchecked, votes.unchecked) && Intrinsics.m123810e(this.action, votes.action);
        }

        /* renamed from: f */
        public final int m25271f() {
            return (this.isChecked ? this.checked : this.unchecked).getCount();
        }

        @NotNull
        /* renamed from: g */
        public final AbstractC31158c m25272g() {
            return (this.isChecked ? this.checked : this.unchecked).getIcon();
        }

        /* renamed from: h, reason: from getter */
        public final boolean getIsChecked() {
            return this.isChecked;
        }

        public int hashCode() {
            return (((((Boolean.hashCode(this.isChecked) * 31) + this.checked.hashCode()) * 31) + this.unchecked.hashCode()) * 31) + this.action.hashCode();
        }

        @NotNull
        public String toString() {
            return "Votes(isChecked=" + this.isChecked + ", checked=" + this.checked + ", unchecked=" + this.unchecked + ", action=" + this.action + ")";
        }
    }
}
