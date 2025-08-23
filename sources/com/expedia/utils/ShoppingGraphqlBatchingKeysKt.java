package com.expedia.utils;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.tnl.TnLEvaluator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vz2.AbstractC78634e;

/* compiled from: ShoppingGraphqlBatchingKeys.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "lob", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnlEvaluator", "Lvz2/e;", "getSearchBatching", "(Lcom/expedia/bookings/platformfeatures/LineOfBusiness;Lcom/expedia/bookings/tnl/TnLEvaluator;)Lvz2/e;", "shopping-store_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ShoppingGraphqlBatchingKeysKt {

    /* compiled from: ShoppingGraphqlBatchingKeys.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LineOfBusiness.values().length];
            try {
                iArr[LineOfBusiness.CARS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LineOfBusiness.HOTELS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final AbstractC78634e getSearchBatching(@NotNull LineOfBusiness lob, @NotNull TnLEvaluator tnlEvaluator) {
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(tnlEvaluator, "tnlEvaluator");
        int i14 = WhenMappings.$EnumSwitchMapping$0[lob.ordinal()];
        if (i14 == 1) {
            if (!tnlEvaluator.isVariant(TnLMVTValue.SHARED_UI_BATCHING_CARS_SRP, true)) {
                return AbstractC78634e.b.f322201b;
            }
            String lowerCase = lob.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return new AbstractC78634e.Key(lowerCase + ShoppingGraphqlBatchingKeys.BATCHING_KEY_SEARCH);
        }
        if (i14 != 2) {
            return AbstractC78634e.b.f322201b;
        }
        if (!tnlEvaluator.isVariant(TnLMVTValue.SHARED_UI_BATCHING_SRP, true)) {
            return AbstractC78634e.b.f322201b;
        }
        String lowerCase2 = lob.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return new AbstractC78634e.Key(lowerCase2 + ShoppingGraphqlBatchingKeys.BATCHING_KEY_SEARCH);
    }
}
