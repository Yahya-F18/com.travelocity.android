package o03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentitySubmitAction.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001:\u0005!$)\u001f\"By\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010 \u001a\u0004\b\"\u0010\u0016R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b&\u0010*R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010 \u001a\u0004\b'\u0010\u0016R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00078\u0006¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b+\u0010*R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b-\u00100R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b1\u0010 \u001a\u0004\b,\u0010\u0016R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b2\u0010(\u001a\u0004\b\u001f\u0010*¨\u00063"}, m122960d2 = {"Lo03/s5;", "Lma/m0;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lo03/s5$a;", "analytics", "context", "", "Lo03/s5$b;", "atoActions", "inputIds", "migrationContext", "Lo03/s5$d;", "requestInputPairList", "Lo03/s5$e;", "saveCredentialsInputIds", "retrieveAtoLayout", "Lo03/s5$c;", "clickStreamAnalytics", "<init>", "(Ljava/lang/String;Lo03/s5$a;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lo03/s5$e;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Lo03/s5$a;", "b", "()Lo03/s5$a;", PhoneLaunchActivity.TAG, "g", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "h", "i", "j", "k", "Lo03/s5$e;", "()Lo03/s5$e;", "l", "m", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.s5, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class IdentitySubmitAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Analytics analytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String context;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<AtoAction> atoActions;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> inputIds;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String migrationContext;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<RequestInputPairList> requestInputPairList;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final SaveCredentialsInputIds saveCredentialsInputIds;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final String retrieveAtoLayout;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final List<ClickStreamAnalytic> clickStreamAnalytics;

    /* compiled from: IdentitySubmitAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/s5$a;", "", "", "__typename", "Lo03/q;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lo03/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/q;", "()Lo03/q;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.s5$a, reason: from toString */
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

    /* compiled from: IdentitySubmitAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/s5$b;", "", "", "__typename", "Lo03/d1;", "identityATOWidgetAction", "<init>", "(Ljava/lang/String;Lo03/d1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/d1;", "()Lo03/d1;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.s5$b, reason: from toString */
    public static final /* data */ class AtoAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityATOWidgetAction identityATOWidgetAction;

        public AtoAction(@NotNull String __typename, @NotNull IdentityATOWidgetAction identityATOWidgetAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identityATOWidgetAction, "identityATOWidgetAction");
            this.__typename = __typename;
            this.identityATOWidgetAction = identityATOWidgetAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityATOWidgetAction getIdentityATOWidgetAction() {
            return this.identityATOWidgetAction;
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
            if (!(other instanceof AtoAction)) {
                return false;
            }
            AtoAction atoAction = (AtoAction) other;
            return Intrinsics.m123810e(this.__typename, atoAction.__typename) && Intrinsics.m123810e(this.identityATOWidgetAction, atoAction.identityATOWidgetAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityATOWidgetAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "AtoAction(__typename=" + this.__typename + ", identityATOWidgetAction=" + this.identityATOWidgetAction + ")";
        }
    }

    /* compiled from: IdentitySubmitAction.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u001b\u0010\u001f¨\u0006 "}, m122960d2 = {"Lo03/s5$c;", "", "", "__typename", "Lo03/f1;", "identityAnalyticsImpressionEvent", "Lo03/h1;", "identityAnalyticsInteractionEvent", "Lo03/j1;", "identityAnalyticsOutcomeEvent", "<init>", "(Ljava/lang/String;Lo03/f1;Lo03/h1;Lo03/j1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lo03/f1;", "()Lo03/f1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lo03/h1;", "()Lo03/h1;", "Lo03/j1;", "()Lo03/j1;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.s5$c, reason: from toString */
    public static final /* data */ class ClickStreamAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final IdentityAnalyticsImpressionEvent identityAnalyticsImpressionEvent;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final IdentityAnalyticsInteractionEvent identityAnalyticsInteractionEvent;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent;

        public ClickStreamAnalytic(@NotNull String __typename, IdentityAnalyticsImpressionEvent identityAnalyticsImpressionEvent, IdentityAnalyticsInteractionEvent identityAnalyticsInteractionEvent, IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.identityAnalyticsImpressionEvent = identityAnalyticsImpressionEvent;
            this.identityAnalyticsInteractionEvent = identityAnalyticsInteractionEvent;
            this.identityAnalyticsOutcomeEvent = identityAnalyticsOutcomeEvent;
        }

        /* renamed from: a, reason: from getter */
        public final IdentityAnalyticsImpressionEvent getIdentityAnalyticsImpressionEvent() {
            return this.identityAnalyticsImpressionEvent;
        }

        /* renamed from: b, reason: from getter */
        public final IdentityAnalyticsInteractionEvent getIdentityAnalyticsInteractionEvent() {
            return this.identityAnalyticsInteractionEvent;
        }

        /* renamed from: c, reason: from getter */
        public final IdentityAnalyticsOutcomeEvent getIdentityAnalyticsOutcomeEvent() {
            return this.identityAnalyticsOutcomeEvent;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClickStreamAnalytic)) {
                return false;
            }
            ClickStreamAnalytic clickStreamAnalytic = (ClickStreamAnalytic) other;
            return Intrinsics.m123810e(this.__typename, clickStreamAnalytic.__typename) && Intrinsics.m123810e(this.identityAnalyticsImpressionEvent, clickStreamAnalytic.identityAnalyticsImpressionEvent) && Intrinsics.m123810e(this.identityAnalyticsInteractionEvent, clickStreamAnalytic.identityAnalyticsInteractionEvent) && Intrinsics.m123810e(this.identityAnalyticsOutcomeEvent, clickStreamAnalytic.identityAnalyticsOutcomeEvent);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            IdentityAnalyticsImpressionEvent identityAnalyticsImpressionEvent = this.identityAnalyticsImpressionEvent;
            int iHashCode2 = (iHashCode + (identityAnalyticsImpressionEvent == null ? 0 : identityAnalyticsImpressionEvent.hashCode())) * 31;
            IdentityAnalyticsInteractionEvent identityAnalyticsInteractionEvent = this.identityAnalyticsInteractionEvent;
            int iHashCode3 = (iHashCode2 + (identityAnalyticsInteractionEvent == null ? 0 : identityAnalyticsInteractionEvent.hashCode())) * 31;
            IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent = this.identityAnalyticsOutcomeEvent;
            return iHashCode3 + (identityAnalyticsOutcomeEvent != null ? identityAnalyticsOutcomeEvent.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ClickStreamAnalytic(__typename=" + this.__typename + ", identityAnalyticsImpressionEvent=" + this.identityAnalyticsImpressionEvent + ", identityAnalyticsInteractionEvent=" + this.identityAnalyticsInteractionEvent + ", identityAnalyticsOutcomeEvent=" + this.identityAnalyticsOutcomeEvent + ")";
        }
    }

    /* compiled from: IdentitySubmitAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/s5$d;", "", "", "__typename", "Lo03/x3;", "identityRequestInputPair", "<init>", "(Ljava/lang/String;Lo03/x3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/x3;", "()Lo03/x3;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.s5$d, reason: from toString */
    public static final /* data */ class RequestInputPairList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityRequestInputPair identityRequestInputPair;

        public RequestInputPairList(@NotNull String __typename, @NotNull IdentityRequestInputPair identityRequestInputPair) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identityRequestInputPair, "identityRequestInputPair");
            this.__typename = __typename;
            this.identityRequestInputPair = identityRequestInputPair;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityRequestInputPair getIdentityRequestInputPair() {
            return this.identityRequestInputPair;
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
            if (!(other instanceof RequestInputPairList)) {
                return false;
            }
            RequestInputPairList requestInputPairList = (RequestInputPairList) other;
            return Intrinsics.m123810e(this.__typename, requestInputPairList.__typename) && Intrinsics.m123810e(this.identityRequestInputPair, requestInputPairList.identityRequestInputPair);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityRequestInputPair.hashCode();
        }

        @NotNull
        public String toString() {
            return "RequestInputPairList(__typename=" + this.__typename + ", identityRequestInputPair=" + this.identityRequestInputPair + ")";
        }
    }

    /* compiled from: IdentitySubmitAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/s5$e;", "", "", "__typename", "Lo03/k4;", "identitySaveCredentialsInputIdsMapping", "<init>", "(Ljava/lang/String;Lo03/k4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/k4;", "()Lo03/k4;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.s5$e, reason: from toString */
    public static final /* data */ class SaveCredentialsInputIds {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentitySaveCredentialsInputIdsMapping identitySaveCredentialsInputIdsMapping;

        public SaveCredentialsInputIds(@NotNull String __typename, @NotNull IdentitySaveCredentialsInputIdsMapping identitySaveCredentialsInputIdsMapping) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identitySaveCredentialsInputIdsMapping, "identitySaveCredentialsInputIdsMapping");
            this.__typename = __typename;
            this.identitySaveCredentialsInputIdsMapping = identitySaveCredentialsInputIdsMapping;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentitySaveCredentialsInputIdsMapping getIdentitySaveCredentialsInputIdsMapping() {
            return this.identitySaveCredentialsInputIdsMapping;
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
            if (!(other instanceof SaveCredentialsInputIds)) {
                return false;
            }
            SaveCredentialsInputIds saveCredentialsInputIds = (SaveCredentialsInputIds) other;
            return Intrinsics.m123810e(this.__typename, saveCredentialsInputIds.__typename) && Intrinsics.m123810e(this.identitySaveCredentialsInputIdsMapping, saveCredentialsInputIds.identitySaveCredentialsInputIdsMapping);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identitySaveCredentialsInputIdsMapping.hashCode();
        }

        @NotNull
        public String toString() {
            return "SaveCredentialsInputIds(__typename=" + this.__typename + ", identitySaveCredentialsInputIdsMapping=" + this.identitySaveCredentialsInputIdsMapping + ")";
        }
    }

    public IdentitySubmitAction(String str, @NotNull Analytics analytics, @NotNull String context, @NotNull List<AtoAction> atoActions, @NotNull List<String> inputIds, String str2, @NotNull List<RequestInputPairList> requestInputPairList, SaveCredentialsInputIds saveCredentialsInputIds, String str3, List<ClickStreamAnalytic> list) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(atoActions, "atoActions");
        Intrinsics.checkNotNullParameter(inputIds, "inputIds");
        Intrinsics.checkNotNullParameter(requestInputPairList, "requestInputPairList");
        this.accessibility = str;
        this.analytics = analytics;
        this.context = context;
        this.atoActions = atoActions;
        this.inputIds = inputIds;
        this.migrationContext = str2;
        this.requestInputPairList = requestInputPairList;
        this.saveCredentialsInputIds = saveCredentialsInputIds;
        this.retrieveAtoLayout = str3;
        this.clickStreamAnalytics = list;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: c */
    public final List<AtoAction> m176865c() {
        return this.atoActions;
    }

    /* renamed from: d */
    public final List<ClickStreamAnalytic> m176866d() {
        return this.clickStreamAnalytics;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getContext() {
        return this.context;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentitySubmitAction)) {
            return false;
        }
        IdentitySubmitAction identitySubmitAction = (IdentitySubmitAction) other;
        return Intrinsics.m123810e(this.accessibility, identitySubmitAction.accessibility) && Intrinsics.m123810e(this.analytics, identitySubmitAction.analytics) && Intrinsics.m123810e(this.context, identitySubmitAction.context) && Intrinsics.m123810e(this.atoActions, identitySubmitAction.atoActions) && Intrinsics.m123810e(this.inputIds, identitySubmitAction.inputIds) && Intrinsics.m123810e(this.migrationContext, identitySubmitAction.migrationContext) && Intrinsics.m123810e(this.requestInputPairList, identitySubmitAction.requestInputPairList) && Intrinsics.m123810e(this.saveCredentialsInputIds, identitySubmitAction.saveCredentialsInputIds) && Intrinsics.m123810e(this.retrieveAtoLayout, identitySubmitAction.retrieveAtoLayout) && Intrinsics.m123810e(this.clickStreamAnalytics, identitySubmitAction.clickStreamAnalytics);
    }

    @NotNull
    /* renamed from: f */
    public final List<String> m176868f() {
        return this.inputIds;
    }

    /* renamed from: g, reason: from getter */
    public final String getMigrationContext() {
        return this.migrationContext;
    }

    @NotNull
    /* renamed from: h */
    public final List<RequestInputPairList> m176870h() {
        return this.requestInputPairList;
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (((((((((str == null ? 0 : str.hashCode()) * 31) + this.analytics.hashCode()) * 31) + this.context.hashCode()) * 31) + this.atoActions.hashCode()) * 31) + this.inputIds.hashCode()) * 31;
        String str2 = this.migrationContext;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.requestInputPairList.hashCode()) * 31;
        SaveCredentialsInputIds saveCredentialsInputIds = this.saveCredentialsInputIds;
        int iHashCode3 = (iHashCode2 + (saveCredentialsInputIds == null ? 0 : saveCredentialsInputIds.hashCode())) * 31;
        String str3 = this.retrieveAtoLayout;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<ClickStreamAnalytic> list = this.clickStreamAnalytics;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final String getRetrieveAtoLayout() {
        return this.retrieveAtoLayout;
    }

    /* renamed from: j, reason: from getter */
    public final SaveCredentialsInputIds getSaveCredentialsInputIds() {
        return this.saveCredentialsInputIds;
    }

    @NotNull
    public String toString() {
        return "IdentitySubmitAction(accessibility=" + this.accessibility + ", analytics=" + this.analytics + ", context=" + this.context + ", atoActions=" + this.atoActions + ", inputIds=" + this.inputIds + ", migrationContext=" + this.migrationContext + ", requestInputPairList=" + this.requestInputPairList + ", saveCredentialsInputIds=" + this.saveCredentialsInputIds + ", retrieveAtoLayout=" + this.retrieveAtoLayout + ", clickStreamAnalytics=" + this.clickStreamAnalytics + ")";
    }
}
