package p749xq;

import br.C6903b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.EgdsThemeProvider;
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
import md0.CrossSellUserLocationInput;
import md0.MultiItemSearchContextInput;
import md0.r92;
import md0.v33;
import md0.za0;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import p785yq.C85897j;
import p785yq.C85905r;
import p819zq.CrossSellActionFragment;
import p819zq.CrossSellLinkActionFragment;
import p819zq.CrossSellMessageItemFragment;
import p819zq.PackageUIButtonFragment;
import qa.InterfaceC62145g;

/* compiled from: PackagesStaticCrossSellQuery.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0087\b\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00020\u0001:\r5467289:;*-</B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\"\u0010\u0010J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u00172\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b/\u00101\u001a\u0004\b2\u00103R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00078\u0006¢\u0006\f\n\u0004\b2\u00101\u001a\u0004\b-\u00103¨\u0006="}, m122960d2 = {"Lxq/b;", "Lma/y0;", "Lxq/b$f;", "Lmd0/u40;", "context", "Lmd0/nd2;", "searchContext", "Lma/w0;", "Lmd0/cb0;", "userLocation", "Lmd0/za0;", "crossSellProductType", "<init>", "(Lmd0/u40;Lmd0/nd2;Lma/w0;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/nd2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/nd2;", "Lma/w0;", "d", "()Lma/w0;", "e", PhoneLaunchActivity.TAG, "l", "k", "m", "h", "j", "g", "i", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xq.b, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class PackagesStaticCrossSellQuery implements InterfaceC46510y0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f344647f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final MultiItemSearchContextInput searchContext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<CrossSellUserLocationInput> userLocation;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<za0> crossSellProductType;

    /* compiled from: PackagesStaticCrossSellQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxq/b$a;", "", "", "__typename", "Lzq/x;", "crossSellLinkActionFragment", "<init>", "(Ljava/lang/String;Lzq/x;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzq/x;", "()Lzq/x;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xq.b$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CrossSellLinkActionFragment crossSellLinkActionFragment;

        public Action(@NotNull String __typename, @NotNull CrossSellLinkActionFragment crossSellLinkActionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(crossSellLinkActionFragment, "crossSellLinkActionFragment");
            this.__typename = __typename;
            this.crossSellLinkActionFragment = crossSellLinkActionFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CrossSellLinkActionFragment getCrossSellLinkActionFragment() {
            return this.crossSellLinkActionFragment;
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
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.crossSellLinkActionFragment, action.crossSellLinkActionFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.crossSellLinkActionFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", crossSellLinkActionFragment=" + this.crossSellLinkActionFragment + ")";
        }
    }

    /* compiled from: PackagesStaticCrossSellQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxq/b$b;", "", "", "__typename", "Lzq/j;", "crossSellActionFragment", "<init>", "(Ljava/lang/String;Lzq/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzq/j;", "()Lzq/j;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xq.b$b, reason: from toString */
    public static final /* data */ class ActionBar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CrossSellActionFragment crossSellActionFragment;

        public ActionBar(@NotNull String __typename, @NotNull CrossSellActionFragment crossSellActionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(crossSellActionFragment, "crossSellActionFragment");
            this.__typename = __typename;
            this.crossSellActionFragment = crossSellActionFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CrossSellActionFragment getCrossSellActionFragment() {
            return this.crossSellActionFragment;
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
            if (!(other instanceof ActionBar)) {
                return false;
            }
            ActionBar actionBar = (ActionBar) other;
            return Intrinsics.m123810e(this.__typename, actionBar.__typename) && Intrinsics.m123810e(this.crossSellActionFragment, actionBar.crossSellActionFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.crossSellActionFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActionBar(__typename=" + this.__typename + ", crossSellActionFragment=" + this.crossSellActionFragment + ")";
        }
    }

    /* compiled from: PackagesStaticCrossSellQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lxq/b$c;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xq.b$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m263466a() {
            return "query PackagesStaticCrossSellQuery($context: ContextInput!, $searchContext: MultiItemSearchContextInput!, $userLocation: CrossSellUserLocationInput, $crossSellProductType: CrossSellProductType) { crossSell(context: $context, searchContext: $searchContext) { static { searchResultListing(userLocation: $userLocation, crossSellProductType: $crossSellProductType) { crossSell { theme themeProvider { __typename ...egdsThemeProvider } border header { __typename ...crossSellMessageItemFragment } messageItems { __typename ...crossSellMessageItemFragment ...crossSellLinkActionFragment ...packageUIButtonFragment } graphic { __typename ...UIGraphicFragment } action { __typename ...crossSellLinkActionFragment } actionBar { __typename ...crossSellActionFragment } } impressionAnalytics { __typename ...clientSideAnalytics } } } } }  fragment egdsThemeProviderConfig on EGDSThemeProviderConfig { isGradient isThemeBase themeProviderColor }  fragment egdsThemeProvider on EGDSThemeProvider { isColorThemeContainer darkMode { __typename ...egdsThemeProviderConfig } lightMode { __typename ...egdsThemeProviderConfig } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment packageUIActionDialogFooterButton on EGDSButton { __typename primary ... on PackageUIActionDialogFooterButton { style dialogAction { __typename ... on PackageUIActionDialogFooterButtonCloseAction { analytics { referrerId linkName } } ... on PackageUIActionDialogSearchLinkAction { newTabAccessibilityText analytics { referrerId linkName } resource { __typename ... on HttpURI { relativePath } } target } } } }  fragment egdsActionDialogFooterFragment on EGDSDialogFooter { __typename ... on EGDSStackedDialogFooter { buttons { __typename ...packageUIActionDialogFooterButton } } ... on EGDSInlineDialogFooter { buttons { __typename ...packageUIActionDialogFooterButton } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment crossSellLegalDisclaimerDialogFragment on CrossSellLegalDisclaimerDialog { dialog { closeAnalytics { __typename ...clientSideAnalytics } footer { __typename ...egdsActionDialogFooterFragment } } graphic { __typename ...UIGraphicFragment } content analytics { __typename ...clientSideAnalytics } }  fragment crossSellMessageItemFragment on CrossSellMessageItem { crossSellMessage disclaimerDialog { __typename ...crossSellLegalDisclaimerDialogFragment } }  fragment crossSellLinkActionFragment on CrossSellLinkAction { label resource { value } analytics { __typename ...clientSideAnalytics } accessibility }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment egdsButtonFragment on EGDSButton { accessibility disabled primary icon { __typename ...iconFragment } }  fragment UILinkActionFragment on UILinkAction { analytics { __typename linkName referrerId eventType } resource { __typename value } target accessibility useRelativePath }  fragment packageUIButtonFragment on PackageUIButton { button { __typename ...egdsButtonFragment } action { __typename ...UILinkActionFragment } }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment crossSellButtonActionFragment on CrossSellButtonAction { label resource { value } icon { id } analytics { __typename ...uisPrimeClientSideAnalytics } accessibility }  fragment crossSellActionFragment on CrossSellAction { __typename ...crossSellButtonActionFragment ...crossSellLinkActionFragment }";
        }

        public Companion() {
        }
    }

    /* compiled from: PackagesStaticCrossSellQuery.kt */
    @Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b+\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b.\u00100\u001a\u0004\b)\u00101R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b \u00102\u001a\u0004\b\u001e\u00103R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b$\u0010-\u001a\u0004\b\"\u0010/¨\u00064"}, m122960d2 = {"Lxq/b$d;", "", "Lmd0/r92;", "theme", "Lxq/b$m;", "themeProvider", "", "border", "Lxq/b$h;", "header", "", "Lxq/b$j;", "messageItems", "Lxq/b$g;", "graphic", "Lxq/b$a;", "action", "Lxq/b$b;", "actionBar", "<init>", "(Lmd0/r92;Lxq/b$m;Ljava/lang/Boolean;Lxq/b$h;Ljava/util/List;Lxq/b$g;Lxq/b$a;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/r92;", "g", "()Lmd0/r92;", "b", "Lxq/b$m;", "h", "()Lxq/b$m;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "d", "Lxq/b$h;", "e", "()Lxq/b$h;", "Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", "Lxq/b$g;", "()Lxq/b$g;", "Lxq/b$a;", "()Lxq/b$a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xq.b$d, reason: from toString */
    public static final /* data */ class CrossSell1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final r92 theme;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ThemeProvider themeProvider;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Boolean border;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Header header;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<MessageItem> messageItems;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final Graphic graphic;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final Action action;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final List<ActionBar> actionBar;

        public CrossSell1(r92 r92Var, ThemeProvider themeProvider, Boolean bool, @NotNull Header header, @NotNull List<MessageItem> messageItems, Graphic graphic, @NotNull Action action, List<ActionBar> list) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(messageItems, "messageItems");
            Intrinsics.checkNotNullParameter(action, "action");
            this.theme = r92Var;
            this.themeProvider = themeProvider;
            this.border = bool;
            this.header = header;
            this.messageItems = messageItems;
            this.graphic = graphic;
            this.action = action;
            this.actionBar = list;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Action getAction() {
            return this.action;
        }

        /* renamed from: b */
        public final List<ActionBar> m263468b() {
            return this.actionBar;
        }

        /* renamed from: c, reason: from getter */
        public final Boolean getBorder() {
            return this.border;
        }

        /* renamed from: d, reason: from getter */
        public final Graphic getGraphic() {
            return this.graphic;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final Header getHeader() {
            return this.header;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CrossSell1)) {
                return false;
            }
            CrossSell1 crossSell1 = (CrossSell1) other;
            return this.theme == crossSell1.theme && Intrinsics.m123810e(this.themeProvider, crossSell1.themeProvider) && Intrinsics.m123810e(this.border, crossSell1.border) && Intrinsics.m123810e(this.header, crossSell1.header) && Intrinsics.m123810e(this.messageItems, crossSell1.messageItems) && Intrinsics.m123810e(this.graphic, crossSell1.graphic) && Intrinsics.m123810e(this.action, crossSell1.action) && Intrinsics.m123810e(this.actionBar, crossSell1.actionBar);
        }

        @NotNull
        /* renamed from: f */
        public final List<MessageItem> m263472f() {
            return this.messageItems;
        }

        /* renamed from: g, reason: from getter */
        public final r92 getTheme() {
            return this.theme;
        }

        /* renamed from: h, reason: from getter */
        public final ThemeProvider getThemeProvider() {
            return this.themeProvider;
        }

        public int hashCode() {
            r92 r92Var = this.theme;
            int iHashCode = (r92Var == null ? 0 : r92Var.hashCode()) * 31;
            ThemeProvider themeProvider = this.themeProvider;
            int iHashCode2 = (iHashCode + (themeProvider == null ? 0 : themeProvider.hashCode())) * 31;
            Boolean bool = this.border;
            int iHashCode3 = (((((iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31) + this.header.hashCode()) * 31) + this.messageItems.hashCode()) * 31;
            Graphic graphic = this.graphic;
            int iHashCode4 = (((iHashCode3 + (graphic == null ? 0 : graphic.hashCode())) * 31) + this.action.hashCode()) * 31;
            List<ActionBar> list = this.actionBar;
            return iHashCode4 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CrossSell1(theme=" + this.theme + ", themeProvider=" + this.themeProvider + ", border=" + this.border + ", header=" + this.header + ", messageItems=" + this.messageItems + ", graphic=" + this.graphic + ", action=" + this.action + ", actionBar=" + this.actionBar + ")";
        }
    }

    /* compiled from: PackagesStaticCrossSellQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lxq/b$e;", "", "Lxq/b$l;", "static", "<init>", "(Lxq/b$l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxq/b$l;", "()Lxq/b$l;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xq.b$e, reason: from toString */
    public static final /* data */ class CrossSell {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Static static;

        public CrossSell(@NotNull Static r24) {
            Intrinsics.checkNotNullParameter(r24, "static");
            this.static = r24;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Static getStatic() {
            return this.static;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CrossSell) && Intrinsics.m123810e(this.static, ((CrossSell) other).static);
        }

        public int hashCode() {
            return this.static.hashCode();
        }

        @NotNull
        public String toString() {
            return "CrossSell(static=" + this.static + ")";
        }
    }

    /* compiled from: PackagesStaticCrossSellQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lxq/b$f;", "Lma/y0$a;", "Lxq/b$e;", "crossSell", "<init>", "(Lxq/b$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lxq/b$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lxq/b$e;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xq.b$f, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final CrossSell crossSell;

        public Data(@NotNull CrossSell crossSell) {
            Intrinsics.checkNotNullParameter(crossSell, "crossSell");
            this.crossSell = crossSell;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CrossSell getCrossSell() {
            return this.crossSell;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.crossSell, ((Data) other).crossSell);
        }

        public int hashCode() {
            return this.crossSell.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(crossSell=" + this.crossSell + ")";
        }
    }

    /* compiled from: PackagesStaticCrossSellQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxq/b$g;", "", "", "__typename", "Llq/fi;", "uIGraphicFragment", "<init>", "(Ljava/lang/String;Llq/fi;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/fi;", "()Llq/fi;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xq.b$g, reason: from toString */
    public static final /* data */ class Graphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UIGraphicFragment uIGraphicFragment;

        public Graphic(@NotNull String __typename, @NotNull UIGraphicFragment uIGraphicFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uIGraphicFragment, "uIGraphicFragment");
            this.__typename = __typename;
            this.uIGraphicFragment = uIGraphicFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UIGraphicFragment getUIGraphicFragment() {
            return this.uIGraphicFragment;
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
            if (!(other instanceof Graphic)) {
                return false;
            }
            Graphic graphic = (Graphic) other;
            return Intrinsics.m123810e(this.__typename, graphic.__typename) && Intrinsics.m123810e(this.uIGraphicFragment, graphic.uIGraphicFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uIGraphicFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Graphic(__typename=" + this.__typename + ", uIGraphicFragment=" + this.uIGraphicFragment + ")";
        }
    }

    /* compiled from: PackagesStaticCrossSellQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxq/b$h;", "", "", "__typename", "Lzq/b0;", "crossSellMessageItemFragment", "<init>", "(Ljava/lang/String;Lzq/b0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzq/b0;", "()Lzq/b0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xq.b$h, reason: from toString */
    public static final /* data */ class Header {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final CrossSellMessageItemFragment crossSellMessageItemFragment;

        public Header(@NotNull String __typename, CrossSellMessageItemFragment crossSellMessageItemFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.crossSellMessageItemFragment = crossSellMessageItemFragment;
        }

        /* renamed from: a, reason: from getter */
        public final CrossSellMessageItemFragment getCrossSellMessageItemFragment() {
            return this.crossSellMessageItemFragment;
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
            return Intrinsics.m123810e(this.__typename, header.__typename) && Intrinsics.m123810e(this.crossSellMessageItemFragment, header.crossSellMessageItemFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            CrossSellMessageItemFragment crossSellMessageItemFragment = this.crossSellMessageItemFragment;
            return iHashCode + (crossSellMessageItemFragment == null ? 0 : crossSellMessageItemFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "Header(__typename=" + this.__typename + ", crossSellMessageItemFragment=" + this.crossSellMessageItemFragment + ")";
        }
    }

    /* compiled from: PackagesStaticCrossSellQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxq/b$i;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xq.b$i, reason: from toString */
    public static final /* data */ class ImpressionAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public ImpressionAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof ImpressionAnalytics)) {
                return false;
            }
            ImpressionAnalytics impressionAnalytics = (ImpressionAnalytics) other;
            return Intrinsics.m123810e(this.__typename, impressionAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, impressionAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: PackagesStaticCrossSellQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0015\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u001b\u0010\u001f¨\u0006 "}, m122960d2 = {"Lxq/b$j;", "", "", "__typename", "Lzq/b0;", "crossSellMessageItemFragment", "Lzq/x;", "crossSellLinkActionFragment", "Lzq/z1;", "packageUIButtonFragment", "<init>", "(Ljava/lang/String;Lzq/b0;Lzq/x;Lzq/z1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lzq/b0;", "()Lzq/b0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lzq/x;", "()Lzq/x;", "Lzq/z1;", "()Lzq/z1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xq.b$j, reason: from toString */
    public static final /* data */ class MessageItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final CrossSellMessageItemFragment crossSellMessageItemFragment;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final CrossSellLinkActionFragment crossSellLinkActionFragment;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final PackageUIButtonFragment packageUIButtonFragment;

        public MessageItem(@NotNull String __typename, CrossSellMessageItemFragment crossSellMessageItemFragment, CrossSellLinkActionFragment crossSellLinkActionFragment, PackageUIButtonFragment packageUIButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.crossSellMessageItemFragment = crossSellMessageItemFragment;
            this.crossSellLinkActionFragment = crossSellLinkActionFragment;
            this.packageUIButtonFragment = packageUIButtonFragment;
        }

        /* renamed from: a, reason: from getter */
        public final CrossSellLinkActionFragment getCrossSellLinkActionFragment() {
            return this.crossSellLinkActionFragment;
        }

        /* renamed from: b, reason: from getter */
        public final CrossSellMessageItemFragment getCrossSellMessageItemFragment() {
            return this.crossSellMessageItemFragment;
        }

        /* renamed from: c, reason: from getter */
        public final PackageUIButtonFragment getPackageUIButtonFragment() {
            return this.packageUIButtonFragment;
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
            if (!(other instanceof MessageItem)) {
                return false;
            }
            MessageItem messageItem = (MessageItem) other;
            return Intrinsics.m123810e(this.__typename, messageItem.__typename) && Intrinsics.m123810e(this.crossSellMessageItemFragment, messageItem.crossSellMessageItemFragment) && Intrinsics.m123810e(this.crossSellLinkActionFragment, messageItem.crossSellLinkActionFragment) && Intrinsics.m123810e(this.packageUIButtonFragment, messageItem.packageUIButtonFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            CrossSellMessageItemFragment crossSellMessageItemFragment = this.crossSellMessageItemFragment;
            int iHashCode2 = (iHashCode + (crossSellMessageItemFragment == null ? 0 : crossSellMessageItemFragment.hashCode())) * 31;
            CrossSellLinkActionFragment crossSellLinkActionFragment = this.crossSellLinkActionFragment;
            int iHashCode3 = (iHashCode2 + (crossSellLinkActionFragment == null ? 0 : crossSellLinkActionFragment.hashCode())) * 31;
            PackageUIButtonFragment packageUIButtonFragment = this.packageUIButtonFragment;
            return iHashCode3 + (packageUIButtonFragment != null ? packageUIButtonFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MessageItem(__typename=" + this.__typename + ", crossSellMessageItemFragment=" + this.crossSellMessageItemFragment + ", crossSellLinkActionFragment=" + this.crossSellLinkActionFragment + ", packageUIButtonFragment=" + this.packageUIButtonFragment + ")";
        }
    }

    /* compiled from: PackagesStaticCrossSellQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lxq/b$k;", "", "Lxq/b$d;", "crossSell", "Lxq/b$i;", "impressionAnalytics", "<init>", "(Lxq/b$d;Lxq/b$i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxq/b$d;", "()Lxq/b$d;", "b", "Lxq/b$i;", "()Lxq/b$i;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xq.b$k, reason: from toString */
    public static final /* data */ class SearchResultListing {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CrossSell1 crossSell;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ImpressionAnalytics impressionAnalytics;

        public SearchResultListing(@NotNull CrossSell1 crossSell, @NotNull ImpressionAnalytics impressionAnalytics) {
            Intrinsics.checkNotNullParameter(crossSell, "crossSell");
            Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
            this.crossSell = crossSell;
            this.impressionAnalytics = impressionAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CrossSell1 getCrossSell() {
            return this.crossSell;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ImpressionAnalytics getImpressionAnalytics() {
            return this.impressionAnalytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SearchResultListing)) {
                return false;
            }
            SearchResultListing searchResultListing = (SearchResultListing) other;
            return Intrinsics.m123810e(this.crossSell, searchResultListing.crossSell) && Intrinsics.m123810e(this.impressionAnalytics, searchResultListing.impressionAnalytics);
        }

        public int hashCode() {
            return (this.crossSell.hashCode() * 31) + this.impressionAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchResultListing(crossSell=" + this.crossSell + ", impressionAnalytics=" + this.impressionAnalytics + ")";
        }
    }

    /* compiled from: PackagesStaticCrossSellQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lxq/b$l;", "", "Lxq/b$k;", "searchResultListing", "<init>", "(Lxq/b$k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxq/b$k;", "()Lxq/b$k;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xq.b$l, reason: from toString */
    public static final /* data */ class Static {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final SearchResultListing searchResultListing;

        public Static(@NotNull SearchResultListing searchResultListing) {
            Intrinsics.checkNotNullParameter(searchResultListing, "searchResultListing");
            this.searchResultListing = searchResultListing;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SearchResultListing getSearchResultListing() {
            return this.searchResultListing;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Static) && Intrinsics.m123810e(this.searchResultListing, ((Static) other).searchResultListing);
        }

        public int hashCode() {
            return this.searchResultListing.hashCode();
        }

        @NotNull
        public String toString() {
            return "Static(searchResultListing=" + this.searchResultListing + ")";
        }
    }

    /* compiled from: PackagesStaticCrossSellQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxq/b$m;", "", "", "__typename", "Lke/k1;", "egdsThemeProvider", "<init>", "(Ljava/lang/String;Lke/k1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/k1;", "()Lke/k1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xq.b$m, reason: from toString */
    public static final /* data */ class ThemeProvider {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsThemeProvider egdsThemeProvider;

        public ThemeProvider(@NotNull String __typename, @NotNull EgdsThemeProvider egdsThemeProvider) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsThemeProvider, "egdsThemeProvider");
            this.__typename = __typename;
            this.egdsThemeProvider = egdsThemeProvider;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsThemeProvider getEgdsThemeProvider() {
            return this.egdsThemeProvider;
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
            if (!(other instanceof ThemeProvider)) {
                return false;
            }
            ThemeProvider themeProvider = (ThemeProvider) other;
            return Intrinsics.m123810e(this.__typename, themeProvider.__typename) && Intrinsics.m123810e(this.egdsThemeProvider, themeProvider.egdsThemeProvider);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsThemeProvider.hashCode();
        }

        @NotNull
        public String toString() {
            return "ThemeProvider(__typename=" + this.__typename + ", egdsThemeProvider=" + this.egdsThemeProvider + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PackagesStaticCrossSellQuery(@NotNull ContextInput context, @NotNull MultiItemSearchContextInput searchContext, @NotNull AbstractC46506w0<CrossSellUserLocationInput> userLocation, @NotNull AbstractC46506w0<? extends za0> crossSellProductType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(searchContext, "searchContext");
        Intrinsics.checkNotNullParameter(userLocation, "userLocation");
        Intrinsics.checkNotNullParameter(crossSellProductType, "crossSellProductType");
        this.context = context;
        this.searchContext = searchContext;
        this.userLocation = userLocation;
        this.crossSellProductType = crossSellProductType;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C85897j.f354223a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<za0> m263459b() {
        return this.crossSellProductType;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final MultiItemSearchContextInput getSearchContext() {
        return this.searchContext;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<CrossSellUserLocationInput> m263461d() {
        return this.userLocation;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m263466a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackagesStaticCrossSellQuery)) {
            return false;
        }
        PackagesStaticCrossSellQuery packagesStaticCrossSellQuery = (PackagesStaticCrossSellQuery) other;
        return Intrinsics.m123810e(this.context, packagesStaticCrossSellQuery.context) && Intrinsics.m123810e(this.searchContext, packagesStaticCrossSellQuery.searchContext) && Intrinsics.m123810e(this.userLocation, packagesStaticCrossSellQuery.userLocation) && Intrinsics.m123810e(this.crossSellProductType, packagesStaticCrossSellQuery.crossSellProductType);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.searchContext.hashCode()) * 31) + this.userLocation.hashCode()) * 31) + this.crossSellProductType.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "b53058044ae89cd2236979aa4e3ef259d0339a1f7a81db90c84fe5555d748438";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "PackagesStaticCrossSellQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C6903b.f36126a.m29670a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C85905r.f354247a.m269725a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "PackagesStaticCrossSellQuery(context=" + this.context + ", searchContext=" + this.searchContext + ", userLocation=" + this.userLocation + ", crossSellProductType=" + this.crossSellProductType + ")";
    }
}
