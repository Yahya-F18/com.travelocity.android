package wg0;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentifyRequest.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lokhttp3/Request;", ReqResponseLog.KEY_REQUEST, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lokhttp3/Request;)Ljava/lang/String;", "dd-sdk-android-okhttp_release"}, m122961k = 2, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: wg0.a */
/* loaded from: classes17.dex */
public final class C79442a {
    @NotNull
    /* renamed from: a */
    public static final String m250557a(@NotNull Request request) {
        long contentLength;
        Intrinsics.checkNotNullParameter(request, "request");
        String strMethod = request.method();
        HttpUrl httpUrlUrl = request.url();
        RequestBody requestBodyBody = request.body();
        if (requestBodyBody == null) {
            return strMethod + "•" + httpUrlUrl;
        }
        try {
            contentLength = requestBodyBody.getContentLength();
        } catch (IOException unused) {
            contentLength = 0;
        }
        MediaType contentType = requestBodyBody.getContentType();
        if (contentType == null && contentLength == 0) {
            return strMethod + "•" + httpUrlUrl;
        }
        return strMethod + "•" + httpUrlUrl + "•" + contentLength + "•" + contentType;
    }
}
