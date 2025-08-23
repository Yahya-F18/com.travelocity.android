package p353jl;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.TriviaSubmitRequestInput;
import md0.sd2;
import nl.C55395j;
import org.jetbrains.annotations.NotNull;
import p383kl.C40705h1;
import p383kl.C40723n1;
import p410ll.AppGrowthButton;
import p410ll.AppGrowthImageFragment;
import p410ll.ErrorDialog;
import qa.InterfaceC62145g;

/* compiled from: TriviaSubmitMutation.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\t,-%./(01+B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u00062"}, m122960d2 = {"Ljl/j;", "Lma/q0;", "Ljl/j$d;", "Lmd0/u40;", "context", "Lmd0/gq4;", ReqResponseLog.KEY_REQUEST, "<init>", "(Lmd0/u40;Lmd0/gq4;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/gq4;", "()Lmd0/gq4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "i", "e", "h", PhoneLaunchActivity.TAG, "g", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jl.j, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class TriviaSubmitMutation implements InterfaceC46494q0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f142300d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final TriviaSubmitRequestInput request;

    /* compiled from: TriviaSubmitMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljl/j$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jl.j$a, reason: from toString */
    public static final /* data */ class ClientSideAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ke.ClientSideAnalytics clientSideAnalytics;

        public ClientSideAnalytics(@NotNull String __typename, @NotNull ke.ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ke.ClientSideAnalytics getClientSideAnalytics() {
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
            if (!(other instanceof ClientSideAnalytics)) {
                return false;
            }
            ClientSideAnalytics clientSideAnalytics = (ClientSideAnalytics) other;
            return Intrinsics.m123810e(this.__typename, clientSideAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, clientSideAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClientSideAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: TriviaSubmitMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljl/j$b;", "", "", "__typename", "Lll/w1;", "errorDialog", "<init>", "(Ljava/lang/String;Lll/w1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lll/w1;", "()Lll/w1;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jl.j$b, reason: from toString */
    public static final /* data */ class ClientSideErrorDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ErrorDialog errorDialog;

        public ClientSideErrorDialog(@NotNull String __typename, @NotNull ErrorDialog errorDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(errorDialog, "errorDialog");
            this.__typename = __typename;
            this.errorDialog = errorDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ErrorDialog getErrorDialog() {
            return this.errorDialog;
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
            if (!(other instanceof ClientSideErrorDialog)) {
                return false;
            }
            ClientSideErrorDialog clientSideErrorDialog = (ClientSideErrorDialog) other;
            return Intrinsics.m123810e(this.__typename, clientSideErrorDialog.__typename) && Intrinsics.m123810e(this.errorDialog, clientSideErrorDialog.errorDialog);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.errorDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClientSideErrorDialog(__typename=" + this.__typename + ", errorDialog=" + this.errorDialog + ")";
        }
    }

    /* compiled from: TriviaSubmitMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ljl/j$c;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jl.j$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m110831a() {
            return "mutation TriviaSubmitMutation($context: ContextInput!, $request: TriviaSubmitRequestInput!) { triviaSubmit(context: $context, request: $request) { clientSideAnalytics { __typename ...clientSideAnalytics } logo { __typename ...AppGrowthImageFragment } heading subheading description serverSideErrorDialog { __typename ...ErrorDialog } clientSideErrorDialog { __typename ...ErrorDialog } primaryButton { __typename ...AppGrowthButton } secondaryButton { __typename ...AppGrowthButton } } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment AppGrowthImageFragment on AppGrowthMediaItem { alt media { __typename ... on Image { description url } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment ErrorDialog on AppGrowthDialog { closeAnalytics { referrerId } header { heading { accessibility egdsElementId text } subheading } details { listItems { text } } footer { buttons { __typename ...egdsButton } } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment AppGrowthUIAction on AppGrowthUIAction { uiActionType campaignId actionId triviaId deeplink { __typename ...uiLinkAction } shareText clientSideAnalytics { __typename ...clientSideAnalytics } }  fragment AppGrowthButton on AppGrowthButton { primary accessibility analytics { __typename ...clientSideAnalytics } action { __typename ...uiLinkAction } uiAction { __typename ...AppGrowthUIAction } style }";
        }

        public Companion() {
        }
    }

    /* compiled from: TriviaSubmitMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ljl/j$d;", "Lma/q0$a;", "Ljl/j$i;", "triviaSubmit", "<init>", "(Ljl/j$i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljl/j$i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljl/j$i;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jl.j$d, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final TriviaSubmit triviaSubmit;

        public Data(@NotNull TriviaSubmit triviaSubmit) {
            Intrinsics.checkNotNullParameter(triviaSubmit, "triviaSubmit");
            this.triviaSubmit = triviaSubmit;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TriviaSubmit getTriviaSubmit() {
            return this.triviaSubmit;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.triviaSubmit, ((Data) other).triviaSubmit);
        }

        public int hashCode() {
            return this.triviaSubmit.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(triviaSubmit=" + this.triviaSubmit + ")";
        }
    }

    /* compiled from: TriviaSubmitMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljl/j$e;", "", "", "__typename", "Lll/f;", "appGrowthImageFragment", "<init>", "(Ljava/lang/String;Lll/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lll/f;", "()Lll/f;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jl.j$e, reason: from toString */
    public static final /* data */ class Logo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AppGrowthImageFragment appGrowthImageFragment;

        public Logo(@NotNull String __typename, @NotNull AppGrowthImageFragment appGrowthImageFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(appGrowthImageFragment, "appGrowthImageFragment");
            this.__typename = __typename;
            this.appGrowthImageFragment = appGrowthImageFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AppGrowthImageFragment getAppGrowthImageFragment() {
            return this.appGrowthImageFragment;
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
            if (!(other instanceof Logo)) {
                return false;
            }
            Logo logo = (Logo) other;
            return Intrinsics.m123810e(this.__typename, logo.__typename) && Intrinsics.m123810e(this.appGrowthImageFragment, logo.appGrowthImageFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.appGrowthImageFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Logo(__typename=" + this.__typename + ", appGrowthImageFragment=" + this.appGrowthImageFragment + ")";
        }
    }

    /* compiled from: TriviaSubmitMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljl/j$f;", "", "", "__typename", "Lll/a;", "appGrowthButton", "<init>", "(Ljava/lang/String;Lll/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lll/a;", "()Lll/a;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jl.j$f, reason: from toString */
    public static final /* data */ class PrimaryButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AppGrowthButton appGrowthButton;

        public PrimaryButton(@NotNull String __typename, @NotNull AppGrowthButton appGrowthButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(appGrowthButton, "appGrowthButton");
            this.__typename = __typename;
            this.appGrowthButton = appGrowthButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AppGrowthButton getAppGrowthButton() {
            return this.appGrowthButton;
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
            if (!(other instanceof PrimaryButton)) {
                return false;
            }
            PrimaryButton primaryButton = (PrimaryButton) other;
            return Intrinsics.m123810e(this.__typename, primaryButton.__typename) && Intrinsics.m123810e(this.appGrowthButton, primaryButton.appGrowthButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.appGrowthButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrimaryButton(__typename=" + this.__typename + ", appGrowthButton=" + this.appGrowthButton + ")";
        }
    }

    /* compiled from: TriviaSubmitMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljl/j$g;", "", "", "__typename", "Lll/a;", "appGrowthButton", "<init>", "(Ljava/lang/String;Lll/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lll/a;", "()Lll/a;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jl.j$g, reason: from toString */
    public static final /* data */ class SecondaryButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AppGrowthButton appGrowthButton;

        public SecondaryButton(@NotNull String __typename, @NotNull AppGrowthButton appGrowthButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(appGrowthButton, "appGrowthButton");
            this.__typename = __typename;
            this.appGrowthButton = appGrowthButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AppGrowthButton getAppGrowthButton() {
            return this.appGrowthButton;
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
            if (!(other instanceof SecondaryButton)) {
                return false;
            }
            SecondaryButton secondaryButton = (SecondaryButton) other;
            return Intrinsics.m123810e(this.__typename, secondaryButton.__typename) && Intrinsics.m123810e(this.appGrowthButton, secondaryButton.appGrowthButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.appGrowthButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "SecondaryButton(__typename=" + this.__typename + ", appGrowthButton=" + this.appGrowthButton + ")";
        }
    }

    /* compiled from: TriviaSubmitMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljl/j$h;", "", "", "__typename", "Lll/w1;", "errorDialog", "<init>", "(Ljava/lang/String;Lll/w1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lll/w1;", "()Lll/w1;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jl.j$h, reason: from toString */
    public static final /* data */ class ServerSideErrorDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ErrorDialog errorDialog;

        public ServerSideErrorDialog(@NotNull String __typename, @NotNull ErrorDialog errorDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(errorDialog, "errorDialog");
            this.__typename = __typename;
            this.errorDialog = errorDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ErrorDialog getErrorDialog() {
            return this.errorDialog;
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
            if (!(other instanceof ServerSideErrorDialog)) {
                return false;
            }
            ServerSideErrorDialog serverSideErrorDialog = (ServerSideErrorDialog) other;
            return Intrinsics.m123810e(this.__typename, serverSideErrorDialog.__typename) && Intrinsics.m123810e(this.errorDialog, serverSideErrorDialog.errorDialog);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.errorDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "ServerSideErrorDialog(__typename=" + this.__typename + ", errorDialog=" + this.errorDialog + ")";
        }
    }

    /* compiled from: TriviaSubmitMutation.kt */
    @Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b&\u0010%\u001a\u0004\b'\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010%\u001a\u0004\b$\u0010\u0015R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b \u0010.R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b*\u0010/\u001a\u0004\b(\u00100R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b'\u00101\u001a\u0004\b,\u00102¨\u00063"}, m122960d2 = {"Ljl/j$i;", "", "Ljl/j$a;", "clientSideAnalytics", "Ljl/j$e;", "logo", "", "heading", "subheading", "description", "Ljl/j$h;", "serverSideErrorDialog", "Ljl/j$b;", "clientSideErrorDialog", "Ljl/j$f;", "primaryButton", "Ljl/j$g;", "secondaryButton", "<init>", "(Ljl/j$a;Ljl/j$e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljl/j$h;Ljl/j$b;Ljl/j$f;Ljl/j$g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljl/j$a;", "()Ljl/j$a;", "b", "Ljl/j$e;", "e", "()Ljl/j$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "i", PhoneLaunchActivity.TAG, "Ljl/j$h;", "h", "()Ljl/j$h;", "g", "Ljl/j$b;", "()Ljl/j$b;", "Ljl/j$f;", "()Ljl/j$f;", "Ljl/j$g;", "()Ljl/j$g;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jl.j$i, reason: from toString */
    public static final /* data */ class TriviaSubmit {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Logo logo;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String heading;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String subheading;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String description;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final ServerSideErrorDialog serverSideErrorDialog;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideErrorDialog clientSideErrorDialog;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final PrimaryButton primaryButton;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final SecondaryButton secondaryButton;

        public TriviaSubmit(@NotNull ClientSideAnalytics clientSideAnalytics, @NotNull Logo logo, String str, String str2, String str3, ServerSideErrorDialog serverSideErrorDialog, @NotNull ClientSideErrorDialog clientSideErrorDialog, PrimaryButton primaryButton, SecondaryButton secondaryButton) {
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            Intrinsics.checkNotNullParameter(logo, "logo");
            Intrinsics.checkNotNullParameter(clientSideErrorDialog, "clientSideErrorDialog");
            this.clientSideAnalytics = clientSideAnalytics;
            this.logo = logo;
            this.heading = str;
            this.subheading = str2;
            this.description = str3;
            this.serverSideErrorDialog = serverSideErrorDialog;
            this.clientSideErrorDialog = clientSideErrorDialog;
            this.primaryButton = primaryButton;
            this.secondaryButton = secondaryButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ClientSideErrorDialog getClientSideErrorDialog() {
            return this.clientSideErrorDialog;
        }

        /* renamed from: c, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* renamed from: d, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final Logo getLogo() {
            return this.logo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TriviaSubmit)) {
                return false;
            }
            TriviaSubmit triviaSubmit = (TriviaSubmit) other;
            return Intrinsics.m123810e(this.clientSideAnalytics, triviaSubmit.clientSideAnalytics) && Intrinsics.m123810e(this.logo, triviaSubmit.logo) && Intrinsics.m123810e(this.heading, triviaSubmit.heading) && Intrinsics.m123810e(this.subheading, triviaSubmit.subheading) && Intrinsics.m123810e(this.description, triviaSubmit.description) && Intrinsics.m123810e(this.serverSideErrorDialog, triviaSubmit.serverSideErrorDialog) && Intrinsics.m123810e(this.clientSideErrorDialog, triviaSubmit.clientSideErrorDialog) && Intrinsics.m123810e(this.primaryButton, triviaSubmit.primaryButton) && Intrinsics.m123810e(this.secondaryButton, triviaSubmit.secondaryButton);
        }

        /* renamed from: f, reason: from getter */
        public final PrimaryButton getPrimaryButton() {
            return this.primaryButton;
        }

        /* renamed from: g, reason: from getter */
        public final SecondaryButton getSecondaryButton() {
            return this.secondaryButton;
        }

        /* renamed from: h, reason: from getter */
        public final ServerSideErrorDialog getServerSideErrorDialog() {
            return this.serverSideErrorDialog;
        }

        public int hashCode() {
            int iHashCode = ((this.clientSideAnalytics.hashCode() * 31) + this.logo.hashCode()) * 31;
            String str = this.heading;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.subheading;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.description;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            ServerSideErrorDialog serverSideErrorDialog = this.serverSideErrorDialog;
            int iHashCode5 = (((iHashCode4 + (serverSideErrorDialog == null ? 0 : serverSideErrorDialog.hashCode())) * 31) + this.clientSideErrorDialog.hashCode()) * 31;
            PrimaryButton primaryButton = this.primaryButton;
            int iHashCode6 = (iHashCode5 + (primaryButton == null ? 0 : primaryButton.hashCode())) * 31;
            SecondaryButton secondaryButton = this.secondaryButton;
            return iHashCode6 + (secondaryButton != null ? secondaryButton.hashCode() : 0);
        }

        /* renamed from: i, reason: from getter */
        public final String getSubheading() {
            return this.subheading;
        }

        @NotNull
        public String toString() {
            return "TriviaSubmit(clientSideAnalytics=" + this.clientSideAnalytics + ", logo=" + this.logo + ", heading=" + this.heading + ", subheading=" + this.subheading + ", description=" + this.description + ", serverSideErrorDialog=" + this.serverSideErrorDialog + ", clientSideErrorDialog=" + this.clientSideErrorDialog + ", primaryButton=" + this.primaryButton + ", secondaryButton=" + this.secondaryButton + ")";
        }
    }

    public TriviaSubmitMutation(@NotNull ContextInput context, @NotNull TriviaSubmitRequestInput request) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        this.context = context;
        this.request = request;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C40705h1.f158373a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final TriviaSubmitRequestInput getRequest() {
        return this.request;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m110831a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TriviaSubmitMutation)) {
            return false;
        }
        TriviaSubmitMutation triviaSubmitMutation = (TriviaSubmitMutation) other;
        return Intrinsics.m123810e(this.context, triviaSubmitMutation.context) && Intrinsics.m123810e(this.request, triviaSubmitMutation.request);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.request.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "ba5c84bb963c47519645a856b4fab7319f09e03dc13f461dad9fc49595442829";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "TriviaSubmitMutation";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C55395j.f219346a.m172515a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C40723n1.f158427a.m122304a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "TriviaSubmitMutation(context=" + this.context + ", request=" + this.request + ")";
    }
}
