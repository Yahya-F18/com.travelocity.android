package p401l7;

import aw3.InterfaceC5606j;
import com.appsflyer.AppsFlyerProperties;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zv3.InterfaceC88764w;

/* compiled from: FlowExt.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, m122960d2 = {"Ll7/e;", "T", "Law3/j;", "Lzv3/w;", AppsFlyerProperties.CHANNEL, "<init>", "(Lzv3/w;)V", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "Lzv3/w;", "getChannel", "()Lzv3/w;", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: l7.e */
/* loaded from: classes12.dex */
public final class C43160e<T> implements InterfaceC5606j<T> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC88764w<T> channel;

    /* JADX WARN: Multi-variable type inference failed */
    public C43160e(@NotNull InterfaceC88764w<? super T> channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.channel = channel;
    }

    @Override // aw3.InterfaceC5606j
    public Object emit(T t14, @NotNull Continuation<? super Unit> continuation) {
        Object objMo136340t = this.channel.mo136340t(t14, continuation);
        return objMo136340t == C23268a.m68194g() ? objMo136340t : Unit.f159932a;
    }
}
