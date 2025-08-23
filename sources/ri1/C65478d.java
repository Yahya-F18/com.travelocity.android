package ri1;

import aw3.InterfaceC5604i;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import md0.ActivitySelectedValueInput;
import md0.ContextInput;
import md0.PaginationInput;
import md0.jc3;
import org.jetbrains.annotations.NotNull;
import p401l7.C43175l0;
import uz2.AbstractC76863d;

/* compiled from: LXReviewsUseCase.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JJ\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0014\u0010\u0015JD\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00160\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lri1/d;", "", "Lri1/c;", "lxReviewsRepository", "<init>", "(Lri1/c;)V", "Lmd0/u40;", "contextInput", "", "activityID", "Lmd0/fm2;", "pagination", "", "Lmd0/u4;", "selections", "Lmd0/jc3;", "shoppingPath", "Law3/i;", "Ll7/l0;", "Lri1/e;", "b", "(Lmd0/u40;Ljava/lang/String;Lmd0/fm2;Ljava/util/List;Lmd0/jc3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luz2/d;", "Lri1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/u40;Ljava/lang/String;Ljava/util/List;Lmd0/jc3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "Lri1/c;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ri1.d */
/* loaded from: classes18.dex */
public final class C65478d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC65477c lxReviewsRepository;

    public C65478d(@NotNull InterfaceC65477c lxReviewsRepository) {
        Intrinsics.checkNotNullParameter(lxReviewsRepository, "lxReviewsRepository");
        this.lxReviewsRepository = lxReviewsRepository;
    }

    /* renamed from: a */
    public final Object m204812a(@NotNull ContextInput contextInput, @NotNull String str, @NotNull List<ActivitySelectedValueInput> list, @NotNull jc3 jc3Var, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<LXReviewsHeaderData>>> continuation) {
        return this.lxReviewsRepository.mo188172b(contextInput, str, list, jc3Var, continuation);
    }

    /* renamed from: b */
    public final Object m204813b(@NotNull ContextInput contextInput, @NotNull String str, @NotNull PaginationInput paginationInput, @NotNull List<ActivitySelectedValueInput> list, @NotNull jc3 jc3Var, @NotNull Continuation<? super InterfaceC5604i<C43175l0<ReviewItem>>> continuation) {
        return this.lxReviewsRepository.mo188173c(contextInput, str, paginationInput, list, jc3Var, continuation);
    }

    /* renamed from: c */
    public final void m204814c() {
        this.lxReviewsRepository.mo188171a();
    }
}
