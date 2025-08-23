package androidx.compose.p019ui.platform;

import android.graphics.Outline;
import androidx.compose.p019ui.graphics.AbstractC3179h1;
import androidx.compose.p019ui.graphics.C3193l;
import androidx.compose.p019ui.graphics.C3213q;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21055a;
import p165d1.C21056b;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21063i;
import p165d1.C21065k;
import p165d1.C21066l;
import p165d1.C21067m;
import p165d1.C21068n;

/* compiled from: OutlineResolver.android.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\"\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\r\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u0017\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J0\u0010'\u001a\u00020\b*\u0004\u0018\u00010\u001d2\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00103\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00105\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00102R$\u00108\u001a\u00020\b2\u0006\u00106\u001a\u00020\b8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0011\u0010)\u001a\u0004\b/\u00107R\u0016\u00109\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010)R\u0018\u0010:\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u00102R\u0018\u0010<\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010;R\u0016\u0010>\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010=R\u001c\u0010@\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001b\u0010?R\u001c\u0010A\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001f\u0010?R\u0016\u0010C\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010)R\u0018\u0010E\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u00102R\u0018\u0010G\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u00102R\u0013\u0010I\u001a\u0004\u0018\u00010+8F¢\u0006\u0006\u001a\u0004\b,\u0010HR\u0011\u0010J\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b4\u00107R\u0013\u0010L\u001a\u0004\u0018\u00010!8F¢\u0006\u0006\u001a\u0004\b1\u0010K\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006M"}, m122960d2 = {"Landroidx/compose/ui/platform/a2;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/h1;", "outline", "", "alpha", "", "clipToOutline", "elevation", "Ld1/m;", "size", "h", "(Landroidx/compose/ui/graphics/h1;FZFJ)Z", "Ld1/g;", "position", PhoneLaunchActivity.TAG, "(J)Z", "Landroidx/compose/ui/graphics/d0;", "canvas", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/d0;)V", "i", "Ld1/i;", "rect", "k", "(Ld1/i;)V", "Ld1/k;", "roundRect", "l", "(Ld1/k;)V", "Landroidx/compose/ui/graphics/l1;", "composePath", "j", "(Landroidx/compose/ui/graphics/l1;)V", "offset", "radius", "g", "(Ld1/k;JJF)Z", "Z", "isSupportedOutline", "Landroid/graphics/Outline;", "b", "Landroid/graphics/Outline;", "cachedOutline", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/ui/graphics/h1;", "d", "Landroidx/compose/ui/graphics/l1;", "cachedRrectPath", "e", "outlinePath", "<set-?>", "()Z", "cacheIsDirty", "usePathForClip", "tmpPath", "Ld1/k;", "tmpRoundRect", "F", "roundedCornerRadius", "J", "rectTopLeft", "rectSize", "m", "outlineNeeded", "n", "tmpTouchPointPath", "o", "tmpOpPath", "()Landroid/graphics/Outline;", "androidOutline", "outlineClipSupported", "()Landroidx/compose/ui/graphics/l1;", "clipPath", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.platform.a2 */
/* loaded from: classes.dex */
public final class C3439a2 {

    /* renamed from: a, reason: from kotlin metadata */
    public boolean isSupportedOutline = true;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Outline cachedOutline;

    /* renamed from: c, reason: from kotlin metadata */
    public AbstractC3179h1 outline;

    /* renamed from: d, reason: from kotlin metadata */
    public InterfaceC3195l1 cachedRrectPath;

    /* renamed from: e, reason: from kotlin metadata */
    public InterfaceC3195l1 outlinePath;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean cacheIsDirty;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean usePathForClip;

    /* renamed from: h, reason: from kotlin metadata */
    public InterfaceC3195l1 tmpPath;

    /* renamed from: i, reason: from kotlin metadata */
    public C21065k tmpRoundRect;

    /* renamed from: j, reason: from kotlin metadata */
    public float roundedCornerRadius;

    /* renamed from: k, reason: from kotlin metadata */
    public long rectTopLeft;

    /* renamed from: l, reason: from kotlin metadata */
    public long rectSize;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean outlineNeeded;

    /* renamed from: n, reason: from kotlin metadata */
    public InterfaceC3195l1 tmpTouchPointPath;

    /* renamed from: o, reason: from kotlin metadata */
    public InterfaceC3195l1 tmpOpPath;

    public C3439a2() {
        Outline outline = new Outline();
        outline.setAlpha(1.0f);
        this.cachedOutline = outline;
        this.rectTopLeft = C21061g.INSTANCE.m61908c();
        this.rectSize = C21067m.INSTANCE.m61975b();
    }

    /* renamed from: a */
    public final void m14890a(@NotNull InterfaceC3162d0 canvas) {
        InterfaceC3195l1 interfaceC3195l1M14893d = m14893d();
        if (interfaceC3195l1M14893d != null) {
            InterfaceC3162d0.m13260o(canvas, interfaceC3195l1M14893d, 0, 2, null);
            return;
        }
        float f14 = this.roundedCornerRadius;
        if (f14 <= 0.0f) {
            InterfaceC3162d0.m13262s(canvas, C21061g.m61896m(this.rectTopLeft), C21061g.m61897n(this.rectTopLeft), C21061g.m61896m(this.rectTopLeft) + C21067m.m61968i(this.rectSize), C21061g.m61897n(this.rectTopLeft) + C21067m.m61966g(this.rectSize), 0, 16, null);
            return;
        }
        InterfaceC3195l1 interfaceC3195l1M13537a = this.tmpPath;
        C21065k c21065k = this.tmpRoundRect;
        if (interfaceC3195l1M13537a == null || !m14896g(c21065k, this.rectTopLeft, this.rectSize, f14)) {
            C21065k c21065kM61957c = C21066l.m61957c(C21061g.m61896m(this.rectTopLeft), C21061g.m61897n(this.rectTopLeft), C21061g.m61896m(this.rectTopLeft) + C21067m.m61968i(this.rectSize), C21061g.m61897n(this.rectTopLeft) + C21067m.m61966g(this.rectSize), C21056b.m61869b(this.roundedCornerRadius, 0.0f, 2, null));
            if (interfaceC3195l1M13537a == null) {
                interfaceC3195l1M13537a = C3213q.m13537a();
            } else {
                interfaceC3195l1M13537a.reset();
            }
            InterfaceC3195l1.m13487r(interfaceC3195l1M13537a, c21065kM61957c, null, 2, null);
            this.tmpRoundRect = c21065kM61957c;
            this.tmpPath = interfaceC3195l1M13537a;
        }
        InterfaceC3162d0.m13260o(canvas, interfaceC3195l1M13537a, 0, 2, null);
    }

    /* renamed from: b */
    public final Outline m14891b() {
        m14898i();
        if (this.outlineNeeded && this.isSupportedOutline) {
            return this.cachedOutline;
        }
        return null;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getCacheIsDirty() {
        return this.cacheIsDirty;
    }

    /* renamed from: d */
    public final InterfaceC3195l1 m14893d() {
        m14898i();
        return this.outlinePath;
    }

    /* renamed from: e */
    public final boolean m14894e() {
        return !this.usePathForClip;
    }

    /* renamed from: f */
    public final boolean m14895f(long position) {
        AbstractC3179h1 abstractC3179h1;
        if (this.outlineNeeded && (abstractC3179h1 = this.outline) != null) {
            return C3509o2.m15185b(abstractC3179h1, C21061g.m61896m(position), C21061g.m61897n(position), this.tmpTouchPointPath, this.tmpOpPath);
        }
        return true;
    }

    /* renamed from: g */
    public final boolean m14896g(C21065k c21065k, long j14, long j15, float f14) {
        return c21065k != null && C21066l.m61959e(c21065k) && c21065k.getLeft() == C21061g.m61896m(j14) && c21065k.getTop() == C21061g.m61897n(j14) && c21065k.getRight() == C21061g.m61896m(j14) + C21067m.m61968i(j15) && c21065k.getBottom() == C21061g.m61897n(j14) + C21067m.m61966g(j15) && C21055a.m61862f(c21065k.getTopLeftCornerRadius()) == f14;
    }

    /* renamed from: h */
    public final boolean m14897h(AbstractC3179h1 outline, float alpha, boolean clipToOutline, float elevation, long size) {
        this.cachedOutline.setAlpha(alpha);
        boolean zM123810e = Intrinsics.m123810e(this.outline, outline);
        boolean z14 = !zM123810e;
        if (!zM123810e) {
            this.outline = outline;
            this.cacheIsDirty = true;
        }
        this.rectSize = size;
        boolean z15 = outline != null && (clipToOutline || elevation > 0.0f);
        if (this.outlineNeeded != z15) {
            this.outlineNeeded = z15;
            this.cacheIsDirty = true;
        }
        return z14;
    }

    /* renamed from: i */
    public final void m14898i() {
        if (this.cacheIsDirty) {
            this.rectTopLeft = C21061g.INSTANCE.m61908c();
            this.roundedCornerRadius = 0.0f;
            this.outlinePath = null;
            this.cacheIsDirty = false;
            this.usePathForClip = false;
            AbstractC3179h1 abstractC3179h1 = this.outline;
            if (abstractC3179h1 == null || !this.outlineNeeded || C21067m.m61968i(this.rectSize) <= 0.0f || C21067m.m61966g(this.rectSize) <= 0.0f) {
                this.cachedOutline.setEmpty();
                return;
            }
            this.isSupportedOutline = true;
            if (abstractC3179h1 instanceof AbstractC3179h1.b) {
                m14900k(((AbstractC3179h1.b) abstractC3179h1).m13349b());
            } else if (abstractC3179h1 instanceof AbstractC3179h1.c) {
                m14901l(((AbstractC3179h1.c) abstractC3179h1).getRoundRect());
            } else if (abstractC3179h1 instanceof AbstractC3179h1.a) {
                m14899j(((AbstractC3179h1.a) abstractC3179h1).getPath());
            }
        }
    }

    /* renamed from: j */
    public final void m14899j(InterfaceC3195l1 composePath) {
        Outline outline = this.cachedOutline;
        if (!(composePath instanceof C3193l)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        outline.setConvexPath(((C3193l) composePath).getInternalPath());
        this.usePathForClip = !this.cachedOutline.canClip();
        this.outlinePath = composePath;
    }

    /* renamed from: k */
    public final void m14900k(C21063i rect) {
        this.rectTopLeft = C21062h.m61909a(rect.m61930o(), rect.m61933r());
        this.rectSize = C21068n.m61976a(rect.m61937v(), rect.m61929n());
        this.cachedOutline.setRect(Math.round(rect.m61930o()), Math.round(rect.m61933r()), Math.round(rect.m61931p()), Math.round(rect.m61924i()));
    }

    /* renamed from: l */
    public final void m14901l(C21065k roundRect) {
        float fM61862f = C21055a.m61862f(roundRect.getTopLeftCornerRadius());
        this.rectTopLeft = C21062h.m61909a(roundRect.getLeft(), roundRect.getTop());
        this.rectSize = C21068n.m61976a(roundRect.m61954j(), roundRect.m61948d());
        if (C21066l.m61959e(roundRect)) {
            this.cachedOutline.setRoundRect(Math.round(roundRect.getLeft()), Math.round(roundRect.getTop()), Math.round(roundRect.getRight()), Math.round(roundRect.getBottom()), fM61862f);
            this.roundedCornerRadius = fM61862f;
            return;
        }
        InterfaceC3195l1 interfaceC3195l1M13537a = this.cachedRrectPath;
        if (interfaceC3195l1M13537a == null) {
            interfaceC3195l1M13537a = C3213q.m13537a();
            this.cachedRrectPath = interfaceC3195l1M13537a;
        }
        interfaceC3195l1M13537a.reset();
        InterfaceC3195l1.m13487r(interfaceC3195l1M13537a, roundRect, null, 2, null);
        m14899j(interfaceC3195l1M13537a);
    }
}
