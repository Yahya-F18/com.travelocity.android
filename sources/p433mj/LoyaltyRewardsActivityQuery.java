package p433mj;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import ge.EgdsBasicSelect;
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
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p448nj.C55225b;
import p448nj.C55228e;
import p479oj.LoyaltyNoRecentActivity;
import p479oj.LoyaltyRewardsActivityItems;
import p541qj.C62463a;
import qa.InterfaceC62145g;

/* compiled from: LoyaltyRewardsActivityQuery.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005-.*/'BE\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u000eJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00058\u0006¢\u0006\f\n\u0004\b-\u0010+\u001a\u0004\b-\u0010,R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00058\u0006¢\u0006\f\n\u0004\b.\u0010+\u001a\u0004\b.\u0010,¨\u00060"}, m122960d2 = {"Lmj/a;", "Lma/y0;", "Lmj/a$c;", "Lmd0/u40;", "context", "Lma/w0;", "", "rewardFilterSelection", "", "useHardCodedTestAccount", "useMockData", "<init>", "(Lmd0/u40;Lma/w0;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mj.a, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class LoyaltyRewardsActivityQuery implements InterfaceC46510y0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f209433f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> rewardFilterSelection;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> useHardCodedTestAccount;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> useMockData;

    /* compiled from: LoyaltyRewardsActivityQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lmj/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mj.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m164493a() {
            return "query LoyaltyRewardsActivity($context: ContextInput!, $rewardFilterSelection: String, $useHardCodedTestAccount: Boolean, $useMockData: Boolean) { loyaltyRewardsActivity(context: $context, rewardFilterSelection: $rewardFilterSelection, useHardCodedTestAccount: $useHardCodedTestAccount, useMockData: $useMockData) { title content { __typename ...loyaltyNoRecentActivity ...loyaltyRewardsActivityItems } rewardBrandFilter { __typename ...egdsBasicSelect } } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment loyaltyNoRecentActivity on LoyaltyNoRecentActivity { description header graphic { __typename ... on Illustration { description id url } ... on Icon { __typename ...iconFragment } ... on Mark { description id token } } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment loyaltyBookingSectionDetailsList on LoyaltyBookingSectionDetailsList { __typename ... on EGDSPlainText { __typename ...egdsPlainText } ... on EGDSStandardLink { __typename ...egdsStandardLink } ... on EGDSStylizedText { __typename ...egdsStylizedText } }  fragment loyaltyBookingExpandoContent on LoyaltyBookingExpandoContent { header sections { header content { __typename ...loyaltyBookingSectionDetailsList } } }  fragment clickstreamAnalyticsData on ClickstreamAnalyticsData { eventName eventVersion payload }  fragment LoyaltyRewardsActivityExpandoPeekFragment on EGDSExpandoPeek { __typename expandedLabel collapsedLabel expanded expandedAccessibilityText collapsedAccessibilityText }  fragment loyaltyRewardsActivityItems on LoyaltyRewardsActivityItems { records { content { __typename ...loyaltyBookingExpandoContent } expando { collapseAnalytics { __typename ...clickstreamAnalyticsData } expandAnalytics { __typename ...clickstreamAnalyticsData } expandoCard { collapsedLabel expanded expandedLabel subtitle triggerPosition } icon { __typename ...iconFragment } overview { rewardsProgramGraphic { __typename ... on Icon { __typename ...iconFragment } ... on Illustration { description id url } ... on Mark { description id token } } descriptionGraphic { __typename ... on Icon { __typename ...iconFragment } ... on Illustration { description id url } ... on Mark { description id token } } amountChanged { text theme } description { text theme } } } } showMorePeek { __typename ...LoyaltyRewardsActivityExpandoPeekFragment } initialVisibleItems showMoreAnalytics { __typename eventName eventVersion payload } showLessAnalytics { __typename eventName eventVersion payload } }  fragment egdsBasicOption on EGDSBasicOption { label selected value changeAnalytics { __typename ...clientSideAnalytics } }  fragment egdsBasicSelect on EGDSBasicSelect { egdsElementId disabled errorMessage icon { __typename ...iconFragment } label options { __typename ...egdsBasicOption } readOnly clickAnalytics { __typename ...clientSideAnalytics } }";
        }

        public Companion() {
        }
    }

    /* compiled from: LoyaltyRewardsActivityQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lmj/a$b;", "", "", "__typename", "Loj/h0;", "loyaltyNoRecentActivity", "Loj/v0;", "loyaltyRewardsActivityItems", "<init>", "(Ljava/lang/String;Loj/h0;Loj/v0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Loj/h0;", "()Loj/h0;", "Loj/v0;", "()Loj/v0;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mj.a$b, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final LoyaltyNoRecentActivity loyaltyNoRecentActivity;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final LoyaltyRewardsActivityItems loyaltyRewardsActivityItems;

        public Content(@NotNull String __typename, LoyaltyNoRecentActivity loyaltyNoRecentActivity, LoyaltyRewardsActivityItems loyaltyRewardsActivityItems) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.loyaltyNoRecentActivity = loyaltyNoRecentActivity;
            this.loyaltyRewardsActivityItems = loyaltyRewardsActivityItems;
        }

        /* renamed from: a, reason: from getter */
        public final LoyaltyNoRecentActivity getLoyaltyNoRecentActivity() {
            return this.loyaltyNoRecentActivity;
        }

        /* renamed from: b, reason: from getter */
        public final LoyaltyRewardsActivityItems getLoyaltyRewardsActivityItems() {
            return this.loyaltyRewardsActivityItems;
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
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.loyaltyNoRecentActivity, content.loyaltyNoRecentActivity) && Intrinsics.m123810e(this.loyaltyRewardsActivityItems, content.loyaltyRewardsActivityItems);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            LoyaltyNoRecentActivity loyaltyNoRecentActivity = this.loyaltyNoRecentActivity;
            int iHashCode2 = (iHashCode + (loyaltyNoRecentActivity == null ? 0 : loyaltyNoRecentActivity.hashCode())) * 31;
            LoyaltyRewardsActivityItems loyaltyRewardsActivityItems = this.loyaltyRewardsActivityItems;
            return iHashCode2 + (loyaltyRewardsActivityItems != null ? loyaltyRewardsActivityItems.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", loyaltyNoRecentActivity=" + this.loyaltyNoRecentActivity + ", loyaltyRewardsActivityItems=" + this.loyaltyRewardsActivityItems + ")";
        }
    }

    /* compiled from: LoyaltyRewardsActivityQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lmj/a$c;", "Lma/y0$a;", "Lmj/a$d;", "loyaltyRewardsActivity", "<init>", "(Lmj/a$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmj/a$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmj/a$d;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mj.a$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final LoyaltyRewardsActivity loyaltyRewardsActivity;

        public Data(LoyaltyRewardsActivity loyaltyRewardsActivity) {
            this.loyaltyRewardsActivity = loyaltyRewardsActivity;
        }

        /* renamed from: a, reason: from getter */
        public final LoyaltyRewardsActivity getLoyaltyRewardsActivity() {
            return this.loyaltyRewardsActivity;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.loyaltyRewardsActivity, ((Data) other).loyaltyRewardsActivity);
        }

        public int hashCode() {
            LoyaltyRewardsActivity loyaltyRewardsActivity = this.loyaltyRewardsActivity;
            if (loyaltyRewardsActivity == null) {
                return 0;
            }
            return loyaltyRewardsActivity.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(loyaltyRewardsActivity=" + this.loyaltyRewardsActivity + ")";
        }
    }

    /* compiled from: LoyaltyRewardsActivityQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lmj/a$d;", "", "", "title", "Lmj/a$b;", "content", "Lmj/a$e;", "rewardBrandFilter", "<init>", "(Ljava/lang/String;Lmj/a$b;Lmj/a$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lmj/a$b;", "()Lmj/a$b;", "Lmj/a$e;", "()Lmj/a$e;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mj.a$d, reason: from toString */
    public static final /* data */ class LoyaltyRewardsActivity {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Content content;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final RewardBrandFilter rewardBrandFilter;

        public LoyaltyRewardsActivity(String str, @NotNull Content content, RewardBrandFilter rewardBrandFilter) {
            Intrinsics.checkNotNullParameter(content, "content");
            this.title = str;
            this.content = content;
            this.rewardBrandFilter = rewardBrandFilter;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Content getContent() {
            return this.content;
        }

        /* renamed from: b, reason: from getter */
        public final RewardBrandFilter getRewardBrandFilter() {
            return this.rewardBrandFilter;
        }

        /* renamed from: c, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoyaltyRewardsActivity)) {
                return false;
            }
            LoyaltyRewardsActivity loyaltyRewardsActivity = (LoyaltyRewardsActivity) other;
            return Intrinsics.m123810e(this.title, loyaltyRewardsActivity.title) && Intrinsics.m123810e(this.content, loyaltyRewardsActivity.content) && Intrinsics.m123810e(this.rewardBrandFilter, loyaltyRewardsActivity.rewardBrandFilter);
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.content.hashCode()) * 31;
            RewardBrandFilter rewardBrandFilter = this.rewardBrandFilter;
            return iHashCode + (rewardBrandFilter != null ? rewardBrandFilter.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LoyaltyRewardsActivity(title=" + this.title + ", content=" + this.content + ", rewardBrandFilter=" + this.rewardBrandFilter + ")";
        }
    }

    /* compiled from: LoyaltyRewardsActivityQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmj/a$e;", "", "", "__typename", "Lge/v0;", "egdsBasicSelect", "<init>", "(Ljava/lang/String;Lge/v0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/v0;", "()Lge/v0;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mj.a$e, reason: from toString */
    public static final /* data */ class RewardBrandFilter {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsBasicSelect egdsBasicSelect;

        public RewardBrandFilter(@NotNull String __typename, @NotNull EgdsBasicSelect egdsBasicSelect) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsBasicSelect, "egdsBasicSelect");
            this.__typename = __typename;
            this.egdsBasicSelect = egdsBasicSelect;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsBasicSelect getEgdsBasicSelect() {
            return this.egdsBasicSelect;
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
            if (!(other instanceof RewardBrandFilter)) {
                return false;
            }
            RewardBrandFilter rewardBrandFilter = (RewardBrandFilter) other;
            return Intrinsics.m123810e(this.__typename, rewardBrandFilter.__typename) && Intrinsics.m123810e(this.egdsBasicSelect, rewardBrandFilter.egdsBasicSelect);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsBasicSelect.hashCode();
        }

        @NotNull
        public String toString() {
            return "RewardBrandFilter(__typename=" + this.__typename + ", egdsBasicSelect=" + this.egdsBasicSelect + ")";
        }
    }

    public LoyaltyRewardsActivityQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<String> rewardFilterSelection, @NotNull AbstractC46506w0<Boolean> useHardCodedTestAccount, @NotNull AbstractC46506w0<Boolean> useMockData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rewardFilterSelection, "rewardFilterSelection");
        Intrinsics.checkNotNullParameter(useHardCodedTestAccount, "useHardCodedTestAccount");
        Intrinsics.checkNotNullParameter(useMockData, "useMockData");
        this.context = context;
        this.rewardFilterSelection = rewardFilterSelection;
        this.useHardCodedTestAccount = useHardCodedTestAccount;
        this.useMockData = useMockData;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C55225b.f218563a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m164490b() {
        return this.rewardFilterSelection;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<Boolean> m164491c() {
        return this.useHardCodedTestAccount;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<Boolean> m164492d() {
        return this.useMockData;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m164493a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoyaltyRewardsActivityQuery)) {
            return false;
        }
        LoyaltyRewardsActivityQuery loyaltyRewardsActivityQuery = (LoyaltyRewardsActivityQuery) other;
        return Intrinsics.m123810e(this.context, loyaltyRewardsActivityQuery.context) && Intrinsics.m123810e(this.rewardFilterSelection, loyaltyRewardsActivityQuery.rewardFilterSelection) && Intrinsics.m123810e(this.useHardCodedTestAccount, loyaltyRewardsActivityQuery.useHardCodedTestAccount) && Intrinsics.m123810e(this.useMockData, loyaltyRewardsActivityQuery.useMockData);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.rewardFilterSelection.hashCode()) * 31) + this.useHardCodedTestAccount.hashCode()) * 31) + this.useMockData.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "3c4d6aa5ce23aec715b0c8927a1e333de332e5795f5fb38c84072c3aae7451fd";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "LoyaltyRewardsActivity";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C62463a.f248856a.m194586a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C55228e.f218572a.m171844a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "LoyaltyRewardsActivityQuery(context=" + this.context + ", rewardFilterSelection=" + this.rewardFilterSelection + ", useHardCodedTestAccount=" + this.useHardCodedTestAccount + ", useMockData=" + this.useMockData + ")";
    }
}
