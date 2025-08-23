package im1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchandisingTileAction.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lim1/l;", "Lim1/d;", "", "campaignId", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "<init>", "(Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "getIndex", "incentives_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: im1.l, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class NavigateToMerchOffersScreen implements InterfaceC34928d {

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String campaignId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int index;

    public NavigateToMerchOffersScreen(@NotNull String campaignId, int i14) {
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        this.campaignId = campaignId;
        this.index = i14;
    }

    @Override // im1.InterfaceC34928d
    @NotNull
    /* renamed from: b, reason: from getter */
    public String getCampaignId() {
        return this.campaignId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigateToMerchOffersScreen)) {
            return false;
        }
        NavigateToMerchOffersScreen navigateToMerchOffersScreen = (NavigateToMerchOffersScreen) other;
        return Intrinsics.m123810e(this.campaignId, navigateToMerchOffersScreen.campaignId) && this.index == navigateToMerchOffersScreen.index;
    }

    @Override // im1.InterfaceC34928d
    public int getIndex() {
        return this.index;
    }

    public int hashCode() {
        return (this.campaignId.hashCode() * 31) + Integer.hashCode(this.index);
    }

    @NotNull
    public String toString() {
        return "NavigateToMerchOffersScreen(campaignId=" + this.campaignId + ", index=" + this.index + ")";
    }
}
