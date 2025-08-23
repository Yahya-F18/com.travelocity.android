package androidx.compose.foundation.layout;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3338r;
import androidx.compose.p019ui.layout.InterfaceC3340s;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexItemElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42754c;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import p501p1.InterfaceC59308x;

/* compiled from: Size.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\u0014\u001a\u00020\u0011*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0019\u001a\u00020\u0017*\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001c\u001a\u00020\u0017*\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ#\u0010\u001d\u001a\u00020\u0017*\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001aJ#\u0010\u001e\u001a\u00020\u0017*\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001e\u0010\u001aR(\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R(\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R(\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b(\u0010 \u001a\u0004\b)\u0010\"\"\u0004\b*\u0010$R(\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b+\u0010 \u001a\u0004\b,\u0010\"\"\u0004\b-\u0010$R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001e\u00107\u001a\u00020\u000f*\u0002048BX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b5\u00106\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00068"}, m122960d2 = {"Landroidx/compose/foundation/layout/s1;", "Lp1/x;", "Landroidx/compose/ui/Modifier$a;", "Ll2/h;", LayoutFlexItemElement.JSON_PROPERTY_MIN_WIDTH, "minHeight", LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH, "maxHeight", "", "enforceIncoming", "<init>", "(FFFFZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "Landroidx/compose/ui/layout/s;", "Landroidx/compose/ui/layout/r;", "", OTUXParamsKeys.OT_UX_HEIGHT, "minIntrinsicWidth", "(Landroidx/compose/ui/layout/s;Landroidx/compose/ui/layout/r;I)I", OTUXParamsKeys.OT_UX_WIDTH, "minIntrinsicHeight", "maxIntrinsicWidth", "maxIntrinsicHeight", "d", "F", "getMinWidth-D9Ej5fM", "()F", "M1", "(F)V", "e", "getMinHeight-D9Ej5fM", "L1", PhoneLaunchActivity.TAG, "getMaxWidth-D9Ej5fM", "K1", "g", "getMaxHeight-D9Ej5fM", "J1", "h", "Z", "getEnforceIncoming", "()Z", "I1", "(Z)V", "Ll2/d;", "H1", "(Ll2/d;)J", "targetConstraints", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.layout.s1 */
/* loaded from: classes.dex */
public final class C2046s1 extends Modifier.AbstractC3066a implements InterfaceC59308x {

    /* renamed from: d, reason: from kotlin metadata */
    public float minWidth;

    /* renamed from: e, reason: from kotlin metadata */
    public float minHeight;

    /* renamed from: f, reason: from kotlin metadata */
    public float maxWidth;

    /* renamed from: g, reason: from kotlin metadata */
    public float maxHeight;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean enforceIncoming;

    /* compiled from: Size.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.s1$a */
    public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f10287d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC3298c1 abstractC3298c1) {
            super(1);
            this.f10287d = abstractC3298c1;
        }

        /* renamed from: a */
        public final void m7606a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a.m14006m(aVar, this.f10287d, 0, 0, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m7606a(aVar);
            return Unit.f159932a;
        }
    }

    public /* synthetic */ C2046s1(float f14, float f15, float f16, float f17, boolean z14, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14, f15, f16, f17, z14);
    }

    /* renamed from: H1 */
    public final long m7600H1(InterfaceC42755d interfaceC42755d) {
        int iM123969g;
        int iM123969g2;
        float f14 = this.maxWidth;
        C42759h.Companion companion = C42759h.INSTANCE;
        int i14 = 0;
        int iM123969g3 = !C42759h.m134764r(f14, companion.m134772c()) ? C41123b.m123969g(interfaceC42755d.mo6757S0(this.maxWidth), 0) : Integer.MAX_VALUE;
        int iM123969g4 = !C42759h.m134764r(this.maxHeight, companion.m134772c()) ? C41123b.m123969g(interfaceC42755d.mo6757S0(this.maxHeight), 0) : Integer.MAX_VALUE;
        if (C42759h.m134764r(this.minWidth, companion.m134772c()) || (iM123969g = C41123b.m123969g(C41123b.m123974l(interfaceC42755d.mo6757S0(this.minWidth), iM123969g3), 0)) == Integer.MAX_VALUE) {
            iM123969g = 0;
        }
        if (!C42759h.m134764r(this.minHeight, companion.m134772c()) && (iM123969g2 = C41123b.m123969g(C41123b.m123974l(interfaceC42755d.mo6757S0(this.minHeight), iM123969g4), 0)) != Integer.MAX_VALUE) {
            i14 = iM123969g2;
        }
        return C42754c.m134739a(iM123969g, iM123969g3, i14, iM123969g4);
    }

    /* renamed from: I1 */
    public final void m7601I1(boolean z14) {
        this.enforceIncoming = z14;
    }

    /* renamed from: J1 */
    public final void m7602J1(float f14) {
        this.maxHeight = f14;
    }

    /* renamed from: K1 */
    public final void m7603K1(float f14) {
        this.maxWidth = f14;
    }

    /* renamed from: L1 */
    public final void m7604L1(float f14) {
        this.minHeight = f14;
    }

    /* renamed from: M1 */
    public final void m7605M1(float f14) {
        this.minWidth = f14;
    }

    @Override // p501p1.InterfaceC59308x
    public int maxIntrinsicHeight(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        long jM7600H1 = m7600H1(interfaceC3340s);
        return C42753b.m134724i(jM7600H1) ? C42753b.m134726k(jM7600H1) : C42754c.m134746h(jM7600H1, interfaceC3338r.mo14136o0(i14));
    }

    @Override // p501p1.InterfaceC59308x
    public int maxIntrinsicWidth(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        long jM7600H1 = m7600H1(interfaceC3340s);
        return C42753b.m134725j(jM7600H1) ? C42753b.m134727l(jM7600H1) : C42754c.m134747i(jM7600H1, interfaceC3338r.mo14134W0(i14));
    }

    @Override // p501p1.InterfaceC59308x
    @NotNull
    /* renamed from: measure-3p2s80s */
    public InterfaceC3324l0 mo279706measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        long jM134739a;
        long jM7600H1 = m7600H1(interfaceC3327m0);
        if (this.enforceIncoming) {
            jM134739a = C42754c.m134745g(j14, jM7600H1);
        } else {
            float f14 = this.minWidth;
            C42759h.Companion companion = C42759h.INSTANCE;
            jM134739a = C42754c.m134739a(!C42759h.m134764r(f14, companion.m134772c()) ? C42753b.m134729n(jM7600H1) : C41123b.m123974l(C42753b.m134729n(j14), C42753b.m134727l(jM7600H1)), !C42759h.m134764r(this.maxWidth, companion.m134772c()) ? C42753b.m134727l(jM7600H1) : C41123b.m123969g(C42753b.m134727l(j14), C42753b.m134729n(jM7600H1)), !C42759h.m134764r(this.minHeight, companion.m134772c()) ? C42753b.m134728m(jM7600H1) : C41123b.m123974l(C42753b.m134728m(j14), C42753b.m134726k(jM7600H1)), !C42759h.m134764r(this.maxHeight, companion.m134772c()) ? C42753b.m134726k(jM7600H1) : C41123b.m123969g(C42753b.m134726k(j14), C42753b.m134728m(jM7600H1)));
        }
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(jM134739a);
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new a(abstractC3298c1Mo14089Y0), 4, null);
    }

    @Override // p501p1.InterfaceC59308x
    public int minIntrinsicHeight(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        long jM7600H1 = m7600H1(interfaceC3340s);
        return C42753b.m134724i(jM7600H1) ? C42753b.m134726k(jM7600H1) : C42754c.m134746h(jM7600H1, interfaceC3338r.mo14132I0(i14));
    }

    @Override // p501p1.InterfaceC59308x
    public int minIntrinsicWidth(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        long jM7600H1 = m7600H1(interfaceC3340s);
        return C42753b.m134725j(jM7600H1) ? C42753b.m134727l(jM7600H1) : C42754c.m134747i(jM7600H1, interfaceC3338r.mo14133R0(i14));
    }

    public C2046s1(float f14, float f15, float f16, float f17, boolean z14) {
        this.minWidth = f14;
        this.minHeight = f15;
        this.maxWidth = f16;
        this.maxHeight = f17;
        this.enforceIncoming = z14;
    }
}
