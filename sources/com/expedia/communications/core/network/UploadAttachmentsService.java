package com.expedia.communications.core.network;

import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.google.gson.C19427e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import ps1.AttachmentUploadRequest;
import ps1.AttachmentUploadResponse;
import ps1.EnumC60919c;
import retrofit2.HttpException;
import retrofit2.Response;
import tz2.InterfaceC74589u;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.InterfaceC84103o0;
import yr1.InterfaceC85990c;

/* compiled from: UploadAttachmentsService.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00192\u00020\u00012\u00020\u0002:\u0001\u0019B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u0010\u0010\u000fJ\u0018\u0010\u0011\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0018\u0010\u000f¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/communications/core/network/UploadAttachmentsService;", "Lyr1/c;", "Lcom/expedia/communications/core/network/AttachmentsService;", "Ltz2/u;", "telemetryProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "Lokhttp3/OkHttpClient;", "okHttpClient", "<init>", "(Ltz2/u;Lcom/expedia/bookings/server/EndpointProviderInterface;Lokhttp3/OkHttpClient;)V", "Lps1/d;", "attachment", "Lps1/e;", "uploadAttachmentInternal", "(Lps1/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadAttachmentWithoutValidation", "awaitFileStatusReady", "(Lps1/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "errorCode", "", "httpError", "(ILps1/e;)Ljava/lang/Void;", "uploadAttachment", "Companion", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class UploadAttachmentsService extends AttachmentsService implements InterfaceC85990c {
    public static final int $stable = 0;
    private static final int MAX_RETRY_COUNT = 10;
    private static final int NOT_ALLOWED_ERROR_CODE = 405;
    private static final long RETRY_DELAY = 500;
    private static final int TIMEOUT_ERROR_CODE = 408;

    /* compiled from: UploadAttachmentsService.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC60919c.values().length];
            try {
                iArr[EnumC60919c.f242484e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC60919c.f242483d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC60919c.f242485f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: UploadAttachmentsService.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.communications.core.network.UploadAttachmentsService", m123675f = "UploadAttachmentsService.kt", m123676l = {52, 53}, m123677m = "awaitFileStatusReady")
    /* renamed from: com.expedia.communications.core.network.UploadAttachmentsService$awaitFileStatusReady$1 */
    public static final class C141181 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C141181(Continuation<? super C141181> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UploadAttachmentsService.this.awaitFileStatusReady(null, this);
        }
    }

    /* compiled from: UploadAttachmentsService.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.communications.core.network.UploadAttachmentsService", m123675f = "UploadAttachmentsService.kt", m123676l = {27}, m123677m = "uploadAttachment")
    /* renamed from: com.expedia.communications.core.network.UploadAttachmentsService$uploadAttachment$1 */
    public static final class C141191 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C141191(Continuation<? super C141191> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UploadAttachmentsService.this.uploadAttachment(null, this);
        }
    }

    /* compiled from: UploadAttachmentsService.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lps1/e;", "<anonymous>", "(Lxv3/o0;)Lps1/e;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.communications.core.network.UploadAttachmentsService$uploadAttachmentInternal$2", m123675f = "UploadAttachmentsService.kt", m123676l = {Presenter.FLAG_SKIP_ANIMATION_TIME, PendingPointsDialogFragment.HOTEL_DAYS}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.communications.core.network.UploadAttachmentsService$uploadAttachmentInternal$2 */
    public static final class C141202 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super AttachmentUploadResponse>, Object> {
        final /* synthetic */ AttachmentUploadRequest $attachment;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C141202(AttachmentUploadRequest attachmentUploadRequest, Continuation<? super C141202> continuation) {
            super(2, continuation);
            this.$attachment = attachmentUploadRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UploadAttachmentsService.this.new C141202(this.$attachment, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
        
            if (r5 == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r5)
                goto L3b
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.m122984b(r5)
                goto L2e
            L1e:
                kotlin.ResultKt.m122984b(r5)
                com.expedia.communications.core.network.UploadAttachmentsService r5 = com.expedia.communications.core.network.UploadAttachmentsService.this
                ps1.d r1 = r4.$attachment
                r4.label = r3
                java.lang.Object r5 = com.expedia.communications.core.network.UploadAttachmentsService.access$uploadAttachmentWithoutValidation(r5, r1, r4)
                if (r5 != r0) goto L2e
                goto L3a
            L2e:
                ps1.e r5 = (ps1.AttachmentUploadResponse) r5
                com.expedia.communications.core.network.UploadAttachmentsService r1 = com.expedia.communications.core.network.UploadAttachmentsService.this
                r4.label = r2
                java.lang.Object r5 = com.expedia.communications.core.network.UploadAttachmentsService.access$awaitFileStatusReady(r1, r5, r4)
                if (r5 != r0) goto L3b
            L3a:
                return r0
            L3b:
                ps1.d r4 = r4.$attachment
                r0 = r5
                ps1.e r0 = (ps1.AttachmentUploadResponse) r0
                java.lang.String r4 = r4.getFileType()
                r0.m190311i(r4)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.communications.core.network.UploadAttachmentsService.C141202.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super AttachmentUploadResponse> continuation) {
            return ((C141202) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadAttachmentsService(@NotNull InterfaceC74589u telemetryProvider, @NotNull EndpointProviderInterface endpointProvider, @NotNull OkHttpClient okHttpClient) {
        super(telemetryProvider, endpointProvider, okHttpClient, null);
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00ba -> B:26:0x00be). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object awaitFileStatusReady(ps1.AttachmentUploadResponse r18, kotlin.coroutines.Continuation<? super ps1.AttachmentUploadResponse> r19) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.communications.core.network.UploadAttachmentsService.awaitFileStatusReady(ps1.e, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final Void httpError(int errorCode, AttachmentUploadResponse attachment) {
        ResponseBody.Companion companion = ResponseBody.INSTANCE;
        String strM53917x = new C19427e().m53917x(attachment);
        Intrinsics.checkNotNullExpressionValue(strM53917x, "toJson(...)");
        throw new HttpException(Response.error(errorCode, ResponseBody.Companion.create$default(companion, strM53917x, (MediaType) null, 1, (Object) null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object uploadAttachmentInternal(AttachmentUploadRequest attachmentUploadRequest, Continuation<? super AttachmentUploadResponse> continuation) {
        return C84078i.m264606g(C84060e1.m264495b(), new C141202(attachmentUploadRequest, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object uploadAttachmentWithoutValidation(AttachmentUploadRequest attachmentUploadRequest, Continuation<? super AttachmentUploadResponse> continuation) {
        return getAttachmentApi().uploadAttachment(attachmentUploadRequest.getAttachmentId(), attachmentUploadRequest.getFileName(), attachmentUploadRequest.getFileType(), attachmentUploadRequest.getFileSize(), attachmentUploadRequest.getRequestBody(), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // yr1.InterfaceC85990c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object uploadAttachment(@org.jetbrains.annotations.NotNull ps1.AttachmentUploadRequest r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super ps1.AttachmentUploadResponse> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.expedia.communications.core.network.UploadAttachmentsService.C141191
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.communications.core.network.UploadAttachmentsService$uploadAttachment$1 r0 = (com.expedia.communications.core.network.UploadAttachmentsService.C141191) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.communications.core.network.UploadAttachmentsService$uploadAttachment$1 r0 = new com.expedia.communications.core.network.UploadAttachmentsService$uploadAttachment$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r4 = r0.L$0
            com.expedia.communications.core.network.UploadAttachmentsService r4 = (com.expedia.communications.core.network.UploadAttachmentsService) r4
            kotlin.ResultKt.m122984b(r6)     // Catch: retrofit2.HttpException -> L2d
            goto L45
        L2d:
            r5 = move-exception
            goto L48
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.m122984b(r6)
            r0.L$0 = r4     // Catch: retrofit2.HttpException -> L2d
            r0.label = r3     // Catch: retrofit2.HttpException -> L2d
            java.lang.Object r6 = r4.uploadAttachmentInternal(r5, r0)     // Catch: retrofit2.HttpException -> L2d
            if (r6 != r1) goto L45
            return r1
        L45:
            ps1.e r6 = (ps1.AttachmentUploadResponse) r6     // Catch: retrofit2.HttpException -> L2d
            return r6
        L48:
            java.lang.Class r6 = r4.getClass()
            java.lang.String r6 = r6.getSimpleName()
            java.lang.String r0 = "getSimpleName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            r4.logError(r6, r5)
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.communications.core.network.UploadAttachmentsService.uploadAttachment(ps1.d, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
