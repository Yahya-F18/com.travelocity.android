package xl2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nd3.EGDSToolBarActionElement;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductBottomSheet.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b#\u0010\u0012R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u001b\u0010$\u001a\u0004\b\u0019\u0010%R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b&\u0010\u001cR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001d\u0010(¨\u0006)"}, m122960d2 = {"Lxl2/b;", "", "", "showBottomSheetToolBar", "", "title", "Lnd3/t;", "navigationIcon", "navigationIconContentDescription", "", "Lnd3/a;", "actions", "isFullScreenOverlay", "", "fullScreenOverlayMaxHeight", "<init>", "(ZLjava/lang/String;Lnd3/t;Ljava/lang/String;Ljava/util/List;ZF)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "e", "()Z", "b", "Ljava/lang/String;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lnd3/t;", "()Lnd3/t;", "d", "Ljava/util/List;", "()Ljava/util/List;", "g", "F", "()F", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xl2.b, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ProductBottomSheetAttributes {

    /* renamed from: h */
    public static final int f343398h = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean showBottomSheetToolBar;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String title;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC54971t navigationIcon;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String navigationIconContentDescription;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EGDSToolBarActionElement> actions;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean isFullScreenOverlay;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final float fullScreenOverlayMaxHeight;

    public ProductBottomSheetAttributes() {
        this(false, null, null, null, null, false, 0.0f, 127, null);
    }

    @NotNull
    /* renamed from: a */
    public final List<EGDSToolBarActionElement> m262554a() {
        return this.actions;
    }

    /* renamed from: b, reason: from getter */
    public final float getFullScreenOverlayMaxHeight() {
        return this.fullScreenOverlayMaxHeight;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC54971t getNavigationIcon() {
        return this.navigationIcon;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getNavigationIconContentDescription() {
        return this.navigationIconContentDescription;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getShowBottomSheetToolBar() {
        return this.showBottomSheetToolBar;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductBottomSheetAttributes)) {
            return false;
        }
        ProductBottomSheetAttributes productBottomSheetAttributes = (ProductBottomSheetAttributes) other;
        return this.showBottomSheetToolBar == productBottomSheetAttributes.showBottomSheetToolBar && Intrinsics.m123810e(this.title, productBottomSheetAttributes.title) && this.navigationIcon == productBottomSheetAttributes.navigationIcon && Intrinsics.m123810e(this.navigationIconContentDescription, productBottomSheetAttributes.navigationIconContentDescription) && Intrinsics.m123810e(this.actions, productBottomSheetAttributes.actions) && this.isFullScreenOverlay == productBottomSheetAttributes.isFullScreenOverlay && Float.compare(this.fullScreenOverlayMaxHeight, productBottomSheetAttributes.fullScreenOverlayMaxHeight) == 0;
    }

    /* renamed from: f, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getIsFullScreenOverlay() {
        return this.isFullScreenOverlay;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.showBottomSheetToolBar) * 31;
        String str = this.title;
        return ((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.navigationIcon.hashCode()) * 31) + this.navigationIconContentDescription.hashCode()) * 31) + this.actions.hashCode()) * 31) + Boolean.hashCode(this.isFullScreenOverlay)) * 31) + Float.hashCode(this.fullScreenOverlayMaxHeight);
    }

    @NotNull
    public String toString() {
        return "ProductBottomSheetAttributes(showBottomSheetToolBar=" + this.showBottomSheetToolBar + ", title=" + this.title + ", navigationIcon=" + this.navigationIcon + ", navigationIconContentDescription=" + this.navigationIconContentDescription + ", actions=" + this.actions + ", isFullScreenOverlay=" + this.isFullScreenOverlay + ", fullScreenOverlayMaxHeight=" + this.fullScreenOverlayMaxHeight + ")";
    }

    public ProductBottomSheetAttributes(boolean z14, String str, @NotNull EnumC54971t navigationIcon, @NotNull String navigationIconContentDescription, @NotNull List<EGDSToolBarActionElement> actions, boolean z15, float f14) {
        Intrinsics.checkNotNullParameter(navigationIcon, "navigationIcon");
        Intrinsics.checkNotNullParameter(navigationIconContentDescription, "navigationIconContentDescription");
        Intrinsics.checkNotNullParameter(actions, "actions");
        this.showBottomSheetToolBar = z14;
        this.title = str;
        this.navigationIcon = navigationIcon;
        this.navigationIconContentDescription = navigationIconContentDescription;
        this.actions = actions;
        this.isFullScreenOverlay = z15;
        this.fullScreenOverlayMaxHeight = f14;
    }

    public /* synthetic */ ProductBottomSheetAttributes(boolean z14, String str, EnumC54971t enumC54971t, String str2, List list, boolean z15, float f14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? true : z14, (i14 & 2) != 0 ? null : str, (i14 & 4) != 0 ? EnumC54971t.f217476f : enumC54971t, (i14 & 8) != 0 ? "" : str2, (i14 & 16) != 0 ? C41063f.m123527n() : list, (i14 & 32) != 0 ? false : z15, (i14 & 64) != 0 ? 0.95f : f14);
    }
}
