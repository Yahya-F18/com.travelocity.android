package mi1;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import li1.C44041k;
import li1.LXOverviewDataModel;
import md0.ContextInput;
import md0.jc3;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: LXOverviewViewModel.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\u001d\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001f\u0010!\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00190\u001e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Lmi1/j;", "Landroidx/lifecycle/d1;", "Lli1/k;", "lxPdpOverviewUseCase", "<init>", "(Lli1/k;)V", "", "activityID", "Lmd0/jc3;", "shoppingPath", "", "u3", "(Ljava/lang/String;Lmd0/jc3;)V", "Lmd0/u40;", "contextInput", "s3", "(Lmd0/u40;)V", "d", "Lli1/k;", "e", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "Lmd0/jc3;", "shoppingPathType", "Law3/e0;", "Luz2/d;", "Lli1/f;", "g", "Law3/e0;", "_pdpOverviewResult", "Law3/s0;", "t3", "()Law3/s0;", "pdpOverviewDetails", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mi1.j */
/* loaded from: classes18.dex */
public final class C52282j extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C44041k lxPdpOverviewUseCase;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public String activityID;

    /* renamed from: f, reason: from kotlin metadata */
    public jc3 shoppingPathType;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<LXOverviewDataModel>> _pdpOverviewResult;

    /* compiled from: LXOverviewViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.pdp.overview.presentation.LXOverviewViewModel$getPDPOverviewData$1", m123675f = "LXOverviewViewModel.kt", m123676l = {42, 46}, m123677m = "invokeSuspend")
    /* renamed from: mi1.j$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f209295d;

        /* renamed from: f */
        public final /* synthetic */ ContextInput f209297f;

        /* compiled from: LXOverviewViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: mi1.j$a$a, reason: collision with other inner class name */
        public static final class C89974a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C52282j f209298d;

            public C89974a(C52282j c52282j) {
                this.f209298d = c52282j;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<LXOverviewDataModel> abstractC76863d, Continuation<? super Unit> continuation) {
                this.f209298d._pdpOverviewResult.setValue(abstractC76863d);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ContextInput contextInput, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f209297f = contextInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C52282j.this.new a(this.f209297f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x005c, code lost:
        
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
                int r1 = r6.f209295d
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L1e
                if (r1 == r2) goto L1a
                if (r1 != r3) goto L12
                kotlin.ResultKt.m122984b(r7)
                goto L5f
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                kotlin.ResultKt.m122984b(r7)
                goto L4d
            L1e:
                kotlin.ResultKt.m122984b(r7)
                mi1.j r7 = mi1.C52282j.this
                aw3.e0 r7 = mi1.C52282j.m164407r3(r7)
                uz2.d$b r1 = new uz2.d$b
                r4 = 0
                r1.<init>(r4, r4, r3, r4)
                r7.setValue(r1)
                mi1.j r7 = mi1.C52282j.this
                li1.k r7 = mi1.C52282j.m164405p3(r7)
                md0.u40 r1 = r6.f209297f
                mi1.j r4 = mi1.C52282j.this
                java.lang.String r4 = mi1.C52282j.m164404o3(r4)
                mi1.j r5 = mi1.C52282j.this
                md0.jc3 r5 = mi1.C52282j.m164406q3(r5)
                r6.f209295d = r2
                java.lang.Object r7 = r7.m138454a(r1, r4, r5, r6)
                if (r7 != r0) goto L4d
                goto L5e
            L4d:
                aw3.i r7 = (aw3.InterfaceC5604i) r7
                mi1.j$a$a r1 = new mi1.j$a$a
                mi1.j r2 = mi1.C52282j.this
                r1.<init>(r2)
                r6.f209295d = r3
                java.lang.Object r6 = r7.collect(r1, r6)
                if (r6 != r0) goto L5f
            L5e:
                return r0
            L5f:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: mi1.C52282j.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C52282j(@NotNull C44041k lxPdpOverviewUseCase) {
        Intrinsics.checkNotNullParameter(lxPdpOverviewUseCase, "lxPdpOverviewUseCase");
        this.lxPdpOverviewUseCase = lxPdpOverviewUseCase;
        this.activityID = "";
        this._pdpOverviewResult = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
    }

    /* renamed from: s3 */
    public final void m164408s3(@NotNull ContextInput contextInput) {
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(contextInput, null), 3, null);
    }

    @NotNull
    /* renamed from: t3 */
    public final InterfaceC5625s0<AbstractC76863d<LXOverviewDataModel>> m164409t3() {
        return this._pdpOverviewResult;
    }

    /* renamed from: u3 */
    public final void m164410u3(@NotNull String activityID, jc3 shoppingPath) {
        Intrinsics.checkNotNullParameter(activityID, "activityID");
        this.activityID = activityID;
        this.shoppingPathType = shoppingPath;
    }
}
