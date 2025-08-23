package com.p063eg.shareduicomponents.common.typeahead.googleplacesservice;

import android.app.Application;
import android.content.Context;
import com.google.android.libraries.places.api.Places;
import com.google.android.libraries.places.api.net.PlacesClient;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GooglePlacesApi.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u0011"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/typeahead/googleplacesservice/GooglePlacesApi;", "", "<init>", "()V", "apiKey", "", "appContext", "Landroid/content/Context;", "client", "Lcom/google/android/libraries/places/api/net/PlacesClient;", "getClient", "()Lcom/google/android/libraries/places/api/net/PlacesClient;", "client$delegate", "Lkotlin/Lazy;", "provideDeps", "", "context", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public final class GooglePlacesApi {
    private static String apiKey;
    private static Context appContext;

    @NotNull
    public static final GooglePlacesApi INSTANCE = new GooglePlacesApi();

    /* renamed from: client$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy client = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159889d, new Function0() { // from class: com.eg.shareduicomponents.common.typeahead.googleplacesservice.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return GooglePlacesApi.client_delegate$lambda$0();
        }
    });
    public static final int $stable = 8;

    private GooglePlacesApi() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlacesClient client_delegate$lambda$0() {
        Context context = appContext;
        String str = apiKey;
        if (context == null || str == null) {
            throw new IllegalStateException("Dependencies has not been provided.");
        }
        Places.initializeWithNewPlacesApiEnabled(context, str);
        return Places.createClient(context);
    }

    @NotNull
    public final PlacesClient getClient() {
        Object value = client.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (PlacesClient) value;
    }

    public final void provideDeps(@NotNull Context context, @NotNull String apiKey2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(apiKey2, "apiKey");
        if (appContext == null || apiKey == null) {
            if (!(context instanceof Application)) {
                context = context.getApplicationContext();
            }
            appContext = context;
            apiKey = apiKey2;
        }
    }
}
