package th1;

import aw3.InterfaceC5604i;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;

/* compiled from: LXFaqUseCase.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b0\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lth1/d;", "", "Lth1/c;", "repository", "<init>", "(Lth1/c;)V", "Lmd0/u40;", "contextInput", "", "activityId", "Law3/i;", "Luz2/d;", "Lth1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/u40;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lth1/c;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: th1.d */
/* loaded from: classes18.dex */
public final class C72571d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC72570c repository;

    public C72571d(@NotNull InterfaceC72570c repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
    }

    /* renamed from: a */
    public final Object m228655a(@NotNull ContextInput contextInput, @NotNull String str, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<LXFaqDataModel>>> continuation) {
        return this.repository.mo204726a(str, contextInput, continuation);
    }
}
