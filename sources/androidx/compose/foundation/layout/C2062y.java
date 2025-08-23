package androidx.compose.foundation.layout;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42754c;
import p501p1.InterfaceC59308x;

/* compiled from: Size.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ&\u0010\u0011\u001a\u00020\u000e*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001e"}, m122960d2 = {"Landroidx/compose/foundation/layout/y;", "Lp1/x;", "Landroidx/compose/ui/Modifier$a;", "Landroidx/compose/foundation/layout/v;", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "", "fraction", "<init>", "(Landroidx/compose/foundation/layout/v;F)V", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "d", "Landroidx/compose/foundation/layout/v;", "getDirection", "()Landroidx/compose/foundation/layout/v;", "H1", "(Landroidx/compose/foundation/layout/v;)V", "e", "F", "getFraction", "()F", "I1", "(F)V", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.layout.y */
/* loaded from: classes.dex */
public final class C2062y extends Modifier.AbstractC3066a implements InterfaceC59308x {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public EnumC2053v direction;

    /* renamed from: e, reason: from kotlin metadata */
    public float fraction;

    /* compiled from: Size.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.y$a */
    public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f10331d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC3298c1 abstractC3298c1) {
            super(1);
            this.f10331d = abstractC3298c1;
        }

        /* renamed from: a */
        public final void m7639a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a.m14006m(aVar, this.f10331d, 0, 0, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m7639a(aVar);
            return Unit.f159932a;
        }
    }

    public C2062y(@NotNull EnumC2053v enumC2053v, float f14) {
        this.direction = enumC2053v;
        this.fraction = f14;
    }

    /* renamed from: H1 */
    public final void m7637H1(@NotNull EnumC2053v enumC2053v) {
        this.direction = enumC2053v;
    }

    /* renamed from: I1 */
    public final void m7638I1(float f14) {
        this.fraction = f14;
    }

    @Override // p501p1.InterfaceC59308x
    @NotNull
    /* renamed from: measure-3p2s80s */
    public InterfaceC3324l0 mo279706measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        int iM134729n;
        int iM134727l;
        int iM134728m;
        int iM134726k;
        if (!C42753b.m134723h(j14) || this.direction == EnumC2053v.Vertical) {
            iM134729n = C42753b.m134729n(j14);
            iM134727l = C42753b.m134727l(j14);
        } else {
            iM134729n = C41123b.m123979q(Math.round(C42753b.m134727l(j14) * this.fraction), C42753b.m134729n(j14), C42753b.m134727l(j14));
            iM134727l = iM134729n;
        }
        if (!C42753b.m134722g(j14) || this.direction == EnumC2053v.Horizontal) {
            iM134728m = C42753b.m134728m(j14);
            iM134726k = C42753b.m134726k(j14);
        } else {
            iM134728m = C41123b.m123979q(Math.round(C42753b.m134726k(j14) * this.fraction), C42753b.m134728m(j14), C42753b.m134726k(j14));
            iM134726k = iM134728m;
        }
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(C42754c.m134739a(iM134729n, iM134727l, iM134728m, iM134726k));
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new a(abstractC3298c1Mo14089Y0), 4, null);
    }
}
