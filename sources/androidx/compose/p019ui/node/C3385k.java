package androidx.compose.p019ui.node;

import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3340s;
import androidx.compose.p019ui.node.LayoutNode;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p501p1.InterfaceC59270h0;

/* compiled from: MeasureScopeWithLayoutNode.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a#\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/ui/layout/s;", "scope", "", "Landroidx/compose/ui/layout/j0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/s;)Ljava/util/List;", "Landroidx/compose/ui/node/LayoutNode;", "", "b", "(Landroidx/compose/ui/node/LayoutNode;)Z", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.node.k */
/* loaded from: classes.dex */
public final class C3385k {

    /* compiled from: MeasureScopeWithLayoutNode.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.node.k$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f19173a;

        static {
            int[] iArr = new int[LayoutNode.EnumC3370d.values().length];
            try {
                iArr[LayoutNode.EnumC3370d.LookaheadMeasuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LayoutNode.EnumC3370d.LookaheadLayingOut.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LayoutNode.EnumC3370d.Measuring.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LayoutNode.EnumC3370d.LayingOut.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LayoutNode.EnumC3370d.Idle.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f19173a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final List<List<InterfaceC3318j0>> m14605a(@NotNull InterfaceC3340s interfaceC3340s) {
        Intrinsics.m123813h(interfaceC3340s, "null cannot be cast to non-null type androidx.compose.ui.node.MeasureScopeWithLayoutNode");
        LayoutNode layoutNode = ((InterfaceC59270h0) interfaceC3340s).getLayoutNode();
        boolean zM14606b = m14606b(layoutNode);
        List<LayoutNode> listM14237N = layoutNode.m14237N();
        ArrayList arrayList = new ArrayList(listM14237N.size());
        int size = listM14237N.size();
        for (int i14 = 0; i14 < size; i14++) {
            LayoutNode layoutNode2 = listM14237N.get(i14);
            arrayList.add(zM14606b ? layoutNode2.m14209D() : layoutNode2.m14212E());
        }
        return arrayList;
    }

    /* renamed from: b */
    public static final boolean m14606b(LayoutNode layoutNode) {
        int i14 = a.f19173a[layoutNode.m14256X().ordinal()];
        if (i14 == 1 || i14 == 2) {
            return true;
        }
        if (i14 == 3 || i14 == 4) {
            return false;
        }
        if (i14 != 5) {
            throw new NoWhenBranchMatchedException();
        }
        LayoutNode layoutNodeM14301q0 = layoutNode.m14301q0();
        if (layoutNodeM14301q0 != null) {
            return m14606b(layoutNodeM14301q0);
        }
        throw new IllegalArgumentException("no parent for idle node");
    }
}
