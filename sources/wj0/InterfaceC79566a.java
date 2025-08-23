package wj0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.android.core.template.models.TemplateResponse;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.HeaderMap;
import retrofit2.http.Headers;
import retrofit2.http.Query;

/* compiled from: TemplateApi.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JR\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0016\b\u0003\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006H§@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lwj0/a;", "", "", "templateId", "egPlatformUrl", "cacheControl", "", "additionalHeaders", "Lretrofit2/Response;", "Lcom/eg/android/core/template/models/TemplateResponse;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "template_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wj0.a */
/* loaded from: classes17.dex */
public interface InterfaceC79566a {
    @Headers({"Content-Type: application/json"})
    @GET("experience-template/template")
    /* renamed from: a */
    Object m250742a(@Query("templateId") String str, @Query("egPlatformURL") String str2, @Header("Cache-Control") String str3, @HeaderMap Map<String, String> map, @NotNull Continuation<? super Response<TemplateResponse>> continuation);
}
