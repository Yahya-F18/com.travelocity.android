package p206eb;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gb.C29214d;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import la.C43325c;
import na.HttpHeader;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import p236fb.C26705a;

/* compiled from: OkHttpExtensions.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\b\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\"\u001b\u0010\u000f\u001a\u00020\n8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lla/c$a;", "Lokhttp3/OkHttpClient;", "okHttpClient", "d", "(Lla/c$a;Lokhttp3/OkHttpClient;)Lla/c$a;", "", "Lna/f;", "Lokhttp3/Headers;", "e", "(Ljava/util/List;)Lokhttp3/Headers;", "Lokhttp3/OkHttpClient$Builder;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/Lazy;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lokhttp3/OkHttpClient$Builder;", "defaultOkHttpClientBuilder", "apollo-runtime_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: eb.d */
/* loaded from: classes12.dex */
public final class C24402d {

    /* renamed from: a */
    @NotNull
    public static final Lazy f86796a = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: eb.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C24402d.m72138b();
        }
    });

    /* renamed from: b */
    public static final OkHttpClient.Builder m72138b() {
        return new OkHttpClient.Builder();
    }

    @NotNull
    /* renamed from: c */
    public static final OkHttpClient.Builder m72139c() {
        return (OkHttpClient.Builder) f86796a.getValue();
    }

    @NotNull
    /* renamed from: d */
    public static final C43325c.a m72140d(@NotNull C43325c.a aVar, @NotNull OkHttpClient okHttpClient) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        aVar.m136678R(C26705a.m79201b(okHttpClient));
        aVar.m136699h0(new C29214d(okHttpClient));
        return aVar;
    }

    @NotNull
    /* renamed from: e */
    public static final Headers m72141e(@NotNull List<HttpHeader> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Headers.Builder builder = new Headers.Builder();
        for (HttpHeader httpHeader : list) {
            builder.add(httpHeader.getName(), httpHeader.getValue());
        }
        return builder.build();
    }
}
