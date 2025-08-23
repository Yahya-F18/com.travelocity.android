package vh1;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.appsflyer.attribution.RequestError;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import th1.C72571d;
import th1.LXFaqDataModel;
import uz2.AbstractC76863d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: LXFaqViewModel.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\"\u0010\u001a\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001f\u0010\u001e\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00160\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lvh1/a;", "Landroidx/lifecycle/d1;", "Lth1/d;", "lxFaqUseCase", "<init>", "(Lth1/d;)V", "", "activityId", "Lmd0/u40;", "contextInput", "", "u3", "(Ljava/lang/String;Lmd0/u40;)V", "s3", "()V", "d", "Lth1/d;", "e", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "Lmd0/u40;", "Law3/e0;", "Luz2/d;", "Lth1/a;", "g", "Law3/e0;", "_lxFaqResult", "Law3/s0;", "t3", "()Law3/s0;", "lxFaqResult", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vh1.a */
/* loaded from: classes18.dex */
public final class C77778a extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C72571d lxFaqUseCase;

    /* renamed from: e, reason: from kotlin metadata */
    public String activityId;

    /* renamed from: f, reason: from kotlin metadata */
    public ContextInput contextInput;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<LXFaqDataModel>> _lxFaqResult;

    /* compiled from: LXFaqViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.pdp.faq.presentation.viewmodel.LXFaqViewModel$fetchLXFaqData$1", m123675f = "LXFaqViewModel.kt", m123676l = {38, RequestError.NO_DEV_KEY}, m123677m = "invokeSuspend")
    /* renamed from: vh1.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f318626d;

        /* compiled from: LXFaqViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: vh1.a$a$a, reason: collision with other inner class name */
        public static final class C90248a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C77778a f318628d;

            public C90248a(C77778a c77778a) {
                this.f318628d = c77778a;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<LXFaqDataModel> abstractC76863d, Continuation<? super Unit> continuation) {
                this.f318628d._lxFaqResult.setValue(abstractC76863d);
                return Unit.f159932a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C77778a.this.new a(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x006b, code lost:
        
            if (((aw3.InterfaceC5604i) r7).collect(r1, r6) == r0) goto L22;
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
                int r1 = r6.f318626d
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L1e
                if (r1 == r2) goto L1a
                if (r1 != r3) goto L12
                kotlin.ResultKt.m122984b(r7)
                goto L6e
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                kotlin.ResultKt.m122984b(r7)
                goto L5c
            L1e:
                kotlin.ResultKt.m122984b(r7)
                vh1.a r7 = vh1.C77778a.this
                aw3.e0 r7 = vh1.C77778a.m244597r3(r7)
                uz2.d$b r1 = new uz2.d$b
                r4 = 0
                r1.<init>(r4, r4, r3, r4)
                r7.setValue(r1)
                vh1.a r7 = vh1.C77778a.this
                th1.d r7 = vh1.C77778a.m244596q3(r7)
                vh1.a r1 = vh1.C77778a.this
                md0.u40 r1 = vh1.C77778a.m244595p3(r1)
                if (r1 != 0) goto L44
                java.lang.String r1 = "contextInput"
                kotlin.jvm.internal.Intrinsics.m123828w(r1)
                r1 = r4
            L44:
                vh1.a r5 = vh1.C77778a.this
                java.lang.String r5 = vh1.C77778a.m244594o3(r5)
                if (r5 != 0) goto L52
                java.lang.String r5 = "activityId"
                kotlin.jvm.internal.Intrinsics.m123828w(r5)
                goto L53
            L52:
                r4 = r5
            L53:
                r6.f318626d = r2
                java.lang.Object r7 = r7.m228655a(r1, r4, r6)
                if (r7 != r0) goto L5c
                goto L6d
            L5c:
                aw3.i r7 = (aw3.InterfaceC5604i) r7
                vh1.a$a$a r1 = new vh1.a$a$a
                vh1.a r2 = vh1.C77778a.this
                r1.<init>(r2)
                r6.f318626d = r3
                java.lang.Object r6 = r7.collect(r1, r6)
                if (r6 != r0) goto L6e
            L6d:
                return r0
            L6e:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: vh1.C77778a.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C77778a(@NotNull C72571d lxFaqUseCase) {
        Intrinsics.checkNotNullParameter(lxFaqUseCase, "lxFaqUseCase");
        this.lxFaqUseCase = lxFaqUseCase;
        this._lxFaqResult = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
    }

    /* renamed from: s3 */
    public final void m244598s3() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(null), 3, null);
    }

    @NotNull
    /* renamed from: t3 */
    public final InterfaceC5625s0<AbstractC76863d<LXFaqDataModel>> m244599t3() {
        return this._lxFaqResult;
    }

    /* renamed from: u3 */
    public final void m244600u3(@NotNull String activityId, @NotNull ContextInput contextInput) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        this.activityId = activityId;
        this.contextInput = contextInput;
    }
}
