package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.relocation.C2308d;
import androidx.compose.foundation.relocation.InterfaceC2306b;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import kotlin.AbstractC7402n;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p396l2.C42759h;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p724x1.TextLayoutResult;
import p724x1.TextStyle;

/* compiled from: TextLayoutState.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ0\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\"\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\bø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0019ø\u0001\u0000¢\u0006\u0004\b \u0010!J\u001a\u0010\"\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u0019H\u0000ø\u0001\u0000¢\u0006\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&RC\u00100\u001a#\u0012\u0004\u0012\u00020\u000e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160)\u0012\u0004\u0012\u00020\u000b\u0018\u00010(¢\u0006\u0002\b*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001d\u00104\u001a\u0004\u0018\u00010\u00168FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b1\u0010&\u001a\u0004\b2\u00103R/\u0010=\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u0001058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R/\u0010@\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u0001058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b>\u00108\u001a\u0004\b7\u0010:\"\u0004\b?\u0010<R/\u0010B\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u0001058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b2\u00108\u001a\u0004\b>\u0010:\"\u0004\bA\u0010<R1\u0010H\u001a\u00020C2\u0006\u00106\u001a\u00020C8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bD\u00108\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u0017\u0010L\u001a\u00020I8\u0006¢\u0006\f\n\u0004\b\u001d\u0010J\u001a\u0004\b1\u0010K\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006M"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "", "<init>", "()V", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textFieldState", "Lx1/v0;", HeadingElement.JSON_PROPERTY_TEXT_STYLE, "", "singleLine", "softWrap", "", "r", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Lx1/v0;ZZ)V", "Ll2/d;", "density", "Ll2/t;", "layoutDirection", "Lc2/n$b;", "fontFamilyResolver", "Ll2/b;", "constraints", "Lx1/o0;", "l", "(Ll2/d;Ll2/t;Lc2/n$b;J)Lx1/o0;", "Ld1/g;", "position", "coerceInVisibleBounds", "", "h", "(JZ)I", "offset", "k", "(J)Z", "b", "(J)J", "Landroidx/compose/foundation/text/input/internal/j3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/text/input/internal/j3;", "layoutCache", "Lkotlin/Function2;", "Lkotlin/Function0;", "Lkotlin/ExtensionFunctionType;", "Lkotlin/jvm/functions/Function2;", "getOnTextLayout", "()Lkotlin/jvm/functions/Function2;", "p", "(Lkotlin/jvm/functions/Function2;)V", "onTextLayout", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "()Lx1/o0;", "layoutResult", "Landroidx/compose/ui/layout/w;", "<set-?>", "d", "Ln0/i1;", "j", "()Landroidx/compose/ui/layout/w;", "q", "(Landroidx/compose/ui/layout/w;)V", "textLayoutNodeCoordinates", "e", "m", "coreNodeCoordinates", "n", "decoratorNodeCoordinates", "Ll2/h;", "g", "()F", "o", "(F)V", "minHeightForSingleLineField", "Landroidx/compose/foundation/relocation/b;", "Landroidx/compose/foundation/relocation/b;", "()Landroidx/compose/foundation/relocation/b;", "bringIntoViewRequester", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class TextLayoutState {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public C2461j3 layoutCache;

    /* renamed from: b, reason: from kotlin metadata */
    public Function2<? super InterfaceC42755d, ? super Function0<TextLayoutResult>, Unit> onTextLayout;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C2461j3 layoutResult;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 textLayoutNodeCoordinates;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 coreNodeCoordinates;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 decoratorNodeCoordinates;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 minHeightForSingleLineField;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2306b bringIntoViewRequester;

    /* compiled from: TextLayoutState.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lx1/o0;", "g", "()Lx1/o0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.TextLayoutState$a */
    public static final class C2406a extends Lambda implements Function0<TextLayoutResult> {
        public C2406a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final TextLayoutResult invoke() {
            return TextLayoutState.this.layoutCache.getValue();
        }
    }

    public TextLayoutState() {
        C2461j3 c2461j3 = new C2461j3();
        this.layoutCache = c2461j3;
        this.layoutResult = c2461j3;
        this.textLayoutNodeCoordinates = C53493s2.m167623j(null, C53493s2.m167625l());
        this.coreNodeCoordinates = C53493s2.m167623j(null, C53493s2.m167625l());
        this.decoratorNodeCoordinates = C53493s2.m167623j(null, C53493s2.m167625l());
        this.minHeightForSingleLineField = C53513x2.m167685f(C42759h.m134760k(C42759h.m134762p(0)), null, 2, null);
        this.bringIntoViewRequester = C2308d.m8649a();
    }

    /* renamed from: i */
    public static /* synthetic */ int m9109i(TextLayoutState textLayoutState, long j14, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        return textLayoutState.m9116h(j14, z14);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long m9110b(long r5) {
        /*
            r4 = this;
            androidx.compose.ui.layout.w r0 = r4.m9117j()
            if (r0 == 0) goto L22
            boolean r1 = r0.isAttached()
            if (r1 == 0) goto L1a
            androidx.compose.ui.layout.w r4 = r4.m9113e()
            r1 = 0
            if (r4 == 0) goto L20
            r2 = 0
            r3 = 2
            d1.i r1 = androidx.compose.p019ui.layout.InterfaceC3348w.m14154O(r4, r0, r2, r3, r1)
            goto L20
        L1a:
            d1.i$a r4 = p165d1.C21063i.INSTANCE
            d1.i r1 = r4.m61942a()
        L20:
            if (r1 != 0) goto L28
        L22:
            d1.i$a r4 = p165d1.C21063i.INSTANCE
            d1.i r1 = r4.m61942a()
        L28:
            long r4 = androidx.compose.foundation.text.input.internal.C2476m3.m9553a(r5, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.TextLayoutState.m9110b(long):long");
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final InterfaceC2306b getBringIntoViewRequester() {
        return this.bringIntoViewRequester;
    }

    /* renamed from: d */
    public final InterfaceC3348w m9112d() {
        return (InterfaceC3348w) this.coreNodeCoordinates.getValue();
    }

    /* renamed from: e */
    public final InterfaceC3348w m9113e() {
        return (InterfaceC3348w) this.decoratorNodeCoordinates.getValue();
    }

    /* renamed from: f */
    public final TextLayoutResult m9114f() {
        return this.layoutResult.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public final float m9115g() {
        return ((C42759h) this.minHeightForSingleLineField.getValue()).m134769v();
    }

    /* renamed from: h */
    public final int m9116h(long position, boolean coerceInVisibleBounds) {
        TextLayoutResult textLayoutResultM9114f = m9114f();
        if (textLayoutResultM9114f == null) {
            return -1;
        }
        if (coerceInVisibleBounds) {
            position = m9110b(position);
        }
        return textLayoutResultM9114f.m257712x(C2476m3.m9554b(this, position));
    }

    /* renamed from: j */
    public final InterfaceC3348w m9117j() {
        return (InterfaceC3348w) this.textLayoutNodeCoordinates.getValue();
    }

    /* renamed from: k */
    public final boolean m9118k(long offset) {
        TextLayoutResult textLayoutResultM9114f = m9114f();
        if (textLayoutResultM9114f == null) {
            return false;
        }
        long jM9554b = C2476m3.m9554b(this, m9110b(offset));
        int iM257706r = textLayoutResultM9114f.m257706r(C21061g.m61897n(jM9554b));
        return C21061g.m61896m(jM9554b) >= textLayoutResultM9114f.m257707s(iM257706r) && C21061g.m61896m(jM9554b) <= textLayoutResultM9114f.m257708t(iM257706r);
    }

    @NotNull
    /* renamed from: l */
    public final TextLayoutResult m9119l(@NotNull InterfaceC42755d density, @NotNull EnumC42771t layoutDirection, @NotNull AbstractC7402n.b fontFamilyResolver, long constraints) {
        TextLayoutResult textLayoutResultM9468A = this.layoutCache.m9468A(density, layoutDirection, fontFamilyResolver, constraints);
        Function2<? super InterfaceC42755d, ? super Function0<TextLayoutResult>, Unit> function2 = this.onTextLayout;
        if (function2 != null) {
            function2.invoke(density, new C2406a());
        }
        return textLayoutResultM9468A;
    }

    /* renamed from: m */
    public final void m9120m(InterfaceC3348w interfaceC3348w) {
        this.coreNodeCoordinates.setValue(interfaceC3348w);
    }

    /* renamed from: n */
    public final void m9121n(InterfaceC3348w interfaceC3348w) {
        this.decoratorNodeCoordinates.setValue(interfaceC3348w);
    }

    /* renamed from: o */
    public final void m9122o(float f14) {
        this.minHeightForSingleLineField.setValue(C42759h.m134760k(f14));
    }

    /* renamed from: p */
    public final void m9123p(Function2<? super InterfaceC42755d, ? super Function0<TextLayoutResult>, Unit> function2) {
        this.onTextLayout = function2;
    }

    /* renamed from: q */
    public final void m9124q(InterfaceC3348w interfaceC3348w) {
        this.textLayoutNodeCoordinates.setValue(interfaceC3348w);
    }

    /* renamed from: r */
    public final void m9125r(@NotNull TransformedTextFieldState textFieldState, @NotNull TextStyle textStyle, boolean singleLine, boolean softWrap) {
        this.layoutCache.m9472E(textFieldState, textStyle, singleLine, softWrap);
    }
}
