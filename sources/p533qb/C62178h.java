package p533qb;

import com.google.gson.C19427e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* renamed from: qb.h */
/* loaded from: classes12.dex */
public final class C62178h extends Lambda implements Function0 {

    /* renamed from: d */
    public static final C62178h f247487d = new C62178h();

    public C62178h() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Retrofit.Builder builder = new Retrofit.Builder();
        String str = AbstractC62179i.f247488a;
        if (str == null) {
            Intrinsics.m123828w("baseUrl");
            str = null;
        }
        Retrofit.Builder builderBaseUrl = builder.baseUrl(str);
        Object value = AbstractC62179i.f247489b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return builderBaseUrl.addConverterFactory(GsonConverterFactory.create((C19427e) value)).client((OkHttpClient) AbstractC62179i.f247490c.getValue()).build();
    }
}
