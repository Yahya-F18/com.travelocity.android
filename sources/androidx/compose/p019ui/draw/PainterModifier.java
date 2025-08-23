package androidx.compose.p019ui.draw;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3316i1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3323l;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3338r;
import androidx.compose.p019ui.layout.InterfaceC3340s;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p165d1.C21068n;
import p226f1.InterfaceC26241c;
import p275h1.AbstractC31158c;
import p396l2.C42753b;
import p396l2.C42754c;
import p396l2.C42765n;
import p396l2.C42770s;
import p501p1.InterfaceC59290o;
import p501p1.InterfaceC59308x;

/* compiled from: PainterModifier.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b0\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BA\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J&\u0010\u001a\u001a\u00020\u0017*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001f\u001a\u00020\u001d*\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J#\u0010!\u001a\u00020\u001d*\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b!\u0010 J#\u0010#\u001a\u00020\u001d*\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u001dH\u0016¢\u0006\u0004\b#\u0010 J#\u0010$\u001a\u00020\u001d*\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u001dH\u0016¢\u0006\u0004\b$\u0010 J\u0013\u0010'\u001a\u00020&*\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u001a\u0010.\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0002ø\u0001\u0000¢\u0006\u0004\b.\u0010/J\u001a\u00100\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0002ø\u0001\u0000¢\u0006\u0004\b0\u0010/J\u0016\u00101\u001a\u00020\u0006*\u00020,H\u0002ø\u0001\u0000¢\u0006\u0004\b1\u00102J\u0016\u00103\u001a\u00020\u0006*\u00020,H\u0002ø\u0001\u0000¢\u0006\u0004\b3\u00102R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u0014\u0010Y\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bX\u0010=R\u0014\u0010[\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010=\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\\"}, m122960d2 = {"Landroidx/compose/ui/draw/o;", "Lp1/x;", "Landroidx/compose/ui/Modifier$a;", "Lp1/o;", "Lh1/c;", PlaceTypes.PAINTER, "", "sizeToIntrinsics", "Landroidx/compose/ui/c;", "alignment", "Landroidx/compose/ui/layout/l;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "<init>", "(Lh1/c;ZLandroidx/compose/ui/c;Landroidx/compose/ui/layout/l;FLandroidx/compose/ui/graphics/j0;)V", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "Landroidx/compose/ui/layout/s;", "Landroidx/compose/ui/layout/r;", "", OTUXParamsKeys.OT_UX_HEIGHT, "minIntrinsicWidth", "(Landroidx/compose/ui/layout/s;Landroidx/compose/ui/layout/r;I)I", "maxIntrinsicWidth", OTUXParamsKeys.OT_UX_WIDTH, "minIntrinsicHeight", "maxIntrinsicHeight", "Lf1/c;", "", "draw", "(Lf1/c;)V", "", "toString", "()Ljava/lang/String;", "Ld1/m;", "dstSize", "H1", "(J)J", "N1", "M1", "(J)Z", "L1", "d", "Lh1/c;", "I1", "()Lh1/c;", "R1", "(Lh1/c;)V", "e", "Z", "J1", "()Z", "S1", "(Z)V", PhoneLaunchActivity.TAG, "Landroidx/compose/ui/c;", "getAlignment", "()Landroidx/compose/ui/c;", "O1", "(Landroidx/compose/ui/c;)V", "g", "Landroidx/compose/ui/layout/l;", "getContentScale", "()Landroidx/compose/ui/layout/l;", "Q1", "(Landroidx/compose/ui/layout/l;)V", "h", "F", "getAlpha", "()F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(F)V", "i", "Landroidx/compose/ui/graphics/j0;", "getColorFilter", "()Landroidx/compose/ui/graphics/j0;", "P1", "(Landroidx/compose/ui/graphics/j0;)V", "getShouldAutoInvalidate", "shouldAutoInvalidate", "K1", "useIntrinsicSize", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.draw.o, reason: from toString */
/* loaded from: classes.dex */
public final class PainterModifier extends Modifier.AbstractC3066a implements InterfaceC59308x, InterfaceC59290o {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public AbstractC31158c painter;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public boolean sizeToIntrinsics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public InterfaceC3070c alignment;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public InterfaceC3323l contentScale;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public float alpha;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public C3186j0 colorFilter;

    /* compiled from: PainterModifier.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.draw.o$a */
    public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f17914d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC3298c1 abstractC3298c1) {
            super(1);
            this.f17914d = abstractC3298c1;
        }

        /* renamed from: a */
        public final void m12867a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a.m14006m(aVar, this.f17914d, 0, 0, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m12867a(aVar);
            return Unit.f159932a;
        }
    }

    public PainterModifier(@NotNull AbstractC31158c abstractC31158c, boolean z14, @NotNull InterfaceC3070c interfaceC3070c, @NotNull InterfaceC3323l interfaceC3323l, float f14, C3186j0 c3186j0) {
        this.painter = abstractC31158c;
        this.sizeToIntrinsics = z14;
        this.alignment = interfaceC3070c;
        this.contentScale = interfaceC3323l;
        this.alpha = f14;
        this.colorFilter = c3186j0;
    }

    /* renamed from: H1 */
    public final long m12854H1(long dstSize) {
        if (!m12857K1()) {
            return dstSize;
        }
        long jM61976a = C21068n.m61976a(!m12859M1(this.painter.getIntrinsicSize()) ? C21067m.m61968i(dstSize) : C21067m.m61968i(this.painter.getIntrinsicSize()), !m12858L1(this.painter.getIntrinsicSize()) ? C21067m.m61966g(dstSize) : C21067m.m61966g(this.painter.getIntrinsicSize()));
        return (C21067m.m61968i(dstSize) == 0.0f || C21067m.m61966g(dstSize) == 0.0f) ? C21067m.INSTANCE.m61975b() : C3316i1.m14086b(jM61976a, this.contentScale.mo14102a(jM61976a, dstSize));
    }

    @NotNull
    /* renamed from: I1, reason: from getter */
    public final AbstractC31158c getPainter() {
        return this.painter;
    }

    /* renamed from: J1, reason: from getter */
    public final boolean getSizeToIntrinsics() {
        return this.sizeToIntrinsics;
    }

    /* renamed from: K1 */
    public final boolean m12857K1() {
        return this.sizeToIntrinsics && this.painter.getIntrinsicSize() != 9205357640488583168L;
    }

    /* renamed from: L1 */
    public final boolean m12858L1(long j14) {
        if (C21067m.m61965f(j14, C21067m.INSTANCE.m61974a())) {
            return false;
        }
        float fM61966g = C21067m.m61966g(j14);
        return (Float.isInfinite(fM61966g) || Float.isNaN(fM61966g)) ? false : true;
    }

    /* renamed from: M1 */
    public final boolean m12859M1(long j14) {
        if (C21067m.m61965f(j14, C21067m.INSTANCE.m61974a())) {
            return false;
        }
        float fM61968i = C21067m.m61968i(j14);
        return (Float.isInfinite(fM61968i) || Float.isNaN(fM61968i)) ? false : true;
    }

    /* renamed from: N1 */
    public final long m12860N1(long constraints) {
        boolean z14 = false;
        boolean z15 = C42753b.m134723h(constraints) && C42753b.m134722g(constraints);
        if (C42753b.m134725j(constraints) && C42753b.m134724i(constraints)) {
            z14 = true;
        }
        if ((!m12857K1() && z15) || z14) {
            return C42753b.m134719d(constraints, C42753b.m134727l(constraints), 0, C42753b.m134726k(constraints), 0, 10, null);
        }
        long jMo13533k = this.painter.getIntrinsicSize();
        long jM12854H1 = m12854H1(C21068n.m61976a(C42754c.m134747i(constraints, m12859M1(jMo13533k) ? Math.round(C21067m.m61968i(jMo13533k)) : C42753b.m134729n(constraints)), C42754c.m134746h(constraints, m12858L1(jMo13533k) ? Math.round(C21067m.m61966g(jMo13533k)) : C42753b.m134728m(constraints))));
        return C42753b.m134719d(constraints, C42754c.m134747i(constraints, Math.round(C21067m.m61968i(jM12854H1))), 0, C42754c.m134746h(constraints, Math.round(C21067m.m61966g(jM12854H1))), 0, 10, null);
    }

    /* renamed from: O1 */
    public final void m12861O1(@NotNull InterfaceC3070c interfaceC3070c) {
        this.alignment = interfaceC3070c;
    }

    /* renamed from: P1 */
    public final void m12862P1(C3186j0 c3186j0) {
        this.colorFilter = c3186j0;
    }

    /* renamed from: Q1 */
    public final void m12863Q1(@NotNull InterfaceC3323l interfaceC3323l) {
        this.contentScale = interfaceC3323l;
    }

    /* renamed from: R1 */
    public final void m12864R1(@NotNull AbstractC31158c abstractC31158c) {
        this.painter = abstractC31158c;
    }

    /* renamed from: S1 */
    public final void m12865S1(boolean z14) {
        this.sizeToIntrinsics = z14;
    }

    /* renamed from: c */
    public final void m12866c(float f14) {
        this.alpha = f14;
    }

    @Override // p501p1.InterfaceC59290o
    public void draw(@NotNull InterfaceC26241c interfaceC26241c) throws Throwable {
        InterfaceC26241c interfaceC26241c2;
        long jMo13533k = this.painter.getIntrinsicSize();
        long jM61976a = C21068n.m61976a(m12859M1(jMo13533k) ? C21067m.m61968i(jMo13533k) : C21067m.m61968i(interfaceC26241c.mo77893d()), m12858L1(jMo13533k) ? C21067m.m61966g(jMo13533k) : C21067m.m61966g(interfaceC26241c.mo77893d()));
        long jM61975b = (C21067m.m61968i(interfaceC26241c.mo77893d()) == 0.0f || C21067m.m61966g(interfaceC26241c.mo77893d()) == 0.0f) ? C21067m.INSTANCE.m61975b() : C3316i1.m14086b(jM61976a, this.contentScale.mo14102a(jM61976a, interfaceC26241c.mo77893d()));
        long jMo12797a = this.alignment.mo12797a(C42770s.m134851a(Math.round(C21067m.m61968i(jM61975b)), Math.round(C21067m.m61966g(jM61975b))), C42770s.m134851a(Math.round(C21067m.m61968i(interfaceC26241c.mo77893d())), Math.round(C21067m.m61966g(interfaceC26241c.mo77893d()))), interfaceC26241c.getLayoutDirection());
        float fM134810j = C42765n.m134810j(jMo12797a);
        float fM134811k = C42765n.m134811k(jMo12797a);
        interfaceC26241c.getDrawContext().getTransform().mo77868b(fM134810j, fM134811k);
        try {
            interfaceC26241c2 = interfaceC26241c;
            try {
                this.painter.m92910j(interfaceC26241c2, jM61975b, this.alpha, this.colorFilter);
                interfaceC26241c2.getDrawContext().getTransform().mo77868b(-fM134810j, -fM134811k);
                interfaceC26241c2.mo77875z0();
            } catch (Throwable th4) {
                th = th4;
                Throwable th5 = th;
                interfaceC26241c2.getDrawContext().getTransform().mo77868b(-fM134810j, -fM134811k);
                throw th5;
            }
        } catch (Throwable th6) {
            th = th6;
            interfaceC26241c2 = interfaceC26241c;
        }
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // p501p1.InterfaceC59308x
    public int maxIntrinsicHeight(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        if (!m12857K1()) {
            return interfaceC3338r.mo14136o0(i14);
        }
        long jM12860N1 = m12860N1(C42754c.m134740b(0, i14, 0, 0, 13, null));
        return Math.max(C42753b.m134728m(jM12860N1), interfaceC3338r.mo14136o0(i14));
    }

    @Override // p501p1.InterfaceC59308x
    public int maxIntrinsicWidth(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        if (!m12857K1()) {
            return interfaceC3338r.mo14134W0(i14);
        }
        long jM12860N1 = m12860N1(C42754c.m134740b(0, 0, 0, i14, 7, null));
        return Math.max(C42753b.m134729n(jM12860N1), interfaceC3338r.mo14134W0(i14));
    }

    @Override // p501p1.InterfaceC59308x
    @NotNull
    /* renamed from: measure-3p2s80s */
    public InterfaceC3324l0 mo279706measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(m12860N1(j14));
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new a(abstractC3298c1Mo14089Y0), 4, null);
    }

    @Override // p501p1.InterfaceC59308x
    public int minIntrinsicHeight(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        if (!m12857K1()) {
            return interfaceC3338r.mo14132I0(i14);
        }
        long jM12860N1 = m12860N1(C42754c.m134740b(0, i14, 0, 0, 13, null));
        return Math.max(C42753b.m134728m(jM12860N1), interfaceC3338r.mo14132I0(i14));
    }

    @Override // p501p1.InterfaceC59308x
    public int minIntrinsicWidth(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        if (!m12857K1()) {
            return interfaceC3338r.mo14133R0(i14);
        }
        long jM12860N1 = m12860N1(C42754c.m134740b(0, 0, 0, i14, 7, null));
        return Math.max(C42753b.m134729n(jM12860N1), interfaceC3338r.mo14133R0(i14));
    }

    @NotNull
    public String toString() {
        return "PainterModifier(painter=" + this.painter + ", sizeToIntrinsics=" + this.sizeToIntrinsics + ", alignment=" + this.alignment + ", alpha=" + this.alpha + ", colorFilter=" + this.colorFilter + ')';
    }
}
