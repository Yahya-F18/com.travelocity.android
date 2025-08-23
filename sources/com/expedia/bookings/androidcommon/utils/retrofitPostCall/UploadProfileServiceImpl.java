package com.expedia.bookings.androidcommon.utils.retrofitPostCall;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.offline.events.ConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41407m;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* compiled from: UploadProfileServiceImpl.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J6\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J6\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u0015\u0010\u0011J(\u0010\u0016\u001a\u00020\n2\f\u0010\u0017\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/retrofitPostCall/UploadProfileServiceImpl;", "Lcom/expedia/bookings/androidcommon/utils/retrofitPostCall/UploadProfileService;", "uploadProfileServiceApi", "Lcom/expedia/bookings/androidcommon/utils/retrofitPostCall/UploadProfileServiceApi;", "systemEventLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/retrofitPostCall/UploadProfileServiceApi;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "uploadImage", "Lkotlin/Result;", "", "category", "", "filePath", "cookie", C20314k.a.f69542n, "uploadImage-yxL6bBk", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadImageToS3", "md5Hash", "uploadUrl", "uploadImageToS3-yxL6bBk", "logToSplunk", ReqResponseLog.KEY_RESPONSE, "Lretrofit2/Response;", "genericDataEvent", "Lcom/expedia/bookings/androidcommon/utils/retrofitPostCall/GenericDataEvent;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UploadProfileServiceImpl implements UploadProfileService {
    public static final int $stable = 8;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    @NotNull
    private final UploadProfileServiceApi uploadProfileServiceApi;

    public UploadProfileServiceImpl(@NotNull UploadProfileServiceApi uploadProfileServiceApi, @NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(uploadProfileServiceApi, "uploadProfileServiceApi");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        this.uploadProfileServiceApi = uploadProfileServiceApi;
        this.systemEventLogger = systemEventLogger;
    }

    @Override // com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileService
    public void logToSplunk(Response<?> response, @NotNull GenericDataEvent genericDataEvent, String cookie) {
        ResponseBody responseBodyErrorBody;
        Intrinsics.checkNotNullParameter(genericDataEvent, "genericDataEvent");
        String str = (response != null && response.isSuccessful() && response.code() == 200) ? ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS : "FAILURE";
        SystemEventLogger systemEventLogger = this.systemEventLogger;
        Pair pairM122991a = TuplesKt.m122991a("Identifier", "UniversalProfileAvatarUpload");
        Pair pairM122991a2 = TuplesKt.m122991a(ConstantsKt.STATUS, str);
        String strString = (response == null || (responseBodyErrorBody = response.errorBody()) == null) ? null : responseBodyErrorBody.string();
        if (strString == null) {
            strString = "";
        }
        Pair pairM122991a3 = TuplesKt.m122991a("ErrorBody", strString);
        Pair pairM122991a4 = TuplesKt.m122991a(UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, String.valueOf(response != null ? Integer.valueOf(response.code()) : null));
        String strMessage = response != null ? response.message() : null;
        SystemEventLogger.DefaultImpls.log$default(systemEventLogger, genericDataEvent, C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, pairM122991a4, TuplesKt.m122991a(GrowthMobileProviderImpl.MESSAGE, strMessage != null ? strMessage : ""), TuplesKt.m122991a("sessionToken", (cookie == null || cookie.length() == 0) ? "emptyToken" : C41407m.m130429H1(cookie, 30))), null, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileService
    /* renamed from: uploadImage-yxL6bBk */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo279874uploadImageyxL6bBk(@org.jetbrains.annotations.NotNull java.lang.String r8, @org.jetbrains.annotations.NotNull java.lang.String r9, @org.jetbrains.annotations.NotNull java.lang.String r10, @org.jetbrains.annotations.NotNull java.lang.String r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r12) {
        /*
            r7 = this;
            boolean r0 = r12 instanceof com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileServiceImpl$uploadImage$1
            if (r0 == 0) goto L14
            r0 = r12
            com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileServiceImpl$uploadImage$1 r0 = (com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileServiceImpl$uploadImage$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileServiceImpl$uploadImage$1 r0 = new com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileServiceImpl$uploadImage$1
            r0.<init>(r7, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.result
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L3c
            if (r1 != r2) goto L34
            java.lang.Object r7 = r6.L$1
            com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileServiceImpl r7 = (com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileServiceImpl) r7
            java.lang.Object r8 = r6.L$0
            r10 = r8
            java.lang.String r10 = (java.lang.String) r10
            kotlin.ResultKt.m122984b(r12)     // Catch: java.lang.Throwable -> La5
            goto L7e
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3c:
            kotlin.ResultKt.m122984b(r12)
            kotlin.Result$Companion r12 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> La5
            java.io.File r12 = new java.io.File     // Catch: java.lang.Throwable -> La5
            r12.<init>(r9)     // Catch: java.lang.Throwable -> La5
            okhttp3.RequestBody$Companion r9 = okhttp3.RequestBody.INSTANCE     // Catch: java.lang.Throwable -> La5
            okhttp3.MediaType$Companion r1 = okhttp3.MediaType.INSTANCE     // Catch: java.lang.Throwable -> La5
            java.lang.String r3 = "image/*"
            okhttp3.MediaType r3 = r1.parse(r3)     // Catch: java.lang.Throwable -> La5
            okhttp3.RequestBody r3 = r9.create(r12, r3)     // Catch: java.lang.Throwable -> La5
            okhttp3.MultipartBody$Part$Companion r4 = okhttp3.MultipartBody.Part.INSTANCE     // Catch: java.lang.Throwable -> La5
            java.lang.String r5 = "file"
            java.lang.String r12 = r12.getName()     // Catch: java.lang.Throwable -> La5
            okhttp3.MultipartBody$Part r3 = r4.createFormData(r5, r12, r3)     // Catch: java.lang.Throwable -> La5
            java.lang.String r12 = "text/plain"
            okhttp3.MediaType r12 = r1.parse(r12)     // Catch: java.lang.Throwable -> La5
            okhttp3.RequestBody r8 = r9.create(r8, r12)     // Catch: java.lang.Throwable -> La5
            com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileServiceApi r1 = r7.uploadProfileServiceApi     // Catch: java.lang.Throwable -> La5
            r6.L$0 = r10     // Catch: java.lang.Throwable -> La5
            r6.L$1 = r7     // Catch: java.lang.Throwable -> La5
            r6.label = r2     // Catch: java.lang.Throwable -> La5
            r2 = r8
            r4 = r10
            r5 = r11
            java.lang.Object r12 = r1.uploadImage(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> La5
            if (r12 != r0) goto L7d
            return r0
        L7d:
            r10 = r4
        L7e:
            retrofit2.Response r12 = (retrofit2.Response) r12     // Catch: java.lang.Throwable -> La5
            com.expedia.bookings.androidcommon.utils.retrofitPostCall.GenericDataEvent r8 = new com.expedia.bookings.androidcommon.utils.retrofitPostCall.GenericDataEvent     // Catch: java.lang.Throwable -> La5
            r8.<init>()     // Catch: java.lang.Throwable -> La5
            r7.logToSplunk(r12, r8, r10)     // Catch: java.lang.Throwable -> La5
            boolean r7 = r12.isSuccessful()     // Catch: java.lang.Throwable -> La5
            if (r7 == 0) goto L9f
            int r7 = r12.code()     // Catch: java.lang.Throwable -> La5
            r8 = 200(0xc8, float:2.8E-43)
            if (r7 != r8) goto L9f
            kotlin.Result$Companion r7 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> La5
            kotlin.Unit r7 = kotlin.Unit.f159932a     // Catch: java.lang.Throwable -> La5
            java.lang.Object r7 = kotlin.Result.m122974b(r7)     // Catch: java.lang.Throwable -> La5
            return r7
        L9f:
            retrofit2.HttpException r7 = new retrofit2.HttpException     // Catch: java.lang.Throwable -> La5
            r7.<init>(r12)     // Catch: java.lang.Throwable -> La5
            throw r7     // Catch: java.lang.Throwable -> La5
        La5:
            r0 = move-exception
            r7 = r0
            kotlin.Result$Companion r8 = kotlin.Result.INSTANCE
            java.lang.Object r7 = kotlin.ResultKt.m122983a(r7)
            java.lang.Object r7 = kotlin.Result.m122974b(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileServiceImpl.mo279874uploadImageyxL6bBk(java.lang.String, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileService
    /* renamed from: uploadImageToS3-yxL6bBk */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo279875uploadImageToS3yxL6bBk(@org.jetbrains.annotations.NotNull java.lang.String r7, @org.jetbrains.annotations.NotNull java.lang.String r8, @org.jetbrains.annotations.NotNull java.lang.String r9, @org.jetbrains.annotations.NotNull java.lang.String r10, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r11) {
        /*
            r6 = this;
            boolean r8 = r11 instanceof com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileServiceImpl$uploadImageToS3$1
            if (r8 == 0) goto L14
            r8 = r11
            com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileServiceImpl$uploadImageToS3$1 r8 = (com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileServiceImpl$uploadImageToS3$1) r8
            int r0 = r8.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L14
            int r0 = r0 - r1
            r8.label = r0
        L12:
            r5 = r8
            goto L1a
        L14:
            com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileServiceImpl$uploadImageToS3$1 r8 = new com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileServiceImpl$uploadImageToS3$1
            r8.<init>(r6, r11)
            goto L12
        L1a:
            java.lang.Object r8 = r5.result
            java.lang.Object r11 = du3.C23268a.m68194g()
            int r0 = r5.label
            r1 = 1
            if (r0 == 0) goto L38
            if (r0 != r1) goto L30
            java.lang.Object r6 = r5.L$0
            com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileServiceImpl r6 = (com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileServiceImpl) r6
            kotlin.ResultKt.m122984b(r8)     // Catch: java.lang.Throwable -> L94
        L2e:
            r0 = r6
            goto L69
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            kotlin.ResultKt.m122984b(r8)
            kotlin.Result$Companion r8 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L94
            java.io.File r8 = new java.io.File     // Catch: java.lang.Throwable -> L94
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L94
            java.lang.String r7 = r8.getName()     // Catch: java.lang.Throwable -> L94
            java.lang.String r7 = java.net.URLConnection.guessContentTypeFromName(r7)     // Catch: java.lang.Throwable -> L94
            okhttp3.RequestBody$Companion r0 = okhttp3.RequestBody.INSTANCE     // Catch: java.lang.Throwable -> L94
            okhttp3.MediaType$Companion r2 = okhttp3.MediaType.INSTANCE     // Catch: java.lang.Throwable -> L94
            kotlin.jvm.internal.Intrinsics.m123812g(r7)     // Catch: java.lang.Throwable -> L94
            okhttp3.MediaType r2 = r2.parse(r7)     // Catch: java.lang.Throwable -> L94
            okhttp3.RequestBody r4 = r0.create(r8, r2)     // Catch: java.lang.Throwable -> L94
            com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileServiceApi r0 = r6.uploadProfileServiceApi     // Catch: java.lang.Throwable -> L94
            r5.L$0 = r6     // Catch: java.lang.Throwable -> L94
            r5.label = r1     // Catch: java.lang.Throwable -> L94
            r1 = r7
            r2 = r9
            r3 = r10
            java.lang.Object r8 = r0.uploadFile(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L94
            if (r8 != r11) goto L2e
            return r11
        L69:
            r1 = r8
            retrofit2.Response r1 = (retrofit2.Response) r1     // Catch: java.lang.Throwable -> L94
            com.expedia.bookings.androidcommon.utils.retrofitPostCall.GenericDataEvent r2 = new com.expedia.bookings.androidcommon.utils.retrofitPostCall.GenericDataEvent     // Catch: java.lang.Throwable -> L94
            r2.<init>()     // Catch: java.lang.Throwable -> L94
            r4 = 4
            r5 = 0
            r3 = 0
            com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileService.DefaultImpls.logToSplunk$default(r0, r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L94
            boolean r6 = r1.isSuccessful()     // Catch: java.lang.Throwable -> L94
            if (r6 == 0) goto L8e
            int r6 = r1.code()     // Catch: java.lang.Throwable -> L94
            r7 = 200(0xc8, float:2.8E-43)
            if (r6 != r7) goto L8e
            kotlin.Result$Companion r6 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L94
            kotlin.Unit r6 = kotlin.Unit.f159932a     // Catch: java.lang.Throwable -> L94
            java.lang.Object r6 = kotlin.Result.m122974b(r6)     // Catch: java.lang.Throwable -> L94
            return r6
        L8e:
            retrofit2.HttpException r6 = new retrofit2.HttpException     // Catch: java.lang.Throwable -> L94
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L94
            throw r6     // Catch: java.lang.Throwable -> L94
        L94:
            r0 = move-exception
            r6 = r0
            kotlin.Result$Companion r7 = kotlin.Result.INSTANCE
            java.lang.Object r6 = kotlin.ResultKt.m122983a(r6)
            java.lang.Object r6 = kotlin.Result.m122974b(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.androidcommon.utils.retrofitPostCall.UploadProfileServiceImpl.mo279875uploadImageToS3yxL6bBk(java.lang.String, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
