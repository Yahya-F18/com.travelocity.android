package androidx.compose.p019ui.node;

import androidx.collection.C1760j0;
import androidx.collection.C1768n0;
import androidx.collection.C1770o0;
import androidx.compose.p019ui.layout.AbstractC3290a;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.AbstractC3307f1;
import androidx.compose.p019ui.layout.C3301d1;
import androidx.compose.p019ui.layout.InterfaceC3310g1;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42765n;
import p461o1.C56809a;
import p501p1.AbstractC59248a;
import p501p1.InterfaceC59251b;
import p501p1.InterfaceC59270h0;
import p501p1.InterfaceC59273i0;
import p501p1.PlaceableResult;

/* compiled from: LookaheadDelegate.kt */
@Metadata(m122959d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000f\b \u0018\u0000 o2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001pB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0016\u001a\u00020\n2\u001c\u0010\u0015\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00130\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u00140\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0086\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\nH ¢\u0006\u0004\b\u001e\u0010\u0005J\u0013\u0010 \u001a\u00020\n*\u00020\u001fH\u0004¢\u0006\u0004\b \u0010!Jg\u0010-\u001a\u00020,2\u0006\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u001a2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001a0$2\u0019\u0010)\u001a\u0015\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\n\u0018\u00010&¢\u0006\u0002\b(2\u0017\u0010+\u001a\u0013\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\n0&¢\u0006\u0002\b(H\u0016¢\u0006\u0004\b-\u0010.J\u0019\u00100\u001a\u00020\n2\b\u0010/\u001a\u0004\u0018\u00010,H\u0000¢\u0006\u0004\b0\u00101R\u0018\u00104\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\"\u0010<\u001a\u0002058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010@\u001a\u0002058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b=\u00107\u001a\u0004\b>\u00109\"\u0004\b?\u0010;R\"\u0010D\u001a\u0002058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bA\u00107\u001a\u0004\bB\u00109\"\u0004\bC\u0010;R\u0017\u0010I\u001a\u00020*8\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001e\u0010M\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u001e\u0010O\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010LR:\u0010S\u001a&\u0012\u0004\u0012\u00020\u0006\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00130\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u00140\u0011\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u001a\u0010W\u001a\u00020T8&X¦\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bU\u0010VR\u0016\u0010Z\u001a\u0004\u0018\u00010\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\bX\u0010YR\u0016\u0010\\\u001a\u0004\u0018\u00010\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b[\u0010YR\u0014\u0010^\u001a\u0002058&X¦\u0004¢\u0006\u0006\u001a\u0004\b]\u00109R\u0014\u0010a\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b_\u0010`R\u0014\u0010e\u001a\u00020b8&X¦\u0004¢\u0006\u0006\u001a\u0004\bc\u0010dR\u0011\u0010h\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\bf\u0010gR\u0014\u0010k\u001a\u00020,8 X \u0004¢\u0006\u0006\u001a\u0004\bi\u0010jR\u001a\u0010n\u001a\u0002058VX\u0096\u0004¢\u0006\f\u0012\u0004\bm\u0010\u0005\u001a\u0004\bl\u00109\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006q"}, m122960d2 = {"Landroidx/compose/ui/node/h;", "Landroidx/compose/ui/layout/c1;", "Lp1/h0;", "Lp1/i0;", "<init>", "()V", "Landroidx/compose/ui/layout/f1;", "ruler", "J1", "(Landroidx/compose/ui/layout/f1;)Landroidx/compose/ui/node/h;", "", "T1", "(Landroidx/compose/ui/layout/f1;)V", "Lp1/b1;", "placeableResult", "H1", "(Lp1/b1;)V", "Landroidx/collection/o0;", "Ljava/lang/ref/WeakReference;", "Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/ui/node/WeakReference;", "layoutNodes", "X1", "(Landroidx/collection/o0;)V", "Landroidx/compose/ui/layout/a;", "alignmentLine", "", "Z0", "(Landroidx/compose/ui/layout/a;)I", "G1", "Y1", "Landroidx/compose/ui/node/l;", "S1", "(Landroidx/compose/ui/node/l;)V", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/g1;", "Lkotlin/ExtensionFunctionType;", "rulers", "Landroidx/compose/ui/layout/c1$a;", "placementBlock", "Landroidx/compose/ui/layout/l0;", "C1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/l0;", "result", "I1", "(Landroidx/compose/ui/layout/l0;)V", "i", "Landroidx/compose/ui/layout/g1;", "_rulerScope", "", "j", "Z", "U1", "()Z", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "(Z)V", "isPlacedUnderMotionFrameOfReference", "k", "W1", "a2", "isShallowPlacing", "l", "V1", "Z1", "isPlacingForAlignment", "m", "Landroidx/compose/ui/layout/c1$a;", "P1", "()Landroidx/compose/ui/layout/c1$a;", "placementScope", "Landroidx/collection/j0;", "n", "Landroidx/collection/j0;", "rulerValues", "o", "rulerValuesCache", "Landroidx/collection/n0;", "p", "Landroidx/collection/n0;", "rulerReaders", "Ll2/n;", "Q1", "()J", "position", "K1", "()Landroidx/compose/ui/node/h;", "child", "O1", LocalState.JSON_PROPERTY_PARENT, "M1", "hasMeasureResult", "w0", "()Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "Landroidx/compose/ui/layout/w;", "L1", "()Landroidx/compose/ui/layout/w;", "coordinates", "R1", "()Landroidx/compose/ui/layout/g1;", "rulerScope", "N1", "()Landroidx/compose/ui/layout/l0;", "measureResult", "N0", "isLookingAhead$annotations", "isLookingAhead", "q", "b", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.node.h */
/* loaded from: classes.dex */
public abstract class AbstractC3382h extends AbstractC3298c1 implements InterfaceC59270h0, InterfaceC59273i0 {

    /* renamed from: r */
    @NotNull
    public static final Function1<PlaceableResult, Unit> f19134r = a.f19143d;

    /* renamed from: i, reason: from kotlin metadata */
    public InterfaceC3310g1 _rulerScope;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean isPlacedUnderMotionFrameOfReference;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean isShallowPlacing;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean isPlacingForAlignment;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final AbstractC3298c1.a placementScope = C3301d1.m14029a(this);

    /* renamed from: n, reason: from kotlin metadata */
    public C1760j0<AbstractC3307f1> rulerValues;

    /* renamed from: o, reason: from kotlin metadata */
    public C1760j0<AbstractC3307f1> rulerValuesCache;

    /* renamed from: p, reason: from kotlin metadata */
    public C1768n0<AbstractC3307f1, C1770o0<WeakReference<LayoutNode>>> rulerReaders;

    /* compiled from: LookaheadDelegate.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lp1/b1;", "result", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lp1/b1;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.node.h$a */
    public static final class a extends Lambda implements Function1<PlaceableResult, Unit> {

        /* renamed from: d */
        public static final a f19143d = new a();

        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m14552a(@NotNull PlaceableResult c59253b1) {
            if (c59253b1.mo14271d0()) {
                c59253b1.getPlaceable().m14531H1(c59253b1);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PlaceableResult c59253b1) {
            m14552a(c59253b1);
            return Unit.f159932a;
        }
    }

    /* compiled from: LookaheadDelegate.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.node.h$c */
    public static final class c extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ PlaceableResult f19144d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC3382h f19145e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(PlaceableResult c59253b1, AbstractC3382h abstractC3382h) {
            super(0);
            this.f19144d = c59253b1;
            this.f19145e = abstractC3382h;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Function1<InterfaceC3310g1, Unit> function1Mo7685w = this.f19144d.getResult().mo7685w();
            if (function1Mo7685w != null) {
                function1Mo7685w.invoke(this.f19145e.m14541R1());
            }
        }
    }

    /* compiled from: LookaheadDelegate.kt */
    @Metadata(m122959d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR'\u0010\u0015\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010¢\u0006\u0002\b\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"androidx/compose/ui/node/h$d", "Landroidx/compose/ui/layout/l0;", "", "x", "()V", "", "getWidth", "()I", OTUXParamsKeys.OT_UX_WIDTH, "getHeight", OTUXParamsKeys.OT_UX_HEIGHT, "", "Landroidx/compose/ui/layout/a;", Defaults.ABLY_VERSION_PARAM, "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/g1;", "Lkotlin/ExtensionFunctionType;", "w", "()Lkotlin/jvm/functions/Function1;", "rulers", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.node.h$d */
    public static final class d implements InterfaceC3324l0 {

        /* renamed from: a */
        public final /* synthetic */ int f19146a;

        /* renamed from: b */
        public final /* synthetic */ int f19147b;

        /* renamed from: c */
        public final /* synthetic */ Map<AbstractC3290a, Integer> f19148c;

        /* renamed from: d */
        public final /* synthetic */ Function1<InterfaceC3310g1, Unit> f19149d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC3298c1.a, Unit> f19150e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC3382h f19151f;

        /* JADX WARN: Multi-variable type inference failed */
        public d(int i14, int i15, Map<AbstractC3290a, Integer> map, Function1<? super InterfaceC3310g1, Unit> function1, Function1<? super AbstractC3298c1.a, Unit> function12, AbstractC3382h abstractC3382h) {
            this.f19146a = i14;
            this.f19147b = i15;
            this.f19148c = map;
            this.f19149d = function1;
            this.f19150e = function12;
            this.f19151f = abstractC3382h;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        public int getHeight() {
            return this.f19147b;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        public int getWidth() {
            return this.f19146a;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        @NotNull
        /* renamed from: v */
        public Map<AbstractC3290a, Integer> mo7684v() {
            return this.f19148c;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        /* renamed from: w */
        public Function1<InterfaceC3310g1, Unit> mo7685w() {
            return this.f19149d;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        /* renamed from: x */
        public void mo7686x() {
            this.f19150e.invoke(this.f19151f.getPlacementScope());
        }
    }

    /* compiled from: LookaheadDelegate.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004¨\u0006\b"}, m122960d2 = {"androidx/compose/ui/node/h$e", "Landroidx/compose/ui/layout/g1;", "", "getDensity", "()F", "density", "t1", "fontScale", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.node.h$e */
    public static final class e implements InterfaceC3310g1 {
        public e() {
        }

        @Override // p396l2.InterfaceC42755d
        public float getDensity() {
            return AbstractC3382h.this.getDensity();
        }

        @Override // p396l2.InterfaceC42763l
        /* renamed from: t1 */
        public float getFontScale() {
            return AbstractC3382h.this.getFontScale();
        }
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3327m0
    @NotNull
    /* renamed from: C1 */
    public InterfaceC3324l0 mo8219C1(int width, int height, @NotNull Map<AbstractC3290a, Integer> alignmentLines, Function1<? super InterfaceC3310g1, Unit> rulers, @NotNull Function1<? super AbstractC3298c1.a, Unit> placementBlock) {
        if (!((width & DefaultPolylineConfiguration.color) == 0 && ((-16777216) & height) == 0)) {
            C56809a.m177183b("Size(" + width + " x " + height + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new d(width, height, alignmentLines, rulers, placementBlock, this);
    }

    /* renamed from: G1 */
    public abstract int mo14375G1(@NotNull AbstractC3290a alignmentLine);

    /* JADX WARN: Removed duplicated region for block: B:63:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0162  */
    /* renamed from: H1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m14531H1(p501p1.PlaceableResult r28) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.node.AbstractC3382h.m14531H1(p1.b1):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    /* renamed from: I1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m14532I1(androidx.compose.p019ui.layout.InterfaceC3324l0 r14) {
        /*
            r13 = this;
            if (r14 == 0) goto Lb
            p1.b1 r0 = new p1.b1
            r0.<init>(r14, r13)
            r13.m14531H1(r0)
            return
        Lb:
            androidx.collection.n0<androidx.compose.ui.layout.f1, androidx.collection.o0<java.lang.ref.WeakReference<androidx.compose.ui.node.LayoutNode>>> r14 = r13.rulerReaders
            if (r14 == 0) goto L54
            java.lang.Object[] r0 = r14.values
            long[] r14 = r14.metadata
            int r1 = r14.length
            int r1 = r1 + (-2)
            if (r1 < 0) goto L54
            r2 = 0
            r3 = r2
        L1a:
            r4 = r14[r3]
            long r6 = ~r4
            r8 = 7
            long r6 = r6 << r8
            long r6 = r6 & r4
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L4f
            int r6 = r3 - r1
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r8 = r2
        L34:
            if (r8 >= r6) goto L4d
            r9 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r4
            r11 = 128(0x80, double:6.32E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L49
            int r9 = r3 << 3
            int r9 = r9 + r8
            r9 = r0[r9]
            androidx.collection.o0 r9 = (androidx.collection.C1770o0) r9
            r13.m14547X1(r9)
        L49:
            long r4 = r4 >> r7
            int r8 = r8 + 1
            goto L34
        L4d:
            if (r6 != r7) goto L54
        L4f:
            if (r3 == r1) goto L54
            int r3 = r3 + 1
            goto L1a
        L54:
            androidx.collection.n0<androidx.compose.ui.layout.f1, androidx.collection.o0<java.lang.ref.WeakReference<androidx.compose.ui.node.LayoutNode>>> r14 = r13.rulerReaders
            if (r14 == 0) goto L5b
            r14.m6167i()
        L5b:
            androidx.collection.j0<androidx.compose.ui.layout.f1> r13 = r13.rulerValues
            if (r13 == 0) goto L62
            r13.m6107i()
        L62:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.node.AbstractC3382h.m14532I1(androidx.compose.ui.layout.l0):void");
    }

    /* renamed from: J1 */
    public final AbstractC3382h m14533J1(AbstractC3307f1 ruler) {
        while (true) {
            C1760j0<AbstractC3307f1> c1760j0 = this.rulerValues;
            if (c1760j0 != null && c1760j0.m6208a(ruler)) {
                return this;
            }
            AbstractC3382h abstractC3382hMo14538O1 = this.mo14538O1();
            if (abstractC3382hMo14538O1 == null) {
                return this;
            }
            this = abstractC3382hMo14538O1;
        }
    }

    /* renamed from: K1 */
    public abstract AbstractC3382h mo14534K1();

    @NotNull
    /* renamed from: L1 */
    public abstract InterfaceC3348w mo14535L1();

    /* renamed from: M1 */
    public abstract boolean mo14536M1();

    @Override // androidx.compose.p019ui.layout.InterfaceC3340s
    /* renamed from: N0 */
    public boolean mo8220N0() {
        return false;
    }

    @NotNull
    /* renamed from: N1 */
    public abstract InterfaceC3324l0 mo14537N1();

    /* renamed from: O1 */
    public abstract AbstractC3382h mo14538O1();

    @NotNull
    /* renamed from: P1, reason: from getter */
    public final AbstractC3298c1.a getPlacementScope() {
        return this.placementScope;
    }

    /* renamed from: Q1 */
    public abstract long getPosition();

    @NotNull
    /* renamed from: R1 */
    public final InterfaceC3310g1 m14541R1() {
        InterfaceC3310g1 interfaceC3310g1 = this._rulerScope;
        return interfaceC3310g1 == null ? new e() : interfaceC3310g1;
    }

    /* renamed from: S1 */
    public final void m14542S1(@NotNull AbstractC3386l abstractC3386l) {
        AbstractC59248a abstractC59248aMo14482v;
        AbstractC3386l wrapped = abstractC3386l.getWrapped();
        if (!Intrinsics.m123810e(wrapped != null ? wrapped.getLayoutNode() : null, abstractC3386l.getLayoutNode())) {
            abstractC3386l.m14629B2().mo14482v().m185228m();
            return;
        }
        InterfaceC59251b interfaceC59251bMo14483y0 = abstractC3386l.m14629B2().mo14483y0();
        if (interfaceC59251bMo14483y0 == null || (abstractC59248aMo14482v = interfaceC59251bMo14483y0.mo14482v()) == null) {
            return;
        }
        abstractC59248aMo14482v.m185228m();
    }

    /* renamed from: T1 */
    public final void m14543T1(AbstractC3307f1 ruler) {
        C1768n0<AbstractC3307f1, C1770o0<WeakReference<LayoutNode>>> c1768n0 = m14533J1(ruler).rulerReaders;
        C1770o0<WeakReference<LayoutNode>> c1770o0M6174p = c1768n0 != null ? c1768n0.m6174p(ruler) : null;
        if (c1770o0M6174p != null) {
            m14547X1(c1770o0M6174p);
        }
    }

    /* renamed from: U1, reason: from getter */
    public boolean getIsPlacedUnderMotionFrameOfReference() {
        return this.isPlacedUnderMotionFrameOfReference;
    }

    /* renamed from: V1, reason: from getter */
    public final boolean getIsPlacingForAlignment() {
        return this.isPlacingForAlignment;
    }

    /* renamed from: W1, reason: from getter */
    public final boolean getIsShallowPlacing() {
        return this.isShallowPlacing;
    }

    /* renamed from: X1 */
    public final void m14547X1(C1770o0<WeakReference<LayoutNode>> layoutNodes) {
        LayoutNode layoutNode;
        Object[] objArr = layoutNodes.elements;
        long[] jArr = layoutNodes.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i14 = 0;
        while (true) {
            long j14 = jArr[i14];
            if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i15 = 8 - ((~(i14 - length)) >>> 31);
                for (int i16 = 0; i16 < i15; i16++) {
                    if ((255 & j14) < 128 && (layoutNode = (LayoutNode) ((WeakReference) objArr[(i14 << 3) + i16]).get()) != null) {
                        if (mo8220N0()) {
                            layoutNode.m14305r1(false);
                        } else {
                            layoutNode.m14315v1(false);
                        }
                    }
                    j14 >>= 8;
                }
                if (i15 != 8) {
                    return;
                }
            }
            if (i14 == length) {
                return;
            } else {
                i14++;
            }
        }
    }

    /* renamed from: Y1 */
    public abstract void mo14548Y1();

    @Override // androidx.compose.p019ui.layout.InterfaceC3330n0
    /* renamed from: Z0 */
    public final int mo14137Z0(@NotNull AbstractC3290a alignmentLine) {
        int iMo14375G1;
        if (mo14536M1() && (iMo14375G1 = mo14375G1(alignmentLine)) != Integer.MIN_VALUE) {
            return iMo14375G1 + C42765n.m134811k(getApparentToRealOffset());
        }
        return Integer.MIN_VALUE;
    }

    /* renamed from: Z1 */
    public final void m14549Z1(boolean z14) {
        this.isPlacingForAlignment = z14;
    }

    /* renamed from: a2 */
    public final void m14550a2(boolean z14) {
        this.isShallowPlacing = z14;
    }

    @Override // p501p1.InterfaceC59273i0
    /* renamed from: d1 */
    public void mo14476d1(boolean z14) {
        this.isPlacedUnderMotionFrameOfReference = z14;
    }

    @Override // p501p1.InterfaceC59270h0
    @NotNull
    /* renamed from: w0 */
    public abstract LayoutNode getLayoutNode();
}
