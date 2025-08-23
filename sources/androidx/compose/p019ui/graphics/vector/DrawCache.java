package androidx.compose.p019ui.graphics.vector;

import androidx.compose.p019ui.graphics.C3159c1;
import androidx.compose.p019ui.graphics.C3163d1;
import androidx.compose.p019ui.graphics.C3170f0;
import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.graphics.C3237w;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3155b1;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p226f1.C26239a;
import p226f1.InterfaceC26244f;
import p396l2.C42769r;
import p396l2.C42770s;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p461o1.C56809a;

/* compiled from: DrawCache.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u001bR*\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b#\u0010\u0003\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010%R\u0018\u0010(\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010'R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010)R\u001c\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001f\u0010*R\u001c\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00061"}, m122960d2 = {"Landroidx/compose/ui/graphics/vector/DrawCache;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/c1;", "config", "Ll2/r;", "size", "Ll2/d;", "density", "Ll2/t;", "layoutDirection", "Lkotlin/Function1;", "Lf1/f;", "", "Lkotlin/ExtensionFunctionType;", "block", "b", "(IJLl2/d;Ll2/t;Lkotlin/jvm/functions/Function1;)V", "target", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lf1/f;FLandroidx/compose/ui/graphics/j0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf1/f;)V", "Landroidx/compose/ui/graphics/b1;", "mCachedImage", "Landroidx/compose/ui/graphics/b1;", "d", "()Landroidx/compose/ui/graphics/b1;", "setMCachedImage", "(Landroidx/compose/ui/graphics/b1;)V", "getMCachedImage$annotations", "Landroidx/compose/ui/graphics/d0;", "Landroidx/compose/ui/graphics/d0;", "cachedCanvas", "Ll2/d;", "scopeDensity", "Ll2/t;", "J", "e", "I", "Lf1/a;", PhoneLaunchActivity.TAG, "Lf1/a;", "cacheScope", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class DrawCache {

    /* renamed from: a, reason: from kotlin metadata */
    public InterfaceC3162d0 cachedCanvas;

    /* renamed from: b, reason: from kotlin metadata */
    public InterfaceC42755d scopeDensity;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public EnumC42771t layoutDirection = EnumC42771t.Ltr;

    /* renamed from: d, reason: from kotlin metadata */
    public long size = C42769r.INSTANCE.m134850a();

    /* renamed from: e, reason: from kotlin metadata */
    public int config = C3159c1.INSTANCE.m13248b();

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C26239a cacheScope = new C26239a();
    private InterfaceC3155b1 mCachedImage;

    /* renamed from: a */
    public final void m13612a(InterfaceC26244f interfaceC26244f) {
        InterfaceC26244f.m77888i1(interfaceC26244f, Color.INSTANCE.m13131a(), 0L, 0L, 0.0f, null, null, C3237w.INSTANCE.m13726a(), 62, null);
    }

    /* renamed from: b */
    public final void m13613b(int config, long size, @NotNull InterfaceC42755d density, @NotNull EnumC42771t layoutDirection, @NotNull Function1<? super InterfaceC26244f, Unit> block) {
        this.scopeDensity = density;
        this.layoutDirection = layoutDirection;
        InterfaceC3155b1 interfaceC3155b1M13266b = this.mCachedImage;
        InterfaceC3162d0 interfaceC3162d0M13279a = this.cachedCanvas;
        if (interfaceC3155b1M13266b == null || interfaceC3162d0M13279a == null || C42769r.m134846g(size) > interfaceC3155b1M13266b.getWidth() || C42769r.m134845f(size) > interfaceC3155b1M13266b.getHeight() || !C3159c1.m13243i(this.config, config)) {
            interfaceC3155b1M13266b = C3163d1.m13266b(C42769r.m134846g(size), C42769r.m134845f(size), config, false, null, 24, null);
            interfaceC3162d0M13279a = C3170f0.m13279a(interfaceC3155b1M13266b);
            this.mCachedImage = interfaceC3155b1M13266b;
            this.cachedCanvas = interfaceC3162d0M13279a;
            this.config = config;
        }
        this.size = size;
        C26239a c26239a = this.cacheScope;
        long jM134855e = C42770s.m134855e(size);
        C26239a.DrawParams drawParams = c26239a.getDrawParams();
        InterfaceC42755d density2 = drawParams.getDensity();
        EnumC42771t layoutDirection2 = drawParams.getLayoutDirection();
        InterfaceC3162d0 canvas = drawParams.getCanvas();
        long size2 = drawParams.getSize();
        C26239a.DrawParams drawParams2 = c26239a.getDrawParams();
        drawParams2.m77853j(density);
        drawParams2.m77854k(layoutDirection);
        drawParams2.m77852i(interfaceC3162d0M13279a);
        drawParams2.m77855l(jM134855e);
        interfaceC3162d0M13279a.mo13211v();
        m13612a(c26239a);
        block.invoke(c26239a);
        interfaceC3162d0M13279a.mo13207n();
        C26239a.DrawParams drawParams3 = c26239a.getDrawParams();
        drawParams3.m77853j(density2);
        drawParams3.m77854k(layoutDirection2);
        drawParams3.m77852i(canvas);
        drawParams3.m77855l(size2);
        interfaceC3155b1M13266b.mo13104a();
    }

    /* renamed from: c */
    public final void m13614c(@NotNull InterfaceC26244f target, float alpha, C3186j0 colorFilter) {
        InterfaceC3155b1 interfaceC3155b1 = this.mCachedImage;
        if (!(interfaceC3155b1 != null)) {
            C56809a.m177183b("drawCachedImage must be invoked first before attempting to draw the result into another destination");
        }
        InterfaceC26244f.m77885V(target, interfaceC3155b1, 0L, this.size, 0L, 0L, alpha, null, colorFilter, 0, 0, 858, null);
    }

    /* renamed from: d, reason: from getter */
    public final InterfaceC3155b1 getMCachedImage() {
        return this.mCachedImage;
    }
}
