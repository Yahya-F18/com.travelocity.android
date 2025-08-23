package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3338r;
import androidx.compose.p019ui.layout.InterfaceC3340s;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.EnumC42771t;

/* compiled from: Column.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000b\u001a\u00020\n*\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\r\u001a\u00020\n*\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\fJ/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016Ji\u0010 \u001a\u00020\u001f2\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00172\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010!J=\u0010)\u001a\u00020(2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\n2\u0006\u0010%\u001a\u00020\n2\u0006\u0010'\u001a\u00020&H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b)\u0010*J,\u0010/\u001a\u00020\u001f*\u00020\u00122\f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+2\u0006\u0010.\u001a\u00020(H\u0016ø\u0001\u0001¢\u0006\u0004\b/\u00100J)\u00104\u001a\u00020\n*\u0002012\f\u0010-\u001a\b\u0012\u0004\u0012\u0002020+2\u0006\u00103\u001a\u00020\nH\u0016¢\u0006\u0004\b4\u00105J)\u00107\u001a\u00020\n*\u0002012\f\u0010-\u001a\b\u0012\u0004\u0012\u0002020+2\u0006\u00106\u001a\u00020\nH\u0016¢\u0006\u0004\b7\u00105J)\u00108\u001a\u00020\n*\u0002012\f\u0010-\u001a\b\u0012\u0004\u0012\u0002020+2\u0006\u00103\u001a\u00020\nH\u0016¢\u0006\u0004\b8\u00105J)\u00109\u001a\u00020\n*\u0002012\f\u0010-\u001a\b\u0012\u0004\u0012\u0002020+2\u0006\u00106\u001a\u00020\nH\u0016¢\u0006\u0004\b9\u00105J\u0010\u0010;\u001a\u00020:HÖ\u0001¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b=\u0010>J\u001a\u0010A\u001a\u00020&2\b\u0010@\u001a\u0004\u0018\u00010?HÖ\u0003¢\u0006\u0004\bA\u0010BJ9\u0010H\u001a\u00020\n2\u0006\u0010C\u001a\u00020\t2\b\u0010E\u001a\u0004\u0018\u00010D2\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bH\u0010IR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010JR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010K\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006L"}, m122960d2 = {"Landroidx/compose/foundation/layout/ColumnMeasurePolicy;", "Landroidx/compose/ui/layout/k0;", "Landroidx/compose/foundation/layout/k1;", "Landroidx/compose/foundation/layout/g$m;", "verticalArrangement", "Landroidx/compose/ui/c$b;", "horizontalAlignment", "<init>", "(Landroidx/compose/foundation/layout/g$m;Landroidx/compose/ui/c$b;)V", "Landroidx/compose/ui/layout/c1;", "", "j", "(Landroidx/compose/ui/layout/c1;)I", "g", "mainAxisLayoutSize", "", "childrenMainAxisSize", "mainAxisPositions", "Landroidx/compose/ui/layout/m0;", "measureScope", "", "b", "(I[I[ILandroidx/compose/ui/layout/m0;)V", "", "placeables", "beforeCrossAxisAlignmentLine", "crossAxisLayoutSize", "crossAxisOffset", "currentLineIndex", "startIndex", "endIndex", "Landroidx/compose/ui/layout/l0;", "i", "([Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/m0;I[III[IIII)Landroidx/compose/ui/layout/l0;", "mainAxisMin", "crossAxisMin", "mainAxisMax", "crossAxisMax", "", "isPrioritizing", "Ll2/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IIIIZ)J", "", "Landroidx/compose/ui/layout/j0;", "measurables", "constraints", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/m0;Ljava/util/List;J)Landroidx/compose/ui/layout/l0;", "Landroidx/compose/ui/layout/s;", "Landroidx/compose/ui/layout/r;", OTUXParamsKeys.OT_UX_HEIGHT, "e", "(Landroidx/compose/ui/layout/s;Ljava/util/List;I)I", OTUXParamsKeys.OT_UX_WIDTH, "d", "h", PhoneLaunchActivity.TAG, "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "placeable", "Landroidx/compose/foundation/layout/m1;", "parentData", "Ll2/t;", "layoutDirection", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/ui/layout/c1;Landroidx/compose/foundation/layout/m1;IILl2/t;)I", "Landroidx/compose/foundation/layout/g$m;", "Landroidx/compose/ui/c$b;", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
public final /* data */ class ColumnMeasurePolicy implements InterfaceC3321k0, InterfaceC2023k1 {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final C2008g.m verticalArrangement;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC3070c.b horizontalAlignment;

    /* compiled from: Column.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.ColumnMeasurePolicy$a */
    public static final class C1973a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1[] f9942d;

        /* renamed from: e */
        public final /* synthetic */ ColumnMeasurePolicy f9943e;

        /* renamed from: f */
        public final /* synthetic */ int f9944f;

        /* renamed from: g */
        public final /* synthetic */ int f9945g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC3327m0 f9946h;

        /* renamed from: i */
        public final /* synthetic */ int[] f9947i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1973a(AbstractC3298c1[] abstractC3298c1Arr, ColumnMeasurePolicy columnMeasurePolicy, int i14, int i15, InterfaceC3327m0 interfaceC3327m0, int[] iArr) {
            super(1);
            this.f9942d = abstractC3298c1Arr;
            this.f9943e = columnMeasurePolicy;
            this.f9944f = i14;
            this.f9945g = i15;
            this.f9946h = interfaceC3327m0;
            this.f9947i = iArr;
        }

        /* renamed from: a */
        public final void m7222a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1[] abstractC3298c1Arr = this.f9942d;
            ColumnMeasurePolicy columnMeasurePolicy = this.f9943e;
            int i14 = this.f9944f;
            int i15 = this.f9945g;
            InterfaceC3327m0 interfaceC3327m0 = this.f9946h;
            int[] iArr = this.f9947i;
            int length = abstractC3298c1Arr.length;
            int i16 = 0;
            int i17 = 0;
            while (i16 < length) {
                AbstractC3298c1 abstractC3298c1 = abstractC3298c1Arr[i16];
                Intrinsics.m123812g(abstractC3298c1);
                AbstractC3298c1.a.m14004i(aVar, abstractC3298c1, columnMeasurePolicy.m7221v(abstractC3298c1, C2020j1.m7505d(abstractC3298c1), i14, i15, interfaceC3327m0.getLayoutDirection()), iArr[i17], 0.0f, 4, null);
                i16++;
                i17++;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m7222a(aVar);
            return Unit.f159932a;
        }
    }

    public ColumnMeasurePolicy(@NotNull C2008g.m mVar, @NotNull InterfaceC3070c.b bVar) {
        this.verticalArrangement = mVar;
        this.horizontalAlignment = bVar;
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2023k1
    /* renamed from: a */
    public long mo7216a(int mainAxisMin, int crossAxisMin, int mainAxisMax, int crossAxisMax, boolean isPrioritizing) {
        return C2036p.m7540b(isPrioritizing, mainAxisMin, crossAxisMin, mainAxisMax, crossAxisMax);
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2023k1
    /* renamed from: b */
    public void mo7217b(int mainAxisLayoutSize, @NotNull int[] childrenMainAxisSize, @NotNull int[] mainAxisPositions, @NotNull InterfaceC3327m0 measureScope) {
        this.verticalArrangement.mo7443c(measureScope, mainAxisLayoutSize, childrenMainAxisSize, mainAxisPositions);
    }

    /* JADX WARN: Failed to inline method: androidx.compose.foundation.layout.l1.b(androidx.compose.foundation.layout.k1, int, int, int, int, int, androidx.compose.ui.layout.m0, java.util.List, androidx.compose.ui.layout.c1[], int, int, int[], int, int, java.lang.Object):androidx.compose.ui.layout.l0 */
    /* JADX WARN: Method inline failed with exception
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList.removeIf(ArrayList.java:1685)
    	at java.base/java.util.ArrayList.removeIf(ArrayList.java:1660)
    	at jadx.core.dex.instructions.args.SSAVar.removeUse(SSAVar.java:139)
    	at jadx.core.utils.InsnRemover.unbindArgUsage(InsnRemover.java:170)
    	at jadx.core.dex.nodes.InsnNode.replaceArg(InsnNode.java:137)
    	at jadx.core.dex.nodes.InsnNode.replaceArg(InsnNode.java:141)
    	at jadx.core.dex.regions.conditions.IfCondition.replaceArg(IfCondition.java:270)
    	at jadx.core.dex.instructions.mods.TernaryInsn.replaceArg(TernaryInsn.java:67)
    	at jadx.core.dex.nodes.InsnNode.replaceArg(InsnNode.java:141)
    	at jadx.core.dex.visitors.InlineMethods.replaceRegs(InlineMethods.java:127)
    	at jadx.core.dex.visitors.InlineMethods.inlineMethod(InlineMethods.java:86)
    	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:78)
    	at jadx.core.dex.visitors.InlineMethods.visit(InlineMethods.java:50)
     */
    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    @NotNull
    /* renamed from: c */
    public InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends InterfaceC3318j0> list, long j14) {
        return C2026l1.m7516b(this, C42753b.m134728m(j14), C42753b.m134729n(j14), C42753b.m134726k(j14), C42753b.m134727l(j14), interfaceC3327m0.mo6757S0(this.verticalArrangement.getSpacing()), interfaceC3327m0, list, new AbstractC3298c1[list.size()], 0, list.size(), null, 0, 3072, null);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: d */
    public int mo6307d(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        return C2045s0.f10281a.m7598g(list, i14, interfaceC3340s.mo6757S0(this.verticalArrangement.getSpacing()));
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: e */
    public int mo6308e(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        return C2045s0.f10281a.m7599h(list, i14, interfaceC3340s.mo6757S0(this.verticalArrangement.getSpacing()));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ColumnMeasurePolicy)) {
            return false;
        }
        ColumnMeasurePolicy columnMeasurePolicy = (ColumnMeasurePolicy) other;
        return Intrinsics.m123810e(this.verticalArrangement, columnMeasurePolicy.verticalArrangement) && Intrinsics.m123810e(this.horizontalAlignment, columnMeasurePolicy.horizontalAlignment);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: f */
    public int mo6309f(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        return C2045s0.f10281a.m7596e(list, i14, interfaceC3340s.mo6757S0(this.verticalArrangement.getSpacing()));
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2023k1
    /* renamed from: g */
    public int mo7218g(@NotNull AbstractC3298c1 abstractC3298c1) {
        return abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: h */
    public int mo6310h(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        return C2045s0.f10281a.m7597f(list, i14, interfaceC3340s.mo6757S0(this.verticalArrangement.getSpacing()));
    }

    public int hashCode() {
        return (this.verticalArrangement.hashCode() * 31) + this.horizontalAlignment.hashCode();
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2023k1
    @NotNull
    /* renamed from: i */
    public InterfaceC3324l0 mo7219i(@NotNull AbstractC3298c1[] placeables, @NotNull InterfaceC3327m0 measureScope, int beforeCrossAxisAlignmentLine, @NotNull int[] mainAxisPositions, int mainAxisLayoutSize, int crossAxisLayoutSize, int[] crossAxisOffset, int currentLineIndex, int startIndex, int endIndex) {
        return InterfaceC3327m0.m14130T0(measureScope, crossAxisLayoutSize, mainAxisLayoutSize, null, new C1973a(placeables, this, crossAxisLayoutSize, beforeCrossAxisAlignmentLine, measureScope, mainAxisPositions), 4, null);
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2023k1
    /* renamed from: j */
    public int mo7220j(@NotNull AbstractC3298c1 abstractC3298c1) {
        return abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
    }

    @NotNull
    public String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.verticalArrangement + ", horizontalAlignment=" + this.horizontalAlignment + ')';
    }

    /* renamed from: v */
    public final int m7221v(AbstractC3298c1 placeable, RowColumnParentData parentData, int crossAxisLayoutSize, int beforeCrossAxisAlignmentLine, EnumC42771t layoutDirection) {
        AbstractC2050u crossAxisAlignment = parentData != null ? parentData.getCrossAxisAlignment() : null;
        return crossAxisAlignment != null ? crossAxisAlignment.mo7613a(crossAxisLayoutSize - placeable.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), layoutDirection, placeable, beforeCrossAxisAlignmentLine) : this.horizontalAlignment.mo12813a(0, crossAxisLayoutSize - placeable.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), layoutDirection);
    }
}
