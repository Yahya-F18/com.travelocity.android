package zg3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchandisingNavigationArgs.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lzg3/b;", "", "", "deeplinkURL", "campaignName", "", "goToHomeScreenOnBack", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "getGoToHomeScreenOnBack", "()Z", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zg3.b, reason: from toString */
/* loaded from: classes6.dex */
public final /* data */ class MerchandisingNavigationArgs {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String deeplinkURL;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String campaignName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean goToHomeScreenOnBack;

    public MerchandisingNavigationArgs(@NotNull String deeplinkURL, String str, boolean z14) {
        Intrinsics.checkNotNullParameter(deeplinkURL, "deeplinkURL");
        this.deeplinkURL = deeplinkURL;
        this.campaignName = str;
        this.goToHomeScreenOnBack = z14;
    }

    /* renamed from: a, reason: from getter */
    public final String getCampaignName() {
        return this.campaignName;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDeeplinkURL() {
        return this.deeplinkURL;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MerchandisingNavigationArgs)) {
            return false;
        }
        MerchandisingNavigationArgs merchandisingNavigationArgs = (MerchandisingNavigationArgs) other;
        return Intrinsics.m123810e(this.deeplinkURL, merchandisingNavigationArgs.deeplinkURL) && Intrinsics.m123810e(this.campaignName, merchandisingNavigationArgs.campaignName) && this.goToHomeScreenOnBack == merchandisingNavigationArgs.goToHomeScreenOnBack;
    }

    public int hashCode() {
        int iHashCode = this.deeplinkURL.hashCode() * 31;
        String str = this.campaignName;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.goToHomeScreenOnBack);
    }

    @NotNull
    public String toString() {
        return "MerchandisingNavigationArgs(deeplinkURL=" + this.deeplinkURL + ", campaignName=" + this.campaignName + ", goToHomeScreenOnBack=" + this.goToHomeScreenOnBack + ")";
    }
}
