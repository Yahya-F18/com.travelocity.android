package ik3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Pager.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lik3/e;", "Lik3/d;", "Lik3/f;", "state", "<init>", "(Lik3/f;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lik3/f;", "", "()I", "currentPage", "", "b", "()F", "currentPageOffset", "pager_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ik3.e */
/* loaded from: classes10.dex */
public final class C34872e implements InterfaceC34871d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final PagerState state;

    public C34872e(@NotNull PagerState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.state = state;
    }

    @Override // ik3.InterfaceC34871d
    /* renamed from: a */
    public int mo104302a() {
        return this.state.m104309f();
    }

    @Override // ik3.InterfaceC34871d
    /* renamed from: b */
    public float mo104303b() {
        return this.state.m104311h();
    }
}
