package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.LayoutModifier;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p166d2.TransformedText;
import p396l2.C42753b;
import p396l2.EnumC42771t;

/* compiled from: TextFieldScroll.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\u0015\u001a\u00020\u0012*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ@\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b#\u0010\u0019J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b,\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b.\u0010\u001bR\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b0\u0010\u001d\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00061"}, m122960d2 = {"Landroidx/compose/foundation/text/HorizontalScrollLayoutModifier;", "Landroidx/compose/ui/layout/LayoutModifier;", "Landroidx/compose/foundation/text/t0;", "scrollerPosition", "", "cursorOffset", "Ld2/z0;", "transformedText", "Lkotlin/Function0;", "Landroidx/compose/foundation/text/x0;", "textLayoutResultProvider", "<init>", "(Landroidx/compose/foundation/text/t0;ILd2/z0;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "component1", "()Landroidx/compose/foundation/text/t0;", "component2", "()I", "component3", "()Ld2/z0;", "component4", "()Lkotlin/jvm/functions/Function0;", "copy", "(Landroidx/compose/foundation/text/t0;ILd2/z0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/foundation/text/HorizontalScrollLayoutModifier;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/foundation/text/t0;", "getScrollerPosition", "I", "getCursorOffset", "Ld2/z0;", "getTransformedText", "Lkotlin/jvm/functions/Function0;", "getTextLayoutResultProvider", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
final /* data */ class HorizontalScrollLayoutModifier implements LayoutModifier {
    private final int cursorOffset;

    @NotNull
    private final C2641t0 scrollerPosition;

    @NotNull
    private final Function0<C2649x0> textLayoutResultProvider;

    @NotNull
    private final TransformedText transformedText;

    /* compiled from: TextFieldScroll.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.HorizontalScrollLayoutModifier$a */
    public static final class C2357a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC3327m0 f11980d;

        /* renamed from: e */
        public final /* synthetic */ HorizontalScrollLayoutModifier f11981e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC3298c1 f11982f;

        /* renamed from: g */
        public final /* synthetic */ int f11983g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2357a(InterfaceC3327m0 interfaceC3327m0, HorizontalScrollLayoutModifier horizontalScrollLayoutModifier, AbstractC3298c1 abstractC3298c1, int i14) {
            super(1);
            this.f11980d = interfaceC3327m0;
            this.f11981e = horizontalScrollLayoutModifier;
            this.f11982f = abstractC3298c1;
            this.f11983g = i14;
        }

        /* renamed from: a */
        public final void m8801a(@NotNull AbstractC3298c1.a aVar) {
            InterfaceC3327m0 interfaceC3327m0 = this.f11980d;
            int cursorOffset = this.f11981e.getCursorOffset();
            TransformedText transformedText = this.f11981e.getTransformedText();
            C2649x0 c2649x0Invoke = this.f11981e.getTextLayoutResultProvider().invoke();
            this.f11981e.getScrollerPosition().m10413j(EnumC1906c0.Horizontal, C2589s0.m9911b(interfaceC3327m0, cursorOffset, transformedText, c2649x0Invoke != null ? c2649x0Invoke.getValue() : null, this.f11980d.getLayoutDirection() == EnumC42771t.Rtl, this.f11982f.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()), this.f11983g, this.f11982f.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
            AbstractC3298c1.a.m14006m(aVar, this.f11982f, Math.round(-this.f11981e.getScrollerPosition().m10407d()), 0, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m8801a(aVar);
            return Unit.f159932a;
        }
    }

    public HorizontalScrollLayoutModifier(@NotNull C2641t0 c2641t0, int i14, @NotNull TransformedText transformedText, @NotNull Function0<C2649x0> function0) {
        this.scrollerPosition = c2641t0;
        this.cursorOffset = i14;
        this.transformedText = transformedText;
        this.textLayoutResultProvider = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HorizontalScrollLayoutModifier copy$default(HorizontalScrollLayoutModifier horizontalScrollLayoutModifier, C2641t0 c2641t0, int i14, TransformedText transformedText, Function0 function0, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            c2641t0 = horizontalScrollLayoutModifier.scrollerPosition;
        }
        if ((i15 & 2) != 0) {
            i14 = horizontalScrollLayoutModifier.cursorOffset;
        }
        if ((i15 & 4) != 0) {
            transformedText = horizontalScrollLayoutModifier.transformedText;
        }
        if ((i15 & 8) != 0) {
            function0 = horizontalScrollLayoutModifier.textLayoutResultProvider;
        }
        return horizontalScrollLayoutModifier.copy(c2641t0, i14, transformedText, function0);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final C2641t0 getScrollerPosition() {
        return this.scrollerPosition;
    }

    /* renamed from: component2, reason: from getter */
    public final int getCursorOffset() {
        return this.cursorOffset;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final TransformedText getTransformedText() {
        return this.transformedText;
    }

    @NotNull
    public final Function0<C2649x0> component4() {
        return this.textLayoutResultProvider;
    }

    @NotNull
    public final HorizontalScrollLayoutModifier copy(@NotNull C2641t0 scrollerPosition, int cursorOffset, @NotNull TransformedText transformedText, @NotNull Function0<C2649x0> textLayoutResultProvider) {
        return new HorizontalScrollLayoutModifier(scrollerPosition, cursorOffset, transformedText, textLayoutResultProvider);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HorizontalScrollLayoutModifier)) {
            return false;
        }
        HorizontalScrollLayoutModifier horizontalScrollLayoutModifier = (HorizontalScrollLayoutModifier) other;
        return Intrinsics.m123810e(this.scrollerPosition, horizontalScrollLayoutModifier.scrollerPosition) && this.cursorOffset == horizontalScrollLayoutModifier.cursorOffset && Intrinsics.m123810e(this.transformedText, horizontalScrollLayoutModifier.transformedText) && Intrinsics.m123810e(this.textLayoutResultProvider, horizontalScrollLayoutModifier.textLayoutResultProvider);
    }

    public final int getCursorOffset() {
        return this.cursorOffset;
    }

    @NotNull
    public final C2641t0 getScrollerPosition() {
        return this.scrollerPosition;
    }

    @NotNull
    public final Function0<C2649x0> getTextLayoutResultProvider() {
        return this.textLayoutResultProvider;
    }

    @NotNull
    public final TransformedText getTransformedText() {
        return this.transformedText;
    }

    public int hashCode() {
        return (((((this.scrollerPosition.hashCode() * 31) + Integer.hashCode(this.cursorOffset)) * 31) + this.transformedText.hashCode()) * 31) + this.textLayoutResultProvider.hashCode();
    }

    @Override // androidx.compose.p019ui.layout.LayoutModifier
    @NotNull
    /* renamed from: measure-3p2s80s */
    public InterfaceC3324l0 mo279705measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        long j15;
        if (interfaceC3318j0.mo14134W0(C42753b.m134726k(j14)) < C42753b.m134727l(j14)) {
            j15 = j14;
        } else {
            j15 = j14;
            j14 = C42753b.m134719d(j15, 0, Integer.MAX_VALUE, 0, 0, 13, null);
        }
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(j14);
        int iMin = Math.min(abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), C42753b.m134727l(j15));
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, iMin, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new C2357a(interfaceC3327m0, this, abstractC3298c1Mo14089Y0, iMin), 4, null);
    }

    @Override // androidx.compose.p019ui.layout.LayoutModifier, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }

    @NotNull
    public String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.scrollerPosition + ", cursorOffset=" + this.cursorOffset + ", transformedText=" + this.transformedText + ", textLayoutResultProvider=" + this.textLayoutResultProvider + ')';
    }
}
