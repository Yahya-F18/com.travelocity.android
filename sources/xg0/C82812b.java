package xg0;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fs3.InterfaceC27987b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* compiled from: NoOpTracedRequestListener.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lxg0/b;", "Lxg0/c;", "<init>", "()V", "Lokhttp3/Request;", ReqResponseLog.KEY_REQUEST, "Lfs3/b;", "span", "Lokhttp3/Response;", ReqResponseLog.KEY_RESPONSE, "", "throwable", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lokhttp3/Request;Lfs3/b;Lokhttp3/Response;Ljava/lang/Throwable;)V", "dd-sdk-android-okhttp_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: xg0.b */
/* loaded from: classes17.dex */
public final class C82812b implements InterfaceC82813c {
    @Override // xg0.InterfaceC82813c
    /* renamed from: a */
    public void mo261398a(@NotNull Request request, @NotNull InterfaceC27987b span, Response response, Throwable throwable) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(span, "span");
    }
}
