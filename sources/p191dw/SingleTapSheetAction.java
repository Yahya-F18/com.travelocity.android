package p191dw;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p251fw.LoginAnalyticsImpressionEvent;
import p251fw.LoginAnalyticsInteractionEvent;

/* compiled from: SingleTapSheetAction.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0016\u0019B'\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, m122960d2 = {"Ldw/b9;", "Lma/m0;", "", "Ldw/b9$b;", "impressionAnalytics", "Ldw/b9$a;", "closeButtonAnalytics", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", "b", "()Ljava/util/List;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dw.b9, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class SingleTapSheetAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<ImpressionAnalytic> impressionAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<CloseButtonAnalytic> closeButtonAnalytics;

    /* compiled from: SingleTapSheetAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/b9$a;", "", "", "__typename", "Lfw/v7;", "loginAnalyticsInteractionEvent", "<init>", "(Ljava/lang/String;Lfw/v7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/v7;", "()Lfw/v7;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.b9$a, reason: from toString */
    public static final /* data */ class CloseButtonAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent;

        public CloseButtonAnalytic(@NotNull String __typename, @NotNull LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(loginAnalyticsInteractionEvent, "loginAnalyticsInteractionEvent");
            this.__typename = __typename;
            this.loginAnalyticsInteractionEvent = loginAnalyticsInteractionEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LoginAnalyticsInteractionEvent getLoginAnalyticsInteractionEvent() {
            return this.loginAnalyticsInteractionEvent;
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
            if (!(other instanceof CloseButtonAnalytic)) {
                return false;
            }
            CloseButtonAnalytic closeButtonAnalytic = (CloseButtonAnalytic) other;
            return Intrinsics.m123810e(this.__typename, closeButtonAnalytic.__typename) && Intrinsics.m123810e(this.loginAnalyticsInteractionEvent, closeButtonAnalytic.loginAnalyticsInteractionEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.loginAnalyticsInteractionEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "CloseButtonAnalytic(__typename=" + this.__typename + ", loginAnalyticsInteractionEvent=" + this.loginAnalyticsInteractionEvent + ")";
        }
    }

    /* compiled from: SingleTapSheetAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/b9$b;", "", "", "__typename", "Lfw/t7;", "loginAnalyticsImpressionEvent", "<init>", "(Ljava/lang/String;Lfw/t7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/t7;", "()Lfw/t7;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.b9$b, reason: from toString */
    public static final /* data */ class ImpressionAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LoginAnalyticsImpressionEvent loginAnalyticsImpressionEvent;

        public ImpressionAnalytic(@NotNull String __typename, @NotNull LoginAnalyticsImpressionEvent loginAnalyticsImpressionEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(loginAnalyticsImpressionEvent, "loginAnalyticsImpressionEvent");
            this.__typename = __typename;
            this.loginAnalyticsImpressionEvent = loginAnalyticsImpressionEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LoginAnalyticsImpressionEvent getLoginAnalyticsImpressionEvent() {
            return this.loginAnalyticsImpressionEvent;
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
            if (!(other instanceof ImpressionAnalytic)) {
                return false;
            }
            ImpressionAnalytic impressionAnalytic = (ImpressionAnalytic) other;
            return Intrinsics.m123810e(this.__typename, impressionAnalytic.__typename) && Intrinsics.m123810e(this.loginAnalyticsImpressionEvent, impressionAnalytic.loginAnalyticsImpressionEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.loginAnalyticsImpressionEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytic(__typename=" + this.__typename + ", loginAnalyticsImpressionEvent=" + this.loginAnalyticsImpressionEvent + ")";
        }
    }

    public SingleTapSheetAction(List<ImpressionAnalytic> list, List<CloseButtonAnalytic> list2) {
        this.impressionAnalytics = list;
        this.closeButtonAnalytics = list2;
    }

    /* renamed from: a */
    public final List<CloseButtonAnalytic> m68323a() {
        return this.closeButtonAnalytics;
    }

    /* renamed from: b */
    public final List<ImpressionAnalytic> m68324b() {
        return this.impressionAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SingleTapSheetAction)) {
            return false;
        }
        SingleTapSheetAction singleTapSheetAction = (SingleTapSheetAction) other;
        return Intrinsics.m123810e(this.impressionAnalytics, singleTapSheetAction.impressionAnalytics) && Intrinsics.m123810e(this.closeButtonAnalytics, singleTapSheetAction.closeButtonAnalytics);
    }

    public int hashCode() {
        List<ImpressionAnalytic> list = this.impressionAnalytics;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<CloseButtonAnalytic> list2 = this.closeButtonAnalytics;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SingleTapSheetAction(impressionAnalytics=" + this.impressionAnalytics + ", closeButtonAnalytics=" + this.closeButtonAnalytics + ")";
    }
}
