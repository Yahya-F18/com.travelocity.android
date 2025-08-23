package p390ku;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsPlainText;
import ge.EgdsStandardLink;
import ge.EgdsTextList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import nu.InsurtechExperienceDialogTrigger;
import nu.InsurtechTextList;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechElement.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b&\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b/\u00101R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b)\u00102\u001a\u0004\b'\u00103R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b-\u00104\u001a\u0004\b5\u00106R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b&\u0010;\u001a\u0004\b<\u0010=R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b+\u0010@R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\b7\u0010CR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\b$\u0010F¨\u0006G"}, m122960d2 = {"Lku/i2;", "Lma/m0;", "", "__typename", "Lku/e6;", "insurtechRadioGroupWrapper", "Lku/g9;", "insurtechSpannableText", "Lku/f4;", "insurtechNotice", "Lku/j3;", "insurtechLink", "Lge/x7;", "egdsStandardLink", "Lge/ha;", "egdsTextList", "Lge/p6;", "egdsPlainText", "Lku/n3;", "insurtechLinkList", "Lnu/j3;", "insurtechTextList", "Lnu/b0;", "insurtechExperienceDialogTrigger", "<init>", "(Ljava/lang/String;Lku/e6;Lku/g9;Lku/f4;Lku/j3;Lge/x7;Lge/ha;Lge/p6;Lku/n3;Lnu/j3;Lnu/b0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "k", "e", "Lku/e6;", "h", "()Lku/e6;", PhoneLaunchActivity.TAG, "Lku/g9;", "i", "()Lku/g9;", "g", "Lku/f4;", "()Lku/f4;", "Lku/j3;", "()Lku/j3;", "Lge/x7;", "b", "()Lge/x7;", "j", "Lge/ha;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lge/ha;", "Lge/p6;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lge/p6;", "l", "Lku/n3;", "()Lku/n3;", "m", "Lnu/j3;", "()Lnu/j3;", "n", "Lnu/b0;", "()Lnu/b0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ku.i2, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class InsurtechElement implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final InsurtechRadioGroupWrapper insurtechRadioGroupWrapper;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final InsurtechSpannableText insurtechSpannableText;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final InsurtechNotice insurtechNotice;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final InsurtechLink insurtechLink;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final EgdsStandardLink egdsStandardLink;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final EgdsTextList egdsTextList;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final EgdsPlainText egdsPlainText;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final InsurtechLinkList insurtechLinkList;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final InsurtechTextList insurtechTextList;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final InsurtechExperienceDialogTrigger insurtechExperienceDialogTrigger;

    public InsurtechElement(@NotNull String __typename, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, InsurtechSpannableText insurtechSpannableText, InsurtechNotice insurtechNotice, InsurtechLink insurtechLink, EgdsStandardLink egdsStandardLink, EgdsTextList egdsTextList, EgdsPlainText egdsPlainText, InsurtechLinkList insurtechLinkList, InsurtechTextList insurtechTextList, InsurtechExperienceDialogTrigger insurtechExperienceDialogTrigger) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.insurtechRadioGroupWrapper = insurtechRadioGroupWrapper;
        this.insurtechSpannableText = insurtechSpannableText;
        this.insurtechNotice = insurtechNotice;
        this.insurtechLink = insurtechLink;
        this.egdsStandardLink = egdsStandardLink;
        this.egdsTextList = egdsTextList;
        this.egdsPlainText = egdsPlainText;
        this.insurtechLinkList = insurtechLinkList;
        this.insurtechTextList = insurtechTextList;
        this.insurtechExperienceDialogTrigger = insurtechExperienceDialogTrigger;
    }

    /* renamed from: a, reason: from getter */
    public final EgdsPlainText getEgdsPlainText() {
        return this.egdsPlainText;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsStandardLink getEgdsStandardLink() {
        return this.egdsStandardLink;
    }

    /* renamed from: c, reason: from getter */
    public final EgdsTextList getEgdsTextList() {
        return this.egdsTextList;
    }

    /* renamed from: d, reason: from getter */
    public final InsurtechExperienceDialogTrigger getInsurtechExperienceDialogTrigger() {
        return this.insurtechExperienceDialogTrigger;
    }

    /* renamed from: e, reason: from getter */
    public final InsurtechLink getInsurtechLink() {
        return this.insurtechLink;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsurtechElement)) {
            return false;
        }
        InsurtechElement insurtechElement = (InsurtechElement) other;
        return Intrinsics.m123810e(this.__typename, insurtechElement.__typename) && Intrinsics.m123810e(this.insurtechRadioGroupWrapper, insurtechElement.insurtechRadioGroupWrapper) && Intrinsics.m123810e(this.insurtechSpannableText, insurtechElement.insurtechSpannableText) && Intrinsics.m123810e(this.insurtechNotice, insurtechElement.insurtechNotice) && Intrinsics.m123810e(this.insurtechLink, insurtechElement.insurtechLink) && Intrinsics.m123810e(this.egdsStandardLink, insurtechElement.egdsStandardLink) && Intrinsics.m123810e(this.egdsTextList, insurtechElement.egdsTextList) && Intrinsics.m123810e(this.egdsPlainText, insurtechElement.egdsPlainText) && Intrinsics.m123810e(this.insurtechLinkList, insurtechElement.insurtechLinkList) && Intrinsics.m123810e(this.insurtechTextList, insurtechElement.insurtechTextList) && Intrinsics.m123810e(this.insurtechExperienceDialogTrigger, insurtechElement.insurtechExperienceDialogTrigger);
    }

    /* renamed from: f, reason: from getter */
    public final InsurtechLinkList getInsurtechLinkList() {
        return this.insurtechLinkList;
    }

    /* renamed from: g, reason: from getter */
    public final InsurtechNotice getInsurtechNotice() {
        return this.insurtechNotice;
    }

    /* renamed from: h, reason: from getter */
    public final InsurtechRadioGroupWrapper getInsurtechRadioGroupWrapper() {
        return this.insurtechRadioGroupWrapper;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        InsurtechRadioGroupWrapper insurtechRadioGroupWrapper = this.insurtechRadioGroupWrapper;
        int iHashCode2 = (iHashCode + (insurtechRadioGroupWrapper == null ? 0 : insurtechRadioGroupWrapper.hashCode())) * 31;
        InsurtechSpannableText insurtechSpannableText = this.insurtechSpannableText;
        int iHashCode3 = (iHashCode2 + (insurtechSpannableText == null ? 0 : insurtechSpannableText.hashCode())) * 31;
        InsurtechNotice insurtechNotice = this.insurtechNotice;
        int iHashCode4 = (iHashCode3 + (insurtechNotice == null ? 0 : insurtechNotice.hashCode())) * 31;
        InsurtechLink insurtechLink = this.insurtechLink;
        int iHashCode5 = (iHashCode4 + (insurtechLink == null ? 0 : insurtechLink.hashCode())) * 31;
        EgdsStandardLink egdsStandardLink = this.egdsStandardLink;
        int iHashCode6 = (iHashCode5 + (egdsStandardLink == null ? 0 : egdsStandardLink.hashCode())) * 31;
        EgdsTextList egdsTextList = this.egdsTextList;
        int iHashCode7 = (iHashCode6 + (egdsTextList == null ? 0 : egdsTextList.hashCode())) * 31;
        EgdsPlainText egdsPlainText = this.egdsPlainText;
        int iHashCode8 = (iHashCode7 + (egdsPlainText == null ? 0 : egdsPlainText.hashCode())) * 31;
        InsurtechLinkList insurtechLinkList = this.insurtechLinkList;
        int iHashCode9 = (iHashCode8 + (insurtechLinkList == null ? 0 : insurtechLinkList.hashCode())) * 31;
        InsurtechTextList insurtechTextList = this.insurtechTextList;
        int iHashCode10 = (iHashCode9 + (insurtechTextList == null ? 0 : insurtechTextList.hashCode())) * 31;
        InsurtechExperienceDialogTrigger insurtechExperienceDialogTrigger = this.insurtechExperienceDialogTrigger;
        return iHashCode10 + (insurtechExperienceDialogTrigger != null ? insurtechExperienceDialogTrigger.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final InsurtechSpannableText getInsurtechSpannableText() {
        return this.insurtechSpannableText;
    }

    /* renamed from: j, reason: from getter */
    public final InsurtechTextList getInsurtechTextList() {
        return this.insurtechTextList;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "InsurtechElement(__typename=" + this.__typename + ", insurtechRadioGroupWrapper=" + this.insurtechRadioGroupWrapper + ", insurtechSpannableText=" + this.insurtechSpannableText + ", insurtechNotice=" + this.insurtechNotice + ", insurtechLink=" + this.insurtechLink + ", egdsStandardLink=" + this.egdsStandardLink + ", egdsTextList=" + this.egdsTextList + ", egdsPlainText=" + this.egdsPlainText + ", insurtechLinkList=" + this.insurtechLinkList + ", insurtechTextList=" + this.insurtechTextList + ", insurtechExperienceDialogTrigger=" + this.insurtechExperienceDialogTrigger + ")";
    }
}
