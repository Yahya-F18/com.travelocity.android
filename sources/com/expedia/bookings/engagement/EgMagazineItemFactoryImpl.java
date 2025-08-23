package com.expedia.bookings.engagement;

import com.expedia.bookings.androidcommon.uilistitem.EgMagazineItem;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgMagazineItemFactory.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/engagement/EgMagazineItemFactoryImpl;", "Lcom/expedia/bookings/engagement/EgMagazineItemFactory;", "tnlTestEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "createEgMagazineItem", "Lcom/expedia/bookings/androidcommon/uilistitem/EgMagazineItem;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class EgMagazineItemFactoryImpl implements EgMagazineItemFactory {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator tnlTestEvaluator;

    public EgMagazineItemFactoryImpl(@NotNull TnLEvaluator tnlTestEvaluator) {
        Intrinsics.checkNotNullParameter(tnlTestEvaluator, "tnlTestEvaluator");
        this.tnlTestEvaluator = tnlTestEvaluator;
    }

    @Override // com.expedia.bookings.engagement.EgMagazineItemFactory
    public EgMagazineItem createEgMagazineItem() {
        if (this.tnlTestEvaluator.isVariant(TnLMVTValue.EG_MAGAZINE, true)) {
            return new EgMagazineItem(null, 1, null);
        }
        return null;
    }
}
