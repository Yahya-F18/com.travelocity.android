package cc0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import dc0.C21595d;
import dc0.C21597f;
import ec0.TripsUIPageToolbarResponse;
import gc0.C29325b;
import java.io.IOException;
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
import md0.z04;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: SharedUIAndroid_TripsPageToolbarQuery.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003+.(B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b \u0010\u000eJ\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b.\u0010,\u001a\u0004\b.\u0010-R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b/\u00101¨\u00063"}, m122960d2 = {"Lcc0/b;", "Lma/y0;", "Lcc0/b$b;", "Lmd0/u40;", "context", "Lma/w0;", "", "tripId", "tripItemId", "Lmd0/z04;", "tripsScreen", "<init>", "(Lmd0/u40;Lma/w0;Lma/w0;Lmd0/z04;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lmd0/z04;", "()Lmd0/z04;", "e", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cc0.b, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SharedUIAndroid_TripsPageToolbarQuery implements InterfaceC46510y0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f40229f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> tripId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> tripItemId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final z04 tripsScreen;

    /* compiled from: SharedUIAndroid_TripsPageToolbarQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lcc0/b$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cc0.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m32291a() {
            return "query SharedUIAndroid_TripsPageToolbarQuery($context: ContextInput!, $tripId: String, $tripItemId: String, $tripsScreen: TripsScreen!) { tripsPageHeader(context: $context, tripId: $tripId, tripItemId: $tripItemId, tripsScreen: $tripsScreen) { __typename ...tripsUIPageToolbarResponse } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment icon on Icon { id description size token theme title spotLight }  fragment tripsUIToolbarNavigationButton on TripsUIToolbarNavigationButton { accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } label }  fragment tripsUIToolbar on TripsUIToolbar { primary navigationButton { __typename ...tripsUIToolbarNavigationButton } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment uiGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...iconFragment } }  fragment egClickStreamEvent on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation }  fragment tripsUIEGClickstreamEvent on TripsUIEGClickstreamEvent { actionLocation actionReason eventCategory eventName eventType eventVersion }  fragment tripsUIClickstreamAnalytics on TripsUIClickstreamAnalytics { deprecatedEvent: event { __typename ...egClickStreamEvent } clickstreamEvent { __typename ...tripsUIEGClickstreamEvent } payload }  fragment tripsUIGraphicTrigger on TripsUIGraphicTrigger { analytics { __typename ...clientSideAnalytics } graphic { __typename ...uiGraphicFragment } graphTriggerClickstreamAnalytics: clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment tripsUIButton on TripsUIButton { accessibility disabled icon { __typename ...icon } primary clickAnalytics: analytics { __typename ...uisPrimeClientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUITertiaryButton on TripsUITertiaryButton { __typename ...tripsUIButton }  fragment tripsUIMenuTrigger on TripsUIMenuTrigger { __typename ...tripsUIGraphicTrigger ...tripsUITertiaryButton }  fragment tripsUIMenu on TripsUIMenu { trigger { __typename ...tripsUIMenuTrigger } }  fragment tripsUIMenuItem on TripsUIMenuItem { accessibility title graphic { __typename ...uiGraphicFragment } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment tripsUITopNavMenuItemPrint on TripsUITopNavMenuItemPrint { analytics { __typename ...clientSideAnalytics } item { __typename ...tripsUIMenuItem } action { __typename ...uiLinkAction } }  fragment tripsUISheetToolbar on TripsUISheetToolbar { title closeText closeAccessibility closeAnalytics { __typename ...clientSideAnalytics } closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment egdsMinLengthInputValidation on EGDSMinLengthInputValidation { minLength }  fragment egdsMaxLengthInputValidation on EGDSMaxLengthInputValidation { maxLength }  fragment egdsRegexInputValidationFragment on EGDSRegexInputValidation { pattern }  fragment egdsInputValidation on EGDSInputValidation { __typename errorMessage ...egdsMinLengthInputValidation ...egdsMaxLengthInputValidation ...egdsRegexInputValidationFragment }  fragment egdsTextInputFieldFragment on EGDSTextInputField { autofill egdsElementId errorMessage instructions label leftIcon { __typename ...icon } placeholder readOnly required rightIcon { __typename ...icon } validations { __typename ...egdsInputValidation } value }  fragment egdsTextAreaInputField on EGDSTextAreaInputField { isDisabled: disabled egdsElementId errorMessage instructions label leftIcon { __typename ...icon } minRows maxRows placeholder readOnly required rightIcon { __typename ...icon } value validations { __typename ...egdsInputValidation } }  fragment tripsUIPrimaryButton on TripsUIPrimaryButton { __typename ...tripsUIButton }  fragment openEmailAppAction on TripsUIOpenEmailAppAction { analytics { __typename ...clientSideAnalytics } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment tripsUIToast on TripsUIToast { text actionText action { __typename ...uiLinkAction ...openEmailAppAction } analytics { __typename ...clientSideImpressionEventAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIEditTripPrimer on TripsUIEditTripPrimer { tripId }  fragment tripsUIEditTripFormSheet on TripsUIEditTripFormSheet { toolbar { __typename ...tripsUISheetToolbar } primary secondaries tripNameInput { __typename ...egdsTextInputFieldFragment } tripDescriptionInput { __typename ...egdsTextAreaInputField } submitButton { __typename ...tripsUIPrimaryButton } errorToast { __typename ...tripsUIToast } primer { __typename ...tripsUIEditTripPrimer } }  fragment tripsUITopNavMenuItemEditTrip on TripsUITopNavMenuItemEditTrip { analytics { __typename ...clientSideAnalytics } item { __typename ...tripsUIMenuItem } sheet { __typename ...tripsUIEditTripFormSheet } }  fragment tripsUIDialog on TripsUIDialog { analytics { __typename ...clientSideImpressionEventAnalytics } accessibility closeAnalytics { __typename ...clientSideAnalytics } closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } impressionClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIDeleteTripDialogCloseButton on TripsUIDeleteTripDialogCloseButton { button { __typename ...tripsUITertiaryButton } }  fragment tripsUIDeleteTripPrimer on TripsUIDeleteTripPrimer { tripId }  fragment tripsUIDeleteTripDialogSubmitButton on TripsUIDeleteTripDialogSubmitButton { button { __typename ...tripsUIPrimaryButton } primer { __typename ...tripsUIDeleteTripPrimer } errorToast { __typename ...tripsUIToast } }  fragment tripsUIDeleteTripDialogFooterButton on TripsUIDeleteTripDialogFooterButton { __typename ...tripsUIDeleteTripDialogCloseButton ...tripsUIDeleteTripDialogSubmitButton }  fragment tripsUIDeleteTripDialog on TripsUIDeleteTripDialog { dialog { __typename ...tripsUIDialog } content footerButtons { __typename ...tripsUIDeleteTripDialogFooterButton } }  fragment tripsUITopNavMenuItemDeleteTrip on TripsUITopNavMenuItemDeleteTrip { analytics { __typename ...clientSideAnalytics } item { __typename ...tripsUIMenuItem } dialog { __typename ...tripsUIDeleteTripDialog } }  fragment tripsUITopNavMenuItem on TripsUITopNavMenuItem { __typename ...tripsUITopNavMenuItemPrint ...tripsUITopNavMenuItemEditTrip ...tripsUITopNavMenuItemDeleteTrip }  fragment tripsUITopNavMenu on TripsUITopNavMenu { menu { __typename ...tripsUIMenu } items { __typename ...tripsUITopNavMenuItem } }  fragment tripsUITopNavActionContent on TripsUITopNavActionContent { __typename ...tripsUITopNavMenu }  fragment tripsUITopNavToolbar on TripsUITopNavToolbar { toolbar { __typename ...tripsUIToolbar } actionContent { __typename ...tripsUITopNavActionContent } }  fragment tripsUIPageHeader on TripsUIPageHeader { primary secondaries }  fragment tripsUIPageToolbarResponse on TripsUIPageHeaderResponse { navToolbar { __typename ...tripsUITopNavToolbar } header { __typename ...tripsUIPageHeader } }";
        }

        public Companion() {
        }
    }

    /* compiled from: SharedUIAndroid_TripsPageToolbarQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcc0/b$b;", "Lma/y0$a;", "Lcc0/b$c;", "tripsPageHeader", "<init>", "(Lcc0/b$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lcc0/b$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcc0/b$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cc0.b$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsPageHeader tripsPageHeader;

        public Data(@NotNull TripsPageHeader tripsPageHeader) {
            Intrinsics.checkNotNullParameter(tripsPageHeader, "tripsPageHeader");
            this.tripsPageHeader = tripsPageHeader;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsPageHeader getTripsPageHeader() {
            return this.tripsPageHeader;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.tripsPageHeader, ((Data) other).tripsPageHeader);
        }

        public int hashCode() {
            return this.tripsPageHeader.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(tripsPageHeader=" + this.tripsPageHeader + ")";
        }
    }

    /* compiled from: SharedUIAndroid_TripsPageToolbarQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcc0/b$c;", "", "", "__typename", "Lec0/g1;", "tripsUIPageToolbarResponse", "<init>", "(Ljava/lang/String;Lec0/g1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lec0/g1;", "()Lec0/g1;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cc0.b$c, reason: from toString */
    public static final /* data */ class TripsPageHeader {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIPageToolbarResponse tripsUIPageToolbarResponse;

        public TripsPageHeader(@NotNull String __typename, @NotNull TripsUIPageToolbarResponse tripsUIPageToolbarResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIPageToolbarResponse, "tripsUIPageToolbarResponse");
            this.__typename = __typename;
            this.tripsUIPageToolbarResponse = tripsUIPageToolbarResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIPageToolbarResponse getTripsUIPageToolbarResponse() {
            return this.tripsUIPageToolbarResponse;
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
            if (!(other instanceof TripsPageHeader)) {
                return false;
            }
            TripsPageHeader tripsPageHeader = (TripsPageHeader) other;
            return Intrinsics.m123810e(this.__typename, tripsPageHeader.__typename) && Intrinsics.m123810e(this.tripsUIPageToolbarResponse, tripsPageHeader.tripsUIPageToolbarResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIPageToolbarResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripsPageHeader(__typename=" + this.__typename + ", tripsUIPageToolbarResponse=" + this.tripsUIPageToolbarResponse + ")";
        }
    }

    public SharedUIAndroid_TripsPageToolbarQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<String> tripId, @NotNull AbstractC46506w0<String> tripItemId, @NotNull z04 tripsScreen) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        Intrinsics.checkNotNullParameter(tripsScreen, "tripsScreen");
        this.context = context;
        this.tripId = tripId;
        this.tripItemId = tripItemId;
        this.tripsScreen = tripsScreen;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C21595d.f74668a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m32288b() {
        return this.tripId;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m32289c() {
        return this.tripItemId;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final z04 getTripsScreen() {
        return this.tripsScreen;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m32291a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIAndroid_TripsPageToolbarQuery)) {
            return false;
        }
        SharedUIAndroid_TripsPageToolbarQuery sharedUIAndroid_TripsPageToolbarQuery = (SharedUIAndroid_TripsPageToolbarQuery) other;
        return Intrinsics.m123810e(this.context, sharedUIAndroid_TripsPageToolbarQuery.context) && Intrinsics.m123810e(this.tripId, sharedUIAndroid_TripsPageToolbarQuery.tripId) && Intrinsics.m123810e(this.tripItemId, sharedUIAndroid_TripsPageToolbarQuery.tripItemId) && this.tripsScreen == sharedUIAndroid_TripsPageToolbarQuery.tripsScreen;
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.tripId.hashCode()) * 31) + this.tripItemId.hashCode()) * 31) + this.tripsScreen.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "b274cf75550c6d28b4e676dfe80d906efda78619dacb46f5fccd154ec6e838ec";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SharedUIAndroid_TripsPageToolbarQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C29325b.f109406a.m87223a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C21597f.f74674a.m63491a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SharedUIAndroid_TripsPageToolbarQuery(context=" + this.context + ", tripId=" + this.tripId + ", tripItemId=" + this.tripItemId + ", tripsScreen=" + this.tripsScreen + ")";
    }
}
