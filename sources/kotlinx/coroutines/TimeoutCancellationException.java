package kotlinx.coroutines;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84046b2;

/* compiled from: Timeout.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003B\u001b\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\nR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lkotlinx/coroutines/TimeoutCancellationException;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "", "", GrowthMobileProviderImpl.MESSAGE, "Lxv3/b2;", "coroutine", "<init>", "(Ljava/lang/String;Lxv3/b2;)V", "(Ljava/lang/String;)V", "d", "Lxv3/b2;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class TimeoutCancellationException extends CancellationException {

    /* renamed from: d, reason: from kotlin metadata */
    @JvmField
    public final transient InterfaceC84046b2 coroutine;

    public TimeoutCancellationException(@NotNull String str, InterfaceC84046b2 interfaceC84046b2) {
        super(str);
        this.coroutine = interfaceC84046b2;
    }

    public TimeoutCancellationException(@NotNull String str) {
        this(str, null);
    }
}
