package com.expedia.cars.components;

import android.content.Context;
import android.util.AttributeSet;
import com.expedia.android.maps.api.MarkerFactory;
import com.expedia.cars.map.CarDropOffMarkerFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDropMapView.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, m122960d2 = {"Lcom/expedia/cars/components/CarDropMapView;", "Lcom/expedia/cars/components/CarMapView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getRequiredCarMarkerFactory", "Lcom/expedia/android/maps/api/MarkerFactory;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarDropMapView extends CarMapView {
    public static final int $stable = 0;

    public /* synthetic */ CarDropMapView(Context context, AttributeSet attributeSet, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i14 & 2) != 0 ? null : attributeSet);
    }

    @Override // com.expedia.cars.components.CarMapView
    @NotNull
    public MarkerFactory getRequiredCarMarkerFactory() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new CarDropOffMarkerFactory(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarDropMapView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
