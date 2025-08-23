package li1;

import aw3.InterfaceC5604i;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import li1.InterfaceC44039i;
import md0.ContextInput;
import md0.jc3;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;

/* compiled from: LXPDPOverviewUseCase.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J:\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r0\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lli1/k;", "", "Lli1/i;", "overviewRepository", "<init>", "(Lli1/i;)V", "Lmd0/u40;", "contextInput", "", "activityID", "Lmd0/jc3;", "shoppingPathType", "Law3/i;", "Luz2/d;", "Lli1/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/u40;Ljava/lang/String;Lmd0/jc3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lli1/i;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: li1.k */
/* loaded from: classes18.dex */
public final class C44041k {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC44039i overviewRepository;

    public C44041k(@NotNull InterfaceC44039i overviewRepository) {
        Intrinsics.checkNotNullParameter(overviewRepository, "overviewRepository");
        this.overviewRepository = overviewRepository;
    }

    /* renamed from: a */
    public final Object m138454a(@NotNull ContextInput contextInput, @NotNull String str, jc3 jc3Var, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<LXOverviewDataModel>>> continuation) {
        return InterfaceC44039i.a.m138452a(this.overviewRepository, contextInput, str, null, jc3Var, null, continuation, 20, null);
    }
}
