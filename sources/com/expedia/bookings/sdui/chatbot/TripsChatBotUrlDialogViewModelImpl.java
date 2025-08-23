package com.expedia.bookings.sdui.chatbot;

import androidx.view.C4089e1;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.chatbot.LaunchChatBotArgs;
import com.expedia.bookings.data.sdui.SDUIIntentArgument;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.services.chatbot.ChatBotRepo;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TripsChatBotUrlDialogViewModel.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u001e\u0010\u0013\u001a\f\u0012\b\u0012\u00060\u0011j\u0002`\u00120\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u001e\u0010\u001a\u001a\f\u0012\b\u0012\u00060\u0011j\u0002`\u00120\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/sdui/chatbot/TripsChatBotUrlDialogViewModelImpl;", "Lcom/expedia/bookings/sdui/chatbot/TripsChatBotUrlDialogViewModel;", "Lcom/expedia/bookings/services/chatbot/ChatBotRepo;", "chatBotRepo", "<init>", "(Lcom/expedia/bookings/services/chatbot/ChatBotRepo;)V", "", "title", "pageName", "", "Lcom/expedia/bookings/data/sdui/SDUIIntentArgument;", "intentArguments", "", "loadChatBotUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "Lcom/expedia/bookings/services/chatbot/ChatBotRepo;", "Law3/d0;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "_error", "Law3/d0;", "Lcom/expedia/bookings/androidcommon/chatbot/LaunchChatBotArgs;", "_launchChatBot", "Law3/i0;", "getError", "()Law3/i0;", "error", "getLaunchChatBot", "launchChatBot", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsChatBotUrlDialogViewModelImpl extends TripsChatBotUrlDialogViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5595d0<Exception> _error;

    @NotNull
    private final InterfaceC5595d0<LaunchChatBotArgs> _launchChatBot;

    @NotNull
    private final ChatBotRepo chatBotRepo;

    /* compiled from: TripsChatBotUrlDialogViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.chatbot.TripsChatBotUrlDialogViewModelImpl$loadChatBotUrl$1", m123675f = "TripsChatBotUrlDialogViewModel.kt", m123676l = {43}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.chatbot.TripsChatBotUrlDialogViewModelImpl$loadChatBotUrl$1 */
    public static final class C122391 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<SDUIIntentArgument> $intentArguments;
        final /* synthetic */ String $pageName;
        final /* synthetic */ String $title;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C122391(List<SDUIIntentArgument> list, String str, String str2, Continuation<? super C122391> continuation) {
            super(2, continuation);
            this.$intentArguments = list;
            this.$title = str;
            this.$pageName = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripsChatBotUrlDialogViewModelImpl.this.new C122391(this.$intentArguments, this.$title, this.$pageName, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<EGResult<String>> interfaceC5604iChatBotConfig = TripsChatBotUrlDialogViewModelImpl.this.chatBotRepo.chatBotConfig(this.$intentArguments);
                final String str = this.$title;
                final String str2 = this.$pageName;
                final TripsChatBotUrlDialogViewModelImpl tripsChatBotUrlDialogViewModelImpl = TripsChatBotUrlDialogViewModelImpl.this;
                InterfaceC5606j<? super EGResult<String>> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.sdui.chatbot.TripsChatBotUrlDialogViewModelImpl.loadChatBotUrl.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((EGResult<String>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(EGResult<String> eGResult, Continuation<? super Unit> continuation) {
                        if (eGResult instanceof EGResult.Loading) {
                            return Unit.f159932a;
                        }
                        if (eGResult instanceof EGResult.Success) {
                            Object objEmit = tripsChatBotUrlDialogViewModelImpl._launchChatBot.emit(new LaunchChatBotArgs((String) ((EGResult.Success) eGResult).getData(), str, str2, null), continuation);
                            return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
                        }
                        if (!(eGResult instanceof EGResult.Error)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        Object objEmit2 = tripsChatBotUrlDialogViewModelImpl._error.emit(new Exception(((EGResult.Error) eGResult).getThrowable()), continuation);
                        return objEmit2 == C23268a.m68194g() ? objEmit2 : Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5604iChatBotConfig.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C122391) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public TripsChatBotUrlDialogViewModelImpl(@NotNull ChatBotRepo chatBotRepo) {
        Intrinsics.checkNotNullParameter(chatBotRepo, "chatBotRepo");
        this.chatBotRepo = chatBotRepo;
        this._error = C5609k0.m25715b(0, 0, null, 7, null);
        this._launchChatBot = C5609k0.m25715b(0, 0, null, 7, null);
    }

    @Override // com.expedia.bookings.androidcommon.chatbot.AbstractChatBotUrlDialogFragmentViewModel
    @NotNull
    public InterfaceC5605i0<Exception> getError() {
        return this._error;
    }

    @Override // com.expedia.bookings.androidcommon.chatbot.AbstractChatBotUrlDialogFragmentViewModel
    @NotNull
    public InterfaceC5605i0<LaunchChatBotArgs> getLaunchChatBot() {
        return this._launchChatBot;
    }

    @Override // com.expedia.bookings.sdui.chatbot.TripsChatBotUrlDialogViewModel
    public void loadChatBotUrl(@NotNull String title, @NotNull String pageName, @NotNull List<SDUIIntentArgument> intentArguments) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(intentArguments, "intentArguments");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C122391(intentArguments, title, pageName, null), 3, null);
    }
}
