package ri1;

import aw3.InterfaceC5604i;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import md0.ActivitySelectedValueInput;
import md0.ContextInput;
import md0.PaginationInput;
import md0.jc3;
import org.jetbrains.annotations.NotNull;
import p401l7.C43175l0;
import uz2.AbstractC76863d;

/* compiled from: LXReviewsRepository.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JN\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000bH¦@¢\u0006\u0004\b\u0010\u0010\u0011JD\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00120\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000bH¦@¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lri1/c;", "", "Lmd0/u40;", "contextInput", "", "activityID", "Lmd0/fm2;", "pagination", "", "Lmd0/u4;", "selections", "Lmd0/jc3;", "shoppingPath", "Law3/i;", "Ll7/l0;", "Lri1/e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lmd0/u40;Ljava/lang/String;Lmd0/fm2;Ljava/util/List;Lmd0/jc3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luz2/d;", "Lri1/a;", "b", "(Lmd0/u40;Ljava/lang/String;Ljava/util/List;Lmd0/jc3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ri1.c */
/* loaded from: classes18.dex */
public interface InterfaceC65477c {
    /* renamed from: a */
    void mo188171a();

    /* renamed from: b */
    Object mo188172b(@NotNull ContextInput contextInput, @NotNull String str, @NotNull List<ActivitySelectedValueInput> list, @NotNull jc3 jc3Var, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<LXReviewsHeaderData>>> continuation);

    /* renamed from: c */
    Object mo188173c(@NotNull ContextInput contextInput, @NotNull String str, PaginationInput paginationInput, List<ActivitySelectedValueInput> list, @NotNull jc3 jc3Var, @NotNull Continuation<? super InterfaceC5604i<C43175l0<ReviewItem>>> continuation);
}
