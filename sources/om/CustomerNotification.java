package om;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.cc0;
import md0.rb0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CustomerNotification.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001:\u0006 $'\u001e,\"B]\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010&\u001a\u0004\b'\u0010(R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b)\u0010#\u001a\u0004\b\u001e\u0010%R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b.\u0010#\u001a\u0004\b\"\u0010%R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b)\u00101¨\u00062"}, m122960d2 = {"Lom/a;", "Lma/m0;", "Lom/a$f;", "title", "", "Lom/a$a;", "body", "Lom/a$b;", "containerLink", "Lom/a$d;", OTUXParamsKeys.OT_UX_LINKS, "Lom/a$c;", IconElement.JSON_PROPERTY_ICON, "Lom/a$e;", "revealActions", "Lmd0/cc0;", "type", "<init>", "(Lom/a$f;Ljava/util/List;Lom/a$b;Ljava/util/List;Lom/a$c;Ljava/util/List;Lmd0/cc0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lom/a$f;", PhoneLaunchActivity.TAG, "()Lom/a$f;", "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "Lom/a$b;", "b", "()Lom/a$b;", "g", "h", "Lom/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lom/a$c;", "i", "j", "Lmd0/cc0;", "()Lmd0/cc0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: om.a, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class CustomerNotification implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Title title;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<Body> body;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ContainerLink containerLink;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<Link> links;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Icon icon;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final List<RevealAction> revealActions;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final cc0 type;

    /* compiled from: CustomerNotification.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lom/a$a;", "", "", "__typename", "Lom/r;", "customerNotificationPhrase", "<init>", "(Ljava/lang/String;Lom/r;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lom/r;", "()Lom/r;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: om.a$a, reason: from toString */
    public static final /* data */ class Body {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CustomerNotificationPhrase customerNotificationPhrase;

        public Body(@NotNull String __typename, @NotNull CustomerNotificationPhrase customerNotificationPhrase) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(customerNotificationPhrase, "customerNotificationPhrase");
            this.__typename = __typename;
            this.customerNotificationPhrase = customerNotificationPhrase;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CustomerNotificationPhrase getCustomerNotificationPhrase() {
            return this.customerNotificationPhrase;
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
            if (!(other instanceof Body)) {
                return false;
            }
            Body body = (Body) other;
            return Intrinsics.m123810e(this.__typename, body.__typename) && Intrinsics.m123810e(this.customerNotificationPhrase, body.customerNotificationPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.customerNotificationPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "Body(__typename=" + this.__typename + ", customerNotificationPhrase=" + this.customerNotificationPhrase + ")";
        }
    }

    /* compiled from: CustomerNotification.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lom/a$b;", "", "", "__typename", "Lmd0/rb0;", "target", "Lom/o;", "customerNotificationLink", "<init>", "(Ljava/lang/String;Lmd0/rb0;Lom/o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lmd0/rb0;", "()Lmd0/rb0;", "Lom/o;", "()Lom/o;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: om.a$b, reason: from toString */
    public static final /* data */ class ContainerLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final rb0 target;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final CustomerNotificationLink customerNotificationLink;

        public ContainerLink(@NotNull String __typename, rb0 rb0Var, @NotNull CustomerNotificationLink customerNotificationLink) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(customerNotificationLink, "customerNotificationLink");
            this.__typename = __typename;
            this.target = rb0Var;
            this.customerNotificationLink = customerNotificationLink;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CustomerNotificationLink getCustomerNotificationLink() {
            return this.customerNotificationLink;
        }

        /* renamed from: b, reason: from getter */
        public final rb0 getTarget() {
            return this.target;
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
            if (!(other instanceof ContainerLink)) {
                return false;
            }
            ContainerLink containerLink = (ContainerLink) other;
            return Intrinsics.m123810e(this.__typename, containerLink.__typename) && this.target == containerLink.target && Intrinsics.m123810e(this.customerNotificationLink, containerLink.customerNotificationLink);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            rb0 rb0Var = this.target;
            return ((iHashCode + (rb0Var == null ? 0 : rb0Var.hashCode())) * 31) + this.customerNotificationLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "ContainerLink(__typename=" + this.__typename + ", target=" + this.target + ", customerNotificationLink=" + this.customerNotificationLink + ")";
        }
    }

    /* compiled from: CustomerNotification.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lom/a$c;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: om.a$c, reason: from toString */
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

    /* compiled from: CustomerNotification.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lom/a$d;", "", "", "__typename", TextNodeElement.JSON_PROPERTY_TEXT, "Lom/o;", "customerNotificationLink", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lom/o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lom/o;", "()Lom/o;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: om.a$d, reason: from toString */
    public static final /* data */ class Link {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final CustomerNotificationLink customerNotificationLink;

        public Link(@NotNull String __typename, @NotNull String text, @NotNull CustomerNotificationLink customerNotificationLink) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(customerNotificationLink, "customerNotificationLink");
            this.__typename = __typename;
            this.text = text;
            this.customerNotificationLink = customerNotificationLink;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CustomerNotificationLink getCustomerNotificationLink() {
            return this.customerNotificationLink;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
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
            if (!(other instanceof Link)) {
                return false;
            }
            Link link = (Link) other;
            return Intrinsics.m123810e(this.__typename, link.__typename) && Intrinsics.m123810e(this.text, link.text) && Intrinsics.m123810e(this.customerNotificationLink, link.customerNotificationLink);
        }

        public int hashCode() {
            return (((this.__typename.hashCode() * 31) + this.text.hashCode()) * 31) + this.customerNotificationLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "Link(__typename=" + this.__typename + ", text=" + this.text + ", customerNotificationLink=" + this.customerNotificationLink + ")";
        }
    }

    /* compiled from: CustomerNotification.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lom/a$e;", "", "", "__typename", "Lom/b;", "customerNotificationAction", "<init>", "(Ljava/lang/String;Lom/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lom/b;", "()Lom/b;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: om.a$e, reason: from toString */
    public static final /* data */ class RevealAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CustomerNotificationAction customerNotificationAction;

        public RevealAction(@NotNull String __typename, @NotNull CustomerNotificationAction customerNotificationAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(customerNotificationAction, "customerNotificationAction");
            this.__typename = __typename;
            this.customerNotificationAction = customerNotificationAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CustomerNotificationAction getCustomerNotificationAction() {
            return this.customerNotificationAction;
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
            if (!(other instanceof RevealAction)) {
                return false;
            }
            RevealAction revealAction = (RevealAction) other;
            return Intrinsics.m123810e(this.__typename, revealAction.__typename) && Intrinsics.m123810e(this.customerNotificationAction, revealAction.customerNotificationAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.customerNotificationAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "RevealAction(__typename=" + this.__typename + ", customerNotificationAction=" + this.customerNotificationAction + ")";
        }
    }

    /* compiled from: CustomerNotification.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lom/a$f;", "", "", "__typename", "Lom/r;", "customerNotificationPhrase", "<init>", "(Ljava/lang/String;Lom/r;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lom/r;", "()Lom/r;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: om.a$f, reason: from toString */
    public static final /* data */ class Title {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CustomerNotificationPhrase customerNotificationPhrase;

        public Title(@NotNull String __typename, @NotNull CustomerNotificationPhrase customerNotificationPhrase) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(customerNotificationPhrase, "customerNotificationPhrase");
            this.__typename = __typename;
            this.customerNotificationPhrase = customerNotificationPhrase;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CustomerNotificationPhrase getCustomerNotificationPhrase() {
            return this.customerNotificationPhrase;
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
            if (!(other instanceof Title)) {
                return false;
            }
            Title title = (Title) other;
            return Intrinsics.m123810e(this.__typename, title.__typename) && Intrinsics.m123810e(this.customerNotificationPhrase, title.customerNotificationPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.customerNotificationPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "Title(__typename=" + this.__typename + ", customerNotificationPhrase=" + this.customerNotificationPhrase + ")";
        }
    }

    public CustomerNotification(Title title, List<Body> list, ContainerLink containerLink, List<Link> list2, Icon icon, List<RevealAction> list3, @NotNull cc0 type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.title = title;
        this.body = list;
        this.containerLink = containerLink;
        this.links = list2;
        this.icon = icon;
        this.revealActions = list3;
        this.type = type;
    }

    /* renamed from: a */
    public final List<Body> m181154a() {
        return this.body;
    }

    /* renamed from: b, reason: from getter */
    public final ContainerLink getContainerLink() {
        return this.containerLink;
    }

    /* renamed from: c, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* renamed from: d */
    public final List<Link> m181157d() {
        return this.links;
    }

    /* renamed from: e */
    public final List<RevealAction> m181158e() {
        return this.revealActions;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomerNotification)) {
            return false;
        }
        CustomerNotification customerNotification = (CustomerNotification) other;
        return Intrinsics.m123810e(this.title, customerNotification.title) && Intrinsics.m123810e(this.body, customerNotification.body) && Intrinsics.m123810e(this.containerLink, customerNotification.containerLink) && Intrinsics.m123810e(this.links, customerNotification.links) && Intrinsics.m123810e(this.icon, customerNotification.icon) && Intrinsics.m123810e(this.revealActions, customerNotification.revealActions) && this.type == customerNotification.type;
    }

    /* renamed from: f, reason: from getter */
    public final Title getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final cc0 getType() {
        return this.type;
    }

    public int hashCode() {
        Title title = this.title;
        int iHashCode = (title == null ? 0 : title.hashCode()) * 31;
        List<Body> list = this.body;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        ContainerLink containerLink = this.containerLink;
        int iHashCode3 = (iHashCode2 + (containerLink == null ? 0 : containerLink.hashCode())) * 31;
        List<Link> list2 = this.links;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Icon icon = this.icon;
        int iHashCode5 = (iHashCode4 + (icon == null ? 0 : icon.hashCode())) * 31;
        List<RevealAction> list3 = this.revealActions;
        return ((iHashCode5 + (list3 != null ? list3.hashCode() : 0)) * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "CustomerNotification(title=" + this.title + ", body=" + this.body + ", containerLink=" + this.containerLink + ", links=" + this.links + ", icon=" + this.icon + ", revealActions=" + this.revealActions + ", type=" + this.type + ")";
    }
}
