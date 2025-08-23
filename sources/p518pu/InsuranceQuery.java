package p518pu;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.ResidencyDetailsInput;
import md0.m53;
import md0.v33;
import md0.vw1;
import md0.xr1;
import nu.InsurtechClickstreamAnalyticsData;
import nu.InsurtechViewModule;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechBanner;
import p390ku.InsurtechDialog;
import p390ku.InsurtechMessageInfo;
import p390ku.InsurtechMessagingcard;
import p390ku.InsurtechModuleHeading;
import p390ku.InsurtechResidencyModuleFragment;
import p390ku.InsurtechSection;
import p390ku.InsurtechShoppingModuleBottomInfoFragment;
import p390ku.InsurtechTestimonialFragment;
import p552qu.C63085e;
import p552qu.C63096p;
import p623tu.C74135a;
import qa.InterfaceC62145g;
import ru.InsurtechBadge;
import ru.InsurtechMessagingCard;

/* compiled from: InsuranceQuery.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001a\b\u0086\b\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00020\u0001:\u001067.+89:;<=>02?@3BM\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0011J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b#\u0010\u0011J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020\u00182\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00058\u0006¢\u0006\f\n\u0004\b2\u0010/\u001a\u0004\b2\u00101R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b.\u00105R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00058\u0006¢\u0006\f\n\u0004\b0\u0010/\u001a\u0004\b3\u00101¨\u0006A"}, m122960d2 = {"Lpu/a;", "Lma/y0;", "Lpu/a$f;", "Lmd0/u40;", "context", "Lma/w0;", "", "sessionId", "Lmd0/l53;", "residencyDetails", "Lmd0/xr1;", "insurtechClientId", "Lmd0/m53;", "residencyState", "<init>", "(Lmd0/u40;Lma/w0;Lma/w0;Lmd0/xr1;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "e", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lmd0/xr1;", "()Lmd0/xr1;", PhoneLaunchActivity.TAG, "m", "l", "k", "n", "i", "j", "g", "o", "h", "p", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pu.a, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class InsuranceQuery implements InterfaceC46510y0<Data> {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> sessionId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ResidencyDetailsInput> residencyDetails;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final xr1 insurtechClientId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<m53> residencyState;

    /* compiled from: InsuranceQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpu/a$a;", "", "", "__typename", "Lru/a;", "insurtechBadge", "<init>", "(Ljava/lang/String;Lru/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lru/a;", "()Lru/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pu.a$a, reason: from toString */
    public static final /* data */ class Badge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechBadge insurtechBadge;

        public Badge(@NotNull String __typename, @NotNull InsurtechBadge insurtechBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechBadge, "insurtechBadge");
            this.__typename = __typename;
            this.insurtechBadge = insurtechBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechBadge getInsurtechBadge() {
            return this.insurtechBadge;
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
            if (!(other instanceof Badge)) {
                return false;
            }
            Badge badge = (Badge) other;
            return Intrinsics.m123810e(this.__typename, badge.__typename) && Intrinsics.m123810e(this.insurtechBadge, badge.insurtechBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "Badge(__typename=" + this.__typename + ", insurtechBadge=" + this.insurtechBadge + ")";
        }
    }

    /* compiled from: InsuranceQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpu/a$b;", "", "", "__typename", "Lku/u;", "insurtechBanner", "<init>", "(Ljava/lang/String;Lku/u;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/u;", "()Lku/u;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pu.a$b, reason: from toString */
    public static final /* data */ class Banner {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechBanner insurtechBanner;

        public Banner(@NotNull String __typename, @NotNull InsurtechBanner insurtechBanner) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechBanner, "insurtechBanner");
            this.__typename = __typename;
            this.insurtechBanner = insurtechBanner;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechBanner getInsurtechBanner() {
            return this.insurtechBanner;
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
            if (!(other instanceof Banner)) {
                return false;
            }
            Banner banner = (Banner) other;
            return Intrinsics.m123810e(this.__typename, banner.__typename) && Intrinsics.m123810e(this.insurtechBanner, banner.insurtechBanner);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechBanner.hashCode();
        }

        @NotNull
        public String toString() {
            return "Banner(__typename=" + this.__typename + ", insurtechBanner=" + this.insurtechBanner + ")";
        }
    }

    /* compiled from: InsuranceQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpu/a$c;", "", "", "__typename", "Lku/i8;", "insurtechShoppingModuleBottomInfoFragment", "<init>", "(Ljava/lang/String;Lku/i8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/i8;", "()Lku/i8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pu.a$c, reason: from toString */
    public static final /* data */ class BottomInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechShoppingModuleBottomInfoFragment insurtechShoppingModuleBottomInfoFragment;

        public BottomInfo(@NotNull String __typename, @NotNull InsurtechShoppingModuleBottomInfoFragment insurtechShoppingModuleBottomInfoFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechShoppingModuleBottomInfoFragment, "insurtechShoppingModuleBottomInfoFragment");
            this.__typename = __typename;
            this.insurtechShoppingModuleBottomInfoFragment = insurtechShoppingModuleBottomInfoFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechShoppingModuleBottomInfoFragment getInsurtechShoppingModuleBottomInfoFragment() {
            return this.insurtechShoppingModuleBottomInfoFragment;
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
            if (!(other instanceof BottomInfo)) {
                return false;
            }
            BottomInfo bottomInfo = (BottomInfo) other;
            return Intrinsics.m123810e(this.__typename, bottomInfo.__typename) && Intrinsics.m123810e(this.insurtechShoppingModuleBottomInfoFragment, bottomInfo.insurtechShoppingModuleBottomInfoFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechShoppingModuleBottomInfoFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "BottomInfo(__typename=" + this.__typename + ", insurtechShoppingModuleBottomInfoFragment=" + this.insurtechShoppingModuleBottomInfoFragment + ")";
        }
    }

    /* compiled from: InsuranceQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lpu/a$d;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pu.a$d, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m190500a() {
            return "query Insurance($context: ContextInput!, $sessionId: String, $residencyDetails: ResidencyDetailsInput, $insurtechClientId: InsurtechClientId!, $residencyState: ResidencyState) { shopInsurtechOffers(shopInsurtechOffersRequest: { sessionIdentifier: $sessionId residencyDetails: $residencyDetails insurtechClientId: $insurtechClientId residencyState: $residencyState } , context: $context) { banners { __typename ...insurtechBanner } badge { __typename ...insurtechBadge } heading residencyCard { __typename ...insurtechMessagingCard } residency { __typename ...InsurtechResidencyModuleFragment } socialProofCard { __typename ...insurtechMessagingcard } header { __typename ...insurtechModuleHeading } messageInfo { __typename ...insurtechMessageInfo } dialogs { __typename ...insurtechDialog } testimonial { __typename ...InsurtechTestimonialFragment } contentSections { __typename ...insurtechSection } bottomInfo { __typename ...InsurtechShoppingModuleBottomInfoFragment } egClickstreamAnalytics { __typename ...insurtechClickstreamAnalyticsData } viewId views { __typename ...insurtechViewModule } } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment insurtechUiBanner on UIBanner { actions { __typename ...uiLinkAction } egdsElementId heading fullWidth icon { __typename ...icon } message theme }  fragment insurtechUpdateProductSelectionAction on InsurtechUpdateProductSelectionAction { accessibility analytics { __typename ...clientSideAnalytics } operationType productId responseId }  fragment insurtechClickstreamAnalyticsData on InsurtechClickstreamAnalyticsData { referenceId eventName eventVersion payload }  fragment upfunnelInsurtechSetResidencyAction on InsurtechSetResidencyAction { accessibility analytics { __typename ...clientSideAnalytics } egClickStreamAnalytics { __typename ...insurtechClickstreamAnalyticsData } residencyState value { countryCode regionCode } }  fragment insurtechResourceLinkActionFragment on InsurtechResourceLinkAction { accessibility analytics { __typename ...clientSideAnalytics } link { __typename ...uiLinkAction } }  fragment insurtechUpdateOfferAction on InsurtechUpdateOfferAction { failedMessage addInsurtechOfferConfirmationMessage removeInsurtechOfferConfirmationMessage successMessage egClickStreamAnalytics { __typename ...insurtechClickstreamAnalyticsData } insuranceOfferToken: value }  fragment insurtechSetResidencyAction on InsurtechSetResidencyAction { value { countryCode regionCode } residencyState }  fragment insurtechCheckboxAction on InsurtechCheckboxAction { insuranceOfferToken addInsuranceMessage removeInsuranceMessage }  fragment insurtechGenericAction on InsurtechGenericAction { actionType accessibility analytics { __typename ...clientSideAnalytics } }  fragment insurtechClickstreamAnalytics on InsurtechClickstreamAnalytics { egClickstreamAnalyticsData { __typename ...insurtechClickstreamAnalyticsData } }  fragment insurtechCompletePurchaseAction on InsurtechCompletePurchaseAction { accessibility edgeToken insuranceRecordId parentTripId id: productId analytics { __typename ...clientSideAnalytics } clickAnalytics { __typename ... on InsurtechAnalyticsData { __typename ...insurtechClickstreamAnalytics } } }  fragment insurtechProductSelectAction on InsurtechProductSelectAction { accessibility insuranceRecordId parentTripId id: productId analytics { __typename ...clientSideAnalytics } clickAnalytics { __typename ... on InsurtechAnalyticsData { __typename ...insurtechClickstreamAnalytics } } }  fragment insurtechExperinceDialogTriggerAction on InsurtechDialogTriggerAction { accessibility analytics { __typename ...clientSideAnalytics } dialogId egClickStreamAnalytics { __typename ...insurtechClickstreamAnalyticsData } }  fragment insurtechNavigateNextViewAction on InsurtechNavigateNextViewAction { accessibility analytics { __typename ...clientSideAnalytics } viewId egClickStreamAnalytics { __typename ...insurtechClickstreamAnalyticsData } }  fragment insurtechActionFragment on InsurtechAction { __typename accessibility ...insurtechUpdateProductSelectionAction ...upfunnelInsurtechSetResidencyAction ...insurtechResourceLinkActionFragment ...insurtechUpdateOfferAction ...insurtechSetResidencyAction ...insurtechCheckboxAction ...insurtechGenericAction ...insurtechCompletePurchaseAction ...insurtechProductSelectAction ...insurtechExperinceDialogTriggerAction ...insurtechNavigateNextViewAction }  fragment upfunnelInsurtechLink on InsurtechLink { text linkIcon: icon { __typename ...icon } action { __typename ...insurtechActionFragment } }  fragment insurtechBanner on InsurtechBanner { banner { __typename ...insurtechUiBanner } id displayAnalytics { __typename ...clientSideAnalytics } actions { __typename ...upfunnelInsurtechLink } }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment insurtechStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } }  fragment insurtechBadge on EGDSBadge { __typename ...insurtechStandardBadge }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment insurtechLink on InsurtechLink { text linkIcon: icon { __typename ...icon } action { __typename ...insurtechActionFragment } }  fragment insurtechLinkList on InsurtechLinkList { links { __typename ...insurtechLink } }  fragment insurtechMessagingCard on InsurtechMessagingCard { heading message graphic { __typename ...UIGraphicFragment } actions { __typename ...insurtechLinkList } errorMessage egClickstreamAnalyticsData { __typename ...insurtechClickstreamAnalyticsData } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment insurtechDialogTriggerAction on InsurTechDialogTriggerAction { accessibility analytics { __typename ...clientSideAnalytics } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment insurtechExperienceDialogTrigger on InsurTechExperienceDialogTrigger { accessibility analytics { __typename ...clientSideAnalytics } clientAction { __typename ...insurtechDialogTriggerAction } insurtechDialogAction: dialogAction insurtechDialogId: dialogId disabled primary triggerType icon { __typename ...iconFragment } }  fragment UpfunnelInsurtechSpannableText on InsurtechSpannableText { contents { __typename ...egdsPlainText ...egdsStandardLink ...upfunnelInsurtechLink ...egdsStylizedText ...insurtechExperienceDialogTrigger } }  fragment InsurtechResidencySectionFragment on InsurtechResidencySection { __typename ...UpfunnelInsurtechSpannableText }  fragment insurtechStandardLinkWrapper on InsurtechStandardLinkWrapper { link { __typename ...egdsStandardLink } }  fragment insurtechTextWrapperElement on InsurtechTextWrapperElement { __typename ...UpfunnelInsurtechSpannableText ...insurtechStandardLinkWrapper }  fragment InsurtechResidencyModuleFragment on InsurtechResidencyModule { heading errorMessage residencyDetails { __typename ...InsurtechResidencySectionFragment } graphic { __typename ...UIGraphicFragment } residencyNotAvailable { __typename ...insurtechBanner } content { __typename ...insurtechTextWrapperElement } egClickstreamAnalytics { __typename ...insurtechClickstreamAnalyticsData } toolTip { __typename ...insurtechExperienceDialogTrigger } }  fragment illustration on Illustration { url id description egdsElementId }  fragment InsurtechStandardMessagingCard on EGDSStandardMessagingCard { message heading graphic { __typename ... on Icon { __typename ...icon } ... on Mark { id description token } ... on Illustration { __typename ...illustration } } links { text action { __typename ...uiLinkAction } } background impressionTracking { __typename ...clientSideAnalytics } }  fragment insurtechMessagingcard on InsurtechStandardMessagingCard { card { __typename ... on EGDSStandardMessagingCard { __typename ...InsurtechStandardMessagingCard } } linkAction { __typename ...uiLinkAction } }  fragment FlightsResourceLinkActionFragment on FlightsResourceLinkAction { resource { __typename ...uri } }  fragment FlightsRedirectOrDialogFragment on FlightsRedirectOrDialog { nextPage { __typename ...uri } }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment FlightsSelectionActionFragment on FlightsSelectionAction { value analyticsList { __typename ...uisPrimeClientSideAnalytics } }  fragment InsuranceCriteriaFragment on InsuranceSwitchToggleAction { insuranceCriteria { freePmpCustomerPlacement selectedProductId insuranceContinuationToken insuranceOfferToken } checkedAccessibilityAnnouncement uncheckedAccessibilityAnnouncement jcidWithoutInsurance: jcid }  fragment flightsJourneySearchCriteria on FlightsJourneySearchCriteria { flightsSearchContext { journeysContinuationId tripType originalBookingId previousOriginalBookingId } previousFlightSelections { journeyIndex offerIdentifier } journeyCriteria { departureDate { day month year } destination origin } searchPreferences { advancedFilters airline cabinClass } travelerDetails { ages count travelerType } }  fragment flightsSearchCriteriaChangeAction on FlightsSearchCriteriaChangeAction { accessibility searchCriteria { __typename ...flightsJourneySearchCriteria } }  fragment flightsNavigateToDetailsAction on FlightsNavigateToDetails { __typename accessibility analyticsList { __typename ...uisPrimeClientSideAnalytics } jcid flightsDetailsStepIndicatorJcid: stepIndicatorJcid obid }  fragment flightsBoundNavigationAction on FlightsBoundNavigation { accessibility analyticsList { __typename ...uisPrimeClientSideAnalytics } mipt flightsBoundNavigationJcid: jcid stepIndicatorJcid }  fragment FlightsClickActionFragment on FlightsClickAction { accessibility analyticsList { __typename ...clientSideAnalytics } }  fragment FlightsDialogCloseActionFragment on FlightsDialogCloseAction { accessibility analyticsList { __typename ...clientSideAnalytics } }  fragment FlightNaturalKey on FlightNaturalKey { offerToken productTokens travelers { age type } ancillaryId }  fragment date on Date { day month year }  fragment PropertyNaturalKey on PropertyNaturalKey { checkIn { __typename ...date } checkOut { __typename ...date } id inventoryType noCreditCard ratePlanId ratePlanType roomTypeId rooms { childAges numberOfAdults } petsIncluded shoppingPath }  fragment CarNaturalKey on CarNaturalKey { offerToken }  fragment multiItemSelectProducts on MultiItemSelectProducts { analyticsList { __typename ...clientSideAnalytics } flightsOfferNaturalKeys { flightNaturalKey { __typename ...FlightNaturalKey } packagedProductsNaturalKeys { __typename ...PropertyNaturalKey ...CarNaturalKey } } multiItemPriceToken }  fragment ClientActionFragment on FlightsClientAction { __typename accessibility analyticsList { __typename ...clientSideAnalytics } ...FlightsResourceLinkActionFragment ...FlightsRedirectOrDialogFragment ...FlightsSelectionActionFragment ...InsuranceCriteriaFragment ...flightsSearchCriteriaChangeAction ...flightsNavigateToDetailsAction ...flightsBoundNavigationAction ...FlightsClickActionFragment ...FlightsDialogCloseActionFragment ...multiItemSelectProducts }  fragment FlightsActionButtonFragment on FlightsActionButton { accessibility clientAction { __typename ...ClientActionFragment } disabled flightsButtonIconPosition: iconPosition icon { __typename ...icon } primary flightsButtonStyle: style width analytics { __typename ...clientSideAnalytics } }  fragment FlightsActionLinkFragment on FlightsActionLink { accessibility clientAction { __typename ...ClientActionFragment } disabled primary icon { __typename ...iconFragment } analytics { __typename ...clientSideAnalytics } flightsButtonIconPosition: iconPosition }  fragment FlightsDialogTriggerFragment on FlightsDialogTrigger { dialogAction dialogId dynamicDialogId trigger { __typename ...FlightsActionButtonFragment ...FlightsActionLinkFragment } }  fragment clientSideIncludeUISPrimeAnalytics on ClientSideAnalytics { eventType linkName referrerId urls uisPrimeMessages { messageContent schemaName } }  fragment clickStreamEventFragment on EGClickstreamEvent { actionLocation clickstreamTraceId eventCategory eventName eventType eventVersion }  fragment flightsReturnToPreviousAction on FlightsReturnToPreviousAction { accessibility analyticsList { __typename ...clientSideAnalytics } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } }  fragment flightsResourceLinkAction on FlightsResourceLinkAction { accessibility analyticsList { __typename ...clientSideAnalytics } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } resource { __typename ...uri } target }  fragment flightsResourceRedirectAction on FlightsResourceRedirectAction { accessibility analyticsList { __typename ...clientSideAnalytics } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } resource { __typename ...uri } }  fragment flightsTriggerDialogOrSheetAction on FlightsTriggerDialogOrSheetAction { accessibility dialogId dialogAction egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } }  fragment FlightsExperienceActionButton on FlightsExperienceActionButton { accessibility analytics { __typename ...clientSideIncludeUISPrimeAnalytics } clientAction { __typename accessibility analyticsList { __typename ...clientSideAnalytics } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } ...flightsReturnToPreviousAction ...flightsResourceLinkAction ...flightsResourceRedirectAction ...flightsTriggerDialogOrSheetAction } disabled icon { __typename ...icon } iconPosition id primary style width }  fragment EGDSButtonFragment on EGDSButton { __typename ...FlightsDialogTriggerFragment ...FlightsActionButtonFragment ...FlightsExperienceActionButton }  fragment EGDSActionDialogFragment on EGDSActionDialog { __typename footer { __typename buttons { __typename ...EGDSButtonFragment } } }  fragment egdsDialogToolbar on EGDSDialogToolbar { closeText title }  fragment egdsFullScreenDialog on EGDSFullScreenDialog { closeAnalytics { __typename ...clientSideAnalytics } toolbar { __typename ...egdsDialogToolbar } }  fragment EGDSDialogFragment on EGDSDialog { __typename closeAnalytics { __typename ...clientSideAnalytics } ...EGDSActionDialogFragment ...egdsFullScreenDialog }  fragment insurtechDialogContent on InsurtechDialogContent { __typename ... on InsurtechTextDialog { text } }  fragment insurtechDialogTrigger on InsurtechDialogTrigger { action { __typename ...insurtechLink } dialogId dialog { __typename ...EGDSDialogFragment } dialogContent { __typename ...insurtechDialogContent } }  fragment insurtechPricePresentation on InsurtechPricePresentation { text substring }  fragment insurtechSpannableTextElement on InsurtechSpannableTextElement { __typename ...egdsPlainText ...insurtechDialogTrigger ...insurtechPricePresentation ...insurtechLink }  fragment insurtechSpannableText on InsurtechSpannableText { contents { __typename ...insurtechSpannableTextElement } }  fragment insurtechModuleHeading on InsurtechModuleHeading { graphic { __typename ...UIGraphicFragment } heading subHeading additionalInfo { __typename ...insurtechSpannableText } }  fragment insurtechMessageInfo on InsurtechConstantInfo { name value }  fragment uITertiaryButton on UITertiaryButton { accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment insurtechEGDSDialogFooter on EGDSDialogFooter { buttons { __typename ...uITertiaryButton ...uiPrimaryButton } }  fragment insurtechEgdsActionDialog on EGDSActionDialog { closeAnalytics { __typename ...clientSideAnalytics } footer { __typename ...insurtechEGDSDialogFooter } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment egdsTextWrapper on EGDSText { __typename ...egdsHeading ...egdsGraphicText ...egdsPlainText ...egdsStylizedText ...egdsIconText ...egdsParagraph ...egdsStandardLink ...egdsSpannableText ...egdsInlineLink }  fragment insurtechIconListItem on InsurtechIconListItem { icon { __typename ...icon } label subLabel content { __typename ...egdsTextWrapper } egClickStreamAnalytics { __typename ...insurtechClickstreamAnalyticsData } }  fragment insurtechTextList on InsurtechTextList { items { __typename ...insurtechIconListItem } }  fragment insurtechBenefitSection on InsurtechBenefitSection { __typename dialogTrigger { __typename ...insurtechExperienceDialogTrigger } heading list { __typename ...insurtechTextList } }  fragment InsurtechUIGraphic on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment insurtechAuthor on InsurtechAuthor { graphic { __typename ...InsurtechUIGraphic } text }  fragment insurtechSocialProof on InsurtechSocialProof { description { text accessibility } graphic { __typename ...InsurtechUIGraphic } id }  fragment insurtechTestimonialBasicSection on InsurtechTestimonialBasicSection { author { __typename ...insurtechAuthor } content { text accessibility } header { text accessibility graphic { __typename ...InsurtechUIGraphic } trailingGraphics { __typename ... on Icon { __typename ...iconFragment } } } socialProof { __typename ...insurtechSocialProof } type id }  fragment InsurtechTestimonialSectionFragment on InsurtechTestimonialSectionTemplate { __typename ...insurtechTestimonialBasicSection }  fragment egdsRadioButton on EGDSRadioButton { description disabled label labelSuffix value }  fragment egdsRadioGroup on EGDSRadioGroup { errorMessage groupName options { __typename ...egdsRadioButton } selected }  fragment insurtechHeadingTemplate on InsurtechViewHeading { header { __typename ...egdsHeading } subHeading id }  fragment insurtechPriceRadioButton on InsurtechPriceRadioButton { item { __typename ...egdsRadioButton } price { __typename ...insurtechPricePresentation } heading { __typename ...insurtechHeadingTemplate } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment egdsLoyaltyBadge on EGDSLoyaltyBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } }  fragment egdsBadge on EGDSBadge { __typename ...egdsStandardBadge ...egdsLoyaltyBadge }  fragment egdsButtonFragment on EGDSButton { accessibility disabled primary icon { __typename ...iconFragment } }  fragment uiPrimaryButtonFragment on UIPrimaryButton { __typename egdsElementId ... on EGDSButton { __typename ...egdsButtonFragment } }  fragment insurtechPrimaryButtonFragment on InsurtechPrimaryButton { buttonAction: action { __typename ...insurtechActionFragment } button { __typename ...uiPrimaryButtonFragment } }  fragment uiSecondaryButtonFragment on UISecondaryButton { __typename egdsElementId ... on EGDSButton { __typename ...egdsButtonFragment } }  fragment insurtechSecondaryButtonFragment on InsurtechSecondaryButton { buttonAction: action { __typename ...insurtechActionFragment } button { __typename ...uiSecondaryButtonFragment } }  fragment uiTertiaryButtonFragment on UITertiaryButton { __typename egdsElementId ... on EGDSButton { __typename ...egdsButtonFragment } }  fragment insurtechTertiaryButtonFragment on InsurtechTertiaryButton { buttonAction: action { __typename ...insurtechActionFragment } button { __typename ...uiTertiaryButtonFragment } }  fragment insurtechButtonFragment on InsurtechButton { __typename ...insurtechPrimaryButtonFragment ...insurtechSecondaryButtonFragment ...insurtechTertiaryButtonFragment }  fragment insurancePricePresentation on InsurtechPricePresentation { substring text totalPriceLabel }  fragment insurtechSelectionButtonSection on InsurtechSelectionButtonSection { __typename action { __typename ...insurtechButtonFragment } price { __typename ...insurancePricePresentation } }  fragment insurtechTextWrapper on InsurtechTextWrapper { __typename text { __typename ...insurtechTextWrapperElement } }  fragment insurtechGraphicStylizedText on InsurtechGraphicStylizedText { grapic { __typename ...InsurtechUIGraphic } stylizedText { __typename ...egdsStylizedText } }  fragment insurtechSelectionSection on InsurtechSelectionSection { clickableElement { __typename ...upfunnelInsurtechLink ...insurtechButtonFragment } price { __typename ...insurancePricePresentation } selectedText { __typename ...insurtechGraphicStylizedText } }  fragment checkoutInsurtechShoppingModuleSection on InsurtechShoppingModuleSection { __typename ...insurtechBenefitSection ...insurtechSelectionButtonSection ...insurtechTextWrapper ...insurtechSelectionSection }  fragment insurtechShoppingRadioButtonSection on InsurtechShoppingRadioButtonSection { content { __typename ...checkoutInsurtechShoppingModuleSection } price { __typename ...insurancePricePresentation } }  fragment egdsExpandoPeekFragment on EGDSExpandoPeek { expandedLabel collapsedLabel expanded collapseAnalytics { __typename ...clientSideAnalytics } expandAnalytics { __typename ...clientSideAnalytics } expandedAccessibilityText collapsedAccessibilityText items lines }  fragment InsurtechTestimonialFragment on InsurtechTestimonial { expando { __typename ...egdsExpandoPeekFragment } header { __typename ... on TestimonialHeadingElements { __typename ...egdsIconText } } message }  fragment insurtechShoppingRadioButton on InsurtechShoppingRadioButton { action { __typename ...insurtechActionFragment } badge { __typename ...egdsBadge } body { __typename ...insurtechShoppingRadioButtonSection } item { __typename ...egdsRadioButton } label { __typename ...egdsStylizedText } price { __typename ...insurancePricePresentation } testimonial { __typename ...InsurtechTestimonialFragment } }  fragment insurtechRadioButton on InsurtechRadioButton { __typename ...insurtechPriceRadioButton ...insurtechShoppingRadioButton }  fragment insurtechRadioGroup on InsurtechRadioGroup { radioGroup { __typename ...egdsRadioGroup } options { __typename ...insurtechRadioButton } }  fragment offerIdentity on OfferIdentity { type value }  fragment insurtechRadioGroupWrapper on InsurtechRadioGroupWrapper { label required insurtechRadioGroup { __typename ...insurtechRadioGroup } action { __typename ...insurtechActionFragment } selectedOffer { __typename ...offerIdentity } coveredOfferTokens { __typename ...offerIdentity } targetOfferIdentity { __typename ...offerIdentity } }  fragment insurtechNotice on InsurtechNotice { iconNotice: icon { __typename ...icon } content { __typename ...insurtechSpannableText } }  fragment egdsNestedLevelOneStandardListItem on EGDSNestedLevelOneStandardListItem { text style }  fragment egdsNestedLevelOneIconListItem on EGDSNestedLevelOneIconListItem { text style icon { __typename ...icon } }  fragment egdsNestedLevelOneList on EGDSNestedLevelOneList { size type items { __typename ...egdsNestedLevelOneStandardListItem ...egdsNestedLevelOneIconListItem } }  fragment egdsTextStandardListItem on EGDSTextStandardListItem { text subText style nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment homeTextLinkListItem on HomeTextLinkListItem { text subText action { __typename ...uiLinkAction } }  fragment egdsTextIconListItem on EGDSTextIconListItem { text style icon { __typename ...icon } nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment egdsTextIconLinkListItem on EGDSTextIconLinkListItem { action { accessibility analytics { __typename ...clientSideAnalytics } resource { __typename ...uri } target } icon { __typename ...icon } text }  fragment egdsUnorderedList on EGDSUnorderedList { size listItems { __typename ...egdsTextStandardListItem ...homeTextLinkListItem ...egdsTextIconListItem ...egdsTextIconLinkListItem } __typename }  fragment egdsBulletedList on EGDSBulletedList { egdsElementId size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment egdsTextIconsList on EGDSTextIconList { listItems { __typename ...egdsTextIconListItem } size __typename }  fragment egdsTextList on EGDSTextList { __typename ...egdsUnorderedList ...egdsBulletedList ...egdsTextIconsList }  fragment insurtechElement on InsurtechElement { __typename ...insurtechRadioGroupWrapper ...insurtechSpannableText ...insurtechNotice ...insurtechLink ...egdsStandardLink ...egdsTextList ...egdsPlainText ...insurtechLinkList ...insurtechTextList ...insurtechExperienceDialogTrigger }  fragment insurtechBenefitDialogContent on InsurtechBenefitDialogContent { benefitSection { __typename ...insurtechBenefitSection } disclaimer link { __typename ...egdsStandardLink } testimonial { __typename ...InsurtechTestimonialSectionFragment } elements { __typename ...insurtechElement } }  fragment insurtechHeadingTextDialog on InsurtechHeadingTextDialog { __typename heading content }  fragment dialogIllustration on Illustration { __typename url }  fragment insurtechLearnMoreDialogContent on InsurtechLearnMoreDialogContent { __typename dialogContent: content { __typename ...egdsBulletedList ...egdsParagraph } graphic { __typename ...dialogIllustration } heading }  fragment insurtechTextDialog on InsurtechTextDialog { __typename text }  fragment egdsText on EGDSText { text }  fragment additionalInformationPopoverTextSection on AdditionalInformationPopoverTextSection { text { __typename ...egdsText } }  fragment egdsPriceUnorderedList on EGDSUnorderedList { size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment egdsOrderedList on EGDSOrderedList { size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment additionalInformationPopoverListSection on AdditionalInformationPopoverListSection { content { __typename items { text } ...egdsPriceUnorderedList ...egdsOrderedList } }  fragment additionalInformationPopoverGridSection on AdditionalInformationPopoverGridSection { subSections { header { name { primaryMessage { __typename ... on PriceLineHeading { primary } ... on PriceLineText { primary theme weight } } } } items { name { primaryMessage { __typename ... on PriceLineHeading { primary } ... on PriceLineText { primary theme weight } } secondaryMessages { __typename ... on PriceLineHeading { primary } ... on PriceLineText { primary theme weight } } } enrichedValue { primaryMessage { __typename ... on PriceLineHeading { primary } ... on PriceLineText { primary theme weight } } secondaryMessages { __typename ... on PriceLineHeading { primary } ... on PriceLineText { primary theme weight } } } } } }  fragment additionalInformationPopoverSection on AdditionalInformationPopoverSection { __typename ...additionalInformationPopoverTextSection ...additionalInformationPopoverListSection ...additionalInformationPopoverGridSection }  fragment additionalInformationPopover on AdditionalInformationPopover { primary closeLabel icon { __typename ...icon } analytics { __typename ...clientSideAnalytics } secondaries enrichedSecondaries { __typename ...additionalInformationPopoverSection } }  fragment priceLineHeading on PriceLineHeading { primary additionalInfo { __typename ...additionalInformationPopover } icon { __typename ...icon } size }  fragment pricePresentationAdditionalInformationPopover on PricePresentationAdditionalInformationPopover { primary closeLabel icon { __typename ...icon } analytics { __typename ...clientSideAnalytics } enrichedSecondaries { __typename ...additionalInformationPopoverSection } }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment egdsStackedDialogFooter on EGDSStackedDialogFooter { buttons { __typename ...egdsButton } }  fragment egdsDialogFooter on EGDSDialogFooter { __typename ...egdsStackedDialogFooter }  fragment pricePresentationAdditionalInformationDialog on PricePresentationAdditionalInformationDialog { closeAnalytics { __typename ...clientSideAnalytics } enrichedSecondaries { __typename ...additionalInformationPopoverSection } footer { __typename ...egdsDialogFooter } icon { __typename ...icon } openAnalytics { __typename ...clientSideAnalytics } }  fragment priceLineText on PriceLineText { primary theme weight additionalInfo { __typename ...additionalInformationPopover } additionalInformation { __typename ...pricePresentationAdditionalInformationPopover ...pricePresentationAdditionalInformationDialog } graphic { __typename ...UIGraphicFragment } icon { __typename ...icon } }  fragment APIIcon on Icon { __typename description id iconSize: size theme title token withBackground }  fragment priceLineBadge on PriceLineBadge { badge { __typename accessibility egdsElementId size text theme graphic { __typename ...APIIcon ...mark } } }  fragment inlinePriceLineText on InlinePriceLineText { inlineItems { __typename ...priceLineText } }  fragment pricePresentationLineItemMessage on PricePresentationLineItemMessage { __typename ...priceLineHeading ...priceLineText ...priceLineBadge ...inlinePriceLineText }  fragment pricePresentationLineItemEntry on PricePresentationLineItemEntry { primaryMessage { __typename ...pricePresentationLineItemMessage } secondaryMessages { __typename ...pricePresentationLineItemMessage } }  fragment pricePresentationLineItem on PricePresentationLineItem { name { __typename ...pricePresentationLineItemEntry } enrichedValue { __typename ...pricePresentationLineItemEntry } }  fragment pricePresentationSubSection on PricePresentationSubSection { header { __typename ...pricePresentationLineItem } items { __typename ...pricePresentationLineItem } }  fragment pricePresentationSection on PricePresentationSection { header { __typename ...pricePresentationLineItem } subSections { __typename ...pricePresentationSubSection } }  fragment pricePresentationFooter on PricePresentationFooter { header messages { __typename ...pricePresentationLineItemMessage } }  fragment pricePresentationTitle on PricePresentationTitle { primary }  fragment pricePresentation on PricePresentation { header { primary } sections { __typename ...pricePresentationSection } footer { __typename ...pricePresentationFooter } title { __typename ...pricePresentationTitle } }  fragment insurtechPricePresentationDialogContent on InsurtechPricePresentationDialogContent { priceDetails { __typename ...pricePresentation } }  fragment insurtechBasicRadioButton on InsurtechBasicRadioButton { item { __typename ...egdsRadioButton } action { __typename ...insurtechActionFragment } }  fragment insurtechResidencyRadioGroup on InsurtechResidencyRadioGroup { options { __typename ...insurtechBasicRadioButton } }  fragment insurtechResidencyDialogContent on InsurtechResidencyDialogContent { disclaimer header residency { __typename ...insurtechResidencyRadioGroup } }  fragment egdsBasicOption on EGDSBasicOption { label selected value changeAnalytics { __typename ...clientSideAnalytics } }  fragment insurtechBasicSelectButton on InsurtechBasicSelectButton { item { __typename ...egdsBasicOption } action { __typename ...insurtechActionFragment } }  fragment insurtechBasicSelectGroup on InsurtechBasicSelectGroup { id optionResidency: options { __typename ...insurtechBasicSelectButton } }  fragment insurtechResidencySelectGroupTemplate on InsurtechResidencySelectGroupTemplate { disclaimer headingTemplate: heading id residency { __typename ...insurtechBasicSelectGroup } }  fragment insurtechBenefitDialogHeading on InsurtechBenefitDialogHeading { graphic { __typename ...InsurtechUIGraphic } header subHeader { __typename ...UpfunnelInsurtechSpannableText } }  fragment insurtechDialogBasicHeading on InsurtechDialogBasicHeading { heading }  fragment insurtechDialogHeading on InsurtechDialogHeading { __typename ...insurtechBenefitDialogHeading ...insurtechDialogBasicHeading }  fragment insurtechActionDialogFooter on InsurtechActionDialogFooter { __typename actions { __typename ... on EGDSStandardLink { action { target resource { value } analytics { __typename ...clientSideAnalytics } accessibility } disabled size text } ... on UIPrimaryButton { analytics { __typename ...clientSideAnalytics } accessibility primary disabled } ...insurtechTertiaryButtonFragment ...insurtechSecondaryButtonFragment ...insurtechPrimaryButtonFragment } }  fragment insurtechSelectionButtonFooter on InsurtechSelectionButtonFooter { selectionSection { __typename ...insurtechSelectionButtonSection } }  fragment insurtechSelectionFooter on InsurtechSelectionFooter { selectionSection { __typename ...insurtechSelectionSection } }  fragment insurtechDialog on InsurtechDialog { __typename dialog { __typename ...egdsFullScreenDialog ...insurtechEgdsActionDialog } dialogContent { __typename ...insurtechBenefitDialogContent ...insurtechHeadingTextDialog ...insurtechLearnMoreDialogContent ...insurtechTextDialog ...insurtechPricePresentationDialogContent ...insurtechResidencyDialogContent ...insurtechResidencySelectGroupTemplate } dialogHeading { __typename ...insurtechDialogHeading } dialogFooter { __typename ...insurtechActionDialogFooter ...insurtechSelectionButtonFooter ...insurtechSelectionFooter } dialogId onDisplayAnalytics { __typename ...clientSideAnalytics } egClickStreamAnalytics { __typename ...insurtechClickstreamAnalyticsData } sheetType }  fragment insurtechSection on InsurtechSection { heading elements { __typename ...insurtechElement } egClickStreamAnalytics { __typename ...insurtechClickstreamAnalyticsData } }  fragment InsurtechStandardLinkListFragment on InsurtechStandardLinkList { links { __typename ...egdsStandardLink } }  fragment InsurtechInfoSectionFragment on InsurtechInfoSection { links { __typename ...InsurtechStandardLinkListFragment } text { __typename ...UpfunnelInsurtechSpannableText } graphic { __typename ...InsurtechUIGraphic } }  fragment InsurtechShoppingModuleBottomInfoFragment on InsurtechShoppingModuleBottomInfo { disclaimers { __typename ...InsurtechInfoSectionFragment } egClickstreamAnalyticsData { __typename ...insurtechClickstreamAnalyticsData } link { __typename ...insurtechStandardLinkWrapper } }  fragment egdsExpando on EGDSExpando { collapsedLabel expanded expandedLabel collapseAnalytics { __typename ...clientSideAnalytics } expandAnalytics { __typename ...clientSideAnalytics } }  fragment insurtechNudgeAcceptanceView on InsurtechNudgeAcceptanceView { action { __typename ...insurtechButtonFragment } benefits { __typename ...insurtechBenefitSection } expando { __typename ...egdsExpando } footer { __typename ...insurtechTextWrapperElement } heading { __typename ...insurtechModuleHeading } id residency { __typename ...InsurtechResidencyModuleFragment } link { __typename ...insurtechStandardLinkWrapper } egClickStreamAnalytics { __typename ...insurtechClickstreamAnalyticsData } clickableElement { __typename ...upfunnelInsurtechLink ...insurtechButtonFragment } }  fragment insurtechNudgeRejectedView on InsurtechNudgeRejectedView { action { __typename ...insurtechSelectionSection } benefitSection { __typename ...insurtechBenefitSection } expando { __typename ...egdsExpando } footer { __typename ...insurtechTextWrapperElement } heading { __typename ...insurtechModuleHeading } id residency { __typename ...InsurtechResidencyModuleFragment } message { __typename ...insurtechMessagingcard } }  fragment insurtechNudgeRejectedCollapsedView on InsurtechNudgeRejectedCollapsedView { action { __typename ...insurtechButtonFragment } footer { __typename ...insurtechTextWrapperElement } heading { __typename ...insurtechModuleHeading } id residency { __typename ...InsurtechResidencyModuleFragment } cardHeading { __typename ...insurtechModuleHeading } }  fragment insurtechViewModule on InsurtechViewModule { __typename ...insurtechNudgeAcceptanceView ...insurtechNudgeRejectedView ...insurtechNudgeRejectedCollapsedView }";
        }

        public Companion() {
        }
    }

    /* compiled from: InsuranceQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpu/a$e;", "", "", "__typename", "Lku/m7;", "insurtechSection", "<init>", "(Ljava/lang/String;Lku/m7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/m7;", "()Lku/m7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pu.a$e, reason: from toString */
    public static final /* data */ class ContentSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechSection insurtechSection;

        public ContentSection(@NotNull String __typename, @NotNull InsurtechSection insurtechSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechSection, "insurtechSection");
            this.__typename = __typename;
            this.insurtechSection = insurtechSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechSection getInsurtechSection() {
            return this.insurtechSection;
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
            if (!(other instanceof ContentSection)) {
                return false;
            }
            ContentSection contentSection = (ContentSection) other;
            return Intrinsics.m123810e(this.__typename, contentSection.__typename) && Intrinsics.m123810e(this.insurtechSection, contentSection.insurtechSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "ContentSection(__typename=" + this.__typename + ", insurtechSection=" + this.insurtechSection + ")";
        }
    }

    /* compiled from: InsuranceQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lpu/a$f;", "Lma/y0$a;", "Lpu/a$m;", "shopInsurtechOffers", "<init>", "(Lpu/a$m;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lpu/a$m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lpu/a$m;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pu.a$f, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShopInsurtechOffers shopInsurtechOffers;

        public Data(@NotNull ShopInsurtechOffers shopInsurtechOffers) {
            Intrinsics.checkNotNullParameter(shopInsurtechOffers, "shopInsurtechOffers");
            this.shopInsurtechOffers = shopInsurtechOffers;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShopInsurtechOffers getShopInsurtechOffers() {
            return this.shopInsurtechOffers;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.shopInsurtechOffers, ((Data) other).shopInsurtechOffers);
        }

        public int hashCode() {
            return this.shopInsurtechOffers.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(shopInsurtechOffers=" + this.shopInsurtechOffers + ")";
        }
    }

    /* compiled from: InsuranceQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpu/a$g;", "", "", "__typename", "Lku/h1;", "insurtechDialog", "<init>", "(Ljava/lang/String;Lku/h1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/h1;", "()Lku/h1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pu.a$g, reason: from toString */
    public static final /* data */ class Dialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechDialog insurtechDialog;

        public Dialog(@NotNull String __typename, @NotNull InsurtechDialog insurtechDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechDialog, "insurtechDialog");
            this.__typename = __typename;
            this.insurtechDialog = insurtechDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechDialog getInsurtechDialog() {
            return this.insurtechDialog;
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
            if (!(other instanceof Dialog)) {
                return false;
            }
            Dialog dialog = (Dialog) other;
            return Intrinsics.m123810e(this.__typename, dialog.__typename) && Intrinsics.m123810e(this.insurtechDialog, dialog.insurtechDialog);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "Dialog(__typename=" + this.__typename + ", insurtechDialog=" + this.insurtechDialog + ")";
        }
    }

    /* compiled from: InsuranceQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpu/a$h;", "", "", "__typename", "Lnu/r;", "insurtechClickstreamAnalyticsData", "<init>", "(Ljava/lang/String;Lnu/r;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lnu/r;", "()Lnu/r;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pu.a$h, reason: from toString */
    public static final /* data */ class EgClickstreamAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechClickstreamAnalyticsData insurtechClickstreamAnalyticsData;

        public EgClickstreamAnalytic(@NotNull String __typename, @NotNull InsurtechClickstreamAnalyticsData insurtechClickstreamAnalyticsData) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechClickstreamAnalyticsData, "insurtechClickstreamAnalyticsData");
            this.__typename = __typename;
            this.insurtechClickstreamAnalyticsData = insurtechClickstreamAnalyticsData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechClickstreamAnalyticsData getInsurtechClickstreamAnalyticsData() {
            return this.insurtechClickstreamAnalyticsData;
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
            if (!(other instanceof EgClickstreamAnalytic)) {
                return false;
            }
            EgClickstreamAnalytic egClickstreamAnalytic = (EgClickstreamAnalytic) other;
            return Intrinsics.m123810e(this.__typename, egClickstreamAnalytic.__typename) && Intrinsics.m123810e(this.insurtechClickstreamAnalyticsData, egClickstreamAnalytic.insurtechClickstreamAnalyticsData);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechClickstreamAnalyticsData.hashCode();
        }

        @NotNull
        public String toString() {
            return "EgClickstreamAnalytic(__typename=" + this.__typename + ", insurtechClickstreamAnalyticsData=" + this.insurtechClickstreamAnalyticsData + ")";
        }
    }

    /* compiled from: InsuranceQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpu/a$i;", "", "", "__typename", "Lku/x3;", "insurtechModuleHeading", "<init>", "(Ljava/lang/String;Lku/x3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/x3;", "()Lku/x3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pu.a$i, reason: from toString */
    public static final /* data */ class Header {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechModuleHeading insurtechModuleHeading;

        public Header(@NotNull String __typename, @NotNull InsurtechModuleHeading insurtechModuleHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechModuleHeading, "insurtechModuleHeading");
            this.__typename = __typename;
            this.insurtechModuleHeading = insurtechModuleHeading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechModuleHeading getInsurtechModuleHeading() {
            return this.insurtechModuleHeading;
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
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return Intrinsics.m123810e(this.__typename, header.__typename) && Intrinsics.m123810e(this.insurtechModuleHeading, header.insurtechModuleHeading);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechModuleHeading.hashCode();
        }

        @NotNull
        public String toString() {
            return "Header(__typename=" + this.__typename + ", insurtechModuleHeading=" + this.insurtechModuleHeading + ")";
        }
    }

    /* compiled from: InsuranceQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpu/a$j;", "", "", "__typename", "Lku/q3;", "insurtechMessageInfo", "<init>", "(Ljava/lang/String;Lku/q3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/q3;", "()Lku/q3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pu.a$j, reason: from toString */
    public static final /* data */ class MessageInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechMessageInfo insurtechMessageInfo;

        public MessageInfo(@NotNull String __typename, @NotNull InsurtechMessageInfo insurtechMessageInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechMessageInfo, "insurtechMessageInfo");
            this.__typename = __typename;
            this.insurtechMessageInfo = insurtechMessageInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechMessageInfo getInsurtechMessageInfo() {
            return this.insurtechMessageInfo;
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
            if (!(other instanceof MessageInfo)) {
                return false;
            }
            MessageInfo messageInfo = (MessageInfo) other;
            return Intrinsics.m123810e(this.__typename, messageInfo.__typename) && Intrinsics.m123810e(this.insurtechMessageInfo, messageInfo.insurtechMessageInfo);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechMessageInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "MessageInfo(__typename=" + this.__typename + ", insurtechMessageInfo=" + this.insurtechMessageInfo + ")";
        }
    }

    /* compiled from: InsuranceQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpu/a$k;", "", "", "__typename", "Lku/o6;", "insurtechResidencyModuleFragment", "<init>", "(Ljava/lang/String;Lku/o6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/o6;", "()Lku/o6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pu.a$k, reason: from toString */
    public static final /* data */ class Residency {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechResidencyModuleFragment insurtechResidencyModuleFragment;

        public Residency(@NotNull String __typename, @NotNull InsurtechResidencyModuleFragment insurtechResidencyModuleFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechResidencyModuleFragment, "insurtechResidencyModuleFragment");
            this.__typename = __typename;
            this.insurtechResidencyModuleFragment = insurtechResidencyModuleFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechResidencyModuleFragment getInsurtechResidencyModuleFragment() {
            return this.insurtechResidencyModuleFragment;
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
            if (!(other instanceof Residency)) {
                return false;
            }
            Residency residency = (Residency) other;
            return Intrinsics.m123810e(this.__typename, residency.__typename) && Intrinsics.m123810e(this.insurtechResidencyModuleFragment, residency.insurtechResidencyModuleFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechResidencyModuleFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Residency(__typename=" + this.__typename + ", insurtechResidencyModuleFragment=" + this.insurtechResidencyModuleFragment + ")";
        }
    }

    /* compiled from: InsuranceQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpu/a$l;", "", "", "__typename", "Lru/e;", "insurtechMessagingCard", "<init>", "(Ljava/lang/String;Lru/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lru/e;", "()Lru/e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pu.a$l, reason: from toString */
    public static final /* data */ class ResidencyCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechMessagingCard insurtechMessagingCard;

        public ResidencyCard(@NotNull String __typename, @NotNull InsurtechMessagingCard insurtechMessagingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechMessagingCard, "insurtechMessagingCard");
            this.__typename = __typename;
            this.insurtechMessagingCard = insurtechMessagingCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechMessagingCard getInsurtechMessagingCard() {
            return this.insurtechMessagingCard;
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
            if (!(other instanceof ResidencyCard)) {
                return false;
            }
            ResidencyCard residencyCard = (ResidencyCard) other;
            return Intrinsics.m123810e(this.__typename, residencyCard.__typename) && Intrinsics.m123810e(this.insurtechMessagingCard, residencyCard.insurtechMessagingCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechMessagingCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "ResidencyCard(__typename=" + this.__typename + ", insurtechMessagingCard=" + this.insurtechMessagingCard + ")";
        }
    }

    /* compiled from: InsuranceQuery.kt */
    @Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b)\b\u0086\b\u0018\u00002\u00020\u0001B»\u0001\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0002\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0002\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0002\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u0002¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b.\u00100\u0012\u0004\b2\u00103\u001a\u0004\b,\u00101R \u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b4\u00105\u0012\u0004\b7\u00103\u001a\u0004\b6\u0010$R\"\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b8\u00109\u0012\u0004\b<\u00103\u001a\u0004\b:\u0010;R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bE\u0010GR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00028\u0006¢\u0006\f\n\u0004\b6\u0010-\u001a\u0004\bH\u0010/R\u001f\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bH\u0010-\u001a\u0004\b=\u0010/R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b?\u0010I\u001a\u0004\bJ\u0010KR\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00028\u0006¢\u0006\f\n\u0004\b:\u0010-\u001a\u0004\b8\u0010/R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\bC\u0010L\u001a\u0004\b4\u0010MR\u001f\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bJ\u0010-\u001a\u0004\bA\u0010/R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bN\u0010PR\u001f\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bQ\u0010-\u001a\u0004\bQ\u0010/¨\u0006R"}, m122960d2 = {"Lpu/a$m;", "", "", "Lpu/a$b;", "banners", "Lpu/a$a;", "badge", "", "heading", "Lpu/a$l;", "residencyCard", "Lpu/a$k;", "residency", "Lpu/a$n;", "socialProofCard", "Lpu/a$i;", "header", "Lpu/a$j;", "messageInfo", "Lpu/a$g;", "dialogs", "Lpu/a$o;", "testimonial", "Lpu/a$e;", "contentSections", "Lpu/a$c;", "bottomInfo", "Lpu/a$h;", "egClickstreamAnalytics", "Lmd0/vw1;", "viewId", "Lpu/a$p;", "views", "<init>", "(Ljava/util/List;Lpu/a$a;Ljava/lang/String;Lpu/a$l;Lpu/a$k;Lpu/a$n;Lpu/a$i;Ljava/util/List;Ljava/util/List;Lpu/a$o;Ljava/util/List;Lpu/a$c;Ljava/util/List;Lmd0/vw1;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "Lpu/a$a;", "()Lpu/a$a;", "getBadge$annotations", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "h", "getHeading$annotations", "d", "Lpu/a$l;", "k", "()Lpu/a$l;", "getResidencyCard$annotations", "e", "Lpu/a$k;", "j", "()Lpu/a$k;", PhoneLaunchActivity.TAG, "Lpu/a$n;", "l", "()Lpu/a$n;", "g", "Lpu/a$i;", "()Lpu/a$i;", "i", "Lpu/a$o;", "m", "()Lpu/a$o;", "Lpu/a$c;", "()Lpu/a$c;", "n", "Lmd0/vw1;", "()Lmd0/vw1;", "o", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pu.a$m, reason: from toString */
    public static final /* data */ class ShopInsurtechOffers {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Banner> banners;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Badge badge;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String heading;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final ResidencyCard residencyCard;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Residency residency;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final SocialProofCard socialProofCard;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final Header header;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<MessageInfo> messageInfo;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final List<Dialog> dialogs;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final Testimonial testimonial;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ContentSection> contentSections;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        public final BottomInfo bottomInfo;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        public final List<EgClickstreamAnalytic> egClickstreamAnalytics;

        /* renamed from: n, reason: from kotlin metadata and from toString */
        public final vw1 viewId;

        /* renamed from: o, reason: from kotlin metadata and from toString */
        public final List<View> views;

        public ShopInsurtechOffers(List<Banner> list, Badge badge, @NotNull String heading, ResidencyCard residencyCard, Residency residency, SocialProofCard socialProofCard, Header header, @NotNull List<MessageInfo> messageInfo, List<Dialog> list2, Testimonial testimonial, @NotNull List<ContentSection> contentSections, BottomInfo bottomInfo, List<EgClickstreamAnalytic> list3, vw1 vw1Var, List<View> list4) {
            Intrinsics.checkNotNullParameter(heading, "heading");
            Intrinsics.checkNotNullParameter(messageInfo, "messageInfo");
            Intrinsics.checkNotNullParameter(contentSections, "contentSections");
            this.banners = list;
            this.badge = badge;
            this.heading = heading;
            this.residencyCard = residencyCard;
            this.residency = residency;
            this.socialProofCard = socialProofCard;
            this.header = header;
            this.messageInfo = messageInfo;
            this.dialogs = list2;
            this.testimonial = testimonial;
            this.contentSections = contentSections;
            this.bottomInfo = bottomInfo;
            this.egClickstreamAnalytics = list3;
            this.viewId = vw1Var;
            this.views = list4;
        }

        /* renamed from: a, reason: from getter */
        public final Badge getBadge() {
            return this.badge;
        }

        /* renamed from: b */
        public final List<Banner> m190517b() {
            return this.banners;
        }

        /* renamed from: c, reason: from getter */
        public final BottomInfo getBottomInfo() {
            return this.bottomInfo;
        }

        @NotNull
        /* renamed from: d */
        public final List<ContentSection> m190519d() {
            return this.contentSections;
        }

        /* renamed from: e */
        public final List<Dialog> m190520e() {
            return this.dialogs;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShopInsurtechOffers)) {
                return false;
            }
            ShopInsurtechOffers shopInsurtechOffers = (ShopInsurtechOffers) other;
            return Intrinsics.m123810e(this.banners, shopInsurtechOffers.banners) && Intrinsics.m123810e(this.badge, shopInsurtechOffers.badge) && Intrinsics.m123810e(this.heading, shopInsurtechOffers.heading) && Intrinsics.m123810e(this.residencyCard, shopInsurtechOffers.residencyCard) && Intrinsics.m123810e(this.residency, shopInsurtechOffers.residency) && Intrinsics.m123810e(this.socialProofCard, shopInsurtechOffers.socialProofCard) && Intrinsics.m123810e(this.header, shopInsurtechOffers.header) && Intrinsics.m123810e(this.messageInfo, shopInsurtechOffers.messageInfo) && Intrinsics.m123810e(this.dialogs, shopInsurtechOffers.dialogs) && Intrinsics.m123810e(this.testimonial, shopInsurtechOffers.testimonial) && Intrinsics.m123810e(this.contentSections, shopInsurtechOffers.contentSections) && Intrinsics.m123810e(this.bottomInfo, shopInsurtechOffers.bottomInfo) && Intrinsics.m123810e(this.egClickstreamAnalytics, shopInsurtechOffers.egClickstreamAnalytics) && this.viewId == shopInsurtechOffers.viewId && Intrinsics.m123810e(this.views, shopInsurtechOffers.views);
        }

        /* renamed from: f */
        public final List<EgClickstreamAnalytic> m190521f() {
            return this.egClickstreamAnalytics;
        }

        /* renamed from: g, reason: from getter */
        public final Header getHeader() {
            return this.header;
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        public int hashCode() {
            List<Banner> list = this.banners;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            Badge badge = this.badge;
            int iHashCode2 = (((iHashCode + (badge == null ? 0 : badge.hashCode())) * 31) + this.heading.hashCode()) * 31;
            ResidencyCard residencyCard = this.residencyCard;
            int iHashCode3 = (iHashCode2 + (residencyCard == null ? 0 : residencyCard.hashCode())) * 31;
            Residency residency = this.residency;
            int iHashCode4 = (iHashCode3 + (residency == null ? 0 : residency.hashCode())) * 31;
            SocialProofCard socialProofCard = this.socialProofCard;
            int iHashCode5 = (iHashCode4 + (socialProofCard == null ? 0 : socialProofCard.hashCode())) * 31;
            Header header = this.header;
            int iHashCode6 = (((iHashCode5 + (header == null ? 0 : header.hashCode())) * 31) + this.messageInfo.hashCode()) * 31;
            List<Dialog> list2 = this.dialogs;
            int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
            Testimonial testimonial = this.testimonial;
            int iHashCode8 = (((iHashCode7 + (testimonial == null ? 0 : testimonial.hashCode())) * 31) + this.contentSections.hashCode()) * 31;
            BottomInfo bottomInfo = this.bottomInfo;
            int iHashCode9 = (iHashCode8 + (bottomInfo == null ? 0 : bottomInfo.hashCode())) * 31;
            List<EgClickstreamAnalytic> list3 = this.egClickstreamAnalytics;
            int iHashCode10 = (iHashCode9 + (list3 == null ? 0 : list3.hashCode())) * 31;
            vw1 vw1Var = this.viewId;
            int iHashCode11 = (iHashCode10 + (vw1Var == null ? 0 : vw1Var.hashCode())) * 31;
            List<View> list4 = this.views;
            return iHashCode11 + (list4 != null ? list4.hashCode() : 0);
        }

        @NotNull
        /* renamed from: i */
        public final List<MessageInfo> m190524i() {
            return this.messageInfo;
        }

        /* renamed from: j, reason: from getter */
        public final Residency getResidency() {
            return this.residency;
        }

        /* renamed from: k, reason: from getter */
        public final ResidencyCard getResidencyCard() {
            return this.residencyCard;
        }

        /* renamed from: l, reason: from getter */
        public final SocialProofCard getSocialProofCard() {
            return this.socialProofCard;
        }

        /* renamed from: m, reason: from getter */
        public final Testimonial getTestimonial() {
            return this.testimonial;
        }

        /* renamed from: n, reason: from getter */
        public final vw1 getViewId() {
            return this.viewId;
        }

        /* renamed from: o */
        public final List<View> m190530o() {
            return this.views;
        }

        @NotNull
        public String toString() {
            return "ShopInsurtechOffers(banners=" + this.banners + ", badge=" + this.badge + ", heading=" + this.heading + ", residencyCard=" + this.residencyCard + ", residency=" + this.residency + ", socialProofCard=" + this.socialProofCard + ", header=" + this.header + ", messageInfo=" + this.messageInfo + ", dialogs=" + this.dialogs + ", testimonial=" + this.testimonial + ", contentSections=" + this.contentSections + ", bottomInfo=" + this.bottomInfo + ", egClickstreamAnalytics=" + this.egClickstreamAnalytics + ", viewId=" + this.viewId + ", views=" + this.views + ")";
        }
    }

    /* compiled from: InsuranceQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpu/a$n;", "", "", "__typename", "Lku/s3;", "insurtechMessagingcard", "<init>", "(Ljava/lang/String;Lku/s3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/s3;", "()Lku/s3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pu.a$n, reason: from toString */
    public static final /* data */ class SocialProofCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechMessagingcard insurtechMessagingcard;

        public SocialProofCard(@NotNull String __typename, @NotNull InsurtechMessagingcard insurtechMessagingcard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechMessagingcard, "insurtechMessagingcard");
            this.__typename = __typename;
            this.insurtechMessagingcard = insurtechMessagingcard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechMessagingcard getInsurtechMessagingcard() {
            return this.insurtechMessagingcard;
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
            if (!(other instanceof SocialProofCard)) {
                return false;
            }
            SocialProofCard socialProofCard = (SocialProofCard) other;
            return Intrinsics.m123810e(this.__typename, socialProofCard.__typename) && Intrinsics.m123810e(this.insurtechMessagingcard, socialProofCard.insurtechMessagingcard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechMessagingcard.hashCode();
        }

        @NotNull
        public String toString() {
            return "SocialProofCard(__typename=" + this.__typename + ", insurtechMessagingcard=" + this.insurtechMessagingcard + ")";
        }
    }

    /* compiled from: InsuranceQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpu/a$o;", "", "", "__typename", "Lku/na;", "insurtechTestimonialFragment", "<init>", "(Ljava/lang/String;Lku/na;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/na;", "()Lku/na;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pu.a$o, reason: from toString */
    public static final /* data */ class Testimonial {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechTestimonialFragment insurtechTestimonialFragment;

        public Testimonial(@NotNull String __typename, @NotNull InsurtechTestimonialFragment insurtechTestimonialFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechTestimonialFragment, "insurtechTestimonialFragment");
            this.__typename = __typename;
            this.insurtechTestimonialFragment = insurtechTestimonialFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechTestimonialFragment getInsurtechTestimonialFragment() {
            return this.insurtechTestimonialFragment;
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
            if (!(other instanceof Testimonial)) {
                return false;
            }
            Testimonial testimonial = (Testimonial) other;
            return Intrinsics.m123810e(this.__typename, testimonial.__typename) && Intrinsics.m123810e(this.insurtechTestimonialFragment, testimonial.insurtechTestimonialFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechTestimonialFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Testimonial(__typename=" + this.__typename + ", insurtechTestimonialFragment=" + this.insurtechTestimonialFragment + ")";
        }
    }

    /* compiled from: InsuranceQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpu/a$p;", "", "", "__typename", "Lnu/p3;", "insurtechViewModule", "<init>", "(Ljava/lang/String;Lnu/p3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lnu/p3;", "()Lnu/p3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pu.a$p, reason: from toString */
    public static final /* data */ class View {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechViewModule insurtechViewModule;

        public View(@NotNull String __typename, @NotNull InsurtechViewModule insurtechViewModule) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechViewModule, "insurtechViewModule");
            this.__typename = __typename;
            this.insurtechViewModule = insurtechViewModule;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechViewModule getInsurtechViewModule() {
            return this.insurtechViewModule;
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
            if (!(other instanceof View)) {
                return false;
            }
            View view = (View) other;
            return Intrinsics.m123810e(this.__typename, view.__typename) && Intrinsics.m123810e(this.insurtechViewModule, view.insurtechViewModule);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechViewModule.hashCode();
        }

        @NotNull
        public String toString() {
            return "View(__typename=" + this.__typename + ", insurtechViewModule=" + this.insurtechViewModule + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InsuranceQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<String> sessionId, @NotNull AbstractC46506w0<ResidencyDetailsInput> residencyDetails, @NotNull xr1 insurtechClientId, @NotNull AbstractC46506w0<? extends m53> residencyState) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(residencyDetails, "residencyDetails");
        Intrinsics.checkNotNullParameter(insurtechClientId, "insurtechClientId");
        Intrinsics.checkNotNullParameter(residencyState, "residencyState");
        this.context = context;
        this.sessionId = sessionId;
        this.residencyDetails = residencyDetails;
        this.insurtechClientId = insurtechClientId;
        this.residencyState = residencyState;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C63085e.f251689a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final xr1 getInsurtechClientId() {
        return this.insurtechClientId;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<ResidencyDetailsInput> m190491c() {
        return this.residencyDetails;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<m53> m190492d() {
        return this.residencyState;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m190500a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m190493e() {
        return this.sessionId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsuranceQuery)) {
            return false;
        }
        InsuranceQuery insuranceQuery = (InsuranceQuery) other;
        return Intrinsics.m123810e(this.context, insuranceQuery.context) && Intrinsics.m123810e(this.sessionId, insuranceQuery.sessionId) && Intrinsics.m123810e(this.residencyDetails, insuranceQuery.residencyDetails) && this.insurtechClientId == insuranceQuery.insurtechClientId && Intrinsics.m123810e(this.residencyState, insuranceQuery.residencyState);
    }

    public int hashCode() {
        return (((((((this.context.hashCode() * 31) + this.sessionId.hashCode()) * 31) + this.residencyDetails.hashCode()) * 31) + this.insurtechClientId.hashCode()) * 31) + this.residencyState.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "232551c6851a51d5b796f4a9d1011cdb5fcc68e41f6ad994a927dc9684a4b1b6";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "Insurance";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C74135a.f299603a.m233762a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C63096p.f251711a.m196355a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "InsuranceQuery(context=" + this.context + ", sessionId=" + this.sessionId + ", residencyDetails=" + this.residencyDetails + ", insurtechClientId=" + this.insurtechClientId + ", residencyState=" + this.residencyState + ")";
    }
}
