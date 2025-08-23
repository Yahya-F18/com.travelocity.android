package com.expedia.bookings.stories.domain;

import com.expedia.bookings.activity.BaseExpediaBookingApp;
import com.expedia.bookings.androidcommon.utils.DeviceTypeProvider;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckIfStoriesOnUseCase.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u000bH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\n\u0010\f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/stories/domain/CheckIfStoriesOnUseCase;", "", "deviceTypeProvider", "Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "storiesTnL", "Lcom/expedia/bookings/data/tnl/TnLMVTValue;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/data/tnl/TnLMVTValue;)V", "isVariant", "", "()Z", "isVariant$delegate", "Lkotlin/Lazy;", "invoke", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CheckIfStoriesOnUseCase {
    public static final int $stable = 8;

    @NotNull
    private final DeviceTypeProvider deviceTypeProvider;

    /* renamed from: isVariant$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isVariant;

    @NotNull
    private final TnLMVTValue storiesTnL;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public CheckIfStoriesOnUseCase(@NotNull DeviceTypeProvider deviceTypeProvider, @NotNull TnLEvaluator tnLEvaluator, @NotNull TnLMVTValue storiesTnL) {
        Intrinsics.checkNotNullParameter(deviceTypeProvider, "deviceTypeProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(storiesTnL, "storiesTnL");
        this.deviceTypeProvider = deviceTypeProvider;
        this.tnLEvaluator = tnLEvaluator;
        this.storiesTnL = storiesTnL;
        this.isVariant = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.stories.domain.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(CheckIfStoriesOnUseCase.isVariant_delegate$lambda$0(this.f49359d));
            }
        });
    }

    private final boolean isVariant() {
        return ((Boolean) this.isVariant.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isVariant_delegate$lambda$0(CheckIfStoriesOnUseCase checkIfStoriesOnUseCase) {
        return checkIfStoriesOnUseCase.tnLEvaluator.isVariant(checkIfStoriesOnUseCase.storiesTnL, true);
    }

    public final boolean invoke() {
        return (this.deviceTypeProvider.isTablet() || BaseExpediaBookingApp.isInstrumentation() || !isVariant()) ? false : true;
    }
}
