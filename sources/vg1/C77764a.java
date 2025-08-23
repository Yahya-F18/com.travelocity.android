package vg1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import xg1.InterfaceC82819b;
import zg1.C87234a;

/* compiled from: TokenizationServiceBuilder.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006R#\u0010\f\u001a\n \b*\u0004\u0018\u00010\u00070\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\u0006¨\u0006\u000f"}, m122960d2 = {"Lvg1/a;", "", "<init>", "()V", "Lzg1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lzg1/a;", "Lretrofit2/Retrofit$Builder;", "kotlin.jvm.PlatformType", "b", "Lkotlin/Lazy;", "()Lretrofit2/Retrofit$Builder;", "retrofit", "d", "tokenizationService", "secure-payment-fields_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: vg1.a */
/* loaded from: classes17.dex */
public final class C77764a {

    /* renamed from: a */
    @NotNull
    public static final C77764a f317265a = new C77764a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Lazy retrofit = LazyKt__LazyJVMKt.m122956b(a.f317268d);

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Lazy tokenizationService = LazyKt__LazyJVMKt.m122956b(b.f317269d);

    /* compiled from: TokenizationServiceBuilder.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lretrofit2/Retrofit$Builder;", "kotlin.jvm.PlatformType", "g", "()Lretrofit2/Retrofit$Builder;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: vg1.a$a */
    public static final class a extends Lambda implements Function0<Retrofit.Builder> {

        /* renamed from: d */
        public static final a f317268d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Retrofit.Builder invoke() {
            return new Retrofit.Builder().client(new OkHttpClient()).addConverterFactory(GsonConverterFactory.create());
        }
    }

    /* compiled from: TokenizationServiceBuilder.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lzg1/a;", "g", "()Lzg1/a;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: vg1.a$b */
    public static final class b extends Lambda implements Function0<C87234a> {

        /* renamed from: d */
        public static final b f317269d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C87234a invoke() throws SecurityException {
            Object objCreate = C77764a.f317265a.m243894b().baseUrl("https://www.expedia.com").build().create(InterfaceC82819b.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return new C87234a((InterfaceC82819b) objCreate);
        }
    }

    /* renamed from: b */
    public final Retrofit.Builder m243894b() {
        return (Retrofit.Builder) retrofit.getValue();
    }

    @NotNull
    /* renamed from: c */
    public final C87234a m243895c() {
        return m243896d();
    }

    /* renamed from: d */
    public final C87234a m243896d() {
        return (C87234a) tokenizationService.getValue();
    }
}
