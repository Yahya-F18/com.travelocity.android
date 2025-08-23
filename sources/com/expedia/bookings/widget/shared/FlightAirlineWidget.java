package com.expedia.bookings.widget.shared;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.bitmaps.PicassoHelper;
import com.expedia.bookings.data.flights.Airline;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.p063eg.android.p064ui.components.TextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightAirlineWidget.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0010B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\t¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/widget/shared/FlightAirlineWidget;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "update", "", "airlines", "", "Lcom/expedia/bookings/data/flights/Airline;", "isEarnMessageVisible", "", "addAirlineViewWithMultipleCarriersImage", "AirlineView", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightAirlineWidget extends LinearLayout {
    public static final int $stable = 0;

    /* compiled from: FlightAirlineWidget.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/widget/shared/FlightAirlineWidget$AirlineView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "airlineName", "Lcom/eg/android/ui/components/TextView;", "getAirlineName", "()Lcom/eg/android/ui/components/TextView;", "airlineName$delegate", "Lkotlin/properties/ReadOnlyProperty;", "airlineLogoImageView", "Landroid/widget/ImageView;", "getAirlineLogoImageView", "()Landroid/widget/ImageView;", "airlineLogoImageView$delegate", "bind", "", "airline", "Lcom/expedia/bookings/data/flights/Airline;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class AirlineView extends LinearLayout {
        static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(AirlineView.class, "airlineName", "getAirlineName()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(AirlineView.class, "airlineLogoImageView", "getAirlineLogoImageView()Landroid/widget/ImageView;", 0))};
        public static final int $stable = 8;

        /* renamed from: airlineLogoImageView$delegate, reason: from kotlin metadata */
        @NotNull
        private final ReadOnlyProperty airlineLogoImageView;

        /* renamed from: airlineName$delegate, reason: from kotlin metadata */
        @NotNull
        private final ReadOnlyProperty airlineName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AirlineView(@NotNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            Intrinsics.checkNotNullParameter(context, "context");
            this.airlineName = KotterKnifeKt.bindView(this, C9869R.id.airline_text_view);
            this.airlineLogoImageView = KotterKnifeKt.bindView(this, C9869R.id.airline_logo_image_view);
            View.inflate(context, C9869R.layout.section_airline_logo_name_row, this);
            setOrientation(0);
            setGravity(16);
        }

        public final void bind(@NotNull Airline airline) {
            Intrinsics.checkNotNullParameter(airline, "airline");
            getAirlineName().setText(airline.airlineName);
            if (airline.airlineName.equals(getContext().getString(C9869R.string.multiple_carriers_text))) {
                new PicassoHelper.Builder(getAirlineLogoImageView()).build().load(C9869R.drawable.multi_carrier_icon);
            } else if (airline.airlineLogoUrl != null) {
                new PicassoHelper.Builder(getAirlineLogoImageView()).setPlaceholder(C9869R.drawable.ic_airline_backup).build().load(airline.airlineLogoUrl);
            } else {
                new PicassoHelper.Builder(getAirlineLogoImageView()).build().load(C9869R.drawable.ic_airline_backup);
            }
        }

        @NotNull
        public final ImageView getAirlineLogoImageView() {
            return (ImageView) this.airlineLogoImageView.getValue(this, $$delegatedProperties[1]);
        }

        @NotNull
        public final TextView getAirlineName() {
            return (TextView) this.airlineName.getValue(this, $$delegatedProperties[0]);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightAirlineWidget(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void addAirlineViewWithMultipleCarriersImage() {
        removeAllViews();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        AirlineView airlineView = new AirlineView(context, null);
        airlineView.bind(new Airline(getContext().getString(C9869R.string.multiple_carriers_text), null));
        addView(airlineView);
    }

    public final void update(@NotNull List<? extends Airline> airlines, boolean isEarnMessageVisible) {
        Intrinsics.checkNotNullParameter(airlines, "airlines");
        if ((airlines.size() > 2 && isEarnMessageVisible) || airlines.size() > 3) {
            addAirlineViewWithMultipleCarriersImage();
            return;
        }
        removeAllViews();
        for (Airline airline : airlines) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            AirlineView airlineView = new AirlineView(context, null);
            airlineView.bind(airline);
            addView(airlineView);
        }
    }
}
