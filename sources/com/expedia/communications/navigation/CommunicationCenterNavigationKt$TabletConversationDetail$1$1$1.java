package com.expedia.communications.navigation;

import com.expedia.communications.p109vm.NormalConversationDetailViewModelImpl;
import com.expedia.communications.util.GenericUtilKt;
import du3.C23268a;
import gs1.ConversationTopBarDto;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: CommunicationCenterNavigation.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.communications.navigation.CommunicationCenterNavigationKt$TabletConversationDetail$1$1$1", m123675f = "CommunicationCenterNavigation.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class CommunicationCenterNavigationKt$TabletConversationDetail$1$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ NormalConversationDetailViewModelImpl $conversationViewModel;
    final /* synthetic */ ConversationTopBarDto $it;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunicationCenterNavigationKt$TabletConversationDetail$1$1$1(NormalConversationDetailViewModelImpl normalConversationDetailViewModelImpl, ConversationTopBarDto conversationTopBarDto, Continuation<? super CommunicationCenterNavigationKt$TabletConversationDetail$1$1$1> continuation) {
        super(2, continuation);
        this.$conversationViewModel = normalConversationDetailViewModelImpl;
        this.$it = conversationTopBarDto;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommunicationCenterNavigationKt$TabletConversationDetail$1$1$1(this.$conversationViewModel, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        this.$conversationViewModel.updateCard(GenericUtilKt.toJSON(this.$it));
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((CommunicationCenterNavigationKt$TabletConversationDetail$1$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
