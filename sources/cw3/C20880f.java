package cw3;

import au3.C5427b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.DiagnosticCoroutineContextException;
import kotlinx.coroutines.internal.ExceptionSuccessfullyProcessed;
import org.jetbrains.annotations.NotNull;
import xv3.C84095m0;
import xv3.InterfaceC84091l0;

/* compiled from: CoroutineExceptionHandlerImpl.common.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cw3.f */
/* loaded from: classes11.dex */
public final class C20880f {
    /* renamed from: a */
    public static final void m61058a(@NotNull CoroutineContext coroutineContext, @NotNull Throwable th4) {
        Iterator<InterfaceC84091l0> it = C20878e.m61054a().iterator();
        while (it.hasNext()) {
            try {
                it.next().handleException(coroutineContext, th4);
            } catch (ExceptionSuccessfullyProcessed unused) {
                return;
            } catch (Throwable th5) {
                C20878e.m61055b(C84095m0.m264671b(th4, th5));
            }
        }
        try {
            C5427b.m25156a(th4, new DiagnosticCoroutineContextException(coroutineContext));
        } catch (Throwable unused2) {
        }
        C20878e.m61055b(th4);
    }
}
