package a03;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.List;
import java.util.Map;
import kotlin.C53513x2;
import kotlin.Deprecated;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import uz2.EGError;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: SharedUIViewModel.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005Je\u0010\u0012\u001a\u00020\u00112\b\u0010\u0006\u001a\u0004\u0018\u00018\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f¢\u0006\u0004\b\u0012\u0010\u0013JO\u0010\u0014\u001a\u00020\u00112\b\u0010\u0006\u001a\u0004\u0018\u00018\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\fH\u0007¢\u0006\u0004\b\u0014\u0010\u0015R%\u0010\u001c\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00170\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR*\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, m122960d2 = {"La03/a;", "T", "S", "Landroidx/lifecycle/d1;", "<init>", "()V", "data", "", "throwable", "", "Luz2/b;", "errors", "", "", "", "inputParams", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "", "q3", "(Ljava/lang/Object;Ljava/lang/Throwable;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;)V", "p3", "(Ljava/lang/Object;Ljava/lang/Throwable;Ljava/util/List;Ljava/util/Map;)V", "Law3/e0;", "Luz2/d;", "d", "Law3/e0;", "o3", "()Law3/e0;", "state", "Ln0/i1;", "e", "Ln0/i1;", "getSelection", "()Ln0/i1;", "setSelection", "(Ln0/i1;)V", "selection", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a03.a */
/* loaded from: classes2.dex */
public final class C0074a<T, S> extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<T>> state = C5629u0.m25784a(new AbstractC76863d.Loading(null, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0));

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53449i1<S> selection = C53513x2.m167685f(null, null, 2, null);

    /* compiled from: SharedUIViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicore.viewmodels.SharedUIInternalViewModel$setData$1", m123675f = "SharedUIViewModel.kt", m123676l = {291, Constants.LX_SHOW_DEFAULT_SEARCH_RESULT_CODE}, m123677m = "invokeSuspend")
    /* renamed from: a03.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f338d;

        /* renamed from: e */
        public final /* synthetic */ T f339e;

        /* renamed from: f */
        public final /* synthetic */ Throwable f340f;

        /* renamed from: g */
        public final /* synthetic */ List<EGError> f341g;

        /* renamed from: h */
        public final /* synthetic */ C0074a<T, S> f342h;

        /* renamed from: i */
        public final /* synthetic */ Map<String, Object> f343i;

        /* renamed from: j */
        public final /* synthetic */ Map<String, Object> f344j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(T t14, Throwable th4, List<EGError> list, C0074a<T, S> c0074a, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f339e = t14;
            this.f340f = th4;
            this.f341g = list;
            this.f342h = c0074a;
            this.f343i = map;
            this.f344j = map2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f339e, this.f340f, this.f341g, this.f342h, this.f343i, this.f344j, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0045, code lost:
        
            if (r12.emit(r3, r11) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006d, code lost:
        
            if (r12.emit(r4, r11) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x006f, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r11.f338d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1a
                if (r1 == r3) goto Le
                if (r1 != r2) goto L12
            Le:
                kotlin.ResultKt.m122984b(r12)
                goto L70
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1a:
                kotlin.ResultKt.m122984b(r12)
                T r12 = r11.f339e
                if (r12 == 0) goto L48
                java.lang.Throwable r12 = r11.f340f
                if (r12 != 0) goto L48
                java.util.List<uz2.b> r12 = r11.f341g
                if (r12 == 0) goto L2a
                goto L48
            L2a:
                a03.a<T, S> r12 = r11.f342h
                aw3.e0 r12 = r12.m213o3()
                uz2.d$c r3 = new uz2.d$c
                T r4 = r11.f339e
                java.util.Map<java.lang.String, java.lang.Object> r7 = r11.f343i
                java.util.Map<java.lang.String, java.lang.Object> r8 = r11.f344j
                r9 = 6
                r10 = 0
                r5 = 0
                r6 = 0
                r3.<init>(r4, r5, r6, r7, r8, r9, r10)
                r11.f338d = r2
                java.lang.Object r11 = r12.emit(r3, r11)
                if (r11 != r0) goto L70
                goto L6f
            L48:
                a03.a<T, S> r12 = r11.f342h
                aw3.e0 r12 = r12.m213o3()
                uz2.d$a r4 = new uz2.d$a
                T r5 = r11.f339e
                java.lang.Throwable r1 = r11.f340f
                if (r1 != 0) goto L5d
                java.lang.Exception r1 = new java.lang.Exception
                java.lang.String r2 = "unknown"
                r1.<init>(r2)
            L5d:
                r6 = r1
                java.util.List<uz2.b> r7 = r11.f341g
                java.util.Map<java.lang.String, java.lang.Object> r8 = r11.f343i
                java.util.Map<java.lang.String, java.lang.Object> r9 = r11.f344j
                r4.<init>(r5, r6, r7, r8, r9)
                r11.f338d = r3
                java.lang.Object r11 = r12.emit(r4, r11)
                if (r11 != r0) goto L70
            L6f:
                return r0
            L70:
                kotlin.Unit r11 = kotlin.Unit.f159932a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: a03.C0074a.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r3 */
    public static /* synthetic */ void m211r3(C0074a c0074a, Object obj, Throwable th4, List list, Map map, int i14, Object obj2) {
        if ((i14 & 2) != 0) {
            th4 = null;
        }
        if ((i14 & 4) != 0) {
            list = null;
        }
        if ((i14 & 8) != 0) {
            map = C41077t.m123590j();
        }
        c0074a.m214p3(obj, th4, list, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: s3 */
    public static /* synthetic */ void m212s3(C0074a c0074a, Object obj, Throwable th4, List list, Map map, Map map2, int i14, Object obj2) {
        if ((i14 & 2) != 0) {
            th4 = null;
        }
        if ((i14 & 4) != 0) {
            list = null;
        }
        if ((i14 & 8) != 0) {
            map = C41077t.m123590j();
        }
        if ((i14 & 16) != 0) {
            map2 = C41077t.m123590j();
        }
        c0074a.m215q3(obj, th4, list, map, map2);
    }

    @NotNull
    /* renamed from: o3 */
    public final InterfaceC5597e0<AbstractC76863d<T>> m213o3() {
        return this.state;
    }

    @Deprecated
    /* renamed from: p3 */
    public final void m214p3(T data, Throwable throwable, List<EGError> errors, @NotNull Map<String, ? extends Object> inputParams) {
        Intrinsics.checkNotNullParameter(inputParams, "inputParams");
        m215q3(data, throwable, errors, inputParams, C41077t.m123590j());
    }

    /* renamed from: q3 */
    public final void m215q3(T data, Throwable throwable, List<EGError> errors, @NotNull Map<String, ? extends Object> inputParams, @NotNull Map<String, ? extends Object> extensions) {
        Intrinsics.checkNotNullParameter(inputParams, "inputParams");
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(data, throwable, errors, this, inputParams, extensions, null), 3, null);
    }
}
