package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* compiled from: AffiliatesUploadVideoService.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lrj1/z1;", "", "", "baseURL", "<init>", "(Ljava/lang/String;)V", "Lrj1/t2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrj1/t2;", "Lretrofit2/Retrofit;", "Lretrofit2/Retrofit;", "retrofit", "Lokhttp3/OkHttpClient;", "b", "Lokhttp3/OkHttpClient;", "okHttpClient", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rj1.z1 */
/* loaded from: classes18.dex */
public final class C65606z1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Retrofit retrofit;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final OkHttpClient okHttpClient;

    public C65606z1(@NotNull String baseURL) {
        Intrinsics.checkNotNullParameter(baseURL, "baseURL");
        OkHttpClient okHttpClientBuild = new OkHttpClient.Builder().build();
        this.okHttpClient = okHttpClientBuild;
        this.retrofit = new Retrofit.Builder().baseUrl(baseURL).client(okHttpClientBuild).addConverterFactory(GsonConverterFactory.create()).build();
    }

    @NotNull
    /* renamed from: a */
    public final InterfaceC65583t2 m205182a() throws SecurityException {
        Object objCreate = this.retrofit.create(InterfaceC65583t2.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (InterfaceC65583t2) objCreate;
    }
}
