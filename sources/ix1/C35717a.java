package ix1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.dealdiscovery.searchForm.data.typeahead.DealsTypeaheadDataSource;
import gx1.C31005c;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import tz2.InterfaceC74571c;

/* compiled from: DealsTypeaheadRepositoryModule.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lix1/a;", "", "<init>", "()V", "Ltz2/c;", "clientInfoProvider", "Lgx1/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ltz2/c;)Lgx1/c;", "Lokhttp3/OkHttpClient;", "b", "()Lokhttp3/OkHttpClient;", "Lretrofit2/Retrofit;", "retrofit", "Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/DealsTypeaheadDataSource;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lretrofit2/Retrofit;)Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/DealsTypeaheadDataSource;", "d", "(Ltz2/c;)Lretrofit2/Retrofit;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ix1.a */
/* loaded from: classes18.dex */
public final class C35717a {

    /* renamed from: a */
    @NotNull
    public static final C35717a f136741a = new C35717a();

    /* renamed from: a */
    public final DealsTypeaheadDataSource m106859a(Retrofit retrofit) throws SecurityException {
        Object objCreate = retrofit.create(DealsTypeaheadDataSource.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (DealsTypeaheadDataSource) objCreate;
    }

    /* renamed from: b */
    public final OkHttpClient m106860b() {
        OkHttpClient.Builder builderNewBuilder = new OkHttpClient().newBuilder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return builderNewBuilder.connectTimeout(10L, timeUnit).writeTimeout(10L, timeUnit).readTimeout(15L, timeUnit).build();
    }

    @NotNull
    /* renamed from: c */
    public final C31005c m106861c(@NotNull InterfaceC74571c clientInfoProvider) {
        Intrinsics.checkNotNullParameter(clientInfoProvider, "clientInfoProvider");
        return new C31005c(clientInfoProvider, m106859a(m106862d(clientInfoProvider)));
    }

    /* renamed from: d */
    public final Retrofit m106862d(InterfaceC74571c clientInfoProvider) {
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl(clientInfoProvider.getPointOfSaleUrl()).client(m106860b()).addConverterFactory(GsonConverterFactory.create()).build();
        Intrinsics.checkNotNullExpressionValue(retrofitBuild, "build(...)");
        return retrofitBuild;
    }
}
