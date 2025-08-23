package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBulletedList;
import ge.EgdsOrderedList;
import ge.EgdsPlainText;
import ge.EgdsSpannableList;
import ge.EgdsSpannableText;
import ge.EgdsStandardLink;
import ge.EgdsUnorderedList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardApplicationTextField.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b \u0010-R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b'\u00100R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\"\u00101\u001a\u0004\b+\u00102R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b.\u00105R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b#\u00108R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<¨\u0006="}, m122960d2 = {"Lre/km;", "Lma/m0;", "", "__typename", "Lge/j1;", "egdsBulletedList", "Lge/a6;", "egdsOrderedList", "Lge/p6;", "egdsPlainText", "Lge/n7;", "egdsSpannableText", "Lge/x7;", "egdsStandardLink", "Lge/vb;", "egdsUnorderedList", "Lge/h7;", "egdsSpannableList", "Lre/lq;", "creditCardSpannableText", "<init>", "(Ljava/lang/String;Lge/j1;Lge/a6;Lge/p6;Lge/n7;Lge/x7;Lge/vb;Lge/h7;Lre/lq;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "i", "e", "Lge/j1;", "b", "()Lge/j1;", PhoneLaunchActivity.TAG, "Lge/a6;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lge/a6;", "g", "Lge/p6;", "()Lge/p6;", "h", "Lge/n7;", "()Lge/n7;", "Lge/x7;", "()Lge/x7;", "j", "Lge/vb;", "()Lge/vb;", "k", "Lge/h7;", "()Lge/h7;", "l", "Lre/lq;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lre/lq;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.km, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class CreditCardApplicationTextField implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EgdsBulletedList egdsBulletedList;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final EgdsOrderedList egdsOrderedList;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final EgdsPlainText egdsPlainText;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final EgdsSpannableText egdsSpannableText;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final EgdsStandardLink egdsStandardLink;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final EgdsUnorderedList egdsUnorderedList;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final EgdsSpannableList egdsSpannableList;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final CreditCardSpannableText creditCardSpannableText;

    public CreditCardApplicationTextField(@NotNull String __typename, EgdsBulletedList egdsBulletedList, EgdsOrderedList c29368a6, EgdsPlainText egdsPlainText, EgdsSpannableText egdsSpannableText, EgdsStandardLink egdsStandardLink, EgdsUnorderedList c29657vb, EgdsSpannableList egdsSpannableList, CreditCardSpannableText creditCardSpannableText) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.egdsBulletedList = egdsBulletedList;
        this.egdsOrderedList = c29368a6;
        this.egdsPlainText = egdsPlainText;
        this.egdsSpannableText = egdsSpannableText;
        this.egdsStandardLink = egdsStandardLink;
        this.egdsUnorderedList = c29657vb;
        this.egdsSpannableList = egdsSpannableList;
        this.creditCardSpannableText = creditCardSpannableText;
    }

    /* renamed from: a, reason: from getter */
    public final CreditCardSpannableText getCreditCardSpannableText() {
        return this.creditCardSpannableText;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsBulletedList getEgdsBulletedList() {
        return this.egdsBulletedList;
    }

    /* renamed from: c, reason: from getter */
    public final EgdsOrderedList getEgdsOrderedList() {
        return this.egdsOrderedList;
    }

    /* renamed from: d, reason: from getter */
    public final EgdsPlainText getEgdsPlainText() {
        return this.egdsPlainText;
    }

    /* renamed from: e, reason: from getter */
    public final EgdsSpannableList getEgdsSpannableList() {
        return this.egdsSpannableList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreditCardApplicationTextField)) {
            return false;
        }
        CreditCardApplicationTextField creditCardApplicationTextField = (CreditCardApplicationTextField) other;
        return Intrinsics.m123810e(this.__typename, creditCardApplicationTextField.__typename) && Intrinsics.m123810e(this.egdsBulletedList, creditCardApplicationTextField.egdsBulletedList) && Intrinsics.m123810e(this.egdsOrderedList, creditCardApplicationTextField.egdsOrderedList) && Intrinsics.m123810e(this.egdsPlainText, creditCardApplicationTextField.egdsPlainText) && Intrinsics.m123810e(this.egdsSpannableText, creditCardApplicationTextField.egdsSpannableText) && Intrinsics.m123810e(this.egdsStandardLink, creditCardApplicationTextField.egdsStandardLink) && Intrinsics.m123810e(this.egdsUnorderedList, creditCardApplicationTextField.egdsUnorderedList) && Intrinsics.m123810e(this.egdsSpannableList, creditCardApplicationTextField.egdsSpannableList) && Intrinsics.m123810e(this.creditCardSpannableText, creditCardApplicationTextField.creditCardSpannableText);
    }

    /* renamed from: f, reason: from getter */
    public final EgdsSpannableText getEgdsSpannableText() {
        return this.egdsSpannableText;
    }

    /* renamed from: g, reason: from getter */
    public final EgdsStandardLink getEgdsStandardLink() {
        return this.egdsStandardLink;
    }

    /* renamed from: h, reason: from getter */
    public final EgdsUnorderedList getEgdsUnorderedList() {
        return this.egdsUnorderedList;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        EgdsBulletedList egdsBulletedList = this.egdsBulletedList;
        int iHashCode2 = (iHashCode + (egdsBulletedList == null ? 0 : egdsBulletedList.hashCode())) * 31;
        EgdsOrderedList c29368a6 = this.egdsOrderedList;
        int iHashCode3 = (iHashCode2 + (c29368a6 == null ? 0 : c29368a6.hashCode())) * 31;
        EgdsPlainText egdsPlainText = this.egdsPlainText;
        int iHashCode4 = (iHashCode3 + (egdsPlainText == null ? 0 : egdsPlainText.hashCode())) * 31;
        EgdsSpannableText egdsSpannableText = this.egdsSpannableText;
        int iHashCode5 = (iHashCode4 + (egdsSpannableText == null ? 0 : egdsSpannableText.hashCode())) * 31;
        EgdsStandardLink egdsStandardLink = this.egdsStandardLink;
        int iHashCode6 = (iHashCode5 + (egdsStandardLink == null ? 0 : egdsStandardLink.hashCode())) * 31;
        EgdsUnorderedList c29657vb = this.egdsUnorderedList;
        int iHashCode7 = (iHashCode6 + (c29657vb == null ? 0 : c29657vb.hashCode())) * 31;
        EgdsSpannableList egdsSpannableList = this.egdsSpannableList;
        int iHashCode8 = (iHashCode7 + (egdsSpannableList == null ? 0 : egdsSpannableList.hashCode())) * 31;
        CreditCardSpannableText creditCardSpannableText = this.creditCardSpannableText;
        return iHashCode8 + (creditCardSpannableText != null ? creditCardSpannableText.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "CreditCardApplicationTextField(__typename=" + this.__typename + ", egdsBulletedList=" + this.egdsBulletedList + ", egdsOrderedList=" + this.egdsOrderedList + ", egdsPlainText=" + this.egdsPlainText + ", egdsSpannableText=" + this.egdsSpannableText + ", egdsStandardLink=" + this.egdsStandardLink + ", egdsUnorderedList=" + this.egdsUnorderedList + ", egdsSpannableList=" + this.egdsSpannableList + ", creditCardSpannableText=" + this.creditCardSpannableText + ")";
    }
}
