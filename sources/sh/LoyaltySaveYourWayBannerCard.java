package sh;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import ke.ClickstreamAnalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import p813zj.LoyaltyDialogWithTrigger;

/* compiled from: LoyaltySaveYourWayBannerCard.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001:\u0004\u001a#'+BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u001d\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006-"}, m122960d2 = {"Lsh/u;", "Lma/m0;", "", "financialAdjustmentId", "heading", PillElement.JSON_PROPERTY_LABEL, "Lsh/u$d;", "graphic", "Lsh/u$a;", "dialogAction", "Lsh/u$c;", "egdsRadioGroup", "Lsh/u$b;", "egClickStreamAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lsh/u$d;Lsh/u$a;Lsh/u$c;Lsh/u$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "Lsh/u$d;", "()Lsh/u$d;", "h", "Lsh/u$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lsh/u$a;", "i", "Lsh/u$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lsh/u$c;", "j", "Lsh/u$b;", "b", "()Lsh/u$b;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sh.u, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class LoyaltySaveYourWayBannerCard implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String financialAdjustmentId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String label;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Graphic graphic;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final DialogAction dialogAction;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final EgdsRadioGroup egdsRadioGroup;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final EgClickStreamAnalytics egClickStreamAnalytics;

    /* compiled from: LoyaltySaveYourWayBannerCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsh/u$a;", "", "", "__typename", "Lzj/e2;", "loyaltyDialogWithTrigger", "<init>", "(Ljava/lang/String;Lzj/e2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/e2;", "()Lzj/e2;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sh.u$a, reason: from toString */
    public static final /* data */ class DialogAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LoyaltyDialogWithTrigger loyaltyDialogWithTrigger;

        public DialogAction(@NotNull String __typename, @NotNull LoyaltyDialogWithTrigger loyaltyDialogWithTrigger) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(loyaltyDialogWithTrigger, "loyaltyDialogWithTrigger");
            this.__typename = __typename;
            this.loyaltyDialogWithTrigger = loyaltyDialogWithTrigger;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LoyaltyDialogWithTrigger getLoyaltyDialogWithTrigger() {
            return this.loyaltyDialogWithTrigger;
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
            return Intrinsics.m123810e(this.__typename, dialogAction.__typename) && Intrinsics.m123810e(this.loyaltyDialogWithTrigger, dialogAction.loyaltyDialogWithTrigger);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.loyaltyDialogWithTrigger.hashCode();
        }

        @NotNull
        public String toString() {
            return "DialogAction(__typename=" + this.__typename + ", loyaltyDialogWithTrigger=" + this.loyaltyDialogWithTrigger + ")";
        }
    }

    /* compiled from: LoyaltySaveYourWayBannerCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsh/u$b;", "", "", "__typename", "Lke/d;", "clickstreamAnalyticsData", "<init>", "(Ljava/lang/String;Lke/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/d;", "()Lke/d;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sh.u$b, reason: from toString */
    public static final /* data */ class EgClickStreamAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClickstreamAnalyticsData clickstreamAnalyticsData;

        public EgClickStreamAnalytics(@NotNull String __typename, @NotNull ClickstreamAnalyticsData clickstreamAnalyticsData) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clickstreamAnalyticsData, "clickstreamAnalyticsData");
            this.__typename = __typename;
            this.clickstreamAnalyticsData = clickstreamAnalyticsData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClickstreamAnalyticsData getClickstreamAnalyticsData() {
            return this.clickstreamAnalyticsData;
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
            if (!(other instanceof EgClickStreamAnalytics)) {
                return false;
            }
            EgClickStreamAnalytics egClickStreamAnalytics = (EgClickStreamAnalytics) other;
            return Intrinsics.m123810e(this.__typename, egClickStreamAnalytics.__typename) && Intrinsics.m123810e(this.clickstreamAnalyticsData, egClickStreamAnalytics.clickstreamAnalyticsData);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clickstreamAnalyticsData.hashCode();
        }

        @NotNull
        public String toString() {
            return "EgClickStreamAnalytics(__typename=" + this.__typename + ", clickstreamAnalyticsData=" + this.clickstreamAnalyticsData + ")";
        }
    }

    /* compiled from: LoyaltySaveYourWayBannerCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsh/u$c;", "", "", "__typename", "Lge/v6;", "egdsRadioGroup", "<init>", "(Ljava/lang/String;Lge/v6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/v6;", "()Lge/v6;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sh.u$c, reason: from toString */
    public static final /* data */ class EgdsRadioGroup {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ge.EgdsRadioGroup egdsRadioGroup;

        public EgdsRadioGroup(@NotNull String __typename, @NotNull ge.EgdsRadioGroup egdsRadioGroup) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsRadioGroup, "egdsRadioGroup");
            this.__typename = __typename;
            this.egdsRadioGroup = egdsRadioGroup;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ge.EgdsRadioGroup getEgdsRadioGroup() {
            return this.egdsRadioGroup;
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
            if (!(other instanceof EgdsRadioGroup)) {
                return false;
            }
            EgdsRadioGroup egdsRadioGroup = (EgdsRadioGroup) other;
            return Intrinsics.m123810e(this.__typename, egdsRadioGroup.__typename) && Intrinsics.m123810e(this.egdsRadioGroup, egdsRadioGroup.egdsRadioGroup);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsRadioGroup.hashCode();
        }

        @NotNull
        public String toString() {
            return "EgdsRadioGroup(__typename=" + this.__typename + ", egdsRadioGroup=" + this.egdsRadioGroup + ")";
        }
    }

    /* compiled from: LoyaltySaveYourWayBannerCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsh/u$d;", "", "", "__typename", "Llq/fi;", "uIGraphicFragment", "<init>", "(Ljava/lang/String;Llq/fi;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/fi;", "()Llq/fi;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sh.u$d, reason: from toString */
    public static final /* data */ class Graphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UIGraphicFragment uIGraphicFragment;

        public Graphic(@NotNull String __typename, @NotNull UIGraphicFragment uIGraphicFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uIGraphicFragment, "uIGraphicFragment");
            this.__typename = __typename;
            this.uIGraphicFragment = uIGraphicFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UIGraphicFragment getUIGraphicFragment() {
            return this.uIGraphicFragment;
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
            if (!(other instanceof Graphic)) {
                return false;
            }
            Graphic graphic = (Graphic) other;
            return Intrinsics.m123810e(this.__typename, graphic.__typename) && Intrinsics.m123810e(this.uIGraphicFragment, graphic.uIGraphicFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uIGraphicFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Graphic(__typename=" + this.__typename + ", uIGraphicFragment=" + this.uIGraphicFragment + ")";
        }
    }

    public LoyaltySaveYourWayBannerCard(@NotNull String financialAdjustmentId, String str, String str2, Graphic graphic, DialogAction dialogAction, @NotNull EgdsRadioGroup egdsRadioGroup, EgClickStreamAnalytics egClickStreamAnalytics) {
        Intrinsics.checkNotNullParameter(financialAdjustmentId, "financialAdjustmentId");
        Intrinsics.checkNotNullParameter(egdsRadioGroup, "egdsRadioGroup");
        this.financialAdjustmentId = financialAdjustmentId;
        this.heading = str;
        this.label = str2;
        this.graphic = graphic;
        this.dialogAction = dialogAction;
        this.egdsRadioGroup = egdsRadioGroup;
        this.egClickStreamAnalytics = egClickStreamAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final DialogAction getDialogAction() {
        return this.dialogAction;
    }

    /* renamed from: b, reason: from getter */
    public final EgClickStreamAnalytics getEgClickStreamAnalytics() {
        return this.egClickStreamAnalytics;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EgdsRadioGroup getEgdsRadioGroup() {
        return this.egdsRadioGroup;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getFinancialAdjustmentId() {
        return this.financialAdjustmentId;
    }

    /* renamed from: e, reason: from getter */
    public final Graphic getGraphic() {
        return this.graphic;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoyaltySaveYourWayBannerCard)) {
            return false;
        }
        LoyaltySaveYourWayBannerCard loyaltySaveYourWayBannerCard = (LoyaltySaveYourWayBannerCard) other;
        return Intrinsics.m123810e(this.financialAdjustmentId, loyaltySaveYourWayBannerCard.financialAdjustmentId) && Intrinsics.m123810e(this.heading, loyaltySaveYourWayBannerCard.heading) && Intrinsics.m123810e(this.label, loyaltySaveYourWayBannerCard.label) && Intrinsics.m123810e(this.graphic, loyaltySaveYourWayBannerCard.graphic) && Intrinsics.m123810e(this.dialogAction, loyaltySaveYourWayBannerCard.dialogAction) && Intrinsics.m123810e(this.egdsRadioGroup, loyaltySaveYourWayBannerCard.egdsRadioGroup) && Intrinsics.m123810e(this.egClickStreamAnalytics, loyaltySaveYourWayBannerCard.egClickStreamAnalytics);
    }

    /* renamed from: f, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: g, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public int hashCode() {
        int iHashCode = this.financialAdjustmentId.hashCode() * 31;
        String str = this.heading;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.label;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Graphic graphic = this.graphic;
        int iHashCode4 = (iHashCode3 + (graphic == null ? 0 : graphic.hashCode())) * 31;
        DialogAction dialogAction = this.dialogAction;
        int iHashCode5 = (((iHashCode4 + (dialogAction == null ? 0 : dialogAction.hashCode())) * 31) + this.egdsRadioGroup.hashCode()) * 31;
        EgClickStreamAnalytics egClickStreamAnalytics = this.egClickStreamAnalytics;
        return iHashCode5 + (egClickStreamAnalytics != null ? egClickStreamAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LoyaltySaveYourWayBannerCard(financialAdjustmentId=" + this.financialAdjustmentId + ", heading=" + this.heading + ", label=" + this.label + ", graphic=" + this.graphic + ", dialogAction=" + this.dialogAction + ", egdsRadioGroup=" + this.egdsRadioGroup + ", egClickStreamAnalytics=" + this.egClickStreamAnalytics + ")";
    }
}
