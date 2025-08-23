package p587rx;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: APIClientSideErrorRepresentationDialog.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001:\u0003*\u001e'BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b\u001f\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b \u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b\u001a\u0010\"R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001d\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001b\u001a\u0004\b'\u0010\u0011R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006,"}, m122960d2 = {"Lrx/e;", "Lma/m0;", "", "__typename", "content", "heading", "paragraph", "Lrx/e$b;", "dialogFooter", "Lrx/e$c;", "displayAnalytics", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lrx/e$a;", "closeAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lrx/e$b;Lrx/e$c;Ljava/lang/String;Lrx/e$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "h", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "g", "Lrx/e$b;", "()Lrx/e$b;", "i", "Lrx/e$c;", "()Lrx/e$c;", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "k", "Lrx/e$a;", "b", "()Lrx/e$a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rx.e, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class APIClientSideErrorRepresentationDialog implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String content;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String heading;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String paragraph;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final DialogFooter dialogFooter;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final DisplayAnalytics displayAnalytics;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final CloseAnalytics closeAnalytics;

    /* compiled from: APIClientSideErrorRepresentationDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/e$a;", "", "", "__typename", "Lrx/c;", "aPIClientAnalytics", "<init>", "(Ljava/lang/String;Lrx/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/c;", "()Lrx/c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.e$a, reason: from toString */
    public static final /* data */ class CloseAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final APIClientAnalytics aPIClientAnalytics;

        public CloseAnalytics(@NotNull String __typename, @NotNull APIClientAnalytics aPIClientAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aPIClientAnalytics, "aPIClientAnalytics");
            this.__typename = __typename;
            this.aPIClientAnalytics = aPIClientAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final APIClientAnalytics getAPIClientAnalytics() {
            return this.aPIClientAnalytics;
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
            if (!(other instanceof CloseAnalytics)) {
                return false;
            }
            CloseAnalytics closeAnalytics = (CloseAnalytics) other;
            return Intrinsics.m123810e(this.__typename, closeAnalytics.__typename) && Intrinsics.m123810e(this.aPIClientAnalytics, closeAnalytics.aPIClientAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aPIClientAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "CloseAnalytics(__typename=" + this.__typename + ", aPIClientAnalytics=" + this.aPIClientAnalytics + ")";
        }
    }

    /* compiled from: APIClientSideErrorRepresentationDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/e$b;", "", "", "__typename", "Lrx/f;", "aPIClientSideErrorRepresentationDialogFooter", "<init>", "(Ljava/lang/String;Lrx/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/f;", "()Lrx/f;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.e$b, reason: from toString */
    public static final /* data */ class DialogFooter {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final APIClientSideErrorRepresentationDialogFooter aPIClientSideErrorRepresentationDialogFooter;

        public DialogFooter(@NotNull String __typename, @NotNull APIClientSideErrorRepresentationDialogFooter aPIClientSideErrorRepresentationDialogFooter) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aPIClientSideErrorRepresentationDialogFooter, "aPIClientSideErrorRepresentationDialogFooter");
            this.__typename = __typename;
            this.aPIClientSideErrorRepresentationDialogFooter = aPIClientSideErrorRepresentationDialogFooter;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final APIClientSideErrorRepresentationDialogFooter getAPIClientSideErrorRepresentationDialogFooter() {
            return this.aPIClientSideErrorRepresentationDialogFooter;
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
            if (!(other instanceof DialogFooter)) {
                return false;
            }
            DialogFooter dialogFooter = (DialogFooter) other;
            return Intrinsics.m123810e(this.__typename, dialogFooter.__typename) && Intrinsics.m123810e(this.aPIClientSideErrorRepresentationDialogFooter, dialogFooter.aPIClientSideErrorRepresentationDialogFooter);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aPIClientSideErrorRepresentationDialogFooter.hashCode();
        }

        @NotNull
        public String toString() {
            return "DialogFooter(__typename=" + this.__typename + ", aPIClientSideErrorRepresentationDialogFooter=" + this.aPIClientSideErrorRepresentationDialogFooter + ")";
        }
    }

    /* compiled from: APIClientSideErrorRepresentationDialog.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lrx/e$c;", "", "", "event", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.e$c, reason: from toString */
    public static final /* data */ class DisplayAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String event;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        public DisplayAnalytics(@NotNull String event, @NotNull String referrerId) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            this.event = event;
            this.referrerId = referrerId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getEvent() {
            return this.event;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisplayAnalytics)) {
                return false;
            }
            DisplayAnalytics displayAnalytics = (DisplayAnalytics) other;
            return Intrinsics.m123810e(this.event, displayAnalytics.event) && Intrinsics.m123810e(this.referrerId, displayAnalytics.referrerId);
        }

        public int hashCode() {
            return (this.event.hashCode() * 31) + this.referrerId.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayAnalytics(event=" + this.event + ", referrerId=" + this.referrerId + ")";
        }
    }

    public APIClientSideErrorRepresentationDialog(@NotNull String __typename, @NotNull String content, @NotNull String heading, @NotNull String paragraph, @NotNull DialogFooter dialogFooter, DisplayAnalytics displayAnalytics, String str, CloseAnalytics closeAnalytics) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(paragraph, "paragraph");
        Intrinsics.checkNotNullParameter(dialogFooter, "dialogFooter");
        this.__typename = __typename;
        this.content = content;
        this.heading = heading;
        this.paragraph = paragraph;
        this.dialogFooter = dialogFooter;
        this.displayAnalytics = displayAnalytics;
        this.accessibility = str;
        this.closeAnalytics = closeAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final CloseAnalytics getCloseAnalytics() {
        return this.closeAnalytics;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final DialogFooter getDialogFooter() {
        return this.dialogFooter;
    }

    /* renamed from: e, reason: from getter */
    public final DisplayAnalytics getDisplayAnalytics() {
        return this.displayAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof APIClientSideErrorRepresentationDialog)) {
            return false;
        }
        APIClientSideErrorRepresentationDialog aPIClientSideErrorRepresentationDialog = (APIClientSideErrorRepresentationDialog) other;
        return Intrinsics.m123810e(this.__typename, aPIClientSideErrorRepresentationDialog.__typename) && Intrinsics.m123810e(this.content, aPIClientSideErrorRepresentationDialog.content) && Intrinsics.m123810e(this.heading, aPIClientSideErrorRepresentationDialog.heading) && Intrinsics.m123810e(this.paragraph, aPIClientSideErrorRepresentationDialog.paragraph) && Intrinsics.m123810e(this.dialogFooter, aPIClientSideErrorRepresentationDialog.dialogFooter) && Intrinsics.m123810e(this.displayAnalytics, aPIClientSideErrorRepresentationDialog.displayAnalytics) && Intrinsics.m123810e(this.accessibility, aPIClientSideErrorRepresentationDialog.accessibility) && Intrinsics.m123810e(this.closeAnalytics, aPIClientSideErrorRepresentationDialog.closeAnalytics);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getParagraph() {
        return this.paragraph;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.__typename.hashCode() * 31) + this.content.hashCode()) * 31) + this.heading.hashCode()) * 31) + this.paragraph.hashCode()) * 31) + this.dialogFooter.hashCode()) * 31;
        DisplayAnalytics displayAnalytics = this.displayAnalytics;
        int iHashCode2 = (iHashCode + (displayAnalytics == null ? 0 : displayAnalytics.hashCode())) * 31;
        String str = this.accessibility;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        CloseAnalytics closeAnalytics = this.closeAnalytics;
        return iHashCode3 + (closeAnalytics != null ? closeAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "APIClientSideErrorRepresentationDialog(__typename=" + this.__typename + ", content=" + this.content + ", heading=" + this.heading + ", paragraph=" + this.paragraph + ", dialogFooter=" + this.dialogFooter + ", displayAnalytics=" + this.displayAnalytics + ", accessibility=" + this.accessibility + ", closeAnalytics=" + this.closeAnalytics + ")";
    }
}
