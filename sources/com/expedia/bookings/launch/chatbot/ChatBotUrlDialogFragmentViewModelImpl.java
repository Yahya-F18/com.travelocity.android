package com.expedia.bookings.launch.chatbot;

import androidx.view.C4089e1;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.analytics.tracking.data.UISPrimePageDataProvider;
import com.expedia.bookings.androidcommon.chatbot.LaunchChatBotArgs;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.services.chatbot.ChatBotRepo;
import com.expedia.bookings.tracking.ChatBotTracking;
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

/* compiled from: ChatBotUrlDialogFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u001e\u0010\u0019\u001a\f\u0012\b\u0012\u00060\u0017j\u0002`\u00180\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u001e\u0010 \u001a\f\u0012\b\u0012\u00060\u0017j\u0002`\u00180\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u001f¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/launch/chatbot/ChatBotUrlDialogFragmentViewModelImpl;", "Lcom/expedia/bookings/launch/chatbot/ChatBotUrlDialogFragmentViewModel;", "Lcom/expedia/bookings/tracking/ChatBotTracking;", "chatBotTracking", "Lcom/expedia/analytics/tracking/data/UISPrimePageDataProvider;", "pageDataProvider", "Lcom/expedia/bookings/services/chatbot/ChatBotRepo;", "chatBotRepo", "<init>", "(Lcom/expedia/bookings/tracking/ChatBotTracking;Lcom/expedia/analytics/tracking/data/UISPrimePageDataProvider;Lcom/expedia/bookings/services/chatbot/ChatBotRepo;)V", "", "pageName", "trackingPageName", "pageLocation", "", "fromFabClick", "", "loadChatBotUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "Lcom/expedia/bookings/tracking/ChatBotTracking;", "Lcom/expedia/analytics/tracking/data/UISPrimePageDataProvider;", "Lcom/expedia/bookings/services/chatbot/ChatBotRepo;", "Law3/d0;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "_error", "Law3/d0;", "Lcom/expedia/bookings/androidcommon/chatbot/LaunchChatBotArgs;", "_launchChatBot", "Law3/i0;", "getError", "()Law3/i0;", "error", "getLaunchChatBot", "launchChatBot", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ChatBotUrlDialogFragmentViewModelImpl extends ChatBotUrlDialogFragmentViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5595d0<Exception> _error;

    @NotNull
    private final InterfaceC5595d0<LaunchChatBotArgs> _launchChatBot;

    @NotNull
    private final ChatBotRepo chatBotRepo;

    @NotNull
    private final ChatBotTracking chatBotTracking;

    @NotNull
    private final UISPrimePageDataProvider pageDataProvider;

    /* compiled from: ChatBotUrlDialogFragmentViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.chatbot.ChatBotUrlDialogFragmentViewModelImpl$loadChatBotUrl$1", m123675f = "ChatBotUrlDialogFragmentViewModel.kt", m123676l = {49}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.chatbot.ChatBotUrlDialogFragmentViewModelImpl$loadChatBotUrl$1 */
    public static final class C117231 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $fromFabClick;
        final /* synthetic */ String $pageName;
        final /* synthetic */ String $trackingPageName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C117231(boolean z14, String str, String str2, Continuation<? super C117231> continuation) {
            super(2, continuation);
            this.$fromFabClick = z14;
            this.$trackingPageName = str;
            this.$pageName = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatBotUrlDialogFragmentViewModelImpl.this.new C117231(this.$fromFabClick, this.$trackingPageName, this.$pageName, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<EGResult<String>> interfaceC5604iChatBotConfig = ChatBotUrlDialogFragmentViewModelImpl.this.chatBotRepo.chatBotConfig(C41063f.m123527n());
                final ChatBotUrlDialogFragmentViewModelImpl chatBotUrlDialogFragmentViewModelImpl = ChatBotUrlDialogFragmentViewModelImpl.this;
                final boolean z14 = this.$fromFabClick;
                final String str = this.$trackingPageName;
                final String str2 = this.$pageName;
                InterfaceC5606j<? super EGResult<String>> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.launch.chatbot.ChatBotUrlDialogFragmentViewModelImpl.loadChatBotUrl.1.1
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
                            Object objEmit = chatBotUrlDialogFragmentViewModelImpl._error.emit(new Exception(((EGResult.Error) eGResult).getThrowable()), continuation);
                            return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
                        }
                        EGResult.Success success = (EGResult.Success) eGResult;
                        if (StringsKt.m130339n0((CharSequence) success.getData())) {
                            Object objEmit2 = chatBotUrlDialogFragmentViewModelImpl._error.emit(new IllegalStateException("Empty url"), continuation);
                            return objEmit2 == C23268a.m68194g() ? objEmit2 : Unit.f159932a;
                        }
                        if (z14) {
                            chatBotUrlDialogFragmentViewModelImpl.chatBotTracking.trackChatBotFabClick(str, chatBotUrlDialogFragmentViewModelImpl.pageDataProvider.getPageData());
                        }
                        Object objEmit3 = chatBotUrlDialogFragmentViewModelImpl._launchChatBot.emit(new LaunchChatBotArgs((String) success.getData(), " ", str2, str), continuation);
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
            return ((C117231) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public ChatBotUrlDialogFragmentViewModelImpl(@NotNull ChatBotTracking chatBotTracking, @NotNull UISPrimePageDataProvider pageDataProvider, @NotNull ChatBotRepo chatBotRepo) {
        Intrinsics.checkNotNullParameter(chatBotTracking, "chatBotTracking");
        Intrinsics.checkNotNullParameter(pageDataProvider, "pageDataProvider");
        Intrinsics.checkNotNullParameter(chatBotRepo, "chatBotRepo");
        this.chatBotTracking = chatBotTracking;
        this.pageDataProvider = pageDataProvider;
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

    @Override // com.expedia.bookings.launch.chatbot.ChatBotUrlDialogFragmentViewModel
    public void loadChatBotUrl(@NotNull String pageName, @NotNull String trackingPageName, @NotNull String pageLocation, boolean fromFabClick) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(trackingPageName, "trackingPageName");
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C117231(fromFabClick, trackingPageName, pageName, null), 3, null);
    }
}
