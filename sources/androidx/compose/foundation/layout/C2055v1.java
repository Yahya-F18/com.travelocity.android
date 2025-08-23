package androidx.compose.foundation.layout;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3338r;
import androidx.compose.p019ui.layout.InterfaceC3340s;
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
import p501p1.InterfaceC59308x;

/* compiled from: Size.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\u0010\u001a\u00020\r*\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0015\u001a\u00020\u0013*\u00020\u00112\u0006\u0010\n\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0017\u001a\u00020\u0013*\u00020\u00112\u0006\u0010\n\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J#\u0010\u0019\u001a\u00020\u0013*\u00020\u00112\u0006\u0010\n\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u0016J#\u0010\u001a\u001a\u00020\u0013*\u00020\u00112\u0006\u0010\n\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001a\u0010\u0016R(\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R(\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 \u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006$"}, m122960d2 = {"Landroidx/compose/foundation/layout/v1;", "Lp1/x;", "Landroidx/compose/ui/Modifier$a;", "Ll2/h;", LayoutFlexItemElement.JSON_PROPERTY_MIN_WIDTH, "minHeight", "<init>", "(FFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "Landroidx/compose/ui/layout/s;", "Landroidx/compose/ui/layout/r;", "", OTUXParamsKeys.OT_UX_HEIGHT, "minIntrinsicWidth", "(Landroidx/compose/ui/layout/s;Landroidx/compose/ui/layout/r;I)I", "maxIntrinsicWidth", OTUXParamsKeys.OT_UX_WIDTH, "minIntrinsicHeight", "maxIntrinsicHeight", "d", "F", "getMinWidth-D9Ej5fM", "()F", "I1", "(F)V", "e", "getMinHeight-D9Ej5fM", "H1", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.layout.v1 */
/* loaded from: classes.dex */
public final class C2055v1 extends Modifier.AbstractC3066a implements InterfaceC59308x {

    /* renamed from: d, reason: from kotlin metadata */
    public float minWidth;

    /* renamed from: e, reason: from kotlin metadata */
    public float minHeight;

    /* compiled from: Size.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.v1$a */
    public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f10317d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC3298c1 abstractC3298c1) {
            super(1);
            this.f10317d = abstractC3298c1;
        }

        /* renamed from: a */
        public final void m7625a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a.m14006m(aVar, this.f10317d, 0, 0, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m7625a(aVar);
            return Unit.f159932a;
        }
    }

    public /* synthetic */ C2055v1(float f14, float f15, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14, f15);
    }

    /* renamed from: H1 */
    public final void m7623H1(float f14) {
        this.minHeight = f14;
    }

    /* renamed from: I1 */
    public final void m7624I1(float f14) {
        this.minWidth = f14;
    }

    @Override // p501p1.InterfaceC59308x
    public int maxIntrinsicHeight(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return C41123b.m123969g(interfaceC3338r.mo14136o0(i14), !C42759h.m134764r(this.minHeight, C42759h.INSTANCE.m134772c()) ? interfaceC3340s.mo6757S0(this.minHeight) : 0);
    }

    @Override // p501p1.InterfaceC59308x
    public int maxIntrinsicWidth(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return C41123b.m123969g(interfaceC3338r.mo14134W0(i14), !C42759h.m134764r(this.minWidth, C42759h.INSTANCE.m134772c()) ? interfaceC3340s.mo6757S0(this.minWidth) : 0);
    }

    @Override // p501p1.InterfaceC59308x
    @NotNull
    /* renamed from: measure-3p2s80s */
    public InterfaceC3324l0 mo279706measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        float f14 = this.minWidth;
        C42759h.Companion companion = C42759h.INSTANCE;
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(C42754c.m134739a((C42759h.m134764r(f14, companion.m134772c()) || C42753b.m134729n(j14) != 0) ? C42753b.m134729n(j14) : C41123b.m123969g(C41123b.m123974l(interfaceC3327m0.mo6757S0(this.minWidth), C42753b.m134727l(j14)), 0), C42753b.m134727l(j14), (C42759h.m134764r(this.minHeight, companion.m134772c()) || C42753b.m134728m(j14) != 0) ? C42753b.m134728m(j14) : C41123b.m123969g(C41123b.m123974l(interfaceC3327m0.mo6757S0(this.minHeight), C42753b.m134726k(j14)), 0), C42753b.m134726k(j14)));
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new a(abstractC3298c1Mo14089Y0), 4, null);
    }

    @Override // p501p1.InterfaceC59308x
    public int minIntrinsicHeight(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return C41123b.m123969g(interfaceC3338r.mo14132I0(i14), !C42759h.m134764r(this.minHeight, C42759h.INSTANCE.m134772c()) ? interfaceC3340s.mo6757S0(this.minHeight) : 0);
    }

    @Override // p501p1.InterfaceC59308x
    public int minIntrinsicWidth(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return C41123b.m123969g(interfaceC3338r.mo14133R0(i14), !C42759h.m134764r(this.minWidth, C42759h.INSTANCE.m134772c()) ? interfaceC3340s.mo6757S0(this.minWidth) : 0);
    }

    public C2055v1(float f14, float f15) {
        this.minWidth = f14;
        this.minHeight = f15;
    }
}
