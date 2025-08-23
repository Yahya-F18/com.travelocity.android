package com.expedia.bookings.abacus;

import com.expedia.bookings.data.abacus.AbacusVariant;
import com.expedia.bookings.platformfeatures.abacus.ABTest;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ABTestEvaluatorImpl.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/abacus/ABTestEvaluatorImpl;", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "isVariant1", "", "test", "Lcom/expedia/bookings/platformfeatures/abacus/ABTest;", "isVariant2", "isVariant3", "isVariant4", "evaluate", "variant", "Lcom/expedia/bookings/data/abacus/AbacusVariant;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ABTestEvaluatorImpl implements ABTestEvaluator {

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public ABTestEvaluatorImpl(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tnLEvaluator = tnLEvaluator;
    }

    private final boolean evaluate(ABTest test, AbacusVariant variant) {
        return this.tnLEvaluator.evaluate((long) test.getKey()).getBucketValue() == variant.getValue();
    }

    @Override // com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator
    public boolean isVariant1(@NotNull ABTest test) {
        Intrinsics.checkNotNullParameter(test, "test");
        return evaluate(test, AbacusVariant.ONE);
    }

    @Override // com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator
    public boolean isVariant2(@NotNull ABTest test) {
        Intrinsics.checkNotNullParameter(test, "test");
        return evaluate(test, AbacusVariant.TWO);
    }

    @Override // com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator
    public boolean isVariant3(@NotNull ABTest test) {
        Intrinsics.checkNotNullParameter(test, "test");
        return evaluate(test, AbacusVariant.THREE);
    }

    @Override // com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator
    public boolean isVariant4(@NotNull ABTest test) {
        Intrinsics.checkNotNullParameter(test, "test");
        return evaluate(test, AbacusVariant.FOUR);
    }
}
