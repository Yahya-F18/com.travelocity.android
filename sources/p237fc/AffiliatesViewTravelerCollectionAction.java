package p237fc;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.UiBanner;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesImpressionAnalyticEvent;
import p378kc.AffiliatesInteractionAnalyticEvent;

/* compiled from: AffiliatesViewTravelerCollectionAction.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0016\u001aB\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lfc/p5;", "Lma/m0;", "", "Lfc/p5$a;", "analytics", "Lfc/p5$b;", "unexpectedErrorMessage", "<init>", "(Ljava/util/List;Lfc/p5$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Lfc/p5$b;", "b", "()Lfc/p5$b;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fc.p5, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesViewTravelerCollectionAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Analytic> analytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final UnexpectedErrorMessage unexpectedErrorMessage;

    /* compiled from: AffiliatesViewTravelerCollectionAction.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lfc/p5$a;", "", "", "__typename", "Lkc/qh;", "affiliatesInteractionAnalyticEvent", "Lkc/ke;", "affiliatesImpressionAnalyticEvent", "<init>", "(Ljava/lang/String;Lkc/qh;Lkc/ke;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lkc/qh;", "()Lkc/qh;", "Lkc/ke;", "()Lkc/ke;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.p5$a, reason: from toString */
    public static final /* data */ class Analytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent;

        public Analytic(@NotNull String __typename, AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent, AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.affiliatesInteractionAnalyticEvent = affiliatesInteractionAnalyticEvent;
            this.affiliatesImpressionAnalyticEvent = affiliatesImpressionAnalyticEvent;
        }

        /* renamed from: a, reason: from getter */
        public final AffiliatesImpressionAnalyticEvent getAffiliatesImpressionAnalyticEvent() {
            return this.affiliatesImpressionAnalyticEvent;
        }

        /* renamed from: b, reason: from getter */
        public final AffiliatesInteractionAnalyticEvent getAffiliatesInteractionAnalyticEvent() {
            return this.affiliatesInteractionAnalyticEvent;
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
            if (!(other instanceof Analytic)) {
                return false;
            }
            Analytic analytic = (Analytic) other;
            return Intrinsics.m123810e(this.__typename, analytic.__typename) && Intrinsics.m123810e(this.affiliatesInteractionAnalyticEvent, analytic.affiliatesInteractionAnalyticEvent) && Intrinsics.m123810e(this.affiliatesImpressionAnalyticEvent, analytic.affiliatesImpressionAnalyticEvent);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent = this.affiliatesInteractionAnalyticEvent;
            int iHashCode2 = (iHashCode + (affiliatesInteractionAnalyticEvent == null ? 0 : affiliatesInteractionAnalyticEvent.hashCode())) * 31;
            AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent = this.affiliatesImpressionAnalyticEvent;
            return iHashCode2 + (affiliatesImpressionAnalyticEvent != null ? affiliatesImpressionAnalyticEvent.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Analytic(__typename=" + this.__typename + ", affiliatesInteractionAnalyticEvent=" + this.affiliatesInteractionAnalyticEvent + ", affiliatesImpressionAnalyticEvent=" + this.affiliatesImpressionAnalyticEvent + ")";
        }
    }

    /* compiled from: AffiliatesViewTravelerCollectionAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/p5$b;", "", "", "__typename", "Lke/h3;", "uiBanner", "<init>", "(Ljava/lang/String;Lke/h3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/h3;", "()Lke/h3;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.p5$b, reason: from toString */
    public static final /* data */ class UnexpectedErrorMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiBanner uiBanner;

        public UnexpectedErrorMessage(@NotNull String __typename, @NotNull UiBanner uiBanner) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uiBanner, "uiBanner");
            this.__typename = __typename;
            this.uiBanner = uiBanner;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UiBanner getUiBanner() {
            return this.uiBanner;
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
            if (!(other instanceof UnexpectedErrorMessage)) {
                return false;
            }
            UnexpectedErrorMessage unexpectedErrorMessage = (UnexpectedErrorMessage) other;
            return Intrinsics.m123810e(this.__typename, unexpectedErrorMessage.__typename) && Intrinsics.m123810e(this.uiBanner, unexpectedErrorMessage.uiBanner);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uiBanner.hashCode();
        }

        @NotNull
        public String toString() {
            return "UnexpectedErrorMessage(__typename=" + this.__typename + ", uiBanner=" + this.uiBanner + ")";
        }
    }

    public AffiliatesViewTravelerCollectionAction(@NotNull List<Analytic> analytics, UnexpectedErrorMessage unexpectedErrorMessage) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.analytics = analytics;
        this.unexpectedErrorMessage = unexpectedErrorMessage;
    }

    @NotNull
    /* renamed from: a */
    public final List<Analytic> m79750a() {
        return this.analytics;
    }

    /* renamed from: b, reason: from getter */
    public final UnexpectedErrorMessage getUnexpectedErrorMessage() {
        return this.unexpectedErrorMessage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesViewTravelerCollectionAction)) {
            return false;
        }
        AffiliatesViewTravelerCollectionAction affiliatesViewTravelerCollectionAction = (AffiliatesViewTravelerCollectionAction) other;
        return Intrinsics.m123810e(this.analytics, affiliatesViewTravelerCollectionAction.analytics) && Intrinsics.m123810e(this.unexpectedErrorMessage, affiliatesViewTravelerCollectionAction.unexpectedErrorMessage);
    }

    public int hashCode() {
        int iHashCode = this.analytics.hashCode() * 31;
        UnexpectedErrorMessage unexpectedErrorMessage = this.unexpectedErrorMessage;
        return iHashCode + (unexpectedErrorMessage == null ? 0 : unexpectedErrorMessage.hashCode());
    }

    @NotNull
    public String toString() {
        return "AffiliatesViewTravelerCollectionAction(analytics=" + this.analytics + ", unexpectedErrorMessage=" + this.unexpectedErrorMessage + ")";
    }
}
