package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.pe2;
import md0.sf2;
import md0.xe2;
import org.jetbrains.annotations.NotNull;

/* compiled from: SduiInlineNotification.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b)\b\u0087\b\u0018\u00002\u00020\u0001:\u0014I,J0*E6.?4BK(L8MG5:2B\u0093\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0006\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b4\u00101\u001a\u0004\b5\u00103R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b:\u00101\u001a\u0004\b4\u00103R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b5\u00101\u001a\u0004\b:\u00103R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b.\u0010;\u001a\u0004\b,\u0010<R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b*\u0010=\u001a\u0004\b0\u0010>R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b6\u0010AR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\b(\u0010DR\u0017\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H¨\u0006N"}, m122960d2 = {"Lre/kc0;", "Lma/m0;", "Lmd0/sf2;", "type", "Lre/kc0$r;", "title", "", "Lre/kc0$e;", "body", "Lre/kc0$p;", "subBody", "Lre/kc0$f;", "containerLink", "Lre/kc0$l;", OTUXParamsKeys.OT_UX_LINKS, "Lre/kc0$o;", "revealActions", "Lre/kc0$h;", IconElement.JSON_PROPERTY_ICON, "Lre/kc0$k;", "legalText", "Lre/kc0$m;", "logo", "Lre/kc0$g;", "dismiss", "Lmd0/pe2;", "animationType", "<init>", "(Lmd0/sf2;Lre/kc0$r;Ljava/util/List;Ljava/util/List;Lre/kc0$f;Ljava/util/List;Ljava/util/List;Lre/kc0$h;Lre/kc0$k;Lre/kc0$m;Lre/kc0$g;Lmd0/pe2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmd0/sf2;", "l", "()Lmd0/sf2;", "e", "Lre/kc0$r;", "k", "()Lre/kc0$r;", PhoneLaunchActivity.TAG, "Ljava/util/List;", "b", "()Ljava/util/List;", "g", "j", "h", "Lre/kc0$f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lre/kc0$f;", "i", "Lre/kc0$h;", "()Lre/kc0$h;", "Lre/kc0$k;", "()Lre/kc0$k;", "m", "Lre/kc0$m;", "()Lre/kc0$m;", "n", "Lre/kc0$g;", "()Lre/kc0$g;", "o", "Lmd0/pe2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/pe2;", "r", "p", "q", "t", "s", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.kc0, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class SduiInlineNotification implements InterfaceC46486m0 {

    /* renamed from: p */
    public static final int f257921p = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final sf2 type;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Title title;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<Body> body;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<SubBody> subBody;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final ContainerLink containerLink;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final List<Link> links;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final List<RevealAction> revealActions;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final Icon1 icon;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final LegalText legalText;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final Logo logo;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final Dismiss dismiss;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final pe2 animationType;

    /* compiled from: SduiInlineNotification.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/kc0$a;", "", "", "__typename", "Lre/gd0;", "sduiNotificationAction", "<init>", "(Ljava/lang/String;Lre/gd0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/gd0;", "()Lre/gd0;", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.kc0$a, reason: from toString */
    public static final /* data */ class Action1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SduiNotificationAction sduiNotificationAction;

        public Action1(@NotNull String __typename, @NotNull SduiNotificationAction sduiNotificationAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(sduiNotificationAction, "sduiNotificationAction");
            this.__typename = __typename;
            this.sduiNotificationAction = sduiNotificationAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SduiNotificationAction getSduiNotificationAction() {
            return this.sduiNotificationAction;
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
            if (!(other instanceof Action1)) {
                return false;
            }
            Action1 action1 = (Action1) other;
            return Intrinsics.m123810e(this.__typename, action1.__typename) && Intrinsics.m123810e(this.sduiNotificationAction, action1.sduiNotificationAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.sduiNotificationAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action1(__typename=" + this.__typename + ", sduiNotificationAction=" + this.sduiNotificationAction + ")";
        }
    }

    /* compiled from: SduiInlineNotification.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/kc0$b;", "", "", "__typename", "Lre/gd0;", "sduiNotificationAction", "<init>", "(Ljava/lang/String;Lre/gd0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/gd0;", "()Lre/gd0;", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.kc0$b, reason: from toString */
    public static final /* data */ class Action2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SduiNotificationAction sduiNotificationAction;

        public Action2(@NotNull String __typename, @NotNull SduiNotificationAction sduiNotificationAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(sduiNotificationAction, "sduiNotificationAction");
            this.__typename = __typename;
            this.sduiNotificationAction = sduiNotificationAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SduiNotificationAction getSduiNotificationAction() {
            return this.sduiNotificationAction;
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
            if (!(other instanceof Action2)) {
                return false;
            }
            Action2 action2 = (Action2) other;
            return Intrinsics.m123810e(this.__typename, action2.__typename) && Intrinsics.m123810e(this.sduiNotificationAction, action2.sduiNotificationAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.sduiNotificationAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action2(__typename=" + this.__typename + ", sduiNotificationAction=" + this.sduiNotificationAction + ")";
        }
    }

    /* compiled from: SduiInlineNotification.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/kc0$c;", "", "", "__typename", "Lre/gd0;", "sduiNotificationAction", "<init>", "(Ljava/lang/String;Lre/gd0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/gd0;", "()Lre/gd0;", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.kc0$c, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SduiNotificationAction sduiNotificationAction;

        public Action(@NotNull String __typename, @NotNull SduiNotificationAction sduiNotificationAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(sduiNotificationAction, "sduiNotificationAction");
            this.__typename = __typename;
            this.sduiNotificationAction = sduiNotificationAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SduiNotificationAction getSduiNotificationAction() {
            return this.sduiNotificationAction;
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
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.sduiNotificationAction, action.sduiNotificationAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.sduiNotificationAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", sduiNotificationAction=" + this.sduiNotificationAction + ")";
        }
    }

    /* compiled from: SduiInlineNotification.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lre/kc0$d;", "", "", "completeText", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.kc0$d, reason: from toString */
    public static final /* data */ class Body1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String completeText;

        public Body1(@NotNull String completeText) {
            Intrinsics.checkNotNullParameter(completeText, "completeText");
            this.completeText = completeText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getCompleteText() {
            return this.completeText;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Body1) && Intrinsics.m123810e(this.completeText, ((Body1) other).completeText);
        }

        public int hashCode() {
            return this.completeText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Body1(completeText=" + this.completeText + ")";
        }
    }

    /* compiled from: SduiInlineNotification.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/kc0$e;", "", "", "__typename", "Lre/od0;", "sduiNotificationPhrase", "<init>", "(Ljava/lang/String;Lre/od0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/od0;", "()Lre/od0;", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.kc0$e, reason: from toString */
    public static final /* data */ class Body {

        /* renamed from: c */
        public static final int f257941c = 8;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SduiNotificationPhrase sduiNotificationPhrase;

        public Body(@NotNull String __typename, @NotNull SduiNotificationPhrase sduiNotificationPhrase) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(sduiNotificationPhrase, "sduiNotificationPhrase");
            this.__typename = __typename;
            this.sduiNotificationPhrase = sduiNotificationPhrase;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SduiNotificationPhrase getSduiNotificationPhrase() {
            return this.sduiNotificationPhrase;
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
            return Intrinsics.m123810e(this.__typename, body.__typename) && Intrinsics.m123810e(this.sduiNotificationPhrase, body.sduiNotificationPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.sduiNotificationPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "Body(__typename=" + this.__typename + ", sduiNotificationPhrase=" + this.sduiNotificationPhrase + ")";
        }
    }

    /* compiled from: SduiInlineNotification.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0015\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lre/kc0$f;", "", "Lre/kc0$t;", "uri", "Lmd0/xe2;", "target", "", "Lre/kc0$c;", "actions", "<init>", "(Lre/kc0$t;Lmd0/xe2;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lre/kc0$t;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lre/kc0$t;", "b", "Lmd0/xe2;", "()Lmd0/xe2;", "Ljava/util/List;", "()Ljava/util/List;", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.kc0$f, reason: from toString */
    public static final /* data */ class ContainerLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Uri uri;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final xe2 target;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<Action> actions;

        public ContainerLink(Uri uri, xe2 xe2Var, List<Action> list) {
            this.uri = uri;
            this.target = xe2Var;
            this.actions = list;
        }

        /* renamed from: a */
        public final List<Action> m201235a() {
            return this.actions;
        }

        /* renamed from: b, reason: from getter */
        public final xe2 getTarget() {
            return this.target;
        }

        /* renamed from: c, reason: from getter */
        public final Uri getUri() {
            return this.uri;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ContainerLink)) {
                return false;
            }
            ContainerLink containerLink = (ContainerLink) other;
            return Intrinsics.m123810e(this.uri, containerLink.uri) && this.target == containerLink.target && Intrinsics.m123810e(this.actions, containerLink.actions);
        }

        public int hashCode() {
            Uri uri = this.uri;
            int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
            xe2 xe2Var = this.target;
            int iHashCode2 = (iHashCode + (xe2Var == null ? 0 : xe2Var.hashCode())) * 31;
            List<Action> list = this.actions;
            return iHashCode2 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ContainerLink(uri=" + this.uri + ", target=" + this.target + ", actions=" + this.actions + ")";
        }
    }

    /* compiled from: SduiInlineNotification.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lre/kc0$g;", "", "Lre/kc0$i;", IconElement.JSON_PROPERTY_ICON, "", "Lre/kc0$b;", "actions", "<init>", "(Lre/kc0$i;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lre/kc0$i;", "b", "()Lre/kc0$i;", "Ljava/util/List;", "()Ljava/util/List;", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.kc0$g, reason: from toString */
    public static final /* data */ class Dismiss {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon2 icon;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<Action2> actions;

        public Dismiss(@NotNull Icon2 icon, List<Action2> list) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.icon = icon;
            this.actions = list;
        }

        /* renamed from: a */
        public final List<Action2> m201238a() {
            return this.actions;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Icon2 getIcon() {
            return this.icon;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Dismiss)) {
                return false;
            }
            Dismiss dismiss = (Dismiss) other;
            return Intrinsics.m123810e(this.icon, dismiss.icon) && Intrinsics.m123810e(this.actions, dismiss.actions);
        }

        public int hashCode() {
            int iHashCode = this.icon.hashCode() * 31;
            List<Action2> list = this.actions;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        @NotNull
        public String toString() {
            return "Dismiss(icon=" + this.icon + ", actions=" + this.actions + ")";
        }
    }

    /* compiled from: SduiInlineNotification.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/kc0$h;", "", "", "__typename", "Lre/md0;", "sduiNotificationIcon", "<init>", "(Ljava/lang/String;Lre/md0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/md0;", "()Lre/md0;", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.kc0$h, reason: from toString */
    public static final /* data */ class Icon1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SduiNotificationIcon sduiNotificationIcon;

        public Icon1(@NotNull String __typename, @NotNull SduiNotificationIcon sduiNotificationIcon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(sduiNotificationIcon, "sduiNotificationIcon");
            this.__typename = __typename;
            this.sduiNotificationIcon = sduiNotificationIcon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SduiNotificationIcon getSduiNotificationIcon() {
            return this.sduiNotificationIcon;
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
            if (!(other instanceof Icon1)) {
                return false;
            }
            Icon1 icon1 = (Icon1) other;
            return Intrinsics.m123810e(this.__typename, icon1.__typename) && Intrinsics.m123810e(this.sduiNotificationIcon, icon1.sduiNotificationIcon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.sduiNotificationIcon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon1(__typename=" + this.__typename + ", sduiNotificationIcon=" + this.sduiNotificationIcon + ")";
        }
    }

    /* compiled from: SduiInlineNotification.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lre/kc0$i;", "", "", "id", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.kc0$i, reason: from toString */
    public static final /* data */ class Icon2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String description;

        public Icon2(@NotNull String id4, @NotNull String description) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(description, "description");
            this.id = id4;
            this.description = description;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Icon2)) {
                return false;
            }
            Icon2 icon2 = (Icon2) other;
            return Intrinsics.m123810e(this.id, icon2.id) && Intrinsics.m123810e(this.description, icon2.description);
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.description.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon2(id=" + this.id + ", description=" + this.description + ")";
        }
    }

    /* compiled from: SduiInlineNotification.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lre/kc0$j;", "", "", "id", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.kc0$j, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String description;

        public Icon(@NotNull String id4, @NotNull String description) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(description, "description");
            this.id = id4;
            this.description = description;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.id, icon.id) && Intrinsics.m123810e(this.description, icon.description);
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.description.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(id=" + this.id + ", description=" + this.description + ")";
        }
    }

    /* compiled from: SduiInlineNotification.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/kc0$k;", "", "", "__typename", "Lre/od0;", "sduiNotificationPhrase", "<init>", "(Ljava/lang/String;Lre/od0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/od0;", "()Lre/od0;", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.kc0$k, reason: from toString */
    public static final /* data */ class LegalText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SduiNotificationPhrase sduiNotificationPhrase;

        public LegalText(@NotNull String __typename, @NotNull SduiNotificationPhrase sduiNotificationPhrase) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(sduiNotificationPhrase, "sduiNotificationPhrase");
            this.__typename = __typename;
            this.sduiNotificationPhrase = sduiNotificationPhrase;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SduiNotificationPhrase getSduiNotificationPhrase() {
            return this.sduiNotificationPhrase;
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
            if (!(other instanceof LegalText)) {
                return false;
            }
            LegalText legalText = (LegalText) other;
            return Intrinsics.m123810e(this.__typename, legalText.__typename) && Intrinsics.m123810e(this.sduiNotificationPhrase, legalText.sduiNotificationPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.sduiNotificationPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "LegalText(__typename=" + this.__typename + ", sduiNotificationPhrase=" + this.sduiNotificationPhrase + ")";
        }
    }

    /* compiled from: SduiInlineNotification.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u0010R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001b\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001a\u0010#\u001a\u0004\b\u001f\u0010$R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u0018\u0010\u0010¨\u0006%"}, m122960d2 = {"Lre/kc0$l;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lre/kc0$s;", "uri", "id", "", "Lre/kc0$a;", "actions", "Lre/kc0$j;", IconElement.JSON_PROPERTY_ICON, ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "<init>", "(Ljava/lang/String;Lre/kc0$s;Ljava/lang/String;Ljava/util/List;Lre/kc0$j;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Lre/kc0$s;", PhoneLaunchActivity.TAG, "()Lre/kc0$s;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/util/List;", "()Ljava/util/List;", "Lre/kc0$j;", "()Lre/kc0$j;", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.kc0$l, reason: from toString */
    public static final /* data */ class Link {

        /* renamed from: g */
        public static final int f257957g = 8;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Uri1 uri;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String id;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final List<Action1> actions;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Icon icon;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final String accessibilityLabel;

        public Link(@NotNull String text, Uri1 uri1, String str, List<Action1> list, Icon icon, String str2) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.uri = uri1;
            this.id = str;
            this.actions = list;
            this.icon = icon;
            this.accessibilityLabel = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibilityLabel() {
            return this.accessibilityLabel;
        }

        /* renamed from: b */
        public final List<Action1> m201249b() {
            return this.actions;
        }

        /* renamed from: c, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        /* renamed from: d, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Link)) {
                return false;
            }
            Link link = (Link) other;
            return Intrinsics.m123810e(this.text, link.text) && Intrinsics.m123810e(this.uri, link.uri) && Intrinsics.m123810e(this.id, link.id) && Intrinsics.m123810e(this.actions, link.actions) && Intrinsics.m123810e(this.icon, link.icon) && Intrinsics.m123810e(this.accessibilityLabel, link.accessibilityLabel);
        }

        /* renamed from: f, reason: from getter */
        public final Uri1 getUri() {
            return this.uri;
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            Uri1 uri1 = this.uri;
            int iHashCode2 = (iHashCode + (uri1 == null ? 0 : uri1.hashCode())) * 31;
            String str = this.id;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            List<Action1> list = this.actions;
            int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
            Icon icon = this.icon;
            int iHashCode5 = (iHashCode4 + (icon == null ? 0 : icon.hashCode())) * 31;
            String str2 = this.accessibilityLabel;
            return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Link(text=" + this.text + ", uri=" + this.uri + ", id=" + this.id + ", actions=" + this.actions + ", icon=" + this.icon + ", accessibilityLabel=" + this.accessibilityLabel + ")";
        }
    }

    /* compiled from: SduiInlineNotification.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lre/kc0$m;", "", "", "url", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.kc0$m, reason: from toString */
    public static final /* data */ class Logo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String url;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String description;

        public Logo(@NotNull String url, @NotNull String description) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(description, "description");
            this.url = url;
            this.description = description;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Logo)) {
                return false;
            }
            Logo logo = (Logo) other;
            return Intrinsics.m123810e(this.url, logo.url) && Intrinsics.m123810e(this.description, logo.description);
        }

        public int hashCode() {
            return (this.url.hashCode() * 31) + this.description.hashCode();
        }

        @NotNull
        public String toString() {
            return "Logo(url=" + this.url + ", description=" + this.description + ")";
        }
    }

    /* compiled from: SduiInlineNotification.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lre/kc0$n;", "", "Lre/kc0$q;", "title", "", "Lre/kc0$d;", "body", "<init>", "(Lre/kc0$q;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lre/kc0$q;", "b", "()Lre/kc0$q;", "Ljava/util/List;", "()Ljava/util/List;", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.kc0$n, reason: from toString */
    public static final /* data */ class OnNotificationMultiBody {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Title1 title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Body1> body;

        public OnNotificationMultiBody(@NotNull Title1 title, @NotNull List<Body1> body) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(body, "body");
            this.title = title;
            this.body = body;
        }

        @NotNull
        /* renamed from: a */
        public final List<Body1> m201256a() {
            return this.body;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Title1 getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnNotificationMultiBody)) {
                return false;
            }
            OnNotificationMultiBody onNotificationMultiBody = (OnNotificationMultiBody) other;
            return Intrinsics.m123810e(this.title, onNotificationMultiBody.title) && Intrinsics.m123810e(this.body, onNotificationMultiBody.body);
        }

        public int hashCode() {
            return (this.title.hashCode() * 31) + this.body.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnNotificationMultiBody(title=" + this.title + ", body=" + this.body + ")";
        }
    }

    /* compiled from: SduiInlineNotification.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/kc0$o;", "", "", "__typename", "Lre/gd0;", "sduiNotificationAction", "<init>", "(Ljava/lang/String;Lre/gd0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/gd0;", "()Lre/gd0;", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.kc0$o, reason: from toString */
    public static final /* data */ class RevealAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SduiNotificationAction sduiNotificationAction;

        public RevealAction(@NotNull String __typename, @NotNull SduiNotificationAction sduiNotificationAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(sduiNotificationAction, "sduiNotificationAction");
            this.__typename = __typename;
            this.sduiNotificationAction = sduiNotificationAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SduiNotificationAction getSduiNotificationAction() {
            return this.sduiNotificationAction;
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
            return Intrinsics.m123810e(this.__typename, revealAction.__typename) && Intrinsics.m123810e(this.sduiNotificationAction, revealAction.sduiNotificationAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.sduiNotificationAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "RevealAction(__typename=" + this.__typename + ", sduiNotificationAction=" + this.sduiNotificationAction + ")";
        }
    }

    /* compiled from: SduiInlineNotification.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/kc0$p;", "", "", "__typename", "Lre/kc0$n;", "onNotificationMultiBody", "<init>", "(Ljava/lang/String;Lre/kc0$n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/kc0$n;", "()Lre/kc0$n;", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.kc0$p, reason: from toString */
    public static final /* data */ class SubBody {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnNotificationMultiBody onNotificationMultiBody;

        public SubBody(@NotNull String __typename, OnNotificationMultiBody onNotificationMultiBody) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onNotificationMultiBody = onNotificationMultiBody;
        }

        /* renamed from: a, reason: from getter */
        public final OnNotificationMultiBody getOnNotificationMultiBody() {
            return this.onNotificationMultiBody;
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
            if (!(other instanceof SubBody)) {
                return false;
            }
            SubBody subBody = (SubBody) other;
            return Intrinsics.m123810e(this.__typename, subBody.__typename) && Intrinsics.m123810e(this.onNotificationMultiBody, subBody.onNotificationMultiBody);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnNotificationMultiBody onNotificationMultiBody = this.onNotificationMultiBody;
            return iHashCode + (onNotificationMultiBody == null ? 0 : onNotificationMultiBody.hashCode());
        }

        @NotNull
        public String toString() {
            return "SubBody(__typename=" + this.__typename + ", onNotificationMultiBody=" + this.onNotificationMultiBody + ")";
        }
    }

    /* compiled from: SduiInlineNotification.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lre/kc0$q;", "", "", "completeText", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.kc0$q, reason: from toString */
    public static final /* data */ class Title1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String completeText;

        public Title1(@NotNull String completeText) {
            Intrinsics.checkNotNullParameter(completeText, "completeText");
            this.completeText = completeText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getCompleteText() {
            return this.completeText;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Title1) && Intrinsics.m123810e(this.completeText, ((Title1) other).completeText);
        }

        public int hashCode() {
            return this.completeText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Title1(completeText=" + this.completeText + ")";
        }
    }

    /* compiled from: SduiInlineNotification.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/kc0$r;", "", "", "__typename", "Lre/od0;", "sduiNotificationPhrase", "<init>", "(Ljava/lang/String;Lre/od0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/od0;", "()Lre/od0;", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.kc0$r, reason: from toString */
    public static final /* data */ class Title {

        /* renamed from: c */
        public static final int f257973c = 8;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SduiNotificationPhrase sduiNotificationPhrase;

        public Title(@NotNull String __typename, @NotNull SduiNotificationPhrase sduiNotificationPhrase) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(sduiNotificationPhrase, "sduiNotificationPhrase");
            this.__typename = __typename;
            this.sduiNotificationPhrase = sduiNotificationPhrase;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SduiNotificationPhrase getSduiNotificationPhrase() {
            return this.sduiNotificationPhrase;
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
            return Intrinsics.m123810e(this.__typename, title.__typename) && Intrinsics.m123810e(this.sduiNotificationPhrase, title.sduiNotificationPhrase);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.sduiNotificationPhrase.hashCode();
        }

        @NotNull
        public String toString() {
            return "Title(__typename=" + this.__typename + ", sduiNotificationPhrase=" + this.sduiNotificationPhrase + ")";
        }
    }

    /* compiled from: SduiInlineNotification.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lre/kc0$s;", "", "", "value", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.kc0$s, reason: from toString */
    public static final /* data */ class Uri1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public Uri1(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Uri1) && Intrinsics.m123810e(this.value, ((Uri1) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "Uri1(value=" + this.value + ")";
        }
    }

    /* compiled from: SduiInlineNotification.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/kc0$t;", "", "", "__typename", "Lke/p4;", "uri", "<init>", "(Ljava/lang/String;Lke/p4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/p4;", "()Lke/p4;", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.kc0$t, reason: from toString */
    public static final /* data */ class Uri {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ke.Uri uri;

        public Uri(@NotNull String __typename, @NotNull ke.Uri uri) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.__typename = __typename;
            this.uri = uri;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ke.Uri getUri() {
            return this.uri;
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
            if (!(other instanceof Uri)) {
                return false;
            }
            Uri uri = (Uri) other;
            return Intrinsics.m123810e(this.__typename, uri.__typename) && Intrinsics.m123810e(this.uri, uri.uri);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uri.hashCode();
        }

        @NotNull
        public String toString() {
            return "Uri(__typename=" + this.__typename + ", uri=" + this.uri + ")";
        }
    }

    public SduiInlineNotification(@NotNull sf2 type, Title title, List<Body> list, List<SubBody> list2, ContainerLink containerLink, List<Link> list3, List<RevealAction> list4, Icon1 icon1, LegalText legalText, Logo logo, Dismiss dismiss, @NotNull pe2 animationType) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(animationType, "animationType");
        this.type = type;
        this.title = title;
        this.body = list;
        this.subBody = list2;
        this.containerLink = containerLink;
        this.links = list3;
        this.revealActions = list4;
        this.icon = icon1;
        this.legalText = legalText;
        this.logo = logo;
        this.dismiss = dismiss;
        this.animationType = animationType;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final pe2 getAnimationType() {
        return this.animationType;
    }

    /* renamed from: b */
    public final List<Body> m201215b() {
        return this.body;
    }

    /* renamed from: c, reason: from getter */
    public final ContainerLink getContainerLink() {
        return this.containerLink;
    }

    /* renamed from: d, reason: from getter */
    public final Dismiss getDismiss() {
        return this.dismiss;
    }

    /* renamed from: e, reason: from getter */
    public final Icon1 getIcon() {
        return this.icon;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SduiInlineNotification)) {
            return false;
        }
        SduiInlineNotification sduiInlineNotification = (SduiInlineNotification) other;
        return this.type == sduiInlineNotification.type && Intrinsics.m123810e(this.title, sduiInlineNotification.title) && Intrinsics.m123810e(this.body, sduiInlineNotification.body) && Intrinsics.m123810e(this.subBody, sduiInlineNotification.subBody) && Intrinsics.m123810e(this.containerLink, sduiInlineNotification.containerLink) && Intrinsics.m123810e(this.links, sduiInlineNotification.links) && Intrinsics.m123810e(this.revealActions, sduiInlineNotification.revealActions) && Intrinsics.m123810e(this.icon, sduiInlineNotification.icon) && Intrinsics.m123810e(this.legalText, sduiInlineNotification.legalText) && Intrinsics.m123810e(this.logo, sduiInlineNotification.logo) && Intrinsics.m123810e(this.dismiss, sduiInlineNotification.dismiss) && this.animationType == sduiInlineNotification.animationType;
    }

    /* renamed from: f, reason: from getter */
    public final LegalText getLegalText() {
        return this.legalText;
    }

    /* renamed from: g */
    public final List<Link> m201220g() {
        return this.links;
    }

    /* renamed from: h, reason: from getter */
    public final Logo getLogo() {
        return this.logo;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        Title title = this.title;
        int iHashCode2 = (iHashCode + (title == null ? 0 : title.hashCode())) * 31;
        List<Body> list = this.body;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<SubBody> list2 = this.subBody;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        ContainerLink containerLink = this.containerLink;
        int iHashCode5 = (iHashCode4 + (containerLink == null ? 0 : containerLink.hashCode())) * 31;
        List<Link> list3 = this.links;
        int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<RevealAction> list4 = this.revealActions;
        int iHashCode7 = (iHashCode6 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Icon1 icon1 = this.icon;
        int iHashCode8 = (iHashCode7 + (icon1 == null ? 0 : icon1.hashCode())) * 31;
        LegalText legalText = this.legalText;
        int iHashCode9 = (iHashCode8 + (legalText == null ? 0 : legalText.hashCode())) * 31;
        Logo logo = this.logo;
        int iHashCode10 = (iHashCode9 + (logo == null ? 0 : logo.hashCode())) * 31;
        Dismiss dismiss = this.dismiss;
        return ((iHashCode10 + (dismiss != null ? dismiss.hashCode() : 0)) * 31) + this.animationType.hashCode();
    }

    /* renamed from: i */
    public final List<RevealAction> m201222i() {
        return this.revealActions;
    }

    /* renamed from: j */
    public final List<SubBody> m201223j() {
        return this.subBody;
    }

    /* renamed from: k, reason: from getter */
    public final Title getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final sf2 getType() {
        return this.type;
    }

    @NotNull
    public String toString() {
        return "SduiInlineNotification(type=" + this.type + ", title=" + this.title + ", body=" + this.body + ", subBody=" + this.subBody + ", containerLink=" + this.containerLink + ", links=" + this.links + ", revealActions=" + this.revealActions + ", icon=" + this.icon + ", legalText=" + this.legalText + ", logo=" + this.logo + ", dismiss=" + this.dismiss + ", animationType=" + this.animationType + ")";
    }
}
