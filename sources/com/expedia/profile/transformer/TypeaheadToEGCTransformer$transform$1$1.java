package com.expedia.profile.transformer;

import aw3.InterfaceC5595d0;
import aw3.InterfaceC5606j;
import du3.C23268a;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: TypeaheadToEGCTransformer.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.profile.transformer.TypeaheadToEGCTransformer$transform$1$1", m123675f = "TypeaheadToEGCTransformer.kt", m123676l = {43}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class TypeaheadToEGCTransformer$transform$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $id;
    int label;
    final /* synthetic */ TypeaheadToEGCTransformer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TypeaheadToEGCTransformer$transform$1$1(TypeaheadToEGCTransformer typeaheadToEGCTransformer, String str, Continuation<? super TypeaheadToEGCTransformer$transform$1$1> continuation) {
        super(2, continuation);
        this.this$0 = typeaheadToEGCTransformer;
        this.$id = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TypeaheadToEGCTransformer$transform$1$1(this.this$0, this.$id, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5595d0<String> flow = this.this$0.typeaheadFlowProvider.getFlow();
            final TypeaheadToEGCTransformer typeaheadToEGCTransformer = this.this$0;
            final String str = this.$id;
            InterfaceC5606j<? super String> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.profile.transformer.TypeaheadToEGCTransformer$transform$1$1.1
                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((String) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(String str2, Continuation<? super Unit> continuation) {
                    typeaheadToEGCTransformer.inputHolder.addInput(str, str2);
                    return Unit.f159932a;
                }
            };
            this.label = 1;
            if (flow.collect(interfaceC5606j, this) == objM68194g) {
                return objM68194g;
            }
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
        }
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((TypeaheadToEGCTransformer$transform$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
