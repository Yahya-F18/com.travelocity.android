package fw3;

import au3.C5427b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import tt3.C74134a;
import xv3.C84095m0;

/* compiled from: RxCancellable.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"", "cause", "Lkotlin/coroutines/CoroutineContext;", "context", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Throwable;Lkotlin/coroutines/CoroutineContext;)V", "kotlinx-coroutines-rx3"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fw3.g */
/* loaded from: classes11.dex */
public final class C28466g {
    /* renamed from: a */
    public static final void m84798a(@NotNull Throwable th4, @NotNull CoroutineContext coroutineContext) {
        if (th4 instanceof CancellationException) {
            return;
        }
        try {
            C74134a.m233755t(th4);
        } catch (Throwable th5) {
            C5427b.m25156a(th4, th5);
            C84095m0.m264670a(coroutineContext, th4);
        }
    }
}
