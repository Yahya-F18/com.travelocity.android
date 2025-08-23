package androidx.compose.foundation.lazy.layout;

import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p165d1.C21068n;
import p396l2.C42759h;
import p396l2.C42760i;
import p396l2.C42762k;
import p396l2.C42773v;
import p396l2.C42774w;
import p396l2.C42775x;

/* compiled from: LazyLayoutMeasureScope.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001J(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001a\u00020\u000b*\u00020\nH\u0017ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u000b*\u00020\u0002H\u0017ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\u000b*\u00020\u0010H\u0017ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\n*\u00020\u0010H\u0017ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\n*\u00020\u000bH\u0017ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0014J\u0016\u0010\u0018\u001a\u00020\u0017*\u00020\u0016H\u0017ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\u0016*\u00020\u0017H\u0017ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0019\u0082\u0001\u0001\u001bø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006\u001cÀ\u0006\u0001"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/x;", "Landroidx/compose/ui/layout/m0;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Ll2/b;", "constraints", "", "Landroidx/compose/ui/layout/c1;", "S", "(IJ)Ljava/util/List;", "Ll2/v;", "Ll2/h;", "o", "(J)F", "w", "(I)F", "", "x", "(F)F", "q", "(F)J", "B", "Ll2/k;", "Ld1/m;", "A", "(J)J", "n", "Landroidx/compose/foundation/lazy/layout/y;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.layout.x */
/* loaded from: classes.dex */
public interface InterfaceC2195x extends InterfaceC3327m0 {
    @Override // p396l2.InterfaceC42755d
    /* renamed from: A */
    default long mo6753A(long j14) {
        return j14 != 9205357640488583168L ? C21068n.m61976a(mo6765w1(C42762k.m134793j(j14)), mo6765w1(C42762k.m134792i(j14))) : C21067m.INSTANCE.m61974a();
    }

    @Override // p396l2.InterfaceC42763l
    /* renamed from: B */
    default long mo6754B(float f14) {
        return C42774w.m134875e(f14 / getFontScale());
    }

    @NotNull
    /* renamed from: S */
    List<AbstractC3298c1> mo8217S(int index, long constraints);

    @Override // p396l2.InterfaceC42755d
    /* renamed from: n */
    default long mo6760n(long j14) {
        return j14 != 9205357640488583168L ? C42760i.m134774b(mo6766x(C21067m.m61968i(j14)), mo6766x(C21067m.m61966g(j14))) : C42762k.INSTANCE.m134797a();
    }

    @Override // p396l2.InterfaceC42763l
    /* renamed from: o */
    default float mo6761o(long j14) {
        if (C42775x.m134886g(C42773v.m134865g(j14), C42775x.INSTANCE.m134891b())) {
            return C42759h.m134762p(C42773v.m134866h(j14) * getFontScale());
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: q */
    default long mo6762q(float f14) {
        return C42774w.m134875e(f14 / (getFontScale() * getDensity()));
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: w */
    default float mo6764w(int i14) {
        return C42759h.m134762p(i14 / getDensity());
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: x */
    default float mo6766x(float f14) {
        return C42759h.m134762p(f14 / getDensity());
    }
}
