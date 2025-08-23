package pg3;

import com.expedia.bookings.androidcommon.utils.DeviceTypeProvider;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoriesCarouselDisplayController.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0014\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\fR\u001b\u0010\u0015\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\u0012\u001a\u0004\b\u0011\u0010\f¨\u0006\u0016"}, m122960d2 = {"Lpg3/f;", "", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;", "deviceTypeProvider", "Lcom/expedia/bookings/data/tnl/TnLMVTValue;", "storiesTnL", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;Lcom/expedia/bookings/data/tnl/TnLMVTValue;)V", "", "d", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;", "b", "Lcom/expedia/bookings/data/tnl/TnLMVTValue;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/Lazy;", "e", "isVariant", "shouldShowNewStoryComponent", "discover_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pg3.f */
/* loaded from: classes6.dex */
public final class C60042f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final DeviceTypeProvider deviceTypeProvider;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final TnLMVTValue storiesTnL;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy isVariant;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy shouldShowNewStoryComponent;

    public C60042f(@NotNull final TnLEvaluator tnLEvaluator, @NotNull DeviceTypeProvider deviceTypeProvider, @NotNull TnLMVTValue storiesTnL) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(deviceTypeProvider, "deviceTypeProvider");
        Intrinsics.checkNotNullParameter(storiesTnL, "storiesTnL");
        this.deviceTypeProvider = deviceTypeProvider;
        this.storiesTnL = storiesTnL;
        this.isVariant = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: pg3.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C60042f.m187522f(tnLEvaluator, this));
            }
        });
        this.shouldShowNewStoryComponent = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: pg3.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C60042f.m187523g(tnLEvaluator));
            }
        });
    }

    /* renamed from: f */
    public static final boolean m187522f(TnLEvaluator tnLEvaluator, C60042f c60042f) {
        return tnLEvaluator.isVariant(c60042f.storiesTnL, true);
    }

    /* renamed from: g */
    public static final boolean m187523g(TnLEvaluator tnLEvaluator) {
        return tnLEvaluator.isVariant(TnLMVTValue.STORIES_MIGRATION_SHARED_UI, true);
    }

    /* renamed from: c */
    public final boolean m187524c() {
        return ((Boolean) this.shouldShowNewStoryComponent.getValue()).booleanValue();
    }

    /* renamed from: d */
    public final boolean m187525d() {
        return !this.deviceTypeProvider.isTablet() && m187526e() && m187524c();
    }

    /* renamed from: e */
    public final boolean m187526e() {
        return ((Boolean) this.isVariant.getValue()).booleanValue();
    }
}
