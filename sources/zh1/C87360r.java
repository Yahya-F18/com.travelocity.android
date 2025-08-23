package zh1;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import ke.ClientSideAnalytics;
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
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yh1.C85440h;
import yh1.LXGalleryDataModel;

/* compiled from: LXGalleryViewModel.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0013¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010#\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\"\u0010)\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010&0%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00130$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(R\u001c\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010(R\u001f\u00101\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010&0%0.8F¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00062"}, m122960d2 = {"Lzh1/r;", "Landroidx/lifecycle/d1;", "Lyh1/h;", "lxGalleryUseCase", "<init>", "(Lyh1/h;)V", "", "activityId", "Lmd0/d1;", "dateRangeInput", "", "u3", "(Ljava/lang/String;Lmd0/d1;)V", "Lmd0/u40;", "contextInput", "s3", "(Lmd0/u40;)V", "Ltz2/v;", "tracking", "", "newIndex", "Lke/l;", "leftAnalytics", "rightAnalytics", "v3", "(Ltz2/v;ILke/l;Lke/l;)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "w3", "(I)V", "d", "Lyh1/h;", "e", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "Lmd0/d1;", "activityDateRangeInput", "Law3/e0;", "Luz2/d;", "Lyh1/f;", "g", "Law3/e0;", "_pdpGalleryResult", "h", "_currentIndex", "i", "_previousIndex", "Law3/s0;", "t3", "()Law3/s0;", "pdpGalleryDetails", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zh1.r */
/* loaded from: classes18.dex */
public final class C87360r extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C85440h lxGalleryUseCase;

    /* renamed from: e, reason: from kotlin metadata */
    public String activityId;

    /* renamed from: f, reason: from kotlin metadata */
    public ActivityDateRangeInput activityDateRangeInput;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<LXGalleryDataModel>> _pdpGalleryResult;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Integer> _currentIndex;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Integer> _previousIndex;

    /* compiled from: LXGalleryViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.pdp.imageGallery.presentation.LXGalleryViewModel$getPDPGalleryData$1", m123675f = "LXGalleryViewModel.kt", m123676l = {53, 57}, m123677m = "invokeSuspend")
    /* renamed from: zh1.r$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f361690d;

        /* renamed from: f */
        public final /* synthetic */ ContextInput f361692f;

        /* compiled from: LXGalleryViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: zh1.r$a$a, reason: collision with other inner class name */
        public static final class C90380a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C87360r f361693d;

            public C90380a(C87360r c87360r) {
                this.f361693d = c87360r;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<LXGalleryDataModel> abstractC76863d, Continuation<? super Unit> continuation) {
                this.f361693d._pdpGalleryResult.setValue(abstractC76863d);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ContextInput contextInput, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f361692f = contextInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C87360r.this.new a(this.f361692f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0065, code lost:
        
            if (((aw3.InterfaceC5604i) r7).collect(r1, r6) == r0) goto L19;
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
                int r1 = r6.f361690d
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L1e
                if (r1 == r2) goto L1a
                if (r1 != r3) goto L12
                kotlin.ResultKt.m122984b(r7)
                goto L68
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                kotlin.ResultKt.m122984b(r7)
                goto L56
            L1e:
                kotlin.ResultKt.m122984b(r7)
                zh1.r r7 = zh1.C87360r.this
                aw3.e0 r7 = zh1.C87360r.m274395r3(r7)
                uz2.d$b r1 = new uz2.d$b
                r4 = 0
                r1.<init>(r4, r4, r3, r4)
                r7.setValue(r1)
                zh1.r r7 = zh1.C87360r.this
                yh1.h r7 = zh1.C87360r.m274394q3(r7)
                md0.u40 r1 = r6.f361692f
                zh1.r r5 = zh1.C87360r.this
                java.lang.String r5 = zh1.C87360r.m274393p3(r5)
                if (r5 != 0) goto L46
                java.lang.String r5 = "activityId"
                kotlin.jvm.internal.Intrinsics.m123828w(r5)
                goto L47
            L46:
                r4 = r5
            L47:
                zh1.r r5 = zh1.C87360r.this
                md0.d1 r5 = zh1.C87360r.m274392o3(r5)
                r6.f361690d = r2
                java.lang.Object r7 = r7.m268445a(r1, r4, r5, r6)
                if (r7 != r0) goto L56
                goto L67
            L56:
                aw3.i r7 = (aw3.InterfaceC5604i) r7
                zh1.r$a$a r1 = new zh1.r$a$a
                zh1.r r2 = zh1.C87360r.this
                r1.<init>(r2)
                r6.f361690d = r3
                java.lang.Object r6 = r7.collect(r1, r6)
                if (r6 != r0) goto L68
            L67:
                return r0
            L68:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: zh1.C87360r.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C87360r(@NotNull C85440h lxGalleryUseCase) {
        Intrinsics.checkNotNullParameter(lxGalleryUseCase, "lxGalleryUseCase");
        this.lxGalleryUseCase = lxGalleryUseCase;
        this._pdpGalleryResult = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
        this._currentIndex = C5629u0.m25784a(0);
        this._previousIndex = C5629u0.m25784a(null);
    }

    /* renamed from: s3 */
    public final void m274396s3(@NotNull ContextInput contextInput) {
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(contextInput, null), 3, null);
    }

    @NotNull
    /* renamed from: t3 */
    public final InterfaceC5625s0<AbstractC76863d<LXGalleryDataModel>> m274397t3() {
        return this._pdpGalleryResult;
    }

    /* renamed from: u3 */
    public final void m274398u3(@NotNull String activityId, ActivityDateRangeInput dateRangeInput) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        this.activityId = activityId;
        this.activityDateRangeInput = dateRangeInput;
    }

    /* renamed from: v3 */
    public final void m274399v3(@NotNull InterfaceC74590v tracking, int newIndex, ClientSideAnalytics leftAnalytics, ClientSideAnalytics rightAnalytics) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        int iIntValue = this._currentIndex.getValue().intValue();
        if (iIntValue != newIndex) {
            if (newIndex > iIntValue) {
                InterfaceC74590v.a.m234672f(tracking, (rightAnalytics != null ? rightAnalytics.getReferrerId() : null) + TypeaheadConstants.DOT_VALUE + iIntValue, rightAnalytics != null ? rightAnalytics.getLinkName() : null, null, null, 12, null);
            } else {
                InterfaceC74590v.a.m234672f(tracking, (leftAnalytics != null ? leftAnalytics.getReferrerId() : null) + TypeaheadConstants.DOT_VALUE + iIntValue, leftAnalytics != null ? leftAnalytics.getLinkName() : null, null, null, 12, null);
            }
        }
        this._previousIndex.setValue(Integer.valueOf(iIntValue));
        this._currentIndex.setValue(Integer.valueOf(newIndex));
    }

    /* renamed from: w3 */
    public final void m274400w3(int index) {
        this._currentIndex.setValue(Integer.valueOf(index));
    }
}
