package androidx.compose.foundation.layout;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42754c;
import p396l2.C42765n;
import p396l2.C42769r;
import p396l2.C42770s;
import p396l2.EnumC42771t;
import p501p1.InterfaceC59308x;

/* compiled from: Size.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\f\u0010\rJ&\u0010\u0016\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R4\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006)"}, m122960d2 = {"Landroidx/compose/foundation/layout/g2;", "Lp1/x;", "Landroidx/compose/ui/Modifier$a;", "Landroidx/compose/foundation/layout/v;", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "", "unbounded", "Lkotlin/Function2;", "Ll2/r;", "Ll2/t;", "Ll2/n;", "alignmentCallback", "<init>", "(Landroidx/compose/foundation/layout/v;ZLkotlin/jvm/functions/Function2;)V", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "d", "Landroidx/compose/foundation/layout/v;", "getDirection", "()Landroidx/compose/foundation/layout/v;", "J1", "(Landroidx/compose/foundation/layout/v;)V", "e", "Z", "getUnbounded", "()Z", "K1", "(Z)V", PhoneLaunchActivity.TAG, "Lkotlin/jvm/functions/Function2;", "H1", "()Lkotlin/jvm/functions/Function2;", "I1", "(Lkotlin/jvm/functions/Function2;)V", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.layout.g2 */
/* loaded from: classes.dex */
public final class C2011g2 extends Modifier.AbstractC3066a implements InterfaceC59308x {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public EnumC2053v direction;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean unbounded;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public Function2<? super C42769r, ? super EnumC42771t, C42765n> alignmentCallback;

    /* compiled from: Size.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.g2$a */
    public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: e */
        public final /* synthetic */ int f10152e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC3298c1 f10153f;

        /* renamed from: g */
        public final /* synthetic */ int f10154g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC3327m0 f10155h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14, AbstractC3298c1 abstractC3298c1, int i15, InterfaceC3327m0 interfaceC3327m0) {
            super(1);
            this.f10152e = i14;
            this.f10153f = abstractC3298c1;
            this.f10154g = i15;
            this.f10155h = interfaceC3327m0;
        }

        /* renamed from: a */
        public final void m7453a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a.m14005k(aVar, this.f10153f, C2011g2.this.m7449H1().invoke(C42769r.m134841b(C42770s.m134851a(this.f10152e - this.f10153f.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), this.f10154g - this.f10153f.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String())), this.f10155h.getLayoutDirection()).getPackedValue(), 0.0f, 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m7453a(aVar);
            return Unit.f159932a;
        }
    }

    public C2011g2(@NotNull EnumC2053v enumC2053v, boolean z14, @NotNull Function2<? super C42769r, ? super EnumC42771t, C42765n> function2) {
        this.direction = enumC2053v;
        this.unbounded = z14;
        this.alignmentCallback = function2;
    }

    @NotNull
    /* renamed from: H1 */
    public final Function2<C42769r, EnumC42771t, C42765n> m7449H1() {
        return this.alignmentCallback;
    }

    /* renamed from: I1 */
    public final void m7450I1(@NotNull Function2<? super C42769r, ? super EnumC42771t, C42765n> function2) {
        this.alignmentCallback = function2;
    }

    /* renamed from: J1 */
    public final void m7451J1(@NotNull EnumC2053v enumC2053v) {
        this.direction = enumC2053v;
    }

    /* renamed from: K1 */
    public final void m7452K1(boolean z14) {
        this.unbounded = z14;
    }

    @Override // p501p1.InterfaceC59308x
    @NotNull
    /* renamed from: measure-3p2s80s */
    public InterfaceC3324l0 mo279706measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        EnumC2053v enumC2053v = this.direction;
        EnumC2053v enumC2053v2 = EnumC2053v.Vertical;
        int iM134729n = enumC2053v != enumC2053v2 ? 0 : C42753b.m134729n(j14);
        EnumC2053v enumC2053v3 = this.direction;
        EnumC2053v enumC2053v4 = EnumC2053v.Horizontal;
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(C42754c.m134739a(iM134729n, (this.direction == enumC2053v2 || !this.unbounded) ? C42753b.m134727l(j14) : Integer.MAX_VALUE, enumC2053v3 == enumC2053v4 ? C42753b.m134728m(j14) : 0, (this.direction == enumC2053v4 || !this.unbounded) ? C42753b.m134726k(j14) : Integer.MAX_VALUE));
        int iM123979q = C41123b.m123979q(abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), C42753b.m134729n(j14), C42753b.m134727l(j14));
        int iM123979q2 = C41123b.m123979q(abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), C42753b.m134728m(j14), C42753b.m134726k(j14));
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, iM123979q, iM123979q2, null, new a(iM123979q, abstractC3298c1Mo14089Y0, iM123979q2, interfaceC3327m0), 4, null);
    }
}
