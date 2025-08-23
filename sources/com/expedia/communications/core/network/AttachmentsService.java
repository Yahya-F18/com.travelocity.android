package com.expedia.communications.core.network;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.cars.utils.ReqResponseLog;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import retrofit2.HttpException;
import retrofit2.Response;
import tz2.InterfaceC74589u;
import zz2.C89027h;

/* compiled from: AttachmentsService.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B!\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0004¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00178DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\u0082\u0001\u0002\u001d\u001e¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/communications/core/network/AttachmentsService;", "", "Ltz2/u;", "telemetryProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "Lokhttp3/OkHttpClient;", "okHttpClient", "<init>", "(Ltz2/u;Lcom/expedia/bookings/server/EndpointProviderInterface;Lokhttp3/OkHttpClient;)V", "Ljava/util/UUID;", "attachmentUuid", "", "getAttachmentDownloadUrl", "(Ljava/util/UUID;)Ljava/lang/String;", "componentName", "Lretrofit2/HttpException;", "exception", "", "logError", "(Ljava/lang/String;Lretrofit2/HttpException;)Ljava/lang/Void;", "Ltz2/u;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "Lcom/expedia/communications/core/network/AttachmentApi;", "attachmentApi$delegate", "Lkotlin/Lazy;", "getAttachmentApi", "()Lcom/expedia/communications/core/network/AttachmentApi;", "attachmentApi", "Lcom/expedia/communications/core/network/DownloadAttachmentsService;", "Lcom/expedia/communications/core/network/UploadAttachmentsService;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class AttachmentsService {
    public static final int $stable = 8;

    /* renamed from: attachmentApi$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy attachmentApi;

    @NotNull
    private final EndpointProviderInterface endpointProvider;

    @NotNull
    private final InterfaceC74589u telemetryProvider;

    public /* synthetic */ AttachmentsService(InterfaceC74589u interfaceC74589u, EndpointProviderInterface endpointProviderInterface, OkHttpClient okHttpClient, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC74589u, endpointProviderInterface, okHttpClient);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AttachmentApi attachmentApi_delegate$lambda$0(AttachmentsService attachmentsService, OkHttpClient okHttpClient) {
        return AttachmentApi.INSTANCE.create$communications_release(attachmentsService.endpointProvider, okHttpClient);
    }

    @NotNull
    public final AttachmentApi getAttachmentApi() {
        return (AttachmentApi) this.attachmentApi.getValue();
    }

    @NotNull
    public final String getAttachmentDownloadUrl(@NotNull UUID attachmentUuid) {
        Intrinsics.checkNotNullParameter(attachmentUuid, "attachmentUuid");
        return this.endpointProvider.getE3EndpointUrl() + "/v2/partnerAttachments/download/file/" + attachmentUuid;
    }

    @NotNull
    public final Void logError(@NotNull String componentName, @NotNull HttpException exception) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(exception, "exception");
        try {
            InterfaceC74589u interfaceC74589u = this.telemetryProvider;
            String strMessage = exception.message();
            Intrinsics.checkNotNullExpressionValue(strMessage, "message(...)");
            Pair pairM122991a = TuplesKt.m122991a(UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, String.valueOf(exception.code()));
            Pair pairM122991a2 = TuplesKt.m122991a(GrowthMobileProviderImpl.MESSAGE, exception.message());
            Response<?> response = exception.response();
            String string = response != null ? response.toString() : null;
            if (string == null) {
                string = "";
            }
            C89027h.m279697d(interfaceC74589u, componentName, strMessage, C41077t.m123594n(pairM122991a, pairM122991a2, TuplesKt.m122991a(ReqResponseLog.KEY_RESPONSE, string)));
            throw exception;
        } catch (Exception unused) {
            throw exception;
        }
    }

    private AttachmentsService(InterfaceC74589u interfaceC74589u, EndpointProviderInterface endpointProviderInterface, final OkHttpClient okHttpClient) {
        this.telemetryProvider = interfaceC74589u;
        this.endpointProvider = endpointProviderInterface;
        this.attachmentApi = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.communications.core.network.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AttachmentsService.attachmentApi_delegate$lambda$0(this.f51431d, okHttpClient);
            }
        });
    }
}
