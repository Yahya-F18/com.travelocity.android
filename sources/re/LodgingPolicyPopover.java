package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsInlineLink;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p714wr.EGDSParagraphFragment;
import p714wr.EGDSStylizedTextFragment;

/* compiled from: LodgingPolicyPopover.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0018\u001e\"B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lre/ty;", "Lma/m0;", "Lre/ty$a;", "policyPrimaryText", "Lre/ty$b;", "policySecondaryText", "", "Lre/ty$c;", "sheetContent", "<init>", "(Lre/ty$a;Lre/ty$b;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lre/ty$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lre/ty$a;", "getPolicyPrimaryText$annotations", "()V", "e", "Lre/ty$b;", "b", "()Lre/ty$b;", PhoneLaunchActivity.TAG, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.ty, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class LodgingPolicyPopover implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final PolicyPrimaryText policyPrimaryText;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final PolicySecondaryText policySecondaryText;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<SheetContent> sheetContent;

    /* compiled from: LodgingPolicyPopover.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/ty$a;", "", "", "__typename", "Lge/y4;", "egdsInlineLink", "<init>", "(Ljava/lang/String;Lge/y4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/y4;", "()Lge/y4;", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.ty$a, reason: from toString */
    public static final /* data */ class PolicyPrimaryText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsInlineLink egdsInlineLink;

        public PolicyPrimaryText(@NotNull String __typename, @NotNull EgdsInlineLink egdsInlineLink) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsInlineLink, "egdsInlineLink");
            this.__typename = __typename;
            this.egdsInlineLink = egdsInlineLink;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsInlineLink getEgdsInlineLink() {
            return this.egdsInlineLink;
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
            if (!(other instanceof PolicyPrimaryText)) {
                return false;
            }
            PolicyPrimaryText policyPrimaryText = (PolicyPrimaryText) other;
            return Intrinsics.m123810e(this.__typename, policyPrimaryText.__typename) && Intrinsics.m123810e(this.egdsInlineLink, policyPrimaryText.egdsInlineLink);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsInlineLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "PolicyPrimaryText(__typename=" + this.__typename + ", egdsInlineLink=" + this.egdsInlineLink + ")";
        }
    }

    /* compiled from: LodgingPolicyPopover.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/ty$b;", "", "", "__typename", "Lwr/h1;", "eGDSStylizedTextFragment", "<init>", "(Ljava/lang/String;Lwr/h1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/h1;", "()Lwr/h1;", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.ty$b, reason: from toString */
    public static final /* data */ class PolicySecondaryText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSStylizedTextFragment eGDSStylizedTextFragment;

        public PolicySecondaryText(@NotNull String __typename, @NotNull EGDSStylizedTextFragment eGDSStylizedTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSStylizedTextFragment, "eGDSStylizedTextFragment");
            this.__typename = __typename;
            this.eGDSStylizedTextFragment = eGDSStylizedTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSStylizedTextFragment getEGDSStylizedTextFragment() {
            return this.eGDSStylizedTextFragment;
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
            if (!(other instanceof PolicySecondaryText)) {
                return false;
            }
            PolicySecondaryText policySecondaryText = (PolicySecondaryText) other;
            return Intrinsics.m123810e(this.__typename, policySecondaryText.__typename) && Intrinsics.m123810e(this.eGDSStylizedTextFragment, policySecondaryText.eGDSStylizedTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSStylizedTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "PolicySecondaryText(__typename=" + this.__typename + ", eGDSStylizedTextFragment=" + this.eGDSStylizedTextFragment + ")";
        }
    }

    /* compiled from: LodgingPolicyPopover.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/ty$c;", "", "", "__typename", "Lwr/e0;", "eGDSParagraphFragment", "<init>", "(Ljava/lang/String;Lwr/e0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/e0;", "()Lwr/e0;", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.ty$c, reason: from toString */
    public static final /* data */ class SheetContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSParagraphFragment eGDSParagraphFragment;

        public SheetContent(@NotNull String __typename, @NotNull EGDSParagraphFragment eGDSParagraphFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSParagraphFragment, "eGDSParagraphFragment");
            this.__typename = __typename;
            this.eGDSParagraphFragment = eGDSParagraphFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSParagraphFragment getEGDSParagraphFragment() {
            return this.eGDSParagraphFragment;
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
            if (!(other instanceof SheetContent)) {
                return false;
            }
            SheetContent sheetContent = (SheetContent) other;
            return Intrinsics.m123810e(this.__typename, sheetContent.__typename) && Intrinsics.m123810e(this.eGDSParagraphFragment, sheetContent.eGDSParagraphFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSParagraphFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SheetContent(__typename=" + this.__typename + ", eGDSParagraphFragment=" + this.eGDSParagraphFragment + ")";
        }
    }

    public LodgingPolicyPopover(@NotNull PolicyPrimaryText policyPrimaryText, PolicySecondaryText policySecondaryText, List<SheetContent> list) {
        Intrinsics.checkNotNullParameter(policyPrimaryText, "policyPrimaryText");
        this.policyPrimaryText = policyPrimaryText;
        this.policySecondaryText = policySecondaryText;
        this.sheetContent = list;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final PolicyPrimaryText getPolicyPrimaryText() {
        return this.policyPrimaryText;
    }

    /* renamed from: b, reason: from getter */
    public final PolicySecondaryText getPolicySecondaryText() {
        return this.policySecondaryText;
    }

    /* renamed from: c */
    public final List<SheetContent> m203143c() {
        return this.sheetContent;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingPolicyPopover)) {
            return false;
        }
        LodgingPolicyPopover lodgingPolicyPopover = (LodgingPolicyPopover) other;
        return Intrinsics.m123810e(this.policyPrimaryText, lodgingPolicyPopover.policyPrimaryText) && Intrinsics.m123810e(this.policySecondaryText, lodgingPolicyPopover.policySecondaryText) && Intrinsics.m123810e(this.sheetContent, lodgingPolicyPopover.sheetContent);
    }

    public int hashCode() {
        int iHashCode = this.policyPrimaryText.hashCode() * 31;
        PolicySecondaryText policySecondaryText = this.policySecondaryText;
        int iHashCode2 = (iHashCode + (policySecondaryText == null ? 0 : policySecondaryText.hashCode())) * 31;
        List<SheetContent> list = this.sheetContent;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LodgingPolicyPopover(policyPrimaryText=" + this.policyPrimaryText + ", policySecondaryText=" + this.policySecondaryText + ", sheetContent=" + this.sheetContent + ")";
    }
}
