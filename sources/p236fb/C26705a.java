package p236fb;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* compiled from: DefaultHttpEngine.jvm.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"", "timeoutMillis", "Lfb/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)Lfb/c;", "Lokhttp3/OkHttpClient;", "okHttpClient", "b", "(Lokhttp3/OkHttpClient;)Lfb/c;", "apollo-runtime_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@JvmName
/* renamed from: fb.a */
/* loaded from: classes12.dex */
public final class C26705a {
    @NotNull
    /* renamed from: a */
    public static final InterfaceC26707c m79200a(long j14) {
        return new C26714j(j14);
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC26707c m79201b(@NotNull OkHttpClient okHttpClient) {
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        return new C26714j(okHttpClient);
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC26707c m79202c(long j14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            j14 = 60000;
        }
        return m79200a(j14);
    }
}
