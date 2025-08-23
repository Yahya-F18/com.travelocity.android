package com.expedia.bookings.stories;

import androidx.media3.exoplayer.InterfaceC4371k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import du3.C23268a;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: StoriesComposables.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.stories.StoriesComposablesKt$Story$2$4$1", m123675f = "StoriesComposables.kt", m123676l = {173}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class StoriesComposablesKt$Story$2$4$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC4371k $player;
    final /* synthetic */ InterfaceC53426d3<Boolean> $sound;
    final /* synthetic */ StoriesActivityViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoriesComposablesKt$Story$2$4$1(InterfaceC53426d3<Boolean> interfaceC53426d3, StoriesActivityViewModel storiesActivityViewModel, InterfaceC4371k interfaceC4371k, Continuation<? super StoriesComposablesKt$Story$2$4$1> continuation) {
        super(2, continuation);
        this.$sound = interfaceC53426d3;
        this.$viewModel = storiesActivityViewModel;
        this.$player = interfaceC4371k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$0(InterfaceC53426d3 interfaceC53426d3) {
        return ((Boolean) interfaceC53426d3.getValue()).booleanValue();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StoriesComposablesKt$Story$2$4$1(this.$sound, this.$viewModel, this.$player, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            final InterfaceC53426d3<Boolean> interfaceC53426d3 = this.$sound;
            InterfaceC5604i interfaceC5604iM167632s = C53493s2.m167632s(new Function0() { // from class: com.expedia.bookings.stories.r
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(StoriesComposablesKt$Story$2$4$1.invokeSuspend$lambda$0(interfaceC53426d3));
                }
            });
            final StoriesActivityViewModel storiesActivityViewModel = this.$viewModel;
            final InterfaceC4371k interfaceC4371k = this.$player;
            InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.stories.StoriesComposablesKt$Story$2$4$1.2
                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                }

                public final Object emit(boolean z14, Continuation<? super Unit> continuation) {
                    storiesActivityViewModel.setPlayerSound(interfaceC4371k);
                    return Unit.f159932a;
                }
            };
            this.label = 1;
            if (interfaceC5604iM167632s.collect(interfaceC5606j, this) == objM68194g) {
                return objM68194g;
            }
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((StoriesComposablesKt$Story$2$4$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
