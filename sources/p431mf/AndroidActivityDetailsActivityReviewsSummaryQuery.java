package p431mf;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ge.EgdsActionDialog;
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
import md0.io0;
import md0.v33;
import nf.C55012j0;
import nf.C55041z;
import org.jetbrains.annotations.NotNull;
import p537qf.C62289c;
import p707wk.ActivityLinkDialogTrigger;
import qa.InterfaceC62145g;

/* compiled from: AndroidActivityDetailsActivityReviewsSummaryQuery.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0086\b\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\r*$+,-.)/0123&B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\nJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001c\u0010\nJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u00112\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b$\u0010\n¨\u00064"}, m122960d2 = {"Lmf/c;", "Lma/y0;", "Lmf/c$d;", "Lmd0/u40;", "context", "", "activityId", "<init>", "(Lmd0/u40;Ljava/lang/String;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "k", "j", "m", "g", "i", "l", "e", PhoneLaunchActivity.TAG, "h", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mf.c, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class AndroidActivityDetailsActivityReviewsSummaryQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String activityId;

    /* compiled from: AndroidActivityDetailsActivityReviewsSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0015"}, m122960d2 = {"Lmf/c$a;", "", "Lmf/c$k;", OTUXParamsKeys.OT_UX_SUMMARY, "<init>", "(Lmf/c$k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmf/c$k;", "()Lmf/c$k;", "getSummary$annotations", "()V", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mf.c$a, reason: from toString */
    public static final /* data */ class ActivityReviews {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Summary summary;

        public ActivityReviews(Summary summary) {
            this.summary = summary;
        }

        /* renamed from: a, reason: from getter */
        public final Summary getSummary() {
            return this.summary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActivityReviews) && Intrinsics.m123810e(this.summary, ((ActivityReviews) other).summary);
        }

        public int hashCode() {
            Summary summary = this.summary;
            if (summary == null) {
                return 0;
            }
            return summary.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActivityReviews(summary=" + this.summary + ")";
        }
    }

    /* compiled from: AndroidActivityDetailsActivityReviewsSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lmf/c$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mf.c$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m164055a() {
            return "query androidActivityDetailsActivityReviewsSummary($context: ContextInput!, $activityId: String!) { activityReviews(context: $context, activityId: $activityId) { summary { total reviewRatingMessage source reviewCommentsDialog { trigger { __typename ...activityLinkDialogTrigger } } disclaimer { contents { __typename ... on EGDSParagraph { text style } } trigger { __typename ...activityLinkDialogTrigger } dialog { __typename ...egdsActionDialog } dialogActions { __typename ... on ActivityLinkClickAction { linkTagUrl } } } } } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment icon on Icon { id description size token theme title spotLight }  fragment activityLinkDialogTrigger on ActivityLinkDialogTrigger { accessibility analytics { __typename ...clientSideAnalytics } linkGraphic: graphic { __typename ...icon } label }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment egdsActionDialog on EGDSActionDialog { closeAnalytics { __typename ...clientSideAnalytics } footer { buttons { __typename ...egdsButton } } }";
        }

        public Companion() {
        }
    }

    /* compiled from: AndroidActivityDetailsActivityReviewsSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmf/c$c;", "", "", "__typename", "Lmf/c$i;", "onEGDSParagraph", "<init>", "(Ljava/lang/String;Lmf/c$i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmf/c$i;", "()Lmf/c$i;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mf.c$c, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnEGDSParagraph onEGDSParagraph;

        public Content(@NotNull String __typename, OnEGDSParagraph onEGDSParagraph) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onEGDSParagraph = onEGDSParagraph;
        }

        /* renamed from: a, reason: from getter */
        public final OnEGDSParagraph getOnEGDSParagraph() {
            return this.onEGDSParagraph;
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
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.onEGDSParagraph, content.onEGDSParagraph);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnEGDSParagraph onEGDSParagraph = this.onEGDSParagraph;
            return iHashCode + (onEGDSParagraph == null ? 0 : onEGDSParagraph.hashCode());
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", onEGDSParagraph=" + this.onEGDSParagraph + ")";
        }
    }

    /* compiled from: AndroidActivityDetailsActivityReviewsSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lmf/c$d;", "Lma/y0$a;", "Lmf/c$a;", "activityReviews", "<init>", "(Lmf/c$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmf/c$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmf/c$a;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mf.c$d, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final ActivityReviews activityReviews;

        public Data(@NotNull ActivityReviews activityReviews) {
            Intrinsics.checkNotNullParameter(activityReviews, "activityReviews");
            this.activityReviews = activityReviews;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ActivityReviews getActivityReviews() {
            return this.activityReviews;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.activityReviews, ((Data) other).activityReviews);
        }

        public int hashCode() {
            return this.activityReviews.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(activityReviews=" + this.activityReviews + ")";
        }
    }

    /* compiled from: AndroidActivityDetailsActivityReviewsSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmf/c$e;", "", "", "__typename", "Lge/n;", "egdsActionDialog", "<init>", "(Ljava/lang/String;Lge/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/n;", "()Lge/n;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mf.c$e, reason: from toString */
    public static final /* data */ class Dialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsActionDialog egdsActionDialog;

        public Dialog(@NotNull String __typename, @NotNull EgdsActionDialog egdsActionDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsActionDialog, "egdsActionDialog");
            this.__typename = __typename;
            this.egdsActionDialog = egdsActionDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsActionDialog getEgdsActionDialog() {
            return this.egdsActionDialog;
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
            if (!(other instanceof Dialog)) {
                return false;
            }
            Dialog dialog = (Dialog) other;
            return Intrinsics.m123810e(this.__typename, dialog.__typename) && Intrinsics.m123810e(this.egdsActionDialog, dialog.egdsActionDialog);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsActionDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "Dialog(__typename=" + this.__typename + ", egdsActionDialog=" + this.egdsActionDialog + ")";
        }
    }

    /* compiled from: AndroidActivityDetailsActivityReviewsSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmf/c$f;", "", "", "__typename", "Lmf/c$h;", "onActivityLinkClickAction", "<init>", "(Ljava/lang/String;Lmf/c$h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmf/c$h;", "()Lmf/c$h;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mf.c$f, reason: from toString */
    public static final /* data */ class DialogAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnActivityLinkClickAction onActivityLinkClickAction;

        public DialogAction(@NotNull String __typename, OnActivityLinkClickAction onActivityLinkClickAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onActivityLinkClickAction = onActivityLinkClickAction;
        }

        /* renamed from: a, reason: from getter */
        public final OnActivityLinkClickAction getOnActivityLinkClickAction() {
            return this.onActivityLinkClickAction;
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
            if (!(other instanceof DialogAction)) {
                return false;
            }
            DialogAction dialogAction = (DialogAction) other;
            return Intrinsics.m123810e(this.__typename, dialogAction.__typename) && Intrinsics.m123810e(this.onActivityLinkClickAction, dialogAction.onActivityLinkClickAction);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnActivityLinkClickAction onActivityLinkClickAction = this.onActivityLinkClickAction;
            return iHashCode + (onActivityLinkClickAction == null ? 0 : onActivityLinkClickAction.hashCode());
        }

        @NotNull
        public String toString() {
            return "DialogAction(__typename=" + this.__typename + ", onActivityLinkClickAction=" + this.onActivityLinkClickAction + ")";
        }
    }

    /* compiled from: AndroidActivityDetailsActivityReviewsSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001a\u0010 R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001e\u0010\u0019¨\u0006!"}, m122960d2 = {"Lmf/c$g;", "", "", "Lmf/c$c;", "contents", "Lmf/c$l;", "trigger", "Lmf/c$e;", "dialog", "Lmf/c$f;", "dialogActions", "<init>", "(Ljava/util/List;Lmf/c$l;Lmf/c$e;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lmf/c$l;", "d", "()Lmf/c$l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmf/c$e;", "()Lmf/c$e;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mf.c$g, reason: from toString */
    public static final /* data */ class Disclaimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Content> contents;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Trigger1 trigger;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Dialog dialog;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final List<DialogAction> dialogActions;

        public Disclaimer(@NotNull List<Content> contents, @NotNull Trigger1 trigger, @NotNull Dialog dialog, List<DialogAction> list) {
            Intrinsics.checkNotNullParameter(contents, "contents");
            Intrinsics.checkNotNullParameter(trigger, "trigger");
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            this.contents = contents;
            this.trigger = trigger;
            this.dialog = dialog;
            this.dialogActions = list;
        }

        @NotNull
        /* renamed from: a */
        public final List<Content> m164063a() {
            return this.contents;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Dialog getDialog() {
            return this.dialog;
        }

        /* renamed from: c */
        public final List<DialogAction> m164065c() {
            return this.dialogActions;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final Trigger1 getTrigger() {
            return this.trigger;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Disclaimer)) {
                return false;
            }
            Disclaimer disclaimer = (Disclaimer) other;
            return Intrinsics.m123810e(this.contents, disclaimer.contents) && Intrinsics.m123810e(this.trigger, disclaimer.trigger) && Intrinsics.m123810e(this.dialog, disclaimer.dialog) && Intrinsics.m123810e(this.dialogActions, disclaimer.dialogActions);
        }

        public int hashCode() {
            int iHashCode = ((((this.contents.hashCode() * 31) + this.trigger.hashCode()) * 31) + this.dialog.hashCode()) * 31;
            List<DialogAction> list = this.dialogActions;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        @NotNull
        public String toString() {
            return "Disclaimer(contents=" + this.contents + ", trigger=" + this.trigger + ", dialog=" + this.dialog + ", dialogActions=" + this.dialogActions + ")";
        }
    }

    /* compiled from: AndroidActivityDetailsActivityReviewsSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lmf/c$h;", "", "", "linkTagUrl", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mf.c$h, reason: from toString */
    public static final /* data */ class OnActivityLinkClickAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String linkTagUrl;

        public OnActivityLinkClickAction(String str) {
            this.linkTagUrl = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getLinkTagUrl() {
            return this.linkTagUrl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnActivityLinkClickAction) && Intrinsics.m123810e(this.linkTagUrl, ((OnActivityLinkClickAction) other).linkTagUrl);
        }

        public int hashCode() {
            String str = this.linkTagUrl;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnActivityLinkClickAction(linkTagUrl=" + this.linkTagUrl + ")";
        }
    }

    /* compiled from: AndroidActivityDetailsActivityReviewsSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmf/c$i;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd0/io0;", "style", "<init>", "(Ljava/lang/String;Lmd0/io0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/io0;", "()Lmd0/io0;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mf.c$i, reason: from toString */
    public static final /* data */ class OnEGDSParagraph {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final io0 style;

        public OnEGDSParagraph(@NotNull String text, @NotNull io0 style) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(style, "style");
            this.text = text;
            this.style = style;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final io0 getStyle() {
            return this.style;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnEGDSParagraph)) {
                return false;
            }
            OnEGDSParagraph onEGDSParagraph = (OnEGDSParagraph) other;
            return Intrinsics.m123810e(this.text, onEGDSParagraph.text) && this.style == onEGDSParagraph.style;
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.style.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSParagraph(text=" + this.text + ", style=" + this.style + ")";
        }
    }

    /* compiled from: AndroidActivityDetailsActivityReviewsSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lmf/c$j;", "", "Lmf/c$m;", "trigger", "<init>", "(Lmf/c$m;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmf/c$m;", "()Lmf/c$m;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mf.c$j, reason: from toString */
    public static final /* data */ class ReviewCommentsDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Trigger trigger;

        public ReviewCommentsDialog(@NotNull Trigger trigger) {
            Intrinsics.checkNotNullParameter(trigger, "trigger");
            this.trigger = trigger;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Trigger getTrigger() {
            return this.trigger;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReviewCommentsDialog) && Intrinsics.m123810e(this.trigger, ((ReviewCommentsDialog) other).trigger);
        }

        public int hashCode() {
            return this.trigger.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReviewCommentsDialog(trigger=" + this.trigger + ")";
        }
    }

    /* compiled from: AndroidActivityDetailsActivityReviewsSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0017\u0010\rR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u0016\u0012\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001b\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001d\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010 \u001a\u0004\b\u0015\u0010!¨\u0006\""}, m122960d2 = {"Lmf/c$k;", "", "", "total", "reviewRatingMessage", "source", "Lmf/c$j;", "reviewCommentsDialog", "Lmf/c$g;", "disclaimer", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmf/c$j;Lmf/c$g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "getTotal$annotations", "()V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getReviewRatingMessage$annotations", "d", "Lmf/c$j;", "()Lmf/c$j;", "Lmf/c$g;", "()Lmf/c$g;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mf.c$k, reason: from toString */
    public static final /* data */ class Summary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String total;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String reviewRatingMessage;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String source;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final ReviewCommentsDialog reviewCommentsDialog;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Disclaimer disclaimer;

        public Summary(@NotNull String total, String str, String str2, ReviewCommentsDialog reviewCommentsDialog, Disclaimer disclaimer) {
            Intrinsics.checkNotNullParameter(total, "total");
            this.total = total;
            this.reviewRatingMessage = str;
            this.source = str2;
            this.reviewCommentsDialog = reviewCommentsDialog;
            this.disclaimer = disclaimer;
        }

        /* renamed from: a, reason: from getter */
        public final Disclaimer getDisclaimer() {
            return this.disclaimer;
        }

        /* renamed from: b, reason: from getter */
        public final ReviewCommentsDialog getReviewCommentsDialog() {
            return this.reviewCommentsDialog;
        }

        /* renamed from: c, reason: from getter */
        public final String getReviewRatingMessage() {
            return this.reviewRatingMessage;
        }

        /* renamed from: d, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getTotal() {
            return this.total;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Summary)) {
                return false;
            }
            Summary summary = (Summary) other;
            return Intrinsics.m123810e(this.total, summary.total) && Intrinsics.m123810e(this.reviewRatingMessage, summary.reviewRatingMessage) && Intrinsics.m123810e(this.source, summary.source) && Intrinsics.m123810e(this.reviewCommentsDialog, summary.reviewCommentsDialog) && Intrinsics.m123810e(this.disclaimer, summary.disclaimer);
        }

        public int hashCode() {
            int iHashCode = this.total.hashCode() * 31;
            String str = this.reviewRatingMessage;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.source;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            ReviewCommentsDialog reviewCommentsDialog = this.reviewCommentsDialog;
            int iHashCode4 = (iHashCode3 + (reviewCommentsDialog == null ? 0 : reviewCommentsDialog.hashCode())) * 31;
            Disclaimer disclaimer = this.disclaimer;
            return iHashCode4 + (disclaimer != null ? disclaimer.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Summary(total=" + this.total + ", reviewRatingMessage=" + this.reviewRatingMessage + ", source=" + this.source + ", reviewCommentsDialog=" + this.reviewCommentsDialog + ", disclaimer=" + this.disclaimer + ")";
        }
    }

    /* compiled from: AndroidActivityDetailsActivityReviewsSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmf/c$l;", "", "", "__typename", "Lwk/n3;", "activityLinkDialogTrigger", "<init>", "(Ljava/lang/String;Lwk/n3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwk/n3;", "()Lwk/n3;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mf.c$l, reason: from toString */
    public static final /* data */ class Trigger1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ActivityLinkDialogTrigger activityLinkDialogTrigger;

        public Trigger1(@NotNull String __typename, ActivityLinkDialogTrigger activityLinkDialogTrigger) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.activityLinkDialogTrigger = activityLinkDialogTrigger;
        }

        /* renamed from: a, reason: from getter */
        public final ActivityLinkDialogTrigger getActivityLinkDialogTrigger() {
            return this.activityLinkDialogTrigger;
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
            if (!(other instanceof Trigger1)) {
                return false;
            }
            Trigger1 trigger1 = (Trigger1) other;
            return Intrinsics.m123810e(this.__typename, trigger1.__typename) && Intrinsics.m123810e(this.activityLinkDialogTrigger, trigger1.activityLinkDialogTrigger);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            ActivityLinkDialogTrigger activityLinkDialogTrigger = this.activityLinkDialogTrigger;
            return iHashCode + (activityLinkDialogTrigger == null ? 0 : activityLinkDialogTrigger.hashCode());
        }

        @NotNull
        public String toString() {
            return "Trigger1(__typename=" + this.__typename + ", activityLinkDialogTrigger=" + this.activityLinkDialogTrigger + ")";
        }
    }

    /* compiled from: AndroidActivityDetailsActivityReviewsSummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmf/c$m;", "", "", "__typename", "Lwk/n3;", "activityLinkDialogTrigger", "<init>", "(Ljava/lang/String;Lwk/n3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwk/n3;", "()Lwk/n3;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mf.c$m, reason: from toString */
    public static final /* data */ class Trigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ActivityLinkDialogTrigger activityLinkDialogTrigger;

        public Trigger(@NotNull String __typename, ActivityLinkDialogTrigger activityLinkDialogTrigger) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.activityLinkDialogTrigger = activityLinkDialogTrigger;
        }

        /* renamed from: a, reason: from getter */
        public final ActivityLinkDialogTrigger getActivityLinkDialogTrigger() {
            return this.activityLinkDialogTrigger;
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
            if (!(other instanceof Trigger)) {
                return false;
            }
            Trigger trigger = (Trigger) other;
            return Intrinsics.m123810e(this.__typename, trigger.__typename) && Intrinsics.m123810e(this.activityLinkDialogTrigger, trigger.activityLinkDialogTrigger);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            ActivityLinkDialogTrigger activityLinkDialogTrigger = this.activityLinkDialogTrigger;
            return iHashCode + (activityLinkDialogTrigger == null ? 0 : activityLinkDialogTrigger.hashCode());
        }

        @NotNull
        public String toString() {
            return "Trigger(__typename=" + this.__typename + ", activityLinkDialogTrigger=" + this.activityLinkDialogTrigger + ")";
        }
    }

    public AndroidActivityDetailsActivityReviewsSummaryQuery(@NotNull ContextInput context, @NotNull String activityId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        this.context = context;
        this.activityId = activityId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getActivityId() {
        return this.activityId;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C55041z.f217653a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m164055a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidActivityDetailsActivityReviewsSummaryQuery)) {
            return false;
        }
        AndroidActivityDetailsActivityReviewsSummaryQuery androidActivityDetailsActivityReviewsSummaryQuery = (AndroidActivityDetailsActivityReviewsSummaryQuery) other;
        return Intrinsics.m123810e(this.context, androidActivityDetailsActivityReviewsSummaryQuery.context) && Intrinsics.m123810e(this.activityId, androidActivityDetailsActivityReviewsSummaryQuery.activityId);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.activityId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "82d8c9b3d1366dda596d47abbf5629055f391d538f5834e74b6e6a4d3f2da790";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "androidActivityDetailsActivityReviewsSummary";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C62289c.f248135a.m194068a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C55012j0.f217598a.m171200a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AndroidActivityDetailsActivityReviewsSummaryQuery(context=" + this.context + ", activityId=" + this.activityId + ")";
    }
}
