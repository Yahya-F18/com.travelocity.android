package com.expedia.profile.helpfeedback.viewmodel;

import androidx.view.C4089e1;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.androidcommon.chatbot.LaunchChatBotArgs;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.services.chatbot.ChatBotRepo;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: HelpFeedbackChatViewModel.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u001e\u0010\u000f\u001a\f\u0012\b\u0012\u00060\rj\u0002`\u000e0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u001e\u0010\u0016\u001a\f\u0012\b\u0012\u00060\rj\u0002`\u000e0\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/profile/helpfeedback/viewmodel/HelpFeedbackChatViewModelImpl;", "Lcom/expedia/profile/helpfeedback/viewmodel/HelpFeedbackChatViewModel;", "Lcom/expedia/bookings/services/chatbot/ChatBotRepo;", "chatBotRepo", "<init>", "(Lcom/expedia/bookings/services/chatbot/ChatBotRepo;)V", "", "title", "", "loadChatBotUrl", "(Ljava/lang/String;)V", "Lcom/expedia/bookings/services/chatbot/ChatBotRepo;", "Law3/d0;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "_error", "Law3/d0;", "Lcom/expedia/bookings/androidcommon/chatbot/LaunchChatBotArgs;", "_launchChatBot", "Law3/i0;", "getError", "()Law3/i0;", "error", "getLaunchChatBot", "launchChatBot", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class HelpFeedbackChatViewModelImpl extends HelpFeedbackChatViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5595d0<Exception> _error;

    @NotNull
    private final InterfaceC5595d0<LaunchChatBotArgs> _launchChatBot;

    @NotNull
    private final ChatBotRepo chatBotRepo;

    /* compiled from: HelpFeedbackChatViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.helpfeedback.viewmodel.HelpFeedbackChatViewModelImpl$loadChatBotUrl$1", m123675f = "HelpFeedbackChatViewModel.kt", m123676l = {Presenter.FLAG_SKIP_ANIMATION_TIME}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.helpfeedback.viewmodel.HelpFeedbackChatViewModelImpl$loadChatBotUrl$1 */
    public static final class C176651 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $title;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C176651(String str, Continuation<? super C176651> continuation) {
            super(2, continuation);
            this.$title = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HelpFeedbackChatViewModelImpl.this.new C176651(this.$title, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<EGResult<String>> interfaceC5604iChatBotConfig = HelpFeedbackChatViewModelImpl.this.chatBotRepo.chatBotConfig(C41063f.m123527n());
                final HelpFeedbackChatViewModelImpl helpFeedbackChatViewModelImpl = HelpFeedbackChatViewModelImpl.this;
                final String str = this.$title;
                InterfaceC5606j<? super EGResult<String>> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.profile.helpfeedback.viewmodel.HelpFeedbackChatViewModelImpl.loadChatBotUrl.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((EGResult<String>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(EGResult<String> eGResult, Continuation<? super Unit> continuation) {
                        if (eGResult instanceof EGResult.Loading) {
                            return Unit.f159932a;
                        }
                        if (!(eGResult instanceof EGResult.Success)) {
                            if (!(eGResult instanceof EGResult.Error)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            Object objEmit = helpFeedbackChatViewModelImpl._error.emit(new Exception(((EGResult.Error) eGResult).getThrowable()), continuation);
                            return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
                        }
                        EGResult.Success success = (EGResult.Success) eGResult;
                        if (StringsKt.m130339n0((CharSequence) success.getData())) {
                            Object objEmit2 = helpFeedbackChatViewModelImpl._error.emit(new IllegalStateException("Empty url"), continuation);
                            return objEmit2 == C23268a.m68194g() ? objEmit2 : Unit.f159932a;
                        }
                        Object objEmit3 = helpFeedbackChatViewModelImpl._launchChatBot.emit(new LaunchChatBotArgs((String) success.getData(), str, "", ""), continuation);
                        return objEmit3 == C23268a.m68194g() ? objEmit3 : Unit.f159932a;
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
            return ((C176651) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public HelpFeedbackChatViewModelImpl(@NotNull ChatBotRepo chatBotRepo) {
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

    @Override // com.expedia.profile.helpfeedback.viewmodel.HelpFeedbackChatViewModel
    public void loadChatBotUrl(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C176651(title, null), 3, null);
    }
}
