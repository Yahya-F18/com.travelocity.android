package androidx.compose.p019ui.layout;

import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.node.AbstractC3382h;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p461o1.C56809a;

/* compiled from: MeasureScope.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001JN\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u00052\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJk\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u00052\u001b\b\u0002\u0010\u0011\u001a\u0015\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0002\b\u000b2\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/s;", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "", "Landroidx/compose/ui/layout/a;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/c1$a;", "", "Lkotlin/ExtensionFunctionType;", "placementBlock", "Landroidx/compose/ui/layout/l0;", "e1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/l0;", "Landroidx/compose/ui/layout/g1;", "rulers", "C1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/l0;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.layout.m0 */
/* loaded from: classes.dex */
public interface InterfaceC3327m0 extends InterfaceC3340s {

    /* compiled from: MeasureScope.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.layout.m0$a */
    public static final class a {
    }

    /* compiled from: MeasureScope.kt */
    @Metadata(m122959d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR&\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R-\u0010\u001c\u001a\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0015¢\u0006\u0002\b\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"androidx/compose/ui/layout/m0$b", "Landroidx/compose/ui/layout/l0;", "", "x", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getWidth", "()I", OTUXParamsKeys.OT_UX_WIDTH, "b", "getHeight", OTUXParamsKeys.OT_UX_HEIGHT, "", "Landroidx/compose/ui/layout/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/Map;", Defaults.ABLY_VERSION_PARAM, "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/g1;", "Lkotlin/ExtensionFunctionType;", "d", "Lkotlin/jvm/functions/Function1;", "w", "()Lkotlin/jvm/functions/Function1;", "rulers", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.layout.m0$b */
    public static final class b implements InterfaceC3324l0 {

        /* renamed from: a, reason: from kotlin metadata */
        public final int width;

        /* renamed from: b, reason: from kotlin metadata */
        public final int height;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final Map<AbstractC3290a, Integer> alignmentLines;

        /* renamed from: d, reason: from kotlin metadata */
        public final Function1<InterfaceC3310g1, Unit> rulers;

        /* renamed from: e */
        public final /* synthetic */ int f18876e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC3327m0 f18877f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC3298c1.a, Unit> f18878g;

        /* JADX WARN: Multi-variable type inference failed */
        public b(int i14, int i15, Map<AbstractC3290a, Integer> map, Function1<? super InterfaceC3310g1, Unit> function1, InterfaceC3327m0 interfaceC3327m0, Function1<? super AbstractC3298c1.a, Unit> function12) {
            this.f18876e = i14;
            this.f18877f = interfaceC3327m0;
            this.f18878g = function12;
            this.width = i14;
            this.height = i15;
            this.alignmentLines = map;
            this.rulers = function1;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        public int getHeight() {
            return this.height;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        public int getWidth() {
            return this.width;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        @NotNull
        /* renamed from: v */
        public Map<AbstractC3290a, Integer> mo7684v() {
            return this.alignmentLines;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        /* renamed from: w */
        public Function1<InterfaceC3310g1, Unit> mo7685w() {
            return this.rulers;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        /* renamed from: x */
        public void mo7686x() {
            InterfaceC3327m0 interfaceC3327m0 = this.f18877f;
            if (interfaceC3327m0 instanceof AbstractC3382h) {
                this.f18878g.invoke(((AbstractC3382h) interfaceC3327m0).getPlacementScope());
            } else {
                this.f18878g.invoke(new C3319j1(this.f18876e, this.f18877f.getLayoutDirection()));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: T0 */
    static /* synthetic */ InterfaceC3324l0 m14130T0(InterfaceC3327m0 interfaceC3327m0, int i14, int i15, Map map, Function1 function1, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: layout");
        }
        if ((i16 & 4) != 0) {
            map = C41077t.m123590j();
        }
        return interfaceC3327m0.mo8221e1(i14, i15, map, function1);
    }

    @NotNull
    /* renamed from: C1 */
    default InterfaceC3324l0 mo8219C1(int width, int height, @NotNull Map<AbstractC3290a, Integer> alignmentLines, Function1<? super InterfaceC3310g1, Unit> rulers, @NotNull Function1<? super AbstractC3298c1.a, Unit> placementBlock) {
        if (!((width & DefaultPolylineConfiguration.color) == 0 && ((-16777216) & height) == 0)) {
            C56809a.m177183b("Size(" + width + " x " + height + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new b(width, height, alignmentLines, rulers, this, placementBlock);
    }

    @NotNull
    /* renamed from: e1 */
    default InterfaceC3324l0 mo8221e1(int width, int height, @NotNull Map<AbstractC3290a, Integer> alignmentLines, @NotNull Function1<? super AbstractC3298c1.a, Unit> placementBlock) {
        return mo8219C1(width, height, alignmentLines, null, placementBlock);
    }
}
