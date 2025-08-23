package yj0;

import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.C19427e;
import com.google.gson.C19428f;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import wj0.InterfaceC79566a;
import zj0.C87882a;
import zj0.C87884c;
import zj0.InterfaceC87883b;

/* compiled from: TemplateModule.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000bJ@\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u000e\u001a\u00020\t2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0013\b\u0001\u0010\u0014\u001a\r\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b\u00130\u0011H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0018\u001a\r\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b\u00130\u0011H\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lyj0/a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lzj0/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;)Lzj0/b;", "Lcom/google/gson/e;", "b", "()Lcom/google/gson/e;", "Lokhttp3/OkHttpClient;", "okHttpClient", "gson", "", "baseUrl", "", "Lokhttp3/Interceptor;", "Lkotlin/jvm/JvmSuppressWildcards;", "interceptors", "Lwj0/a;", "d", "(Lokhttp3/OkHttpClient;Lcom/google/gson/e;Ljava/lang/String;Ljava/util/Set;)Lwj0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/Set;", "template_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yj0.a */
/* loaded from: classes17.dex */
public final class C85579a {
    @NotNull
    /* renamed from: a */
    public final Set<Interceptor> m268856a() {
        return C41081x.m123629e();
    }

    @NotNull
    /* renamed from: b */
    public final C19427e m268857b() {
        C19427e c19427eM53935c = new C19428f().m53938f(new C87882a()).m53935c();
        Intrinsics.checkNotNullExpressionValue(c19427eM53935c, "create(...)");
        return c19427eM53935c;
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC87883b m268858c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C87884c(context);
    }

    @NotNull
    /* renamed from: d */
    public final InterfaceC79566a m268859d(@NotNull OkHttpClient okHttpClient, @NotNull C19427e gson, @NotNull String baseUrl, @NotNull Set<Interceptor> interceptors) throws SecurityException {
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Retrofit.Builder builderAddConverterFactory = new Retrofit.Builder().baseUrl(baseUrl).addConverterFactory(GsonConverterFactory.create(gson));
        OkHttpClient.Builder builderNewBuilder = okHttpClient.newBuilder();
        Iterator<T> it = interceptors.iterator();
        while (it.hasNext()) {
            builderNewBuilder.addInterceptor((Interceptor) it.next());
        }
        Object objCreate = builderAddConverterFactory.client(builderNewBuilder.build()).build().create(InterfaceC79566a.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (InterfaceC79566a) objCreate;
    }
}
