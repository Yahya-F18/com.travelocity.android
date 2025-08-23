package nz2;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import ch1.ComponentState;
import ch1.QueryComponentData;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.Error;
import ma.InterfaceC46510y0;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import uz2.EGError;
import xv3.InterfaceC84103o0;

/* compiled from: StateMappers.kt */
@Metadata(m122959d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\u0006\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001aE\u0010\u000b\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00020\b\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00010\b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f\u001a!\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r*\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"T", "Luz2/d;", "Lch1/a;", "Lch1/b;", "Lma/y0$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Luz2/d;)Lch1/a;", "Law3/s0;", "Lxv3/o0;", "coroutineScope", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Law3/s0;Lxv3/o0;)Law3/s0;", "", "Luz2/b;", "Lma/h0;", "b", "(Ljava/util/List;)Ljava/util/List;", "shared-ui-core_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nz2.d */
/* loaded from: classes2.dex */
public final class C56438d {

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: nz2.d$a */
    public static final class a implements InterfaceC5604i<ComponentState<? extends QueryComponentData<InterfaceC46510y0.a, Object>>> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f223665d;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: nz2.d$a$a, reason: collision with other inner class name */
        public static final class C90019a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f223666d;

            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.shareduicore.container.StateMappersKt$asContainerComponentStateFlow$$inlined$map$1$2", m123675f = "StateMappers.kt", m123676l = {50}, m123677m = "emit")
            /* renamed from: nz2.d$a$a$a, reason: collision with other inner class name */
            public static final class C90020a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f223667d;

                /* renamed from: e */
                public int f223668e;

                public C90020a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f223667d = obj;
                    this.f223668e |= Integer.MIN_VALUE;
                    return C90019a.this.emit(null, this);
                }
            }

            public C90019a(InterfaceC5606j interfaceC5606j) {
                this.f223666d = interfaceC5606j;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof nz2.C56438d.a.C90019a.C90020a
                    if (r0 == 0) goto L13
                    r0 = r6
                    nz2.d$a$a$a r0 = (nz2.C56438d.a.C90019a.C90020a) r0
                    int r1 = r0.f223668e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f223668e = r1
                    goto L18
                L13:
                    nz2.d$a$a$a r0 = new nz2.d$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f223667d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f223668e
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.m122984b(r6)
                    goto L45
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.m122984b(r6)
                    aw3.j r4 = r4.f223666d
                    uz2.d r5 = (uz2.AbstractC76863d) r5
                    ch1.a r5 = nz2.C56438d.m175776c(r5)
                    r0.f223668e = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L45
                    return r1
                L45:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: nz2.C56438d.a.C90019a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public a(InterfaceC5604i interfaceC5604i) {
            this.f223665d = interfaceC5604i;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j<? super ComponentState<? extends QueryComponentData<InterfaceC46510y0.a, Object>>> interfaceC5606j, Continuation continuation) {
            Object objCollect = this.f223665d.collect(new C90019a(interfaceC5606j), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC5625s0<ComponentState<? extends QueryComponentData<InterfaceC46510y0.a, Object>>> m175774a(@NotNull InterfaceC5625s0<? extends AbstractC76863d<? extends T>> interfaceC5625s0, @NotNull InterfaceC84103o0 coroutineScope) {
        Intrinsics.checkNotNullParameter(interfaceC5625s0, "<this>");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        return C5608k.m25683d0(new a(interfaceC5625s0), coroutineScope, InterfaceC5617o0.INSTANCE.m25748c(), m175776c(interfaceC5625s0.getValue()));
    }

    /* renamed from: b */
    public static final List<Error> m175775b(List<EGError> list) {
        if (list == null) {
            return null;
        }
        List<EGError> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new Error.a(((EGError) it.next()).getMessage()).m146427a());
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: c */
    public static final <T> ComponentState<? extends QueryComponentData<InterfaceC46510y0.a, Object>> m175776c(@NotNull AbstractC76863d<? extends T> abstractC76863d) {
        Intrinsics.checkNotNullParameter(abstractC76863d, "<this>");
        if (abstractC76863d instanceof AbstractC76863d.Success) {
            ComponentState.d dVar = ComponentState.d.f42036a;
            AbstractC76863d.Success success = (AbstractC76863d.Success) abstractC76863d;
            Object objMo240752a = success.mo240752a();
            if (objMo240752a instanceof InterfaceC46510y0.a) {
                objMo240752a = null;
            }
            Object obj = objMo240752a == null ? null : objMo240752a;
            Object objMo240752a2 = success.mo240752a();
            InterfaceC46510y0.a aVar = objMo240752a2 instanceof InterfaceC46510y0.a ? (InterfaceC46510y0.a) objMo240752a2 : null;
            boolean cached = success.getCached();
            Map<String, Object> mapM240759d = success.m240759d();
            Map<String, Object> mapMo240753b = success.mo240753b();
            List<EGError> listM240760e = success.m240760e();
            return new ComponentState<>(dVar, new QueryComponentData(obj, false, cached, mapM240759d, mapMo240753b, aVar, listM240760e != null ? m175775b(listM240760e) : null, null, 130, null));
        }
        if (abstractC76863d instanceof AbstractC76863d.Loading) {
            ComponentState.c cVar = ComponentState.c.f42035a;
            AbstractC76863d.Loading loading = (AbstractC76863d.Loading) abstractC76863d;
            Object objMo240752a3 = loading.mo240752a();
            if (objMo240752a3 instanceof InterfaceC46510y0.a) {
                objMo240752a3 = null;
            }
            Object obj2 = objMo240752a3 == null ? null : objMo240752a3;
            Object objMo240752a4 = loading.mo240752a();
            return new ComponentState<>(cVar, new QueryComponentData(obj2, false, false, loading.m240757c(), loading.mo240753b(), objMo240752a4 instanceof InterfaceC46510y0.a ? (InterfaceC46510y0.a) objMo240752a4 : null, null, null, 198, null));
        }
        if (!(abstractC76863d instanceof AbstractC76863d.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        ComponentState.a aVar2 = ComponentState.a.f42033a;
        AbstractC76863d.Error error = (AbstractC76863d.Error) abstractC76863d;
        Object objMo240752a5 = error.mo240752a();
        if (objMo240752a5 instanceof InterfaceC46510y0.a) {
            objMo240752a5 = null;
        }
        Object obj3 = objMo240752a5 == null ? null : objMo240752a5;
        Object objMo240752a6 = error.mo240752a();
        return new ComponentState<>(aVar2, new QueryComponentData(obj3, false, false, error.m240755d(), error.mo240753b(), objMo240752a6 instanceof InterfaceC46510y0.a ? (InterfaceC46510y0.a) objMo240752a6 : null, m175775b(error.m240754c()), error.getThrowable(), 6, null));
    }
}
