package com.expedia.legacy.search.recentSearch.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringProvider;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.flights.C14424R;
import com.expedia.legacy.search.recentSearch.p122vm.FlightRecentSearchViewHolderManager;
import com.expedia.legacy.search.recentSearch.p122vm.PackagesRecentSearchViewHolderManager;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import zs3.InterfaceC88517g;

/* compiled from: RecentSearchViewHolder.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0013\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u001b\u0010\u0016\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u000fR\u001b\u0010\u001b\u001a\u00020\u00178FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001e\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\r\u001a\u0004\b\u001d\u0010\u000fR\u001b\u0010!\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\r\u001a\u0004\b \u0010\u000fR\u001b\u0010&\u001a\u00020\"8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\r\u001a\u0004\b$\u0010%R\u001b\u0010)\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\r\u001a\u0004\b(\u0010\u000fR\u001b\u0010/\u001a\u00020*8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001b\u00104\u001a\u0002008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b2\u00103¨\u00065"}, m122960d2 = {"Lcom/expedia/legacy/search/recentSearch/view/RecentSearchViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroid/content/Context;", "context", "Landroid/view/View;", "itemView", "<init>", "(Landroid/content/Context;Landroid/view/View;)V", "", "setViewHolderForPackages", "()V", "Lcom/eg/android/ui/components/TextView;", "tripType$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getTripType", "()Lcom/eg/android/ui/components/TextView;", "tripType", "originLocation$delegate", "getOriginLocation", "originLocation", "destinationLocation$delegate", "getDestinationLocation", "destinationLocation", "Lcom/expedia/legacy/search/recentSearch/view/DateFormatterTextView;", "dateRange$delegate", "getDateRange", "()Lcom/expedia/legacy/search/recentSearch/view/DateFormatterTextView;", "dateRange", "travelerCount$delegate", "getTravelerCount", AppsFlyerConstants.TRAVELER_COUNT, "flightClass$delegate", "getFlightClass", "flightClass", "Landroid/widget/ImageView;", "arrowIcon$delegate", "getArrowIcon", "()Landroid/widget/ImageView;", "arrowIcon", "separator$delegate", "getSeparator", "separator", "Lcom/expedia/legacy/search/recentSearch/vm/FlightRecentSearchViewHolderManager;", "manager$delegate", "Lkotlin/Lazy;", "getManager", "()Lcom/expedia/legacy/search/recentSearch/vm/FlightRecentSearchViewHolderManager;", "manager", "Lcom/expedia/legacy/search/recentSearch/vm/PackagesRecentSearchViewHolderManager;", "packageManager$delegate", "getPackageManager", "()Lcom/expedia/legacy/search/recentSearch/vm/PackagesRecentSearchViewHolderManager;", "packageManager", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class RecentSearchViewHolder extends RecyclerView.AbstractC4667e0 {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(RecentSearchViewHolder.class, "tripType", "getTripType()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(RecentSearchViewHolder.class, "originLocation", "getOriginLocation()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(RecentSearchViewHolder.class, "destinationLocation", "getDestinationLocation()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(RecentSearchViewHolder.class, "dateRange", "getDateRange()Lcom/expedia/legacy/search/recentSearch/view/DateFormatterTextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(RecentSearchViewHolder.class, AppsFlyerConstants.TRAVELER_COUNT, "getTravelerCount()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(RecentSearchViewHolder.class, "flightClass", "getFlightClass()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(RecentSearchViewHolder.class, "arrowIcon", "getArrowIcon()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(RecentSearchViewHolder.class, "separator", "getSeparator()Lcom/eg/android/ui/components/TextView;", 0))};
    public static final int $stable = 8;

    /* renamed from: arrowIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty arrowIcon;

    /* renamed from: dateRange$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty dateRange;

    /* renamed from: destinationLocation$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty destinationLocation;

    /* renamed from: flightClass$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty flightClass;

    /* renamed from: manager$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy manager;

    /* renamed from: originLocation$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty originLocation;

    /* renamed from: packageManager$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy packageManager;

    /* renamed from: separator$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty separator;

    /* renamed from: travelerCount$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty travelerCount;

    /* renamed from: tripType$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty tripType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentSearchViewHolder(@NotNull final Context context, @NotNull final View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.tripType = KotterKnifeKt.bindView(this, C14424R.id.recent_search_trip);
        this.originLocation = KotterKnifeKt.bindView(this, C14424R.id.recent_search_origin);
        this.destinationLocation = KotterKnifeKt.bindView(this, C14424R.id.recent_search_destination);
        this.dateRange = KotterKnifeKt.bindView(this, C14424R.id.recent_search_date);
        this.travelerCount = KotterKnifeKt.bindView(this, C14424R.id.recent_search_traveler_count);
        this.flightClass = KotterKnifeKt.bindView(this, C14424R.id.recent_search_class);
        this.arrowIcon = KotterKnifeKt.bindView(this, C14424R.id.recent_search_one_way_arrow);
        this.separator = KotterKnifeKt.bindView(this, C14424R.id.recent_search_origin_destination_separator);
        this.manager = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.legacy.search.recentSearch.view.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RecentSearchViewHolder.manager_delegate$lambda$0(context, this, itemView);
            }
        });
        this.packageManager = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.legacy.search.recentSearch.view.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RecentSearchViewHolder.packageManager_delegate$lambda$1(context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlightRecentSearchViewHolderManager manager_delegate$lambda$0(Context context, final RecentSearchViewHolder recentSearchViewHolder, View view) {
        FlightRecentSearchViewHolderManager flightRecentSearchViewHolderManager = new FlightRecentSearchViewHolderManager(new StringProvider(context));
        ObservableViewExtensionsKt.subscribeText(flightRecentSearchViewHolderManager.getOriginObservable(), recentSearchViewHolder.getOriginLocation());
        ObservableViewExtensionsKt.subscribeText(flightRecentSearchViewHolderManager.getDestinationObservable(), recentSearchViewHolder.getDestinationLocation());
        flightRecentSearchViewHolderManager.getDateRangeObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.recentSearch.view.RecentSearchViewHolder$manager$2$1
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<LocalDate, LocalDate> pair) {
                this.this$0.getDateRange().setDate(pair.m122970e(), pair.m122971f());
            }
        });
        ObservableViewExtensionsKt.subscribeText(flightRecentSearchViewHolderManager.getTravelerCountObservable(), recentSearchViewHolder.getTravelerCount());
        ObservableViewExtensionsKt.subscribeText(flightRecentSearchViewHolderManager.getClassObservable(), recentSearchViewHolder.getFlightClass());
        flightRecentSearchViewHolderManager.getArrowIconObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.recentSearch.view.RecentSearchViewHolder$manager$2$2
            @Override // zs3.InterfaceC88517g
            public final void accept(Integer num) {
                this.this$0.getArrowIcon().setVisibility(0);
                ImageView arrowIcon = this.this$0.getArrowIcon();
                Intrinsics.m123812g(num);
                arrowIcon.setImageResource(num.intValue());
            }
        });
        ObservableViewExtensionsKt.subscribeText(flightRecentSearchViewHolderManager.getTripTypeString(), recentSearchViewHolder.getTripType());
        ObservableViewExtensionsKt.subscribeContentDescription(flightRecentSearchViewHolderManager.getContentDescriptionObservable(), view);
        return flightRecentSearchViewHolderManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackagesRecentSearchViewHolderManager packageManager_delegate$lambda$1(Context context) {
        return new PackagesRecentSearchViewHolderManager(new StringProvider(context));
    }

    @NotNull
    public final ImageView getArrowIcon() {
        return (ImageView) this.arrowIcon.getValue(this, $$delegatedProperties[6]);
    }

    @NotNull
    public final DateFormatterTextView getDateRange() {
        return (DateFormatterTextView) this.dateRange.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final TextView getDestinationLocation() {
        return (TextView) this.destinationLocation.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final TextView getFlightClass() {
        return (TextView) this.flightClass.getValue(this, $$delegatedProperties[5]);
    }

    @NotNull
    public final FlightRecentSearchViewHolderManager getManager() {
        return (FlightRecentSearchViewHolderManager) this.manager.getValue();
    }

    @NotNull
    public final TextView getOriginLocation() {
        return (TextView) this.originLocation.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final PackagesRecentSearchViewHolderManager getPackageManager() {
        return (PackagesRecentSearchViewHolderManager) this.packageManager.getValue();
    }

    @NotNull
    public final TextView getSeparator() {
        return (TextView) this.separator.getValue(this, $$delegatedProperties[7]);
    }

    @NotNull
    public final TextView getTravelerCount() {
        return (TextView) this.travelerCount.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final TextView getTripType() {
        return (TextView) this.tripType.getValue(this, $$delegatedProperties[0]);
    }

    public final void setViewHolderForPackages() {
        getOriginLocation().setText(getPackageManager().getOrigin());
        getDestinationLocation().setText(getPackageManager().getDestination());
        CharSequence text = getOriginLocation().getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (text.length() == 0) {
            getOriginLocation().setVisibility(8);
            getSeparator().setVisibility(8);
        } else {
            getOriginLocation().setVisibility(0);
            getSeparator().setVisibility(0);
        }
        getDateRange().setDate(getPackageManager().getDateRange().m122970e(), getPackageManager().getDateRange().m122971f());
        getTravelerCount().setText(getPackageManager().getTravelerCountString());
        getFlightClass().setText(getPackageManager().getCabinClass());
        getTripType().setText(getPackageManager().getPackageTypeString());
        this.itemView.setContentDescription(getPackageManager().getContentDescription());
    }
}
