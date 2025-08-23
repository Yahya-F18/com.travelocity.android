package androidx.compose.foundation.text.modifiers;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.InterfaceC3202n0;
import androidx.compose.p019ui.node.ModifierNodeElement;
import androidx.compose.p019ui.platform.C3523r1;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.AbstractC7402n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p195e0.C23739g;
import p307i2.C33529t;
import p724x1.C81400d;
import p724x1.Placeholder;
import p724x1.TextLayoutResult;
import p724x1.TextStyle;

/* compiled from: SelectableTextAnnotatedStringElement.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B¯\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011\u0012\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0018\u00010\u0014\u0012\u001e\b\u0002\u0010\u0019\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0014\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0003HÂ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0005HÂ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0007HÂ\u0003¢\u0006\u0004\b$\u0010%J\u001e\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tHÂ\u0003¢\u0006\u0004\b&\u0010'J\u0016\u0010*\u001a\u00020\rHÂ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010+\u001a\u00020\u000fHÂ\u0003¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0011HÂ\u0003¢\u0006\u0004\b-\u0010)J\u0010\u0010.\u001a\u00020\u0011HÂ\u0003¢\u0006\u0004\b.\u0010)J\u001e\u0010/\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0018\u00010\u0014HÂ\u0003¢\u0006\u0004\b/\u00100J&\u00101\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0014\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tHÂ\u0003¢\u0006\u0004\b1\u0010'J\u0012\u00102\u001a\u0004\u0018\u00010\u001aHÂ\u0003¢\u0006\u0004\b2\u00103J\u0012\u00104\u001a\u0004\u0018\u00010\u001cHÂ\u0003¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0002H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u000b2\u0006\u00108\u001a\u00020\u0002H\u0016¢\u0006\u0004\b9\u0010:J\u001a\u0010=\u001a\u00020\u000f2\b\u0010<\u001a\u0004\u0018\u00010;H\u0096\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0011H\u0016¢\u0006\u0004\b?\u0010)J\u0013\u0010A\u001a\u00020\u000b*\u00020@H\u0016¢\u0006\u0004\bA\u0010BJÁ\u0001\u0010E\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0018\u00010\u00142\u001e\b\u0002\u0010\u0019\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0014\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÆ\u0001ø\u0001\u0001¢\u0006\u0004\bC\u0010DJ\u0010\u0010G\u001a\u00020FHÖ\u0001¢\u0006\u0004\bG\u0010HR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010IR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010JR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010KR\"\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010LR\u001a\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000e\u0010MR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010NR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010MR\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010MR\"\u0010\u0017\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010OR*\u0010\u0019\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0014\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010LR\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010PR\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010Q\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006R"}, m122960d2 = {"Landroidx/compose/foundation/text/modifiers/SelectableTextAnnotatedStringElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/text/modifiers/a;", "Lx1/d;", TextNodeElement.JSON_PROPERTY_TEXT, "Lx1/v0;", "style", "Lc2/n$b;", "fontFamilyResolver", "Lkotlin/Function1;", "Lx1/o0;", "", "onTextLayout", "Li2/t;", HeadingElement.JSON_PROPERTY_OVERFLOW, "", "softWrap", "", "maxLines", "minLines", "", "Lx1/d$c;", "Lx1/x;", "placeholders", "Ld1/i;", "onPlaceholderLayout", "Le0/g;", "selectionController", "Landroidx/compose/ui/graphics/n0;", "color", "<init>", "(Lx1/d;Lx1/v0;Lc2/n$b;Lkotlin/jvm/functions/Function1;IZIILjava/util/List;Lkotlin/jvm/functions/Function1;Le0/g;Landroidx/compose/ui/graphics/n0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()Lx1/d;", "component2", "()Lx1/v0;", "component3", "()Lc2/n$b;", "component4", "()Lkotlin/jvm/functions/Function1;", "component5-gIe3tQ8", "()I", "component5", "component6", "()Z", "component7", "component8", "component9", "()Ljava/util/List;", "component10", "component11", "()Le0/g;", "component12", "()Landroidx/compose/ui/graphics/n0;", "create", "()Landroidx/compose/foundation/text/modifiers/a;", "node", "update", "(Landroidx/compose/foundation/text/modifiers/a;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "Landroidx/compose/ui/platform/r1;", "inspectableProperties", "(Landroidx/compose/ui/platform/r1;)V", "copy-VhcvRP8", "(Lx1/d;Lx1/v0;Lc2/n$b;Lkotlin/jvm/functions/Function1;IZIILjava/util/List;Lkotlin/jvm/functions/Function1;Le0/g;Landroidx/compose/ui/graphics/n0;)Landroidx/compose/foundation/text/modifiers/SelectableTextAnnotatedStringElement;", "copy", "", "toString", "()Ljava/lang/String;", "Lx1/d;", "Lx1/v0;", "Lc2/n$b;", "Lkotlin/jvm/functions/Function1;", "I", "Z", "Ljava/util/List;", "Le0/g;", "Landroidx/compose/ui/graphics/n0;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
public final /* data */ class SelectableTextAnnotatedStringElement extends ModifierNodeElement<C2576a> {
    public static final int $stable = 0;
    private final InterfaceC3202n0 color;

    @NotNull
    private final AbstractC7402n.b fontFamilyResolver;
    private final int maxLines;
    private final int minLines;
    private final Function1<List<C21063i>, Unit> onPlaceholderLayout;
    private final Function1<TextLayoutResult, Unit> onTextLayout;
    private final int overflow;
    private final List<C81400d.Range<Placeholder>> placeholders;
    private final C23739g selectionController;
    private final boolean softWrap;

    @NotNull
    private final TextStyle style;

    @NotNull
    private final C81400d text;

    public /* synthetic */ SelectableTextAnnotatedStringElement(C81400d c81400d, TextStyle textStyle, AbstractC7402n.b bVar, Function1 function1, int i14, boolean z14, int i15, int i16, List list, Function1 function12, C23739g c23739g, InterfaceC3202n0 interfaceC3202n0, DefaultConstructorMarker defaultConstructorMarker) {
        this(c81400d, textStyle, bVar, function1, i14, z14, i15, i16, list, function12, c23739g, interfaceC3202n0);
    }

    /* renamed from: component1, reason: from getter */
    private final C81400d getText() {
        return this.text;
    }

    private final Function1<List<C21063i>, Unit> component10() {
        return this.onPlaceholderLayout;
    }

    /* renamed from: component11, reason: from getter */
    private final C23739g getSelectionController() {
        return this.selectionController;
    }

    /* renamed from: component12, reason: from getter */
    private final InterfaceC3202n0 getColor() {
        return this.color;
    }

    /* renamed from: component2, reason: from getter */
    private final TextStyle getStyle() {
        return this.style;
    }

    /* renamed from: component3, reason: from getter */
    private final AbstractC7402n.b getFontFamilyResolver() {
        return this.fontFamilyResolver;
    }

    private final Function1<TextLayoutResult, Unit> component4() {
        return this.onTextLayout;
    }

    /* renamed from: component5-gIe3tQ8, reason: not valid java name and from getter */
    private final int getOverflow() {
        return this.overflow;
    }

    /* renamed from: component6, reason: from getter */
    private final boolean getSoftWrap() {
        return this.softWrap;
    }

    /* renamed from: component7, reason: from getter */
    private final int getMaxLines() {
        return this.maxLines;
    }

    /* renamed from: component8, reason: from getter */
    private final int getMinLines() {
        return this.minLines;
    }

    private final List<C81400d.Range<Placeholder>> component9() {
        return this.placeholders;
    }

    /* renamed from: copy-VhcvRP8$default, reason: not valid java name */
    public static /* synthetic */ SelectableTextAnnotatedStringElement m279757copyVhcvRP8$default(SelectableTextAnnotatedStringElement selectableTextAnnotatedStringElement, C81400d c81400d, TextStyle textStyle, AbstractC7402n.b bVar, Function1 function1, int i14, boolean z14, int i15, int i16, List list, Function1 function12, C23739g c23739g, InterfaceC3202n0 interfaceC3202n0, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            c81400d = selectableTextAnnotatedStringElement.text;
        }
        if ((i17 & 2) != 0) {
            textStyle = selectableTextAnnotatedStringElement.style;
        }
        if ((i17 & 4) != 0) {
            bVar = selectableTextAnnotatedStringElement.fontFamilyResolver;
        }
        if ((i17 & 8) != 0) {
            function1 = selectableTextAnnotatedStringElement.onTextLayout;
        }
        if ((i17 & 16) != 0) {
            i14 = selectableTextAnnotatedStringElement.overflow;
        }
        if ((i17 & 32) != 0) {
            z14 = selectableTextAnnotatedStringElement.softWrap;
        }
        if ((i17 & 64) != 0) {
            i15 = selectableTextAnnotatedStringElement.maxLines;
        }
        if ((i17 & 128) != 0) {
            i16 = selectableTextAnnotatedStringElement.minLines;
        }
        if ((i17 & 256) != 0) {
            list = selectableTextAnnotatedStringElement.placeholders;
        }
        if ((i17 & 512) != 0) {
            function12 = selectableTextAnnotatedStringElement.onPlaceholderLayout;
        }
        if ((i17 & 1024) != 0) {
            c23739g = selectableTextAnnotatedStringElement.selectionController;
        }
        if ((i17 & 2048) != 0) {
            interfaceC3202n0 = selectableTextAnnotatedStringElement.color;
        }
        C23739g c23739g2 = c23739g;
        InterfaceC3202n0 interfaceC3202n02 = interfaceC3202n0;
        List list2 = list;
        Function1 function13 = function12;
        int i18 = i15;
        int i19 = i16;
        int i24 = i14;
        boolean z15 = z14;
        return selectableTextAnnotatedStringElement.m279758copyVhcvRP8(c81400d, textStyle, bVar, function1, i24, z15, i18, i19, list2, function13, c23739g2, interfaceC3202n02);
    }

    @NotNull
    /* renamed from: copy-VhcvRP8, reason: not valid java name */
    public final SelectableTextAnnotatedStringElement m279758copyVhcvRP8(@NotNull C81400d text, @NotNull TextStyle style, @NotNull AbstractC7402n.b fontFamilyResolver, Function1<? super TextLayoutResult, Unit> onTextLayout, int overflow, boolean softWrap, int maxLines, int minLines, List<C81400d.Range<Placeholder>> placeholders, Function1<? super List<C21063i>, Unit> onPlaceholderLayout, C23739g selectionController, InterfaceC3202n0 color) {
        return new SelectableTextAnnotatedStringElement(text, style, fontFamilyResolver, onTextLayout, overflow, softWrap, maxLines, minLines, placeholders, onPlaceholderLayout, selectionController, color, null);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectableTextAnnotatedStringElement)) {
            return false;
        }
        SelectableTextAnnotatedStringElement selectableTextAnnotatedStringElement = (SelectableTextAnnotatedStringElement) other;
        return Intrinsics.m123810e(this.color, selectableTextAnnotatedStringElement.color) && Intrinsics.m123810e(this.text, selectableTextAnnotatedStringElement.text) && Intrinsics.m123810e(this.style, selectableTextAnnotatedStringElement.style) && Intrinsics.m123810e(this.placeholders, selectableTextAnnotatedStringElement.placeholders) && Intrinsics.m123810e(this.fontFamilyResolver, selectableTextAnnotatedStringElement.fontFamilyResolver) && this.onTextLayout == selectableTextAnnotatedStringElement.onTextLayout && C33529t.m99599g(this.overflow, selectableTextAnnotatedStringElement.overflow) && this.softWrap == selectableTextAnnotatedStringElement.softWrap && this.maxLines == selectableTextAnnotatedStringElement.maxLines && this.minLines == selectableTextAnnotatedStringElement.minLines && this.onPlaceholderLayout == selectableTextAnnotatedStringElement.onPlaceholderLayout && Intrinsics.m123810e(this.selectionController, selectableTextAnnotatedStringElement.selectionController);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public int hashCode() {
        int iHashCode = ((((this.text.hashCode() * 31) + this.style.hashCode()) * 31) + this.fontFamilyResolver.hashCode()) * 31;
        Function1<TextLayoutResult, Unit> function1 = this.onTextLayout;
        int iHashCode2 = (((((((((iHashCode + (function1 != null ? function1.hashCode() : 0)) * 31) + C33529t.m99600h(this.overflow)) * 31) + Boolean.hashCode(this.softWrap)) * 31) + this.maxLines) * 31) + this.minLines) * 31;
        List<C81400d.Range<Placeholder>> list = this.placeholders;
        int iHashCode3 = (iHashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        Function1<List<C21063i>, Unit> function12 = this.onPlaceholderLayout;
        int iHashCode4 = (iHashCode3 + (function12 != null ? function12.hashCode() : 0)) * 31;
        C23739g c23739g = this.selectionController;
        int iHashCode5 = (iHashCode4 + (c23739g != null ? c23739g.hashCode() : 0)) * 31;
        InterfaceC3202n0 interfaceC3202n0 = this.color;
        return iHashCode5 + (interfaceC3202n0 != null ? interfaceC3202n0.hashCode() : 0);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }

    @NotNull
    public String toString() {
        return "SelectableTextAnnotatedStringElement(text=" + ((Object) this.text) + ", style=" + this.style + ", fontFamilyResolver=" + this.fontFamilyResolver + ", onTextLayout=" + this.onTextLayout + ", overflow=" + ((Object) C33529t.m99601i(this.overflow)) + ", softWrap=" + this.softWrap + ", maxLines=" + this.maxLines + ", minLines=" + this.minLines + ", placeholders=" + this.placeholders + ", onPlaceholderLayout=" + this.onPlaceholderLayout + ", selectionController=" + this.selectionController + ", color=" + this.color + ')';
    }

    public /* synthetic */ SelectableTextAnnotatedStringElement(C81400d c81400d, TextStyle textStyle, AbstractC7402n.b bVar, Function1 function1, int i14, boolean z14, int i15, int i16, List list, Function1 function12, C23739g c23739g, InterfaceC3202n0 interfaceC3202n0, int i17, DefaultConstructorMarker defaultConstructorMarker) {
        this(c81400d, textStyle, bVar, (i17 & 8) != 0 ? null : function1, (i17 & 16) != 0 ? C33529t.INSTANCE.m99603a() : i14, (i17 & 32) != 0 ? true : z14, (i17 & 64) != 0 ? Integer.MAX_VALUE : i15, (i17 & 128) != 0 ? 1 : i16, (i17 & 256) != 0 ? null : list, (i17 & 512) != 0 ? null : function12, (i17 & 1024) != 0 ? null : c23739g, (i17 & 2048) != 0 ? null : interfaceC3202n0, null);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    @NotNull
    /* renamed from: create */
    public C2576a getNode() {
        return new C2576a(this.text, this.style, this.fontFamilyResolver, this.onTextLayout, this.overflow, this.softWrap, this.maxLines, this.minLines, this.placeholders, this.onPlaceholderLayout, this.selectionController, this.color, null, 4096, null);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void update(@NotNull C2576a node) {
        node.m9834H1(this.text, this.style, this.placeholders, this.minLines, this.maxLines, this.softWrap, this.fontFamilyResolver, this.overflow, this.onTextLayout, this.onPlaceholderLayout, this.selectionController, this.color);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private SelectableTextAnnotatedStringElement(C81400d c81400d, TextStyle textStyle, AbstractC7402n.b bVar, Function1<? super TextLayoutResult, Unit> function1, int i14, boolean z14, int i15, int i16, List<C81400d.Range<Placeholder>> list, Function1<? super List<C21063i>, Unit> function12, C23739g c23739g, InterfaceC3202n0 interfaceC3202n0) {
        this.text = c81400d;
        this.style = textStyle;
        this.fontFamilyResolver = bVar;
        this.onTextLayout = function1;
        this.overflow = i14;
        this.softWrap = z14;
        this.maxLines = i15;
        this.minLines = i16;
        this.placeholders = list;
        this.onPlaceholderLayout = function12;
        this.selectionController = c23739g;
        this.color = interfaceC3202n0;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void inspectableProperties(@NotNull C3523r1 c3523r1) {
    }
}
