package aw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import zv3.EnumC88742a;

/* compiled from: Share.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Law3/n0;", "T", "", "Law3/i;", "upstream", "", "extraBufferCapacity", "Lzv3/a;", "onBufferOverflow", "Lkotlin/coroutines/CoroutineContext;", "context", "<init>", "(Law3/i;ILzv3/a;Lkotlin/coroutines/CoroutineContext;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Law3/i;", "b", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lzv3/a;", "d", "Lkotlin/coroutines/CoroutineContext;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: aw3.n0 */
/* loaded from: classes11.dex */
public final class C5615n0<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final InterfaceC5604i<T> upstream;

    /* renamed from: b, reason: from kotlin metadata */
    @JvmField
    public final int extraBufferCapacity;

    /* renamed from: c, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final EnumC88742a onBufferOverflow;

    /* renamed from: d, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final CoroutineContext context;

    /* JADX WARN: Multi-variable type inference failed */
    public C5615n0(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, int i14, @NotNull EnumC88742a enumC88742a, @NotNull CoroutineContext coroutineContext) {
        this.upstream = interfaceC5604i;
        this.extraBufferCapacity = i14;
        this.onBufferOverflow = enumC88742a;
        this.context = coroutineContext;
    }
}
