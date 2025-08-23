package com.vacsdk.vacwebsocket.provider.ably;

import aw3.InterfaceC5595d0;
import com.vacsdk.vacwebsocket.model.VacWebsocketType;
import du3.C23268a;
import io.ably.lib.util.Log;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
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
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: AblyProviderSettings.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\u001a/\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002¢\u0006\u0004\b\b\u0010\t\u001aS\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a!\u0010\u0013\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0015\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\"\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"", "enableLibraryLogOutput", "Law3/d0;", "Lkotlin/Pair;", "Lcom/vacsdk/vacwebsocket/model/VacWebsocketType;", "", "websocketStatus", "Lio/ably/lib/util/Log$LogHandler;", "createLogHandler", "(ZLaw3/d0;)Lio/ably/lib/util/Log$LogHandler;", "", "severity", "tag", "msg", "", "tr", "", "logHandlerInternal", "(ZLaw3/d0;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "checkForTokenError", "(Ljava/lang/String;Ljava/lang/Throwable;)Z", "ABLY_ENVIRONMENT", "Ljava/lang/String;", "", "ABLY_FALLBACK_URLS", "Ljava/util/List;", "getABLY_FALLBACK_URLS", "()Ljava/util/List;", "vacwebsocket"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class AblyProviderSettingsKt {

    @NotNull
    public static final String ABLY_ENVIRONMENT = "expedia";

    @NotNull
    private static final List<String> ABLY_FALLBACK_URLS = C41063f.m123530q("expedia-a-fallback.ably-realtime.com", "expedia-b-fallback.ably-realtime.com", "expedia-c-fallback.ably-realtime.com", "expedia-d-fallback.ably-realtime.com", "expedia-e-fallback.ably-realtime.com");

    /* compiled from: AblyProviderSettings.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "com.vacsdk.vacwebsocket.provider.ably.AblyProviderSettingsKt$logHandlerInternal$1", m123675f = "AblyProviderSettings.kt", m123676l = {72}, m123677m = "invokeSuspend")
    /* renamed from: com.vacsdk.vacwebsocket.provider.ably.AblyProviderSettingsKt$logHandlerInternal$1 */
    public static final class C203951 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $output;
        final /* synthetic */ InterfaceC5595d0<Pair<VacWebsocketType, String>> $websocketStatus;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C203951(InterfaceC5595d0<Pair<VacWebsocketType, String>> interfaceC5595d0, String str, Continuation<? super C203951> continuation) {
            super(2, continuation);
            this.$websocketStatus = interfaceC5595d0;
            this.$output = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new C203951(this.$websocketStatus, this.$output, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0<Pair<VacWebsocketType, String>> interfaceC5595d0 = this.$websocketStatus;
                Pair<VacWebsocketType, String> pair = new Pair<>(VacWebsocketType.VAC_WEBSOCKET_LIB_WS_TOKEN_ERROR, this.$output);
                this.label = 1;
                if (interfaceC5595d0.emit(pair, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C203951) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AblyProviderSettings.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "com.vacsdk.vacwebsocket.provider.ably.AblyProviderSettingsKt$logHandlerInternal$2", m123675f = "AblyProviderSettings.kt", m123676l = {78}, m123677m = "invokeSuspend")
    /* renamed from: com.vacsdk.vacwebsocket.provider.ably.AblyProviderSettingsKt$logHandlerInternal$2 */
    public static final class C203962 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $output;
        final /* synthetic */ InterfaceC5595d0<Pair<VacWebsocketType, String>> $websocketStatus;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C203962(InterfaceC5595d0<Pair<VacWebsocketType, String>> interfaceC5595d0, String str, Continuation<? super C203962> continuation) {
            super(2, continuation);
            this.$websocketStatus = interfaceC5595d0;
            this.$output = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new C203962(this.$websocketStatus, this.$output, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0<Pair<VacWebsocketType, String>> interfaceC5595d0 = this.$websocketStatus;
                Pair<VacWebsocketType, String> pair = new Pair<>(VacWebsocketType.VAC_WEBSOCKET_LIB_ERROR, this.$output);
                this.label = 1;
                if (interfaceC5595d0.emit(pair, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C203962) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    private static final boolean checkForTokenError(String str, Throwable th4) {
        String message;
        return (StringsKt.m130297S(str, "Unexpected exception attempting connection", true) && th4 != null && (message = th4.getMessage()) != null && StringsKt.m130297S(message, "Auth.requestToken", true)) || StringsKt.m130297S(str, "Auth.requestToken", true) || StringsKt.m130297S(str, "Token expired", true) || StringsKt.m130297S(str, "Error verifying JWT", true);
    }

    @NotNull
    public static final Log.LogHandler createLogHandler(final boolean z14, @NotNull final InterfaceC5595d0<Pair<VacWebsocketType, String>> websocketStatus) {
        Intrinsics.checkNotNullParameter(websocketStatus, "websocketStatus");
        return new Log.LogHandler() { // from class: com.vacsdk.vacwebsocket.provider.ably.b
            @Override // io.ably.lib.util.Log.LogHandler
            public final void println(int i14, String str, String str2, Throwable th4) {
                AblyProviderSettingsKt.createLogHandler$lambda$0(z14, websocketStatus, i14, str, str2, th4);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createLogHandler$lambda$0(boolean z14, InterfaceC5595d0 websocketStatus, int i14, String tag, String msg, Throwable th4) {
        Intrinsics.checkNotNullParameter(websocketStatus, "$websocketStatus");
        Intrinsics.checkNotNullExpressionValue(tag, "tag");
        Intrinsics.checkNotNullExpressionValue(msg, "msg");
        logHandlerInternal(z14, websocketStatus, i14, tag, msg, th4);
    }

    @NotNull
    public static final List<String> getABLY_FALLBACK_URLS() {
        return ABLY_FALLBACK_URLS;
    }

    public static final void logHandlerInternal(boolean z14, @NotNull InterfaceC5595d0<Pair<VacWebsocketType, String>> websocketStatus, int i14, @NotNull String tag, @NotNull String msg, Throwable th4) {
        String message;
        String message2;
        String message3;
        Intrinsics.checkNotNullParameter(websocketStatus, "websocketStatus");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (z14) {
            String str = "msg: " + msg + ", throwable: " + th4 + ", tag: " + tag + ", severity: " + i14;
            if (StringsKt.m130297S(msg, "connection error", true)) {
                Boolean boolValueOf = (th4 == null || (message3 = th4.getMessage()) == null) ? null : Boolean.valueOf(StringsKt.m130297S(message3, "Software caused connection abort", true));
                Boolean boolValueOf2 = (th4 == null || (message2 = th4.getMessage()) == null) ? null : Boolean.valueOf(StringsKt.m130297S(message2, "Unable to resolve host", true));
                Boolean boolValueOf3 = (th4 == null || (message = th4.getMessage()) == null) ? null : Boolean.valueOf(StringsKt.m130297S(message, "I/O error during system call", true));
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.m123810e(boolValueOf, bool) || Intrinsics.m123810e(boolValueOf2, bool) || Intrinsics.m123810e(boolValueOf3, bool)) {
                    return;
                }
            }
            if (checkForTokenError(msg, th4)) {
                C84086k.m264625d(C84107p0.m264714a(C84060e1.m264495b()), null, null, new C203951(websocketStatus, str, null), 3, null);
            } else {
                C84086k.m264625d(C84107p0.m264714a(C84060e1.m264495b()), null, null, new C203962(websocketStatus, str, null), 3, null);
            }
        }
    }
}
