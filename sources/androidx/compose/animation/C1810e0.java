package androidx.compose.animation;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import androidx.compose.p019ui.modifier.InterfaceC3362g;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53480p1;
import kotlin.InterfaceC53429e1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p226f1.InterfaceC26241c;
import p226f1.InterfaceC26244f;
import p257g1.C28691c;
import p257g1.C28693e;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p501p1.C59269h;
import p501p1.InterfaceC59290o;

/* compiled from: RenderInTransitionOverlayNodeElement.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u00019BA\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u001a\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0017R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR6\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R+\u0010\n\u001a\u00020\t2\u0006\u0010%\u001a\u00020\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001c\u0010/\u001a\b\u0018\u00010,R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0013\u00108\u001a\u0004\u0018\u0001058F¢\u0006\u0006\u001a\u0004\b6\u00107¨\u0006:"}, m122960d2 = {"Landroidx/compose/animation/e0;", "Landroidx/compose/ui/Modifier$a;", "Lp1/o;", "Landroidx/compose/ui/modifier/g;", "Landroidx/compose/animation/o0;", "sharedScope", "Lkotlin/Function0;", "", "renderInOverlay", "", "zIndexInOverlay", "Lkotlin/Function2;", "Ll2/t;", "Ll2/d;", "Landroidx/compose/ui/graphics/l1;", "clipInOverlay", "<init>", "(Landroidx/compose/animation/o0;Lkotlin/jvm/functions/Function0;FLkotlin/jvm/functions/Function2;)V", "Lf1/c;", "", "draw", "(Lf1/c;)V", "onAttach", "()V", "onDetach", "d", "Lkotlin/jvm/functions/Function0;", "getRenderInOverlay", "()Lkotlin/jvm/functions/Function0;", "J1", "(Lkotlin/jvm/functions/Function0;)V", "e", "Lkotlin/jvm/functions/Function2;", "getClipInOverlay", "()Lkotlin/jvm/functions/Function2;", "I1", "(Lkotlin/jvm/functions/Function2;)V", "<set-?>", PhoneLaunchActivity.TAG, "Ln0/e1;", "getZIndexInOverlay", "()F", "L1", "(F)V", "Landroidx/compose/animation/e0$a;", "g", "Landroidx/compose/animation/e0$a;", "layerWithRenderer", "Landroidx/compose/animation/o0;", "getSharedScope", "()Landroidx/compose/animation/o0;", "K1", "(Landroidx/compose/animation/o0;)V", "Lg1/c;", "H1", "()Lg1/c;", "layer", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.animation.e0 */
/* loaded from: classes.dex */
public final class C1810e0 extends Modifier.AbstractC3066a implements InterfaceC59290o, InterfaceC3362g {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Function0<Boolean> renderInOverlay;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public Function2<? super EnumC42771t, ? super InterfaceC42755d, ? extends InterfaceC3195l1> clipInOverlay;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 zIndexInOverlay;

    /* renamed from: g, reason: from kotlin metadata */
    public a layerWithRenderer;

    /* compiled from: RenderInTransitionOverlayNodeElement.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Landroidx/compose/animation/e0$a;", "", "Lg1/c;", "layer", "<init>", "(Landroidx/compose/animation/e0;Lg1/c;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lg1/c;", "()Lg1/c;", "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.animation.e0$a */
    public final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C28691c layer;

        public a(@NotNull C28691c c28691c) {
            this.layer = c28691c;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final C28691c getLayer() {
            return this.layer;
        }
    }

    /* compiled from: RenderInTransitionOverlayNodeElement.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.e0$b */
    public static final class b extends Lambda implements Function1<InterfaceC26244f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26241c f8720d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC26241c interfaceC26241c) {
            super(1);
            this.f8720d = interfaceC26241c;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f interfaceC26244f) {
            this.f8720d.mo77875z0();
        }
    }

    public C1810e0(@NotNull C1830o0 c1830o0, @NotNull Function0<Boolean> function0, float f14, @NotNull Function2<? super EnumC42771t, ? super InterfaceC42755d, ? extends InterfaceC3195l1> function2) {
        this.renderInOverlay = function0;
        this.clipInOverlay = function2;
        this.zIndexInOverlay = C53480p1.m167583a(f14);
    }

    /* renamed from: H1 */
    public final C28691c m6355H1() {
        a aVar = this.layerWithRenderer;
        if (aVar != null) {
            return aVar.getLayer();
        }
        return null;
    }

    /* renamed from: I1 */
    public final void m6356I1(@NotNull Function2<? super EnumC42771t, ? super InterfaceC42755d, ? extends InterfaceC3195l1> function2) {
        this.clipInOverlay = function2;
    }

    /* renamed from: J1 */
    public final void m6357J1(@NotNull Function0<Boolean> function0) {
        this.renderInOverlay = function0;
    }

    /* renamed from: L1 */
    public final void m6359L1(float f14) {
        this.zIndexInOverlay.mo12772k(f14);
    }

    @Override // p501p1.InterfaceC59290o
    public void draw(@NotNull InterfaceC26241c interfaceC26241c) {
        C28691c c28691cM6355H1 = m6355H1();
        if (c28691cM6355H1 == null) {
            throw new IllegalArgumentException("Error: layer never initialized");
        }
        InterfaceC26244f.m77884U(interfaceC26241c, c28691cM6355H1, 0L, new b(interfaceC26241c), 1, null);
        if (this.renderInOverlay.invoke().booleanValue()) {
            return;
        }
        C28693e.m85562a(interfaceC26241c, c28691cM6355H1);
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onAttach() {
        new a(C59269h.m185268j(this).mo12871a());
        throw null;
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onDetach() {
        if (this.layerWithRenderer != null) {
            throw null;
        }
    }

    /* renamed from: K1 */
    public final void m6358K1(@NotNull C1830o0 c1830o0) {
    }
}
