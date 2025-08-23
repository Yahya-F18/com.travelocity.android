package kotlin.p385io;

import au3.C5427b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.jvm.JvmName;

/* compiled from: Closeable.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u0003*\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Ljava/io/Closeable;", "", "cause", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/io/Closeable;Ljava/lang/Throwable;)V", "kotlin-stdlib"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@JvmName
/* loaded from: classes11.dex */
public final class CloseableKt {
    @SinceKotlin
    @PublishedApi
    /* renamed from: a */
    public static final void m123703a(Closeable closeable, Throwable th4) {
        if (closeable != null) {
            if (th4 == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th5) {
                C5427b.m25156a(th4, th5);
            }
        }
    }
}
