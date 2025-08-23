package jg3;

import androidx.view.AbstractC4086d1;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.DealsEntryPointQuery;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import xv3.AbstractC84087k0;
import xv3.C84107p0;

/* compiled from: DealsDataProvider.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B*\b\u0007\u0012\u0017\u0010\u0006\u001a\u0013\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\u0004\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\f0\u000b¢\u0006\u0004\b\r\u0010\u000eR%\u0010\u0006\u001a\u0013\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\u0004\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ljg3/a;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "", "Lkotlin/jvm/JvmSuppressWildcards;", "Lme/a$b;", "destinationDealsDataProvider", "Lxv3/k0;", "ioDispatcher", "<init>", "(Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;Lxv3/k0;)V", "Law3/s0;", "Luz2/d;", "o3", "()Law3/s0;", "d", "Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "e", "Lxv3/k0;", "discover_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jg3.a */
/* loaded from: classes6.dex */
public final class C36607a extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final RefreshableEGResultRepo<Unit, DealsEntryPointQuery.Data> destinationDealsDataProvider;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 ioDispatcher;

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jg3.a$a */
    public static final class a implements InterfaceC5604i<AbstractC76863d<? extends DealsEntryPointQuery.Data>> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f140527d;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: jg3.a$a$a, reason: collision with other inner class name */
        public static final class C89837a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f140528d;

            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.experiences.discover.item.deals.DealsDataProvider$fetchData$$inlined$map$1$2", m123675f = "DealsDataProvider.kt", m123676l = {50}, m123677m = "emit")
            /* renamed from: jg3.a$a$a$a, reason: collision with other inner class name */
            public static final class C89838a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f140529d;

                /* renamed from: e */
                public int f140530e;

                public C89838a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f140529d = obj;
                    this.f140530e |= Integer.MIN_VALUE;
                    return C89837a.this.emit(null, this);
                }
            }

            public C89837a(InterfaceC5606j interfaceC5606j) {
                this.f140528d = interfaceC5606j;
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
                    boolean r0 = r6 instanceof jg3.C36607a.a.C89837a.C89838a
                    if (r0 == 0) goto L13
                    r0 = r6
                    jg3.a$a$a$a r0 = (jg3.C36607a.a.C89837a.C89838a) r0
                    int r1 = r0.f140530e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f140530e = r1
                    goto L18
                L13:
                    jg3.a$a$a$a r0 = new jg3.a$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f140529d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f140530e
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
                    aw3.j r4 = r4.f140528d
                    com.expedia.bookings.platformfeatures.result.EGResult r5 = (com.expedia.bookings.platformfeatures.result.EGResult) r5
                    uz2.d r5 = com.expedia.bookings.utils.EGResultExtensionsKt.toSharedUIEGResult(r5)
                    r0.f140530e = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L45
                    return r1
                L45:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: jg3.C36607a.a.C89837a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public a(InterfaceC5604i interfaceC5604i) {
            this.f140527d = interfaceC5604i;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j<? super AbstractC76863d<? extends DealsEntryPointQuery.Data>> interfaceC5606j, Continuation continuation) {
            Object objCollect = this.f140527d.collect(new C89837a(interfaceC5606j), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    public C36607a(@NotNull RefreshableEGResultRepo<Unit, DealsEntryPointQuery.Data> destinationDealsDataProvider, @NotNull AbstractC84087k0 ioDispatcher) {
        Intrinsics.checkNotNullParameter(destinationDealsDataProvider, "destinationDealsDataProvider");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.destinationDealsDataProvider = destinationDealsDataProvider;
        this.ioDispatcher = ioDispatcher;
    }

    @NotNull
    /* renamed from: o3 */
    public final InterfaceC5625s0<AbstractC76863d<DealsEntryPointQuery.Data>> m109403o3() {
        return C5608k.m25683d0(new a(this.destinationDealsDataProvider.load(Unit.f159932a)), C84107p0.m264714a(this.ioDispatcher), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), new AbstractC76863d.Loading(null, null, 2, null));
    }
}
