package com.expedia.bookings.data.pos;

import android.content.Context;
import com.expedia.bookings.androidcommon.pos.IPointOfSale;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PointOfSaleProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/data/pos/PointOfSaleProvider;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "pointOfSale", "Lcom/expedia/bookings/androidcommon/pos/IPointOfSale;", "getPointOfSale", "()Lcom/expedia/bookings/androidcommon/pos/IPointOfSale;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PointOfSaleProvider implements PointOfSaleSource {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    public PointOfSaleProvider(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.expedia.bookings.androidcommon.pos.PointOfSaleSource
    @NotNull
    public IPointOfSale getPointOfSale() {
        IPointOfSale pointOfSale = PointOfSale.getPointOfSale(this.context);
        Intrinsics.checkNotNullExpressionValue(pointOfSale, "getPointOfSale(...)");
        return pointOfSale;
    }
}
