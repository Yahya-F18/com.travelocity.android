package kotlin.jdk7;

import au3.C5427b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.jvm.JvmName;
import p309i4.C33623b;

/* compiled from: AutoCloseableJVM.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u0003*\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005*\u001a\b\u0007\u0010\t\"\u00020\u00002\u00020\u0000B\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b¨\u0006\n"}, m122960d2 = {"Ljava/lang/AutoCloseable;", "", "cause", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V", "Lkotlin/SinceKotlin;", "version", "2.0", "AutoCloseable", "kotlin-stdlib-jdk7"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@JvmName
/* loaded from: classes11.dex */
public final class AutoCloseableKt {
    @SinceKotlin
    @PublishedApi
    /* renamed from: a */
    public static final void m123760a(AutoCloseable autoCloseable, Throwable th4) throws Exception {
        if (autoCloseable != null) {
            if (th4 == null) {
                C33623b.m99792a(autoCloseable);
                return;
            }
            try {
                C33623b.m99792a(autoCloseable);
            } catch (Throwable th5) {
                C5427b.m25156a(th4, th5);
            }
        }
    }
}
