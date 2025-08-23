package androidx.compose.foundation.layout;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.LayoutModifier;
import androidx.compose.p019ui.modifier.C3365j;
import androidx.compose.p019ui.modifier.InterfaceC3364i;
import androidx.compose.p019ui.modifier.ModifierLocalConsumer;
import androidx.compose.p019ui.modifier.ModifierLocalProvider;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42754c;

/* compiled from: WindowInsetsPadding.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\u0010\u001a\u00020\r*\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR+\u0010%\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010\u0007R+\u0010)\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010!\u001a\u0004\b'\u0010#\"\u0004\b(\u0010\u0007R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00040*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u0010/\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010#\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00060"}, m122960d2 = {"Landroidx/compose/foundation/layout/InsetsPaddingModifier;", "Landroidx/compose/ui/layout/LayoutModifier;", "Landroidx/compose/ui/modifier/ModifierLocalConsumer;", "Landroidx/compose/ui/modifier/ModifierLocalProvider;", "Landroidx/compose/foundation/layout/y1;", "insets", "<init>", "(Landroidx/compose/foundation/layout/y1;)V", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "Landroidx/compose/ui/modifier/i;", "scope", "", "onModifierLocalsUpdated", "(Landroidx/compose/ui/modifier/i;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/foundation/layout/y1;", "<set-?>", "unconsumedInsets$delegate", "Ln0/i1;", "getUnconsumedInsets", "()Landroidx/compose/foundation/layout/y1;", "setUnconsumedInsets", "unconsumedInsets", "consumedInsets$delegate", "getConsumedInsets", "setConsumedInsets", "consumedInsets", "Landroidx/compose/ui/modifier/j;", "getKey", "()Landroidx/compose/ui/modifier/j;", Element.JSON_PROPERTY_KEY, "getValue", "value", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class InsetsPaddingModifier implements LayoutModifier, ModifierLocalConsumer, ModifierLocalProvider<InterfaceC2064y1> {
    public static final int $stable = 0;

    /* renamed from: consumedInsets$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 consumedInsets;

    @NotNull
    private final InterfaceC2064y1 insets;

    /* renamed from: unconsumedInsets$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 unconsumedInsets;

    /* compiled from: WindowInsetsPadding.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.InsetsPaddingModifier$a */
    public static final class C1979a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f9954d;

        /* renamed from: e */
        public final /* synthetic */ int f9955e;

        /* renamed from: f */
        public final /* synthetic */ int f9956f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1979a(AbstractC3298c1 abstractC3298c1, int i14, int i15) {
            super(1);
            this.f9954d = abstractC3298c1;
            this.f9955e = i14;
            this.f9956f = i15;
        }

        /* renamed from: a */
        public final void m7230a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a.m14004i(aVar, this.f9954d, this.f9955e, this.f9956f, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m7230a(aVar);
            return Unit.f159932a;
        }
    }

    public InsetsPaddingModifier(@NotNull InterfaceC2064y1 interfaceC2064y1) {
        this.insets = interfaceC2064y1;
        this.unconsumedInsets = C53513x2.m167685f(interfaceC2064y1, null, 2, null);
        this.consumedInsets = C53513x2.m167685f(interfaceC2064y1, null, 2, null);
    }

    private final InterfaceC2064y1 getConsumedInsets() {
        return (InterfaceC2064y1) this.consumedInsets.getValue();
    }

    private final InterfaceC2064y1 getUnconsumedInsets() {
        return (InterfaceC2064y1) this.unconsumedInsets.getValue();
    }

    private final void setConsumedInsets(InterfaceC2064y1 interfaceC2064y1) {
        this.consumedInsets.setValue(interfaceC2064y1);
    }

    private final void setUnconsumedInsets(InterfaceC2064y1 interfaceC2064y1) {
        this.unconsumedInsets.setValue(interfaceC2064y1);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof InsetsPaddingModifier) {
            return Intrinsics.m123810e(((InsetsPaddingModifier) other).insets, this.insets);
        }
        return false;
    }

    @Override // androidx.compose.p019ui.modifier.ModifierLocalProvider
    @NotNull
    public C3365j<InterfaceC2064y1> getKey() {
        return C1991b2.m7285b();
    }

    public int hashCode() {
        return this.insets.hashCode();
    }

    @Override // androidx.compose.p019ui.layout.LayoutModifier
    @NotNull
    /* renamed from: measure-3p2s80s */
    public InterfaceC3324l0 mo279705measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        int iMo7241a = getUnconsumedInsets().mo7241a(interfaceC3327m0, interfaceC3327m0.getLayoutDirection());
        int iMo7244d = getUnconsumedInsets().mo7244d(interfaceC3327m0);
        int iMo7243c = getUnconsumedInsets().mo7243c(interfaceC3327m0, interfaceC3327m0.getLayoutDirection()) + iMo7241a;
        int iMo7242b = getUnconsumedInsets().mo7242b(interfaceC3327m0) + iMo7244d;
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(C42754c.m134753o(j14, -iMo7243c, -iMo7242b));
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, C42754c.m134747i(j14, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() + iMo7243c), C42754c.m134746h(j14, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() + iMo7242b), null, new C1979a(abstractC3298c1Mo14089Y0, iMo7241a, iMo7244d), 4, null);
    }

    @Override // androidx.compose.p019ui.modifier.ModifierLocalConsumer
    public void onModifierLocalsUpdated(@NotNull InterfaceC3364i scope) {
        InterfaceC2064y1 interfaceC2064y1 = (InterfaceC2064y1) scope.mo14181a(C1991b2.m7285b());
        setUnconsumedInsets(C1987a2.m7259h(this.insets, interfaceC2064y1));
        setConsumedInsets(C1987a2.m7261j(interfaceC2064y1, this.insets));
    }

    @Override // androidx.compose.p019ui.layout.LayoutModifier, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.p019ui.modifier.ModifierLocalProvider
    @NotNull
    public InterfaceC2064y1 getValue() {
        return getConsumedInsets();
    }
}
