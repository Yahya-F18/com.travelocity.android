package s03;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n03.C53529c;
import n03.InterfaceC53527a;
import o03.SessionAction;
import okhttp3.Cookie;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import t03.ULUserSession;

/* compiled from: ULCookieInterceptor.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Ls03/c;", "Lokhttp3/Interceptor;", "Ln03/a;", "networkingEmitter", "Ls03/b;", "cookieTimeHelper", "<init>", "(Ln03/a;Ls03/b;)V", "Lokhttp3/Interceptor$Chain;", Constants.HOTEL_FILTER_CHAIN, "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln03/a;", "b", "Ls03/b;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: s03.c */
/* loaded from: classes3.dex */
public final class C67011c implements Interceptor {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53527a networkingEmitter;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C67010b cookieTimeHelper;

    public C67011c(@NotNull InterfaceC53527a networkingEmitter, @NotNull C67010b cookieTimeHelper) {
        Intrinsics.checkNotNullParameter(networkingEmitter, "networkingEmitter");
        Intrinsics.checkNotNullParameter(cookieTimeHelper, "cookieTimeHelper");
        this.networkingEmitter = networkingEmitter;
        this.cookieTimeHelper = cookieTimeHelper;
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        Response responseProceed = chain.proceed(request);
        HttpUrl httpUrlUrl = request.url();
        if (Intrinsics.m123810e(request.header("x-apollo-operation-name"), "createSocialSession") && !responseProceed.headers("Set-Cookie").isEmpty()) {
            InterfaceC53527a interfaceC53527a = this.networkingEmitter;
            List<Cookie> all = Cookie.INSTANCE.parseAll(httpUrlUrl, responseProceed.headers());
            ArrayList arrayList = new ArrayList(C41064g.m123540y(all, 10));
            for (Cookie cookie : all) {
                arrayList.add(new SessionAction.Session(cookie.name(), cookie.value(), cookie.domain(), this.cookieTimeHelper.m210071c(cookie.expiresAt()), cookie.httpOnly(), this.cookieTimeHelper.m210069a(cookie.expiresAt()), cookie.path(), cookie.secure()));
            }
            interfaceC53527a.mo69936b(new C53529c(new ULUserSession(arrayList, null, 2, null)));
        }
        return responseProceed;
    }
}
