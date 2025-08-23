package bh;

import ch.C8187p;
import ch.C8193v;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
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
import md0.PolicyFetchParamsInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p242fh.C27260c;
import qa.InterfaceC62145g;

/* compiled from: RulesAndRestrictionsQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0007(,-.+/%B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u00060"}, m122960d2 = {"Lbh/c;", "Lma/y0;", "Lbh/c$b;", "Lmd0/u40;", "context", "Lmd0/rr2;", "policyFetchParams", "<init>", "(Lmd0/u40;Lmd0/rr2;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/rr2;", "()Lmd0/rr2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "e", PhoneLaunchActivity.TAG, "d", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bh.c, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class RulesAndRestrictionsQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f34417d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final PolicyFetchParamsInput policyFetchParams;

    /* compiled from: RulesAndRestrictionsQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lbh/c$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bh.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m28415a() {
            return "query RulesAndRestrictionsQuery($context: ContextInput!, $policyFetchParams: PolicyFetchParamsInput!) { rulesAndRestrictions(context: $context, policyFetchParams: $policyFetchParams) { rnrContainer { rnrProductPolicies { policyContentSection { __typename ...policyContentSection } policyHeaderSection { __typename ...policyHeaderSection } } rnrToolbarTitle } } }  fragment egdsNestedLevelOneStandardListItem on EGDSNestedLevelOneStandardListItem { text style }  fragment icon on Icon { id description size token theme title spotLight }  fragment egdsNestedLevelOneIconListItem on EGDSNestedLevelOneIconListItem { text style icon { __typename ...icon } }  fragment egdsNestedLevelOneList on EGDSNestedLevelOneList { size type items { __typename ...egdsNestedLevelOneStandardListItem ...egdsNestedLevelOneIconListItem } }  fragment egdsTextStandardListItem on EGDSTextStandardListItem { text subText style nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment egdsBulletedList on EGDSBulletedList { egdsElementId size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsExpando on EGDSExpando { collapsedLabel expanded expandedLabel collapseAnalytics { __typename ...clientSideAnalytics } expandAnalytics { __typename ...clientSideAnalytics } }  fragment policyHtmlContent on PolicyHTMLContent { __typename htmlContent }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment policyExpandoList on PolicyExpandoList { __typename expandoSections { __typename urn heading { __typename ...egdsExpando } content { __typename ...egdsBulletedList ...policyHtmlContent ...egdsPlainText } } }  fragment policyContentSection on PolicyContentSection { __typename ...egdsBulletedList ...egdsStandardLink ...policyExpandoList }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment policyHeaderSection on PolicyHeaderSection { productLogoUrl productName productSummary { __typename ...egdsPlainText ...egdsInlineLink } }";
        }

        public Companion() {
        }
    }

    /* compiled from: RulesAndRestrictionsQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lbh/c$b;", "Lma/y0$a;", "Lbh/c$g;", "rulesAndRestrictions", "<init>", "(Lbh/c$g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lbh/c$g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lbh/c$g;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bh.c$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final RulesAndRestrictions rulesAndRestrictions;

        public Data(@NotNull RulesAndRestrictions rulesAndRestrictions) {
            Intrinsics.checkNotNullParameter(rulesAndRestrictions, "rulesAndRestrictions");
            this.rulesAndRestrictions = rulesAndRestrictions;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final RulesAndRestrictions getRulesAndRestrictions() {
            return this.rulesAndRestrictions;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.rulesAndRestrictions, ((Data) other).rulesAndRestrictions);
        }

        public int hashCode() {
            return this.rulesAndRestrictions.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(rulesAndRestrictions=" + this.rulesAndRestrictions + ")";
        }
    }

    /* compiled from: RulesAndRestrictionsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lbh/c$c;", "", "", "__typename", "Ldh/f0;", "policyContentSection", "<init>", "(Ljava/lang/String;Ldh/f0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldh/f0;", "()Ldh/f0;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bh.c$c, reason: from toString */
    public static final /* data */ class PolicyContentSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p180dh.PolicyContentSection policyContentSection;

        public PolicyContentSection(@NotNull String __typename, @NotNull p180dh.PolicyContentSection policyContentSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(policyContentSection, "policyContentSection");
            this.__typename = __typename;
            this.policyContentSection = policyContentSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p180dh.PolicyContentSection getPolicyContentSection() {
            return this.policyContentSection;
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
            if (!(other instanceof PolicyContentSection)) {
                return false;
            }
            PolicyContentSection policyContentSection = (PolicyContentSection) other;
            return Intrinsics.m123810e(this.__typename, policyContentSection.__typename) && Intrinsics.m123810e(this.policyContentSection, policyContentSection.policyContentSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.policyContentSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "PolicyContentSection(__typename=" + this.__typename + ", policyContentSection=" + this.policyContentSection + ")";
        }
    }

    /* compiled from: RulesAndRestrictionsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lbh/c$d;", "", "", "__typename", "Ldh/m0;", "policyHeaderSection", "<init>", "(Ljava/lang/String;Ldh/m0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldh/m0;", "()Ldh/m0;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bh.c$d, reason: from toString */
    public static final /* data */ class PolicyHeaderSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p180dh.PolicyHeaderSection policyHeaderSection;

        public PolicyHeaderSection(@NotNull String __typename, @NotNull p180dh.PolicyHeaderSection policyHeaderSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(policyHeaderSection, "policyHeaderSection");
            this.__typename = __typename;
            this.policyHeaderSection = policyHeaderSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p180dh.PolicyHeaderSection getPolicyHeaderSection() {
            return this.policyHeaderSection;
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
            if (!(other instanceof PolicyHeaderSection)) {
                return false;
            }
            PolicyHeaderSection policyHeaderSection = (PolicyHeaderSection) other;
            return Intrinsics.m123810e(this.__typename, policyHeaderSection.__typename) && Intrinsics.m123810e(this.policyHeaderSection, policyHeaderSection.policyHeaderSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.policyHeaderSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "PolicyHeaderSection(__typename=" + this.__typename + ", policyHeaderSection=" + this.policyHeaderSection + ")";
        }
    }

    /* compiled from: RulesAndRestrictionsQuery.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\n¨\u0006\u0017"}, m122960d2 = {"Lbh/c$e;", "", "", "Lbh/c$f;", "rnrProductPolicies", "", "rnrToolbarTitle", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/String;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bh.c$e, reason: from toString */
    public static final /* data */ class RnrContainer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<RnrProductPolicy> rnrProductPolicies;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String rnrToolbarTitle;

        public RnrContainer(@NotNull List<RnrProductPolicy> rnrProductPolicies, @NotNull String rnrToolbarTitle) {
            Intrinsics.checkNotNullParameter(rnrProductPolicies, "rnrProductPolicies");
            Intrinsics.checkNotNullParameter(rnrToolbarTitle, "rnrToolbarTitle");
            this.rnrProductPolicies = rnrProductPolicies;
            this.rnrToolbarTitle = rnrToolbarTitle;
        }

        @NotNull
        /* renamed from: a */
        public final List<RnrProductPolicy> m28421a() {
            return this.rnrProductPolicies;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getRnrToolbarTitle() {
            return this.rnrToolbarTitle;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RnrContainer)) {
                return false;
            }
            RnrContainer rnrContainer = (RnrContainer) other;
            return Intrinsics.m123810e(this.rnrProductPolicies, rnrContainer.rnrProductPolicies) && Intrinsics.m123810e(this.rnrToolbarTitle, rnrContainer.rnrToolbarTitle);
        }

        public int hashCode() {
            return (this.rnrProductPolicies.hashCode() * 31) + this.rnrToolbarTitle.hashCode();
        }

        @NotNull
        public String toString() {
            return "RnrContainer(rnrProductPolicies=" + this.rnrProductPolicies + ", rnrToolbarTitle=" + this.rnrToolbarTitle + ")";
        }
    }

    /* compiled from: RulesAndRestrictionsQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lbh/c$f;", "", "Lbh/c$c;", "policyContentSection", "Lbh/c$d;", "policyHeaderSection", "<init>", "(Lbh/c$c;Lbh/c$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lbh/c$c;", "()Lbh/c$c;", "b", "Lbh/c$d;", "()Lbh/c$d;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bh.c$f, reason: from toString */
    public static final /* data */ class RnrProductPolicy {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final PolicyContentSection policyContentSection;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PolicyHeaderSection policyHeaderSection;

        public RnrProductPolicy(@NotNull PolicyContentSection policyContentSection, @NotNull PolicyHeaderSection policyHeaderSection) {
            Intrinsics.checkNotNullParameter(policyContentSection, "policyContentSection");
            Intrinsics.checkNotNullParameter(policyHeaderSection, "policyHeaderSection");
            this.policyContentSection = policyContentSection;
            this.policyHeaderSection = policyHeaderSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PolicyContentSection getPolicyContentSection() {
            return this.policyContentSection;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final PolicyHeaderSection getPolicyHeaderSection() {
            return this.policyHeaderSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RnrProductPolicy)) {
                return false;
            }
            RnrProductPolicy rnrProductPolicy = (RnrProductPolicy) other;
            return Intrinsics.m123810e(this.policyContentSection, rnrProductPolicy.policyContentSection) && Intrinsics.m123810e(this.policyHeaderSection, rnrProductPolicy.policyHeaderSection);
        }

        public int hashCode() {
            return (this.policyContentSection.hashCode() * 31) + this.policyHeaderSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "RnrProductPolicy(policyContentSection=" + this.policyContentSection + ", policyHeaderSection=" + this.policyHeaderSection + ")";
        }
    }

    /* compiled from: RulesAndRestrictionsQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lbh/c$g;", "", "Lbh/c$e;", "rnrContainer", "<init>", "(Lbh/c$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lbh/c$e;", "()Lbh/c$e;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bh.c$g, reason: from toString */
    public static final /* data */ class RulesAndRestrictions {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final RnrContainer rnrContainer;

        public RulesAndRestrictions(@NotNull RnrContainer rnrContainer) {
            Intrinsics.checkNotNullParameter(rnrContainer, "rnrContainer");
            this.rnrContainer = rnrContainer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final RnrContainer getRnrContainer() {
            return this.rnrContainer;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RulesAndRestrictions) && Intrinsics.m123810e(this.rnrContainer, ((RulesAndRestrictions) other).rnrContainer);
        }

        public int hashCode() {
            return this.rnrContainer.hashCode();
        }

        @NotNull
        public String toString() {
            return "RulesAndRestrictions(rnrContainer=" + this.rnrContainer + ")";
        }
    }

    public RulesAndRestrictionsQuery(@NotNull ContextInput context, @NotNull PolicyFetchParamsInput policyFetchParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(policyFetchParams, "policyFetchParams");
        this.context = context;
        this.policyFetchParams = policyFetchParams;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C8187p.f41999a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final PolicyFetchParamsInput getPolicyFetchParams() {
        return this.policyFetchParams;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m28415a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RulesAndRestrictionsQuery)) {
            return false;
        }
        RulesAndRestrictionsQuery rulesAndRestrictionsQuery = (RulesAndRestrictionsQuery) other;
        return Intrinsics.m123810e(this.context, rulesAndRestrictionsQuery.context) && Intrinsics.m123810e(this.policyFetchParams, rulesAndRestrictionsQuery.policyFetchParams);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.policyFetchParams.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "095d12b3528ce51766d5e3fe32c39158f6a19f510512cfb976abffc541a99ec9";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "RulesAndRestrictionsQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C27260c.f99787a.m80797a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C8193v.f42017a.m33547a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "RulesAndRestrictionsQuery(context=" + this.context + ", policyFetchParams=" + this.policyFetchParams + ")";
    }
}
