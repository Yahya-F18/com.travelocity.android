package androidx.compose.p019ui.graphics;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21063i;
import p165d1.C21065k;

/* compiled from: Path.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u0000 \u00062\u00020\u0001:\u0002\u0006\u000bJ\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\u0007J\u001f\u0010\f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\u0007J/\u0010\u0011\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H'¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0013\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J/\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0002H'¢\u0006\u0004\b\u0018\u0010\u0012J/\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u0012J?\u0010\u001c\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0002H&¢\u0006\u0004\b\u001c\u0010\u001dJ?\u0010 \u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0002H&¢\u0006\u0004\b \u0010\u001dJ/\u0010'\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u00022\u0006\u0010&\u001a\u00020%H&¢\u0006\u0004\b'\u0010(J!\u0010+\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\b\b\u0002\u0010*\u001a\u00020)H&¢\u0006\u0004\b+\u0010,J!\u0010/\u001a\u00020\u00052\u0006\u0010.\u001a\u00020-2\b\b\u0002\u0010*\u001a\u00020)H&¢\u0006\u0004\b/\u00100J$\u00104\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u00002\b\b\u0002\u00103\u001a\u000202H&ø\u0001\u0000¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0005H&¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0005H&¢\u0006\u0004\b8\u00107J\u000f\u00109\u001a\u00020\u0005H\u0016¢\u0006\u0004\b9\u00107J\u001a\u0010:\u001a\u00020\u00052\u0006\u00103\u001a\u000202H&ø\u0001\u0000¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020!H&¢\u0006\u0004\b<\u0010=J*\u0010B\u001a\u00020%2\u0006\u0010>\u001a\u00020\u00002\u0006\u0010?\u001a\u00020\u00002\u0006\u0010A\u001a\u00020@H&ø\u0001\u0000¢\u0006\u0004\bB\u0010CR\"\u0010I\u001a\u00020D8&@&X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u0014\u0010J\u001a\u00020%8&X¦\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010Kø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006LÀ\u0006\u0003"}, m122960d2 = {"Landroidx/compose/ui/graphics/l1;", "", "", "x", "y", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FF)V", "dx", "dy", "d", "b", "u", "x1", "y1", "x2", "y2", "o", "(FFFF)V", "q", "dx1", "dy1", "dx2", "dy2", PhoneLaunchActivity.TAG, "i", "x3", "y3", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(FFFFFF)V", "dx3", "dy3", "e", "Ld1/i;", "rect", "startAngleDegrees", "sweepAngleDegrees", "", "forceMoveTo", "j", "(Ld1/i;FFZ)V", "Landroidx/compose/ui/graphics/l1$b;", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "s", "(Ld1/i;Landroidx/compose/ui/graphics/l1$b;)V", "Ld1/k;", "roundRect", "n", "(Ld1/k;Landroidx/compose/ui/graphics/l1$b;)V", "path", "Ld1/g;", "offset", "m", "(Landroidx/compose/ui/graphics/l1;J)V", "close", "()V", "reset", "rewind", "g", "(J)V", "getBounds", "()Ld1/i;", "path1", "path2", "Landroidx/compose/ui/graphics/p1;", "operation", "t", "(Landroidx/compose/ui/graphics/l1;Landroidx/compose/ui/graphics/l1;I)Z", "Landroidx/compose/ui/graphics/n1;", "k", "()I", "p", "(I)V", "fillType", "isEmpty", "()Z", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.graphics.l1 */
/* loaded from: classes.dex */
public interface InterfaceC3195l1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f18183a;

    /* compiled from: Path.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Landroidx/compose/ui/graphics/l1$a;", "", "<init>", "()V", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.graphics.l1$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f18183a = new Companion();
    }

    /* compiled from: Path.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Landroidx/compose/ui/graphics/l1$b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.graphics.l1$b */
    public enum b {
        CounterClockwise,
        Clockwise
    }

    /* renamed from: h */
    static /* synthetic */ void m13485h(InterfaceC3195l1 interfaceC3195l1, C21063i c21063i, b bVar, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addRect");
        }
        if ((i14 & 2) != 0) {
            bVar = b.CounterClockwise;
        }
        interfaceC3195l1.mo13479s(c21063i, bVar);
    }

    /* renamed from: l */
    static /* synthetic */ void m13486l(InterfaceC3195l1 interfaceC3195l1, InterfaceC3195l1 interfaceC3195l12, long j14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addPath-Uv8p0NA");
        }
        if ((i14 & 2) != 0) {
            j14 = C21061g.INSTANCE.m61908c();
        }
        interfaceC3195l1.mo13474m(interfaceC3195l12, j14);
    }

    /* renamed from: r */
    static /* synthetic */ void m13487r(InterfaceC3195l1 interfaceC3195l1, C21065k c21065k, b bVar, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addRoundRect");
        }
        if ((i14 & 2) != 0) {
            bVar = b.CounterClockwise;
        }
        interfaceC3195l1.mo13475n(c21065k, bVar);
    }

    /* renamed from: a */
    void mo13464a(float x14, float y14);

    /* renamed from: b */
    void mo13465b(float x14, float y14);

    /* renamed from: c */
    void mo13466c(float x14, float y14, float x24, float y24, float x34, float y34);

    void close();

    /* renamed from: d */
    void mo13467d(float dx4, float dy3);

    /* renamed from: e */
    void mo13468e(float dx12, float dy12, float dx22, float dy22, float dx32, float dy3);

    @Deprecated
    /* renamed from: f */
    void mo13469f(float dx12, float dy12, float dx22, float dy22);

    /* renamed from: g */
    void mo13470g(long offset);

    @NotNull
    C21063i getBounds();

    /* renamed from: i */
    default void mo13471i(float dx12, float dy12, float dx22, float dy22) {
        mo13469f(dx12, dy12, dx22, dy22);
    }

    boolean isEmpty();

    /* renamed from: j */
    void mo13472j(@NotNull C21063i rect, float startAngleDegrees, float sweepAngleDegrees, boolean forceMoveTo);

    /* renamed from: k */
    int mo13473k();

    /* renamed from: m */
    void mo13474m(@NotNull InterfaceC3195l1 path, long offset);

    /* renamed from: n */
    void mo13475n(@NotNull C21065k roundRect, @NotNull b direction);

    @Deprecated
    /* renamed from: o */
    void mo13476o(float x14, float y14, float x24, float y24);

    /* renamed from: p */
    void mo13477p(int i14);

    /* renamed from: q */
    default void mo13478q(float x14, float y14, float x24, float y24) {
        mo13476o(x14, y14, x24, y24);
    }

    void reset();

    default void rewind() {
        reset();
    }

    /* renamed from: s */
    void mo13479s(@NotNull C21063i rect, @NotNull b direction);

    /* renamed from: t */
    boolean mo13480t(@NotNull InterfaceC3195l1 path1, @NotNull InterfaceC3195l1 path2, int operation);

    /* renamed from: u */
    void mo13481u(float dx4, float dy3);
}
