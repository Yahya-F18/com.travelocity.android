package li1;

import aw3.InterfaceC5604i;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import md0.ActivityDateRangeInput;
import md0.ContextInput;
import md0.jc3;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import vz2.AbstractC78634e;

/* compiled from: LXOverviewRepository.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JP\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r0\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH¦@¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lli1/i;", "", "Lmd0/u40;", "contextInput", "", "activityID", "Lmd0/d1;", "activityDateRangeInput", "Lmd0/jc3;", "shoppingPathType", "Lvz2/e;", "batching", "Law3/i;", "Luz2/d;", "Lli1/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/u40;Ljava/lang/String;Lmd0/d1;Lmd0/jc3;Lvz2/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: li1.i */
/* loaded from: classes18.dex */
public interface InterfaceC44039i {

    /* compiled from: LXOverviewRepository.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: li1.i$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ Object m138452a(InterfaceC44039i interfaceC44039i, ContextInput contextInput, String str, ActivityDateRangeInput activityDateRangeInput, jc3 jc3Var, AbstractC78634e abstractC78634e, Continuation continuation, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeLXOverview");
            }
            if ((i14 & 4) != 0) {
                activityDateRangeInput = null;
            }
            if ((i14 & 8) != 0) {
                jc3Var = null;
            }
            if ((i14 & 16) != 0) {
                abstractC78634e = AbstractC78634e.b.f322201b;
            }
            return interfaceC44039i.mo109586a(contextInput, str, activityDateRangeInput, jc3Var, abstractC78634e, continuation);
        }
    }

    /* renamed from: a */
    Object mo109586a(@NotNull ContextInput contextInput, @NotNull String str, ActivityDateRangeInput activityDateRangeInput, jc3 jc3Var, @NotNull AbstractC78634e abstractC78634e, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<LXOverviewDataModel>>> continuation);
}
