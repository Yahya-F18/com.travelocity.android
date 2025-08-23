package fw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84046b2;
import zs3.InterfaceC88516f;

/* compiled from: RxCancellable.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lfw3/f;", "Lzs3/f;", "Lxv3/b2;", "job", "<init>", "(Lxv3/b2;)V", "", "cancel", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxv3/b2;", "kotlinx-coroutines-rx3"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fw3.f */
/* loaded from: classes11.dex */
public final class C28465f implements InterfaceC88516f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84046b2 job;

    public C28465f(@NotNull InterfaceC84046b2 interfaceC84046b2) {
        this.job = interfaceC84046b2;
    }

    @Override // zs3.InterfaceC88516f
    public void cancel() {
        InterfaceC84046b2.a.m264439a(this.job, null, 1, null);
    }
}
