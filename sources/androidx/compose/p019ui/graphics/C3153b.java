package androidx.compose.p019ui.graphics;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import androidx.compose.p019ui.graphics.C3215q1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21063i;
import p396l2.C42765n;
import p396l2.C42769r;

/* compiled from: AndroidCanvas.android.kt */
@Metadata(m122959d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u000e\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u001f\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u001aJ\u0017\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\t2\u0006\u0010\"\u001a\u00020!H\u0016ø\u0001\u0000¢\u0006\u0004\b#\u0010$J:\u0010+\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u00162\u0006\u0010*\u001a\u00020)H\u0016ø\u0001\u0000¢\u0006\u0004\b+\u0010,J\"\u0010/\u001a\u00020\t2\u0006\u0010.\u001a\u00020-2\u0006\u0010*\u001a\u00020)H\u0016ø\u0001\u0000¢\u0006\u0004\b/\u00100J\u0014\u00102\u001a\u000201*\u00020)ø\u0001\u0000¢\u0006\u0004\b2\u00103J*\u00106\u001a\u00020\t2\u0006\u00104\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b6\u00107J7\u00108\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b8\u00109JG\u0010<\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u00162\u0006\u0010:\u001a\u00020\u00162\u0006\u0010;\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b<\u0010=J*\u0010@\u001a\u00020\t2\u0006\u0010>\u001a\u00020\u00052\u0006\u0010?\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b@\u0010AJO\u0010F\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u00162\u0006\u0010B\u001a\u00020\u00162\u0006\u0010C\u001a\u00020\u00162\u0006\u0010E\u001a\u00020D2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\bF\u0010GJ\u001f\u0010H\u001a\u00020\t2\u0006\u0010.\u001a\u00020-2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\bH\u0010IJ*\u0010M\u001a\u00020\t2\u0006\u0010K\u001a\u00020J2\u0006\u0010L\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\bM\u0010NJB\u0010U\u001a\u00020\t2\u0006\u0010K\u001a\u00020J2\u0006\u0010P\u001a\u00020O2\u0006\u0010R\u001a\u00020Q2\u0006\u0010S\u001a\u00020O2\u0006\u0010T\u001a\u00020Q2\u0006\u0010\b\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\bU\u0010VJ0\u0010Y\u001a\u00020\t2\u0006\u0010X\u001a\u00020W2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020\tH\u0016¢\u0006\u0004\b[\u0010\u0003J\u000f\u0010\\\u001a\u00020\tH\u0016¢\u0006\u0004\b\\\u0010\u0003R,\u0010e\u001a\u00060]j\u0002`^8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b+\u0010_\u0012\u0004\bd\u0010\u0003\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u0018\u0010h\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010gR\u0018\u0010i\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010g\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006j"}, m122960d2 = {"Landroidx/compose/ui/graphics/b;", "Landroidx/compose/ui/graphics/d0;", "<init>", "()V", "", "Ld1/g;", "points", "Landroidx/compose/ui/graphics/j1;", "paint", "", "A", "(Ljava/util/List;Landroidx/compose/ui/graphics/j1;)V", "", "stepBy", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;Landroidx/compose/ui/graphics/j1;I)V", Defaults.ABLY_VERSION_PARAM, "n", "Ld1/i;", "bounds", "h", "(Ld1/i;Landroidx/compose/ui/graphics/j1;)V", "", "dx", "dy", "b", "(FF)V", "sx", "sy", "k", "degrees", "u", "(F)V", "Landroidx/compose/ui/graphics/f1;", "matrix", "w", "([F)V", "left", "top", "right", "bottom", "Landroidx/compose/ui/graphics/i0;", "clipOp", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FFFFI)V", "Landroidx/compose/ui/graphics/l1;", "path", "d", "(Landroidx/compose/ui/graphics/l1;I)V", "Landroid/graphics/Region$Op;", "D", "(I)Landroid/graphics/Region$Op;", "p1", "p2", "t", "(JJLandroidx/compose/ui/graphics/j1;)V", "l", "(FFFFLandroidx/compose/ui/graphics/j1;)V", "radiusX", "radiusY", "z", "(FFFFFFLandroidx/compose/ui/graphics/j1;)V", "center", "radius", "y", "(JFLandroidx/compose/ui/graphics/j1;)V", "startAngle", "sweepAngle", "", "useCenter", "g", "(FFFFFFZLandroidx/compose/ui/graphics/j1;)V", "x", "(Landroidx/compose/ui/graphics/l1;Landroidx/compose/ui/graphics/j1;)V", "Landroidx/compose/ui/graphics/b1;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "topLeftOffset", "m", "(Landroidx/compose/ui/graphics/b1;JLandroidx/compose/ui/graphics/j1;)V", "Ll2/n;", "srcOffset", "Ll2/r;", "srcSize", "dstOffset", "dstSize", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/graphics/b1;JJJJLandroidx/compose/ui/graphics/j1;)V", "Landroidx/compose/ui/graphics/q1;", "pointMode", "e", "(ILjava/util/List;Landroidx/compose/ui/graphics/j1;)V", "q", "i", "Landroid/graphics/Canvas;", "Landroidx/compose/ui/graphics/NativeCanvas;", "Landroid/graphics/Canvas;", "B", "()Landroid/graphics/Canvas;", "C", "(Landroid/graphics/Canvas;)V", "getInternalCanvas$annotations", "internalCanvas", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "srcRect", "dstRect", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@PublishedApi
@SourceDebugExtension
/* renamed from: androidx.compose.ui.graphics.b */
/* loaded from: classes.dex */
public final class C3153b implements InterfaceC3162d0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public Canvas internalCanvas = C3157c.f18095a;

    /* renamed from: b, reason: from kotlin metadata */
    public Rect srcRect;

    /* renamed from: c, reason: from kotlin metadata */
    public Rect dstRect;

    /* renamed from: A */
    public final void m13191A(List<C21061g> points, InterfaceC3187j1 paint) {
        int size = points.size();
        for (int i14 = 0; i14 < size; i14++) {
            long packedValue = points.get(i14).getPackedValue();
            this.internalCanvas.drawPoint(C21061g.m61896m(packedValue), C21061g.m61897n(packedValue), paint.mo13409v());
        }
    }

    @NotNull
    /* renamed from: B, reason: from getter */
    public final Canvas getInternalCanvas() {
        return this.internalCanvas;
    }

    /* renamed from: C */
    public final void m13193C(@NotNull Canvas canvas) {
        this.internalCanvas = canvas;
    }

    @NotNull
    /* renamed from: D */
    public final Region.Op m13194D(int i14) {
        return C3182i0.m13367d(i14, C3182i0.INSTANCE.m13368a()) ? Region.Op.DIFFERENCE : Region.Op.INTERSECT;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: a */
    public void mo13195a(float left, float top, float right, float bottom, int clipOp) {
        this.internalCanvas.clipRect(left, top, right, bottom, m13194D(clipOp));
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: b */
    public void mo13196b(float dx4, float dy3) {
        this.internalCanvas.translate(dx4, dy3);
    }

    /* renamed from: c */
    public final void m13197c(List<C21061g> points, InterfaceC3187j1 paint, int stepBy) {
        if (points.size() >= 2) {
            Paint paintMo13409v = paint.mo13409v();
            int i14 = 0;
            while (i14 < points.size() - 1) {
                long packedValue = points.get(i14).getPackedValue();
                long packedValue2 = points.get(i14 + 1).getPackedValue();
                this.internalCanvas.drawLine(C21061g.m61896m(packedValue), C21061g.m61897n(packedValue), C21061g.m61896m(packedValue2), C21061g.m61897n(packedValue2), paintMo13409v);
                i14 += stepBy;
            }
        }
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: d */
    public void mo13198d(@NotNull InterfaceC3195l1 path, int clipOp) {
        Canvas canvas = this.internalCanvas;
        if (!(path instanceof C3193l)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(((C3193l) path).getInternalPath(), m13194D(clipOp));
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: e */
    public void mo13199e(int pointMode, @NotNull List<C21061g> points, @NotNull InterfaceC3187j1 paint) {
        C3215q1.Companion companion = C3215q1.INSTANCE;
        if (C3215q1.m13547e(pointMode, companion.m13548a())) {
            m13197c(points, paint, 2);
        } else if (C3215q1.m13547e(pointMode, companion.m13550c())) {
            m13197c(points, paint, 1);
        } else if (C3215q1.m13547e(pointMode, companion.m13549b())) {
            m13191A(points, paint);
        }
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: f */
    public void mo13200f(@NotNull InterfaceC3155b1 image, long srcOffset, long srcSize, long dstOffset, long dstSize, @NotNull InterfaceC3187j1 paint) {
        if (this.srcRect == null) {
            this.srcRect = new Rect();
            this.dstRect = new Rect();
        }
        Canvas canvas = this.internalCanvas;
        Bitmap bitmapM13342b = C3177h.m13342b(image);
        Rect rect = this.srcRect;
        Intrinsics.m123812g(rect);
        rect.left = C42765n.m134810j(srcOffset);
        rect.top = C42765n.m134811k(srcOffset);
        rect.right = C42765n.m134810j(srcOffset) + C42769r.m134846g(srcSize);
        rect.bottom = C42765n.m134811k(srcOffset) + C42769r.m134845f(srcSize);
        Unit unit = Unit.f159932a;
        Rect rect2 = this.dstRect;
        Intrinsics.m123812g(rect2);
        rect2.left = C42765n.m134810j(dstOffset);
        rect2.top = C42765n.m134811k(dstOffset);
        rect2.right = C42765n.m134810j(dstOffset) + C42769r.m134846g(dstSize);
        rect2.bottom = C42765n.m134811k(dstOffset) + C42769r.m134845f(dstSize);
        canvas.drawBitmap(bitmapM13342b, rect, rect2, paint.mo13409v());
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: g */
    public void mo13201g(float left, float top, float right, float bottom, float startAngle, float sweepAngle, boolean useCenter, @NotNull InterfaceC3187j1 paint) {
        this.internalCanvas.drawArc(left, top, right, bottom, startAngle, sweepAngle, useCenter, paint.mo13409v());
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: h */
    public void mo13202h(@NotNull C21063i bounds, @NotNull InterfaceC3187j1 paint) {
        this.internalCanvas.saveLayer(bounds.m61930o(), bounds.m61933r(), bounds.m61931p(), bounds.m61924i(), paint.mo13409v(), 31);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: i */
    public void mo13203i() {
        C3174g0.f18118a.m13299a(this.internalCanvas, false);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: k */
    public void mo13204k(float sx4, float sy3) {
        this.internalCanvas.scale(sx4, sy3);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: l */
    public void mo13205l(float left, float top, float right, float bottom, @NotNull InterfaceC3187j1 paint) {
        this.internalCanvas.drawRect(left, top, right, bottom, paint.mo13409v());
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: m */
    public void mo13206m(@NotNull InterfaceC3155b1 image, long topLeftOffset, @NotNull InterfaceC3187j1 paint) {
        this.internalCanvas.drawBitmap(C3177h.m13342b(image), C21061g.m61896m(topLeftOffset), C21061g.m61897n(topLeftOffset), paint.mo13409v());
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: n */
    public void mo13207n() {
        this.internalCanvas.restore();
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: q */
    public void mo13208q() {
        C3174g0.f18118a.m13299a(this.internalCanvas, true);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: t */
    public void mo13209t(long p14, long p24, @NotNull InterfaceC3187j1 paint) {
        this.internalCanvas.drawLine(C21061g.m61896m(p14), C21061g.m61897n(p14), C21061g.m61896m(p24), C21061g.m61897n(p24), paint.mo13409v());
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: u */
    public void mo13210u(float degrees) {
        this.internalCanvas.rotate(degrees);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: v */
    public void mo13211v() {
        this.internalCanvas.save();
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: w */
    public void mo13212w(@NotNull float[] matrix) {
        if (C3175g1.m13302c(matrix)) {
            return;
        }
        Matrix matrix2 = new Matrix();
        C3181i.m13362a(matrix2, matrix);
        this.internalCanvas.concat(matrix2);
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: x */
    public void mo13213x(@NotNull InterfaceC3195l1 path, @NotNull InterfaceC3187j1 paint) {
        Canvas canvas = this.internalCanvas;
        if (!(path instanceof C3193l)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((C3193l) path).getInternalPath(), paint.mo13409v());
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: y */
    public void mo13214y(long center, float radius, @NotNull InterfaceC3187j1 paint) {
        this.internalCanvas.drawCircle(C21061g.m61896m(center), C21061g.m61897n(center), radius, paint.mo13409v());
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: z */
    public void mo13215z(float left, float top, float right, float bottom, float radiusX, float radiusY, @NotNull InterfaceC3187j1 paint) {
        this.internalCanvas.drawRoundRect(left, top, right, bottom, radiusX, radiusY, paint.mo13409v());
    }
}
