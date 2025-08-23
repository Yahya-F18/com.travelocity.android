package com.expedia.bookings.androidcommon.pos;

import com.expedia.bookings.platformfeatures.pos.GetPointOfSaleId;
import com.expedia.bookings.platformfeatures.pos.PointOfSaleId;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GetPointOfSaleIdImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0007H\u0096\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/pos/GetPointOfSaleIdImpl;", "Lcom/expedia/bookings/platformfeatures/pos/GetPointOfSaleId;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;)V", "invoke", "Lcom/expedia/bookings/platformfeatures/pos/PointOfSaleId;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class GetPointOfSaleIdImpl implements GetPointOfSaleId {
    public static final int $stable = 8;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    public GetPointOfSaleIdImpl(@NotNull PointOfSaleSource pointOfSaleSource) {
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        this.pointOfSaleSource = pointOfSaleSource;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.expedia.bookings.platformfeatures.pos.GetPointOfSaleId, kotlin.jvm.functions.Function0
    @NotNull
    public PointOfSaleId invoke() {
        PointOfSaleId pointOfSaleId = this.pointOfSaleSource.getPointOfSale().getPointOfSaleId();
        Intrinsics.checkNotNullExpressionValue(pointOfSaleId, "getPointOfSaleId(...)");
        return pointOfSaleId;
    }
}
