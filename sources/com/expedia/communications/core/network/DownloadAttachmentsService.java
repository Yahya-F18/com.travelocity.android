package com.expedia.communications.core.network;

import android.content.Context;
import com.expedia.bookings.server.EndpointProviderInterface;
import du3.C23268a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.ResponseBody;
import okio.Buffer;
import org.jetbrains.annotations.NotNull;
import retrofit2.HttpException;
import tz2.InterfaceC74589u;
import xv3.InterfaceC84103o0;
import yr1.InterfaceC85988a;

/* compiled from: DownloadAttachmentsService.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B+\b\u0007\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0017R \u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00120\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/communications/core/network/DownloadAttachmentsService;", "Lyr1/a;", "Lcom/expedia/communications/core/network/AttachmentsService;", "Landroid/content/Context;", "context", "Ltz2/u;", "telemetryProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "Lokhttp3/OkHttpClient;", "okHttpClient", "<init>", "(Landroid/content/Context;Ltz2/u;Lcom/expedia/bookings/server/EndpointProviderInterface;Lokhttp3/OkHttpClient;)V", "", "attachmentId", "attachmentName", "Lokhttp3/ResponseBody;", "data", "Ljava/io/File;", "writeToFile", "(Ljava/lang/String;Ljava/lang/String;Lokhttp3/ResponseBody;)Ljava/io/File;", "downloadAttachment", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "", "downloadedAttachments", "Ljava/util/Map;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DownloadAttachmentsService extends AttachmentsService implements InterfaceC85988a {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final Map<String, File> downloadedAttachments;

    /* compiled from: DownloadAttachmentsService.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.communications.core.network.DownloadAttachmentsService", m123675f = "DownloadAttachmentsService.kt", m123676l = {30}, m123677m = "downloadAttachment")
    /* renamed from: com.expedia.communications.core.network.DownloadAttachmentsService$downloadAttachment$1 */
    public static final class C141161 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C141161(Continuation<? super C141161> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DownloadAttachmentsService.this.downloadAttachment(null, null, this);
        }
    }

    /* compiled from: DownloadAttachmentsService.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lokhttp3/ResponseBody;", "<anonymous>", "(Lxv3/o0;)Lokhttp3/ResponseBody;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.communications.core.network.DownloadAttachmentsService$downloadAttachment$2", m123675f = "DownloadAttachmentsService.kt", m123676l = {31}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.communications.core.network.DownloadAttachmentsService$downloadAttachment$2 */
    public static final class C141172 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super ResponseBody>, Object> {
        final /* synthetic */ String $attachmentId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C141172(String str, Continuation<? super C141172> continuation) {
            super(2, continuation);
            this.$attachmentId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DownloadAttachmentsService.this.new C141172(this.$attachmentId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 != 0) {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return obj;
            }
            ResultKt.m122984b(obj);
            AttachmentApi attachmentApi = DownloadAttachmentsService.this.getAttachmentApi();
            String str = this.$attachmentId;
            this.label = 1;
            Object objDownloadFile = attachmentApi.downloadFile(str, this);
            return objDownloadFile == objM68194g ? objM68194g : objDownloadFile;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super ResponseBody> continuation) {
            return ((C141172) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadAttachmentsService(@NotNull Context context, @NotNull InterfaceC74589u telemetryProvider, @NotNull EndpointProviderInterface endpointProvider, @NotNull OkHttpClient okHttpClient) {
        super(telemetryProvider, endpointProvider, okHttpClient, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        this.context = context;
        this.downloadedAttachments = new LinkedHashMap();
    }

    private final File writeToFile(String attachmentId, String attachmentName, ResponseBody data) throws IOException {
        try {
            File fileCreateTempFile = File.createTempFile(attachmentId, attachmentName, this.context.getExternalCacheDir());
            Buffer buffer = data.getSource().getBuffer();
            Intrinsics.m123812g(fileCreateTempFile);
            Buffer.writeTo$default(buffer, new FileOutputStream(fileCreateTempFile), 0L, 2, null);
            this.downloadedAttachments.put(attachmentId, fileCreateTempFile);
            return fileCreateTempFile;
        } catch (HttpException e14) {
            String simpleName = DownloadAttachmentsService.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            logError(simpleName, e14);
            throw new KotlinNothingValueException();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // yr1.InterfaceC85988a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object downloadAttachment(@org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.NotNull java.lang.String r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.io.File> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.expedia.communications.core.network.DownloadAttachmentsService.C141161
            if (r0 == 0) goto L13
            r0 = r8
            com.expedia.communications.core.network.DownloadAttachmentsService$downloadAttachment$1 r0 = (com.expedia.communications.core.network.DownloadAttachmentsService.C141161) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.communications.core.network.DownloadAttachmentsService$downloadAttachment$1 r0 = new com.expedia.communications.core.network.DownloadAttachmentsService$downloadAttachment$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r5 = r0.L$2
            r7 = r5
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r5 = r0.L$1
            r6 = r5
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r5 = r0.L$0
            com.expedia.communications.core.network.DownloadAttachmentsService r5 = (com.expedia.communications.core.network.DownloadAttachmentsService) r5
            kotlin.ResultKt.m122984b(r8)
            goto L65
        L37:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3f:
            kotlin.ResultKt.m122984b(r8)
            java.util.Map<java.lang.String, java.io.File> r8 = r5.downloadedAttachments
            java.lang.Object r8 = r8.get(r6)
            java.io.File r8 = (java.io.File) r8
            if (r8 != 0) goto L6c
            xv3.k0 r8 = xv3.C84060e1.m264495b()
            com.expedia.communications.core.network.DownloadAttachmentsService$downloadAttachment$2 r2 = new com.expedia.communications.core.network.DownloadAttachmentsService$downloadAttachment$2
            r4 = 0
            r2.<init>(r6, r4)
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r7
            r0.label = r3
            java.lang.Object r8 = xv3.C84078i.m264606g(r8, r2, r0)
            if (r8 != r1) goto L65
            return r1
        L65:
            okhttp3.ResponseBody r8 = (okhttp3.ResponseBody) r8
            java.io.File r5 = r5.writeToFile(r6, r7, r8)
            return r5
        L6c:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.communications.core.network.DownloadAttachmentsService.downloadAttachment(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
