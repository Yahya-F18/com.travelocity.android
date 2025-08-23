package jo;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DiscoveryButtonActionFragment.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Ljo/x1;", "Lma/m0;", "", "__typename", "Lke/s3;", "uiLinkAction", "Ljo/a;", "bundleAndSaveOpenSheetActionFragment", "Ljo/v0;", "demandSurgeOpenSheetActionFragment", "Ljo/b9;", "discoveryUILinkActionFragment", "<init>", "(Ljava/lang/String;Lke/s3;Ljo/a;Ljo/v0;Ljo/b9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lke/s3;", "()Lke/s3;", PhoneLaunchActivity.TAG, "Ljo/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljo/a;", "g", "Ljo/v0;", "b", "()Ljo/v0;", "h", "Ljo/b9;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljo/b9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jo.x1, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class DiscoveryButtonActionFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final UiLinkAction uiLinkAction;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final BundleAndSaveOpenSheetActionFragment bundleAndSaveOpenSheetActionFragment;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final DemandSurgeOpenSheetActionFragment demandSurgeOpenSheetActionFragment;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final DiscoveryUILinkActionFragment discoveryUILinkActionFragment;

    public DiscoveryButtonActionFragment(@NotNull String __typename, UiLinkAction uiLinkAction, BundleAndSaveOpenSheetActionFragment bundleAndSaveOpenSheetActionFragment, DemandSurgeOpenSheetActionFragment demandSurgeOpenSheetActionFragment, DiscoveryUILinkActionFragment c37360b9) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.uiLinkAction = uiLinkAction;
        this.bundleAndSaveOpenSheetActionFragment = bundleAndSaveOpenSheetActionFragment;
        this.demandSurgeOpenSheetActionFragment = demandSurgeOpenSheetActionFragment;
        this.discoveryUILinkActionFragment = c37360b9;
    }

    /* renamed from: a, reason: from getter */
    public final BundleAndSaveOpenSheetActionFragment getBundleAndSaveOpenSheetActionFragment() {
        return this.bundleAndSaveOpenSheetActionFragment;
    }

    /* renamed from: b, reason: from getter */
    public final DemandSurgeOpenSheetActionFragment getDemandSurgeOpenSheetActionFragment() {
        return this.demandSurgeOpenSheetActionFragment;
    }

    /* renamed from: c, reason: from getter */
    public final DiscoveryUILinkActionFragment getDiscoveryUILinkActionFragment() {
        return this.discoveryUILinkActionFragment;
    }

    /* renamed from: d, reason: from getter */
    public final UiLinkAction getUiLinkAction() {
        return this.uiLinkAction;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscoveryButtonActionFragment)) {
            return false;
        }
        DiscoveryButtonActionFragment discoveryButtonActionFragment = (DiscoveryButtonActionFragment) other;
        return Intrinsics.m123810e(this.__typename, discoveryButtonActionFragment.__typename) && Intrinsics.m123810e(this.uiLinkAction, discoveryButtonActionFragment.uiLinkAction) && Intrinsics.m123810e(this.bundleAndSaveOpenSheetActionFragment, discoveryButtonActionFragment.bundleAndSaveOpenSheetActionFragment) && Intrinsics.m123810e(this.demandSurgeOpenSheetActionFragment, discoveryButtonActionFragment.demandSurgeOpenSheetActionFragment) && Intrinsics.m123810e(this.discoveryUILinkActionFragment, discoveryButtonActionFragment.discoveryUILinkActionFragment);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        UiLinkAction uiLinkAction = this.uiLinkAction;
        int iHashCode2 = (iHashCode + (uiLinkAction == null ? 0 : uiLinkAction.hashCode())) * 31;
        BundleAndSaveOpenSheetActionFragment bundleAndSaveOpenSheetActionFragment = this.bundleAndSaveOpenSheetActionFragment;
        int iHashCode3 = (iHashCode2 + (bundleAndSaveOpenSheetActionFragment == null ? 0 : bundleAndSaveOpenSheetActionFragment.hashCode())) * 31;
        DemandSurgeOpenSheetActionFragment demandSurgeOpenSheetActionFragment = this.demandSurgeOpenSheetActionFragment;
        int iHashCode4 = (iHashCode3 + (demandSurgeOpenSheetActionFragment == null ? 0 : demandSurgeOpenSheetActionFragment.hashCode())) * 31;
        DiscoveryUILinkActionFragment c37360b9 = this.discoveryUILinkActionFragment;
        return iHashCode4 + (c37360b9 != null ? c37360b9.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DiscoveryButtonActionFragment(__typename=" + this.__typename + ", uiLinkAction=" + this.uiLinkAction + ", bundleAndSaveOpenSheetActionFragment=" + this.bundleAndSaveOpenSheetActionFragment + ", demandSurgeOpenSheetActionFragment=" + this.demandSurgeOpenSheetActionFragment + ", discoveryUILinkActionFragment=" + this.discoveryUILinkActionFragment + ")";
    }
}
