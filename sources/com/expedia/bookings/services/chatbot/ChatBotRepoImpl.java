package com.expedia.bookings.services.chatbot;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.apollographql.apollo.exception.ApolloException;
import com.expedia.bookings.data.sdui.SDUIIntentArgument;
import com.expedia.bookings.extensions.ApolloExtensionsKt;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.webview.WebViewConstants;
import du3.C23268a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.C46469e;
import ma.Error;
import md0.ChatbotIntentValueInput;
import org.jetbrains.annotations.NotNull;
import p708wl.ChatbotConfigQuery;

/* compiled from: ChatBotRepo.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J9\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\bH\u0016¢\u0006\u0004\b\u0007\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/services/chatbot/ChatBotRepoImpl;", "Lcom/expedia/bookings/services/chatbot/ChatBotRepo;", "Lcom/expedia/bookings/services/chatbot/ChatBotRemoteDataSource;", "remoteDataSource", "<init>", "(Lcom/expedia/bookings/services/chatbot/ChatBotRemoteDataSource;)V", "Lwl/a$b;", "chatBotConfig", "", "Lma/h0;", "errors", "Lcom/apollographql/apollo/exception/ApolloException;", "exception", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "handleResponse", "(Lwl/a$b;Ljava/util/List;Lcom/apollographql/apollo/exception/ApolloException;)Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/sdui/SDUIIntentArgument;", "intentArguments", "Law3/i;", "(Ljava/util/List;)Law3/i;", "Lcom/expedia/bookings/services/chatbot/ChatBotRemoteDataSource;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ChatBotRepoImpl implements ChatBotRepo {

    @NotNull
    private final ChatBotRemoteDataSource remoteDataSource;

    /* compiled from: ChatBotRepo.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Law3/j;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "", "it", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.services.chatbot.ChatBotRepoImpl$chatBotConfig$2", m123675f = "ChatBotRepo.kt", m123676l = {WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.services.chatbot.ChatBotRepoImpl$chatBotConfig$2 */
    public static final class C125342 extends SuspendLambda implements Function3<InterfaceC5606j<? super EGResult<? extends String>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C125342(Continuation<? super C125342> continuation) {
            super(3, continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super EGResult<String>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            C125342 c125342 = new C125342(continuation);
            c125342.L$0 = interfaceC5606j;
            c125342.L$1 = th4;
            return c125342.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
                EGResult.Error error = new EGResult.Error(null, (Throwable) this.L$1);
                this.L$0 = null;
                this.label = 1;
                if (interfaceC5606j.emit(error, this) == objM68194g) {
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

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super EGResult<? extends String>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super EGResult<String>>) interfaceC5606j, th4, continuation);
        }
    }

    public ChatBotRepoImpl(@NotNull ChatBotRemoteDataSource remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        this.remoteDataSource = remoteDataSource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EGResult<String> handleResponse(ChatbotConfigQuery.ChatbotConfig chatBotConfig, List<Error> errors, ApolloException exception) {
        if (chatBotConfig != null) {
            ChatbotConfigQuery.WrapperUrl wrapperUrl = chatBotConfig.getVersion().getWrapperUrl();
            String value = wrapperUrl != null ? wrapperUrl.getValue() : null;
            return (value == null || StringsKt.m130339n0(value)) ? new EGResult.Error(null, ApolloExtensionsKt.toIOException(errors)) : new EGResult.Success(value);
        }
        Throwable iOException = exception;
        if (exception == null) {
            iOException = ApolloExtensionsKt.toIOException(errors);
        }
        return new EGResult.Error(null, iOException);
    }

    @Override // com.expedia.bookings.services.chatbot.ChatBotRepo
    @NotNull
    public InterfaceC5604i<EGResult<String>> chatBotConfig(@NotNull List<SDUIIntentArgument> intentArguments) {
        Intrinsics.checkNotNullParameter(intentArguments, "intentArguments");
        List<SDUIIntentArgument> list = intentArguments;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (SDUIIntentArgument sDUIIntentArgument : list) {
            arrayList.add(new ChatbotIntentValueInput(sDUIIntentArgument.getId(), sDUIIntentArgument.getValue()));
        }
        final InterfaceC5604i<C46469e<ChatbotConfigQuery.Data>> interfaceC5604iChatbotConfig = this.remoteDataSource.chatbotConfig(arrayList);
        return C5608k.m25688g(new InterfaceC5604i<EGResult<? extends String>>() { // from class: com.expedia.bookings.services.chatbot.ChatBotRepoImpl$chatBotConfig$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.services.chatbot.ChatBotRepoImpl$chatBotConfig$$inlined$map$1$2 */
            public static final class C125332<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ ChatBotRepoImpl this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.services.chatbot.ChatBotRepoImpl$chatBotConfig$$inlined$map$1$2", m123675f = "ChatBotRepo.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.services.chatbot.ChatBotRepoImpl$chatBotConfig$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C125332.this.emit(null, this);
                    }
                }

                public C125332(InterfaceC5606j interfaceC5606j, ChatBotRepoImpl chatBotRepoImpl) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = chatBotRepoImpl;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.expedia.bookings.services.chatbot.ChatBotRepoImpl$chatBotConfig$$inlined$map$1.C125332.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.expedia.bookings.services.chatbot.ChatBotRepoImpl$chatBotConfig$$inlined$map$1$2$1 r0 = (com.expedia.bookings.services.chatbot.ChatBotRepoImpl$chatBotConfig$$inlined$map$1.C125332.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.services.chatbot.ChatBotRepoImpl$chatBotConfig$$inlined$map$1$2$1 r0 = new com.expedia.bookings.services.chatbot.ChatBotRepoImpl$chatBotConfig$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r7)
                        goto L57
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.m122984b(r7)
                        aw3.j r7 = r5.$this_unsafeFlow
                        ma.e r6 = (ma.C46469e) r6
                        D extends ma.u0$a r2 = r6.data
                        wl.a$d r2 = (p708wl.ChatbotConfigQuery.Data) r2
                        if (r2 == 0) goto L43
                        wl.a$b r2 = r2.getChatbotConfig()
                        goto L44
                    L43:
                        r2 = 0
                    L44:
                        com.expedia.bookings.services.chatbot.ChatBotRepoImpl r5 = r5.this$0
                        java.util.List<ma.h0> r4 = r6.errors
                        com.apollographql.apollo.exception.ApolloException r6 = r6.exception
                        com.expedia.bookings.platformfeatures.result.EGResult r5 = com.expedia.bookings.services.chatbot.ChatBotRepoImpl.access$handleResponse(r5, r2, r4, r6)
                        r0.label = r3
                        java.lang.Object r5 = r7.emit(r5, r0)
                        if (r5 != r1) goto L57
                        return r1
                    L57:
                        kotlin.Unit r5 = kotlin.Unit.f159932a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.chatbot.ChatBotRepoImpl$chatBotConfig$$inlined$map$1.C125332.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends String>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iChatbotConfig.collect(new C125332(interfaceC5606j, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }, new C125342(null));
    }
}
