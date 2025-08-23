package kotlin;

import aw3.InterfaceC5604i;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import org.jetbrains.annotations.NotNull;
import zv3.EnumC88742a;

/* compiled from: ChannelFlow.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J3\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lbw3/o;", "T", "Law3/i;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "capacity", "Lzv3/a;", "onBufferOverflow", "b", "(Lkotlin/coroutines/CoroutineContext;ILzv3/a;)Law3/i;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bw3.o */
/* loaded from: classes11.dex */
public interface InterfaceC7171o<T> extends InterfaceC5604i<T> {

    /* compiled from: ChannelFlow.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw3.o$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ InterfaceC5604i m30402a(InterfaceC7171o interfaceC7171o, CoroutineContext coroutineContext, int i14, EnumC88742a enumC88742a, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fuse");
            }
            if ((i15 & 1) != 0) {
                coroutineContext = EmptyCoroutineContext.f160155d;
            }
            if ((i15 & 2) != 0) {
                i14 = -3;
            }
            if ((i15 & 4) != 0) {
                enumC88742a = EnumC88742a.f367004d;
            }
            return interfaceC7171o.mo25610b(coroutineContext, i14, enumC88742a);
        }
    }

    @NotNull
    /* renamed from: b */
    InterfaceC5604i<T> mo25610b(@NotNull CoroutineContext context, int capacity, @NotNull EnumC88742a onBufferOverflow);
}
