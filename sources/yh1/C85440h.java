package yh1;

import aw3.InterfaceC5604i;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import md0.ActivityDateRangeInput;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;

/* compiled from: LXGalleryUseCase.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J:\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r0\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lyh1/h;", "", "Lyh1/g;", "repository", "<init>", "(Lyh1/g;)V", "Lmd0/u40;", "contextInput", "", "activityID", "Lmd0/d1;", "activityDateRangeInput", "Law3/i;", "Luz2/d;", "Lyh1/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/u40;Ljava/lang/String;Lmd0/d1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lyh1/g;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yh1.h */
/* loaded from: classes18.dex */
public final class C85440h {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC85439g repository;

    public C85440h(@NotNull InterfaceC85439g repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
    }

    /* renamed from: a */
    public final Object m268445a(@NotNull ContextInput contextInput, @NotNull String str, ActivityDateRangeInput activityDateRangeInput, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<LXGalleryDataModel>>> continuation) {
        return this.repository.mo250603a(contextInput, str, activityDateRangeInput, continuation);
    }
}
