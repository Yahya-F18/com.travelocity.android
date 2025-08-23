package androidx.compose.p019ui.graphics;

import androidx.compose.p019ui.graphics.AbstractC3179h1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21055a;
import p165d1.C21056b;
import p165d1.C21062h;
import p165d1.C21063i;
import p165d1.C21065k;
import p165d1.C21068n;
import p226f1.AbstractC26245g;
import p226f1.C26248j;
import p226f1.InterfaceC26244f;

/* compiled from: Outline.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001aN\u0010\u0011\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001aN\u0010\u0015\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0003\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0019\u001a\u00020\u0018*\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001a\u001a\u0013\u0010\u001e\u001a\u00020\u0018*\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0013\u0010 \u001a\u00020\u001b*\u00020\u001dH\u0002¢\u0006\u0004\b \u0010\u001f\u001a!\u0010$\u001a\u00020\u0003*\u00020!2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006&"}, m122960d2 = {"Landroidx/compose/ui/graphics/l1;", "Landroidx/compose/ui/graphics/h1;", "outline", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/l1;Landroidx/compose/ui/graphics/h1;)V", "Lf1/f;", "Landroidx/compose/ui/graphics/Color;", "color", "", "alpha", "Lf1/g;", "style", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "Landroidx/compose/ui/graphics/w;", "blendMode", "e", "(Lf1/f;Landroidx/compose/ui/graphics/h1;JFLf1/g;Landroidx/compose/ui/graphics/j0;I)V", "Landroidx/compose/ui/graphics/b0;", "brush", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lf1/f;Landroidx/compose/ui/graphics/h1;Landroidx/compose/ui/graphics/b0;FLf1/g;Landroidx/compose/ui/graphics/j0;I)V", "Ld1/i;", "Ld1/g;", "i", "(Ld1/i;)J", "Ld1/m;", "g", "Ld1/k;", "j", "(Ld1/k;)J", "h", "Landroidx/compose/ui/graphics/d0;", "Landroidx/compose/ui/graphics/j1;", "paint", "b", "(Landroidx/compose/ui/graphics/d0;Landroidx/compose/ui/graphics/h1;Landroidx/compose/ui/graphics/j1;)V", "ui-graphics_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.graphics.i1 */
/* loaded from: classes.dex */
public final class C3183i1 {
    /* renamed from: a */
    public static final void m13370a(@NotNull InterfaceC3195l1 interfaceC3195l1, @NotNull AbstractC3179h1 abstractC3179h1) {
        if (abstractC3179h1 instanceof AbstractC3179h1.b) {
            InterfaceC3195l1.m13485h(interfaceC3195l1, ((AbstractC3179h1.b) abstractC3179h1).m13349b(), null, 2, null);
        } else if (abstractC3179h1 instanceof AbstractC3179h1.c) {
            InterfaceC3195l1.m13487r(interfaceC3195l1, ((AbstractC3179h1.c) abstractC3179h1).getRoundRect(), null, 2, null);
        } else {
            if (!(abstractC3179h1 instanceof AbstractC3179h1.a)) {
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC3195l1.m13486l(interfaceC3195l1, ((AbstractC3179h1.a) abstractC3179h1).getPath(), 0L, 2, null);
        }
    }

    /* renamed from: b */
    public static final void m13371b(@NotNull InterfaceC3162d0 interfaceC3162d0, @NotNull AbstractC3179h1 abstractC3179h1, @NotNull InterfaceC3187j1 interfaceC3187j1) {
        if (abstractC3179h1 instanceof AbstractC3179h1.b) {
            interfaceC3162d0.m13263j(((AbstractC3179h1.b) abstractC3179h1).m13349b(), interfaceC3187j1);
            return;
        }
        if (!(abstractC3179h1 instanceof AbstractC3179h1.c)) {
            if (!(abstractC3179h1 instanceof AbstractC3179h1.a)) {
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3162d0.mo13213x(((AbstractC3179h1.a) abstractC3179h1).getPath(), interfaceC3187j1);
        } else {
            AbstractC3179h1.c cVar = (AbstractC3179h1.c) abstractC3179h1;
            InterfaceC3195l1 roundRectPath = cVar.getRoundRectPath();
            if (roundRectPath != null) {
                interfaceC3162d0.mo13213x(roundRectPath, interfaceC3187j1);
            } else {
                interfaceC3162d0.mo13215z(cVar.getRoundRect().getLeft(), cVar.getRoundRect().getTop(), cVar.getRoundRect().getRight(), cVar.getRoundRect().getBottom(), C21055a.m61862f(cVar.getRoundRect().getBottomLeftCornerRadius()), C21055a.m61863g(cVar.getRoundRect().getBottomLeftCornerRadius()), interfaceC3187j1);
            }
        }
    }

    /* renamed from: c */
    public static final void m13372c(@NotNull InterfaceC26244f interfaceC26244f, @NotNull AbstractC3179h1 abstractC3179h1, @NotNull AbstractC3154b0 abstractC3154b0, float f14, @NotNull AbstractC26245g abstractC26245g, C3186j0 c3186j0, int i14) {
        if (abstractC3179h1 instanceof AbstractC3179h1.b) {
            C21063i c21063iM13349b = ((AbstractC3179h1.b) abstractC3179h1).m13349b();
            interfaceC26244f.mo77830f0(abstractC3154b0, m13378i(c21063iM13349b), m13376g(c21063iM13349b), f14, abstractC26245g, c3186j0, i14);
            return;
        }
        if (!(abstractC3179h1 instanceof AbstractC3179h1.c)) {
            if (!(abstractC3179h1 instanceof AbstractC3179h1.a)) {
                throw new NoWhenBranchMatchedException();
            }
            interfaceC26244f.mo77825T(((AbstractC3179h1.a) abstractC3179h1).getPath(), abstractC3154b0, f14, abstractC26245g, c3186j0, i14);
            return;
        }
        AbstractC3179h1.c cVar = (AbstractC3179h1.c) abstractC3179h1;
        InterfaceC3195l1 roundRectPath = cVar.getRoundRectPath();
        if (roundRectPath != null) {
            interfaceC26244f.mo77825T(roundRectPath, abstractC3154b0, f14, abstractC26245g, c3186j0, i14);
            return;
        }
        C21065k roundRect = cVar.getRoundRect();
        interfaceC26244f.mo77840u1(abstractC3154b0, m13379j(roundRect), m13377h(roundRect), C21056b.m61869b(C21055a.m61862f(roundRect.getBottomLeftCornerRadius()), 0.0f, 2, null), f14, abstractC26245g, c3186j0, i14);
    }

    /* renamed from: d */
    public static /* synthetic */ void m13373d(InterfaceC26244f interfaceC26244f, AbstractC3179h1 abstractC3179h1, AbstractC3154b0 abstractC3154b0, float f14, AbstractC26245g abstractC26245g, C3186j0 c3186j0, int i14, int i15, Object obj) {
        if ((i15 & 4) != 0) {
            f14 = 1.0f;
        }
        float f15 = f14;
        if ((i15 & 8) != 0) {
            abstractC26245g = C26248j.f95199a;
        }
        AbstractC26245g abstractC26245g2 = abstractC26245g;
        if ((i15 & 16) != 0) {
            c3186j0 = null;
        }
        C3186j0 c3186j02 = c3186j0;
        if ((i15 & 32) != 0) {
            i14 = InterfaceC26244f.INSTANCE.m77896a();
        }
        m13372c(interfaceC26244f, abstractC3179h1, abstractC3154b0, f15, abstractC26245g2, c3186j02, i14);
    }

    /* renamed from: e */
    public static final void m13374e(@NotNull InterfaceC26244f interfaceC26244f, @NotNull AbstractC3179h1 abstractC3179h1, long j14, float f14, @NotNull AbstractC26245g abstractC26245g, C3186j0 c3186j0, int i14) {
        if (abstractC3179h1 instanceof AbstractC3179h1.b) {
            C21063i c21063iM13349b = ((AbstractC3179h1.b) abstractC3179h1).m13349b();
            interfaceC26244f.mo77832g1(j14, m13378i(c21063iM13349b), m13376g(c21063iM13349b), f14, abstractC26245g, c3186j0, i14);
            return;
        }
        if (!(abstractC3179h1 instanceof AbstractC3179h1.c)) {
            if (!(abstractC3179h1 instanceof AbstractC3179h1.a)) {
                throw new NoWhenBranchMatchedException();
            }
            interfaceC26244f.mo77835j0(((AbstractC3179h1.a) abstractC3179h1).getPath(), j14, f14, abstractC26245g, c3186j0, i14);
            return;
        }
        AbstractC3179h1.c cVar = (AbstractC3179h1.c) abstractC3179h1;
        InterfaceC3195l1 roundRectPath = cVar.getRoundRectPath();
        if (roundRectPath != null) {
            interfaceC26244f.mo77835j0(roundRectPath, j14, f14, abstractC26245g, c3186j0, i14);
            return;
        }
        C21065k roundRect = cVar.getRoundRect();
        interfaceC26244f.mo77829e0(j14, m13379j(roundRect), m13377h(roundRect), C21056b.m61869b(C21055a.m61862f(roundRect.getBottomLeftCornerRadius()), 0.0f, 2, null), abstractC26245g, f14, c3186j0, i14);
    }

    /* renamed from: f */
    public static /* synthetic */ void m13375f(InterfaceC26244f interfaceC26244f, AbstractC3179h1 abstractC3179h1, long j14, float f14, AbstractC26245g abstractC26245g, C3186j0 c3186j0, int i14, int i15, Object obj) {
        if ((i15 & 4) != 0) {
            f14 = 1.0f;
        }
        float f15 = f14;
        if ((i15 & 8) != 0) {
            abstractC26245g = C26248j.f95199a;
        }
        AbstractC26245g abstractC26245g2 = abstractC26245g;
        if ((i15 & 16) != 0) {
            c3186j0 = null;
        }
        m13374e(interfaceC26244f, abstractC3179h1, j14, f15, abstractC26245g2, c3186j0, (i15 & 32) != 0 ? InterfaceC26244f.INSTANCE.m77896a() : i14);
    }

    /* renamed from: g */
    public static final long m13376g(C21063i c21063i) {
        return C21068n.m61976a(c21063i.m61937v(), c21063i.m61929n());
    }

    /* renamed from: h */
    public static final long m13377h(C21065k c21065k) {
        return C21068n.m61976a(c21065k.m61954j(), c21065k.m61948d());
    }

    /* renamed from: i */
    public static final long m13378i(C21063i c21063i) {
        return C21062h.m61909a(c21063i.m61930o(), c21063i.m61933r());
    }

    /* renamed from: j */
    public static final long m13379j(C21065k c21065k) {
        return C21062h.m61909a(c21065k.getLeft(), c21065k.getTop());
    }
}
