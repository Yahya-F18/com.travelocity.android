package sg3;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.EvaluationDataExtensionsKt;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.mobile.egtnl.bucket.EvaluationData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DiscoverTabBucketingUtil.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lsg3/b;", "", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "", "d", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/mobile/egtnl/bucket/EvaluationData;", "b", "Lkotlin/Lazy;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lcom/expedia/mobile/egtnl/bucket/EvaluationData;", "exploreTabEvaluationData", "discover_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sg3.b */
/* loaded from: classes6.dex */
public final class C68683b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TnLEvaluator tnLEvaluator;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy exploreTabEvaluationData;

    public C68683b(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tnLEvaluator = tnLEvaluator;
        this.exploreTabEvaluationData = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: sg3.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C68683b.m214703b(this.f275283d);
            }
        });
    }

    /* renamed from: b */
    public static final EvaluationData m214703b(C68683b c68683b) {
        return c68683b.tnLEvaluator.getEvaluationData(TnLMVTValue.DISCOVER_TAB, true);
    }

    /* renamed from: c */
    public final EvaluationData m214704c() {
        return (EvaluationData) this.exploreTabEvaluationData.getValue();
    }

    /* renamed from: d */
    public final boolean m214705d() {
        return EvaluationDataExtensionsKt.isVariant(m214704c());
    }
}
