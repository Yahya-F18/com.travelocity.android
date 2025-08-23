package gb;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* compiled from: WebSocketEngine.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H&¢\u0006\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, m122960d2 = {"Lgb/f;", "", "", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lokio/ByteString;", "data", "", "send", "(Lokio/ByteString;)V", "string", "(Ljava/lang/String;)V", "close", "()V", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gb.f */
/* loaded from: classes12.dex */
public interface InterfaceC29216f {
    void close();

    /* renamed from: e */
    Object mo86920e(@NotNull Continuation<? super String> continuation);

    void send(@NotNull String string);

    void send(@NotNull ByteString data);
}
