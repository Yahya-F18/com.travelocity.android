package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.modifiers.C2577b;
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

/* compiled from: TextAnnotatedStringElement.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BÇ\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011\u0012\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0018\u00010\u0014\u0012\u001e\b\u0002\u0010\u0019\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0014\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\u0016\b\u0002\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u0002H\u0016¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010'H\u0096\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0011H\u0016¢\u0006\u0004\b+\u0010,J\u0013\u0010.\u001a\u00020\u000b*\u00020-H\u0016¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u00100R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00101R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00102R\"\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00103R\u001a\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u000e\u00104R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00105R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u00104R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00104R\"\u0010\u0017\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00106R*\u0010\u0019\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0014\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00103R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00107R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00108R\"\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00103\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00069"}, m122960d2 = {"Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/text/modifiers/b;", "Lx1/d;", TextNodeElement.JSON_PROPERTY_TEXT, "Lx1/v0;", "style", "Lc2/n$b;", "fontFamilyResolver", "Lkotlin/Function1;", "Lx1/o0;", "", "onTextLayout", "Li2/t;", HeadingElement.JSON_PROPERTY_OVERFLOW, "", "softWrap", "", "maxLines", "minLines", "", "Lx1/d$c;", "Lx1/x;", "placeholders", "Ld1/i;", "onPlaceholderLayout", "Le0/g;", "selectionController", "Landroidx/compose/ui/graphics/n0;", "color", "Landroidx/compose/foundation/text/modifiers/b$a;", "onShowTranslation", "<init>", "(Lx1/d;Lx1/v0;Lc2/n$b;Lkotlin/jvm/functions/Function1;IZIILjava/util/List;Lkotlin/jvm/functions/Function1;Le0/g;Landroidx/compose/ui/graphics/n0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "create", "()Landroidx/compose/foundation/text/modifiers/b;", "node", "update", "(Landroidx/compose/foundation/text/modifiers/b;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Landroidx/compose/ui/platform/r1;", "inspectableProperties", "(Landroidx/compose/ui/platform/r1;)V", "Lx1/d;", "Lx1/v0;", "Lc2/n$b;", "Lkotlin/jvm/functions/Function1;", "I", "Z", "Ljava/util/List;", "Le0/g;", "Landroidx/compose/ui/graphics/n0;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
public final class TextAnnotatedStringElement extends ModifierNodeElement<C2577b> {
    public static final int $stable = 0;
    private final InterfaceC3202n0 color;

    @NotNull
    private final AbstractC7402n.b fontFamilyResolver;
    private final int maxLines;
    private final int minLines;
    private final Function1<List<C21063i>, Unit> onPlaceholderLayout;
    private final Function1<C2577b.TextSubstitutionValue, Unit> onShowTranslation;
    private final Function1<TextLayoutResult, Unit> onTextLayout;
    private final int overflow;
    private final List<C81400d.Range<Placeholder>> placeholders;
    private final C23739g selectionController;
    private final boolean softWrap;

    @NotNull
    private final TextStyle style;

    @NotNull
    private final C81400d text;

    public /* synthetic */ TextAnnotatedStringElement(C81400d c81400d, TextStyle textStyle, AbstractC7402n.b bVar, Function1 function1, int i14, boolean z14, int i15, int i16, List list, Function1 function12, C23739g c23739g, InterfaceC3202n0 interfaceC3202n0, Function1 function13, DefaultConstructorMarker defaultConstructorMarker) {
        this(c81400d, textStyle, bVar, function1, i14, z14, i15, i16, list, function12, c23739g, interfaceC3202n0, function13);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextAnnotatedStringElement)) {
            return false;
        }
        TextAnnotatedStringElement textAnnotatedStringElement = (TextAnnotatedStringElement) other;
        return Intrinsics.m123810e(this.color, textAnnotatedStringElement.color) && Intrinsics.m123810e(this.text, textAnnotatedStringElement.text) && Intrinsics.m123810e(this.style, textAnnotatedStringElement.style) && Intrinsics.m123810e(this.placeholders, textAnnotatedStringElement.placeholders) && Intrinsics.m123810e(this.fontFamilyResolver, textAnnotatedStringElement.fontFamilyResolver) && this.onTextLayout == textAnnotatedStringElement.onTextLayout && this.onShowTranslation == textAnnotatedStringElement.onShowTranslation && C33529t.m99599g(this.overflow, textAnnotatedStringElement.overflow) && this.softWrap == textAnnotatedStringElement.softWrap && this.maxLines == textAnnotatedStringElement.maxLines && this.minLines == textAnnotatedStringElement.minLines && this.onPlaceholderLayout == textAnnotatedStringElement.onPlaceholderLayout && Intrinsics.m123810e(this.selectionController, textAnnotatedStringElement.selectionController);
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
        int iHashCode6 = (iHashCode5 + (interfaceC3202n0 != null ? interfaceC3202n0.hashCode() : 0)) * 31;
        Function1<C2577b.TextSubstitutionValue, Unit> function13 = this.onShowTranslation;
        return iHashCode6 + (function13 != null ? function13.hashCode() : 0);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }

    public /* synthetic */ TextAnnotatedStringElement(C81400d c81400d, TextStyle textStyle, AbstractC7402n.b bVar, Function1 function1, int i14, boolean z14, int i15, int i16, List list, Function1 function12, C23739g c23739g, InterfaceC3202n0 interfaceC3202n0, Function1 function13, int i17, DefaultConstructorMarker defaultConstructorMarker) {
        this(c81400d, textStyle, bVar, (i17 & 8) != 0 ? null : function1, (i17 & 16) != 0 ? C33529t.INSTANCE.m99603a() : i14, (i17 & 32) != 0 ? true : z14, (i17 & 64) != 0 ? Integer.MAX_VALUE : i15, (i17 & 128) != 0 ? 1 : i16, (i17 & 256) != 0 ? null : list, (i17 & 512) != 0 ? null : function12, (i17 & 1024) != 0 ? null : c23739g, (i17 & 2048) != 0 ? null : interfaceC3202n0, (i17 & 4096) != 0 ? null : function13, null);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    @NotNull
    /* renamed from: create */
    public C2577b getNode() {
        return new C2577b(this.text, this.style, this.fontFamilyResolver, this.onTextLayout, this.overflow, this.softWrap, this.maxLines, this.minLines, this.placeholders, this.onPlaceholderLayout, this.selectionController, this.color, this.onShowTranslation, null);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void update(@NotNull C2577b node) {
        node.m9842O1(node.m9855b2(this.color, this.style), node.m9857d2(this.text), node.m9856c2(this.style, this.placeholders, this.minLines, this.maxLines, this.softWrap, this.fontFamilyResolver, this.overflow), node.m9854a2(this.onTextLayout, this.onPlaceholderLayout, this.selectionController, this.onShowTranslation));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private TextAnnotatedStringElement(C81400d c81400d, TextStyle textStyle, AbstractC7402n.b bVar, Function1<? super TextLayoutResult, Unit> function1, int i14, boolean z14, int i15, int i16, List<C81400d.Range<Placeholder>> list, Function1<? super List<C21063i>, Unit> function12, C23739g c23739g, InterfaceC3202n0 interfaceC3202n0, Function1<? super C2577b.TextSubstitutionValue, Unit> function13) {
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
        this.onShowTranslation = function13;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void inspectableProperties(@NotNull C3523r1 c3523r1) {
    }
}
