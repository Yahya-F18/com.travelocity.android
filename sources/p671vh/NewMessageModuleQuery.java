package p671vh;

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
import md0.GraphQLPairInput;
import md0.UISignalPayloadInput;
import md0.UISignalPayloadSharedInput;
import md0.m82;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p704wh.C79466e;
import p704wh.C79468g;
import p740xh.MessageModuleDetails;
import p811zh.C87336b;
import qa.InterfaceC62145g;

/* compiled from: NewMessageModuleQuery.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0087\b\u0018\u0000 =2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000325/B\u007f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00060\u0005\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00060\u0005\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00060\u0005¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0015J'\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b'\u0010\u0015J\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010-\u001a\u00020\u001c2\b\u0010,\u001a\u0004\u0018\u00010+HÖ\u0003¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b/\u00101R%\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b2\u00104R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b7\u00109\u001a\u0004\b:\u0010\u0015R%\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b;\u00103\u001a\u0004\b<\u00104R%\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b:\u00103\u001a\u0004\b;\u00104R%\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b<\u00103\u001a\u0004\b5\u00104¨\u0006>"}, m122960d2 = {"Lvh/b;", "Lma/y0;", "Lvh/b$b;", "Lmd0/u40;", "context", "Lma/w0;", "", "Lmd0/df1;", "dynamicData", "Lmd0/m82;", "mmLocation", "", "sessionId", "Lmd0/er4;", "uiSignalPayload", "Lmd0/fr4;", "serverSignalsPayload", "messageNames", "<init>", "(Lmd0/u40;Lma/w0;Lmd0/m82;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/m82;", "d", "()Lmd0/m82;", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "e", "g", "h", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vh.b, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class NewMessageModuleQuery implements InterfaceC46510y0<Data> {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i */
    public static final int f317292i = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<GraphQLPairInput>> dynamicData;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final m82 mmLocation;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sessionId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<UISignalPayloadInput>> uiSignalPayload;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<UISignalPayloadSharedInput>> serverSignalsPayload;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<String>> messageNames;

    /* compiled from: NewMessageModuleQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lvh/b$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vh.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m243924a() {
            return "query NewMessageModule($context: ContextInput!, $dynamicData: [GraphQLPairInput!], $mmLocation: MMLocation!, $sessionId: String!, $uiSignalPayload: [UISignalPayloadInput!], $serverSignalsPayload: [UISignalPayloadSharedInput!], $messageNames: [String!]) { messageModule(context: $context, dynamicData: $dynamicData, mmLocation: $mmLocation, sessionId: $sessionId, uiSignalPayload: $uiSignalPayload, serverSignalsPayload: $serverSignalsPayload, messageNames: $messageNames) { __typename ...messageModuleDetails } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment egdsDismissAction on EGDSDismissAction { accessibility analytics { __typename ...clientSideAnalytics } label }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment illustration on Illustration { url id description egdsElementId }  fragment egdsStandardMessagingCard on EGDSStandardMessagingCard { message heading dismiss { __typename ...egdsDismissAction } graphic { __typename ... on Icon { __typename ...icon } ... on Mark { id description token markUrl: url { __typename ...httpURI } } ... on Illustration { __typename ...illustration } } rightIcon { __typename ...icon } links { text disabled size action { target resource { value } } } buttons { __typename ... on UIPrimaryButton { buttonAction: action { __typename ... on UILinkAction { target buttonLinkResource: resource { value } analytics { __typename ...clientSideAnalytics } } } primary accessibility } } background impressionTracking { __typename ...clientSideAnalytics } themes }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment uiBanner on UIBanner { actions { __typename ...uiLinkAction } egdsElementId heading fullWidth icon { __typename ...icon } message theme }  fragment genericURI on GenericURI { value relativePath }  fragment checkoutUILinkAction on UILinkAction { accessibility resource { __typename value ...genericURI } target analytics { __typename ...clientSideAnalytics } }  fragment checkoutUiPrimaryButton on UIPrimaryButton { action { __typename ...checkoutUILinkAction } primary accessibility disabled }  fragment checkoutUiTertiaryButton on UITertiaryButton { action { __typename ...checkoutUILinkAction } accessibility disabled primary }  fragment uiMessageSection on UIMessageSection { heading message buttons { __typename ...checkoutUiPrimaryButton ...checkoutUiTertiaryButton } }  fragment checkoutMessages on CheckoutMessage { component { __typename ...egdsStandardMessagingCard ...uiBanner ...uiMessageSection } componentNative { __typename ...egdsStandardMessagingCard ...uiBanner ...uiMessageSection } eventName name showImmediately }  fragment checkoutSubscriptions on CheckoutSubscription { actionPayloads { name } signalUrn }  fragment newMessageModuleData on MessageModuleData { checkoutMessages { __typename ...checkoutMessages } checkoutSubscriptions { __typename ...checkoutSubscriptions } }  fragment messageModuleDetails on MessageModuleDetails { messageModuleData { __typename ...newMessageModuleData } }";
        }

        public Companion() {
        }
    }

    /* compiled from: NewMessageModuleQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lvh/b$b;", "Lma/y0$a;", "Lvh/b$c;", "messageModule", "<init>", "(Lvh/b$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lvh/b$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lvh/b$c;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vh.b$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final MessageModule messageModule;

        public Data(@NotNull MessageModule messageModule) {
            Intrinsics.checkNotNullParameter(messageModule, "messageModule");
            this.messageModule = messageModule;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MessageModule getMessageModule() {
            return this.messageModule;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.messageModule, ((Data) other).messageModule);
        }

        public int hashCode() {
            return this.messageModule.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(messageModule=" + this.messageModule + ")";
        }
    }

    /* compiled from: NewMessageModuleQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lvh/b$c;", "", "", "__typename", "Lxh/g0;", "messageModuleDetails", "<init>", "(Ljava/lang/String;Lxh/g0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxh/g0;", "()Lxh/g0;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vh.b$c, reason: from toString */
    public static final /* data */ class MessageModule {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final MessageModuleDetails messageModuleDetails;

        public MessageModule(@NotNull String __typename, @NotNull MessageModuleDetails messageModuleDetails) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(messageModuleDetails, "messageModuleDetails");
            this.__typename = __typename;
            this.messageModuleDetails = messageModuleDetails;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MessageModuleDetails getMessageModuleDetails() {
            return this.messageModuleDetails;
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
            if (!(other instanceof MessageModule)) {
                return false;
            }
            MessageModule messageModule = (MessageModule) other;
            return Intrinsics.m123810e(this.__typename, messageModule.__typename) && Intrinsics.m123810e(this.messageModuleDetails, messageModule.messageModuleDetails);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.messageModuleDetails.hashCode();
        }

        @NotNull
        public String toString() {
            return "MessageModule(__typename=" + this.__typename + ", messageModuleDetails=" + this.messageModuleDetails + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NewMessageModuleQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<? extends List<GraphQLPairInput>> dynamicData, @NotNull m82 mmLocation, @NotNull String sessionId, @NotNull AbstractC46506w0<? extends List<UISignalPayloadInput>> uiSignalPayload, @NotNull AbstractC46506w0<? extends List<UISignalPayloadSharedInput>> serverSignalsPayload, @NotNull AbstractC46506w0<? extends List<String>> messageNames) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
        Intrinsics.checkNotNullParameter(mmLocation, "mmLocation");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(uiSignalPayload, "uiSignalPayload");
        Intrinsics.checkNotNullParameter(serverSignalsPayload, "serverSignalsPayload");
        Intrinsics.checkNotNullParameter(messageNames, "messageNames");
        this.context = context;
        this.dynamicData = dynamicData;
        this.mmLocation = mmLocation;
        this.sessionId = sessionId;
        this.uiSignalPayload = uiSignalPayload;
        this.serverSignalsPayload = serverSignalsPayload;
        this.messageNames = messageNames;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C79466e.f327706a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<List<GraphQLPairInput>> m243918b() {
        return this.dynamicData;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<List<String>> m243919c() {
        return this.messageNames;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final m82 getMmLocation() {
        return this.mmLocation;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m243924a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<List<UISignalPayloadSharedInput>> m243921e() {
        return this.serverSignalsPayload;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewMessageModuleQuery)) {
            return false;
        }
        NewMessageModuleQuery newMessageModuleQuery = (NewMessageModuleQuery) other;
        return Intrinsics.m123810e(this.context, newMessageModuleQuery.context) && Intrinsics.m123810e(this.dynamicData, newMessageModuleQuery.dynamicData) && this.mmLocation == newMessageModuleQuery.mmLocation && Intrinsics.m123810e(this.sessionId, newMessageModuleQuery.sessionId) && Intrinsics.m123810e(this.uiSignalPayload, newMessageModuleQuery.uiSignalPayload) && Intrinsics.m123810e(this.serverSignalsPayload, newMessageModuleQuery.serverSignalsPayload) && Intrinsics.m123810e(this.messageNames, newMessageModuleQuery.messageNames);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<List<UISignalPayloadInput>> m243923g() {
        return this.uiSignalPayload;
    }

    public int hashCode() {
        return (((((((((((this.context.hashCode() * 31) + this.dynamicData.hashCode()) * 31) + this.mmLocation.hashCode()) * 31) + this.sessionId.hashCode()) * 31) + this.uiSignalPayload.hashCode()) * 31) + this.serverSignalsPayload.hashCode()) * 31) + this.messageNames.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "7779e8fc56ceb268cafbf920b85cbecc517aaf9ced226e8aa742fc424e42755c";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "NewMessageModule";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C87336b.f361538a.m274308a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C79468g.f327712a.m250601a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "NewMessageModuleQuery(context=" + this.context + ", dynamicData=" + this.dynamicData + ", mmLocation=" + this.mmLocation + ", sessionId=" + this.sessionId + ", uiSignalPayload=" + this.uiSignalPayload + ", serverSignalsPayload=" + this.serverSignalsPayload + ", messageNames=" + this.messageNames + ")";
    }
}
