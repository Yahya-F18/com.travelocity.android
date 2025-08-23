package xv3;

import au3.C5427b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cw3.C20880f;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

/* compiled from: CoroutineExceptionHandler.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "originalException", "thrownException", "b", "(Ljava/lang/Throwable;Ljava/lang/Throwable;)Ljava/lang/Throwable;", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.m0 */
/* loaded from: classes11.dex */
public final class C84095m0 {
    /* renamed from: a */
    public static final void m264670a(@NotNull CoroutineContext coroutineContext, @NotNull Throwable th4) {
        try {
            InterfaceC84091l0 interfaceC84091l0 = (InterfaceC84091l0) coroutineContext.get(InterfaceC84091l0.INSTANCE);
            if (interfaceC84091l0 != null) {
                interfaceC84091l0.handleException(coroutineContext, th4);
            } else {
                C20880f.m61058a(coroutineContext, th4);
            }
        } catch (Throwable th5) {
            C20880f.m61058a(coroutineContext, m264671b(th4, th5));
        }
    }

    @NotNull
    /* renamed from: b */
    public static final Throwable m264671b(@NotNull Throwable th4, @NotNull Throwable th5) {
        if (th4 == th5) {
            return th4;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th5);
        C5427b.m25156a(runtimeException, th4);
        return runtimeException;
    }
}
