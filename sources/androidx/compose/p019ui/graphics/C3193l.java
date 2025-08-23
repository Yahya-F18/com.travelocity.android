package androidx.compose.p019ui.graphics;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.compose.p019ui.graphics.C3211p1;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21055a;
import p165d1.C21061g;
import p165d1.C21063i;
import p165d1.C21065k;

/* compiled from: AndroidPath.android.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u000fJ/\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ/\u0010 \u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010\u001aJ/\u0010!\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b!\u0010\u001aJ?\u0010$\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000bH\u0016¢\u0006\u0004\b$\u0010%J?\u0010(\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u000bH\u0016¢\u0006\u0004\b(\u0010%J/\u0010-\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u00101\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u001f\u00105\u001a\u00020\b2\u0006\u00104\u001a\u0002032\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b5\u00106J\"\u0010:\u001a\u00020\b2\u0006\u00107\u001a\u00020\u00012\u0006\u00109\u001a\u000208H\u0016ø\u0001\u0000¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\bH\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\bH\u0016¢\u0006\u0004\b>\u0010=J\u000f\u0010?\u001a\u00020\bH\u0016¢\u0006\u0004\b?\u0010=J\u001a\u0010@\u001a\u00020\b2\u0006\u00109\u001a\u000208H\u0016ø\u0001\u0000¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0006H\u0016¢\u0006\u0004\bB\u0010CJ*\u0010H\u001a\u00020+2\u0006\u0010D\u001a\u00020\u00012\u0006\u0010E\u001a\u00020\u00012\u0006\u0010G\u001a\u00020FH\u0016ø\u0001\u0000¢\u0006\u0004\bH\u0010IR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010J\u001a\u0004\bK\u0010LR\u0018\u0010O\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010NR\u0018\u0010R\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010QR\u0018\u0010U\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010TR*\u0010\\\u001a\u00020V2\u0006\u0010W\u001a\u00020V8V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u0014\u0010]\u001a\u00020+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006_"}, m122960d2 = {"Landroidx/compose/ui/graphics/l;", "Landroidx/compose/ui/graphics/l1;", "Landroid/graphics/Path;", "internalPath", "<init>", "(Landroid/graphics/Path;)V", "Ld1/i;", "rect", "", "w", "(Ld1/i;)V", "", "x", "y", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FF)V", "dx", "dy", "d", "b", "u", "x1", "y1", "x2", "y2", "o", "(FFFF)V", "q", "dx1", "dy1", "dx2", "dy2", PhoneLaunchActivity.TAG, "i", "x3", "y3", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(FFFFFF)V", "dx3", "dy3", "e", "startAngleDegrees", "sweepAngleDegrees", "", "forceMoveTo", "j", "(Ld1/i;FFZ)V", "Landroidx/compose/ui/graphics/l1$b;", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "s", "(Ld1/i;Landroidx/compose/ui/graphics/l1$b;)V", "Ld1/k;", "roundRect", "n", "(Ld1/k;Landroidx/compose/ui/graphics/l1$b;)V", "path", "Ld1/g;", "offset", "m", "(Landroidx/compose/ui/graphics/l1;J)V", "close", "()V", "reset", "rewind", "g", "(J)V", "getBounds", "()Ld1/i;", "path1", "path2", "Landroidx/compose/ui/graphics/p1;", "operation", "t", "(Landroidx/compose/ui/graphics/l1;Landroidx/compose/ui/graphics/l1;I)Z", "Landroid/graphics/Path;", Defaults.ABLY_VERSION_PARAM, "()Landroid/graphics/Path;", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "rectF", "", "[F", "radii", "Landroid/graphics/Matrix;", "Landroid/graphics/Matrix;", "mMatrix", "Landroidx/compose/ui/graphics/n1;", "value", "k", "()I", "p", "(I)V", "fillType", "isEmpty", "()Z", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.graphics.l */
/* loaded from: classes.dex */
public final class C3193l implements InterfaceC3195l1 {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Path internalPath;

    /* renamed from: c, reason: from kotlin metadata */
    public RectF rectF;

    /* renamed from: d, reason: from kotlin metadata */
    public float[] radii;

    /* renamed from: e, reason: from kotlin metadata */
    public Matrix mMatrix;

    /* JADX WARN: Multi-variable type inference failed */
    public C3193l() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3195l1
    /* renamed from: a */
    public void mo13464a(float x14, float y14) {
        this.internalPath.moveTo(x14, y14);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3195l1
    /* renamed from: b */
    public void mo13465b(float x14, float y14) {
        this.internalPath.lineTo(x14, y14);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3195l1
    /* renamed from: c */
    public void mo13466c(float x14, float y14, float x24, float y24, float x34, float y34) {
        this.internalPath.cubicTo(x14, y14, x24, y24, x34, y34);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3195l1
    public void close() {
        this.internalPath.close();
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3195l1
    /* renamed from: d */
    public void mo13467d(float dx4, float dy3) {
        this.internalPath.rMoveTo(dx4, dy3);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3195l1
    /* renamed from: e */
    public void mo13468e(float dx12, float dy12, float dx22, float dy22, float dx32, float dy3) {
        this.internalPath.rCubicTo(dx12, dy12, dx22, dy22, dx32, dy3);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3195l1
    /* renamed from: f */
    public void mo13469f(float dx12, float dy12, float dx22, float dy22) {
        this.internalPath.rQuadTo(dx12, dy12, dx22, dy22);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3195l1
    /* renamed from: g */
    public void mo13470g(long offset) {
        Matrix matrix = this.mMatrix;
        if (matrix == null) {
            this.mMatrix = new Matrix();
        } else {
            Intrinsics.m123812g(matrix);
            matrix.reset();
        }
        Matrix matrix2 = this.mMatrix;
        Intrinsics.m123812g(matrix2);
        matrix2.setTranslate(C21061g.m61896m(offset), C21061g.m61897n(offset));
        Path path = this.internalPath;
        Matrix matrix3 = this.mMatrix;
        Intrinsics.m123812g(matrix3);
        path.transform(matrix3);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3195l1
    @NotNull
    public C21063i getBounds() {
        if (this.rectF == null) {
            this.rectF = new RectF();
        }
        RectF rectF = this.rectF;
        Intrinsics.m123812g(rectF);
        this.internalPath.computeBounds(rectF, true);
        return new C21063i(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3195l1
    /* renamed from: i */
    public void mo13471i(float dx12, float dy12, float dx22, float dy22) {
        this.internalPath.rQuadTo(dx12, dy12, dx22, dy22);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3195l1
    public boolean isEmpty() {
        return this.internalPath.isEmpty();
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3195l1
    /* renamed from: j */
    public void mo13472j(@NotNull C21063i rect, float startAngleDegrees, float sweepAngleDegrees, boolean forceMoveTo) {
        float fM61930o = rect.m61930o();
        float fM61933r = rect.m61933r();
        float fM61931p = rect.m61931p();
        float fM61924i = rect.m61924i();
        if (this.rectF == null) {
            this.rectF = new RectF();
        }
        RectF rectF = this.rectF;
        Intrinsics.m123812g(rectF);
        rectF.set(fM61930o, fM61933r, fM61931p, fM61924i);
        Path path = this.internalPath;
        RectF rectF2 = this.rectF;
        Intrinsics.m123812g(rectF2);
        path.arcTo(rectF2, startAngleDegrees, sweepAngleDegrees, forceMoveTo);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3195l1
    /* renamed from: k */
    public int mo13473k() {
        return this.internalPath.getFillType() == Path.FillType.EVEN_ODD ? C3203n1.INSTANCE.m13503a() : C3203n1.INSTANCE.m13504b();
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3195l1
    /* renamed from: m */
    public void mo13474m(@NotNull InterfaceC3195l1 path, long offset) {
        Path path2 = this.internalPath;
        if (!(path instanceof C3193l)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        path2.addPath(((C3193l) path).getInternalPath(), C21061g.m61896m(offset), C21061g.m61897n(offset));
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3195l1
    /* renamed from: n */
    public void mo13475n(@NotNull C21065k roundRect, @NotNull InterfaceC3195l1.b direction) {
        if (this.rectF == null) {
            this.rectF = new RectF();
        }
        RectF rectF = this.rectF;
        Intrinsics.m123812g(rectF);
        rectF.set(roundRect.getLeft(), roundRect.getTop(), roundRect.getRight(), roundRect.getBottom());
        if (this.radii == null) {
            this.radii = new float[8];
        }
        float[] fArr = this.radii;
        Intrinsics.m123812g(fArr);
        fArr[0] = C21055a.m61862f(roundRect.getTopLeftCornerRadius());
        fArr[1] = C21055a.m61863g(roundRect.getTopLeftCornerRadius());
        fArr[2] = C21055a.m61862f(roundRect.getTopRightCornerRadius());
        fArr[3] = C21055a.m61863g(roundRect.getTopRightCornerRadius());
        fArr[4] = C21055a.m61862f(roundRect.getBottomRightCornerRadius());
        fArr[5] = C21055a.m61863g(roundRect.getBottomRightCornerRadius());
        fArr[6] = C21055a.m61862f(roundRect.getBottomLeftCornerRadius());
        fArr[7] = C21055a.m61863g(roundRect.getBottomLeftCornerRadius());
        Path path = this.internalPath;
        RectF rectF2 = this.rectF;
        Intrinsics.m123812g(rectF2);
        float[] fArr2 = this.radii;
        Intrinsics.m123812g(fArr2);
        path.addRoundRect(rectF2, fArr2, C3213q.m13541e(direction));
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3195l1
    /* renamed from: o */
    public void mo13476o(float x14, float y14, float x24, float y24) {
        this.internalPath.quadTo(x14, y14, x24, y24);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3195l1
    /* renamed from: p */
    public void mo13477p(int i14) {
        this.internalPath.setFillType(C3203n1.m13501d(i14, C3203n1.INSTANCE.m13503a()) ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3195l1
    /* renamed from: q */
    public void mo13478q(float x14, float y14, float x24, float y24) {
        this.internalPath.quadTo(x14, y14, x24, y24);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3195l1
    public void reset() {
        this.internalPath.reset();
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3195l1
    public void rewind() {
        this.internalPath.rewind();
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3195l1
    /* renamed from: s */
    public void mo13479s(@NotNull C21063i rect, @NotNull InterfaceC3195l1.b direction) {
        m13483w(rect);
        if (this.rectF == null) {
            this.rectF = new RectF();
        }
        RectF rectF = this.rectF;
        Intrinsics.m123812g(rectF);
        rectF.set(rect.m61930o(), rect.m61933r(), rect.m61931p(), rect.m61924i());
        Path path = this.internalPath;
        RectF rectF2 = this.rectF;
        Intrinsics.m123812g(rectF2);
        path.addRect(rectF2, C3213q.m13541e(direction));
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3195l1
    /* renamed from: t */
    public boolean mo13480t(@NotNull InterfaceC3195l1 path1, @NotNull InterfaceC3195l1 path2, int operation) {
        C3211p1.Companion companion = C3211p1.INSTANCE;
        Path.Op op4 = C3211p1.m13525f(operation, companion.m13526a()) ? Path.Op.DIFFERENCE : C3211p1.m13525f(operation, companion.m13527b()) ? Path.Op.INTERSECT : C3211p1.m13525f(operation, companion.m13528c()) ? Path.Op.REVERSE_DIFFERENCE : C3211p1.m13525f(operation, companion.m13529d()) ? Path.Op.UNION : Path.Op.XOR;
        Path path = this.internalPath;
        if (!(path1 instanceof C3193l)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path internalPath = ((C3193l) path1).getInternalPath();
        if (path2 instanceof C3193l) {
            return path.op(internalPath, ((C3193l) path2).getInternalPath(), op4);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3195l1
    /* renamed from: u */
    public void mo13481u(float dx4, float dy3) {
        this.internalPath.rLineTo(dx4, dy3);
    }

    @NotNull
    /* renamed from: v, reason: from getter */
    public final Path getInternalPath() {
        return this.internalPath;
    }

    /* renamed from: w */
    public final void m13483w(C21063i rect) {
        if (Float.isNaN(rect.m61930o()) || Float.isNaN(rect.m61933r()) || Float.isNaN(rect.m61931p()) || Float.isNaN(rect.m61924i())) {
            C3213q.m13540d("Invalid rectangle, make sure no value is NaN");
        }
    }

    public C3193l(@NotNull Path path) {
        this.internalPath = path;
    }

    public /* synthetic */ C3193l(Path path, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new Path() : path);
    }
}
