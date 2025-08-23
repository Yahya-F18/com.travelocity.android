package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MonotonicFrameClock.kt */
@Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"R", "", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
@SourceDebugExtension
/* renamed from: n0.x0 */
/* loaded from: classes.dex */
public final class C53511x0 extends Lambda implements Function1<Long, Object> {

    /* renamed from: d */
    public final /* synthetic */ Function1<Long, Object> f214295d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C53511x0(Function1<? super Long, Object> function1) {
        super(1);
        this.f214295d = function1;
    }

    /* renamed from: a */
    public final Object m167678a(long j14) {
        return this.f214295d.invoke(Long.valueOf(j14 / 1000000));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Long l14) {
        return m167678a(l14.longValue());
    }
}
