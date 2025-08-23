package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.modifiers.C2577b;
import androidx.compose.p019ui.graphics.InterfaceC3202n0;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3338r;
import androidx.compose.p019ui.layout.InterfaceC3340s;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.AbstractC7402n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p195e0.C23739g;
import p226f1.InterfaceC26241c;
import p307i2.C33529t;
import p501p1.AbstractC59275j;
import p501p1.C59312z;
import p501p1.InterfaceC59290o;
import p501p1.InterfaceC59294q;
import p501p1.InterfaceC59308x;
import p724x1.C81400d;
import p724x1.Placeholder;
import p724x1.TextLayoutResult;
import p724x1.TextStyle;

/* compiled from: SelectableTextAnnotatedStringNode.kt */
@Metadata(m122959d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004BÇ\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0013\u0012\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u0016\u0012\u001e\b\u0002\u0010\u001b\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\r2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u0013\u0010)\u001a\u00020\r*\u00020(H\u0016¢\u0006\u0004\b)\u0010*J&\u00103\u001a\u000200*\u00020+2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.H\u0016ø\u0001\u0000¢\u0006\u0004\b1\u00102J#\u00107\u001a\u00020\u0013*\u0002042\u0006\u0010-\u001a\u0002052\u0006\u00106\u001a\u00020\u0013H\u0016¢\u0006\u0004\b7\u00108J#\u0010:\u001a\u00020\u0013*\u0002042\u0006\u0010-\u001a\u0002052\u0006\u00109\u001a\u00020\u0013H\u0016¢\u0006\u0004\b:\u00108J#\u0010;\u001a\u00020\u0013*\u0002042\u0006\u0010-\u001a\u0002052\u0006\u00106\u001a\u00020\u0013H\u0016¢\u0006\u0004\b;\u00108J#\u0010<\u001a\u00020\u0013*\u0002042\u0006\u0010-\u001a\u0002052\u0006\u00109\u001a\u00020\u0013H\u0016¢\u0006\u0004\b<\u00108J¦\u0001\u0010>\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b2\u001c\u0010\u001b\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010=\u001a\u0004\u0018\u00010\u001eø\u0001\u0000¢\u0006\u0004\b>\u0010?R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR$\u0010!\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010F\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006H"}, m122960d2 = {"Landroidx/compose/foundation/text/modifiers/a;", "Lp1/j;", "Lp1/x;", "Lp1/o;", "Lp1/q;", "Lx1/d;", TextNodeElement.JSON_PROPERTY_TEXT, "Lx1/v0;", "style", "Lc2/n$b;", "fontFamilyResolver", "Lkotlin/Function1;", "Lx1/o0;", "", "onTextLayout", "Li2/t;", HeadingElement.JSON_PROPERTY_OVERFLOW, "", "softWrap", "", "maxLines", "minLines", "", "Lx1/d$c;", "Lx1/x;", "placeholders", "Ld1/i;", "onPlaceholderLayout", "Le0/g;", "selectionController", "Landroidx/compose/ui/graphics/n0;", "overrideColor", "Landroidx/compose/foundation/text/modifiers/b$a;", "onShowTranslation", "<init>", "(Lx1/d;Lx1/v0;Lc2/n$b;Lkotlin/jvm/functions/Function1;IZIILjava/util/List;Lkotlin/jvm/functions/Function1;Le0/g;Landroidx/compose/ui/graphics/n0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/w;", "coordinates", "onGloballyPositioned", "(Landroidx/compose/ui/layout/w;)V", "Lf1/c;", "draw", "(Lf1/c;)V", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "Landroidx/compose/ui/layout/s;", "Landroidx/compose/ui/layout/r;", OTUXParamsKeys.OT_UX_HEIGHT, "minIntrinsicWidth", "(Landroidx/compose/ui/layout/s;Landroidx/compose/ui/layout/r;I)I", OTUXParamsKeys.OT_UX_WIDTH, "minIntrinsicHeight", "maxIntrinsicWidth", "maxIntrinsicHeight", "color", "H1", "(Lx1/d;Lx1/v0;Ljava/util/List;IIZLc2/n$b;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Le0/g;Landroidx/compose/ui/graphics/n0;)V", "d", "Le0/g;", "e", "Lkotlin/jvm/functions/Function1;", "Landroidx/compose/foundation/text/modifiers/b;", PhoneLaunchActivity.TAG, "Landroidx/compose/foundation/text/modifiers/b;", "delegate", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.modifiers.a */
/* loaded from: classes.dex */
public final class C2576a extends AbstractC59275j implements InterfaceC59308x, InterfaceC59290o, InterfaceC59294q {

    /* renamed from: d, reason: from kotlin metadata */
    public C23739g selectionController;

    /* renamed from: e, reason: from kotlin metadata */
    public Function1<? super C2577b.TextSubstitutionValue, Unit> onShowTranslation;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C2577b delegate;

    public /* synthetic */ C2576a(C81400d c81400d, TextStyle textStyle, AbstractC7402n.b bVar, Function1 function1, int i14, boolean z14, int i15, int i16, List list, Function1 function12, C23739g c23739g, InterfaceC3202n0 interfaceC3202n0, Function1 function13, DefaultConstructorMarker defaultConstructorMarker) {
        this(c81400d, textStyle, bVar, function1, i14, z14, i15, i16, list, function12, c23739g, interfaceC3202n0, function13);
    }

    /* renamed from: H1 */
    public final void m9834H1(@NotNull C81400d text, @NotNull TextStyle style, List<C81400d.Range<Placeholder>> placeholders, int minLines, int maxLines, boolean softWrap, @NotNull AbstractC7402n.b fontFamilyResolver, int overflow, Function1<? super TextLayoutResult, Unit> onTextLayout, Function1<? super List<C21063i>, Unit> onPlaceholderLayout, C23739g selectionController, InterfaceC3202n0 color) {
        C2577b c2577b = this.delegate;
        c2577b.m9842O1(c2577b.m9855b2(color, style), this.delegate.m9857d2(text), this.delegate.m9856c2(style, placeholders, minLines, maxLines, softWrap, fontFamilyResolver, overflow), this.delegate.m9854a2(onTextLayout, onPlaceholderLayout, selectionController, this.onShowTranslation));
        this.selectionController = selectionController;
        C59312z.m185495b(this);
    }

    @Override // p501p1.InterfaceC59290o
    public void draw(@NotNull InterfaceC26241c interfaceC26241c) {
        this.delegate.m9843P1(interfaceC26241c);
    }

    @Override // p501p1.InterfaceC59308x
    public int maxIntrinsicHeight(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return this.delegate.m9848U1(interfaceC3340s, interfaceC3338r, i14);
    }

    @Override // p501p1.InterfaceC59308x
    public int maxIntrinsicWidth(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return this.delegate.m9849V1(interfaceC3340s, interfaceC3338r, i14);
    }

    @Override // p501p1.InterfaceC59308x
    @NotNull
    /* renamed from: measure-3p2s80s */
    public InterfaceC3324l0 mo279706measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        return this.delegate.m9850W1(interfaceC3327m0, interfaceC3318j0, j14);
    }

    @Override // p501p1.InterfaceC59308x
    public int minIntrinsicHeight(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return this.delegate.m9851X1(interfaceC3340s, interfaceC3338r, i14);
    }

    @Override // p501p1.InterfaceC59308x
    public int minIntrinsicWidth(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return this.delegate.m9852Y1(interfaceC3340s, interfaceC3338r, i14);
    }

    @Override // p501p1.InterfaceC59294q
    public void onGloballyPositioned(@NotNull InterfaceC3348w coordinates) {
        C23739g c23739g = this.selectionController;
        if (c23739g != null) {
            c23739g.m69776g(coordinates);
        }
    }

    public /* synthetic */ C2576a(C81400d c81400d, TextStyle textStyle, AbstractC7402n.b bVar, Function1 function1, int i14, boolean z14, int i15, int i16, List list, Function1 function12, C23739g c23739g, InterfaceC3202n0 interfaceC3202n0, Function1 function13, int i17, DefaultConstructorMarker defaultConstructorMarker) {
        this(c81400d, textStyle, bVar, (i17 & 8) != 0 ? null : function1, (i17 & 16) != 0 ? C33529t.INSTANCE.m99603a() : i14, (i17 & 32) != 0 ? true : z14, (i17 & 64) != 0 ? Integer.MAX_VALUE : i15, (i17 & 128) != 0 ? 1 : i16, (i17 & 256) != 0 ? null : list, (i17 & 512) != 0 ? null : function12, (i17 & 1024) != 0 ? null : c23739g, (i17 & 2048) != 0 ? null : interfaceC3202n0, (i17 & 4096) != 0 ? null : function13, null);
    }

    public C2576a(C81400d c81400d, TextStyle textStyle, AbstractC7402n.b bVar, Function1<? super TextLayoutResult, Unit> function1, int i14, boolean z14, int i15, int i16, List<C81400d.Range<Placeholder>> list, Function1<? super List<C21063i>, Unit> function12, C23739g c23739g, InterfaceC3202n0 interfaceC3202n0, Function1<? super C2577b.TextSubstitutionValue, Unit> function13) {
        this.selectionController = c23739g;
        this.onShowTranslation = function13;
        this.delegate = (C2577b) delegate(new C2577b(c81400d, textStyle, bVar, function1, i14, z14, i15, i16, list, function12, this.selectionController, interfaceC3202n0, this.onShowTranslation, null));
        if (this.selectionController == null) {
            throw new IllegalArgumentException("Do not use SelectionCapableStaticTextModifier unless selectionController != null");
        }
    }
}
