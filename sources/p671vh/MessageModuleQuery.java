package p671vh;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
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
import md0.NotificationOptionalContextInput;
import md0.af2;
import md0.v33;
import md0.xx1;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import p704wh.C79462a;
import p704wh.C79465d;
import p740xh.MessageModuleData;
import p811zh.C87335a;
import qa.InterfaceC62145g;

/* compiled from: MessageModuleQuery.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0087\b\u0018\u0000 =2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004062-BK\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0013J'\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b%\u0010\u0013J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020\u001a2\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b2\u00104\u001a\u0004\b0\u00105R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b6\u0010<R\u001f\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u000b8\u0006¢\u0006\f\n\u0004\b8\u0010;\u001a\u0004\b:\u0010<¨\u0006>"}, m122960d2 = {"Lvh/a;", "Lma/y0;", "Lvh/a$b;", "Lmd0/u40;", "context", "Lmd0/af2;", "notificationLocation", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lmd0/zl2;", "pageLocation", "Lma/w0;", "Lmd0/ef2;", "optionalContext", "", "optionalPageId", "<init>", "(Lmd0/u40;Lmd0/af2;Lmd0/xx1;Lmd0/zl2;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/af2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/af2;", "Lmd0/xx1;", "()Lmd0/xx1;", "d", "Lmd0/zl2;", PhoneLaunchActivity.TAG, "()Lmd0/zl2;", "e", "Lma/w0;", "()Lma/w0;", "g", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vh.a, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class MessageModuleQuery implements InterfaceC46510y0<Data> {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: h */
    public static final int f317280h = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final af2 notificationLocation;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final xx1 lineOfBusiness;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final zl2 pageLocation;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<NotificationOptionalContextInput> optionalContext;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> optionalPageId;

    /* compiled from: MessageModuleQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lvh/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vh.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m243912a() {
            return "query MessageModule($context: ContextInput!, $notificationLocation: NotificationLocationOnPage!, $lineOfBusiness: LineOfBusinessDomain!, $pageLocation: PageLocation!, $optionalContext: NotificationOptionalContextInput, $optionalPageId: String) { notification(context: $context) { inlineNotification(notificationLocation: $notificationLocation, lineOfBusiness: $lineOfBusiness, pageLocation: $pageLocation, optionalContext: $optionalContext, optionalPageId: $optionalPageId) { __typename ...messageModuleData } } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment notificationAnalyticsEgClickstream on NotificationAnalyticsEgClickstream { description event { eventName eventType eventCategory eventVersion actionLocation } schema { name messageContent { name value } } }  fragment messageModuleAction on NotificationAction { __typename ...notificationAnalyticsEgClickstream }  fragment icon on Icon { id description size token theme title spotLight }  fragment messageModuleData on InlineNotification { type title { items { text } } body { items { text } } links { type text uri { __typename ...uri } actions { __typename ...messageModuleAction } } icon { __typename ...icon } revealActions { __typename ...messageModuleAction } }";
        }

        public Companion() {
        }
    }

    /* compiled from: MessageModuleQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lvh/a$b;", "Lma/y0$a;", "Lvh/a$d;", "notification", "<init>", "(Lvh/a$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lvh/a$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lvh/a$d;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vh.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Notification notification;

        public Data(@NotNull Notification notification) {
            Intrinsics.checkNotNullParameter(notification, "notification");
            this.notification = notification;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Notification getNotification() {
            return this.notification;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.notification, ((Data) other).notification);
        }

        public int hashCode() {
            return this.notification.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(notification=" + this.notification + ")";
        }
    }

    /* compiled from: MessageModuleQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lvh/a$c;", "", "", "__typename", "Lxh/v;", "messageModuleData", "<init>", "(Ljava/lang/String;Lxh/v;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxh/v;", "()Lxh/v;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vh.a$c, reason: from toString */
    public static final /* data */ class InlineNotification {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final MessageModuleData messageModuleData;

        public InlineNotification(@NotNull String __typename, @NotNull MessageModuleData messageModuleData) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(messageModuleData, "messageModuleData");
            this.__typename = __typename;
            this.messageModuleData = messageModuleData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MessageModuleData getMessageModuleData() {
            return this.messageModuleData;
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
            if (!(other instanceof InlineNotification)) {
                return false;
            }
            InlineNotification inlineNotification = (InlineNotification) other;
            return Intrinsics.m123810e(this.__typename, inlineNotification.__typename) && Intrinsics.m123810e(this.messageModuleData, inlineNotification.messageModuleData);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.messageModuleData.hashCode();
        }

        @NotNull
        public String toString() {
            return "InlineNotification(__typename=" + this.__typename + ", messageModuleData=" + this.messageModuleData + ")";
        }
    }

    /* compiled from: MessageModuleQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lvh/a$d;", "", "Lvh/a$c;", "inlineNotification", "<init>", "(Lvh/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lvh/a$c;", "()Lvh/a$c;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vh.a$d, reason: from toString */
    public static final /* data */ class Notification {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final InlineNotification inlineNotification;

        public Notification(@NotNull InlineNotification inlineNotification) {
            Intrinsics.checkNotNullParameter(inlineNotification, "inlineNotification");
            this.inlineNotification = inlineNotification;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InlineNotification getInlineNotification() {
            return this.inlineNotification;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Notification) && Intrinsics.m123810e(this.inlineNotification, ((Notification) other).inlineNotification);
        }

        public int hashCode() {
            return this.inlineNotification.hashCode();
        }

        @NotNull
        public String toString() {
            return "Notification(inlineNotification=" + this.inlineNotification + ")";
        }
    }

    public MessageModuleQuery(@NotNull ContextInput context, @NotNull af2 notificationLocation, @NotNull xx1 lineOfBusiness, @NotNull zl2 pageLocation, @NotNull AbstractC46506w0<NotificationOptionalContextInput> optionalContext, @NotNull AbstractC46506w0<String> optionalPageId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(notificationLocation, "notificationLocation");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        Intrinsics.checkNotNullParameter(optionalContext, "optionalContext");
        Intrinsics.checkNotNullParameter(optionalPageId, "optionalPageId");
        this.context = context;
        this.notificationLocation = notificationLocation;
        this.lineOfBusiness = lineOfBusiness;
        this.pageLocation = pageLocation;
        this.optionalContext = optionalContext;
        this.optionalPageId = optionalPageId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C79462a.f327696a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final xx1 getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final af2 getNotificationLocation() {
        return this.notificationLocation;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<NotificationOptionalContextInput> m243909d() {
        return this.optionalContext;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m243912a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m243910e() {
        return this.optionalPageId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageModuleQuery)) {
            return false;
        }
        MessageModuleQuery messageModuleQuery = (MessageModuleQuery) other;
        return Intrinsics.m123810e(this.context, messageModuleQuery.context) && this.notificationLocation == messageModuleQuery.notificationLocation && this.lineOfBusiness == messageModuleQuery.lineOfBusiness && this.pageLocation == messageModuleQuery.pageLocation && Intrinsics.m123810e(this.optionalContext, messageModuleQuery.optionalContext) && Intrinsics.m123810e(this.optionalPageId, messageModuleQuery.optionalPageId);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final zl2 getPageLocation() {
        return this.pageLocation;
    }

    public int hashCode() {
        return (((((((((this.context.hashCode() * 31) + this.notificationLocation.hashCode()) * 31) + this.lineOfBusiness.hashCode()) * 31) + this.pageLocation.hashCode()) * 31) + this.optionalContext.hashCode()) * 31) + this.optionalPageId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "885e633689141dd85dde0a7ff011754a51e6ef8476227fca4e95687560dadf67";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "MessageModule";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C87335a.f361533a.m274307a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C79465d.f327705a.m250596a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "MessageModuleQuery(context=" + this.context + ", notificationLocation=" + this.notificationLocation + ", lineOfBusiness=" + this.lineOfBusiness + ", pageLocation=" + this.pageLocation + ", optionalContext=" + this.optionalContext + ", optionalPageId=" + this.optionalPageId + ")";
    }
}
