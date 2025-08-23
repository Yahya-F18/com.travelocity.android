package com.expedia.communications.p109vm;

import androidx.view.C4089e1;
import com.expedia.bookings.notification.viewmodel.ConversationDetailComponentViewModel;
import com.expedia.communications.domain.conversations.UpdateConversationStateUseCase;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ConversationDetailComponentViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J<\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/communications/vm/ConversationDetailComponentViewModelImpl;", "Lcom/expedia/bookings/notification/viewmodel/ConversationDetailComponentViewModel;", "updateConversationStateUseCase", "Lcom/expedia/communications/domain/conversations/UpdateConversationStateUseCase;", "<init>", "(Lcom/expedia/communications/domain/conversations/UpdateConversationStateUseCase;)V", "markAsSeen", "", "author", "", "authorChannel", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "sentDateTime", "onSuccess", "Lkotlin/Function0;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ConversationDetailComponentViewModelImpl extends ConversationDetailComponentViewModel {
    public static final int $stable = 8;

    @NotNull
    private final UpdateConversationStateUseCase updateConversationStateUseCase;

    /* compiled from: ConversationDetailComponentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.communications.vm.ConversationDetailComponentViewModelImpl$markAsSeen$1", m123675f = "ConversationDetailComponentViewModelImpl.kt", m123676l = {21}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.communications.vm.ConversationDetailComponentViewModelImpl$markAsSeen$1 */
    public static final class C142291 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $author;
        final /* synthetic */ String $authorChannel;
        final /* synthetic */ String $conversationId;
        final /* synthetic */ Function0<Unit> $onSuccess;
        final /* synthetic */ String $sentDateTime;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C142291(String str, String str2, String str3, String str4, Function0<Unit> function0, Continuation<? super C142291> continuation) {
            super(2, continuation);
            this.$author = str;
            this.$authorChannel = str2;
            this.$conversationId = str3;
            this.$sentDateTime = str4;
            this.$onSuccess = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConversationDetailComponentViewModelImpl.this.new C142291(this.$author, this.$authorChannel, this.$conversationId, this.$sentDateTime, this.$onSuccess, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C142291 c142291;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                UpdateConversationStateUseCase updateConversationStateUseCase = ConversationDetailComponentViewModelImpl.this.updateConversationStateUseCase;
                String str = this.$author;
                String str2 = this.$authorChannel;
                String str3 = this.$conversationId;
                String str4 = this.$sentDateTime;
                this.label = 1;
                c142291 = this;
                obj = updateConversationStateUseCase.invoke(str, str2, str3, str4, c142291);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                c142291 = this;
            }
            if (((Boolean) obj).booleanValue()) {
                c142291.$onSuccess.invoke();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C142291) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public ConversationDetailComponentViewModelImpl(@NotNull UpdateConversationStateUseCase updateConversationStateUseCase) {
        Intrinsics.checkNotNullParameter(updateConversationStateUseCase, "updateConversationStateUseCase");
        this.updateConversationStateUseCase = updateConversationStateUseCase;
    }

    @Override // com.expedia.bookings.notification.viewmodel.ConversationDetailComponentViewModel
    public void markAsSeen(String author, String authorChannel, @NotNull String conversationId, String sentDateTime, @NotNull Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        C84086k.m264625d(C4089e1.m18680a(this), C84060e1.m264495b(), null, new C142291(author, authorChannel, conversationId, sentDateTime, onSuccess, null), 2, null);
    }
}
