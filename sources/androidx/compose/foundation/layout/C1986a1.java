package androidx.compose.foundation.layout;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p501p1.InterfaceC59308x;

/* compiled from: Offset.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ&\u0010\u0012\u001a\u00020\u000f*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R(\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R(\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\""}, m122960d2 = {"Landroidx/compose/foundation/layout/a1;", "Lp1/x;", "Landroidx/compose/ui/Modifier$a;", "Ll2/h;", "x", "y", "", "rtlAware", "<init>", "(FFZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "d", "F", "I1", "()F", "L1", "(F)V", "e", "J1", "M1", PhoneLaunchActivity.TAG, "Z", "H1", "()Z", "K1", "(Z)V", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.layout.a1 */
/* loaded from: classes.dex */
public final class C1986a1 extends Modifier.AbstractC3066a implements InterfaceC59308x {

    /* renamed from: d, reason: from kotlin metadata */
    public float x;

    /* renamed from: e, reason: from kotlin metadata */
    public float y;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean rtlAware;

    /* compiled from: Offset.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.a1$a */
    public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: e */
        public final /* synthetic */ AbstractC3298c1 f9981e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC3327m0 f9982f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC3298c1 abstractC3298c1, InterfaceC3327m0 interfaceC3327m0) {
            super(1);
            this.f9981e = abstractC3298c1;
            this.f9982f = interfaceC3327m0;
        }

        /* renamed from: a */
        public final void m7251a(@NotNull AbstractC3298c1.a aVar) {
            if (C1986a1.this.getRtlAware()) {
                AbstractC3298c1.a.m14006m(aVar, this.f9981e, this.f9982f.mo6757S0(C1986a1.this.getX()), this.f9982f.mo6757S0(C1986a1.this.getY()), 0.0f, 4, null);
            } else {
                AbstractC3298c1.a.m14004i(aVar, this.f9981e, this.f9982f.mo6757S0(C1986a1.this.getX()), this.f9982f.mo6757S0(C1986a1.this.getY()), 0.0f, 4, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m7251a(aVar);
            return Unit.f159932a;
        }
    }

    public /* synthetic */ C1986a1(float f14, float f15, boolean z14, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14, f15, z14);
    }

    /* renamed from: H1, reason: from getter */
    public final boolean getRtlAware() {
        return this.rtlAware;
    }

    /* renamed from: I1, reason: from getter */
    public final float getX() {
        return this.x;
    }

    /* renamed from: J1, reason: from getter */
    public final float getY() {
        return this.y;
    }

    /* renamed from: K1 */
    public final void m7248K1(boolean z14) {
        this.rtlAware = z14;
    }

    /* renamed from: L1 */
    public final void m7249L1(float f14) {
        this.x = f14;
    }

    /* renamed from: M1 */
    public final void m7250M1(float f14) {
        this.y = f14;
    }

    @Override // p501p1.InterfaceC59308x
    @NotNull
    /* renamed from: measure-3p2s80s */
    public InterfaceC3324l0 mo279706measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(j14);
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new a(abstractC3298c1Mo14089Y0, interfaceC3327m0), 4, null);
    }

    public C1986a1(float f14, float f15, boolean z14) {
        this.x = f14;
        this.y = f15;
        this.rtlAware = z14;
    }
}
