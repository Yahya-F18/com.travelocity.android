package androidx.compose.foundation.lazy.layout;

import androidx.compose.p019ui.layout.AbstractC3290a;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3310g1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3328m1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;

/* compiled from: LazyLayoutMeasureScope.kt */
@Metadata(m122959d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJl\u0010\u0017\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0\f2\u001b\b\u0002\u0010\u0013\u001a\u0015\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000f¢\u0006\u0002\b\u00122\u0017\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0002\b\u0012H\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0018JO\u0010\u0019\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0\f2\u0017\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0002\b\u0012H\u0096\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\t*\u00020\u001bH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\t*\u00020\u001eH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020!*\u00020\u001bH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020!*\u00020\u001eH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b$\u0010%J(\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)2\u0006\u0010&\u001a\u00020\t2\u0006\u0010(\u001a\u00020'H\u0016ø\u0001\u0000¢\u0006\u0004\b+\u0010,J\u0016\u0010-\u001a\u00020\u001b*\u00020\u001eH\u0016ø\u0001\u0000¢\u0006\u0004\b-\u0010%J\u0019\u0010.\u001a\u00020\u001b*\u00020\tH\u0016ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b.\u0010/J\u0019\u00100\u001a\u00020\u001b*\u00020!H\u0016ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b0\u0010#J\u0019\u00101\u001a\u00020\u001e*\u00020!H\u0016ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b1\u00102J\u0016\u00103\u001a\u00020\u001e*\u00020\u001bH\u0016ø\u0001\u0000¢\u0006\u0004\b3\u00102J\u0016\u00106\u001a\u000205*\u000204H\u0016ø\u0001\u0000¢\u0006\u0004\b6\u00107J\u0016\u00108\u001a\u000204*\u000205H\u0016ø\u0001\u0000¢\u0006\u0004\b8\u00107R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R<\u0010E\u001a*\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)0Aj\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)`B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010H\u001a\u00020!8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0014\u0010J\u001a\u00020!8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bI\u0010GR\u0014\u0010N\u001a\u00020K8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0014\u0010R\u001a\u00020O8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bP\u0010Q\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006S"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/y;", "Landroidx/compose/foundation/lazy/layout/x;", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/foundation/lazy/layout/q;", "itemContentFactory", "Landroidx/compose/ui/layout/m1;", "subcomposeMeasureScope", "<init>", "(Landroidx/compose/foundation/lazy/layout/q;Landroidx/compose/ui/layout/m1;)V", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "", "Landroidx/compose/ui/layout/a;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/g1;", "", "Lkotlin/ExtensionFunctionType;", "rulers", "Landroidx/compose/ui/layout/c1$a;", "placementBlock", "Landroidx/compose/ui/layout/l0;", "C1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/l0;", "e1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/l0;", "Ll2/h;", "S0", "(F)I", "Ll2/v;", "B1", "(J)I", "", "w1", "(F)F", "X0", "(J)F", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Ll2/b;", "constraints", "", "Landroidx/compose/ui/layout/c1;", "S", "(IJ)Ljava/util/List;", "o", "w", "(I)F", "x", "q", "(F)J", "B", "Ll2/k;", "Ld1/m;", "A", "(J)J", "n", "d", "Landroidx/compose/foundation/lazy/layout/q;", "e", "Landroidx/compose/ui/layout/m1;", "Landroidx/compose/foundation/lazy/layout/s;", PhoneLaunchActivity.TAG, "Landroidx/compose/foundation/lazy/layout/s;", "itemProvider", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "g", "Ljava/util/HashMap;", "placeablesCache", "getDensity", "()F", "density", "t1", "fontScale", "", "N0", "()Z", "isLookingAhead", "Ll2/t;", "getLayoutDirection", "()Ll2/t;", "layoutDirection", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.layout.y */
/* loaded from: classes.dex */
public final class C2197y implements InterfaceC2195x, InterfaceC3327m0 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C2181q itemContentFactory;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3328m1 subcomposeMeasureScope;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2185s itemProvider;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final HashMap<Integer, List<AbstractC3298c1>> placeablesCache = new HashMap<>();

    public C2197y(@NotNull C2181q c2181q, @NotNull InterfaceC3328m1 interfaceC3328m1) {
        this.itemContentFactory = c2181q;
        this.subcomposeMeasureScope = interfaceC3328m1;
        this.itemProvider = c2181q.m8170d().invoke();
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2195x, p396l2.InterfaceC42755d
    /* renamed from: A */
    public long mo6753A(long j14) {
        return this.subcomposeMeasureScope.mo6753A(j14);
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2195x, p396l2.InterfaceC42763l
    /* renamed from: B */
    public long mo6754B(float f14) {
        return this.subcomposeMeasureScope.mo6754B(f14);
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: B1 */
    public int mo6755B1(long j14) {
        return this.subcomposeMeasureScope.mo6755B1(j14);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3327m0
    @NotNull
    /* renamed from: C1 */
    public InterfaceC3324l0 mo8219C1(int width, int height, @NotNull Map<AbstractC3290a, Integer> alignmentLines, Function1<? super InterfaceC3310g1, Unit> rulers, @NotNull Function1<? super AbstractC3298c1.a, Unit> placementBlock) {
        return this.subcomposeMeasureScope.mo8219C1(width, height, alignmentLines, rulers, placementBlock);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3340s
    /* renamed from: N0 */
    public boolean mo8220N0() {
        return this.subcomposeMeasureScope.mo8220N0();
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2195x
    @NotNull
    /* renamed from: S */
    public List<AbstractC3298c1> mo8217S(int index, long constraints) {
        List<AbstractC3298c1> list = this.placeablesCache.get(Integer.valueOf(index));
        if (list != null) {
            return list;
        }
        Object objMo7894c = this.itemProvider.mo7894c(index);
        List<InterfaceC3318j0> listMo13950C0 = this.subcomposeMeasureScope.mo13950C0(objMo7894c, this.itemContentFactory.m8168b(index, objMo7894c, this.itemProvider.mo7895d(index)));
        int size = listMo13950C0.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i14 = 0; i14 < size; i14++) {
            arrayList.add(listMo13950C0.get(i14).mo14089Y0(constraints));
        }
        this.placeablesCache.put(Integer.valueOf(index), arrayList);
        return arrayList;
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: S0 */
    public int mo6757S0(float f14) {
        return this.subcomposeMeasureScope.mo6757S0(f14);
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: X0 */
    public float mo6758X0(long j14) {
        return this.subcomposeMeasureScope.mo6758X0(j14);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3327m0
    @NotNull
    /* renamed from: e1 */
    public InterfaceC3324l0 mo8221e1(int width, int height, @NotNull Map<AbstractC3290a, Integer> alignmentLines, @NotNull Function1<? super AbstractC3298c1.a, Unit> placementBlock) {
        return this.subcomposeMeasureScope.mo8221e1(width, height, alignmentLines, placementBlock);
    }

    @Override // p396l2.InterfaceC42755d
    public float getDensity() {
        return this.subcomposeMeasureScope.getDensity();
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3340s
    @NotNull
    public EnumC42771t getLayoutDirection() {
        return this.subcomposeMeasureScope.getLayoutDirection();
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2195x, p396l2.InterfaceC42755d
    /* renamed from: n */
    public long mo6760n(long j14) {
        return this.subcomposeMeasureScope.mo6760n(j14);
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2195x, p396l2.InterfaceC42763l
    /* renamed from: o */
    public float mo6761o(long j14) {
        return this.subcomposeMeasureScope.mo6761o(j14);
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2195x, p396l2.InterfaceC42755d
    /* renamed from: q */
    public long mo6762q(float f14) {
        return this.subcomposeMeasureScope.mo6762q(f14);
    }

    @Override // p396l2.InterfaceC42763l
    /* renamed from: t1 */
    public float getFontScale() {
        return this.subcomposeMeasureScope.getFontScale();
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2195x, p396l2.InterfaceC42755d
    /* renamed from: w */
    public float mo6764w(int i14) {
        return this.subcomposeMeasureScope.mo6764w(i14);
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: w1 */
    public float mo6765w1(float f14) {
        return this.subcomposeMeasureScope.mo6765w1(f14);
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2195x, p396l2.InterfaceC42755d
    /* renamed from: x */
    public float mo6766x(float f14) {
        return this.subcomposeMeasureScope.mo6766x(f14);
    }
}
