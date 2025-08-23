package com.expedia.bookings.androidcommon.utils.retrofitPostCall;

import com.expedia.cars.utils.ReqResponseLog;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* compiled from: UploadProfileService.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J6\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H¦@¢\u0006\u0004\b\n\u0010\u000bJ6\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H¦@¢\u0006\u0004\b\u000f\u0010\u000bJ*\u0010\u0010\u001a\u00020\u00042\f\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006H&¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/retrofitPostCall/UploadProfileService;", "", "uploadImage", "Lkotlin/Result;", "", "category", "", "filePath", "cookie", C20314k.a.f69542n, "uploadImage-yxL6bBk", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadImageToS3", "md5Hash", "uploadUrl", "uploadImageToS3-yxL6bBk", "logToSplunk", ReqResponseLog.KEY_RESPONSE, "Lretrofit2/Response;", "genericDataEvent", "Lcom/expedia/bookings/androidcommon/utils/retrofitPostCall/GenericDataEvent;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface UploadProfileService {

    /* compiled from: UploadProfileService.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void logToSplunk$default(UploadProfileService uploadProfileService, Response response, GenericDataEvent genericDataEvent, String str, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logToSplunk");
            }
            if ((i14 & 4) != 0) {
                str = null;
            }
            uploadProfileService.logToSplunk(response, genericDataEvent, str);
        }
    }

    void logToSplunk(Response<?> response, @NotNull GenericDataEvent genericDataEvent, String cookie);

    /* renamed from: uploadImage-yxL6bBk, reason: not valid java name */
    Object mo279874uploadImageyxL6bBk(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull Continuation<? super Result<Unit>> continuation);

    /* renamed from: uploadImageToS3-yxL6bBk, reason: not valid java name */
    Object mo279875uploadImageToS3yxL6bBk(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull Continuation<? super Result<Unit>> continuation);
}
