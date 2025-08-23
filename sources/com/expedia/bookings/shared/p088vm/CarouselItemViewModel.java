package com.expedia.bookings.shared.p088vm;

import android.view.View;
import com.expedia.bookings.shared.data.CarouselDataItem;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarouselItemViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/shared/vm/CarouselItemViewModel;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "carouselDataItem", "Lcom/expedia/bookings/shared/data/CarouselDataItem;", "getCarouselDataItem", "()Lcom/expedia/bookings/shared/data/CarouselDataItem;", "position", "", "getPosition", "()I", "setPosition", "(I)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class CarouselItemViewModel implements View.OnClickListener {
    public static final int $stable = 0;

    @NotNull
    public abstract CarouselDataItem getCarouselDataItem();

    public abstract int getPosition();

    public abstract void setPosition(int i14);
}
