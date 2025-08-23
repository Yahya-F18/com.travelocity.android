package p191dw;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentityAnalyticsPair;
import p251fw.LoginAnalyticsInteractionEvent;

/* compiled from: IdentityBasicCheckBox.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0018\u001c\u001fB/\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019¨\u0006 "}, m122960d2 = {"Ldw/o2;", "Lma/m0;", "", "Ldw/o2$a;", "analytics", "Ldw/o2$b;", "input", "Ldw/o2$c;", "linkAnalytics", "<init>", "(Ljava/util/List;Ldw/o2$b;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Ldw/o2$b;", "b", "()Ldw/o2$b;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dw.o2, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class IdentityBasicCheckBox implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<Analytic> analytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Input input;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<LinkAnalytic> linkAnalytics;

    /* compiled from: IdentityBasicCheckBox.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/o2$a;", "", "", "__typename", "Lfw/v7;", "loginAnalyticsInteractionEvent", "<init>", "(Ljava/lang/String;Lfw/v7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/v7;", "()Lfw/v7;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.o2$a, reason: from toString */
    public static final /* data */ class Analytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent;

        public Analytic(@NotNull String __typename, LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.loginAnalyticsInteractionEvent = loginAnalyticsInteractionEvent;
        }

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
            if (!(other instanceof Analytic)) {
                return false;
            }
            Analytic analytic = (Analytic) other;
            return Intrinsics.m123810e(this.__typename, analytic.__typename) && Intrinsics.m123810e(this.loginAnalyticsInteractionEvent, analytic.loginAnalyticsInteractionEvent);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent = this.loginAnalyticsInteractionEvent;
            return iHashCode + (loginAnalyticsInteractionEvent == null ? 0 : loginAnalyticsInteractionEvent.hashCode());
        }

        @NotNull
        public String toString() {
            return "Analytic(__typename=" + this.__typename + ", loginAnalyticsInteractionEvent=" + this.loginAnalyticsInteractionEvent + ")";
        }
    }

    /* compiled from: IdentityBasicCheckBox.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/o2$b;", "", "", "__typename", "Ldw/r6;", "initialAuthEGDSBasicCheckBox", "<init>", "(Ljava/lang/String;Ldw/r6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldw/r6;", "()Ldw/r6;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.o2$b, reason: from toString */
    public static final /* data */ class Input {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InitialAuthEGDSBasicCheckBox initialAuthEGDSBasicCheckBox;

        public Input(@NotNull String __typename, @NotNull InitialAuthEGDSBasicCheckBox initialAuthEGDSBasicCheckBox) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(initialAuthEGDSBasicCheckBox, "initialAuthEGDSBasicCheckBox");
            this.__typename = __typename;
            this.initialAuthEGDSBasicCheckBox = initialAuthEGDSBasicCheckBox;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InitialAuthEGDSBasicCheckBox getInitialAuthEGDSBasicCheckBox() {
            return this.initialAuthEGDSBasicCheckBox;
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
            if (!(other instanceof Input)) {
                return false;
            }
            Input input = (Input) other;
            return Intrinsics.m123810e(this.__typename, input.__typename) && Intrinsics.m123810e(this.initialAuthEGDSBasicCheckBox, input.initialAuthEGDSBasicCheckBox);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.initialAuthEGDSBasicCheckBox.hashCode();
        }

        @NotNull
        public String toString() {
            return "Input(__typename=" + this.__typename + ", initialAuthEGDSBasicCheckBox=" + this.initialAuthEGDSBasicCheckBox + ")";
        }
    }

    /* compiled from: IdentityBasicCheckBox.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/o2$c;", "", "", "__typename", "Lfw/w0;", "identityAnalyticsPair", "<init>", "(Ljava/lang/String;Lfw/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/w0;", "()Lfw/w0;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.o2$c, reason: from toString */
    public static final /* data */ class LinkAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityAnalyticsPair identityAnalyticsPair;

        public LinkAnalytic(@NotNull String __typename, @NotNull IdentityAnalyticsPair identityAnalyticsPair) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identityAnalyticsPair, "identityAnalyticsPair");
            this.__typename = __typename;
            this.identityAnalyticsPair = identityAnalyticsPair;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityAnalyticsPair getIdentityAnalyticsPair() {
            return this.identityAnalyticsPair;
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
            if (!(other instanceof LinkAnalytic)) {
                return false;
            }
            LinkAnalytic linkAnalytic = (LinkAnalytic) other;
            return Intrinsics.m123810e(this.__typename, linkAnalytic.__typename) && Intrinsics.m123810e(this.identityAnalyticsPair, linkAnalytic.identityAnalyticsPair);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityAnalyticsPair.hashCode();
        }

        @NotNull
        public String toString() {
            return "LinkAnalytic(__typename=" + this.__typename + ", identityAnalyticsPair=" + this.identityAnalyticsPair + ")";
        }
    }

    public IdentityBasicCheckBox(List<Analytic> list, @NotNull Input input, List<LinkAnalytic> list2) {
        Intrinsics.checkNotNullParameter(input, "input");
        this.analytics = list;
        this.input = input;
        this.linkAnalytics = list2;
    }

    /* renamed from: a */
    public final List<Analytic> m68861a() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Input getInput() {
        return this.input;
    }

    /* renamed from: c */
    public final List<LinkAnalytic> m68863c() {
        return this.linkAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityBasicCheckBox)) {
            return false;
        }
        IdentityBasicCheckBox identityBasicCheckBox = (IdentityBasicCheckBox) other;
        return Intrinsics.m123810e(this.analytics, identityBasicCheckBox.analytics) && Intrinsics.m123810e(this.input, identityBasicCheckBox.input) && Intrinsics.m123810e(this.linkAnalytics, identityBasicCheckBox.linkAnalytics);
    }

    public int hashCode() {
        List<Analytic> list = this.analytics;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + this.input.hashCode()) * 31;
        List<LinkAnalytic> list2 = this.linkAnalytics;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IdentityBasicCheckBox(analytics=" + this.analytics + ", input=" + this.input + ", linkAnalytics=" + this.linkAnalytics + ")";
    }
}
