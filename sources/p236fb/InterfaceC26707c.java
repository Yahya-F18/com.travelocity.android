package p236fb;

import com.expedia.cars.utils.ReqResponseLog;
import java.io.Closeable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import na.C53887i;
import na.C53889k;
import org.jetbrains.annotations.NotNull;

/* compiled from: HttpEngine.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00060\u0001j\u0002`\u0002J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H¦@¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, m122960d2 = {"Lfb/c;", "Ljava/io/Closeable;", "Lokio/Closeable;", "Lna/i;", ReqResponseLog.KEY_REQUEST, "Lna/k;", "D0", "(Lna/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "dispose", "()V", "close", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fb.c */
/* loaded from: classes12.dex */
public interface InterfaceC26707c extends Closeable {
    /* renamed from: D0 */
    Object mo79204D0(@NotNull C53887i c53887i, @NotNull Continuation<? super C53889k> continuation);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    default void close() {
        dispose();
    }

    @Deprecated
    default void dispose() {
    }
}
