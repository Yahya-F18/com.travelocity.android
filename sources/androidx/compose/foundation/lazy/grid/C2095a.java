package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.lazy.layout.C2160f0;
import androidx.compose.foundation.lazy.layout.InterfaceC2180p0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p500p0.C59138b;
import p794z.C86414e;

/* compiled from: LazyGridPrefetchStrategy.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\f\u001a\u00020\u000b*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u00020\u000b*\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\u000b*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/a;", "Landroidx/compose/foundation/lazy/grid/a0;", "", "nestedPrefetchItemCount", "<init>", "(I)V", "Landroidx/compose/foundation/lazy/grid/z;", "", "delta", "Landroidx/compose/foundation/lazy/grid/s;", "layoutInfo", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/foundation/lazy/grid/z;FLandroidx/compose/foundation/lazy/grid/s;)V", "d", "(Landroidx/compose/foundation/lazy/grid/z;Landroidx/compose/foundation/lazy/grid/s;)V", "Landroidx/compose/foundation/lazy/layout/p0;", "firstVisibleItemIndex", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/layout/p0;I)V", "I", "b", "lineToPrefetch", "Lp0/b;", "Landroidx/compose/foundation/lazy/layout/f0$b;", "Lp0/b;", "currentLinePrefetchHandles", "", "Z", "wasScrollingForward", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.grid.a */
/* loaded from: classes.dex */
public final class C2095a implements InterfaceC2096a0 {

    /* renamed from: a, reason: from kotlin metadata */
    public final int nestedPrefetchItemCount;

    /* renamed from: b, reason: from kotlin metadata */
    public int lineToPrefetch = -1;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C59138b<C2160f0.b> currentLinePrefetchHandles = new C59138b<>(new C2160f0.b[16], 0);

    /* renamed from: d, reason: from kotlin metadata */
    public boolean wasScrollingForward;

    public C2095a(int i14) {
        this.nestedPrefetchItemCount = i14;
    }

    @Override // androidx.compose.foundation.lazy.grid.InterfaceC2096a0
    /* renamed from: a */
    public void mo7810a(@NotNull InterfaceC2180p0 interfaceC2180p0, int i14) {
        int i15 = this.nestedPrefetchItemCount;
        for (int i16 = 0; i16 < i15; i16++) {
            interfaceC2180p0.mo8061a(i14 + i16);
        }
    }

    @Override // androidx.compose.foundation.lazy.grid.InterfaceC2096a0
    /* renamed from: c */
    public void mo7811c(@NotNull InterfaceC2130z interfaceC2130z, float f14, @NotNull InterfaceC2123s interfaceC2123s) {
        int iMo7889j;
        int index;
        C59138b<C2160f0.b> c59138b;
        int size;
        C59138b<C2160f0.b> c59138b2;
        int size2;
        C59138b<C2160f0.b> c59138b3;
        int size3;
        if (interfaceC2123s.mo7916h().isEmpty()) {
            return;
        }
        int i14 = 0;
        boolean z14 = f14 < 0.0f;
        if (z14) {
            InterfaceC2115k interfaceC2115k = (InterfaceC2115k) CollectionsKt.m123304G0(interfaceC2123s.mo7916h());
            iMo7889j = (interfaceC2123s.mo7909a() == EnumC1906c0.Vertical ? interfaceC2115k.mo7889j() : interfaceC2115k.mo7888h()) + 1;
            index = ((InterfaceC2115k) CollectionsKt.m123304G0(interfaceC2123s.mo7916h())).getIndex() + 1;
        } else {
            InterfaceC2115k interfaceC2115k2 = (InterfaceC2115k) CollectionsKt.m123361v0(interfaceC2123s.mo7916h());
            iMo7889j = (interfaceC2123s.mo7909a() == EnumC1906c0.Vertical ? interfaceC2115k2.mo7889j() : interfaceC2115k2.mo7888h()) - 1;
            index = ((InterfaceC2115k) CollectionsKt.m123361v0(interfaceC2123s.mo7916h())).getIndex() - 1;
        }
        if (index < 0 || index >= interfaceC2123s.mo7913e()) {
            return;
        }
        if (iMo7889j != this.lineToPrefetch && iMo7889j >= 0) {
            if (this.wasScrollingForward != z14 && (size3 = (c59138b3 = this.currentLinePrefetchHandles).getSize()) > 0) {
                C2160f0.b[] bVarArrM185078p = c59138b3.m185078p();
                int i15 = 0;
                do {
                    bVarArrM185078p[i15].cancel();
                    i15++;
                } while (i15 < size3);
            }
            this.wasScrollingForward = z14;
            this.lineToPrefetch = iMo7889j;
            this.currentLinePrefetchHandles.m185073k();
            C59138b<C2160f0.b> c59138b4 = this.currentLinePrefetchHandles;
            c59138b4.m185069e(c59138b4.getSize(), interfaceC2130z.mo7806a(iMo7889j));
        }
        if (!z14) {
            if (interfaceC2123s.mo7915g() - C86414e.m271161a((InterfaceC2115k) CollectionsKt.m123361v0(interfaceC2123s.mo7916h()), interfaceC2123s.mo7909a()) >= f14 || (size = (c59138b = this.currentLinePrefetchHandles).getSize()) <= 0) {
                return;
            }
            C2160f0.b[] bVarArrM185078p2 = c59138b.m185078p();
            do {
                bVarArrM185078p2[i14].mo8011a();
                i14++;
            } while (i14 < size);
            return;
        }
        InterfaceC2115k interfaceC2115k3 = (InterfaceC2115k) CollectionsKt.m123304G0(interfaceC2123s.mo7916h());
        if (((C86414e.m271161a(interfaceC2115k3, interfaceC2123s.mo7909a()) + C86414e.m271162b(interfaceC2115k3, interfaceC2123s.mo7909a())) + interfaceC2123s.mo7914f()) - interfaceC2123s.mo7917i() >= (-f14) || (size2 = (c59138b2 = this.currentLinePrefetchHandles).getSize()) <= 0) {
            return;
        }
        C2160f0.b[] bVarArrM185078p3 = c59138b2.m185078p();
        do {
            bVarArrM185078p3[i14].mo8011a();
            i14++;
        } while (i14 < size2);
    }

    @Override // androidx.compose.foundation.lazy.grid.InterfaceC2096a0
    /* renamed from: d */
    public void mo7812d(@NotNull InterfaceC2130z interfaceC2130z, @NotNull InterfaceC2123s interfaceC2123s) {
        int iMo7889j;
        if (this.lineToPrefetch == -1 || interfaceC2123s.mo7916h().isEmpty()) {
            return;
        }
        if (this.wasScrollingForward) {
            InterfaceC2115k interfaceC2115k = (InterfaceC2115k) CollectionsKt.m123304G0(interfaceC2123s.mo7916h());
            iMo7889j = (interfaceC2123s.mo7909a() == EnumC1906c0.Vertical ? interfaceC2115k.mo7889j() : interfaceC2115k.mo7888h()) + 1;
        } else {
            InterfaceC2115k interfaceC2115k2 = (InterfaceC2115k) CollectionsKt.m123361v0(interfaceC2123s.mo7916h());
            iMo7889j = (interfaceC2123s.mo7909a() == EnumC1906c0.Vertical ? interfaceC2115k2.mo7889j() : interfaceC2115k2.mo7888h()) - 1;
        }
        if (this.lineToPrefetch != iMo7889j) {
            this.lineToPrefetch = -1;
            C59138b<C2160f0.b> c59138b = this.currentLinePrefetchHandles;
            int size = c59138b.getSize();
            if (size > 0) {
                C2160f0.b[] bVarArrM185078p = c59138b.m185078p();
                int i14 = 0;
                do {
                    bVarArrM185078p[i14].cancel();
                    i14++;
                } while (i14 < size);
            }
            this.currentLinePrefetchHandles.m185073k();
        }
    }
}
