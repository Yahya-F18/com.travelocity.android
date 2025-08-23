package p059cb;

import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: flows.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00072\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\b\u0010\u0006R\u001b\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcb/a;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "Law3/j;", "owner", "<init>", "(Law3/j;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "d", "Law3/j;", "getOwner", "()Law3/j;", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cb.a */
/* loaded from: classes12.dex */
public final class C7812a extends CancellationException {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5606j<?> owner;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7812a(@NotNull InterfaceC5606j<?> owner) {
        super("Flow was aborted, no more elements needed");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.owner = owner;
    }

    /* renamed from: a */
    public final void m32226a(@NotNull InterfaceC5606j<?> owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (this.owner != owner) {
            throw this;
        }
    }
}
