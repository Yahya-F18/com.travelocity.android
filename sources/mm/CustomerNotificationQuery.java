package mm;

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
import md0.CustomerNotificationOptionalContextInput;
import md0.mt0;
import md0.pe1;
import md0.v33;
import md0.ze2;
import om.CustomerNotification;
import org.jetbrains.annotations.NotNull;
import p450nm.C55421g;
import p450nm.C55423i;
import p544qm.C62642b;
import qa.InterfaceC62145g;

/* compiled from: CustomerNotificationQuery.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0086\b\u0018\u0000 ;2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00042/5,B9\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0012J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b$\u0010\u0012J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020\u00192\b\u0010)\u001a\u0004\u0018\u00010(HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b/\u00101R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b2\u00104R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b5\u00107R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b8\u0010:¨\u0006<"}, m122960d2 = {"Lmm/b;", "Lma/y0;", "Lmm/b$c;", "Lmd0/u40;", "context", "Lmd0/pe1;", CarConstants.KEY_FUNNEL_LOCATION, "Lmd0/mt0;", CarConstants.KEY_LINE_OF_BUSINESS, "Lmd0/ze2;", "notificationLocation", "Lma/w0;", "Lmd0/ub0;", "optionalContext", "<init>", "(Lmd0/u40;Lmd0/pe1;Lmd0/mt0;Lmd0/ze2;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/pe1;", "()Lmd0/pe1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/mt0;", "()Lmd0/mt0;", "d", "Lmd0/ze2;", "()Lmd0/ze2;", "e", "Lma/w0;", "()Lma/w0;", PhoneLaunchActivity.TAG, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mm.b, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class CustomerNotificationQuery implements InterfaceC46510y0<Data> {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final pe1 funnelLocation;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final mt0 lineOfBusiness;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final ze2 notificationLocation;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<CustomerNotificationOptionalContextInput> optionalContext;

    /* compiled from: CustomerNotificationQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lmm/b$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mm.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m165177a() {
            return "query customerNotification($context: ContextInput!, $funnelLocation: FunnelLocation!, $lineOfBusiness: ExpLineOfBusiness!, $notificationLocation: NotificationLocation!, $optionalContext: CustomerNotificationOptionalContextInput) { customer(context: $context) { notification(funnelLocation: $funnelLocation, lineOfBusiness: $lineOfBusiness, notificationLocation: $notificationLocation, optionalContext: $optionalContext) { __typename ...customerNotification } } }  fragment customerNotificationAction on CustomerNotificationAction { __typename ... on CustomerNotificationAnalytics { description referrerId } ... on CustomerNotificationCookie { name value expires } ... on CustomerNotificationMarketing { marketingCode marketingCodeDetail } ... on CustomerNotificationModifiableAttributes { dismiss read seen id } }  fragment customerNotificationPhrase on CustomerNotificationPhrase { completeText items { __typename text styles ... on CustomerNotificationPhraseLinkNode { url target actions { __typename ...customerNotificationAction } } } }  fragment customerNotificationLink on CustomerNotificationLink { id url actions { __typename ...customerNotificationAction } }  fragment icon on Icon { id description size token theme title spotLight }  fragment customerNotification on CustomerNotification { title { __typename ...customerNotificationPhrase } body { __typename ...customerNotificationPhrase } containerLink { __typename target ...customerNotificationLink } links { __typename text ...customerNotificationLink } icon { __typename ...icon } revealActions { __typename ...customerNotificationAction } type }";
        }

        public Companion() {
        }
    }

    /* compiled from: CustomerNotificationQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0015"}, m122960d2 = {"Lmm/b$b;", "", "Lmm/b$d;", "notification", "<init>", "(Lmm/b$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmm/b$d;", "()Lmm/b$d;", "getNotification$annotations", "()V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mm.b$b, reason: from toString */
    public static final /* data */ class Customer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Notification notification;

        public Customer(@NotNull Notification notification) {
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
            return (other instanceof Customer) && Intrinsics.m123810e(this.notification, ((Customer) other).notification);
        }

        public int hashCode() {
            return this.notification.hashCode();
        }

        @NotNull
        public String toString() {
            return "Customer(notification=" + this.notification + ")";
        }
    }

    /* compiled from: CustomerNotificationQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lmm/b$c;", "Lma/y0$a;", "Lmm/b$b;", "customer", "<init>", "(Lmm/b$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmm/b$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmm/b$b;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mm.b$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Customer customer;

        public Data(@NotNull Customer customer) {
            Intrinsics.checkNotNullParameter(customer, "customer");
            this.customer = customer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Customer getCustomer() {
            return this.customer;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.customer, ((Data) other).customer);
        }

        public int hashCode() {
            return this.customer.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(customer=" + this.customer + ")";
        }
    }

    /* compiled from: CustomerNotificationQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmm/b$d;", "", "", "__typename", "Lom/a;", "customerNotification", "<init>", "(Ljava/lang/String;Lom/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lom/a;", "()Lom/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mm.b$d, reason: from toString */
    public static final /* data */ class Notification {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CustomerNotification customerNotification;

        public Notification(@NotNull String __typename, @NotNull CustomerNotification customerNotification) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(customerNotification, "customerNotification");
            this.__typename = __typename;
            this.customerNotification = customerNotification;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CustomerNotification getCustomerNotification() {
            return this.customerNotification;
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
            if (!(other instanceof Notification)) {
                return false;
            }
            Notification notification = (Notification) other;
            return Intrinsics.m123810e(this.__typename, notification.__typename) && Intrinsics.m123810e(this.customerNotification, notification.customerNotification);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.customerNotification.hashCode();
        }

        @NotNull
        public String toString() {
            return "Notification(__typename=" + this.__typename + ", customerNotification=" + this.customerNotification + ")";
        }
    }

    public CustomerNotificationQuery(@NotNull ContextInput context, @NotNull pe1 funnelLocation, @NotNull mt0 lineOfBusiness, @NotNull ze2 notificationLocation, @NotNull AbstractC46506w0<CustomerNotificationOptionalContextInput> optionalContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(funnelLocation, "funnelLocation");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(notificationLocation, "notificationLocation");
        Intrinsics.checkNotNullParameter(optionalContext, "optionalContext");
        this.context = context;
        this.funnelLocation = funnelLocation;
        this.lineOfBusiness = lineOfBusiness;
        this.notificationLocation = notificationLocation;
        this.optionalContext = optionalContext;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C55421g.f219471a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final pe1 getFunnelLocation() {
        return this.funnelLocation;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final mt0 getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final ze2 getNotificationLocation() {
        return this.notificationLocation;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m165177a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<CustomerNotificationOptionalContextInput> m165176e() {
        return this.optionalContext;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomerNotificationQuery)) {
            return false;
        }
        CustomerNotificationQuery customerNotificationQuery = (CustomerNotificationQuery) other;
        return Intrinsics.m123810e(this.context, customerNotificationQuery.context) && this.funnelLocation == customerNotificationQuery.funnelLocation && this.lineOfBusiness == customerNotificationQuery.lineOfBusiness && this.notificationLocation == customerNotificationQuery.notificationLocation && Intrinsics.m123810e(this.optionalContext, customerNotificationQuery.optionalContext);
    }

    public int hashCode() {
        return (((((((this.context.hashCode() * 31) + this.funnelLocation.hashCode()) * 31) + this.lineOfBusiness.hashCode()) * 31) + this.notificationLocation.hashCode()) * 31) + this.optionalContext.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "72d5baf458de6f038696ff3f6ca90ce72acbfe1e4536f11baf12be7daf70429e";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "customerNotification";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C62642b.f249462a.m194965a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C55423i.f219475a.m172624a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "CustomerNotificationQuery(context=" + this.context + ", funnelLocation=" + this.funnelLocation + ", lineOfBusiness=" + this.lineOfBusiness + ", notificationLocation=" + this.notificationLocation + ", optionalContext=" + this.optionalContext + ")";
    }
}
