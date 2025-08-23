package p699wb;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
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
import md0.OffersInquiryFormInput;
import md0.f40;
import md0.v33;
import md0.xa3;
import org.jetbrains.annotations.NotNull;
import p706wj.C79531l;
import p734xb.C82116k2;
import p734xb.C82176n2;
import p813zj.ShoppingActionTriggerFragment;
import p825zx.ShoppingProductJoinListContainer;
import qa.InterfaceC62145g;

/* compiled from: ContactHostButtonQuery.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0087\b\u0018\u0000 <2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000770-4+<2B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0012J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b#\u0010\u0012J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020\t2\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b-\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u0010\u0012R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b0\u00105\u001a\u0004\b2\u00106R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b+\u00109R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b4\u0010:\u001a\u0004\b7\u0010;¨\u0006="}, m122960d2 = {"Lwb/l;", "Lma/y0;", "Lwb/l$e;", "Lmd0/u40;", "context", "Lmd0/ug2;", "inquiryFormInput", "", "propertyId", "", "headerIncluded", "Lmd0/xa3;", "buttonType", "Lmd0/f40;", "location", "<init>", "(Lmd0/u40;Lmd0/ug2;Ljava/lang/String;ZLmd0/xa3;Lmd0/f40;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lmd0/ug2;", "d", "()Lmd0/ug2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "Z", "()Z", "e", "Lmd0/xa3;", "()Lmd0/xa3;", "Lmd0/f40;", "()Lmd0/f40;", "g", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.l, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class ContactHostButtonQuery implements InterfaceC46510y0<Data> {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: h */
    public static final int f325099h = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final OffersInquiryFormInput inquiryFormInput;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String propertyId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean headerIncluded;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final xa3 buttonType;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final f40 location;

    /* compiled from: ContactHostButtonQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/l$a;", "", "", "__typename", "Lzj/n4;", "shoppingActionTriggerFragment", "<init>", "(Ljava/lang/String;Lzj/n4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/n4;", "()Lzj/n4;", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.l$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingActionTriggerFragment shoppingActionTriggerFragment;

        public Action(@NotNull String __typename, @NotNull ShoppingActionTriggerFragment shoppingActionTriggerFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingActionTriggerFragment, "shoppingActionTriggerFragment");
            this.__typename = __typename;
            this.shoppingActionTriggerFragment = shoppingActionTriggerFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingActionTriggerFragment getShoppingActionTriggerFragment() {
            return this.shoppingActionTriggerFragment;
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
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.shoppingActionTriggerFragment, action.shoppingActionTriggerFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingActionTriggerFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", shoppingActionTriggerFragment=" + this.shoppingActionTriggerFragment + ")";
        }
    }

    /* compiled from: ContactHostButtonQuery.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b\u0018\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010%\u001a\u0004\b\u001c\u0010&¨\u0006'"}, m122960d2 = {"Lwb/l$b;", "", "Lmd0/xa3;", "buttonType", "", "primary", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "disabled", "Lwb/l$f;", IconElement.JSON_PROPERTY_ICON, "", "Lwb/l$a;", "actions", "<init>", "(Lmd0/xa3;Ljava/lang/String;Ljava/lang/String;ZLwb/l$f;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/xa3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/xa3;", "b", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "d", "Z", "()Z", "e", "Lwb/l$f;", "()Lwb/l$f;", "Ljava/util/List;", "()Ljava/util/List;", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.l$b, reason: from toString */
    public static final /* data */ class Button {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final xa3 buttonType;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String primary;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean disabled;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Icon icon;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final List<Action> actions;

        public Button(@NotNull xa3 buttonType, String str, String str2, boolean z14, Icon icon, List<Action> list) {
            Intrinsics.checkNotNullParameter(buttonType, "buttonType");
            this.buttonType = buttonType;
            this.primary = str;
            this.accessibility = str2;
            this.disabled = z14;
            this.icon = icon;
            this.actions = list;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: b */
        public final List<Action> m248753b() {
            return this.actions;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final xa3 getButtonType() {
            return this.buttonType;
        }

        /* renamed from: d, reason: from getter */
        public final boolean getDisabled() {
            return this.disabled;
        }

        /* renamed from: e, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Button)) {
                return false;
            }
            Button button = (Button) other;
            return this.buttonType == button.buttonType && Intrinsics.m123810e(this.primary, button.primary) && Intrinsics.m123810e(this.accessibility, button.accessibility) && this.disabled == button.disabled && Intrinsics.m123810e(this.icon, button.icon) && Intrinsics.m123810e(this.actions, button.actions);
        }

        /* renamed from: f, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        public int hashCode() {
            int iHashCode = this.buttonType.hashCode() * 31;
            String str = this.primary;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.accessibility;
            int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.disabled)) * 31;
            Icon icon = this.icon;
            int iHashCode4 = (iHashCode3 + (icon == null ? 0 : icon.hashCode())) * 31;
            List<Action> list = this.actions;
            return iHashCode4 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Button(buttonType=" + this.buttonType + ", primary=" + this.primary + ", accessibility=" + this.accessibility + ", disabled=" + this.disabled + ", icon=" + this.icon + ", actions=" + this.actions + ")";
        }
    }

    /* compiled from: ContactHostButtonQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/l$c;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.l$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m248758a() {
            return "query contactHostButtonQuery($context: ContextInput!, $inquiryFormInput: OffersInquiryFormInput!, $propertyId: String!, $headerIncluded: Boolean!, $buttonType: ShoppingButtonType!, $location: ContactHostCTALocation!) { contactHostCTA(context: $context, inquiryFormInput: $inquiryFormInput, propertyId: $propertyId, headerIncluded: $headerIncluded, buttonType: $buttonType, location: $location) { header button { buttonType primary accessibility disabled icon { __typename ...icon } actions { __typename ...shoppingActionTriggerFragment } } shoppingJoinListContainer { __typename ...shoppingProductJoinListContainer } __typename } }  fragment icon on Icon { id description size token theme title spotLight }  fragment shoppingActionTriggerFragment on ShoppingActionTrigger { actionId triggerType }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment shoppingNavigateToOverlay on ShoppingNavigateToOverlay { actionId analytics { __typename ...clientSideAnalytics } accessibility overlayId }  fragment clickStreamEventFragment on EGClickstreamEvent { actionLocation clickstreamTraceId eventCategory eventName eventType eventVersion }  fragment shoppingNavigateToURI on ShoppingNavigateToURI { accessibility actionId analytics { __typename ...clientSideAnalytics } resource { __typename value ... on HttpURI { value relativePath } } target event { __typename ...clickStreamEventFragment } }  fragment shoppingScrollsToView on ShoppingScrollsToView { __typename actionId analytics { __typename ...clientSideAnalytics } event { __typename ...clickStreamEventFragment } targetRef }  fragment functionParams on ShoppingBasicFunctionParams { key value }  fragment shoppingInvokeFunction on ShoppingInvokeFunction { accessibility analytics { __typename ...clientSideAnalytics } actionId paramsId name functionType functionParams { __typename ...functionParams } }  fragment shoppingOverlay on ShoppingOverlay { __typename ... on EGDSSheet { closeText closeAccessibility closeAnalytics { __typename ...clientSideAnalytics } sheetType sheetTypes { sheetType viewSize __typename } } }  fragment shoppingOverlayContainer on ShoppingOverlayContainer { __typename contentId overlayId overlay { __typename ...shoppingOverlay } }  fragment shoppingProductJoinListContainer on ShoppingJoinListContainer { actions { __typename ... on ShoppingNavigateToOverlay { __typename ...shoppingNavigateToOverlay } ... on ShoppingNavigateToURI { __typename ...shoppingNavigateToURI } ... on ShoppingScrollsToView { __typename ...shoppingScrollsToView } ... on ShoppingInvokeFunction { __typename ...shoppingInvokeFunction } } overlays { __typename ...shoppingOverlayContainer } }";
        }

        public Companion() {
        }
    }

    /* compiled from: ContactHostButtonQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001c\u0010\f¨\u0006\u001d"}, m122960d2 = {"Lwb/l$d;", "", "", "header", "Lwb/l$b;", "button", "Lwb/l$g;", "shoppingJoinListContainer", "__typename", "<init>", "(Ljava/lang/String;Lwb/l$b;Lwb/l$g;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwb/l$b;", "()Lwb/l$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwb/l$g;", "()Lwb/l$g;", "d", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.l$d, reason: from toString */
    public static final /* data */ class ContactHostCTA {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String header;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Button button;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final ShoppingJoinListContainer shoppingJoinListContainer;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public ContactHostCTA(String str, Button button, ShoppingJoinListContainer shoppingJoinListContainer, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.header = str;
            this.button = button;
            this.shoppingJoinListContainer = shoppingJoinListContainer;
            this.__typename = __typename;
        }

        /* renamed from: a, reason: from getter */
        public final Button getButton() {
            return this.button;
        }

        /* renamed from: b, reason: from getter */
        public final String getHeader() {
            return this.header;
        }

        /* renamed from: c, reason: from getter */
        public final ShoppingJoinListContainer getShoppingJoinListContainer() {
            return this.shoppingJoinListContainer;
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
            if (!(other instanceof ContactHostCTA)) {
                return false;
            }
            ContactHostCTA contactHostCTA = (ContactHostCTA) other;
            return Intrinsics.m123810e(this.header, contactHostCTA.header) && Intrinsics.m123810e(this.button, contactHostCTA.button) && Intrinsics.m123810e(this.shoppingJoinListContainer, contactHostCTA.shoppingJoinListContainer) && Intrinsics.m123810e(this.__typename, contactHostCTA.__typename);
        }

        public int hashCode() {
            String str = this.header;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Button button = this.button;
            int iHashCode2 = (iHashCode + (button == null ? 0 : button.hashCode())) * 31;
            ShoppingJoinListContainer shoppingJoinListContainer = this.shoppingJoinListContainer;
            return ((iHashCode2 + (shoppingJoinListContainer != null ? shoppingJoinListContainer.hashCode() : 0)) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "ContactHostCTA(header=" + this.header + ", button=" + this.button + ", shoppingJoinListContainer=" + this.shoppingJoinListContainer + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: ContactHostButtonQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwb/l$e;", "Lma/y0$a;", "Lwb/l$d;", "contactHostCTA", "<init>", "(Lwb/l$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwb/l$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb/l$d;", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.l$e, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final ContactHostCTA contactHostCTA;

        public Data(ContactHostCTA contactHostCTA) {
            this.contactHostCTA = contactHostCTA;
        }

        /* renamed from: a, reason: from getter */
        public final ContactHostCTA getContactHostCTA() {
            return this.contactHostCTA;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.contactHostCTA, ((Data) other).contactHostCTA);
        }

        public int hashCode() {
            ContactHostCTA contactHostCTA = this.contactHostCTA;
            if (contactHostCTA == null) {
                return 0;
            }
            return contactHostCTA.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(contactHostCTA=" + this.contactHostCTA + ")";
        }
    }

    /* compiled from: ContactHostButtonQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/l$f;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.l$f, reason: from toString */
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

    /* compiled from: ContactHostButtonQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/l$g;", "", "", "__typename", "Lzx/k0;", "shoppingProductJoinListContainer", "<init>", "(Ljava/lang/String;Lzx/k0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzx/k0;", "()Lzx/k0;", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.l$g, reason: from toString */
    public static final /* data */ class ShoppingJoinListContainer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingProductJoinListContainer shoppingProductJoinListContainer;

        public ShoppingJoinListContainer(@NotNull String __typename, @NotNull ShoppingProductJoinListContainer shoppingProductJoinListContainer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingProductJoinListContainer, "shoppingProductJoinListContainer");
            this.__typename = __typename;
            this.shoppingProductJoinListContainer = shoppingProductJoinListContainer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingProductJoinListContainer getShoppingProductJoinListContainer() {
            return this.shoppingProductJoinListContainer;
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
            if (!(other instanceof ShoppingJoinListContainer)) {
                return false;
            }
            ShoppingJoinListContainer shoppingJoinListContainer = (ShoppingJoinListContainer) other;
            return Intrinsics.m123810e(this.__typename, shoppingJoinListContainer.__typename) && Intrinsics.m123810e(this.shoppingProductJoinListContainer, shoppingJoinListContainer.shoppingProductJoinListContainer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingProductJoinListContainer.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppingJoinListContainer(__typename=" + this.__typename + ", shoppingProductJoinListContainer=" + this.shoppingProductJoinListContainer + ")";
        }
    }

    public ContactHostButtonQuery(@NotNull ContextInput context, @NotNull OffersInquiryFormInput inquiryFormInput, @NotNull String propertyId, boolean z14, @NotNull xa3 buttonType, @NotNull f40 location) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inquiryFormInput, "inquiryFormInput");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Intrinsics.checkNotNullParameter(location, "location");
        this.context = context;
        this.inquiryFormInput = inquiryFormInput;
        this.propertyId = propertyId;
        this.headerIncluded = z14;
        this.buttonType = buttonType;
        this.location = location;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final xa3 getButtonType() {
        return this.buttonType;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C82116k2.f339341a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getHeaderIncluded() {
        return this.headerIncluded;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final OffersInquiryFormInput getInquiryFormInput() {
        return this.inquiryFormInput;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m248758a();
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final f40 getLocation() {
        return this.location;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactHostButtonQuery)) {
            return false;
        }
        ContactHostButtonQuery contactHostButtonQuery = (ContactHostButtonQuery) other;
        return Intrinsics.m123810e(this.context, contactHostButtonQuery.context) && Intrinsics.m123810e(this.inquiryFormInput, contactHostButtonQuery.inquiryFormInput) && Intrinsics.m123810e(this.propertyId, contactHostButtonQuery.propertyId) && this.headerIncluded == contactHostButtonQuery.headerIncluded && this.buttonType == contactHostButtonQuery.buttonType && this.location == contactHostButtonQuery.location;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getPropertyId() {
        return this.propertyId;
    }

    public int hashCode() {
        return (((((((((this.context.hashCode() * 31) + this.inquiryFormInput.hashCode()) * 31) + this.propertyId.hashCode()) * 31) + Boolean.hashCode(this.headerIncluded)) * 31) + this.buttonType.hashCode()) * 31) + this.location.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "fba6f84b7639c922ac3f1c3d36f8407da52f0107f9ddc1233944598333db5fd6";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "contactHostButtonQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C79531l.f328058a.m250707a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C82176n2.f339507a.m259904a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "ContactHostButtonQuery(context=" + this.context + ", inquiryFormInput=" + this.inquiryFormInput + ", propertyId=" + this.propertyId + ", headerIncluded=" + this.headerIncluded + ", buttonType=" + this.buttonType + ", location=" + this.location + ")";
    }
}
