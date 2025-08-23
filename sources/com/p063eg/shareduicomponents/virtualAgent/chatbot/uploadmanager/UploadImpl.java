package com.p063eg.shareduicomponents.virtualAgent.chatbot.uploadmanager;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.p063eg.shareduicomponents.virtualAgent.chatbot.uploadmanager.UploadStatus;
import defpackage.C61728q0;
import defpackage.InterfaceC63492r0;
import du3.C23268a;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Call;
import retrofit2.Response;
import wx2.C81041b;
import wx2.EnumC81040a;
import xv3.C84060e1;

/* compiled from: UploadImpl.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ4\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000bH\u0080@¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R#\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00190'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006,"}, m122960d2 = {"Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadImpl;", "", "<init>", "()V", "Lretrofit2/Call;", "Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadResponse;", "call", "Law3/i;", "Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatus;", "executeUpload", "(Lretrofit2/Call;)Law3/i;", "", "baseURL", "", "initialize", "(Ljava/lang/String;)V", "token", "umid", "Lokhttp3/RequestBody;", "requestBody", "fileName", "uploadAllFiles$virtual_agent_productionRelease", "(Ljava/lang/String;Ljava/lang/String;Lokhttp3/RequestBody;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadAllFiles", "id", "Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatusObserver;", "getUploadObserver$virtual_agent_productionRelease", "(Ljava/lang/String;)Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatusObserver;", "getUploadObserver", "Lq0;", "retrofitClient", "Lq0;", "Lr0;", "service", "Lr0;", "getService", "()Lr0;", "setService", "(Lr0;)V", "", "uploadStatusMap", "Ljava/util/Map;", "getUploadStatusMap", "()Ljava/util/Map;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final class UploadImpl {
    public static final int $stable = 8;
    private C61728q0 retrofitClient;
    public InterfaceC63492r0 service;

    @NotNull
    private final Map<String, UploadStatusObserver> uploadStatusMap = new LinkedHashMap();

    /* compiled from: UploadImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/j;", "Lcom/eg/shareduicomponents/virtualAgent/chatbot/uploadmanager/UploadStatus;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.uploadmanager.UploadImpl$executeUpload$1", m123675f = "UploadImpl.kt", m123676l = {49}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.shareduicomponents.virtualAgent.chatbot.uploadmanager.UploadImpl$executeUpload$1 */
    public static final class C94861 extends SuspendLambda implements Function2<InterfaceC5606j<? super UploadStatus>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Call<UploadResponse> $call;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C94861(Call<UploadResponse> call, Continuation<? super C94861> continuation) {
            super(2, continuation);
            this.$call = call;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C94861 c94861 = new C94861(this.$call, continuation);
            c94861.L$0 = obj;
            return c94861;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super UploadStatus> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((C94861) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            UploadStatus completed;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
                try {
                    Response<UploadResponse> responseExecute = this.$call.execute();
                    Intrinsics.checkNotNullExpressionValue(responseExecute, "execute(...)");
                    C81041b.f334779a.m256331f(EnumC81040a.f334773e, "UploadAttachment", C41077t.m123594n(TuplesKt.m122991a("url", String.valueOf(this.$call.request().url())), TuplesKt.m122991a("responseCode", String.valueOf(responseExecute.code())), TuplesKt.m122991a("responseBody", String.valueOf(responseExecute.body()))));
                    completed = responseExecute.isSuccessful() ? new UploadStatus.Completed(responseExecute.body()) : UploadStatus.Failed.INSTANCE;
                } catch (IOException e14) {
                    C81041b.m256326e(C81041b.f334779a, EnumC81040a.f334775g, "UploadAttachment", e14.getMessage(), null, 8, null);
                    completed = UploadStatus.NoInternet.INSTANCE;
                } catch (Exception e15) {
                    C81041b.m256326e(C81041b.f334779a, EnumC81040a.f334775g, "UploadAttachment", e15.getMessage(), null, 8, null);
                    completed = UploadStatus.Failed.INSTANCE;
                }
                this.label = 1;
                if (interfaceC5606j.emit(completed, this) == objM68194g) {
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
    }

    private final InterfaceC5604i<UploadStatus> executeUpload(Call<UploadResponse> call) {
        return C5608k.m25663N(C5608k.m25659J(new C94861(call, null)), C84060e1.m264495b());
    }

    public static /* synthetic */ Object uploadAllFiles$virtual_agent_productionRelease$default(UploadImpl uploadImpl, String str, String str2, RequestBody requestBody, String str3, Continuation continuation, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            str3 = "";
        }
        return uploadImpl.uploadAllFiles$virtual_agent_productionRelease(str, str2, requestBody, str3, continuation);
    }

    @NotNull
    public final InterfaceC63492r0 getService() {
        InterfaceC63492r0 interfaceC63492r0 = this.service;
        if (interfaceC63492r0 != null) {
            return interfaceC63492r0;
        }
        Intrinsics.m123828w("service");
        return null;
    }

    @NotNull
    public final UploadStatusObserver getUploadObserver$virtual_agent_productionRelease(@NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        if (this.uploadStatusMap.containsKey(id4)) {
            UploadStatusObserver uploadStatusObserver = this.uploadStatusMap.get(id4);
            Intrinsics.m123812g(uploadStatusObserver);
            return uploadStatusObserver;
        }
        UploadStatusObserver uploadStatusObserver2 = new UploadStatusObserver(id4, null, 2, null);
        this.uploadStatusMap.put(id4, uploadStatusObserver2);
        return uploadStatusObserver2;
    }

    @NotNull
    public final Map<String, UploadStatusObserver> getUploadStatusMap() {
        return this.uploadStatusMap;
    }

    public final void initialize(@NotNull String baseURL) {
        Intrinsics.checkNotNullParameter(baseURL, "baseURL");
        C61728q0 c61728q0 = new C61728q0(baseURL);
        this.retrofitClient = c61728q0;
        setService(c61728q0.m192526a());
    }

    public final void setService(@NotNull InterfaceC63492r0 interfaceC63492r0) {
        Intrinsics.checkNotNullParameter(interfaceC63492r0, "<set-?>");
        this.service = interfaceC63492r0;
    }

    public final Object uploadAllFiles$virtual_agent_productionRelease(@NotNull String str, @NotNull String str2, @NotNull RequestBody requestBody, String str3, @NotNull Continuation<? super Unit> continuation) {
        final UploadStatusObserver uploadObserver$virtual_agent_productionRelease = getUploadObserver$virtual_agent_productionRelease(str2);
        MultipartBody.Part partCreateFormData = MultipartBody.Part.INSTANCE.createFormData("upload", str3, requestBody);
        Object objCollect = executeUpload(getService().m197665a("Bearer " + str, partCreateFormData)).collect(new InterfaceC5606j() { // from class: com.eg.shareduicomponents.virtualAgent.chatbot.uploadmanager.UploadImpl$uploadAllFiles$2
            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation2) {
                return emit((UploadStatus) obj, (Continuation<? super Unit>) continuation2);
            }

            public final Object emit(UploadStatus uploadStatus, Continuation<? super Unit> continuation2) {
                Object objEmit = uploadObserver$virtual_agent_productionRelease.getUploadStatusFlow().emit(uploadStatus, continuation2);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }, continuation);
        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
    }
}
