package p390ku;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsFullScreenDialog;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.lp0;
import nu.InsurtechClickstreamAnalyticsData;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechDialog.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001:\u0006%) 0'#B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b \u0010-R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b#\u0010\u0017R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b+\u00104R\u001f\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b'\u00107R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b.\u0010:¨\u0006;"}, m122960d2 = {"Lku/h1;", "Lma/m0;", "", "__typename", "Lku/h1$a;", "dialog", "Lku/h1$b;", "dialogContent", "Lku/h1$d;", "dialogHeading", "Lku/h1$c;", "dialogFooter", "dialogId", "Lku/h1$f;", "onDisplayAnalytics", "", "Lku/h1$e;", "egClickStreamAnalytics", "Lmd0/lp0;", "sheetType", "<init>", "(Ljava/lang/String;Lku/h1$a;Lku/h1$b;Lku/h1$d;Lku/h1$c;Ljava/lang/String;Lku/h1$f;Ljava/util/List;Lmd0/lp0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "i", "e", "Lku/h1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lku/h1$a;", PhoneLaunchActivity.TAG, "Lku/h1$b;", "b", "()Lku/h1$b;", "g", "Lku/h1$d;", "()Lku/h1$d;", "h", "Lku/h1$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lku/h1$c;", "j", "Lku/h1$f;", "()Lku/h1$f;", "k", "Ljava/util/List;", "()Ljava/util/List;", "l", "Lmd0/lp0;", "()Lmd0/lp0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ku.h1, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class InsurtechDialog implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Dialog dialog;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final DialogContent dialogContent;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final DialogHeading dialogHeading;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final DialogFooter dialogFooter;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String dialogId;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final OnDisplayAnalytics onDisplayAnalytics;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final List<EgClickStreamAnalytic> egClickStreamAnalytics;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final lp0 sheetType;

    /* compiled from: InsurtechDialog.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lku/h1$a;", "", "", "__typename", "Lge/v3;", "egdsFullScreenDialog", "Lku/e2;", "insurtechEgdsActionDialog", "<init>", "(Ljava/lang/String;Lge/v3;Lku/e2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lge/v3;", "()Lge/v3;", "Lku/e2;", "()Lku/e2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ku.h1$a, reason: from toString */
    public static final /* data */ class Dialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsFullScreenDialog egdsFullScreenDialog;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final InsurtechEgdsActionDialog insurtechEgdsActionDialog;

        public Dialog(@NotNull String __typename, EgdsFullScreenDialog egdsFullScreenDialog, InsurtechEgdsActionDialog insurtechEgdsActionDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsFullScreenDialog = egdsFullScreenDialog;
            this.insurtechEgdsActionDialog = insurtechEgdsActionDialog;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsFullScreenDialog getEgdsFullScreenDialog() {
            return this.egdsFullScreenDialog;
        }

        /* renamed from: b, reason: from getter */
        public final InsurtechEgdsActionDialog getInsurtechEgdsActionDialog() {
            return this.insurtechEgdsActionDialog;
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
            if (!(other instanceof Dialog)) {
                return false;
            }
            Dialog dialog = (Dialog) other;
            return Intrinsics.m123810e(this.__typename, dialog.__typename) && Intrinsics.m123810e(this.egdsFullScreenDialog, dialog.egdsFullScreenDialog) && Intrinsics.m123810e(this.insurtechEgdsActionDialog, dialog.insurtechEgdsActionDialog);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsFullScreenDialog egdsFullScreenDialog = this.egdsFullScreenDialog;
            int iHashCode2 = (iHashCode + (egdsFullScreenDialog == null ? 0 : egdsFullScreenDialog.hashCode())) * 31;
            InsurtechEgdsActionDialog insurtechEgdsActionDialog = this.insurtechEgdsActionDialog;
            return iHashCode2 + (insurtechEgdsActionDialog != null ? insurtechEgdsActionDialog.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Dialog(__typename=" + this.__typename + ", egdsFullScreenDialog=" + this.egdsFullScreenDialog + ", insurtechEgdsActionDialog=" + this.insurtechEgdsActionDialog + ")";
        }
    }

    /* compiled from: InsurtechDialog.kt */
    @Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001d\u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b \u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b#\u0010(R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b&\u0010/R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b+\u00100\u001a\u0004\b)\u00101R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u001f\u00102\u001a\u0004\b-\u00103¨\u00064"}, m122960d2 = {"Lku/h1$b;", "", "", "__typename", "Lku/k0;", "insurtechBenefitDialogContent", "Lku/y2;", "insurtechHeadingTextDialog", "Lku/f3;", "insurtechLearnMoreDialogContent", "Lku/ua;", "insurtechTextDialog", "Lku/z4;", "insurtechPricePresentationDialogContent", "Lku/l6;", "insurtechResidencyDialogContent", "Lku/b7;", "insurtechResidencySelectGroupTemplate", "<init>", "(Ljava/lang/String;Lku/k0;Lku/y2;Lku/f3;Lku/ua;Lku/z4;Lku/l6;Lku/b7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "h", "b", "Lku/k0;", "()Lku/k0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lku/y2;", "()Lku/y2;", "d", "Lku/f3;", "()Lku/f3;", "e", "Lku/ua;", "g", "()Lku/ua;", PhoneLaunchActivity.TAG, "Lku/z4;", "()Lku/z4;", "Lku/l6;", "()Lku/l6;", "Lku/b7;", "()Lku/b7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ku.h1$b, reason: from toString */
    public static final /* data */ class DialogContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final InsurtechBenefitDialogContent insurtechBenefitDialogContent;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final InsurtechHeadingTextDialog insurtechHeadingTextDialog;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final InsurtechLearnMoreDialogContent insurtechLearnMoreDialogContent;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final InsurtechTextDialog insurtechTextDialog;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final InsurtechPricePresentationDialogContent insurtechPricePresentationDialogContent;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final InsurtechResidencyDialogContent insurtechResidencyDialogContent;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final InsurtechResidencySelectGroupTemplate insurtechResidencySelectGroupTemplate;

        public DialogContent(@NotNull String __typename, InsurtechBenefitDialogContent insurtechBenefitDialogContent, InsurtechHeadingTextDialog insurtechHeadingTextDialog, InsurtechLearnMoreDialogContent insurtechLearnMoreDialogContent, InsurtechTextDialog insurtechTextDialog, InsurtechPricePresentationDialogContent insurtechPricePresentationDialogContent, InsurtechResidencyDialogContent insurtechResidencyDialogContent, InsurtechResidencySelectGroupTemplate insurtechResidencySelectGroupTemplate) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.insurtechBenefitDialogContent = insurtechBenefitDialogContent;
            this.insurtechHeadingTextDialog = insurtechHeadingTextDialog;
            this.insurtechLearnMoreDialogContent = insurtechLearnMoreDialogContent;
            this.insurtechTextDialog = insurtechTextDialog;
            this.insurtechPricePresentationDialogContent = insurtechPricePresentationDialogContent;
            this.insurtechResidencyDialogContent = insurtechResidencyDialogContent;
            this.insurtechResidencySelectGroupTemplate = insurtechResidencySelectGroupTemplate;
        }

        /* renamed from: a, reason: from getter */
        public final InsurtechBenefitDialogContent getInsurtechBenefitDialogContent() {
            return this.insurtechBenefitDialogContent;
        }

        /* renamed from: b, reason: from getter */
        public final InsurtechHeadingTextDialog getInsurtechHeadingTextDialog() {
            return this.insurtechHeadingTextDialog;
        }

        /* renamed from: c, reason: from getter */
        public final InsurtechLearnMoreDialogContent getInsurtechLearnMoreDialogContent() {
            return this.insurtechLearnMoreDialogContent;
        }

        /* renamed from: d, reason: from getter */
        public final InsurtechPricePresentationDialogContent getInsurtechPricePresentationDialogContent() {
            return this.insurtechPricePresentationDialogContent;
        }

        /* renamed from: e, reason: from getter */
        public final InsurtechResidencyDialogContent getInsurtechResidencyDialogContent() {
            return this.insurtechResidencyDialogContent;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DialogContent)) {
                return false;
            }
            DialogContent dialogContent = (DialogContent) other;
            return Intrinsics.m123810e(this.__typename, dialogContent.__typename) && Intrinsics.m123810e(this.insurtechBenefitDialogContent, dialogContent.insurtechBenefitDialogContent) && Intrinsics.m123810e(this.insurtechHeadingTextDialog, dialogContent.insurtechHeadingTextDialog) && Intrinsics.m123810e(this.insurtechLearnMoreDialogContent, dialogContent.insurtechLearnMoreDialogContent) && Intrinsics.m123810e(this.insurtechTextDialog, dialogContent.insurtechTextDialog) && Intrinsics.m123810e(this.insurtechPricePresentationDialogContent, dialogContent.insurtechPricePresentationDialogContent) && Intrinsics.m123810e(this.insurtechResidencyDialogContent, dialogContent.insurtechResidencyDialogContent) && Intrinsics.m123810e(this.insurtechResidencySelectGroupTemplate, dialogContent.insurtechResidencySelectGroupTemplate);
        }

        /* renamed from: f, reason: from getter */
        public final InsurtechResidencySelectGroupTemplate getInsurtechResidencySelectGroupTemplate() {
            return this.insurtechResidencySelectGroupTemplate;
        }

        /* renamed from: g, reason: from getter */
        public final InsurtechTextDialog getInsurtechTextDialog() {
            return this.insurtechTextDialog;
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            InsurtechBenefitDialogContent insurtechBenefitDialogContent = this.insurtechBenefitDialogContent;
            int iHashCode2 = (iHashCode + (insurtechBenefitDialogContent == null ? 0 : insurtechBenefitDialogContent.hashCode())) * 31;
            InsurtechHeadingTextDialog insurtechHeadingTextDialog = this.insurtechHeadingTextDialog;
            int iHashCode3 = (iHashCode2 + (insurtechHeadingTextDialog == null ? 0 : insurtechHeadingTextDialog.hashCode())) * 31;
            InsurtechLearnMoreDialogContent insurtechLearnMoreDialogContent = this.insurtechLearnMoreDialogContent;
            int iHashCode4 = (iHashCode3 + (insurtechLearnMoreDialogContent == null ? 0 : insurtechLearnMoreDialogContent.hashCode())) * 31;
            InsurtechTextDialog insurtechTextDialog = this.insurtechTextDialog;
            int iHashCode5 = (iHashCode4 + (insurtechTextDialog == null ? 0 : insurtechTextDialog.hashCode())) * 31;
            InsurtechPricePresentationDialogContent insurtechPricePresentationDialogContent = this.insurtechPricePresentationDialogContent;
            int iHashCode6 = (iHashCode5 + (insurtechPricePresentationDialogContent == null ? 0 : insurtechPricePresentationDialogContent.hashCode())) * 31;
            InsurtechResidencyDialogContent insurtechResidencyDialogContent = this.insurtechResidencyDialogContent;
            int iHashCode7 = (iHashCode6 + (insurtechResidencyDialogContent == null ? 0 : insurtechResidencyDialogContent.hashCode())) * 31;
            InsurtechResidencySelectGroupTemplate insurtechResidencySelectGroupTemplate = this.insurtechResidencySelectGroupTemplate;
            return iHashCode7 + (insurtechResidencySelectGroupTemplate != null ? insurtechResidencySelectGroupTemplate.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "DialogContent(__typename=" + this.__typename + ", insurtechBenefitDialogContent=" + this.insurtechBenefitDialogContent + ", insurtechHeadingTextDialog=" + this.insurtechHeadingTextDialog + ", insurtechLearnMoreDialogContent=" + this.insurtechLearnMoreDialogContent + ", insurtechTextDialog=" + this.insurtechTextDialog + ", insurtechPricePresentationDialogContent=" + this.insurtechPricePresentationDialogContent + ", insurtechResidencyDialogContent=" + this.insurtechResidencyDialogContent + ", insurtechResidencySelectGroupTemplate=" + this.insurtechResidencySelectGroupTemplate + ")";
        }
    }

    /* compiled from: InsurtechDialog.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u001b\u0010\u001f¨\u0006 "}, m122960d2 = {"Lku/h1$c;", "", "", "__typename", "Lku/g;", "insurtechActionDialogFooter", "Lku/q7;", "insurtechSelectionButtonFooter", "Lku/x7;", "insurtechSelectionFooter", "<init>", "(Ljava/lang/String;Lku/g;Lku/q7;Lku/x7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lku/g;", "()Lku/g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lku/q7;", "()Lku/q7;", "Lku/x7;", "()Lku/x7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ku.h1$c, reason: from toString */
    public static final /* data */ class DialogFooter {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final InsurtechActionDialogFooter insurtechActionDialogFooter;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final InsurtechSelectionButtonFooter insurtechSelectionButtonFooter;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final InsurtechSelectionFooter insurtechSelectionFooter;

        public DialogFooter(@NotNull String __typename, InsurtechActionDialogFooter insurtechActionDialogFooter, InsurtechSelectionButtonFooter insurtechSelectionButtonFooter, InsurtechSelectionFooter insurtechSelectionFooter) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.insurtechActionDialogFooter = insurtechActionDialogFooter;
            this.insurtechSelectionButtonFooter = insurtechSelectionButtonFooter;
            this.insurtechSelectionFooter = insurtechSelectionFooter;
        }

        /* renamed from: a, reason: from getter */
        public final InsurtechActionDialogFooter getInsurtechActionDialogFooter() {
            return this.insurtechActionDialogFooter;
        }

        /* renamed from: b, reason: from getter */
        public final InsurtechSelectionButtonFooter getInsurtechSelectionButtonFooter() {
            return this.insurtechSelectionButtonFooter;
        }

        /* renamed from: c, reason: from getter */
        public final InsurtechSelectionFooter getInsurtechSelectionFooter() {
            return this.insurtechSelectionFooter;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DialogFooter)) {
                return false;
            }
            DialogFooter dialogFooter = (DialogFooter) other;
            return Intrinsics.m123810e(this.__typename, dialogFooter.__typename) && Intrinsics.m123810e(this.insurtechActionDialogFooter, dialogFooter.insurtechActionDialogFooter) && Intrinsics.m123810e(this.insurtechSelectionButtonFooter, dialogFooter.insurtechSelectionButtonFooter) && Intrinsics.m123810e(this.insurtechSelectionFooter, dialogFooter.insurtechSelectionFooter);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            InsurtechActionDialogFooter insurtechActionDialogFooter = this.insurtechActionDialogFooter;
            int iHashCode2 = (iHashCode + (insurtechActionDialogFooter == null ? 0 : insurtechActionDialogFooter.hashCode())) * 31;
            InsurtechSelectionButtonFooter insurtechSelectionButtonFooter = this.insurtechSelectionButtonFooter;
            int iHashCode3 = (iHashCode2 + (insurtechSelectionButtonFooter == null ? 0 : insurtechSelectionButtonFooter.hashCode())) * 31;
            InsurtechSelectionFooter insurtechSelectionFooter = this.insurtechSelectionFooter;
            return iHashCode3 + (insurtechSelectionFooter != null ? insurtechSelectionFooter.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "DialogFooter(__typename=" + this.__typename + ", insurtechActionDialogFooter=" + this.insurtechActionDialogFooter + ", insurtechSelectionButtonFooter=" + this.insurtechSelectionButtonFooter + ", insurtechSelectionFooter=" + this.insurtechSelectionFooter + ")";
        }
    }

    /* compiled from: InsurtechDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lku/h1$d;", "", "", "__typename", "Lku/n1;", "insurtechDialogHeading", "<init>", "(Ljava/lang/String;Lku/n1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/n1;", "()Lku/n1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ku.h1$d, reason: from toString */
    public static final /* data */ class DialogHeading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechDialogHeading insurtechDialogHeading;

        public DialogHeading(@NotNull String __typename, @NotNull InsurtechDialogHeading insurtechDialogHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechDialogHeading, "insurtechDialogHeading");
            this.__typename = __typename;
            this.insurtechDialogHeading = insurtechDialogHeading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechDialogHeading getInsurtechDialogHeading() {
            return this.insurtechDialogHeading;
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
            if (!(other instanceof DialogHeading)) {
                return false;
            }
            DialogHeading dialogHeading = (DialogHeading) other;
            return Intrinsics.m123810e(this.__typename, dialogHeading.__typename) && Intrinsics.m123810e(this.insurtechDialogHeading, dialogHeading.insurtechDialogHeading);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechDialogHeading.hashCode();
        }

        @NotNull
        public String toString() {
            return "DialogHeading(__typename=" + this.__typename + ", insurtechDialogHeading=" + this.insurtechDialogHeading + ")";
        }
    }

    /* compiled from: InsurtechDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lku/h1$e;", "", "", "__typename", "Lnu/r;", "insurtechClickstreamAnalyticsData", "<init>", "(Ljava/lang/String;Lnu/r;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lnu/r;", "()Lnu/r;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ku.h1$e, reason: from toString */
    public static final /* data */ class EgClickStreamAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechClickstreamAnalyticsData insurtechClickstreamAnalyticsData;

        public EgClickStreamAnalytic(@NotNull String __typename, @NotNull InsurtechClickstreamAnalyticsData insurtechClickstreamAnalyticsData) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechClickstreamAnalyticsData, "insurtechClickstreamAnalyticsData");
            this.__typename = __typename;
            this.insurtechClickstreamAnalyticsData = insurtechClickstreamAnalyticsData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechClickstreamAnalyticsData getInsurtechClickstreamAnalyticsData() {
            return this.insurtechClickstreamAnalyticsData;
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
            if (!(other instanceof EgClickStreamAnalytic)) {
                return false;
            }
            EgClickStreamAnalytic egClickStreamAnalytic = (EgClickStreamAnalytic) other;
            return Intrinsics.m123810e(this.__typename, egClickStreamAnalytic.__typename) && Intrinsics.m123810e(this.insurtechClickstreamAnalyticsData, egClickStreamAnalytic.insurtechClickstreamAnalyticsData);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechClickstreamAnalyticsData.hashCode();
        }

        @NotNull
        public String toString() {
            return "EgClickStreamAnalytic(__typename=" + this.__typename + ", insurtechClickstreamAnalyticsData=" + this.insurtechClickstreamAnalyticsData + ")";
        }
    }

    /* compiled from: InsurtechDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lku/h1$f;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ku.h1$f, reason: from toString */
    public static final /* data */ class OnDisplayAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public OnDisplayAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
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
            if (!(other instanceof OnDisplayAnalytics)) {
                return false;
            }
            OnDisplayAnalytics onDisplayAnalytics = (OnDisplayAnalytics) other;
            return Intrinsics.m123810e(this.__typename, onDisplayAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, onDisplayAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnDisplayAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    public InsurtechDialog(@NotNull String __typename, @NotNull Dialog dialog, @NotNull DialogContent dialogContent, DialogHeading dialogHeading, DialogFooter dialogFooter, @NotNull String dialogId, OnDisplayAnalytics onDisplayAnalytics, List<EgClickStreamAnalytic> list, lp0 lp0Var) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(dialogContent, "dialogContent");
        Intrinsics.checkNotNullParameter(dialogId, "dialogId");
        this.__typename = __typename;
        this.dialog = dialog;
        this.dialogContent = dialogContent;
        this.dialogHeading = dialogHeading;
        this.dialogFooter = dialogFooter;
        this.dialogId = dialogId;
        this.onDisplayAnalytics = onDisplayAnalytics;
        this.egClickStreamAnalytics = list;
        this.sheetType = lp0Var;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Dialog getDialog() {
        return this.dialog;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final DialogContent getDialogContent() {
        return this.dialogContent;
    }

    /* renamed from: c, reason: from getter */
    public final DialogFooter getDialogFooter() {
        return this.dialogFooter;
    }

    /* renamed from: d, reason: from getter */
    public final DialogHeading getDialogHeading() {
        return this.dialogHeading;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getDialogId() {
        return this.dialogId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsurtechDialog)) {
            return false;
        }
        InsurtechDialog insurtechDialog = (InsurtechDialog) other;
        return Intrinsics.m123810e(this.__typename, insurtechDialog.__typename) && Intrinsics.m123810e(this.dialog, insurtechDialog.dialog) && Intrinsics.m123810e(this.dialogContent, insurtechDialog.dialogContent) && Intrinsics.m123810e(this.dialogHeading, insurtechDialog.dialogHeading) && Intrinsics.m123810e(this.dialogFooter, insurtechDialog.dialogFooter) && Intrinsics.m123810e(this.dialogId, insurtechDialog.dialogId) && Intrinsics.m123810e(this.onDisplayAnalytics, insurtechDialog.onDisplayAnalytics) && Intrinsics.m123810e(this.egClickStreamAnalytics, insurtechDialog.egClickStreamAnalytics) && this.sheetType == insurtechDialog.sheetType;
    }

    /* renamed from: f */
    public final List<EgClickStreamAnalytic> m132050f() {
        return this.egClickStreamAnalytics;
    }

    /* renamed from: g, reason: from getter */
    public final OnDisplayAnalytics getOnDisplayAnalytics() {
        return this.onDisplayAnalytics;
    }

    /* renamed from: h, reason: from getter */
    public final lp0 getSheetType() {
        return this.sheetType;
    }

    public int hashCode() {
        int iHashCode = ((((this.__typename.hashCode() * 31) + this.dialog.hashCode()) * 31) + this.dialogContent.hashCode()) * 31;
        DialogHeading dialogHeading = this.dialogHeading;
        int iHashCode2 = (iHashCode + (dialogHeading == null ? 0 : dialogHeading.hashCode())) * 31;
        DialogFooter dialogFooter = this.dialogFooter;
        int iHashCode3 = (((iHashCode2 + (dialogFooter == null ? 0 : dialogFooter.hashCode())) * 31) + this.dialogId.hashCode()) * 31;
        OnDisplayAnalytics onDisplayAnalytics = this.onDisplayAnalytics;
        int iHashCode4 = (iHashCode3 + (onDisplayAnalytics == null ? 0 : onDisplayAnalytics.hashCode())) * 31;
        List<EgClickStreamAnalytic> list = this.egClickStreamAnalytics;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        lp0 lp0Var = this.sheetType;
        return iHashCode5 + (lp0Var != null ? lp0Var.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "InsurtechDialog(__typename=" + this.__typename + ", dialog=" + this.dialog + ", dialogContent=" + this.dialogContent + ", dialogHeading=" + this.dialogHeading + ", dialogFooter=" + this.dialogFooter + ", dialogId=" + this.dialogId + ", onDisplayAnalytics=" + this.onDisplayAnalytics + ", egClickStreamAnalytics=" + this.egClickStreamAnalytics + ", sheetType=" + this.sheetType + ")";
    }
}
