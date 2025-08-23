package l30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.List;
import ke.ClickStreamEventFragment;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravellerSearchFeedback.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001:\b\u001b\u0017#!\u0015\u001f\u001d$B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006%"}, m122960d2 = {"Ll30/v1;", "Lma/m0;", "Ll30/v1$e;", "clickEvent", "Ll30/v1$b;", "clickAction", "Ll30/v1$g;", "directFeedbackCallToAction", "<init>", "(Ll30/v1$e;Ll30/v1$b;Ll30/v1$g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ll30/v1$e;", "b", "()Ll30/v1$e;", "getClickEvent$annotations", "()V", "e", "Ll30/v1$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ll30/v1$b;", PhoneLaunchActivity.TAG, "Ll30/v1$g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ll30/v1$g;", "g", "h", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l30.v1, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class TravellerSearchFeedback implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ClickEvent clickEvent;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ClickAction clickAction;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final DirectFeedbackCallToAction directFeedbackCallToAction;

    /* compiled from: TravellerSearchFeedback.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ll30/v1$a;", "", "", "__typename", "Ll30/s;", "inlineLink", "<init>", "(Ljava/lang/String;Ll30/s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll30/s;", "()Ll30/s;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l30.v1$a, reason: from toString */
    public static final /* data */ class CallToAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final InlineLink inlineLink;

        public CallToAction(@NotNull String __typename, InlineLink inlineLink) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.inlineLink = inlineLink;
        }

        /* renamed from: a, reason: from getter */
        public final InlineLink getInlineLink() {
            return this.inlineLink;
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
            if (!(other instanceof CallToAction)) {
                return false;
            }
            CallToAction callToAction = (CallToAction) other;
            return Intrinsics.m123810e(this.__typename, callToAction.__typename) && Intrinsics.m123810e(this.inlineLink, callToAction.inlineLink);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            InlineLink inlineLink = this.inlineLink;
            return iHashCode + (inlineLink == null ? 0 : inlineLink.hashCode());
        }

        @NotNull
        public String toString() {
            return "CallToAction(__typename=" + this.__typename + ", inlineLink=" + this.inlineLink + ")";
        }
    }

    /* compiled from: TravellerSearchFeedback.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ll30/v1$b;", "", "Ll30/v1$c;", "clickAnalytics", "Ll30/v1$d;", "clickEvent", "<init>", "(Ll30/v1$c;Ll30/v1$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll30/v1$c;", "()Ll30/v1$c;", "b", "Ll30/v1$d;", "()Ll30/v1$d;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l30.v1$b, reason: from toString */
    public static final /* data */ class ClickAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final ClickAnalytics clickAnalytics;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ClickEvent1 clickEvent;

        public ClickAction(ClickAnalytics clickAnalytics, ClickEvent1 clickEvent1) {
            this.clickAnalytics = clickAnalytics;
            this.clickEvent = clickEvent1;
        }

        /* renamed from: a, reason: from getter */
        public final ClickAnalytics getClickAnalytics() {
            return this.clickAnalytics;
        }

        /* renamed from: b, reason: from getter */
        public final ClickEvent1 getClickEvent() {
            return this.clickEvent;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClickAction)) {
                return false;
            }
            ClickAction clickAction = (ClickAction) other;
            return Intrinsics.m123810e(this.clickAnalytics, clickAction.clickAnalytics) && Intrinsics.m123810e(this.clickEvent, clickAction.clickEvent);
        }

        public int hashCode() {
            ClickAnalytics clickAnalytics = this.clickAnalytics;
            int iHashCode = (clickAnalytics == null ? 0 : clickAnalytics.hashCode()) * 31;
            ClickEvent1 clickEvent1 = this.clickEvent;
            return iHashCode + (clickEvent1 != null ? clickEvent1.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ClickAction(clickAnalytics=" + this.clickAnalytics + ", clickEvent=" + this.clickEvent + ")";
        }
    }

    /* compiled from: TravellerSearchFeedback.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ll30/v1$c;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l30.v1$c, reason: from toString */
    public static final /* data */ class ClickAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public ClickAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof ClickAnalytics)) {
                return false;
            }
            ClickAnalytics clickAnalytics = (ClickAnalytics) other;
            return Intrinsics.m123810e(this.__typename, clickAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, clickAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClickAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: TravellerSearchFeedback.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ll30/v1$d;", "", "", "__typename", "Lke/a;", "clickStreamEventFragment", "<init>", "(Ljava/lang/String;Lke/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/a;", "()Lke/a;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l30.v1$d, reason: from toString */
    public static final /* data */ class ClickEvent1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClickStreamEventFragment clickStreamEventFragment;

        public ClickEvent1(@NotNull String __typename, @NotNull ClickStreamEventFragment clickStreamEventFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clickStreamEventFragment, "clickStreamEventFragment");
            this.__typename = __typename;
            this.clickStreamEventFragment = clickStreamEventFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClickStreamEventFragment getClickStreamEventFragment() {
            return this.clickStreamEventFragment;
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
            if (!(other instanceof ClickEvent1)) {
                return false;
            }
            ClickEvent1 clickEvent1 = (ClickEvent1) other;
            return Intrinsics.m123810e(this.__typename, clickEvent1.__typename) && Intrinsics.m123810e(this.clickStreamEventFragment, clickEvent1.clickStreamEventFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clickStreamEventFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClickEvent1(__typename=" + this.__typename + ", clickStreamEventFragment=" + this.clickStreamEventFragment + ")";
        }
    }

    /* compiled from: TravellerSearchFeedback.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ll30/v1$e;", "", "", "__typename", "Lke/a;", "clickStreamEventFragment", "<init>", "(Ljava/lang/String;Lke/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/a;", "()Lke/a;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l30.v1$e, reason: from toString */
    public static final /* data */ class ClickEvent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClickStreamEventFragment clickStreamEventFragment;

        public ClickEvent(@NotNull String __typename, @NotNull ClickStreamEventFragment clickStreamEventFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clickStreamEventFragment, "clickStreamEventFragment");
            this.__typename = __typename;
            this.clickStreamEventFragment = clickStreamEventFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClickStreamEventFragment getClickStreamEventFragment() {
            return this.clickStreamEventFragment;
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
            if (!(other instanceof ClickEvent)) {
                return false;
            }
            ClickEvent clickEvent = (ClickEvent) other;
            return Intrinsics.m123810e(this.__typename, clickEvent.__typename) && Intrinsics.m123810e(this.clickStreamEventFragment, clickEvent.clickStreamEventFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clickStreamEventFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClickEvent(__typename=" + this.__typename + ", clickStreamEventFragment=" + this.clickStreamEventFragment + ")";
        }
    }

    /* compiled from: TravellerSearchFeedback.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Ll30/v1$f;", "", "", Element.JSON_PROPERTY_KEY, "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l30.v1$f, reason: from toString */
    public static final /* data */ class ContextValue {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String key;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public ContextValue(@NotNull String key, @NotNull String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.key = key;
            this.value = value;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ContextValue)) {
                return false;
            }
            ContextValue contextValue = (ContextValue) other;
            return Intrinsics.m123810e(this.key, contextValue.key) && Intrinsics.m123810e(this.value, contextValue.value);
        }

        public int hashCode() {
            return (this.key.hashCode() * 31) + this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "ContextValue(key=" + this.key + ", value=" + this.value + ")";
        }
    }

    /* compiled from: TravellerSearchFeedback.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0017\u0010\"R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010#\u001a\u0004\b \u0010$¨\u0006%"}, m122960d2 = {"Ll30/v1$g;", "", "", "promptId", "", "eager", "", "Ll30/v1$f;", "contextValues", "Ll30/v1$a;", "callToAction", "Ll30/v1$h;", "postSubmitDisplay", "<init>", "(Ljava/lang/String;ZLjava/util/List;Ll30/v1$a;Ll30/v1$h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "Ljava/util/List;", "()Ljava/util/List;", "d", "Ll30/v1$a;", "()Ll30/v1$a;", "Ll30/v1$h;", "()Ll30/v1$h;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l30.v1$g, reason: from toString */
    public static final /* data */ class DirectFeedbackCallToAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String promptId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean eager;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ContextValue> contextValues;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final CallToAction callToAction;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final PostSubmitDisplay postSubmitDisplay;

        public DirectFeedbackCallToAction(@NotNull String promptId, boolean z14, @NotNull List<ContextValue> contextValues, @NotNull CallToAction callToAction, PostSubmitDisplay postSubmitDisplay) {
            Intrinsics.checkNotNullParameter(promptId, "promptId");
            Intrinsics.checkNotNullParameter(contextValues, "contextValues");
            Intrinsics.checkNotNullParameter(callToAction, "callToAction");
            this.promptId = promptId;
            this.eager = z14;
            this.contextValues = contextValues;
            this.callToAction = callToAction;
            this.postSubmitDisplay = postSubmitDisplay;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CallToAction getCallToAction() {
            return this.callToAction;
        }

        @NotNull
        /* renamed from: b */
        public final List<ContextValue> m135394b() {
            return this.contextValues;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getEager() {
            return this.eager;
        }

        /* renamed from: d, reason: from getter */
        public final PostSubmitDisplay getPostSubmitDisplay() {
            return this.postSubmitDisplay;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getPromptId() {
            return this.promptId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DirectFeedbackCallToAction)) {
                return false;
            }
            DirectFeedbackCallToAction directFeedbackCallToAction = (DirectFeedbackCallToAction) other;
            return Intrinsics.m123810e(this.promptId, directFeedbackCallToAction.promptId) && this.eager == directFeedbackCallToAction.eager && Intrinsics.m123810e(this.contextValues, directFeedbackCallToAction.contextValues) && Intrinsics.m123810e(this.callToAction, directFeedbackCallToAction.callToAction) && Intrinsics.m123810e(this.postSubmitDisplay, directFeedbackCallToAction.postSubmitDisplay);
        }

        public int hashCode() {
            int iHashCode = ((((((this.promptId.hashCode() * 31) + Boolean.hashCode(this.eager)) * 31) + this.contextValues.hashCode()) * 31) + this.callToAction.hashCode()) * 31;
            PostSubmitDisplay postSubmitDisplay = this.postSubmitDisplay;
            return iHashCode + (postSubmitDisplay == null ? 0 : postSubmitDisplay.hashCode());
        }

        @NotNull
        public String toString() {
            return "DirectFeedbackCallToAction(promptId=" + this.promptId + ", eager=" + this.eager + ", contextValues=" + this.contextValues + ", callToAction=" + this.callToAction + ", postSubmitDisplay=" + this.postSubmitDisplay + ")";
        }
    }

    /* compiled from: TravellerSearchFeedback.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ll30/v1$h;", "", "", "__typename", "Ll30/w0;", "submitDisplay", "<init>", "(Ljava/lang/String;Ll30/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll30/w0;", "()Ll30/w0;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l30.v1$h, reason: from toString */
    public static final /* data */ class PostSubmitDisplay {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final SubmitDisplay submitDisplay;

        public PostSubmitDisplay(@NotNull String __typename, SubmitDisplay submitDisplay) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.submitDisplay = submitDisplay;
        }

        /* renamed from: a, reason: from getter */
        public final SubmitDisplay getSubmitDisplay() {
            return this.submitDisplay;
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
            if (!(other instanceof PostSubmitDisplay)) {
                return false;
            }
            PostSubmitDisplay postSubmitDisplay = (PostSubmitDisplay) other;
            return Intrinsics.m123810e(this.__typename, postSubmitDisplay.__typename) && Intrinsics.m123810e(this.submitDisplay, postSubmitDisplay.submitDisplay);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            SubmitDisplay submitDisplay = this.submitDisplay;
            return iHashCode + (submitDisplay == null ? 0 : submitDisplay.hashCode());
        }

        @NotNull
        public String toString() {
            return "PostSubmitDisplay(__typename=" + this.__typename + ", submitDisplay=" + this.submitDisplay + ")";
        }
    }

    public TravellerSearchFeedback(ClickEvent clickEvent, ClickAction clickAction, DirectFeedbackCallToAction directFeedbackCallToAction) {
        this.clickEvent = clickEvent;
        this.clickAction = clickAction;
        this.directFeedbackCallToAction = directFeedbackCallToAction;
    }

    /* renamed from: a, reason: from getter */
    public final ClickAction getClickAction() {
        return this.clickAction;
    }

    /* renamed from: b, reason: from getter */
    public final ClickEvent getClickEvent() {
        return this.clickEvent;
    }

    /* renamed from: c, reason: from getter */
    public final DirectFeedbackCallToAction getDirectFeedbackCallToAction() {
        return this.directFeedbackCallToAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravellerSearchFeedback)) {
            return false;
        }
        TravellerSearchFeedback travellerSearchFeedback = (TravellerSearchFeedback) other;
        return Intrinsics.m123810e(this.clickEvent, travellerSearchFeedback.clickEvent) && Intrinsics.m123810e(this.clickAction, travellerSearchFeedback.clickAction) && Intrinsics.m123810e(this.directFeedbackCallToAction, travellerSearchFeedback.directFeedbackCallToAction);
    }

    public int hashCode() {
        ClickEvent clickEvent = this.clickEvent;
        int iHashCode = (clickEvent == null ? 0 : clickEvent.hashCode()) * 31;
        ClickAction clickAction = this.clickAction;
        int iHashCode2 = (iHashCode + (clickAction == null ? 0 : clickAction.hashCode())) * 31;
        DirectFeedbackCallToAction directFeedbackCallToAction = this.directFeedbackCallToAction;
        return iHashCode2 + (directFeedbackCallToAction != null ? directFeedbackCallToAction.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TravellerSearchFeedback(clickEvent=" + this.clickEvent + ", clickAction=" + this.clickAction + ", directFeedbackCallToAction=" + this.directFeedbackCallToAction + ")";
    }
}
