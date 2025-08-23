package cw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Collection;
import java.util.ServiceLoader;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84091l0;

/* compiled from: CoroutineExceptionHandlerImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\" \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\u000b"}, m122960d2 = {"", "exception", "", "b", "(Ljava/lang/Throwable;)V", "", "Lxv3/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/Collection;", "()Ljava/util/Collection;", "platformExceptionHandlers", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cw3.e */
/* loaded from: classes11.dex */
public final class C20878e {

    /* renamed from: a */
    @NotNull
    public static final Collection<InterfaceC84091l0> f71946a = SequencesKt___SequencesKt.m130130J(SequencesKt__SequencesKt.m130109c(ServiceLoader.load(InterfaceC84091l0.class, InterfaceC84091l0.class.getClassLoader()).iterator()));

    @NotNull
    /* renamed from: a */
    public static final Collection<InterfaceC84091l0> m61054a() {
        return f71946a;
    }

    /* renamed from: b */
    public static final void m61055b(@NotNull Throwable th4) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th4);
    }
}
