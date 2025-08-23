package sq2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SocialShareButtonData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u0014\u0010\u0019¨\u0006\u001c"}, m122960d2 = {"Lsq2/j;", "", "", "type", "Lsq2/j0;", "uiPrimaryButton", "uiSecondaryButton", "uiTertiaryButton", "egdsOverlayButton", "<init>", "(Ljava/lang/String;Lsq2/j0;Lsq2/j0;Lsq2/j0;Lsq2/j0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsq2/j0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lsq2/j0;", "d", "e", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sq2.j, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class SocialShareButtonFragment {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String type;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final SocialShareEGDSButtonData uiPrimaryButton;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final SocialShareEGDSButtonData uiSecondaryButton;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final SocialShareEGDSButtonData uiTertiaryButton;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final SocialShareEGDSButtonData egdsOverlayButton;

    public SocialShareButtonFragment(String str, SocialShareEGDSButtonData socialShareEGDSButtonData, SocialShareEGDSButtonData socialShareEGDSButtonData2, SocialShareEGDSButtonData socialShareEGDSButtonData3, SocialShareEGDSButtonData socialShareEGDSButtonData4) {
        this.type = str;
        this.uiPrimaryButton = socialShareEGDSButtonData;
        this.uiSecondaryButton = socialShareEGDSButtonData2;
        this.uiTertiaryButton = socialShareEGDSButtonData3;
        this.egdsOverlayButton = socialShareEGDSButtonData4;
    }

    /* renamed from: a, reason: from getter */
    public final SocialShareEGDSButtonData getEgdsOverlayButton() {
        return this.egdsOverlayButton;
    }

    /* renamed from: b, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: c, reason: from getter */
    public final SocialShareEGDSButtonData getUiPrimaryButton() {
        return this.uiPrimaryButton;
    }

    /* renamed from: d, reason: from getter */
    public final SocialShareEGDSButtonData getUiSecondaryButton() {
        return this.uiSecondaryButton;
    }

    /* renamed from: e, reason: from getter */
    public final SocialShareEGDSButtonData getUiTertiaryButton() {
        return this.uiTertiaryButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialShareButtonFragment)) {
            return false;
        }
        SocialShareButtonFragment socialShareButtonFragment = (SocialShareButtonFragment) other;
        return Intrinsics.m123810e(this.type, socialShareButtonFragment.type) && Intrinsics.m123810e(this.uiPrimaryButton, socialShareButtonFragment.uiPrimaryButton) && Intrinsics.m123810e(this.uiSecondaryButton, socialShareButtonFragment.uiSecondaryButton) && Intrinsics.m123810e(this.uiTertiaryButton, socialShareButtonFragment.uiTertiaryButton) && Intrinsics.m123810e(this.egdsOverlayButton, socialShareButtonFragment.egdsOverlayButton);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        SocialShareEGDSButtonData socialShareEGDSButtonData = this.uiPrimaryButton;
        int iHashCode2 = (iHashCode + (socialShareEGDSButtonData == null ? 0 : socialShareEGDSButtonData.hashCode())) * 31;
        SocialShareEGDSButtonData socialShareEGDSButtonData2 = this.uiSecondaryButton;
        int iHashCode3 = (iHashCode2 + (socialShareEGDSButtonData2 == null ? 0 : socialShareEGDSButtonData2.hashCode())) * 31;
        SocialShareEGDSButtonData socialShareEGDSButtonData3 = this.uiTertiaryButton;
        int iHashCode4 = (iHashCode3 + (socialShareEGDSButtonData3 == null ? 0 : socialShareEGDSButtonData3.hashCode())) * 31;
        SocialShareEGDSButtonData socialShareEGDSButtonData4 = this.egdsOverlayButton;
        return iHashCode4 + (socialShareEGDSButtonData4 != null ? socialShareEGDSButtonData4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SocialShareButtonFragment(type=" + this.type + ", uiPrimaryButton=" + this.uiPrimaryButton + ", uiSecondaryButton=" + this.uiSecondaryButton + ", uiTertiaryButton=" + this.uiTertiaryButton + ", egdsOverlayButton=" + this.egdsOverlayButton + ")";
    }
}
