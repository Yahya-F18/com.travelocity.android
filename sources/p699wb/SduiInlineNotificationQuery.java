package p699wb;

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
import p706wj.C79506c1;
import p734xb.C81991dg;
import p734xb.C82051gg;
import qa.InterfaceC62145g;
import re.SduiInlineNotification;

/* compiled from: SduiInlineNotificationQuery.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0087\b\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004074-BA\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0013J'\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b%\u0010\u0013J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020\u001a2\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b0\u00106R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b4\u00109R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b7\u0010<R\u001f\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r8\u0006¢\u0006\f\n\u0004\b2\u0010=\u001a\u0004\b:\u0010>¨\u0006@"}, m122960d2 = {"Lwb/c1;", "Lma/y0;", "Lwb/c1$b;", "Lmd0/u40;", "context", "Lmd0/zl2;", "pageLocation", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lmd0/af2;", "notificationLocation", "Lmd0/ef2;", "optionalContext", "Lma/w0;", "", "optionalPageId", "<init>", "(Lmd0/u40;Lmd0/zl2;Lmd0/xx1;Lmd0/af2;Lmd0/ef2;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/zl2;", PhoneLaunchActivity.TAG, "()Lmd0/zl2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/xx1;", "()Lmd0/xx1;", "d", "Lmd0/af2;", "()Lmd0/af2;", "e", "Lmd0/ef2;", "()Lmd0/ef2;", "Lma/w0;", "()Lma/w0;", "g", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.c1, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class SduiInlineNotificationQuery implements InterfaceC46510y0<Data> {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: h */
    public static final int f324592h = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final zl2 pageLocation;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final xx1 lineOfBusiness;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final af2 notificationLocation;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final NotificationOptionalContextInput optionalContext;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> optionalPageId;

    /* compiled from: SduiInlineNotificationQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/c1$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.c1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m248267a() {
            return "query SduiInlineNotification($context: ContextInput!, $pageLocation: PageLocation!, $lineOfBusiness: LineOfBusinessDomain!, $notificationLocation: NotificationLocationOnPage!, $optionalContext: NotificationOptionalContextInput!, $optionalPageId: String) { notification(context: $context) { inlineNotification(pageLocation: $pageLocation, lineOfBusiness: $lineOfBusiness, notificationLocation: $notificationLocation, optionalContext: $optionalContext, optionalPageId: $optionalPageId) { __typename ...sduiInlineNotification } } }  fragment sduiNotificationAction on NotificationAction { __typename ... on NotificationAnalytics { description referrerId } ... on NotificationCookie { name value expires } ... on NotificationMarketing { marketingCode marketingCodeDetail } ... on NotificationSpecifications { dismiss read seen id } }  fragment sduiNotificationPhrase on NotificationPhrase { id accessibilityLabel completeText items { __typename text styles ... on NotificationPhraseLinkNode { uri { value } target actions { __typename ...sduiNotificationAction } } } egdsTextItems { __typename ... on EGDSStylizedText { text accessibility } } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment sduiNotificationIcon on Icon { id description size token theme }  fragment sduiInlineNotification on InlineNotification { type title { __typename ...sduiNotificationPhrase } body { __typename ...sduiNotificationPhrase } subBody { __typename ... on NotificationMultiBody { title { completeText } body { completeText } } } containerLink { uri { __typename ...uri } target actions { __typename ...sduiNotificationAction } } links { text uri { value } id actions { __typename ...sduiNotificationAction } icon { id description } accessibilityLabel } revealActions { __typename ...sduiNotificationAction } icon { __typename ...sduiNotificationIcon } legalText { __typename ...sduiNotificationPhrase } logo { url description } dismiss { icon { id description } actions { __typename ...sduiNotificationAction } } animationType }";
        }

        public Companion() {
        }
    }

    /* compiled from: SduiInlineNotificationQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwb/c1$b;", "Lma/y0$a;", "Lwb/c1$d;", "notification", "<init>", "(Lwb/c1$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwb/c1$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb/c1$d;", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.c1$b, reason: from toString */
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

    /* compiled from: SduiInlineNotificationQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/c1$c;", "", "", "__typename", "Lre/kc0;", "sduiInlineNotification", "<init>", "(Ljava/lang/String;Lre/kc0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/kc0;", "()Lre/kc0;", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.c1$c, reason: from toString */
    public static final /* data */ class InlineNotification {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SduiInlineNotification sduiInlineNotification;

        public InlineNotification(@NotNull String __typename, @NotNull SduiInlineNotification sduiInlineNotification) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(sduiInlineNotification, "sduiInlineNotification");
            this.__typename = __typename;
            this.sduiInlineNotification = sduiInlineNotification;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SduiInlineNotification getSduiInlineNotification() {
            return this.sduiInlineNotification;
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
            return Intrinsics.m123810e(this.__typename, inlineNotification.__typename) && Intrinsics.m123810e(this.sduiInlineNotification, inlineNotification.sduiInlineNotification);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.sduiInlineNotification.hashCode();
        }

        @NotNull
        public String toString() {
            return "InlineNotification(__typename=" + this.__typename + ", sduiInlineNotification=" + this.sduiInlineNotification + ")";
        }
    }

    /* compiled from: SduiInlineNotificationQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lwb/c1$d;", "", "Lwb/c1$c;", "inlineNotification", "<init>", "(Lwb/c1$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/c1$c;", "()Lwb/c1$c;", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.c1$d, reason: from toString */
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

    public SduiInlineNotificationQuery(@NotNull ContextInput context, @NotNull zl2 pageLocation, @NotNull xx1 lineOfBusiness, @NotNull af2 notificationLocation, @NotNull NotificationOptionalContextInput optionalContext, @NotNull AbstractC46506w0<String> optionalPageId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(notificationLocation, "notificationLocation");
        Intrinsics.checkNotNullParameter(optionalContext, "optionalContext");
        Intrinsics.checkNotNullParameter(optionalPageId, "optionalPageId");
        this.context = context;
        this.pageLocation = pageLocation;
        this.lineOfBusiness = lineOfBusiness;
        this.notificationLocation = notificationLocation;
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
        return C46463b.m146340d(C81991dg.f338996a, false, 1, null);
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
    /* renamed from: d, reason: from getter */
    public final NotificationOptionalContextInput getOptionalContext() {
        return this.optionalContext;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m248267a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m248265e() {
        return this.optionalPageId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SduiInlineNotificationQuery)) {
            return false;
        }
        SduiInlineNotificationQuery sduiInlineNotificationQuery = (SduiInlineNotificationQuery) other;
        return Intrinsics.m123810e(this.context, sduiInlineNotificationQuery.context) && this.pageLocation == sduiInlineNotificationQuery.pageLocation && this.lineOfBusiness == sduiInlineNotificationQuery.lineOfBusiness && this.notificationLocation == sduiInlineNotificationQuery.notificationLocation && Intrinsics.m123810e(this.optionalContext, sduiInlineNotificationQuery.optionalContext) && Intrinsics.m123810e(this.optionalPageId, sduiInlineNotificationQuery.optionalPageId);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final zl2 getPageLocation() {
        return this.pageLocation;
    }

    public int hashCode() {
        return (((((((((this.context.hashCode() * 31) + this.pageLocation.hashCode()) * 31) + this.lineOfBusiness.hashCode()) * 31) + this.notificationLocation.hashCode()) * 31) + this.optionalContext.hashCode()) * 31) + this.optionalPageId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "3b3fcc33380195426b88a3038a56e22250d633676e09ca897522cec9a2663884";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SduiInlineNotification";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C79506c1.f327848a.m250682a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C82051gg.f339162a.m259669a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SduiInlineNotificationQuery(context=" + this.context + ", pageLocation=" + this.pageLocation + ", lineOfBusiness=" + this.lineOfBusiness + ", notificationLocation=" + this.notificationLocation + ", optionalContext=" + this.optionalContext + ", optionalPageId=" + this.optionalPageId + ")";
    }
}
