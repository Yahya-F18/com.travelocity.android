package androidx.compose.foundation.layout;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.LayoutModifier;
import androidx.compose.p019ui.modifier.InterfaceC3364i;
import androidx.compose.p019ui.modifier.ModifierLocalConsumer;
import androidx.compose.p019ui.platform.AbstractC3527s1;
import androidx.compose.p019ui.platform.C3523r1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: WindowInsetsSize.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BM\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t\u0012#\u0010\u000f\u001a\u001f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u000b¢\u0006\u0002\b\t¢\u0006\u0004\b\u0010\u0010\u0011J&\u0010\u001a\u001a\u00020\u0017*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0096\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R1\u0010\u000f\u001a\u001f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u000b¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010'R+\u0010/\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00060"}, m122960d2 = {"Landroidx/compose/foundation/layout/DerivedWidthModifier;", "Landroidx/compose/ui/layout/LayoutModifier;", "Landroidx/compose/ui/modifier/ModifierLocalConsumer;", "Landroidx/compose/ui/platform/s1;", "Landroidx/compose/foundation/layout/y1;", "insets", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/r1;", "", "Lkotlin/ExtensionFunctionType;", "inspectorInfo", "Lkotlin/Function3;", "Ll2/t;", "Ll2/d;", "", "widthCalc", "<init>", "(Landroidx/compose/foundation/layout/y1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)V", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "Landroidx/compose/ui/modifier/i;", "scope", "onModifierLocalsUpdated", "(Landroidx/compose/ui/modifier/i;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Landroidx/compose/foundation/layout/y1;", "Lkotlin/jvm/functions/Function3;", "<set-?>", "unconsumedInsets$delegate", "Ln0/i1;", "getUnconsumedInsets", "()Landroidx/compose/foundation/layout/y1;", "setUnconsumedInsets", "(Landroidx/compose/foundation/layout/y1;)V", "unconsumedInsets", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
final class DerivedWidthModifier extends AbstractC3527s1 implements LayoutModifier, ModifierLocalConsumer {

    @NotNull
    private final InterfaceC2064y1 insets;

    /* renamed from: unconsumedInsets$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 unconsumedInsets;

    @NotNull
    private final Function3<InterfaceC2064y1, EnumC42771t, InterfaceC42755d, Integer> widthCalc;

    /* compiled from: WindowInsetsSize.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.DerivedWidthModifier$b */
    public static final class C1977b extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f9951d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1977b(AbstractC3298c1 abstractC3298c1) {
            super(1);
            this.f9951d = abstractC3298c1;
        }

        /* renamed from: a */
        public final void m7226a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a.m14006m(aVar, this.f9951d, 0, 0, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m7226a(aVar);
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DerivedWidthModifier(@NotNull InterfaceC2064y1 interfaceC2064y1, @NotNull Function1<? super C3523r1, Unit> function1, @NotNull Function3<? super InterfaceC2064y1, ? super EnumC42771t, ? super InterfaceC42755d, Integer> function3) {
        super(function1);
        this.insets = interfaceC2064y1;
        this.widthCalc = function3;
        this.unconsumedInsets = C53513x2.m167685f(interfaceC2064y1, null, 2, null);
    }

    private final InterfaceC2064y1 getUnconsumedInsets() {
        return (InterfaceC2064y1) this.unconsumedInsets.getValue();
    }

    private final void setUnconsumedInsets(InterfaceC2064y1 interfaceC2064y1) {
        this.unconsumedInsets.setValue(interfaceC2064y1);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DerivedWidthModifier)) {
            return false;
        }
        DerivedWidthModifier derivedWidthModifier = (DerivedWidthModifier) other;
        return Intrinsics.m123810e(this.insets, derivedWidthModifier.insets) && this.widthCalc == derivedWidthModifier.widthCalc;
    }

    public int hashCode() {
        return (this.insets.hashCode() * 31) + this.widthCalc.hashCode();
    }

    @Override // androidx.compose.p019ui.layout.LayoutModifier
    @NotNull
    /* renamed from: measure-3p2s80s */
    public InterfaceC3324l0 mo279705measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        int iIntValue = this.widthCalc.invoke(getUnconsumedInsets(), interfaceC3327m0.getLayoutDirection(), interfaceC3327m0).intValue();
        if (iIntValue == 0) {
            return InterfaceC3327m0.m14130T0(interfaceC3327m0, 0, 0, null, C1976a.f9950d, 4, null);
        }
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(C42753b.m134719d(j14, iIntValue, iIntValue, 0, 0, 12, null));
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, iIntValue, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new C1977b(abstractC3298c1Mo14089Y0), 4, null);
    }

    @Override // androidx.compose.p019ui.modifier.ModifierLocalConsumer
    public void onModifierLocalsUpdated(@NotNull InterfaceC3364i scope) {
        setUnconsumedInsets(C1987a2.m7259h(this.insets, (InterfaceC2064y1) scope.mo14181a(C1991b2.m7285b())));
    }

    @Override // androidx.compose.p019ui.layout.LayoutModifier, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }

    /* compiled from: WindowInsetsSize.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.DerivedWidthModifier$a */
    public static final class C1976a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public static final C1976a f9950d = new C1976a();

        public C1976a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m7225a(aVar);
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m7225a(@NotNull AbstractC3298c1.a aVar) {
        }
    }
}
