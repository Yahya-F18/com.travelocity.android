package com.expedia.hotels.searchresults.cell.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.data.Icon;
import com.expedia.bookings.data.hotels.PropertyEnrichedMessage;
import com.expedia.bookings.factory.UDSTypographyFactoryImpl;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.widget.StarRatingBar;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.searchresults.cell.HotelViewModel;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.android.p064ui.components.TextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.C7557v;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelCellNameStarAmenityDistance.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 J\u0010\u0010!\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010\"\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010#\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0018\u0010$\u001a\u00020\u001e2\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&H\u0002R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0018\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u0019\u0010\u0011R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, m122960d2 = {"Lcom/expedia/hotels/searchresults/cell/widget/HotelCellNameStarAmenityDistance;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "enrichedMessageLayout", "Landroid/widget/LinearLayout;", "getEnrichedMessageLayout", "()Landroid/widget/LinearLayout;", "enrichedMessageLayout$delegate", "Lkotlin/properties/ReadOnlyProperty;", "hotelNameTextView", "Lcom/eg/android/ui/components/TextView;", "getHotelNameTextView", "()Lcom/eg/android/ui/components/TextView;", "hotelNameTextView$delegate", "ratingBar", "Lcom/expedia/bookings/widget/StarRatingBar;", "getRatingBar", "()Lcom/expedia/bookings/widget/StarRatingBar;", "ratingBar$delegate", "neighborhoodNameOrDistanceFromLocationTextView", "getNeighborhoodNameOrDistanceFromLocationTextView", "neighborhoodNameOrDistanceFromLocationTextView$delegate", "namedDrawableFinder", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "update", "", "viewModel", "Lcom/expedia/hotels/searchresults/cell/HotelViewModel;", "updateAmenityAndDistance", "updateStarRating", "updateStarAndDistanceVisibility", "updateFeatureMessages", "featureMessages", "", "Lcom/expedia/bookings/data/hotels/PropertyEnrichedMessage;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelCellNameStarAmenityDistance extends ConstraintLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(HotelCellNameStarAmenityDistance.class, "enrichedMessageLayout", "getEnrichedMessageLayout()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelCellNameStarAmenityDistance.class, "hotelNameTextView", "getHotelNameTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelCellNameStarAmenityDistance.class, "ratingBar", "getRatingBar()Lcom/expedia/bookings/widget/StarRatingBar;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelCellNameStarAmenityDistance.class, "neighborhoodNameOrDistanceFromLocationTextView", "getNeighborhoodNameOrDistanceFromLocationTextView()Lcom/eg/android/ui/components/TextView;", 0))};
    public static final int $stable = 8;

    /* renamed from: enrichedMessageLayout$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty enrichedMessageLayout;

    /* renamed from: hotelNameTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty hotelNameTextView;

    @NotNull
    private final NamedDrawableFinder namedDrawableFinder;

    /* renamed from: neighborhoodNameOrDistanceFromLocationTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty neighborhoodNameOrDistanceFromLocationTextView;

    /* renamed from: ratingBar$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty ratingBar;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelCellNameStarAmenityDistance(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.enrichedMessageLayout = KotterKnifeKt.bindView(this, C15181R.id.enriched_messages_layout);
        this.hotelNameTextView = KotterKnifeKt.bindView(this, C15181R.id.hotel_name);
        this.ratingBar = KotterKnifeKt.bindView(this, C15181R.id.star_rating_bar);
        this.neighborhoodNameOrDistanceFromLocationTextView = KotterKnifeKt.bindView(this, C15181R.id.hotel_neighborhood_or_distance_from_location);
        this.namedDrawableFinder = new NamedDrawableFinder(context);
        View.inflate(context, C15181R.layout.hotel_cell_name_star_amenity_distance, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C15181R.styleable.HotelCellNameStarAmenityDistance, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int i14 = typedArrayObtainStyledAttributes.getInt(C15181R.styleable.HotelCellNameStarAmenityDistance_hotel_name_max_line, 2);
        int i15 = typedArrayObtainStyledAttributes.getInt(C15181R.styleable.HotelCellNameStarAmenityDistance_hotel_name_text_color, getHotelNameTextView().getCurrentTextColor());
        int i16 = typedArrayObtainStyledAttributes.getInt(C15181R.styleable.HotelCellNameStarAmenityDistance_hotel_neighborhood_text_color, getNeighborhoodNameOrDistanceFromLocationTextView().getCurrentTextColor());
        getHotelNameTextView().setTextColor(i15);
        getNeighborhoodNameOrDistanceFromLocationTextView().setTextColor(i16);
        getHotelNameTextView().setMaxLines(i14);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final LinearLayout getEnrichedMessageLayout() {
        return (LinearLayout) this.enrichedMessageLayout.getValue(this, $$delegatedProperties[0]);
    }

    private final void updateAmenityAndDistance(HotelViewModel viewModel) {
        if (viewModel.isShowHotelHotelDistance()) {
            getNeighborhoodNameOrDistanceFromLocationTextView().setText(viewModel.distanceFromCurrentLocation());
        } else {
            getNeighborhoodNameOrDistanceFromLocationTextView().setText(viewModel.getNeighborhoodName());
        }
        getNeighborhoodNameOrDistanceFromLocationTextView().setVisibility(0);
    }

    private final void updateFeatureMessages(List<PropertyEnrichedMessage> featureMessages) {
        List<PropertyEnrichedMessage> list = featureMessages;
        if (list == null || list.isEmpty()) {
            getEnrichedMessageLayout().setVisibility(8);
            return;
        }
        getEnrichedMessageLayout().setVisibility(0);
        LinearLayout enrichedMessageLayout = getEnrichedMessageLayout();
        Context context = getContext();
        Intrinsics.m123813h(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        C7557v c7557v = new C7557v(enrichedMessageLayout, new UDSTypographyFactoryImpl((AppCompatActivity) context));
        List<PropertyEnrichedMessage> list2 = featureMessages;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (PropertyEnrichedMessage propertyEnrichedMessage : list2) {
            String text = propertyEnrichedMessage.getText();
            NamedDrawableFinder namedDrawableFinder = this.namedDrawableFinder;
            Icon icon = propertyEnrichedMessage.getIcon();
            arrayList.add(new Pair<>(text, namedDrawableFinder.getIconDrawableIdFromName(icon != null ? icon.getId() : null)));
        }
        c7557v.m31537a(arrayList, C18515R.color.neutral__white);
    }

    private final void updateStarAndDistanceVisibility(HotelViewModel viewModel) {
        if (viewModel.isShowHotelHotelDistance() || viewModel.getNeighborhoodName().length() != 0 || viewModel.getShowStarRating()) {
            return;
        }
        getRatingBar().setVisibility(8);
        getNeighborhoodNameOrDistanceFromLocationTextView().setVisibility(8);
    }

    private final void updateStarRating(HotelViewModel viewModel) throws Resources.NotFoundException {
        getRatingBar().convertStarToCircleIfApplicable(viewModel.shouldShowCircleForRatings());
        ViewExtensionsKt.setVisibility(getRatingBar(), viewModel.getShowStarRating());
        getRatingBar().setRating(viewModel.getHotelStarRating());
        getRatingBar().setStarColor(viewModel.getStarRatingColor());
    }

    @NotNull
    public final TextView getHotelNameTextView() {
        return (TextView) this.hotelNameTextView.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final TextView getNeighborhoodNameOrDistanceFromLocationTextView() {
        return (TextView) this.neighborhoodNameOrDistanceFromLocationTextView.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final StarRatingBar getRatingBar() {
        return (StarRatingBar) this.ratingBar.getValue(this, $$delegatedProperties[2]);
    }

    public final void update(@NotNull HotelViewModel viewModel) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        updateFeatureMessages(viewModel.getHotel().getFeaturedMessages());
        getHotelNameTextView().setText(viewModel.getHotelName());
        updateStarRating(viewModel);
        updateAmenityAndDistance(viewModel);
        updateStarAndDistanceVisibility(viewModel);
    }
}
