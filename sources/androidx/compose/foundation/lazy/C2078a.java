package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.C2160f0;
import androidx.compose.foundation.lazy.layout.InterfaceC2180p0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyListPrefetchStrategy.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\f\u001a\u00020\u000b*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u00020\u000b*\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\u000b*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Landroidx/compose/foundation/lazy/a;", "Landroidx/compose/foundation/lazy/v;", "", "nestedPrefetchItemCount", "<init>", "(I)V", "Landroidx/compose/foundation/lazy/u;", "", "delta", "Landroidx/compose/foundation/lazy/q;", "layoutInfo", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/foundation/lazy/u;FLandroidx/compose/foundation/lazy/q;)V", "d", "(Landroidx/compose/foundation/lazy/u;Landroidx/compose/foundation/lazy/q;)V", "Landroidx/compose/foundation/lazy/layout/p0;", "firstVisibleItemIndex", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/layout/p0;I)V", "I", "b", "indexToPrefetch", "Landroidx/compose/foundation/lazy/layout/f0$b;", "Landroidx/compose/foundation/lazy/layout/f0$b;", "currentPrefetchHandle", "", "Z", "wasScrollingForward", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.a */
/* loaded from: classes.dex */
public final class C2078a implements InterfaceC2250v {

    /* renamed from: a, reason: from kotlin metadata */
    public final int nestedPrefetchItemCount;

    /* renamed from: b, reason: from kotlin metadata */
    public int indexToPrefetch = -1;

    /* renamed from: c, reason: from kotlin metadata */
    public C2160f0.b currentPrefetchHandle;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean wasScrollingForward;

    public C2078a(int i14) {
        this.nestedPrefetchItemCount = i14;
    }

    @Override // androidx.compose.foundation.lazy.InterfaceC2250v
    /* renamed from: a */
    public void mo7732a(@NotNull InterfaceC2180p0 interfaceC2180p0, int i14) {
        int i15 = this.nestedPrefetchItemCount;
        for (int i16 = 0; i16 < i15; i16++) {
            interfaceC2180p0.mo8061a(i14 + i16);
        }
    }

    @Override // androidx.compose.foundation.lazy.InterfaceC2250v
    /* renamed from: c */
    public void mo7733c(@NotNull InterfaceC2249u interfaceC2249u, float f14, @NotNull InterfaceC2204q interfaceC2204q) {
        C2160f0.b bVar;
        C2160f0.b bVar2;
        C2160f0.b bVar3;
        if (interfaceC2204q.mo7673h().isEmpty()) {
            return;
        }
        boolean z14 = f14 < 0.0f;
        int index = z14 ? ((InterfaceC2135l) CollectionsKt.m123304G0(interfaceC2204q.mo7673h())).getIndex() + 1 : ((InterfaceC2135l) CollectionsKt.m123361v0(interfaceC2204q.mo7673h())).getIndex() - 1;
        if (index < 0 || index >= interfaceC2204q.mo7670e()) {
            return;
        }
        if (index != this.indexToPrefetch) {
            if (this.wasScrollingForward != z14 && (bVar3 = this.currentPrefetchHandle) != null) {
                bVar3.cancel();
            }
            this.wasScrollingForward = z14;
            this.indexToPrefetch = index;
            this.currentPrefetchHandle = interfaceC2249u.mo7728a(index);
        }
        if (!z14) {
            if (interfaceC2204q.mo7672g() - ((InterfaceC2135l) CollectionsKt.m123361v0(interfaceC2204q.mo7673h())).getOffset() >= f14 || (bVar = this.currentPrefetchHandle) == null) {
                return;
            }
            bVar.mo8011a();
            return;
        }
        InterfaceC2135l interfaceC2135l = (InterfaceC2135l) CollectionsKt.m123304G0(interfaceC2204q.mo7673h());
        if (((interfaceC2135l.getOffset() + interfaceC2135l.getSize()) + interfaceC2204q.mo7671f()) - interfaceC2204q.mo7674i() >= (-f14) || (bVar2 = this.currentPrefetchHandle) == null) {
            return;
        }
        bVar2.mo8011a();
    }

    @Override // androidx.compose.foundation.lazy.InterfaceC2250v
    /* renamed from: d */
    public void mo7734d(@NotNull InterfaceC2249u interfaceC2249u, @NotNull InterfaceC2204q interfaceC2204q) {
        if (this.indexToPrefetch == -1 || interfaceC2204q.mo7673h().isEmpty()) {
            return;
        }
        if (this.indexToPrefetch != (this.wasScrollingForward ? ((InterfaceC2135l) CollectionsKt.m123304G0(interfaceC2204q.mo7673h())).getIndex() + 1 : ((InterfaceC2135l) CollectionsKt.m123361v0(interfaceC2204q.mo7673h())).getIndex() - 1)) {
            this.indexToPrefetch = -1;
            C2160f0.b bVar = this.currentPrefetchHandle;
            if (bVar != null) {
                bVar.cancel();
            }
            this.currentPrefetchHandle = null;
        }
    }
}
