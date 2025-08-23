package ig2;

import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import jg2.InterfaceC36605c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sy.ListingsToggle;
import sy.LodgingOfferFilters;
import sy.PropertyUnitCategorization;
import tz2.InterfaceC74590v;

/* compiled from: PropertyUnitCategorizationViewModel.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u0001BG\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0016\u001a\u00028\u0000\"\b\b\u0000\u0010\u0013*\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lig2/d7;", "Landroidx/lifecycle/g1$d;", "", "Lsy/np$b;", "categorizedListings", "Ljg2/c;", "galleryAnalyticsHandler", "Lsy/v3;", "listingsToggle", "Lsy/w6;", "lodgingOfferFilters", "Ltz2/v;", "tracking", "Lkotlin/Function0;", "", "onShowFewerRooms", "<init>", "(Ljava/util/List;Ljg2/c;Lsy/v3;Lsy/w6;Ltz2/v;Lkotlin/jvm/functions/Function0;)V", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "b", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljg2/c;", "d", "Lsy/v3;", "e", "Lsy/w6;", PhoneLaunchActivity.TAG, "Ltz2/v;", "g", "Lkotlin/jvm/functions/Function0;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ig2.d7 */
/* loaded from: classes19.dex */
public final class C34265d7 extends C4095g1.d {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<PropertyUnitCategorization.CategorizedListing> categorizedListings;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC36605c galleryAnalyticsHandler;

    /* renamed from: d, reason: from kotlin metadata */
    public final ListingsToggle listingsToggle;

    /* renamed from: e, reason: from kotlin metadata */
    public final LodgingOfferFilters lodgingOfferFilters;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onShowFewerRooms;

    public C34265d7(@NotNull List<PropertyUnitCategorization.CategorizedListing> categorizedListings, @NotNull InterfaceC36605c galleryAnalyticsHandler, ListingsToggle listingsToggle, LodgingOfferFilters lodgingOfferFilters, @NotNull InterfaceC74590v tracking, @NotNull Function0<Unit> onShowFewerRooms) {
        Intrinsics.checkNotNullParameter(categorizedListings, "categorizedListings");
        Intrinsics.checkNotNullParameter(galleryAnalyticsHandler, "galleryAnalyticsHandler");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(onShowFewerRooms, "onShowFewerRooms");
        this.categorizedListings = categorizedListings;
        this.galleryAnalyticsHandler = galleryAnalyticsHandler;
        this.listingsToggle = listingsToggle;
        this.lodgingOfferFilters = lodgingOfferFilters;
        this.tracking = tracking;
        this.onShowFewerRooms = onShowFewerRooms;
    }

    @Override // androidx.view.C4095g1.d, androidx.view.C4095g1.c
    @NotNull
    public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new C34253c7(this.categorizedListings, this.galleryAnalyticsHandler, this.listingsToggle, this.lodgingOfferFilters, this.tracking, this.onShowFewerRooms);
    }
}
