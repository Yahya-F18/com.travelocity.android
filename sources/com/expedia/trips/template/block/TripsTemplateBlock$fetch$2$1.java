package com.expedia.trips.template.block;

import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.data.template.TemplateComponent;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import xv3.InterfaceC84103o0;

/* compiled from: TripsTemplateBlock.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.trips.template.block.TripsTemplateBlock$fetch$2$1", m123675f = "TripsTemplateBlock.kt", m123676l = {44}, m123677m = "invokeSuspend")
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripsTemplateBlock$fetch$2$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ TripsViewArgs $args;
    final /* synthetic */ Map<TripsTemplateBlockType, TripsTemplateBlock> $blockMap;
    final /* synthetic */ List<TemplateComponent> $children;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TripsTemplateBlock$fetch$2$1(List<TemplateComponent> list, Map<TripsTemplateBlockType, ? extends TripsTemplateBlock> map, TripsViewArgs tripsViewArgs, Continuation<? super TripsTemplateBlock$fetch$2$1> continuation) {
        super(2, continuation);
        this.$children = list;
        this.$blockMap = map;
        this.$args = tripsViewArgs;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TripsTemplateBlock$fetch$2$1(this.$children, this.$blockMap, this.$args, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TripsViewArgs tripsViewArgs;
        Map<TripsTemplateBlockType, TripsTemplateBlock> map;
        Iterator it;
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            List<TemplateComponent> list = this.$children;
            Map<TripsTemplateBlockType, TripsTemplateBlock> map2 = this.$blockMap;
            tripsViewArgs = this.$args;
            map = map2;
            it = list.iterator();
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) this.L$2;
            tripsViewArgs = (TripsViewArgs) this.L$1;
            map = (Map) this.L$0;
            ResultKt.m122984b(obj);
        }
        while (it.hasNext()) {
            TemplateComponent templateComponent = (TemplateComponent) it.next();
            TripsTemplateBlock tripsTemplateBlock = map.get(TripsTemplateBlockTypeKt.getTripsTemplateBlockType(templateComponent));
            if (tripsTemplateBlock != null) {
                this.L$0 = map;
                this.L$1 = tripsViewArgs;
                this.L$2 = it;
                this.label = 1;
                if (tripsTemplateBlock.fetch(templateComponent, tripsViewArgs, map, this) == objM68194g) {
                    return objM68194g;
                }
            }
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((TripsTemplateBlock$fetch$2$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
