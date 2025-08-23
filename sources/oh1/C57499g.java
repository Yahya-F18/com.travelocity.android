package oh1;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.util.List;
import jh1.C36644k;
import jh1.EnumC36643j;
import jh1.LXCarouselDataModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.ActivityDateRangeInput;
import md0.ActivityDestinationInput;
import md0.ActivityOfferNaturalKeyInput;
import md0.ActivitySearchFiltersInput;
import md0.ActivityXsellTravelerInfoInput;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import uz2.InterfaceC76873n;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: LXCarouselViewModel.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u007f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00122\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010*\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u001e\u00103\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u001e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00102R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010'R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\"\u0010?\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010<0;0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u001f\u0010C\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010<0;0@8F¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006D"}, m122960d2 = {"Loh1/g;", "Landroidx/lifecycle/d1;", "Ljh1/k;", "lxCarouselUseCase", "<init>", "(Ljh1/k;)V", "Luz2/n;", "sharedUIRepo", "Lmd0/u40;", "contextInput", "", "activityID", "Lmd0/e1;", "destinationInput", "Lmd0/d1;", "dateRangeInput", "Lmd0/m4;", "searchFiltersInput", "", "pinnedActivityIDs", "Lmd0/d3;", "selectedOffers", "shoppingPath", "Ljh1/j;", "lxCarouselType", "Lmd0/m5;", "lxTravelerInfoInput", "", "C3", "(Luz2/n;Lmd0/u40;Ljava/lang/String;Lmd0/e1;Lmd0/d1;Lmd0/m4;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljh1/j;Lmd0/m5;)V", "A3", "()V", "d", "Ljh1/k;", "e", "Luz2/n;", PhoneLaunchActivity.TAG, "Lmd0/u40;", "g", "Ljava/lang/String;", "h", "Lmd0/d1;", "activityDateRangeInput", "i", "Lmd0/e1;", "activityDestinationInput", "j", "Lmd0/m4;", "activitySearchFiltersInput", "k", "Ljava/util/List;", "pinnedActivityIds", "l", "m", "n", "Ljh1/j;", "o", "Lmd0/m5;", "Law3/e0;", "Luz2/d;", "Ljh1/g;", "p", "Law3/e0;", "_lxCarouselResult", "Law3/s0;", "B3", "()Law3/s0;", "lXCarouselDetails", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oh1.g */
/* loaded from: classes18.dex */
public final class C57499g extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C36644k lxCarouselUseCase;

    /* renamed from: e, reason: from kotlin metadata */
    public InterfaceC76873n sharedUIRepo;

    /* renamed from: f, reason: from kotlin metadata */
    public ContextInput contextInput;

    /* renamed from: g, reason: from kotlin metadata */
    public String activityID;

    /* renamed from: h, reason: from kotlin metadata */
    public ActivityDateRangeInput activityDateRangeInput;

    /* renamed from: i, reason: from kotlin metadata */
    public ActivityDestinationInput activityDestinationInput;

    /* renamed from: j, reason: from kotlin metadata */
    public ActivitySearchFiltersInput activitySearchFiltersInput;

    /* renamed from: k, reason: from kotlin metadata */
    public List<String> pinnedActivityIds;

    /* renamed from: l, reason: from kotlin metadata */
    public List<ActivityOfferNaturalKeyInput> selectedOffers;

    /* renamed from: m, reason: from kotlin metadata */
    public String shoppingPath;

    /* renamed from: n, reason: from kotlin metadata */
    public EnumC36643j lxCarouselType;

    /* renamed from: o, reason: from kotlin metadata */
    public ActivityXsellTravelerInfoInput lxTravelerInfoInput;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<LXCarouselDataModel>> _lxCarouselResult;

    /* compiled from: LXCarouselViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.lxcarousel.presentation.carousel.LXCarouselViewModel$getLXCarouselData$1", m123675f = "LXCarouselViewModel.kt", m123676l = {78, 86, SuggestionResultType.FLIGHT}, m123677m = "invokeSuspend")
    /* renamed from: oh1.g$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f228538d;

        /* compiled from: LXCarouselViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: oh1.g$a$a, reason: collision with other inner class name */
        public static final class C90031a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C57499g f228540d;

            public C90031a(C57499g c57499g) {
                this.f228540d = c57499g;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<LXCarouselDataModel> abstractC76863d, Continuation<? super Unit> continuation) {
                this.f228540d._lxCarouselResult.setValue(abstractC76863d);
                return Unit.f159932a;
            }
        }

        /* compiled from: LXCarouselViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: oh1.g$a$b */
        public /* synthetic */ class b {

            /* renamed from: a */
            public static final /* synthetic */ int[] f228541a;

            static {
                int[] iArr = new int[EnumC36643j.values().length];
                try {
                    iArr[EnumC36643j.f140746d.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC36643j.f140747e.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f228541a = iArr;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C57499g.this.new a(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x00a2, code lost:
        
            if (r0 == r10) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00e5, code lost:
        
            if (r0 == r10) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00f7, code lost:
        
            if (r0.collect(r1, r13) == r10) goto L40;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instructions count: 253
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: oh1.C57499g.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C57499g(@NotNull C36644k lxCarouselUseCase) {
        Intrinsics.checkNotNullParameter(lxCarouselUseCase, "lxCarouselUseCase");
        this.lxCarouselUseCase = lxCarouselUseCase;
        this._lxCarouselResult = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
    }

    /* renamed from: A3 */
    public final void m179638A3() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(null), 3, null);
    }

    @NotNull
    /* renamed from: B3 */
    public final InterfaceC5625s0<AbstractC76863d<LXCarouselDataModel>> m179639B3() {
        return this._lxCarouselResult;
    }

    /* renamed from: C3 */
    public final void m179640C3(@NotNull InterfaceC76873n sharedUIRepo, @NotNull ContextInput contextInput, @NotNull String activityID, ActivityDestinationInput destinationInput, ActivityDateRangeInput dateRangeInput, ActivitySearchFiltersInput searchFiltersInput, List<String> pinnedActivityIDs, List<ActivityOfferNaturalKeyInput> selectedOffers, String shoppingPath, @NotNull EnumC36643j lxCarouselType, ActivityXsellTravelerInfoInput lxTravelerInfoInput) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(activityID, "activityID");
        Intrinsics.checkNotNullParameter(lxCarouselType, "lxCarouselType");
        this.sharedUIRepo = sharedUIRepo;
        this.contextInput = contextInput;
        this.activityID = activityID;
        this.activityDestinationInput = destinationInput;
        this.activityDateRangeInput = dateRangeInput;
        this.activitySearchFiltersInput = searchFiltersInput;
        this.pinnedActivityIds = pinnedActivityIDs;
        this.selectedOffers = selectedOffers;
        this.shoppingPath = shoppingPath;
        this.lxCarouselType = lxCarouselType;
        this.lxTravelerInfoInput = lxTravelerInfoInput;
    }
}
