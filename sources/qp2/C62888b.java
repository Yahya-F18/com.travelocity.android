package qp2;

import android.app.Application;
import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.Places;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.net.PlacesClient;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GooglePlacesApi.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u001b\u0010\u0018\u001a\u00020\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\r\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lqp2/b;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "apiKey", "", "e", "(Landroid/content/Context;Ljava/lang/String;)V", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroid/content/Context;", "appContext", "Lcom/google/android/libraries/places/api/model/AutocompleteSessionToken;", "d", "Lcom/google/android/libraries/places/api/model/AutocompleteSessionToken;", "()Lcom/google/android/libraries/places/api/model/AutocompleteSessionToken;", "token", "Lcom/google/android/libraries/places/api/net/PlacesClient;", "Lkotlin/Lazy;", "()Lcom/google/android/libraries/places/api/net/PlacesClient;", "client", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qp2.b */
/* loaded from: classes2.dex */
public final class C62888b {

    /* renamed from: a */
    @NotNull
    public static final C62888b f250853a = new C62888b();

    /* renamed from: b, reason: from kotlin metadata */
    public static String apiKey;

    /* renamed from: c, reason: from kotlin metadata */
    public static Context appContext;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final AutocompleteSessionToken token;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Lazy client;

    /* renamed from: f */
    public static final int f250858f;

    static {
        AutocompleteSessionToken autocompleteSessionTokenNewInstance = AutocompleteSessionToken.newInstance();
        Intrinsics.checkNotNullExpressionValue(autocompleteSessionTokenNewInstance, "newInstance(...)");
        token = autocompleteSessionTokenNewInstance;
        client = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159889d, new Function0() { // from class: qp2.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C62888b.m195804b();
            }
        });
        f250858f = 8;
    }

    /* renamed from: b */
    public static final PlacesClient m195804b() {
        Context context = appContext;
        String str = apiKey;
        if (context == null || str == null) {
            throw new IllegalStateException("Dependencies has not been provided.");
        }
        Places.initialize(context, str);
        return Places.createClient(context);
    }

    @NotNull
    /* renamed from: c */
    public final PlacesClient m195805c() {
        Object value = client.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (PlacesClient) value;
    }

    @NotNull
    /* renamed from: d */
    public final AutocompleteSessionToken m195806d() {
        return token;
    }

    /* renamed from: e */
    public final void m195807e(@NotNull Context context, @NotNull String apiKey2) {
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
