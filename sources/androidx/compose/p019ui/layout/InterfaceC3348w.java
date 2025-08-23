package androidx.compose.p019ui.layout;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21063i;

/* compiled from: LayoutCoordinates.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H&ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0005J\u001a\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H&ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\n\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H&ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0005J\"\u0010\r\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0002H&ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ.\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u000fH&¢\u0006\u0004\b\u0015\u0010\u0016J\"\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010!\u001a\u00020\u001e8&X¦\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u0004\u0018\u00010\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006'À\u0006\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/w;", "", "Ld1/g;", "relativeToScreen", "r", "(J)J", "relativeToWindow", "A0", "relativeToLocal", "Z", "l0", "sourceCoordinates", "relativeToSource", "s0", "(Landroidx/compose/ui/layout/w;J)J", "", "includeMotionFrameOfReference", "M", "(Landroidx/compose/ui/layout/w;JZ)J", "clipBounds", "Ld1/i;", "i0", "(Landroidx/compose/ui/layout/w;Z)Ld1/i;", "Landroidx/compose/ui/graphics/f1;", "matrix", "", "B0", "(Landroidx/compose/ui/layout/w;[F)V", "P0", "([F)V", "Ll2/r;", "b", "()J", "size", "k0", "()Landroidx/compose/ui/layout/w;", "parentLayoutCoordinates", "isAttached", "()Z", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.layout.w */
/* loaded from: classes.dex */
public interface InterfaceC3348w {
    /* renamed from: O */
    static /* synthetic */ C21063i m14154O(InterfaceC3348w interfaceC3348w, InterfaceC3348w interfaceC3348w2, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: localBoundingBoxOf");
        }
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        return interfaceC3348w.mo14054i0(interfaceC3348w2, z14);
    }

    /* renamed from: A0 */
    long mo14046A0(long relativeToWindow);

    /* renamed from: B0 */
    default void mo14047B0(@NotNull InterfaceC3348w sourceCoordinates, @NotNull float[] matrix) {
        throw new UnsupportedOperationException("transformFrom is not implemented on this LayoutCoordinates");
    }

    /* renamed from: M */
    default long mo14048M(@NotNull InterfaceC3348w sourceCoordinates, long relativeToSource, boolean includeMotionFrameOfReference) {
        throw new UnsupportedOperationException("localPositionOf is not implemented on this LayoutCoordinates");
    }

    /* renamed from: P0 */
    default void mo14049P0(@NotNull float[] matrix) {
        throw new UnsupportedOperationException("transformToScreen is not implemented on this LayoutCoordinates");
    }

    /* renamed from: Z */
    long mo14050Z(long relativeToLocal);

    /* renamed from: b */
    long mo14052b();

    @NotNull
    /* renamed from: i0 */
    C21063i mo14054i0(@NotNull InterfaceC3348w sourceCoordinates, boolean clipBounds);

    boolean isAttached();

    /* renamed from: k0 */
    InterfaceC3348w mo14055k0();

    /* renamed from: l0 */
    long mo14056l0(long relativeToLocal);

    /* renamed from: r */
    default long mo14057r(long relativeToScreen) {
        return C21061g.INSTANCE.m61907b();
    }

    /* renamed from: s0 */
    long mo14058s0(@NotNull InterfaceC3348w sourceCoordinates, long relativeToSource);
}
