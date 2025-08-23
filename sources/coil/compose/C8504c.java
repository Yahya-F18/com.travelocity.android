package coil.compose;

import android.os.SystemClock;
import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.layout.C3316i1;
import androidx.compose.p019ui.layout.InterfaceC3323l;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import io.ably.lib.transport.Defaults;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p165d1.C21068n;
import p226f1.InterfaceC26244f;
import p226f1.InterfaceC26246h;
import p275h1.AbstractC31158c;

/* compiled from: CrossfadePainter.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\t\n\u0002\b\u000e\b\u0001\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001a\u001a\u00020\u0019H\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001d\u001a\u00020\u000e*\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010!\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u0019H\u0002ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b!\u0010\"R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010(R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010)R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010)R+\u00100\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00068B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00105\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010)R+\u0010:\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u00118B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b6\u0010+\u001a\u0004\b6\u00107\"\u0004\b8\u00109R/\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010*\u001a\u0004\u0018\u00010\u00158B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b;\u0010+\u001a\u0004\b2\u0010<\"\u0004\b;\u0010=R\u001d\u0010>\u001a\u00020\u00198VX\u0096\u0004ø\u0001\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b%\u0010\u001b\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006?"}, m122960d2 = {"Lcoil/compose/c;", "Lh1/c;", "start", "end", "Landroidx/compose/ui/layout/l;", "contentScale", "", "durationMillis", "", "fadeStart", "preferExactIntrinsicSize", "<init>", "(Lh1/c;Lh1/c;Landroidx/compose/ui/layout/l;IZZ)V", "Lf1/f;", "", "m", "(Lf1/f;)V", "", "alpha", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)Z", "Landroidx/compose/ui/graphics/j0;", "colorFilter", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/graphics/j0;)Z", "Ld1/m;", "o", "()J", PlaceTypes.PAINTER, "p", "(Lf1/f;Lh1/c;F)V", "srcSize", "dstSize", "n", "(JJ)J", "j", "Lh1/c;", "k", "l", "Landroidx/compose/ui/layout/l;", "I", "Z", "<set-?>", "Ln0/i1;", "r", "()I", "u", "(I)V", "invalidateTick", "", "q", "J", "startTimeMillis", "isDone", "s", "()F", Defaults.ABLY_VERSION_PARAM, "(F)V", "maxAlpha", "t", "()Landroidx/compose/ui/graphics/j0;", "(Landroidx/compose/ui/graphics/j0;)V", "intrinsicSize", "coil-compose-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: coil.compose.c */
/* loaded from: classes12.dex */
public final class C8504c extends AbstractC31158c {

    /* renamed from: j, reason: from kotlin metadata */
    public AbstractC31158c start;

    /* renamed from: k, reason: from kotlin metadata */
    public final AbstractC31158c end;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3323l contentScale;

    /* renamed from: m, reason: from kotlin metadata */
    public final int durationMillis;

    /* renamed from: n, reason: from kotlin metadata */
    public final boolean fadeStart;

    /* renamed from: o, reason: from kotlin metadata */
    public final boolean preferExactIntrinsicSize;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean isDone;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 invalidateTick = C53513x2.m167685f(0, null, 2, null);

    /* renamed from: q, reason: from kotlin metadata */
    public long startTimeMillis = -1;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 maxAlpha = C53513x2.m167685f(Float.valueOf(1.0f), null, 2, null);

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 colorFilter = C53513x2.m167685f(null, null, 2, null);

    public C8504c(AbstractC31158c abstractC31158c, AbstractC31158c abstractC31158c2, @NotNull InterfaceC3323l interfaceC3323l, int i14, boolean z14, boolean z15) {
        this.start = abstractC31158c;
        this.end = abstractC31158c2;
        this.contentScale = interfaceC3323l;
        this.durationMillis = i14;
        this.fadeStart = z14;
        this.preferExactIntrinsicSize = z15;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q */
    private final C3186j0 m34566q() {
        return (C3186j0) this.colorFilter.getValue();
    }

    /* renamed from: t */
    private final void m34567t(C3186j0 c3186j0) {
        this.colorFilter.setValue(c3186j0);
    }

    @Override // p275h1.AbstractC31158c
    /* renamed from: a */
    public boolean mo13531a(float alpha) {
        m34574v(alpha);
        return true;
    }

    @Override // p275h1.AbstractC31158c
    /* renamed from: c */
    public boolean mo13532c(C3186j0 colorFilter) {
        m34567t(colorFilter);
        return true;
    }

    @Override // p275h1.AbstractC31158c
    /* renamed from: k */
    public long getIntrinsicSize() {
        return m34569o();
    }

    @Override // p275h1.AbstractC31158c
    /* renamed from: m */
    public void mo13534m(@NotNull InterfaceC26244f interfaceC26244f) {
        if (this.isDone) {
            m34570p(interfaceC26244f, this.end, m34572s());
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.startTimeMillis == -1) {
            this.startTimeMillis = jUptimeMillis;
        }
        float f14 = (jUptimeMillis - this.startTimeMillis) / this.durationMillis;
        float fM123978p = C41123b.m123978p(f14, 0.0f, 1.0f) * m34572s();
        float fM34572s = this.fadeStart ? m34572s() - fM123978p : m34572s();
        this.isDone = f14 >= 1.0f;
        m34570p(interfaceC26244f, this.start, fM34572s);
        m34570p(interfaceC26244f, this.end, fM123978p);
        if (this.isDone) {
            this.start = null;
        } else {
            m34573u(m34571r() + 1);
        }
    }

    /* renamed from: n */
    public final long m34568n(long srcSize, long dstSize) {
        C21067m.Companion companion = C21067m.INSTANCE;
        return (srcSize == companion.m61974a() || C21067m.m61970k(srcSize) || dstSize == companion.m61974a() || C21067m.m61970k(dstSize)) ? dstSize : C3316i1.m14086b(srcSize, this.contentScale.mo14102a(srcSize, dstSize));
    }

    /* renamed from: o */
    public final long m34569o() {
        AbstractC31158c abstractC31158c = this.start;
        long intrinsicSize = abstractC31158c != null ? abstractC31158c.getIntrinsicSize() : C21067m.INSTANCE.m61975b();
        AbstractC31158c abstractC31158c2 = this.end;
        long intrinsicSize2 = abstractC31158c2 != null ? abstractC31158c2.getIntrinsicSize() : C21067m.INSTANCE.m61975b();
        C21067m.Companion companion = C21067m.INSTANCE;
        boolean z14 = intrinsicSize != companion.m61974a();
        boolean z15 = intrinsicSize2 != companion.m61974a();
        if (z14 && z15) {
            return C21068n.m61976a(Math.max(C21067m.m61968i(intrinsicSize), C21067m.m61968i(intrinsicSize2)), Math.max(C21067m.m61966g(intrinsicSize), C21067m.m61966g(intrinsicSize2)));
        }
        if (this.preferExactIntrinsicSize) {
            if (z14) {
                return intrinsicSize;
            }
            if (z15) {
                return intrinsicSize2;
            }
        }
        return companion.m61974a();
    }

    /* renamed from: p */
    public final void m34570p(InterfaceC26244f interfaceC26244f, AbstractC31158c abstractC31158c, float f14) {
        if (abstractC31158c == null || f14 <= 0.0f) {
            return;
        }
        long jMo77893d = interfaceC26244f.mo77893d();
        long jM34568n = m34568n(abstractC31158c.getIntrinsicSize(), jMo77893d);
        if (jMo77893d == C21067m.INSTANCE.m61974a() || C21067m.m61970k(jMo77893d)) {
            abstractC31158c.m92910j(interfaceC26244f, jM34568n, f14, m34566q());
            return;
        }
        float f15 = 2;
        float fM61968i = (C21067m.m61968i(jMo77893d) - C21067m.m61968i(jM34568n)) / f15;
        float fM61966g = (C21067m.m61966g(jMo77893d) - C21067m.m61966g(jM34568n)) / f15;
        interfaceC26244f.getDrawContext().getTransform().mo77873g(fM61968i, fM61966g, fM61968i, fM61966g);
        abstractC31158c.m92910j(interfaceC26244f, jM34568n, f14, m34566q());
        InterfaceC26246h transform = interfaceC26244f.getDrawContext().getTransform();
        float f16 = -fM61968i;
        float f17 = -fM61966g;
        transform.mo77873g(f16, f17, f16, f17);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r */
    public final int m34571r() {
        return ((Number) this.invalidateTick.getValue()).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: s */
    public final float m34572s() {
        return ((Number) this.maxAlpha.getValue()).floatValue();
    }

    /* renamed from: u */
    public final void m34573u(int i14) {
        this.invalidateTick.setValue(Integer.valueOf(i14));
    }

    /* renamed from: v */
    public final void m34574v(float f14) {
        this.maxAlpha.setValue(Float.valueOf(f14));
    }
}
