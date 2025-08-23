package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.http.HttpConstants;
import kotlin.Metadata;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.PUT;
import retrofit2.http.Url;

/* compiled from: AffiliatesUploadVideoService.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J3\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0005H'¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lrj1/t2;", "", "", "contentType", "uploadUrl", "Lokhttp3/RequestBody;", "file", "Lretrofit2/Call;", "Ljava/lang/Void;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Lokhttp3/RequestBody;)Lretrofit2/Call;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rj1.t2 */
/* loaded from: classes18.dex */
public interface InterfaceC65583t2 {
    @PUT
    @NotNull
    /* renamed from: a */
    Call<Void> m205147a(@Header(HttpConstants.Headers.CONTENT_TYPE) @NotNull String contentType, @Url @NotNull String uploadUrl, @Body @NotNull RequestBody file);
}
