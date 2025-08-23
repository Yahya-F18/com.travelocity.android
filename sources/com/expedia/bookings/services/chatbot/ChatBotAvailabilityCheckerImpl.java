package com.expedia.bookings.services.chatbot;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.features.Features;
import com.expedia.bookings.platformfeatures.result.EGResult;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: ChatBotAvailabilityChecker.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/services/chatbot/ChatBotAvailabilityCheckerImpl;", "Lcom/expedia/bookings/services/chatbot/ChatBotAvailabilityChecker;", "Lcom/expedia/bookings/features/FeatureSource;", "featureSource", "Lxv3/k0;", "coroutineDispatcher", "Lcom/expedia/bookings/services/chatbot/ChatBotRepo;", "chatBotRepo", "<init>", "(Lcom/expedia/bookings/features/FeatureSource;Lxv3/k0;Lcom/expedia/bookings/services/chatbot/ChatBotRepo;)V", "", "checkChatBotAvailability", "()V", "Lcom/expedia/bookings/features/FeatureSource;", "Lxv3/k0;", "Lcom/expedia/bookings/services/chatbot/ChatBotRepo;", "Law3/e0;", "", "_chatBotAvailabilityFlow", "Law3/e0;", "chatBotAvailabilityFlow", "getChatBotAvailabilityFlow", "()Law3/e0;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ChatBotAvailabilityCheckerImpl implements ChatBotAvailabilityChecker {

    @NotNull
    private final InterfaceC5597e0<Boolean> _chatBotAvailabilityFlow;

    @NotNull
    private final InterfaceC5597e0<Boolean> chatBotAvailabilityFlow;

    @NotNull
    private final ChatBotRepo chatBotRepo;

    @NotNull
    private final AbstractC84087k0 coroutineDispatcher;

    @NotNull
    private final FeatureSource featureSource;

    /* compiled from: ChatBotAvailabilityChecker.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.services.chatbot.ChatBotAvailabilityCheckerImpl$checkChatBotAvailability$1", m123675f = "ChatBotAvailabilityChecker.kt", m123676l = {32}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.services.chatbot.ChatBotAvailabilityCheckerImpl$checkChatBotAvailability$1 */
    public static final class C125321 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C125321(Continuation<? super C125321> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatBotAvailabilityCheckerImpl.this.new C125321(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<EGResult<String>> interfaceC5604iChatBotConfig = ChatBotAvailabilityCheckerImpl.this.chatBotRepo.chatBotConfig(C41063f.m123527n());
                final ChatBotAvailabilityCheckerImpl chatBotAvailabilityCheckerImpl = ChatBotAvailabilityCheckerImpl.this;
                InterfaceC5606j<? super EGResult<String>> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.services.chatbot.ChatBotAvailabilityCheckerImpl.checkChatBotAvailability.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((EGResult<String>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(EGResult<String> eGResult, Continuation<? super Unit> continuation) {
                        InterfaceC5597e0 interfaceC5597e0 = chatBotAvailabilityCheckerImpl._chatBotAvailabilityFlow;
                        String data = eGResult.getData();
                        interfaceC5597e0.setValue(Boxing.m123669a(!(data == null || StringsKt.m130339n0(data))));
                        return Unit.f159932a;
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
            return ((C125321) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public ChatBotAvailabilityCheckerImpl(@NotNull FeatureSource featureSource, @NotNull AbstractC84087k0 coroutineDispatcher, @NotNull ChatBotRepo chatBotRepo) {
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        Intrinsics.checkNotNullParameter(chatBotRepo, "chatBotRepo");
        this.featureSource = featureSource;
        this.coroutineDispatcher = coroutineDispatcher;
        this.chatBotRepo = chatBotRepo;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(Boolean.FALSE);
        this._chatBotAvailabilityFlow = interfaceC5597e0M25784a;
        this.chatBotAvailabilityFlow = interfaceC5597e0M25784a;
    }

    @Override // com.expedia.bookings.services.chatbot.ChatBotAvailabilityChecker
    public void checkChatBotAvailability() {
        if (this.featureSource.isFeatureEnabled(Features.INSTANCE.getAll().getChatbotConfigService())) {
            C84086k.m264625d(C84107p0.m264714a(this.coroutineDispatcher), null, null, new C125321(null), 3, null);
        } else {
            this._chatBotAvailabilityFlow.setValue(Boolean.FALSE);
        }
    }

    @Override // com.expedia.bookings.services.chatbot.ChatBotAvailabilityChecker
    @NotNull
    public InterfaceC5597e0<Boolean> getChatBotAvailabilityFlow() {
        return this.chatBotAvailabilityFlow;
    }
}
