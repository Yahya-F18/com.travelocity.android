package zi1;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.ActivityDateRangeInput;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yi1.C85503l;
import yi1.LXStaticSection;

/* compiled from: LXPDPStaticDetailsViewModel.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\"\u0010\u001d\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001f\u0010!\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00190\u001e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Lzi1/v;", "Landroidx/lifecycle/d1;", "Lyi1/l;", "lxStaticDetailsUseCase", "<init>", "(Lyi1/l;)V", "", "activityId", "Lmd0/d1;", "dateRangeInput", "", "s3", "(Ljava/lang/String;Lmd0/d1;)V", "Lmd0/u40;", "contextInput", "activityID", "q3", "(Lmd0/u40;Ljava/lang/String;Lmd0/d1;)V", "d", "Lyi1/l;", "e", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "Lmd0/d1;", "Law3/e0;", "Luz2/d;", "Lyi1/m;", "g", "Law3/e0;", "_pdpStaticDetailsResult", "Law3/s0;", "r3", "()Law3/s0;", "pdpStaticDetails", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zi1.v */
/* loaded from: classes18.dex */
public final class C87474v extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C85503l lxStaticDetailsUseCase;

    /* renamed from: e, reason: from kotlin metadata */
    public String activityId;

    /* renamed from: f, reason: from kotlin metadata */
    public ActivityDateRangeInput dateRangeInput;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<LXStaticSection>> _pdpStaticDetailsResult;

    /* compiled from: LXPDPStaticDetailsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.pdp.staticDetailSection.presentation.LXPDPStaticDetailsViewModel$getPDPStaticDetailsData$1", m123675f = "LXPDPStaticDetailsViewModel.kt", m123676l = {PendingPointsDialogFragment.CRUISE_DAYS, 49}, m123677m = "invokeSuspend")
    /* renamed from: zi1.v$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f362159d;

        /* renamed from: f */
        public final /* synthetic */ ContextInput f362161f;

        /* renamed from: g */
        public final /* synthetic */ String f362162g;

        /* renamed from: h */
        public final /* synthetic */ ActivityDateRangeInput f362163h;

        /* compiled from: LXPDPStaticDetailsViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: zi1.v$a$a, reason: collision with other inner class name */
        public static final class C90381a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C87474v f362164d;

            public C90381a(C87474v c87474v) {
                this.f362164d = c87474v;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<LXStaticSection> abstractC76863d, Continuation<? super Unit> continuation) {
                this.f362164d._pdpStaticDetailsResult.setValue(abstractC76863d);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ContextInput contextInput, String str, ActivityDateRangeInput activityDateRangeInput, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f362161f = contextInput;
            this.f362162g = str;
            this.f362163h = activityDateRangeInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C87474v.this.new a(this.f362161f, this.f362162g, this.f362163h, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0054, code lost:
        
            if (((aw3.InterfaceC5604i) r7).collect(r1, r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.f362159d
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L1e
                if (r1 == r2) goto L1a
                if (r1 != r3) goto L12
                kotlin.ResultKt.m122984b(r7)
                goto L57
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                kotlin.ResultKt.m122984b(r7)
                goto L45
            L1e:
                kotlin.ResultKt.m122984b(r7)
                zi1.v r7 = zi1.C87474v.this
                aw3.e0 r7 = zi1.C87474v.m274793p3(r7)
                uz2.d$b r1 = new uz2.d$b
                r4 = 0
                r1.<init>(r4, r4, r3, r4)
                r7.setValue(r1)
                zi1.v r7 = zi1.C87474v.this
                yi1.l r7 = zi1.C87474v.m274792o3(r7)
                md0.u40 r1 = r6.f362161f
                java.lang.String r4 = r6.f362162g
                md0.d1 r5 = r6.f362163h
                r6.f362159d = r2
                java.lang.Object r7 = r7.m268675a(r1, r4, r5, r6)
                if (r7 != r0) goto L45
                goto L56
            L45:
                aw3.i r7 = (aw3.InterfaceC5604i) r7
                zi1.v$a$a r1 = new zi1.v$a$a
                zi1.v r2 = zi1.C87474v.this
                r1.<init>(r2)
                r6.f362159d = r3
                java.lang.Object r6 = r7.collect(r1, r6)
                if (r6 != r0) goto L57
            L56:
                return r0
            L57:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: zi1.C87474v.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C87474v(@NotNull C85503l lxStaticDetailsUseCase) {
        Intrinsics.checkNotNullParameter(lxStaticDetailsUseCase, "lxStaticDetailsUseCase");
        this.lxStaticDetailsUseCase = lxStaticDetailsUseCase;
        this._pdpStaticDetailsResult = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
    }

    /* renamed from: q3 */
    public final void m274794q3(@NotNull ContextInput contextInput, @NotNull String activityID, ActivityDateRangeInput dateRangeInput) {
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(activityID, "activityID");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(contextInput, activityID, dateRangeInput, null), 3, null);
    }

    @NotNull
    /* renamed from: r3 */
    public final InterfaceC5625s0<AbstractC76863d<LXStaticSection>> m274795r3() {
        return this._pdpStaticDetailsResult;
    }

    /* renamed from: s3 */
    public final void m274796s3(@NotNull String activityId, ActivityDateRangeInput dateRangeInput) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        this.activityId = activityId;
        this.dateRangeInput = dateRangeInput;
    }
}
