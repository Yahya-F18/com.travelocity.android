package com.expedia.bookings.engagement.google.dagger;

import android.content.Context;
import android.content.IntentFilter;
import com.expedia.bookings.engagement.google.images.GoogleEngageImageDownloader;
import com.expedia.bookings.server.EndpointProviderInterface;
import el3.C25046a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* compiled from: GoogleEngageModule.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/engagement/google/dagger/GoogleEngageModule;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lel3/a;", "providesGoogleTravelEngageClient", "(Landroid/content/Context;)Lel3/a;", "Landroid/content/IntentFilter;", "provideGoogleEngageIntentFilter", "()Landroid/content/IntentFilter;", "Lokhttp3/OkHttpClient;", "client", "Lretrofit2/Retrofit$Builder;", "retrofitBuilder", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "Lcom/expedia/bookings/engagement/google/images/GoogleEngageImageDownloader;", "provideImageDownloader", "(Lokhttp3/OkHttpClient;Lretrofit2/Retrofit$Builder;Lcom/expedia/bookings/server/EndpointProviderInterface;)Lcom/expedia/bookings/engagement/google/images/GoogleEngageImageDownloader;", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class GoogleEngageModule {
    public static final int $stable = 0;

    @NotNull
    public static final GoogleEngageModule INSTANCE = new GoogleEngageModule();

    private GoogleEngageModule() {
    }

    @NotNull
    public final IntentFilter provideGoogleEngageIntentFilter() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.google.android.engage.action.PUBLISH_FEATURED");
        intentFilter.addAction("com.google.android.engage.action.PUBLISH_RECOMMENDATION");
        return intentFilter;
    }

    @NotNull
    public final GoogleEngageImageDownloader provideImageDownloader(@NotNull OkHttpClient client, @NotNull Retrofit.Builder retrofitBuilder, @NotNull EndpointProviderInterface endpointProvider) throws SecurityException {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(retrofitBuilder, "retrofitBuilder");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Object objCreate = retrofitBuilder.baseUrl(endpointProvider.getE3EndpointUrl()).client(client.newBuilder().build()).addConverterFactory(GsonConverterFactory.create()).build().create(GoogleEngageImageDownloader.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (GoogleEngageImageDownloader) objCreate;
    }

    @NotNull
    public final C25046a providesGoogleTravelEngageClient(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C25046a(context);
    }
}
