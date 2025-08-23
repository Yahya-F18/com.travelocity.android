package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.C2386h0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3290a;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3293b;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.C3448c1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.AbstractC7402n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p501p1.C59263f;
import p501p1.InterfaceC59260e;
import p501p1.InterfaceC59294q;
import p501p1.InterfaceC59308x;
import p724x1.TextLayoutResult;
import p724x1.TextStyle;

/* compiled from: TextFieldTextLayoutModifier.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B_\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u00126\u0010\u0016\u001a2\u0012\u0004\u0012\u00020\u000e\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\r¢\u0006\u0002\b\u0015¢\u0006\u0004\b\u0017\u0010\u0018Je\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b26\u0010\u0016\u001a2\u0012\u0004\u0012\u00020\u000e\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\r¢\u0006\u0002\b\u0015¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ&\u0010&\u001a\u00020#*\u00020\u001e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0016ø\u0001\u0000¢\u0006\u0004\b$\u0010%R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R*\u00102\u001a\u0010\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b.\u0010/\u0012\u0004\b0\u00101\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00063"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/k3;", "Landroidx/compose/ui/Modifier$a;", "Lp1/x;", "Lp1/q;", "Lp1/e;", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textFieldState", "Lx1/v0;", HeadingElement.JSON_PROPERTY_TEXT_STYLE, "", "singleLine", "Lkotlin/Function2;", "Ll2/d;", "Lkotlin/Function0;", "Lx1/o0;", "Lkotlin/ParameterName;", "name", "getResult", "", "Lkotlin/ExtensionFunctionType;", "onTextLayout", "<init>", "(Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Lx1/v0;ZLkotlin/jvm/functions/Function2;)V", "H1", "Landroidx/compose/ui/layout/w;", "coordinates", "onGloballyPositioned", "(Landroidx/compose/ui/layout/w;)V", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "d", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "e", "Z", "", "Landroidx/compose/ui/layout/a;", "", PhoneLaunchActivity.TAG, "Ljava/util/Map;", "getBaselineCache$annotations", "()V", "baselineCache", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.input.internal.k3 */
/* loaded from: classes.dex */
public final class C2466k3 extends Modifier.AbstractC3066a implements InterfaceC59308x, InterfaceC59294q, InterfaceC59260e {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public TextLayoutState textLayoutState;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean singleLine;

    /* renamed from: f, reason: from kotlin metadata */
    public Map<AbstractC3290a, Integer> baselineCache;

    /* compiled from: TextFieldTextLayoutModifier.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.k3$a */
    public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f12795d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC3298c1 abstractC3298c1) {
            super(1);
            this.f12795d = abstractC3298c1;
        }

        /* renamed from: a */
        public final void m9531a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a.m14004i(aVar, this.f12795d, 0, 0, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m9531a(aVar);
            return Unit.f159932a;
        }
    }

    public C2466k3(@NotNull TextLayoutState textLayoutState, @NotNull TransformedTextFieldState transformedTextFieldState, @NotNull TextStyle textStyle, boolean z14, Function2<? super InterfaceC42755d, ? super Function0<TextLayoutResult>, Unit> function2) {
        this.textLayoutState = textLayoutState;
        this.singleLine = z14;
        textLayoutState.m9123p(function2);
        TextLayoutState textLayoutState2 = this.textLayoutState;
        boolean z15 = this.singleLine;
        textLayoutState2.m9125r(transformedTextFieldState, textStyle, z15, !z15);
    }

    /* renamed from: H1 */
    public final void m9530H1(@NotNull TextLayoutState textLayoutState, @NotNull TransformedTextFieldState textFieldState, @NotNull TextStyle textStyle, boolean singleLine, Function2<? super InterfaceC42755d, ? super Function0<TextLayoutResult>, Unit> onTextLayout) {
        this.textLayoutState = textLayoutState;
        textLayoutState.m9123p(onTextLayout);
        this.singleLine = singleLine;
        this.textLayoutState.m9125r(textFieldState, textStyle, singleLine, !singleLine);
    }

    @Override // p501p1.InterfaceC59308x
    @NotNull
    /* renamed from: measure-3p2s80s */
    public InterfaceC3324l0 mo279706measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        TextLayoutResult textLayoutResultM9119l = this.textLayoutState.m9119l(interfaceC3327m0, interfaceC3327m0.getLayoutDirection(), (AbstractC7402n.b) C59263f.m185257a(this, C3448c1.m14928i()), j14);
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(C42753b.INSTANCE.m134735b(C42769r.m134846g(textLayoutResultM9119l.getSize()), C42769r.m134846g(textLayoutResultM9119l.getSize()), C42769r.m134845f(textLayoutResultM9119l.getSize()), C42769r.m134845f(textLayoutResultM9119l.getSize())));
        this.textLayoutState.m9122o(this.singleLine ? interfaceC3327m0.mo6764w(C2386h0.m9011a(textLayoutResultM9119l.m257702m(0))) : C42759h.m134762p(0));
        Map<AbstractC3290a, Integer> linkedHashMap = this.baselineCache;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>(2);
        }
        linkedHashMap.put(C3293b.m13969a(), Integer.valueOf(Math.round(textLayoutResultM9119l.getFirstBaseline())));
        linkedHashMap.put(C3293b.m13970b(), Integer.valueOf(Math.round(textLayoutResultM9119l.getLastBaseline())));
        this.baselineCache = linkedHashMap;
        int iM134846g = C42769r.m134846g(textLayoutResultM9119l.getSize());
        int iM134845f = C42769r.m134845f(textLayoutResultM9119l.getSize());
        Map<AbstractC3290a, Integer> map = this.baselineCache;
        Intrinsics.m123812g(map);
        return interfaceC3327m0.mo8221e1(iM134846g, iM134845f, map, new a(abstractC3298c1Mo14089Y0));
    }

    @Override // p501p1.InterfaceC59294q
    public void onGloballyPositioned(@NotNull InterfaceC3348w coordinates) {
        this.textLayoutState.m9124q(coordinates);
    }
}
