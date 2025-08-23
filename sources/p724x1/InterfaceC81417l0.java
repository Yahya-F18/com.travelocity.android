package p724x1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p724x1.InterfaceC81417l0;

/* compiled from: TextInclusionStrategy.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, m122960d2 = {"Lx1/l0;", "", "Ld1/i;", "textBounds", "rect", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ld1/i;Ld1/i;)Z", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: x1.l0 */
/* loaded from: classes.dex */
public interface InterfaceC81417l0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f336502a;

    /* compiled from: TextInclusionStrategy.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\b¨\u0006\u0010"}, m122960d2 = {"Lx1/l0$a;", "", "<init>", "()V", "Lx1/l0;", "b", "Lx1/l0;", "g", "()Lx1/l0;", "AnyOverlap", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getContainsAll", "ContainsAll", "d", "h", "ContainsCenter", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: x1.l0$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f336502a = new Companion();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final InterfaceC81417l0 AnyOverlap = new InterfaceC81417l0() { // from class: x1.i0
            @Override // p724x1.InterfaceC81417l0
            /* renamed from: a */
            public final boolean mo257615a(C21063i c21063i, C21063i c21063i2) {
                return InterfaceC81417l0.Companion.m257662d(c21063i, c21063i2);
            }
        };

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final InterfaceC81417l0 ContainsAll = new InterfaceC81417l0() { // from class: x1.j0
            @Override // p724x1.InterfaceC81417l0
            /* renamed from: a */
            public final boolean mo257615a(C21063i c21063i, C21063i c21063i2) {
                return InterfaceC81417l0.Companion.m257663e(c21063i, c21063i2);
            }
        };

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final InterfaceC81417l0 ContainsCenter = new InterfaceC81417l0() { // from class: x1.k0
            @Override // p724x1.InterfaceC81417l0
            /* renamed from: a */
            public final boolean mo257615a(C21063i c21063i, C21063i c21063i2) {
                return InterfaceC81417l0.Companion.m257664f(c21063i, c21063i2);
            }
        };

        /* renamed from: d */
        public static final boolean m257662d(C21063i c21063i, C21063i c21063i2) {
            return c21063i.m61941z(c21063i2);
        }

        /* renamed from: e */
        public static final boolean m257663e(C21063i c21063i, C21063i c21063i2) {
            return !c21063i2.m61940y() && c21063i.m61930o() >= c21063i2.m61930o() && c21063i.m61931p() <= c21063i2.m61931p() && c21063i.m61933r() >= c21063i2.m61933r() && c21063i.m61924i() <= c21063i2.m61924i();
        }

        /* renamed from: f */
        public static final boolean m257664f(C21063i c21063i, C21063i c21063i2) {
            return c21063i2.m61922f(c21063i.m61928m());
        }

        @NotNull
        /* renamed from: g */
        public final InterfaceC81417l0 m257665g() {
            return AnyOverlap;
        }

        @NotNull
        /* renamed from: h */
        public final InterfaceC81417l0 m257666h() {
            return ContainsCenter;
        }
    }

    /* renamed from: a */
    boolean mo257615a(@NotNull C21063i textBounds, @NotNull C21063i rect);
}
