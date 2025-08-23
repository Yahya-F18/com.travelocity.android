package androidx.compose.foundation.layout;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3338r;
import androidx.compose.p019ui.layout.InterfaceC3340s;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42754c;
import p396l2.C42769r;
import p396l2.C42770s;
import p501p1.InterfaceC59308x;

/* compiled from: AspectRatio.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ&\u0010\u0011\u001a\u00020\u000e*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0016\u001a\u00020\u0014*\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0018\u001a\u00020\u0014*\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J#\u0010\u001a\u001a\u00020\u0014*\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u0017J#\u0010\u001b\u001a\u00020\u0014*\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001b\u0010\u0017J\u0016\u0010\u001d\u001a\u00020\u001c*\u00020\fH\u0002ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ \u0010 \u001a\u00020\u001c*\u00020\f2\b\b\u0002\u0010\u001f\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b \u0010!J \u0010\"\u001a\u00020\u001c*\u00020\f2\b\b\u0002\u0010\u001f\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\"\u0010!J \u0010#\u001a\u00020\u001c*\u00020\f2\b\b\u0002\u0010\u001f\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b#\u0010!J \u0010$\u001a\u00020\u001c*\u00020\f2\b\b\u0002\u0010\u001f\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b$\u0010!R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00061"}, m122960d2 = {"Landroidx/compose/foundation/layout/i;", "Lp1/x;", "Landroidx/compose/ui/Modifier$a;", "", ImageElement.JSON_PROPERTY_ASPECT_RATIO, "", "matchHeightConstraintsFirst", "<init>", "(FZ)V", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "Landroidx/compose/ui/layout/s;", "Landroidx/compose/ui/layout/r;", "", OTUXParamsKeys.OT_UX_HEIGHT, "minIntrinsicWidth", "(Landroidx/compose/ui/layout/s;Landroidx/compose/ui/layout/r;I)I", "maxIntrinsicWidth", OTUXParamsKeys.OT_UX_WIDTH, "minIntrinsicHeight", "maxIntrinsicHeight", "Ll2/r;", "H1", "(J)J", "enforceConstraints", "M1", "(JZ)J", "K1", "Q1", "O1", "d", "F", "getAspectRatio", "()F", "I1", "(F)V", "e", "Z", "getMatchHeightConstraintsFirst", "()Z", "J1", "(Z)V", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.layout.i */
/* loaded from: classes.dex */
public final class C2015i extends Modifier.AbstractC3066a implements InterfaceC59308x {

    /* renamed from: d, reason: from kotlin metadata */
    public float aspectRatio;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean matchHeightConstraintsFirst;

    /* compiled from: AspectRatio.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.i$a */
    public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f10171d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC3298c1 abstractC3298c1) {
            super(1);
            this.f10171d = abstractC3298c1;
        }

        /* renamed from: a */
        public final void m7473a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a.m14006m(aVar, this.f10171d, 0, 0, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m7473a(aVar);
            return Unit.f159932a;
        }
    }

    public C2015i(float f14, boolean z14) {
        this.aspectRatio = f14;
        this.matchHeightConstraintsFirst = z14;
    }

    /* renamed from: L1 */
    public static /* synthetic */ long m7462L1(C2015i c2015i, long j14, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        return c2015i.m7469K1(j14, z14);
    }

    /* renamed from: N1 */
    public static /* synthetic */ long m7463N1(C2015i c2015i, long j14, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        return c2015i.m7470M1(j14, z14);
    }

    /* renamed from: P1 */
    public static /* synthetic */ long m7464P1(C2015i c2015i, long j14, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        return c2015i.m7471O1(j14, z14);
    }

    /* renamed from: R1 */
    public static /* synthetic */ long m7465R1(C2015i c2015i, long j14, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        return c2015i.m7472Q1(j14, z14);
    }

    /* renamed from: H1 */
    public final long m7466H1(long j14) {
        if (this.matchHeightConstraintsFirst) {
            long jM7462L1 = m7462L1(this, j14, false, 1, null);
            C42769r.Companion companion = C42769r.INSTANCE;
            if (!C42769r.m134844e(jM7462L1, companion.m134850a())) {
                return jM7462L1;
            }
            long jM7463N1 = m7463N1(this, j14, false, 1, null);
            if (!C42769r.m134844e(jM7463N1, companion.m134850a())) {
                return jM7463N1;
            }
            long jM7464P1 = m7464P1(this, j14, false, 1, null);
            if (!C42769r.m134844e(jM7464P1, companion.m134850a())) {
                return jM7464P1;
            }
            long jM7465R1 = m7465R1(this, j14, false, 1, null);
            if (!C42769r.m134844e(jM7465R1, companion.m134850a())) {
                return jM7465R1;
            }
            long jM7469K1 = m7469K1(j14, false);
            if (!C42769r.m134844e(jM7469K1, companion.m134850a())) {
                return jM7469K1;
            }
            long jM7470M1 = m7470M1(j14, false);
            if (!C42769r.m134844e(jM7470M1, companion.m134850a())) {
                return jM7470M1;
            }
            long jM7471O1 = m7471O1(j14, false);
            if (!C42769r.m134844e(jM7471O1, companion.m134850a())) {
                return jM7471O1;
            }
            long jM7472Q1 = m7472Q1(j14, false);
            if (!C42769r.m134844e(jM7472Q1, companion.m134850a())) {
                return jM7472Q1;
            }
        } else {
            long jM7463N12 = m7463N1(this, j14, false, 1, null);
            C42769r.Companion companion2 = C42769r.INSTANCE;
            if (!C42769r.m134844e(jM7463N12, companion2.m134850a())) {
                return jM7463N12;
            }
            long jM7462L12 = m7462L1(this, j14, false, 1, null);
            if (!C42769r.m134844e(jM7462L12, companion2.m134850a())) {
                return jM7462L12;
            }
            long jM7465R12 = m7465R1(this, j14, false, 1, null);
            if (!C42769r.m134844e(jM7465R12, companion2.m134850a())) {
                return jM7465R12;
            }
            long jM7464P12 = m7464P1(this, j14, false, 1, null);
            if (!C42769r.m134844e(jM7464P12, companion2.m134850a())) {
                return jM7464P12;
            }
            long jM7470M12 = m7470M1(j14, false);
            if (!C42769r.m134844e(jM7470M12, companion2.m134850a())) {
                return jM7470M12;
            }
            long jM7469K12 = m7469K1(j14, false);
            if (!C42769r.m134844e(jM7469K12, companion2.m134850a())) {
                return jM7469K12;
            }
            long jM7472Q12 = m7472Q1(j14, false);
            if (!C42769r.m134844e(jM7472Q12, companion2.m134850a())) {
                return jM7472Q12;
            }
            long jM7471O12 = m7471O1(j14, false);
            if (!C42769r.m134844e(jM7471O12, companion2.m134850a())) {
                return jM7471O12;
            }
        }
        return C42769r.INSTANCE.m134850a();
    }

    /* renamed from: I1 */
    public final void m7467I1(float f14) {
        this.aspectRatio = f14;
    }

    /* renamed from: J1 */
    public final void m7468J1(boolean z14) {
        this.matchHeightConstraintsFirst = z14;
    }

    /* renamed from: K1 */
    public final long m7469K1(long j14, boolean z14) {
        int iRound;
        int iM134726k = C42753b.m134726k(j14);
        if (iM134726k != Integer.MAX_VALUE && (iRound = Math.round(iM134726k * this.aspectRatio)) > 0) {
            long jM134851a = C42770s.m134851a(iRound, iM134726k);
            if (!z14 || C42754c.m134751m(j14, jM134851a)) {
                return jM134851a;
            }
        }
        return C42769r.INSTANCE.m134850a();
    }

    /* renamed from: M1 */
    public final long m7470M1(long j14, boolean z14) {
        int iRound;
        int iM134727l = C42753b.m134727l(j14);
        if (iM134727l != Integer.MAX_VALUE && (iRound = Math.round(iM134727l / this.aspectRatio)) > 0) {
            long jM134851a = C42770s.m134851a(iM134727l, iRound);
            if (!z14 || C42754c.m134751m(j14, jM134851a)) {
                return jM134851a;
            }
        }
        return C42769r.INSTANCE.m134850a();
    }

    /* renamed from: O1 */
    public final long m7471O1(long j14, boolean z14) {
        int iM134728m = C42753b.m134728m(j14);
        int iRound = Math.round(iM134728m * this.aspectRatio);
        if (iRound > 0) {
            long jM134851a = C42770s.m134851a(iRound, iM134728m);
            if (!z14 || C42754c.m134751m(j14, jM134851a)) {
                return jM134851a;
            }
        }
        return C42769r.INSTANCE.m134850a();
    }

    /* renamed from: Q1 */
    public final long m7472Q1(long j14, boolean z14) {
        int iM134729n = C42753b.m134729n(j14);
        int iRound = Math.round(iM134729n / this.aspectRatio);
        if (iRound > 0) {
            long jM134851a = C42770s.m134851a(iM134729n, iRound);
            if (!z14 || C42754c.m134751m(j14, jM134851a)) {
                return jM134851a;
            }
        }
        return C42769r.INSTANCE.m134850a();
    }

    @Override // p501p1.InterfaceC59308x
    public int maxIntrinsicHeight(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return i14 != Integer.MAX_VALUE ? Math.round(i14 / this.aspectRatio) : interfaceC3338r.mo14136o0(i14);
    }

    @Override // p501p1.InterfaceC59308x
    public int maxIntrinsicWidth(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return i14 != Integer.MAX_VALUE ? Math.round(i14 * this.aspectRatio) : interfaceC3338r.mo14134W0(i14);
    }

    @Override // p501p1.InterfaceC59308x
    @NotNull
    /* renamed from: measure-3p2s80s */
    public InterfaceC3324l0 mo279706measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        long jM7466H1 = m7466H1(j14);
        if (!C42769r.m134844e(jM7466H1, C42769r.INSTANCE.m134850a())) {
            j14 = C42753b.INSTANCE.m134736c(C42769r.m134846g(jM7466H1), C42769r.m134845f(jM7466H1));
        }
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(j14);
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new a(abstractC3298c1Mo14089Y0), 4, null);
    }

    @Override // p501p1.InterfaceC59308x
    public int minIntrinsicHeight(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return i14 != Integer.MAX_VALUE ? Math.round(i14 / this.aspectRatio) : interfaceC3338r.mo14132I0(i14);
    }

    @Override // p501p1.InterfaceC59308x
    public int minIntrinsicWidth(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return i14 != Integer.MAX_VALUE ? Math.round(i14 * this.aspectRatio) : interfaceC3338r.mo14133R0(i14);
    }
}
