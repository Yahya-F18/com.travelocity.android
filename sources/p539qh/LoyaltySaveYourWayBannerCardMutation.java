package p539qh;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.io.IOException;
import java.util.List;
import ke.UiBanner;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p575rh.C65428m;
import p575rh.C65435t;
import p642uh.C75625b;
import qa.InterfaceC62145g;

/* compiled from: LoyaltySaveYourWayBannerCardMutation.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\b(/012+,&B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001e\u0010\rJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010*\u001a\u0004\b&\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b+\u0010*\u001a\u0004\b+\u0010\rR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.¨\u00063"}, m122960d2 = {"Lqh/b;", "Lma/q0;", "Lqh/b$b;", "Lmd0/u40;", "context", "", "checkoutSessionId", "financialAdjustmentId", "", "isSaveYourWayApplied", "<init>", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Z)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Z", "()Z", "e", "h", PhoneLaunchActivity.TAG, "g", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qh.b, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class LoyaltySaveYourWayBannerCardMutation implements InterfaceC46494q0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f248474f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String checkoutSessionId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String financialAdjustmentId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean isSaveYourWayApplied;

    /* compiled from: LoyaltySaveYourWayBannerCardMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lqh/b$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qh.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m194358a() {
            return "mutation loyaltySaveYourWayBannerCardMutation($context: ContextInput!, $checkoutSessionId: String!, $financialAdjustmentId: String!, $isSaveYourWayApplied: Boolean!) { loyaltySaveYourWayBannerCardMutation(context: $context, checkoutSessionId: $checkoutSessionId, financialAdjustmentId: $financialAdjustmentId, isSaveApplied: $isSaveYourWayApplied) { financialAdjustmentId success uiSignals { payload { signalDetails { description reasonUrn summary } publisherModule signalUrn } topic } egdsToast { __typename ...egdsToast } errorBanner { __typename ...uiBanner } } }  fragment egdsToast on EGDSToast { text }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment uiBanner on UIBanner { actions { __typename ...uiLinkAction } egdsElementId heading fullWidth icon { __typename ...icon } message theme }";
        }

        public Companion() {
        }
    }

    /* compiled from: LoyaltySaveYourWayBannerCardMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lqh/b$b;", "Lma/q0$a;", "Lqh/b$e;", "loyaltySaveYourWayBannerCardMutation", "<init>", "(Lqh/b$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lqh/b$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lqh/b$e;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qh.b$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final LoyaltySaveYourWayBannerCardMutation loyaltySaveYourWayBannerCardMutation;

        public Data(LoyaltySaveYourWayBannerCardMutation loyaltySaveYourWayBannerCardMutation) {
            this.loyaltySaveYourWayBannerCardMutation = loyaltySaveYourWayBannerCardMutation;
        }

        /* renamed from: a, reason: from getter */
        public final LoyaltySaveYourWayBannerCardMutation getLoyaltySaveYourWayBannerCardMutation() {
            return this.loyaltySaveYourWayBannerCardMutation;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.loyaltySaveYourWayBannerCardMutation, ((Data) other).loyaltySaveYourWayBannerCardMutation);
        }

        public int hashCode() {
            LoyaltySaveYourWayBannerCardMutation loyaltySaveYourWayBannerCardMutation = this.loyaltySaveYourWayBannerCardMutation;
            if (loyaltySaveYourWayBannerCardMutation == null) {
                return 0;
            }
            return loyaltySaveYourWayBannerCardMutation.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(loyaltySaveYourWayBannerCardMutation=" + this.loyaltySaveYourWayBannerCardMutation + ")";
        }
    }

    /* compiled from: LoyaltySaveYourWayBannerCardMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqh/b$c;", "", "", "__typename", "Lge/ua;", "egdsToast", "<init>", "(Ljava/lang/String;Lge/ua;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/ua;", "()Lge/ua;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qh.b$c, reason: from toString */
    public static final /* data */ class EgdsToast {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ge.EgdsToast egdsToast;

        public EgdsToast(@NotNull String __typename, @NotNull ge.EgdsToast egdsToast) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsToast, "egdsToast");
            this.__typename = __typename;
            this.egdsToast = egdsToast;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ge.EgdsToast getEgdsToast() {
            return this.egdsToast;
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
            if (!(other instanceof EgdsToast)) {
                return false;
            }
            EgdsToast egdsToast = (EgdsToast) other;
            return Intrinsics.m123810e(this.__typename, egdsToast.__typename) && Intrinsics.m123810e(this.egdsToast, egdsToast.egdsToast);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsToast.hashCode();
        }

        @NotNull
        public String toString() {
            return "EgdsToast(__typename=" + this.__typename + ", egdsToast=" + this.egdsToast + ")";
        }
    }

    /* compiled from: LoyaltySaveYourWayBannerCardMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqh/b$d;", "", "", "__typename", "Lke/h3;", "uiBanner", "<init>", "(Ljava/lang/String;Lke/h3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/h3;", "()Lke/h3;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qh.b$d, reason: from toString */
    public static final /* data */ class ErrorBanner {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiBanner uiBanner;

        public ErrorBanner(@NotNull String __typename, @NotNull UiBanner uiBanner) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uiBanner, "uiBanner");
            this.__typename = __typename;
            this.uiBanner = uiBanner;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UiBanner getUiBanner() {
            return this.uiBanner;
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
            if (!(other instanceof ErrorBanner)) {
                return false;
            }
            ErrorBanner errorBanner = (ErrorBanner) other;
            return Intrinsics.m123810e(this.__typename, errorBanner.__typename) && Intrinsics.m123810e(this.uiBanner, errorBanner.uiBanner);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uiBanner.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorBanner(__typename=" + this.__typename + ", uiBanner=" + this.uiBanner + ")";
        }
    }

    /* compiled from: LoyaltySaveYourWayBannerCardMutation.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b\u0017\u0010\"R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010#\u001a\u0004\b\u001a\u0010$¨\u0006%"}, m122960d2 = {"Lqh/b$e;", "", "", "financialAdjustmentId", "", "success", "", "Lqh/b$h;", "uiSignals", "Lqh/b$c;", "egdsToast", "Lqh/b$d;", "errorBanner", "<init>", "(Ljava/lang/String;ZLjava/util/List;Lqh/b$c;Lqh/b$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Z", "d", "()Z", "Ljava/util/List;", "e", "()Ljava/util/List;", "Lqh/b$c;", "()Lqh/b$c;", "Lqh/b$d;", "()Lqh/b$d;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qh.b$e, reason: from toString */
    public static final /* data */ class LoyaltySaveYourWayBannerCardMutation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String financialAdjustmentId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean success;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<UiSignal> uiSignals;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final EgdsToast egdsToast;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final ErrorBanner errorBanner;

        public LoyaltySaveYourWayBannerCardMutation(String str, boolean z14, @NotNull List<UiSignal> uiSignals, EgdsToast egdsToast, ErrorBanner errorBanner) {
            Intrinsics.checkNotNullParameter(uiSignals, "uiSignals");
            this.financialAdjustmentId = str;
            this.success = z14;
            this.uiSignals = uiSignals;
            this.egdsToast = egdsToast;
            this.errorBanner = errorBanner;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsToast getEgdsToast() {
            return this.egdsToast;
        }

        /* renamed from: b, reason: from getter */
        public final ErrorBanner getErrorBanner() {
            return this.errorBanner;
        }

        /* renamed from: c, reason: from getter */
        public final String getFinancialAdjustmentId() {
            return this.financialAdjustmentId;
        }

        /* renamed from: d, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        @NotNull
        /* renamed from: e */
        public final List<UiSignal> m194368e() {
            return this.uiSignals;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoyaltySaveYourWayBannerCardMutation)) {
                return false;
            }
            LoyaltySaveYourWayBannerCardMutation loyaltySaveYourWayBannerCardMutation = (LoyaltySaveYourWayBannerCardMutation) other;
            return Intrinsics.m123810e(this.financialAdjustmentId, loyaltySaveYourWayBannerCardMutation.financialAdjustmentId) && this.success == loyaltySaveYourWayBannerCardMutation.success && Intrinsics.m123810e(this.uiSignals, loyaltySaveYourWayBannerCardMutation.uiSignals) && Intrinsics.m123810e(this.egdsToast, loyaltySaveYourWayBannerCardMutation.egdsToast) && Intrinsics.m123810e(this.errorBanner, loyaltySaveYourWayBannerCardMutation.errorBanner);
        }

        public int hashCode() {
            String str = this.financialAdjustmentId;
            int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.success)) * 31) + this.uiSignals.hashCode()) * 31;
            EgdsToast egdsToast = this.egdsToast;
            int iHashCode2 = (iHashCode + (egdsToast == null ? 0 : egdsToast.hashCode())) * 31;
            ErrorBanner errorBanner = this.errorBanner;
            return iHashCode2 + (errorBanner != null ? errorBanner.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LoyaltySaveYourWayBannerCardMutation(financialAdjustmentId=" + this.financialAdjustmentId + ", success=" + this.success + ", uiSignals=" + this.uiSignals + ", egdsToast=" + this.egdsToast + ", errorBanner=" + this.errorBanner + ")";
        }
    }

    /* compiled from: LoyaltySaveYourWayBannerCardMutation.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u0019"}, m122960d2 = {"Lqh/b$f;", "", "", "Lqh/b$g;", "signalDetails", "", "publisherModule", "signalUrn", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qh.b$f, reason: from toString */
    public static final /* data */ class Payload {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<SignalDetail> signalDetails;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String publisherModule;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String signalUrn;

        public Payload(List<SignalDetail> list, @NotNull String publisherModule, @NotNull String signalUrn) {
            Intrinsics.checkNotNullParameter(publisherModule, "publisherModule");
            Intrinsics.checkNotNullParameter(signalUrn, "signalUrn");
            this.signalDetails = list;
            this.publisherModule = publisherModule;
            this.signalUrn = signalUrn;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getPublisherModule() {
            return this.publisherModule;
        }

        /* renamed from: b */
        public final List<SignalDetail> m194370b() {
            return this.signalDetails;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getSignalUrn() {
            return this.signalUrn;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Payload)) {
                return false;
            }
            Payload payload = (Payload) other;
            return Intrinsics.m123810e(this.signalDetails, payload.signalDetails) && Intrinsics.m123810e(this.publisherModule, payload.publisherModule) && Intrinsics.m123810e(this.signalUrn, payload.signalUrn);
        }

        public int hashCode() {
            List<SignalDetail> list = this.signalDetails;
            return ((((list == null ? 0 : list.hashCode()) * 31) + this.publisherModule.hashCode()) * 31) + this.signalUrn.hashCode();
        }

        @NotNull
        public String toString() {
            return "Payload(signalDetails=" + this.signalDetails + ", publisherModule=" + this.publisherModule + ", signalUrn=" + this.signalUrn + ")";
        }
    }

    /* compiled from: LoyaltySaveYourWayBannerCardMutation.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lqh/b$g;", "", "", "description", "reasonUrn", OTUXParamsKeys.OT_UX_SUMMARY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qh.b$g, reason: from toString */
    public static final /* data */ class SignalDetail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String description;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String reasonUrn;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String summary;

        public SignalDetail(String str, @NotNull String reasonUrn, String str2) {
            Intrinsics.checkNotNullParameter(reasonUrn, "reasonUrn");
            this.description = str;
            this.reasonUrn = reasonUrn;
            this.summary = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getReasonUrn() {
            return this.reasonUrn;
        }

        /* renamed from: c, reason: from getter */
        public final String getSummary() {
            return this.summary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SignalDetail)) {
                return false;
            }
            SignalDetail signalDetail = (SignalDetail) other;
            return Intrinsics.m123810e(this.description, signalDetail.description) && Intrinsics.m123810e(this.reasonUrn, signalDetail.reasonUrn) && Intrinsics.m123810e(this.summary, signalDetail.summary);
        }

        public int hashCode() {
            String str = this.description;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.reasonUrn.hashCode()) * 31;
            String str2 = this.summary;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SignalDetail(description=" + this.description + ", reasonUrn=" + this.reasonUrn + ", summary=" + this.summary + ")";
        }
    }

    /* compiled from: LoyaltySaveYourWayBannerCardMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lqh/b$h;", "", "Lqh/b$f;", "payload", "", "topic", "<init>", "(Lqh/b$f;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lqh/b$f;", "()Lqh/b$f;", "b", "Ljava/lang/String;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qh.b$h, reason: from toString */
    public static final /* data */ class UiSignal {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Payload payload;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String topic;

        public UiSignal(@NotNull Payload payload, @NotNull String topic) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            Intrinsics.checkNotNullParameter(topic, "topic");
            this.payload = payload;
            this.topic = topic;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Payload getPayload() {
            return this.payload;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getTopic() {
            return this.topic;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UiSignal)) {
                return false;
            }
            UiSignal uiSignal = (UiSignal) other;
            return Intrinsics.m123810e(this.payload, uiSignal.payload) && Intrinsics.m123810e(this.topic, uiSignal.topic);
        }

        public int hashCode() {
            return (this.payload.hashCode() * 31) + this.topic.hashCode();
        }

        @NotNull
        public String toString() {
            return "UiSignal(payload=" + this.payload + ", topic=" + this.topic + ")";
        }
    }

    public LoyaltySaveYourWayBannerCardMutation(@NotNull ContextInput context, @NotNull String checkoutSessionId, @NotNull String financialAdjustmentId, boolean z14) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(financialAdjustmentId, "financialAdjustmentId");
        this.context = context;
        this.checkoutSessionId = checkoutSessionId;
        this.financialAdjustmentId = financialAdjustmentId;
        this.isSaveYourWayApplied = z14;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCheckoutSessionId() {
        return this.checkoutSessionId;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C65428m.f262245a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getFinancialAdjustmentId() {
        return this.financialAdjustmentId;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsSaveYourWayApplied() {
        return this.isSaveYourWayApplied;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m194358a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoyaltySaveYourWayBannerCardMutation)) {
            return false;
        }
        LoyaltySaveYourWayBannerCardMutation loyaltySaveYourWayBannerCardMutation = (LoyaltySaveYourWayBannerCardMutation) other;
        return Intrinsics.m123810e(this.context, loyaltySaveYourWayBannerCardMutation.context) && Intrinsics.m123810e(this.checkoutSessionId, loyaltySaveYourWayBannerCardMutation.checkoutSessionId) && Intrinsics.m123810e(this.financialAdjustmentId, loyaltySaveYourWayBannerCardMutation.financialAdjustmentId) && this.isSaveYourWayApplied == loyaltySaveYourWayBannerCardMutation.isSaveYourWayApplied;
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.checkoutSessionId.hashCode()) * 31) + this.financialAdjustmentId.hashCode()) * 31) + Boolean.hashCode(this.isSaveYourWayApplied);
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "d2e9dc63673becb09d94fc9d2335e554654f95e0da451dd46345487c83bb49a3";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "loyaltySaveYourWayBannerCardMutation";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C75625b.f306359a.m236964a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C65435t.f262266a.m204703a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "LoyaltySaveYourWayBannerCardMutation(context=" + this.context + ", checkoutSessionId=" + this.checkoutSessionId + ", financialAdjustmentId=" + this.financialAdjustmentId + ", isSaveYourWayApplied=" + this.isSaveYourWayApplied + ")";
    }
}
