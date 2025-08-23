package p415lq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p714wr.EGDSHeadingFragment;
import p714wr.EGDSIconTextFragment;
import p714wr.EGDSParagraphFragment;
import p714wr.EGDSPlainTextFragment;
import p714wr.EGDSSpannableTextFragment;
import p714wr.EGDSStandardLinkFragment;
import p714wr.EGDSStylizedTextFragment;

/* compiled from: EGDSTextFragment.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b)\u00102R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b3\u00105R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b$\u00106\u001a\u0004\b7\u00108R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b%\u0010;R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b0\u0010>R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b\"\u0010A¨\u0006B"}, m122960d2 = {"Llq/x0;", "Lma/m0;", "", "__typename", "Lwr/z;", "eGDSHeadingFragment", "Llq/r0;", "eGDSGraphicTextFragment", "Lwr/k0;", "eGDSSpannableTextFragment", "Lwr/g0;", "eGDSPlainTextFragment", "Lwr/h1;", "eGDSStylizedTextFragment", "Lwr/b0;", "eGDSIconTextFragment", "Lwr/e0;", "eGDSParagraphFragment", "Lwr/t0;", "eGDSStandardLinkFragment", "Llq/u0;", "eGDSInlineLinkFragment", "<init>", "(Ljava/lang/String;Lwr/z;Llq/r0;Lwr/k0;Lwr/g0;Lwr/h1;Lwr/b0;Lwr/e0;Lwr/t0;Llq/u0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "j", "e", "Lwr/z;", "b", "()Lwr/z;", PhoneLaunchActivity.TAG, "Llq/r0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Llq/r0;", "g", "Lwr/k0;", "()Lwr/k0;", "h", "Lwr/g0;", "()Lwr/g0;", "i", "Lwr/h1;", "()Lwr/h1;", "Lwr/b0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwr/b0;", "k", "Lwr/e0;", "()Lwr/e0;", "l", "Lwr/t0;", "()Lwr/t0;", "m", "Llq/u0;", "()Llq/u0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.x0, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class EGDSTextFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EGDSHeadingFragment eGDSHeadingFragment;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final EGDSGraphicTextFragment eGDSGraphicTextFragment;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final EGDSSpannableTextFragment eGDSSpannableTextFragment;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final EGDSPlainTextFragment eGDSPlainTextFragment;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final EGDSStylizedTextFragment eGDSStylizedTextFragment;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final EGDSIconTextFragment eGDSIconTextFragment;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final EGDSParagraphFragment eGDSParagraphFragment;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final EGDSStandardLinkFragment eGDSStandardLinkFragment;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final EGDSInlineLinkFragment eGDSInlineLinkFragment;

    public EGDSTextFragment(@NotNull String __typename, EGDSHeadingFragment eGDSHeadingFragment, EGDSGraphicTextFragment eGDSGraphicTextFragment, EGDSSpannableTextFragment eGDSSpannableTextFragment, EGDSPlainTextFragment eGDSPlainTextFragment, EGDSStylizedTextFragment eGDSStylizedTextFragment, EGDSIconTextFragment eGDSIconTextFragment, EGDSParagraphFragment eGDSParagraphFragment, EGDSStandardLinkFragment c80655t0, EGDSInlineLinkFragment c44942u0) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.eGDSHeadingFragment = eGDSHeadingFragment;
        this.eGDSGraphicTextFragment = eGDSGraphicTextFragment;
        this.eGDSSpannableTextFragment = eGDSSpannableTextFragment;
        this.eGDSPlainTextFragment = eGDSPlainTextFragment;
        this.eGDSStylizedTextFragment = eGDSStylizedTextFragment;
        this.eGDSIconTextFragment = eGDSIconTextFragment;
        this.eGDSParagraphFragment = eGDSParagraphFragment;
        this.eGDSStandardLinkFragment = c80655t0;
        this.eGDSInlineLinkFragment = c44942u0;
    }

    /* renamed from: a, reason: from getter */
    public final EGDSGraphicTextFragment getEGDSGraphicTextFragment() {
        return this.eGDSGraphicTextFragment;
    }

    /* renamed from: b, reason: from getter */
    public final EGDSHeadingFragment getEGDSHeadingFragment() {
        return this.eGDSHeadingFragment;
    }

    /* renamed from: c, reason: from getter */
    public final EGDSIconTextFragment getEGDSIconTextFragment() {
        return this.eGDSIconTextFragment;
    }

    /* renamed from: d, reason: from getter */
    public final EGDSInlineLinkFragment getEGDSInlineLinkFragment() {
        return this.eGDSInlineLinkFragment;
    }

    /* renamed from: e, reason: from getter */
    public final EGDSParagraphFragment getEGDSParagraphFragment() {
        return this.eGDSParagraphFragment;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTextFragment)) {
            return false;
        }
        EGDSTextFragment eGDSTextFragment = (EGDSTextFragment) other;
        return Intrinsics.m123810e(this.__typename, eGDSTextFragment.__typename) && Intrinsics.m123810e(this.eGDSHeadingFragment, eGDSTextFragment.eGDSHeadingFragment) && Intrinsics.m123810e(this.eGDSGraphicTextFragment, eGDSTextFragment.eGDSGraphicTextFragment) && Intrinsics.m123810e(this.eGDSSpannableTextFragment, eGDSTextFragment.eGDSSpannableTextFragment) && Intrinsics.m123810e(this.eGDSPlainTextFragment, eGDSTextFragment.eGDSPlainTextFragment) && Intrinsics.m123810e(this.eGDSStylizedTextFragment, eGDSTextFragment.eGDSStylizedTextFragment) && Intrinsics.m123810e(this.eGDSIconTextFragment, eGDSTextFragment.eGDSIconTextFragment) && Intrinsics.m123810e(this.eGDSParagraphFragment, eGDSTextFragment.eGDSParagraphFragment) && Intrinsics.m123810e(this.eGDSStandardLinkFragment, eGDSTextFragment.eGDSStandardLinkFragment) && Intrinsics.m123810e(this.eGDSInlineLinkFragment, eGDSTextFragment.eGDSInlineLinkFragment);
    }

    /* renamed from: f, reason: from getter */
    public final EGDSPlainTextFragment getEGDSPlainTextFragment() {
        return this.eGDSPlainTextFragment;
    }

    /* renamed from: g, reason: from getter */
    public final EGDSSpannableTextFragment getEGDSSpannableTextFragment() {
        return this.eGDSSpannableTextFragment;
    }

    /* renamed from: h, reason: from getter */
    public final EGDSStandardLinkFragment getEGDSStandardLinkFragment() {
        return this.eGDSStandardLinkFragment;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        EGDSHeadingFragment eGDSHeadingFragment = this.eGDSHeadingFragment;
        int iHashCode2 = (iHashCode + (eGDSHeadingFragment == null ? 0 : eGDSHeadingFragment.hashCode())) * 31;
        EGDSGraphicTextFragment eGDSGraphicTextFragment = this.eGDSGraphicTextFragment;
        int iHashCode3 = (iHashCode2 + (eGDSGraphicTextFragment == null ? 0 : eGDSGraphicTextFragment.hashCode())) * 31;
        EGDSSpannableTextFragment eGDSSpannableTextFragment = this.eGDSSpannableTextFragment;
        int iHashCode4 = (iHashCode3 + (eGDSSpannableTextFragment == null ? 0 : eGDSSpannableTextFragment.hashCode())) * 31;
        EGDSPlainTextFragment eGDSPlainTextFragment = this.eGDSPlainTextFragment;
        int iHashCode5 = (iHashCode4 + (eGDSPlainTextFragment == null ? 0 : eGDSPlainTextFragment.hashCode())) * 31;
        EGDSStylizedTextFragment eGDSStylizedTextFragment = this.eGDSStylizedTextFragment;
        int iHashCode6 = (iHashCode5 + (eGDSStylizedTextFragment == null ? 0 : eGDSStylizedTextFragment.hashCode())) * 31;
        EGDSIconTextFragment eGDSIconTextFragment = this.eGDSIconTextFragment;
        int iHashCode7 = (iHashCode6 + (eGDSIconTextFragment == null ? 0 : eGDSIconTextFragment.hashCode())) * 31;
        EGDSParagraphFragment eGDSParagraphFragment = this.eGDSParagraphFragment;
        int iHashCode8 = (iHashCode7 + (eGDSParagraphFragment == null ? 0 : eGDSParagraphFragment.hashCode())) * 31;
        EGDSStandardLinkFragment c80655t0 = this.eGDSStandardLinkFragment;
        int iHashCode9 = (iHashCode8 + (c80655t0 == null ? 0 : c80655t0.hashCode())) * 31;
        EGDSInlineLinkFragment c44942u0 = this.eGDSInlineLinkFragment;
        return iHashCode9 + (c44942u0 != null ? c44942u0.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final EGDSStylizedTextFragment getEGDSStylizedTextFragment() {
        return this.eGDSStylizedTextFragment;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "EGDSTextFragment(__typename=" + this.__typename + ", eGDSHeadingFragment=" + this.eGDSHeadingFragment + ", eGDSGraphicTextFragment=" + this.eGDSGraphicTextFragment + ", eGDSSpannableTextFragment=" + this.eGDSSpannableTextFragment + ", eGDSPlainTextFragment=" + this.eGDSPlainTextFragment + ", eGDSStylizedTextFragment=" + this.eGDSStylizedTextFragment + ", eGDSIconTextFragment=" + this.eGDSIconTextFragment + ", eGDSParagraphFragment=" + this.eGDSParagraphFragment + ", eGDSStandardLinkFragment=" + this.eGDSStandardLinkFragment + ", eGDSInlineLinkFragment=" + this.eGDSInlineLinkFragment + ")";
    }
}
