package ai;

import bi.C6560d;
import bi.C6580n;
import ci.C8220a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.tn3;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: EgLabsTripCollaborationOnboardingScreenQuery.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0087\b\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000e'()*+,-.#/01&2B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\tJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00102\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%¨\u00063"}, m122960d2 = {"Lai/a;", "Lma/y0;", "Lai/a$e;", "Lmd0/u40;", "context", "<init>", "(Lmd0/u40;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "e", "g", "k", "l", "j", "n", "i", "h", PhoneLaunchActivity.TAG, "m", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ai.a, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class EgLabsTripCollaborationOnboardingScreenQuery implements InterfaceC46510y0<Data> {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final int f4934c = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* compiled from: EgLabsTripCollaborationOnboardingScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lai/a$a;", "", "", "__typename", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ai.a$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String linkName;

        public Analytics(@NotNull String __typename, @NotNull String referrerId, @NotNull String linkName) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            Intrinsics.checkNotNullParameter(linkName, "linkName");
            this.__typename = __typename;
            this.referrerId = referrerId;
            this.linkName = linkName;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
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
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.referrerId, analytics.referrerId) && Intrinsics.m123810e(this.linkName, analytics.linkName);
        }

        public int hashCode() {
            return (((this.__typename.hashCode() * 31) + this.referrerId.hashCode()) * 31) + this.linkName.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", referrerId=" + this.referrerId + ", linkName=" + this.linkName + ")";
        }
    }

    /* compiled from: EgLabsTripCollaborationOnboardingScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lai/a$b;", "", "", "__typename", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ai.a$b, reason: from toString */
    public static final /* data */ class CloseButtonAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String linkName;

        public CloseButtonAnalytics(@NotNull String __typename, @NotNull String referrerId, @NotNull String linkName) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            Intrinsics.checkNotNullParameter(linkName, "linkName");
            this.__typename = __typename;
            this.referrerId = referrerId;
            this.linkName = linkName;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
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
            if (!(other instanceof CloseButtonAnalytics)) {
                return false;
            }
            CloseButtonAnalytics closeButtonAnalytics = (CloseButtonAnalytics) other;
            return Intrinsics.m123810e(this.__typename, closeButtonAnalytics.__typename) && Intrinsics.m123810e(this.referrerId, closeButtonAnalytics.referrerId) && Intrinsics.m123810e(this.linkName, closeButtonAnalytics.linkName);
        }

        public int hashCode() {
            return (((this.__typename.hashCode() * 31) + this.referrerId.hashCode()) * 31) + this.linkName.hashCode();
        }

        @NotNull
        public String toString() {
            return "CloseButtonAnalytics(__typename=" + this.__typename + ", referrerId=" + this.referrerId + ", linkName=" + this.linkName + ")";
        }
    }

    /* compiled from: EgLabsTripCollaborationOnboardingScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lai/a$c;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ai.a$c, reason: from toString */
    public static final /* data */ class CloseButtonIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public CloseButtonIcon(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof CloseButtonIcon)) {
                return false;
            }
            CloseButtonIcon closeButtonIcon = (CloseButtonIcon) other;
            return Intrinsics.m123810e(this.__typename, closeButtonIcon.__typename) && Intrinsics.m123810e(this.icon, closeButtonIcon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "CloseButtonIcon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: EgLabsTripCollaborationOnboardingScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lai/a$d;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ai.a$d, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m3122a() {
            return "query egLabsTripCollaborationOnboardingScreen($context: ContextInput!) { egLabsTripCollaborationOnboardingScreen(context: $context) { __typename headerText image { __typename url description } inspirationSection { icon { __typename ...icon } __typename primaryText primaryTextWeight secondaryText secondaryTextWeight } travelingWithGroupSection { icon { __typename ...icon } __typename primaryText primaryTextWeight secondaryText secondaryTextWeight } getStartedButton { __typename primary analytics { __typename referrerId linkName } } disclaimerSection { primaryText resourceLinks { resourceUrl resourceName } } closeButtonIcon { __typename ...icon } closeButtonAnalytics { __typename referrerId linkName } } }  fragment icon on Icon { id description size token theme title spotLight }";
        }

        public Companion() {
        }
    }

    /* compiled from: EgLabsTripCollaborationOnboardingScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lai/a$e;", "Lma/y0$a;", "Lai/a$g;", "egLabsTripCollaborationOnboardingScreen", "<init>", "(Lai/a$g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lai/a$g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lai/a$g;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ai.a$e, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final EgLabsTripCollaborationOnboardingScreen egLabsTripCollaborationOnboardingScreen;

        public Data(EgLabsTripCollaborationOnboardingScreen egLabsTripCollaborationOnboardingScreen) {
            this.egLabsTripCollaborationOnboardingScreen = egLabsTripCollaborationOnboardingScreen;
        }

        /* renamed from: a, reason: from getter */
        public final EgLabsTripCollaborationOnboardingScreen getEgLabsTripCollaborationOnboardingScreen() {
            return this.egLabsTripCollaborationOnboardingScreen;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.egLabsTripCollaborationOnboardingScreen, ((Data) other).egLabsTripCollaborationOnboardingScreen);
        }

        public int hashCode() {
            EgLabsTripCollaborationOnboardingScreen egLabsTripCollaborationOnboardingScreen = this.egLabsTripCollaborationOnboardingScreen;
            if (egLabsTripCollaborationOnboardingScreen == null) {
                return 0;
            }
            return egLabsTripCollaborationOnboardingScreen.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(egLabsTripCollaborationOnboardingScreen=" + this.egLabsTripCollaborationOnboardingScreen + ")";
        }
    }

    /* compiled from: EgLabsTripCollaborationOnboardingScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lai/a$f;", "", "", "primaryText", "", "Lai/a$m;", "resourceLinks", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ai.a$f, reason: from toString */
    public static final /* data */ class DisclaimerSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String primaryText;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ResourceLink> resourceLinks;

        public DisclaimerSection(@NotNull String primaryText, @NotNull List<ResourceLink> resourceLinks) {
            Intrinsics.checkNotNullParameter(primaryText, "primaryText");
            Intrinsics.checkNotNullParameter(resourceLinks, "resourceLinks");
            this.primaryText = primaryText;
            this.resourceLinks = resourceLinks;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getPrimaryText() {
            return this.primaryText;
        }

        @NotNull
        /* renamed from: b */
        public final List<ResourceLink> m3125b() {
            return this.resourceLinks;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisclaimerSection)) {
                return false;
            }
            DisclaimerSection disclaimerSection = (DisclaimerSection) other;
            return Intrinsics.m123810e(this.primaryText, disclaimerSection.primaryText) && Intrinsics.m123810e(this.resourceLinks, disclaimerSection.resourceLinks);
        }

        public int hashCode() {
            return (this.primaryText.hashCode() * 31) + this.resourceLinks.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisclaimerSection(primaryText=" + this.primaryText + ", resourceLinks=" + this.resourceLinks + ")";
        }
    }

    /* compiled from: EgLabsTripCollaborationOnboardingScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\"\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b%\u0010.\u001a\u0004\b'\u0010/R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b)\u00100\u001a\u0004\b#\u00101R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b,\u00102\u001a\u0004\b!\u00103R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b \u00104\u001a\u0004\b\u001e\u00105¨\u00066"}, m122960d2 = {"Lai/a$g;", "", "", "__typename", "headerText", "Lai/a$k;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Lai/a$l;", "inspirationSection", "Lai/a$n;", "travelingWithGroupSection", "Lai/a$h;", "getStartedButton", "Lai/a$f;", "disclaimerSection", "Lai/a$c;", "closeButtonIcon", "Lai/a$b;", "closeButtonAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lai/a$k;Lai/a$l;Lai/a$n;Lai/a$h;Lai/a$f;Lai/a$c;Lai/a$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "i", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lai/a$k;", PhoneLaunchActivity.TAG, "()Lai/a$k;", "d", "Lai/a$l;", "g", "()Lai/a$l;", "Lai/a$n;", "h", "()Lai/a$n;", "Lai/a$h;", "()Lai/a$h;", "Lai/a$f;", "()Lai/a$f;", "Lai/a$c;", "()Lai/a$c;", "Lai/a$b;", "()Lai/a$b;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ai.a$g, reason: from toString */
    public static final /* data */ class EgLabsTripCollaborationOnboardingScreen {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String headerText;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Image image;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final InspirationSection inspirationSection;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final TravelingWithGroupSection travelingWithGroupSection;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final GetStartedButton getStartedButton;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final DisclaimerSection disclaimerSection;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final CloseButtonIcon closeButtonIcon;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        @NotNull
        public final CloseButtonAnalytics closeButtonAnalytics;

        public EgLabsTripCollaborationOnboardingScreen(@NotNull String __typename, @NotNull String headerText, @NotNull Image image, @NotNull InspirationSection inspirationSection, @NotNull TravelingWithGroupSection travelingWithGroupSection, @NotNull GetStartedButton getStartedButton, @NotNull DisclaimerSection disclaimerSection, @NotNull CloseButtonIcon closeButtonIcon, @NotNull CloseButtonAnalytics closeButtonAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(headerText, "headerText");
            Intrinsics.checkNotNullParameter(image, "image");
            Intrinsics.checkNotNullParameter(inspirationSection, "inspirationSection");
            Intrinsics.checkNotNullParameter(travelingWithGroupSection, "travelingWithGroupSection");
            Intrinsics.checkNotNullParameter(getStartedButton, "getStartedButton");
            Intrinsics.checkNotNullParameter(disclaimerSection, "disclaimerSection");
            Intrinsics.checkNotNullParameter(closeButtonIcon, "closeButtonIcon");
            Intrinsics.checkNotNullParameter(closeButtonAnalytics, "closeButtonAnalytics");
            this.__typename = __typename;
            this.headerText = headerText;
            this.image = image;
            this.inspirationSection = inspirationSection;
            this.travelingWithGroupSection = travelingWithGroupSection;
            this.getStartedButton = getStartedButton;
            this.disclaimerSection = disclaimerSection;
            this.closeButtonIcon = closeButtonIcon;
            this.closeButtonAnalytics = closeButtonAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CloseButtonAnalytics getCloseButtonAnalytics() {
            return this.closeButtonAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final CloseButtonIcon getCloseButtonIcon() {
            return this.closeButtonIcon;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final DisclaimerSection getDisclaimerSection() {
            return this.disclaimerSection;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final GetStartedButton getGetStartedButton() {
            return this.getStartedButton;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getHeaderText() {
            return this.headerText;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EgLabsTripCollaborationOnboardingScreen)) {
                return false;
            }
            EgLabsTripCollaborationOnboardingScreen egLabsTripCollaborationOnboardingScreen = (EgLabsTripCollaborationOnboardingScreen) other;
            return Intrinsics.m123810e(this.__typename, egLabsTripCollaborationOnboardingScreen.__typename) && Intrinsics.m123810e(this.headerText, egLabsTripCollaborationOnboardingScreen.headerText) && Intrinsics.m123810e(this.image, egLabsTripCollaborationOnboardingScreen.image) && Intrinsics.m123810e(this.inspirationSection, egLabsTripCollaborationOnboardingScreen.inspirationSection) && Intrinsics.m123810e(this.travelingWithGroupSection, egLabsTripCollaborationOnboardingScreen.travelingWithGroupSection) && Intrinsics.m123810e(this.getStartedButton, egLabsTripCollaborationOnboardingScreen.getStartedButton) && Intrinsics.m123810e(this.disclaimerSection, egLabsTripCollaborationOnboardingScreen.disclaimerSection) && Intrinsics.m123810e(this.closeButtonIcon, egLabsTripCollaborationOnboardingScreen.closeButtonIcon) && Intrinsics.m123810e(this.closeButtonAnalytics, egLabsTripCollaborationOnboardingScreen.closeButtonAnalytics);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final Image getImage() {
            return this.image;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final InspirationSection getInspirationSection() {
            return this.inspirationSection;
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final TravelingWithGroupSection getTravelingWithGroupSection() {
            return this.travelingWithGroupSection;
        }

        public int hashCode() {
            return (((((((((((((((this.__typename.hashCode() * 31) + this.headerText.hashCode()) * 31) + this.image.hashCode()) * 31) + this.inspirationSection.hashCode()) * 31) + this.travelingWithGroupSection.hashCode()) * 31) + this.getStartedButton.hashCode()) * 31) + this.disclaimerSection.hashCode()) * 31) + this.closeButtonIcon.hashCode()) * 31) + this.closeButtonAnalytics.hashCode();
        }

        @NotNull
        /* renamed from: i, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        public String toString() {
            return "EgLabsTripCollaborationOnboardingScreen(__typename=" + this.__typename + ", headerText=" + this.headerText + ", image=" + this.image + ", inspirationSection=" + this.inspirationSection + ", travelingWithGroupSection=" + this.travelingWithGroupSection + ", getStartedButton=" + this.getStartedButton + ", disclaimerSection=" + this.disclaimerSection + ", closeButtonIcon=" + this.closeButtonIcon + ", closeButtonAnalytics=" + this.closeButtonAnalytics + ")";
        }
    }

    /* compiled from: EgLabsTripCollaborationOnboardingScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lai/a$h;", "", "", "__typename", "primary", "Lai/a$a;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lai/a$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lai/a$a;", "()Lai/a$a;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ai.a$h, reason: from toString */
    public static final /* data */ class GetStartedButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String primary;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Analytics analytics;

        public GetStartedButton(@NotNull String __typename, String str, Analytics analytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.primary = str;
            this.analytics = analytics;
        }

        /* renamed from: a, reason: from getter */
        public final Analytics getAnalytics() {
            return this.analytics;
        }

        /* renamed from: b, reason: from getter */
        public final String getPrimary() {
            return this.primary;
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
            if (!(other instanceof GetStartedButton)) {
                return false;
            }
            GetStartedButton getStartedButton = (GetStartedButton) other;
            return Intrinsics.m123810e(this.__typename, getStartedButton.__typename) && Intrinsics.m123810e(this.primary, getStartedButton.primary) && Intrinsics.m123810e(this.analytics, getStartedButton.analytics);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            String str = this.primary;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Analytics analytics = this.analytics;
            return iHashCode2 + (analytics != null ? analytics.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "GetStartedButton(__typename=" + this.__typename + ", primary=" + this.primary + ", analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: EgLabsTripCollaborationOnboardingScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lai/a$i;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ai.a$i, reason: from toString */
    public static final /* data */ class Icon1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public Icon1(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof Icon1)) {
                return false;
            }
            Icon1 icon1 = (Icon1) other;
            return Intrinsics.m123810e(this.__typename, icon1.__typename) && Intrinsics.m123810e(this.icon, icon1.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon1(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: EgLabsTripCollaborationOnboardingScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lai/a$j;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ai.a$j, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public Icon(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.__typename, icon.__typename) && Intrinsics.m123810e(this.icon, icon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: EgLabsTripCollaborationOnboardingScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lai/a$k;", "", "", "__typename", "url", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ai.a$k, reason: from toString */
    public static final /* data */ class Image {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String url;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String description;

        public Image(@NotNull String __typename, @NotNull String url, @NotNull String description) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(description, "description");
            this.__typename = __typename;
            this.url = url;
            this.description = description;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getUrl() {
            return this.url;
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
            if (!(other instanceof Image)) {
                return false;
            }
            Image image = (Image) other;
            return Intrinsics.m123810e(this.__typename, image.__typename) && Intrinsics.m123810e(this.url, image.url) && Intrinsics.m123810e(this.description, image.description);
        }

        public int hashCode() {
            return (((this.__typename.hashCode() * 31) + this.url.hashCode()) * 31) + this.description.hashCode();
        }

        @NotNull
        public String toString() {
            return "Image(__typename=" + this.__typename + ", url=" + this.url + ", description=" + this.description + ")";
        }
    }

    /* compiled from: EgLabsTripCollaborationOnboardingScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001c\u0010\u001fR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b\u001d\u0010\u000eR\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001e\u001a\u0004\b \u0010\u001f¨\u0006!"}, m122960d2 = {"Lai/a$l;", "", "Lai/a$j;", IconElement.JSON_PROPERTY_ICON, "", "__typename", "primaryText", "Lmd0/tn3;", "primaryTextWeight", "secondaryText", "secondaryTextWeight", "<init>", "(Lai/a$j;Ljava/lang/String;Ljava/lang/String;Lmd0/tn3;Ljava/lang/String;Lmd0/tn3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lai/a$j;", "()Lai/a$j;", "b", "Ljava/lang/String;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lmd0/tn3;", "()Lmd0/tn3;", "e", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ai.a$l, reason: from toString */
    public static final /* data */ class InspirationSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String primaryText;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final tn3 primaryTextWeight;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String secondaryText;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final tn3 secondaryTextWeight;

        public InspirationSection(@NotNull Icon icon, @NotNull String __typename, @NotNull String primaryText, @NotNull tn3 primaryTextWeight, @NotNull String secondaryText, @NotNull tn3 secondaryTextWeight) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(primaryText, "primaryText");
            Intrinsics.checkNotNullParameter(primaryTextWeight, "primaryTextWeight");
            Intrinsics.checkNotNullParameter(secondaryText, "secondaryText");
            Intrinsics.checkNotNullParameter(secondaryTextWeight, "secondaryTextWeight");
            this.icon = icon;
            this.__typename = __typename;
            this.primaryText = primaryText;
            this.primaryTextWeight = primaryTextWeight;
            this.secondaryText = secondaryText;
            this.secondaryTextWeight = secondaryTextWeight;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getPrimaryText() {
            return this.primaryText;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final tn3 getPrimaryTextWeight() {
            return this.primaryTextWeight;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getSecondaryText() {
            return this.secondaryText;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final tn3 getSecondaryTextWeight() {
            return this.secondaryTextWeight;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InspirationSection)) {
                return false;
            }
            InspirationSection inspirationSection = (InspirationSection) other;
            return Intrinsics.m123810e(this.icon, inspirationSection.icon) && Intrinsics.m123810e(this.__typename, inspirationSection.__typename) && Intrinsics.m123810e(this.primaryText, inspirationSection.primaryText) && this.primaryTextWeight == inspirationSection.primaryTextWeight && Intrinsics.m123810e(this.secondaryText, inspirationSection.secondaryText) && this.secondaryTextWeight == inspirationSection.secondaryTextWeight;
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (((((((((this.icon.hashCode() * 31) + this.__typename.hashCode()) * 31) + this.primaryText.hashCode()) * 31) + this.primaryTextWeight.hashCode()) * 31) + this.secondaryText.hashCode()) * 31) + this.secondaryTextWeight.hashCode();
        }

        @NotNull
        public String toString() {
            return "InspirationSection(icon=" + this.icon + ", __typename=" + this.__typename + ", primaryText=" + this.primaryText + ", primaryTextWeight=" + this.primaryTextWeight + ", secondaryText=" + this.secondaryText + ", secondaryTextWeight=" + this.secondaryTextWeight + ")";
        }
    }

    /* compiled from: EgLabsTripCollaborationOnboardingScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lai/a$m;", "", "", "resourceUrl", "resourceName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ai.a$m, reason: from toString */
    public static final /* data */ class ResourceLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String resourceUrl;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String resourceName;

        public ResourceLink(@NotNull String resourceUrl, @NotNull String resourceName) {
            Intrinsics.checkNotNullParameter(resourceUrl, "resourceUrl");
            Intrinsics.checkNotNullParameter(resourceName, "resourceName");
            this.resourceUrl = resourceUrl;
            this.resourceName = resourceName;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getResourceName() {
            return this.resourceName;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getResourceUrl() {
            return this.resourceUrl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResourceLink)) {
                return false;
            }
            ResourceLink resourceLink = (ResourceLink) other;
            return Intrinsics.m123810e(this.resourceUrl, resourceLink.resourceUrl) && Intrinsics.m123810e(this.resourceName, resourceLink.resourceName);
        }

        public int hashCode() {
            return (this.resourceUrl.hashCode() * 31) + this.resourceName.hashCode();
        }

        @NotNull
        public String toString() {
            return "ResourceLink(resourceUrl=" + this.resourceUrl + ", resourceName=" + this.resourceName + ")";
        }
    }

    /* compiled from: EgLabsTripCollaborationOnboardingScreenQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001c\u0010\u001fR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b\u001d\u0010\u000eR\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001e\u001a\u0004\b \u0010\u001f¨\u0006!"}, m122960d2 = {"Lai/a$n;", "", "Lai/a$i;", IconElement.JSON_PROPERTY_ICON, "", "__typename", "primaryText", "Lmd0/tn3;", "primaryTextWeight", "secondaryText", "secondaryTextWeight", "<init>", "(Lai/a$i;Ljava/lang/String;Ljava/lang/String;Lmd0/tn3;Ljava/lang/String;Lmd0/tn3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lai/a$i;", "()Lai/a$i;", "b", "Ljava/lang/String;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lmd0/tn3;", "()Lmd0/tn3;", "e", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ai.a$n, reason: from toString */
    public static final /* data */ class TravelingWithGroupSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon1 icon;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String primaryText;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final tn3 primaryTextWeight;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String secondaryText;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final tn3 secondaryTextWeight;

        public TravelingWithGroupSection(@NotNull Icon1 icon, @NotNull String __typename, @NotNull String primaryText, @NotNull tn3 primaryTextWeight, @NotNull String secondaryText, @NotNull tn3 secondaryTextWeight) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(primaryText, "primaryText");
            Intrinsics.checkNotNullParameter(primaryTextWeight, "primaryTextWeight");
            Intrinsics.checkNotNullParameter(secondaryText, "secondaryText");
            Intrinsics.checkNotNullParameter(secondaryTextWeight, "secondaryTextWeight");
            this.icon = icon;
            this.__typename = __typename;
            this.primaryText = primaryText;
            this.primaryTextWeight = primaryTextWeight;
            this.secondaryText = secondaryText;
            this.secondaryTextWeight = secondaryTextWeight;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Icon1 getIcon() {
            return this.icon;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getPrimaryText() {
            return this.primaryText;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final tn3 getPrimaryTextWeight() {
            return this.primaryTextWeight;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getSecondaryText() {
            return this.secondaryText;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final tn3 getSecondaryTextWeight() {
            return this.secondaryTextWeight;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TravelingWithGroupSection)) {
                return false;
            }
            TravelingWithGroupSection travelingWithGroupSection = (TravelingWithGroupSection) other;
            return Intrinsics.m123810e(this.icon, travelingWithGroupSection.icon) && Intrinsics.m123810e(this.__typename, travelingWithGroupSection.__typename) && Intrinsics.m123810e(this.primaryText, travelingWithGroupSection.primaryText) && this.primaryTextWeight == travelingWithGroupSection.primaryTextWeight && Intrinsics.m123810e(this.secondaryText, travelingWithGroupSection.secondaryText) && this.secondaryTextWeight == travelingWithGroupSection.secondaryTextWeight;
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (((((((((this.icon.hashCode() * 31) + this.__typename.hashCode()) * 31) + this.primaryText.hashCode()) * 31) + this.primaryTextWeight.hashCode()) * 31) + this.secondaryText.hashCode()) * 31) + this.secondaryTextWeight.hashCode();
        }

        @NotNull
        public String toString() {
            return "TravelingWithGroupSection(icon=" + this.icon + ", __typename=" + this.__typename + ", primaryText=" + this.primaryText + ", primaryTextWeight=" + this.primaryTextWeight + ", secondaryText=" + this.secondaryText + ", secondaryTextWeight=" + this.secondaryTextWeight + ")";
        }
    }

    public EgLabsTripCollaborationOnboardingScreenQuery(@NotNull ContextInput context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C6560d.f34576a, false, 1, null);
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String document() {
        return INSTANCE.m3122a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof EgLabsTripCollaborationOnboardingScreenQuery) && Intrinsics.m123810e(this.context, ((EgLabsTripCollaborationOnboardingScreenQuery) other).context);
    }

    public int hashCode() {
        return this.context.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "acea038755a68cc8e4fcb69dd8a00e071e37481fc9a210bf01bf202045e3b77d";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "egLabsTripCollaborationOnboardingScreen";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C8220a.f42109a.m33623a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C6580n.f34634a.m28617a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "EgLabsTripCollaborationOnboardingScreenQuery(context=" + this.context + ")";
    }
}
