package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.InterfaceC2150a0;
import androidx.compose.foundation.lazy.layout.InterfaceC2191v;
import androidx.compose.foundation.lazy.layout.InterfaceC2195x;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;

/* compiled from: LazyGridMeasuredItemProvider.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ2\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014Jb\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H&ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010 R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010!R\u0011\u0010%\u001a\u00020\"8F¢\u0006\u0006\u001a\u0004\b#\u0010$\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006&"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/w;", "Landroidx/compose/foundation/lazy/layout/a0;", "Landroidx/compose/foundation/lazy/grid/v;", "Landroidx/compose/foundation/lazy/grid/l;", "itemProvider", "Landroidx/compose/foundation/lazy/layout/x;", "measureScope", "", "defaultMainAxisSpacing", "<init>", "(Landroidx/compose/foundation/lazy/grid/l;Landroidx/compose/foundation/lazy/layout/x;I)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "lane", "span", "Ll2/b;", "constraints", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(IIIJ)Landroidx/compose/foundation/lazy/grid/v;", "mainAxisSpacing", "d", "(IJIII)Landroidx/compose/foundation/lazy/grid/v;", "", Element.JSON_PROPERTY_KEY, "contentType", "crossAxisSize", "", "Landroidx/compose/ui/layout/c1;", "placeables", "b", "(ILjava/lang/Object;Ljava/lang/Object;IILjava/util/List;JII)Landroidx/compose/foundation/lazy/grid/v;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/lazy/grid/l;", "Landroidx/compose/foundation/lazy/layout/x;", "I", "Landroidx/compose/foundation/lazy/layout/v;", "e", "()Landroidx/compose/foundation/lazy/layout/v;", "keyIndexMap", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.grid.w */
/* loaded from: classes.dex */
public abstract class AbstractC2127w implements InterfaceC2150a0<C2126v> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2116l itemProvider;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2195x measureScope;

    /* renamed from: c, reason: from kotlin metadata */
    public final int defaultMainAxisSpacing;

    public AbstractC2127w(@NotNull InterfaceC2116l interfaceC2116l, @NotNull InterfaceC2195x interfaceC2195x, int i14) {
        this.itemProvider = interfaceC2116l;
        this.measureScope = interfaceC2195x;
        this.defaultMainAxisSpacing = i14;
    }

    @NotNull
    /* renamed from: b */
    public abstract C2126v mo7906b(int index, @NotNull Object key, Object contentType, int crossAxisSize, int mainAxisSpacing, @NotNull List<? extends AbstractC3298c1> placeables, long constraints, int lane, int span);

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2150a0
    @NotNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public C2126v mo7951a(int index, int lane, int span, long constraints) {
        return m7953d(index, constraints, lane, span, this.defaultMainAxisSpacing);
    }

    @NotNull
    /* renamed from: d */
    public final C2126v m7953d(int index, long constraints, int lane, int span, int mainAxisSpacing) {
        int iM134728m;
        Object objMo7894c = this.itemProvider.mo7894c(index);
        Object objMo7895d = this.itemProvider.mo7895d(index);
        List<AbstractC3298c1> listMo8217S = this.measureScope.mo8217S(index, constraints);
        if (C42753b.m134725j(constraints)) {
            iM134728m = C42753b.m134729n(constraints);
        } else {
            if (!C42753b.m134724i(constraints)) {
                throw new IllegalArgumentException("does not have fixed height");
            }
            iM134728m = C42753b.m134728m(constraints);
        }
        return mo7906b(index, objMo7894c, objMo7895d, iM134728m, mainAxisSpacing, listMo8217S, constraints, lane, span);
    }

    @NotNull
    /* renamed from: e */
    public final InterfaceC2191v m7954e() {
        return this.itemProvider.mo7890a();
    }
}
