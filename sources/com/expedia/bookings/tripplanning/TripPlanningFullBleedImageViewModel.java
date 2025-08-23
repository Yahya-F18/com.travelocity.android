package com.expedia.bookings.tripplanning;

import a53.InterfaceC0275d;
import android.content.Context;
import android.view.View;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.launch.trip.TripLaunchTracking;
import com.expedia.bookings.p090vo.SearchHistoryFilter;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import e53.EnumC24123c;
import io.ably.lib.transport.Defaults;
import j33.InterfaceViewOnClickListenerC36110c;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q23.InterfaceViewOnClickListenerC61881c;
import x23.EGDSBadgeInfo;

/* compiled from: TripPlanningFullBleedImageViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÂ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\tHÂ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u000bHÂ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\rHÂ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0012\u0010%\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b%\u0010&Jf\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b)\u0010\u0014J\u0010\u0010+\u001a\u00020*HÖ\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b/\u00100R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u00101\u001a\u0004\b2\u0010!R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u00103\u001a\u0004\b4\u0010#R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u00103\u001a\u0004\b5\u0010#R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00106R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00107R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00108R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00109R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010:\u001a\u0004\b;\u0010&R\"\u0010<\u001a\u00020*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010,\"\u0004\b?\u0010@R \u0010C\u001a\b\u0012\u0004\u0012\u00020B0A8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\"\u0010H\u001a\n\u0012\u0004\u0012\u00020G\u0018\u00010A8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bH\u0010D\u001a\u0004\bI\u0010FR\u001c\u0010J\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\bJ\u00103\u001a\u0004\bK\u0010#R\u001c\u0010L\u001a\u0004\u0018\u00010B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u001c\u0010Q\u001a\u0004\u0018\u00010P8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\"\u0010V\u001a\n\u0012\u0004\u0012\u00020U\u0018\u00010A8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bV\u0010D\u001a\u0004\bW\u0010FR\u001c\u0010Y\u001a\u0004\u0018\u00010X8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\¨\u0006]"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/TripPlanningFullBleedImageViewModel;", "Lj33/c;", "Lcom/expedia/bookings/data/DrawableResource;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "", "primaryText", "secondaryText", "", "tripName", "Lcom/expedia/bookings/vo/SearchHistoryFilter;", "filter", "Lcom/expedia/bookings/tripplanning/TripPlanningRouter;", "router", "Lcom/expedia/bookings/launch/trip/TripLaunchTracking;", "tripLaunchTracking", "", "tag", "<init>", "(Lcom/expedia/bookings/data/DrawableResource;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/String;Lcom/expedia/bookings/vo/SearchHistoryFilter;Lcom/expedia/bookings/tripplanning/TripPlanningRouter;Lcom/expedia/bookings/launch/trip/TripLaunchTracking;Ljava/lang/Object;)V", "component4", "()Ljava/lang/String;", "component5", "()Lcom/expedia/bookings/vo/SearchHistoryFilter;", "component6", "()Lcom/expedia/bookings/tripplanning/TripPlanningRouter;", "component7", "()Lcom/expedia/bookings/launch/trip/TripLaunchTracking;", "Landroid/view/View;", Defaults.ABLY_VERSION_PARAM, "", "onClick", "(Landroid/view/View;)V", "component1", "()Lcom/expedia/bookings/data/DrawableResource;", "component2", "()Ljava/lang/CharSequence;", "component3", "component8", "()Ljava/lang/Object;", "copy", "(Lcom/expedia/bookings/data/DrawableResource;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/String;Lcom/expedia/bookings/vo/SearchHistoryFilter;Lcom/expedia/bookings/tripplanning/TripPlanningRouter;Lcom/expedia/bookings/launch/trip/TripLaunchTracking;Ljava/lang/Object;)Lcom/expedia/bookings/tripplanning/TripPlanningFullBleedImageViewModel;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/DrawableResource;", "getImage", "Ljava/lang/CharSequence;", "getPrimaryText", "getSecondaryText", "Ljava/lang/String;", "Lcom/expedia/bookings/vo/SearchHistoryFilter;", "Lcom/expedia/bookings/tripplanning/TripPlanningRouter;", "Lcom/expedia/bookings/launch/trip/TripLaunchTracking;", "Ljava/lang/Object;", "getTag", "position", "I", "getPosition", "setPosition", "(I)V", "", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "badges", "Ljava/util/List;", "getBadges", "()Ljava/util/List;", "Lx23/b;", "topBadges", "getTopBadges", "tripsViewContentItemPrimaryText", "getTripsViewContentItemPrimaryText", "timerIcon", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getTimerIcon", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "Lq23/c;", "inviteButton", "Lq23/c;", "getInviteButton", "()Lq23/c;", "La53/d;", "enrichedSecondaries", "getEnrichedSecondaries", "Le53/c;", "layoutTheme", "Le53/c;", "getLayoutTheme", "()Le53/c;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TripPlanningFullBleedImageViewModel implements InterfaceViewOnClickListenerC36110c {
    public static final int $stable = 8;

    @NotNull
    private final List<DrawableResource.ResIdHolder> badges;
    private final List<InterfaceC0275d> enrichedSecondaries;

    @NotNull
    private final SearchHistoryFilter filter;

    @NotNull
    private final DrawableResource image;
    private final InterfaceViewOnClickListenerC61881c inviteButton;
    private final EnumC24123c layoutTheme;
    private int position;
    private final CharSequence primaryText;

    @NotNull
    private final TripPlanningRouter router;
    private final CharSequence secondaryText;
    private final Object tag;
    private final DrawableResource.ResIdHolder timerIcon;
    private final List<EGDSBadgeInfo> topBadges;

    @NotNull
    private final TripLaunchTracking tripLaunchTracking;

    @NotNull
    private final String tripName;
    private final CharSequence tripsViewContentItemPrimaryText;

    public TripPlanningFullBleedImageViewModel(@NotNull DrawableResource image, CharSequence charSequence, CharSequence charSequence2, @NotNull String tripName, @NotNull SearchHistoryFilter filter, @NotNull TripPlanningRouter router, @NotNull TripLaunchTracking tripLaunchTracking, Object obj) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(tripName, "tripName");
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(router, "router");
        Intrinsics.checkNotNullParameter(tripLaunchTracking, "tripLaunchTracking");
        this.image = image;
        this.primaryText = charSequence;
        this.secondaryText = charSequence2;
        this.tripName = tripName;
        this.filter = filter;
        this.router = router;
        this.tripLaunchTracking = tripLaunchTracking;
        this.tag = obj;
        this.badges = C41063f.m123527n();
        this.topBadges = C41063f.m123527n();
    }

    /* renamed from: component4, reason: from getter */
    private final String getTripName() {
        return this.tripName;
    }

    /* renamed from: component5, reason: from getter */
    private final SearchHistoryFilter getFilter() {
        return this.filter;
    }

    /* renamed from: component6, reason: from getter */
    private final TripPlanningRouter getRouter() {
        return this.router;
    }

    /* renamed from: component7, reason: from getter */
    private final TripLaunchTracking getTripLaunchTracking() {
        return this.tripLaunchTracking;
    }

    public static /* synthetic */ TripPlanningFullBleedImageViewModel copy$default(TripPlanningFullBleedImageViewModel tripPlanningFullBleedImageViewModel, DrawableResource drawableResource, CharSequence charSequence, CharSequence charSequence2, String str, SearchHistoryFilter searchHistoryFilter, TripPlanningRouter tripPlanningRouter, TripLaunchTracking tripLaunchTracking, Object obj, int i14, Object obj2) {
        if ((i14 & 1) != 0) {
            drawableResource = tripPlanningFullBleedImageViewModel.image;
        }
        if ((i14 & 2) != 0) {
            charSequence = tripPlanningFullBleedImageViewModel.primaryText;
        }
        if ((i14 & 4) != 0) {
            charSequence2 = tripPlanningFullBleedImageViewModel.secondaryText;
        }
        if ((i14 & 8) != 0) {
            str = tripPlanningFullBleedImageViewModel.tripName;
        }
        if ((i14 & 16) != 0) {
            searchHistoryFilter = tripPlanningFullBleedImageViewModel.filter;
        }
        if ((i14 & 32) != 0) {
            tripPlanningRouter = tripPlanningFullBleedImageViewModel.router;
        }
        if ((i14 & 64) != 0) {
            tripLaunchTracking = tripPlanningFullBleedImageViewModel.tripLaunchTracking;
        }
        if ((i14 & 128) != 0) {
            obj = tripPlanningFullBleedImageViewModel.tag;
        }
        TripLaunchTracking tripLaunchTracking2 = tripLaunchTracking;
        Object obj3 = obj;
        SearchHistoryFilter searchHistoryFilter2 = searchHistoryFilter;
        TripPlanningRouter tripPlanningRouter2 = tripPlanningRouter;
        return tripPlanningFullBleedImageViewModel.copy(drawableResource, charSequence, charSequence2, str, searchHistoryFilter2, tripPlanningRouter2, tripLaunchTracking2, obj3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final DrawableResource getImage() {
        return this.image;
    }

    /* renamed from: component2, reason: from getter */
    public final CharSequence getPrimaryText() {
        return this.primaryText;
    }

    /* renamed from: component3, reason: from getter */
    public final CharSequence getSecondaryText() {
        return this.secondaryText;
    }

    /* renamed from: component8, reason: from getter */
    public final Object getTag() {
        return this.tag;
    }

    @NotNull
    public final TripPlanningFullBleedImageViewModel copy(@NotNull DrawableResource image, CharSequence primaryText, CharSequence secondaryText, @NotNull String tripName, @NotNull SearchHistoryFilter filter, @NotNull TripPlanningRouter router, @NotNull TripLaunchTracking tripLaunchTracking, Object tag) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(tripName, "tripName");
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(router, "router");
        Intrinsics.checkNotNullParameter(tripLaunchTracking, "tripLaunchTracking");
        return new TripPlanningFullBleedImageViewModel(image, primaryText, secondaryText, tripName, filter, router, tripLaunchTracking, tag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripPlanningFullBleedImageViewModel)) {
            return false;
        }
        TripPlanningFullBleedImageViewModel tripPlanningFullBleedImageViewModel = (TripPlanningFullBleedImageViewModel) other;
        return Intrinsics.m123810e(this.image, tripPlanningFullBleedImageViewModel.image) && Intrinsics.m123810e(this.primaryText, tripPlanningFullBleedImageViewModel.primaryText) && Intrinsics.m123810e(this.secondaryText, tripPlanningFullBleedImageViewModel.secondaryText) && Intrinsics.m123810e(this.tripName, tripPlanningFullBleedImageViewModel.tripName) && Intrinsics.m123810e(this.filter, tripPlanningFullBleedImageViewModel.filter) && Intrinsics.m123810e(this.router, tripPlanningFullBleedImageViewModel.router) && Intrinsics.m123810e(this.tripLaunchTracking, tripPlanningFullBleedImageViewModel.tripLaunchTracking) && Intrinsics.m123810e(this.tag, tripPlanningFullBleedImageViewModel.tag);
    }

    @Override // j33.InterfaceViewOnClickListenerC36110c
    @NotNull
    public List<DrawableResource.ResIdHolder> getBadges() {
        return this.badges;
    }

    @Override // j33.InterfaceViewOnClickListenerC36110c
    public List<InterfaceC0275d> getEnrichedSecondaries() {
        return this.enrichedSecondaries;
    }

    @Override // j33.InterfaceViewOnClickListenerC36110c
    @NotNull
    public DrawableResource getImage() {
        return this.image;
    }

    @Override // j33.InterfaceViewOnClickListenerC36110c
    public boolean getImportantForAccessibility() {
        return InterfaceViewOnClickListenerC36110c.a.m108079a(this);
    }

    @Override // j33.InterfaceViewOnClickListenerC36110c
    public InterfaceViewOnClickListenerC61881c getInviteButton() {
        return this.inviteButton;
    }

    @Override // j33.InterfaceViewOnClickListenerC36110c
    public EnumC24123c getLayoutTheme() {
        return this.layoutTheme;
    }

    public final int getPosition() {
        return this.position;
    }

    @Override // j33.InterfaceViewOnClickListenerC36110c
    public CharSequence getPrimaryText() {
        return this.primaryText;
    }

    @Override // j33.InterfaceViewOnClickListenerC36110c
    public CharSequence getSecondaryText() {
        return this.secondaryText;
    }

    @Override // j33.InterfaceViewOnClickListenerC36110c
    public boolean getShowScrim() {
        return InterfaceViewOnClickListenerC36110c.a.m108080b(this);
    }

    @Override // kotlin.InterfaceC7551p
    public Object getTag() {
        return this.tag;
    }

    @Override // j33.InterfaceViewOnClickListenerC36110c
    public DrawableResource.ResIdHolder getTimerIcon() {
        return this.timerIcon;
    }

    @Override // j33.InterfaceViewOnClickListenerC36110c
    public List<EGDSBadgeInfo> getTopBadges() {
        return this.topBadges;
    }

    @Override // j33.InterfaceViewOnClickListenerC36110c
    public CharSequence getTripsViewContentItemPrimaryText() {
        return this.tripsViewContentItemPrimaryText;
    }

    public int hashCode() {
        int iHashCode = this.image.hashCode() * 31;
        CharSequence charSequence = this.primaryText;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        CharSequence charSequence2 = this.secondaryText;
        int iHashCode3 = (((((((((iHashCode2 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31) + this.tripName.hashCode()) * 31) + this.filter.hashCode()) * 31) + this.router.hashCode()) * 31) + this.tripLaunchTracking.hashCode()) * 31;
        Object obj = this.tag;
        return iHashCode3 + (obj != null ? obj.hashCode() : 0);
    }

    @Override // j33.InterfaceViewOnClickListenerC36110c
    public boolean isEnabled() {
        return InterfaceViewOnClickListenerC36110c.a.m108081c(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v14) {
        Intrinsics.checkNotNullParameter(v14, "v");
        TripPlanningRouter tripPlanningRouter = this.router;
        Context context = v14.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        tripPlanningRouter.launchTripPlanningOverview(context, this.filter, this.tripName);
        this.tripLaunchTracking.trackTripPlanningClick(this.position);
    }

    public final void setPosition(int i14) {
        this.position = i14;
    }

    @NotNull
    public String toString() {
        DrawableResource drawableResource = this.image;
        CharSequence charSequence = this.primaryText;
        CharSequence charSequence2 = this.secondaryText;
        return "TripPlanningFullBleedImageViewModel(image=" + drawableResource + ", primaryText=" + ((Object) charSequence) + ", secondaryText=" + ((Object) charSequence2) + ", tripName=" + this.tripName + ", filter=" + this.filter + ", router=" + this.router + ", tripLaunchTracking=" + this.tripLaunchTracking + ", tag=" + this.tag + ")";
    }

    public /* synthetic */ TripPlanningFullBleedImageViewModel(DrawableResource drawableResource, CharSequence charSequence, CharSequence charSequence2, String str, SearchHistoryFilter searchHistoryFilter, TripPlanningRouter tripPlanningRouter, TripLaunchTracking tripLaunchTracking, Object obj, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(drawableResource, charSequence, charSequence2, str, searchHistoryFilter, tripPlanningRouter, tripLaunchTracking, (i14 & 128) != 0 ? null : obj);
    }
}
