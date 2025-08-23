package com.expedia.trips.template.block;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.cars.utils.CarsTestingTags;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsTemplateBlock.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\t\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\bH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\r\u0010\u000eJ4\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00000\u0011H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u0016\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/trips/template/block/TripsTemplateBlock;", "", "", "blockId", "<init>", "(Ljava/lang/String;)V", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "scope", "", "compose", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Landroidx/compose/runtime/a;I)V", "prefetch", "(Lcom/expedia/bookings/data/template/TemplateComponent;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "args", "", "Lcom/expedia/trips/template/block/TripsTemplateBlockType;", "blockMap", "fetch", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchBlockData", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/lang/String;", "getBlockId", "()Ljava/lang/String;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public abstract class TripsTemplateBlock {
    public static final int $stable = 0;

    @NotNull
    private final String blockId;

    /* compiled from: TripsTemplateBlock.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.trips.template.block.TripsTemplateBlock", m123675f = "TripsTemplateBlock.kt", m123676l = {40, 42}, m123677m = "fetch")
    /* renamed from: com.expedia.trips.template.block.TripsTemplateBlock$fetch$1 */
    public static final class C181281 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C181281(Continuation<? super C181281> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TripsTemplateBlock.this.fetch(null, null, null, this);
        }
    }

    public TripsTemplateBlock(@NotNull String blockId) {
        Intrinsics.checkNotNullParameter(blockId, "blockId");
        this.blockId = blockId;
    }

    public static /* synthetic */ Object fetchBlockData$suspendImpl(TripsTemplateBlock tripsTemplateBlock, TemplateComponent templateComponent, TripsViewArgs tripsViewArgs, Continuation<? super Unit> continuation) {
        return Unit.f159932a;
    }

    public abstract void compose(@NotNull TemplateComponent templateComponent, @NotNull TripsTemplateContainerScope<? extends Object> tripsTemplateContainerScope, InterfaceC3048a interfaceC3048a, int i14);

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0071, code lost:
    
        if (xv3.C84107p0.m264718e(r6, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetch(@org.jetbrains.annotations.NotNull com.expedia.bookings.data.template.TemplateComponent r6, @org.jetbrains.annotations.NotNull com.expedia.bookings.androidcommon.navigation.TripsViewArgs r7, @org.jetbrains.annotations.NotNull java.util.Map<com.expedia.trips.template.block.TripsTemplateBlockType, ? extends com.expedia.trips.template.block.TripsTemplateBlock> r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof com.expedia.trips.template.block.TripsTemplateBlock.C181281
            if (r0 == 0) goto L13
            r0 = r9
            com.expedia.trips.template.block.TripsTemplateBlock$fetch$1 r0 = (com.expedia.trips.template.block.TripsTemplateBlock.C181281) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.trips.template.block.TripsTemplateBlock$fetch$1 r0 = new com.expedia.trips.template.block.TripsTemplateBlock$fetch$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L47
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.m122984b(r9)
            goto L74
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            java.lang.Object r5 = r0.L$2
            r8 = r5
            java.util.Map r8 = (java.util.Map) r8
            java.lang.Object r5 = r0.L$1
            r7 = r5
            com.expedia.bookings.androidcommon.navigation.TripsViewArgs r7 = (com.expedia.bookings.androidcommon.navigation.TripsViewArgs) r7
            java.lang.Object r5 = r0.L$0
            r6 = r5
            com.expedia.bookings.data.template.TemplateComponent r6 = (com.expedia.bookings.data.template.TemplateComponent) r6
            kotlin.ResultKt.m122984b(r9)
            goto L59
        L47:
            kotlin.ResultKt.m122984b(r9)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r8
            r0.label = r4
            java.lang.Object r5 = r5.fetchBlockData(r6, r7, r0)
            if (r5 != r1) goto L59
            goto L73
        L59:
            java.util.List r5 = r6.getChildren()
            if (r5 == 0) goto L74
            com.expedia.trips.template.block.TripsTemplateBlock$fetch$2$1 r6 = new com.expedia.trips.template.block.TripsTemplateBlock$fetch$2$1
            r9 = 0
            r6.<init>(r5, r8, r7, r9)
            r0.L$0 = r9
            r0.L$1 = r9
            r0.L$2 = r9
            r0.label = r3
            java.lang.Object r5 = xv3.C84107p0.m264718e(r6, r0)
            if (r5 != r1) goto L74
        L73:
            return r1
        L74:
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.trips.template.block.TripsTemplateBlock.fetch(com.expedia.bookings.data.template.TemplateComponent, com.expedia.bookings.androidcommon.navigation.TripsViewArgs, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public Object fetchBlockData(@NotNull TemplateComponent templateComponent, @NotNull TripsViewArgs tripsViewArgs, @NotNull Continuation<? super Unit> continuation) {
        return fetchBlockData$suspendImpl(this, templateComponent, tripsViewArgs, continuation);
    }

    @NotNull
    public final String getBlockId() {
        return this.blockId;
    }

    public void prefetch(@NotNull TemplateComponent component, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(component, "component");
        interfaceC3048a.mo12271u(-989484708);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-989484708, i14, -1, "com.expedia.trips.template.block.TripsTemplateBlock.prefetch (TripsTemplateBlock.kt:29)");
        }
        interfaceC3048a.mo12271u(-331405498);
        boolean zMo12268t = interfaceC3048a.mo12268t(component);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            List<TemplateComponent> children = component.getChildren();
            if (children == null) {
                children = C41063f.m123527n();
            }
            objMo12199O = children;
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        TripsTemplateContentKt.TripsTemplateBlocksPrefetch((List) objMo12199O, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
