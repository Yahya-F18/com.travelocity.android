package com.expedia.bookings.mia;

import androidx.recyclerview.widget.RecyclerView;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchandisingDataItem.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000e\u0082\u0001\u0004\u0010\u0011\u0012\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/mia/MerchandisingDataItem;", "", "", Element.JSON_PROPERTY_KEY, "<init>", "(I)V", "Landroidx/recyclerview/widget/RecyclerView$e0;", "viewHolder", "position", "", "bind", "(Landroidx/recyclerview/widget/RecyclerView$e0;I)V", "I", "getKey", "()I", "Companion", "Lcom/expedia/bookings/mia/DestinationOfferDataItem;", "Lcom/expedia/bookings/mia/HeaderDataItem;", "Lcom/expedia/bookings/mia/HotelOfferDataItem;", "Lcom/expedia/bookings/mia/LoadingDataItem;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class MerchandisingDataItem {
    public static final int $stable = 0;
    public static final int DESTINATION_CARD = 3;
    public static final int HEADER_CARD = 1;
    public static final int HOTEL_CARD = 2;
    public static final int LOADING_CARD = 0;
    private final int key;

    public /* synthetic */ MerchandisingDataItem(int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14);
    }

    public void bind(@NotNull RecyclerView.AbstractC4667e0 viewHolder, int position) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
    }

    public final int getKey() {
        return this.key;
    }

    private MerchandisingDataItem(int i14) {
        this.key = i14;
    }
}
