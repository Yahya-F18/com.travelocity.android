package androidx.compose.material3.internal;

import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42769r;
import p396l2.C42770s;
import p501p1.InterfaceC59308x;

/* compiled from: AnchoredDraggable.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u0003Bg\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012H\u0010\u000f\u001aD\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0004\u0012\u00028\u00000\r0\u0006\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J&\u0010\u001d\u001a\u00020\u001a*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cR(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#Rd\u0010\u000f\u001aD\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0004\u0012\u00028\u00000\r0\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00064"}, m122960d2 = {"Landroidx/compose/material3/internal/j;", "T", "Landroidx/compose/ui/Modifier$a;", "Lp1/x;", "Landroidx/compose/material3/internal/e;", "state", "Lkotlin/Function2;", "Ll2/r;", "Lkotlin/ParameterName;", "name", "size", "Ll2/b;", "constraints", "Lkotlin/Pair;", "Landroidx/compose/material3/internal/h;", "anchors", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "<init>", "(Landroidx/compose/material3/internal/e;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/gestures/c0;)V", "", "onDetach", "()V", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "d", "Landroidx/compose/material3/internal/e;", "I1", "()Landroidx/compose/material3/internal/e;", "L1", "(Landroidx/compose/material3/internal/e;)V", "e", "Lkotlin/jvm/functions/Function2;", "getAnchors", "()Lkotlin/jvm/functions/Function2;", "J1", "(Lkotlin/jvm/functions/Function2;)V", PhoneLaunchActivity.TAG, "Landroidx/compose/foundation/gestures/c0;", "H1", "()Landroidx/compose/foundation/gestures/c0;", "K1", "(Landroidx/compose/foundation/gestures/c0;)V", "", "g", "Z", "didLookahead", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material3.internal.j */
/* loaded from: classes.dex */
public final class C2959j<T> extends Modifier.AbstractC3066a implements InterfaceC59308x {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public C2954e<T> state;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public Function2<? super C42769r, ? super C42753b, ? extends Pair<? extends InterfaceC2957h<T>, ? extends T>> anchors;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public EnumC1906c0 orientation;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean didLookahead;

    /* compiled from: AnchoredDraggable.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.internal.j$a */
    public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC3327m0 f17032d;

        /* renamed from: e */
        public final /* synthetic */ C2959j<T> f17033e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC3298c1 f17034f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC3327m0 interfaceC3327m0, C2959j<T> c2959j, AbstractC3298c1 abstractC3298c1) {
            super(1);
            this.f17032d = interfaceC3327m0;
            this.f17033e = c2959j;
            this.f17034f = abstractC3298c1;
        }

        /* renamed from: a */
        public final void m11864a(@NotNull AbstractC3298c1.a aVar) {
            float fMo11855e = this.f17032d.mo8220N0() ? this.f17033e.m11860I1().m11830o().mo11855e(this.f17033e.m11860I1().m11839x()) : this.f17033e.m11860I1().m11816A();
            float f14 = this.f17033e.getOrientation() == EnumC1906c0.Horizontal ? fMo11855e : 0.0f;
            if (this.f17033e.getOrientation() != EnumC1906c0.Vertical) {
                fMo11855e = 0.0f;
            }
            AbstractC3298c1.a.m14004i(aVar, this.f17034f, C38171b.m114355d(f14), C38171b.m114355d(fMo11855e), 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m11864a(aVar);
            return Unit.f159932a;
        }
    }

    public C2959j(@NotNull C2954e<T> c2954e, @NotNull Function2<? super C42769r, ? super C42753b, ? extends Pair<? extends InterfaceC2957h<T>, ? extends T>> function2, @NotNull EnumC1906c0 enumC1906c0) {
        this.state = c2954e;
        this.anchors = function2;
        this.orientation = enumC1906c0;
    }

    @NotNull
    /* renamed from: H1, reason: from getter */
    public final EnumC1906c0 getOrientation() {
        return this.orientation;
    }

    @NotNull
    /* renamed from: I1 */
    public final C2954e<T> m11860I1() {
        return this.state;
    }

    /* renamed from: J1 */
    public final void m11861J1(@NotNull Function2<? super C42769r, ? super C42753b, ? extends Pair<? extends InterfaceC2957h<T>, ? extends T>> function2) {
        this.anchors = function2;
    }

    /* renamed from: K1 */
    public final void m11862K1(@NotNull EnumC1906c0 enumC1906c0) {
        this.orientation = enumC1906c0;
    }

    /* renamed from: L1 */
    public final void m11863L1(@NotNull C2954e<T> c2954e) {
        this.state = c2954e;
    }

    @Override // p501p1.InterfaceC59308x
    @NotNull
    /* renamed from: measure-3p2s80s */
    public InterfaceC3324l0 mo279706measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(j14);
        if (!interfaceC3327m0.mo8220N0() || !this.didLookahead) {
            Pair<? extends InterfaceC2957h<T>, ? extends T> pairInvoke = this.anchors.invoke(C42769r.m134841b(C42770s.m134851a(abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String())), C42753b.m134716a(j14));
            this.state.m11824I(pairInvoke.m122970e(), pairInvoke.m122971f());
        }
        this.didLookahead = interfaceC3327m0.mo8220N0() || this.didLookahead;
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new a(interfaceC3327m0, this, abstractC3298c1Mo14089Y0), 4, null);
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onDetach() {
        this.didLookahead = false;
    }
}
