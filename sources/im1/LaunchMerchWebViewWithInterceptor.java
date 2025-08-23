package im1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import iz2.AbstractC35842d;
import iz2.InterfaceC35840b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchandisingTileAction.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0010R\u001a\u0010\t\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u001a\u0010\n\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b!\u0010\u000e¨\u0006\""}, m122960d2 = {"Lim1/a;", "Lim1/d;", "Liz2/b;", "", "title", "Liz2/d;", "resource", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "campaignId", "target", "<init>", "(Ljava/lang/String;Liz2/d;ILjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Liz2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Liz2/d;", "d", "I", "getIndex", "e", PhoneLaunchActivity.TAG, "getTarget", "incentives_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: im1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class LaunchMerchWebViewWithInterceptor implements InterfaceC34928d, InterfaceC35840b {

    /* renamed from: g */
    public static final int f133112g = AbstractC35842d.f137195a;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC35842d resource;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int index;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String campaignId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String target;

    public LaunchMerchWebViewWithInterceptor(@NotNull String title, @NotNull AbstractC35842d resource, int i14, @NotNull String campaignId, @NotNull String target) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        Intrinsics.checkNotNullParameter(target, "target");
        this.title = title;
        this.resource = resource;
        this.index = i14;
        this.campaignId = campaignId;
        this.target = target;
    }

    @Override // iz2.InterfaceC35840b
    @NotNull
    /* renamed from: a, reason: from getter */
    public AbstractC35842d getResource() {
        return this.resource;
    }

    @Override // im1.InterfaceC34928d
    @NotNull
    /* renamed from: b, reason: from getter */
    public String getCampaignId() {
        return this.campaignId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LaunchMerchWebViewWithInterceptor)) {
            return false;
        }
        LaunchMerchWebViewWithInterceptor launchMerchWebViewWithInterceptor = (LaunchMerchWebViewWithInterceptor) other;
        return Intrinsics.m123810e(this.title, launchMerchWebViewWithInterceptor.title) && Intrinsics.m123810e(this.resource, launchMerchWebViewWithInterceptor.resource) && this.index == launchMerchWebViewWithInterceptor.index && Intrinsics.m123810e(this.campaignId, launchMerchWebViewWithInterceptor.campaignId) && Intrinsics.m123810e(this.target, launchMerchWebViewWithInterceptor.target);
    }

    @Override // im1.InterfaceC34928d
    public int getIndex() {
        return this.index;
    }

    @Override // iz2.InterfaceC35840b
    @NotNull
    public String getTarget() {
        return this.target;
    }

    public int hashCode() {
        return (((((((this.title.hashCode() * 31) + this.resource.hashCode()) * 31) + Integer.hashCode(this.index)) * 31) + this.campaignId.hashCode()) * 31) + this.target.hashCode();
    }

    @NotNull
    public String toString() {
        return "LaunchMerchWebViewWithInterceptor(title=" + this.title + ", resource=" + this.resource + ", index=" + this.index + ", campaignId=" + this.campaignId + ", target=" + this.target + ")";
    }

    public /* synthetic */ LaunchMerchWebViewWithInterceptor(String str, AbstractC35842d abstractC35842d, int i14, String str2, String str3, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, abstractC35842d, i14, str2, (i15 & 16) != 0 ? "" : str3);
    }
}
