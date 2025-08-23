package com.expedia.bookings.androidcommon.trustwidget;

import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.google.gson.C19427e;
import du3.C23268a;
import io.ably.lib.http.HttpConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74584p;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: EFRServiceImpl.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001cB3\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001aR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/trustwidget/EFRServiceImpl;", "Lcom/expedia/bookings/androidcommon/trustwidget/EFRService;", "Lxv3/o0;", "coroutineScope", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "Ltz2/p;", "httpClientProvider", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "logger", "Lcom/expedia/bookings/androidcommon/trustwidget/TrustWidgetPayloadProvider;", "trustWidgetPayloadProvider", "<init>", "(Lxv3/o0;Lcom/expedia/bookings/server/EndpointProviderInterface;Ltz2/p;Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;Lcom/expedia/bookings/androidcommon/trustwidget/TrustWidgetPayloadProvider;)V", "Lcom/expedia/bookings/androidcommon/trustwidget/EFRPayloadConfiguration;", "clientConfig", "", "getTrustWidgetPayload", "(Lcom/expedia/bookings/androidcommon/trustwidget/EFRPayloadConfiguration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "config", "", "postEfr", "(Lcom/expedia/bookings/androidcommon/trustwidget/EFRPayloadConfiguration;)V", "Lxv3/o0;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "Ltz2/p;", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "Lcom/expedia/bookings/androidcommon/trustwidget/TrustWidgetPayloadProvider;", "VrboTWRequestBody", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class EFRServiceImpl implements EFRService {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC84103o0 coroutineScope;

    @NotNull
    private final EndpointProviderInterface endpointProvider;

    @NotNull
    private final InterfaceC74584p httpClientProvider;

    @NotNull
    private final FirebaseCrashlyticsLogger logger;

    @NotNull
    private final TrustWidgetPayloadProvider trustWidgetPayloadProvider;

    /* compiled from: EFRServiceImpl.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/trustwidget/EFRServiceImpl$VrboTWRequestBody;", "", "requestId", "", "payload", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getRequestId", "()Ljava/lang/String;", "getPayload", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class VrboTWRequestBody {
        public static final int $stable = 0;

        @InterfaceC55851c("eg_tw_payload")
        @NotNull
        private final String payload;

        @InterfaceC55851c("eg_tw_payload_request_id")
        @NotNull
        private final String requestId;

        public VrboTWRequestBody(@NotNull String requestId, @NotNull String payload) {
            Intrinsics.checkNotNullParameter(requestId, "requestId");
            Intrinsics.checkNotNullParameter(payload, "payload");
            this.requestId = requestId;
            this.payload = payload;
        }

        public static /* synthetic */ VrboTWRequestBody copy$default(VrboTWRequestBody vrboTWRequestBody, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = vrboTWRequestBody.requestId;
            }
            if ((i14 & 2) != 0) {
                str2 = vrboTWRequestBody.payload;
            }
            return vrboTWRequestBody.copy(str, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getRequestId() {
            return this.requestId;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getPayload() {
            return this.payload;
        }

        @NotNull
        public final VrboTWRequestBody copy(@NotNull String requestId, @NotNull String payload) {
            Intrinsics.checkNotNullParameter(requestId, "requestId");
            Intrinsics.checkNotNullParameter(payload, "payload");
            return new VrboTWRequestBody(requestId, payload);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VrboTWRequestBody)) {
                return false;
            }
            VrboTWRequestBody vrboTWRequestBody = (VrboTWRequestBody) other;
            return Intrinsics.m123810e(this.requestId, vrboTWRequestBody.requestId) && Intrinsics.m123810e(this.payload, vrboTWRequestBody.payload);
        }

        @NotNull
        public final String getPayload() {
            return this.payload;
        }

        @NotNull
        public final String getRequestId() {
            return this.requestId;
        }

        public int hashCode() {
            return (this.requestId.hashCode() * 31) + this.payload.hashCode();
        }

        @NotNull
        public String toString() {
            return "VrboTWRequestBody(requestId=" + this.requestId + ", payload=" + this.payload + ")";
        }
    }

    /* compiled from: EFRServiceImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.trustwidget.EFRServiceImpl$postEfr$1", m123675f = "EFRServiceImpl.kt", m123676l = {31}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.androidcommon.trustwidget.EFRServiceImpl$postEfr$1 */
    public static final class C106321 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ EFRPayloadConfiguration $config;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C106321(EFRPayloadConfiguration eFRPayloadConfiguration, Continuation<? super C106321> continuation) {
            super(2, continuation);
            this.$config = eFRPayloadConfiguration;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EFRServiceImpl.this.new C106321(this.$config, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    EFRServiceImpl eFRServiceImpl = EFRServiceImpl.this;
                    EFRPayloadConfiguration eFRPayloadConfiguration = this.$config;
                    this.label = 1;
                    obj = eFRServiceImpl.getTrustWidgetPayload(eFRPayloadConfiguration, this);
                    if (obj == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                String e3EndpointUrlWithPath = EFRServiceImpl.this.endpointProvider.getE3EndpointUrlWithPath("efr/post");
                String strM53917x = new C19427e().m53917x(new VrboTWRequestBody(this.$config.getRequestId(), (String) obj));
                Request.Builder builderUrl = new Request.Builder().url(e3EndpointUrlWithPath);
                RequestBody.Companion companion = RequestBody.INSTANCE;
                Intrinsics.m123812g(strM53917x);
                FirebasePerfOkHttpClient.execute(InterfaceC74584p.a.m234658a(EFRServiceImpl.this.httpClientProvider, null, 1, null).newCall(builderUrl.post(companion.create(strM53917x, MediaType.INSTANCE.parse(HttpConstants.ContentTypes.JSON))).build()));
            } catch (Exception e14) {
                EFRServiceImpl.this.logger.logException(e14);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C106321) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public EFRServiceImpl(@NotNull InterfaceC84103o0 coroutineScope, @NotNull EndpointProviderInterface endpointProvider, @NotNull InterfaceC74584p httpClientProvider, @NotNull FirebaseCrashlyticsLogger logger, @NotNull TrustWidgetPayloadProvider trustWidgetPayloadProvider) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(httpClientProvider, "httpClientProvider");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(trustWidgetPayloadProvider, "trustWidgetPayloadProvider");
        this.coroutineScope = coroutineScope;
        this.endpointProvider = endpointProvider;
        this.httpClientProvider = httpClientProvider;
        this.logger = logger;
        this.trustWidgetPayloadProvider = trustWidgetPayloadProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getTrustWidgetPayload(EFRPayloadConfiguration eFRPayloadConfiguration, Continuation<? super String> continuation) {
        return this.trustWidgetPayloadProvider.getPayload(eFRPayloadConfiguration, continuation);
    }

    @Override // com.expedia.bookings.androidcommon.trustwidget.EFRService
    public void postEfr(@NotNull EFRPayloadConfiguration config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C84086k.m264625d(this.coroutineScope, null, null, new C106321(config, null), 3, null);
    }
}
