package androidx.constraintlayout.compose;

import android.util.Log;
import androidx.compose.foundation.C1965l;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3208o2;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3352y;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.InterfaceC53450i2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p165d1.C21062h;
import p165d1.C21067m;
import p226f1.InterfaceC26244f;
import p396l2.C42753b;
import p396l2.C42766o;
import p396l2.C42770s;
import p396l2.C42773v;
import p396l2.C42774w;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p608t2.C71363b;
import p608t2.C71367f;
import p660v2.C77131e;
import p660v2.C77132f;
import p660v2.C77134h;
import p690w2.C78682b;
import p724x1.TextStyle;

/* compiled from: ConstraintLayout.kt */
@Metadata(m122959d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004JO\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0017\u001a\u00020\u0016*\b\u0012\u0004\u0012\u00020\u00070\u00132\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001d\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001bH\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010\"\u001a\u00020!2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020\u00162\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u00162\b\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0016H\u0016¢\u0006\u0004\b,\u0010\u0004JI\u0010:\u001a\u0002092\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u0002012\f\u00105\u001a\b\u0012\u0004\u0012\u000204032\u0006\u00106\u001a\u00020\u00072\u0006\u00108\u001a\u000207ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0016H\u0000¢\u0006\u0004\b<\u0010\u0004J\u001d\u0010=\u001a\u00020\u00162\u0006\u0010.\u001a\u00020-H\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b=\u0010>J\u001f\u0010@\u001a\u00020\u0016*\u00020?2\f\u00105\u001a\b\u0012\u0004\u0012\u00020403¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0016H\u0016¢\u0006\u0004\bB\u0010\u0004J\u001b\u0010F\u001a\u00020\u0016*\u00020C2\u0006\u0010E\u001a\u00020DH\u0007¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u0016H\u0007¢\u0006\u0004\bH\u0010IJ\u0015\u0010J\u001a\u00020\u00162\u0006\u00102\u001a\u000201¢\u0006\u0004\bJ\u0010KR\u0016\u0010M\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010LR$\u0010R\u001a\u0004\u0018\u00010(8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b&\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010+R\u001a\u0010W\u001a\u00020S8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b*\u0010T\u001a\u0004\bU\u0010VR&\u0010]\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020Y0X8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b=\u0010Z\u001a\u0004\b[\u0010\\R&\u0010^\u001a\u0014\u0012\u0004\u0012\u000204\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00130X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010ZR&\u0010a\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020_0X8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0017\u0010Z\u001a\u0004\b`\u0010\\R\"\u0010h\u001a\u00020b8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bH\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u00108\u001a\u0002078\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bF\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u001b\u0010r\u001a\u00020n8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010o\u001a\u0004\bp\u0010qR\u0014\u0010u\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0014\u0010v\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010tR\"\u0010E\u001a\u00020D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\bw\u0010y\"\u0004\bz\u0010{R$\u0010\u0081\u0001\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b`\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R'\u0010\u0084\u0001\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0082\u0001\u0010|\u001a\u0005\b\u0082\u0001\u0010~\"\u0006\b\u0083\u0001\u0010\u0080\u0001R,\u0010\u0089\u0001\u001a\u0016\u0012\u0005\u0012\u00030\u0086\u00010\u0085\u0001j\n\u0012\u0005\u0012\u00030\u0086\u0001`\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b}\u0010\u0088\u0001\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006\u008a\u0001"}, m122960d2 = {"Landroidx/constraintlayout/compose/l0;", "Lw2/b$b;", "Landroidx/constraintlayout/compose/x;", "<init>", "()V", "Lv2/e$b;", "dimensionBehaviour", "", "dimension", "matchConstraintDefaultDimension", "measureStrategy", "", "otherDimensionResolved", "currentDimensionResolved", "rootMaxConstraint", "", "outConstraints", "s", "(Lv2/e$b;IIIZZI[I)Z", "", "Lw2/b$a;", "measure", "", PhoneLaunchActivity.TAG, "([Ljava/lang/Integer;Lw2/b$a;)V", "", "str", "Landroidx/compose/ui/graphics/Color;", "defaultColor", "i", "(Ljava/lang/String;J)J", "Ljava/util/HashMap;", Navigation.CAR_SEARCH_PARAMS, "Lx1/v0;", "r", "(Ljava/util/HashMap;)Lx1/v0;", "Lv2/e;", "constraintWidget", "b", "(Lv2/e;Lw2/b$a;)V", "Landroidx/constraintlayout/compose/j0;", "layoutReceiver", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/constraintlayout/compose/j0;)V", "e", "Ll2/b;", "constraints", "Ll2/t;", "layoutDirection", "Landroidx/constraintlayout/compose/n;", "constraintSet", "", "Landroidx/compose/ui/layout/j0;", "measurables", "optimizationLevel", "Landroidx/compose/ui/layout/m0;", "measureScope", "Ll2/r;", Defaults.ABLY_VERSION_PARAM, "(JLl2/t;Landroidx/constraintlayout/compose/n;Ljava/util/List;ILandroidx/compose/ui/layout/m0;)J", "w", "d", "(J)V", "Landroidx/compose/ui/layout/c1$a;", "u", "(Landroidx/compose/ui/layout/c1$a;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/layout/k;", "", "forcedScaleFactor", "h", "(Landroidx/compose/foundation/layout/k;FLandroidx/compose/runtime/a;I)V", "g", "(Landroidx/compose/runtime/a;I)V", "t", "(Landroidx/constraintlayout/compose/n;)V", "Ljava/lang/String;", "computedLayoutResult", "Landroidx/constraintlayout/compose/j0;", "getLayoutInformationReceiver", "()Landroidx/constraintlayout/compose/j0;", "setLayoutInformationReceiver", "layoutInformationReceiver", "Lv2/f;", "Lv2/f;", "getRoot", "()Lv2/f;", "root", "", "Landroidx/compose/ui/layout/c1;", "Ljava/util/Map;", "p", "()Ljava/util/Map;", "placeables", "lastMeasures", "Lt2/f;", "m", "frameCache", "Ll2/d;", "Ll2/d;", "k", "()Ll2/d;", "x", "(Ll2/d;)V", "density", "Landroidx/compose/ui/layout/m0;", "getMeasureScope", "()Landroidx/compose/ui/layout/m0;", "y", "(Landroidx/compose/ui/layout/m0;)V", "Landroidx/constraintlayout/compose/n0;", "Lkotlin/Lazy;", "q", "()Landroidx/constraintlayout/compose/n0;", "state", "j", "[I", "widthConstraintsHolder", "heightConstraintsHolder", "l", "F", "()F", "setForcedScaleFactor", "(F)V", "I", "o", "()I", "setLayoutCurrentWidth", "(I)V", "layoutCurrentWidth", "n", "setLayoutCurrentHeight", "layoutCurrentHeight", "Ljava/util/ArrayList;", "Landroidx/constraintlayout/compose/v;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "designElements", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
@PublishedApi
/* renamed from: androidx.constraintlayout.compose.l0 */
/* loaded from: classes.dex */
public class C3673l0 implements C78682b.b, InterfaceC3690x {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public String computedLayoutResult = "";

    /* renamed from: b, reason: from kotlin metadata */
    public InterfaceC3669j0 layoutInformationReceiver;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C77132f root;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Map<InterfaceC3318j0, AbstractC3298c1> placeables;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Map<InterfaceC3318j0, Integer[]> lastMeasures;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Map<InterfaceC3318j0, C71367f> frameCache;

    /* renamed from: g, reason: from kotlin metadata */
    public InterfaceC42755d density;

    /* renamed from: h, reason: from kotlin metadata */
    public InterfaceC3327m0 measureScope;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy state;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final int[] widthConstraintsHolder;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final int[] heightConstraintsHolder;

    /* renamed from: l, reason: from kotlin metadata */
    public float forcedScaleFactor;

    /* renamed from: m, reason: from kotlin metadata */
    public int layoutCurrentWidth;

    /* renamed from: n, reason: from kotlin metadata */
    public int layoutCurrentHeight;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public ArrayList<DesignElement> designElements;

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: androidx.constraintlayout.compose.l0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f20357a;

        static {
            int[] iArr = new int[C77131e.b.values().length];
            iArr[C77131e.b.FIXED.ordinal()] = 1;
            iArr[C77131e.b.WRAP_CONTENT.ordinal()] = 2;
            iArr[C77131e.b.MATCH_CONSTRAINT.ordinal()] = 3;
            iArr[C77131e.b.MATCH_PARENT.ordinal()] = 4;
            f20357a = iArr;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: androidx.constraintlayout.compose.l0$b */
    public static final class b extends Lambda implements Function1<String, Unit> {

        /* renamed from: d */
        public static final b f20358d = new b();

        public b() {
            super(1);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: androidx.constraintlayout.compose.l0$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ int f20360e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i14) {
            super(2);
            this.f20360e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C3673l0.this.m15715g(interfaceC3048a, this.f20360e | 1);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: androidx.constraintlayout.compose.l0$d */
    public static final class d extends Lambda implements Function1<InterfaceC26244f, Unit> {

        /* renamed from: e */
        public final /* synthetic */ float f20362e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(float f14) {
            super(1);
            this.f20362e = f14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f Canvas) {
            Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
            float layoutCurrentWidth = C3673l0.this.getLayoutCurrentWidth() * this.f20362e;
            float layoutCurrentHeight = this.f20362e * C3673l0.this.getLayoutCurrentHeight();
            float fM61968i = (C21067m.m61968i(Canvas.mo77893d()) - layoutCurrentWidth) / 2.0f;
            float fM61966g = (C21067m.m61966g(Canvas.mo77893d()) - layoutCurrentHeight) / 2.0f;
            Color.Companion companion = Color.INSTANCE;
            long jM13139i = companion.m13139i();
            float f14 = fM61968i + layoutCurrentWidth;
            InterfaceC26244f.m77890q0(Canvas, jM13139i, C21062h.m61909a(fM61968i, fM61966g), C21062h.m61909a(f14, fM61966g), 0.0f, 0, null, 0.0f, null, 0, 504, null);
            float f15 = fM61966g + layoutCurrentHeight;
            InterfaceC26244f.m77890q0(Canvas, jM13139i, C21062h.m61909a(f14, fM61966g), C21062h.m61909a(f14, f15), 0.0f, 0, null, 0.0f, null, 0, 504, null);
            InterfaceC26244f.m77890q0(Canvas, jM13139i, C21062h.m61909a(f14, f15), C21062h.m61909a(fM61968i, f15), 0.0f, 0, null, 0.0f, null, 0, 504, null);
            InterfaceC26244f.m77890q0(Canvas, jM13139i, C21062h.m61909a(fM61968i, f15), C21062h.m61909a(fM61968i, fM61966g), 0.0f, 0, null, 0.0f, null, 0, 504, null);
            float f16 = 1;
            float f17 = fM61968i + f16;
            float f18 = fM61966g + f16;
            long jM13131a = companion.m13131a();
            float f19 = f17 + layoutCurrentWidth;
            InterfaceC26244f.m77890q0(Canvas, jM13131a, C21062h.m61909a(f17, f18), C21062h.m61909a(f19, f18), 0.0f, 0, null, 0.0f, null, 0, 504, null);
            long jM61909a = C21062h.m61909a(f19, f18);
            float f24 = f18 + layoutCurrentHeight;
            InterfaceC26244f.m77890q0(Canvas, jM13131a, jM61909a, C21062h.m61909a(f19, f24), 0.0f, 0, null, 0.0f, null, 0, 504, null);
            InterfaceC26244f.m77890q0(Canvas, jM13131a, C21062h.m61909a(f19, f24), C21062h.m61909a(f17, f24), 0.0f, 0, null, 0.0f, null, 0, 504, null);
            InterfaceC26244f.m77890q0(Canvas, jM13131a, C21062h.m61909a(f17, f24), C21062h.m61909a(f17, f18), 0.0f, 0, null, 0.0f, null, 0, 504, null);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: androidx.constraintlayout.compose.l0$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2021k f20364e;

        /* renamed from: f */
        public final /* synthetic */ float f20365f;

        /* renamed from: g */
        public final /* synthetic */ int f20366g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC2021k interfaceC2021k, float f14, int i14) {
            super(2);
            this.f20364e = interfaceC2021k;
            this.f20365f = f14;
            this.f20366g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C3673l0.this.m15716h(this.f20364e, this.f20365f, interfaceC3048a, this.f20366g | 1);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/graphics/z0;", "", "<anonymous>", "(Landroidx/compose/ui/graphics/z0;)V"}, m122961k = 3, m122962mv = {1, 5, 1})
    /* renamed from: androidx.constraintlayout.compose.l0$f */
    public static final class f extends Lambda implements Function1<InterfaceC3247z0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C71367f f20367d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C71367f c71367f) {
            super(1);
            this.f20367d = c71367f;
        }

        /* renamed from: a */
        public final void m15733a(@NotNull InterfaceC3247z0 interfaceC3247z0) {
            Intrinsics.checkNotNullParameter(interfaceC3247z0, "$this$null");
            if (!Float.isNaN(this.f20367d.f286008f) || !Float.isNaN(this.f20367d.f286009g)) {
                interfaceC3247z0.mo13159W(C3208o2.m13518a(Float.isNaN(this.f20367d.f286008f) ? 0.5f : this.f20367d.f286008f, Float.isNaN(this.f20367d.f286009g) ? 0.5f : this.f20367d.f286009g));
            }
            if (!Float.isNaN(this.f20367d.f286010h)) {
                interfaceC3247z0.mo13167g(this.f20367d.f286010h);
            }
            if (!Float.isNaN(this.f20367d.f286011i)) {
                interfaceC3247z0.mo13168h(this.f20367d.f286011i);
            }
            if (!Float.isNaN(this.f20367d.f286012j)) {
                interfaceC3247z0.mo13169i(this.f20367d.f286012j);
            }
            if (!Float.isNaN(this.f20367d.f286013k)) {
                interfaceC3247z0.mo13176m(this.f20367d.f286013k);
            }
            if (!Float.isNaN(this.f20367d.f286014l)) {
                interfaceC3247z0.mo13165e(this.f20367d.f286014l);
            }
            if (!Float.isNaN(this.f20367d.f286015m)) {
                interfaceC3247z0.mo13186u(this.f20367d.f286015m);
            }
            if (!Float.isNaN(this.f20367d.f286016n) || !Float.isNaN(this.f20367d.f286017o)) {
                interfaceC3247z0.mo13171j(Float.isNaN(this.f20367d.f286016n) ? 1.0f : this.f20367d.f286016n);
                interfaceC3247z0.mo13174l(Float.isNaN(this.f20367d.f286017o) ? 1.0f : this.f20367d.f286017o);
            }
            if (Float.isNaN(this.f20367d.f286018p)) {
                return;
            }
            interfaceC3247z0.mo13162c(this.f20367d.f286018p);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3247z0 interfaceC3247z0) {
            m15733a(interfaceC3247z0);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/constraintlayout/compose/n0;", "<anonymous>", "()Landroidx/constraintlayout/compose/n0;"}, m122961k = 3, m122962mv = {1, 5, 1})
    /* renamed from: androidx.constraintlayout.compose.l0$g */
    public static final class g extends Lambda implements Function0<C3677n0> {
        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C3677n0 invoke() {
            return new C3677n0(C3673l0.this.m15718k());
        }
    }

    public C3673l0() {
        C77132f c77132f = new C77132f(0, 0);
        c77132f.m242083Y1(this);
        Unit unit = Unit.f159932a;
        this.root = c77132f;
        this.placeables = new LinkedHashMap();
        this.lastMeasures = new LinkedHashMap();
        this.frameCache = new LinkedHashMap();
        this.state = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new g());
        this.widthConstraintsHolder = new int[2];
        this.heightConstraintsHolder = new int[2];
        this.forcedScaleFactor = Float.NaN;
        this.designElements = new ArrayList<>();
    }

    /* renamed from: j */
    public static /* synthetic */ long m15708j(C3673l0 c3673l0, String str, long j14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getColor-wrIjXm8");
        }
        if ((i14 & 2) != 0) {
            j14 = Color.INSTANCE.m13131a();
        }
        return c3673l0.m15717i(str, j14);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0103  */
    @Override // p690w2.C78682b.b
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo15710b(@org.jetbrains.annotations.NotNull p660v2.C77131e r20, @org.jetbrains.annotations.NotNull p690w2.C78682b.a r21) {
        /*
            Method dump skipped, instructions count: 697
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.compose.C3673l0.mo15710b(v2.e, w2.b$a):void");
    }

    /* renamed from: c */
    public final void m15711c(InterfaceC3669j0 layoutReceiver) {
        this.layoutInformationReceiver = layoutReceiver;
        if (layoutReceiver == null) {
            return;
        }
        layoutReceiver.mo15616b(this.computedLayoutResult);
    }

    /* renamed from: d */
    public final void m15712d(long constraints) {
        this.root.m242028m1(C42753b.m134727l(constraints));
        this.root.m241970N0(C42753b.m134726k(constraints));
        this.forcedScaleFactor = Float.NaN;
        InterfaceC3669j0 interfaceC3669j0 = this.layoutInformationReceiver;
        if (interfaceC3669j0 != null) {
            Integer numValueOf = interfaceC3669j0 == null ? null : Integer.valueOf(interfaceC3669j0.getForcedWidth());
            if (numValueOf == null || numValueOf.intValue() != Integer.MIN_VALUE) {
                InterfaceC3669j0 interfaceC3669j02 = this.layoutInformationReceiver;
                Intrinsics.m123812g(interfaceC3669j02);
                int forcedWidth = interfaceC3669j02.getForcedWidth();
                if (forcedWidth > this.root.m241991Y()) {
                    this.forcedScaleFactor = this.root.m241991Y() / forcedWidth;
                } else {
                    this.forcedScaleFactor = 1.0f;
                }
                this.root.m242028m1(forcedWidth);
            }
        }
        InterfaceC3669j0 interfaceC3669j03 = this.layoutInformationReceiver;
        if (interfaceC3669j03 != null) {
            Integer numValueOf2 = interfaceC3669j03 != null ? Integer.valueOf(interfaceC3669j03.getForcedHeight()) : null;
            if (numValueOf2 == null || numValueOf2.intValue() != Integer.MIN_VALUE) {
                InterfaceC3669j0 interfaceC3669j04 = this.layoutInformationReceiver;
                Intrinsics.m123812g(interfaceC3669j04);
                int forcedHeight = interfaceC3669j04.getForcedHeight();
                if (Float.isNaN(this.forcedScaleFactor)) {
                    this.forcedScaleFactor = 1.0f;
                }
                float fM242053x = forcedHeight > this.root.m242053x() ? this.root.m242053x() / forcedHeight : 1.0f;
                if (fM242053x < this.forcedScaleFactor) {
                    this.forcedScaleFactor = fM242053x;
                }
                this.root.m241970N0(forcedHeight);
            }
        }
        this.layoutCurrentWidth = this.root.m241991Y();
        this.layoutCurrentHeight = this.root.m242053x();
    }

    /* renamed from: e */
    public void m15713e() {
        C77131e c77131e;
        StringBuilder sb4 = new StringBuilder();
        sb4.append("{ ");
        sb4.append("  root: {");
        sb4.append("interpolated: { left:  0,");
        sb4.append("  top:  0,");
        sb4.append("  right:   " + this.root.m241991Y() + " ,");
        sb4.append("  bottom:  " + this.root.m242053x() + " ,");
        sb4.append(" } }");
        Iterator<C77131e> it = this.root.m242189t1().iterator();
        while (it.hasNext()) {
            C77131e next = it.next();
            Object objM242042s = next.m242042s();
            if (objM242042s instanceof InterfaceC3318j0) {
                C71367f c71367f = null;
                if (next.f313349o == null) {
                    InterfaceC3318j0 interfaceC3318j0 = (InterfaceC3318j0) objM242042s;
                    Object objM14164a = C3352y.m14164a(interfaceC3318j0);
                    if (objM14164a == null) {
                        objM14164a = C3672l.m15704a(interfaceC3318j0);
                    }
                    next.f313349o = objM14164a == null ? null : objM14164a.toString();
                }
                C71367f c71367f2 = this.frameCache.get(objM242042s);
                if (c71367f2 != null && (c77131e = c71367f2.f286003a) != null) {
                    c71367f = c77131e.f313347n;
                }
                if (c71367f != null) {
                    sb4.append(' ' + ((Object) next.f313349o) + ": {");
                    sb4.append(" interpolated : ");
                    c71367f.m223253d(sb4, true);
                    sb4.append("}, ");
                }
            } else if (next instanceof C77134h) {
                sb4.append(' ' + ((Object) next.f313349o) + ": {");
                C77134h c77134h = (C77134h) next;
                if (c77134h.m242154u1() == 0) {
                    sb4.append(" type: 'hGuideline', ");
                } else {
                    sb4.append(" type: 'vGuideline', ");
                }
                sb4.append(" interpolated: ");
                sb4.append(" { left: " + c77134h.m241993Z() + ", top: " + c77134h.m241995a0() + ", right: " + (c77134h.m241993Z() + c77134h.m241991Y()) + ", bottom: " + (c77134h.m241995a0() + c77134h.m242053x()) + " }");
                sb4.append("}, ");
            }
        }
        sb4.append(" }");
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "json.toString()");
        this.computedLayoutResult = string;
        InterfaceC3669j0 interfaceC3669j0 = this.layoutInformationReceiver;
        if (interfaceC3669j0 == null) {
            return;
        }
        interfaceC3669j0.mo15616b(string);
    }

    /* renamed from: f */
    public final void m15714f(Integer[] numArr, C78682b.a aVar) {
        numArr[0] = Integer.valueOf(aVar.f322616e);
        numArr[1] = Integer.valueOf(aVar.f322617f);
        numArr[2] = Integer.valueOf(aVar.f322618g);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:46:0x021d  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m15715g(androidx.compose.runtime.InterfaceC3048a r23, int r24) {
        /*
            Method dump skipped, instructions count: 696
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.compose.C3673l0.m15715g(androidx.compose.runtime.a, int):void");
    }

    /* renamed from: h */
    public final void m15716h(@NotNull InterfaceC2021k interfaceC2021k, float f14, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(interfaceC2021k, "<this>");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-756996390);
        C1965l.m7193a(interfaceC2021k.mo7509j(Modifier.INSTANCE), new d(f14), interfaceC3048aMo12172C, 0);
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new e(interfaceC2021k, f14, i14));
    }

    /* renamed from: i */
    public final long m15717i(String str, long defaultColor) {
        if (str != null && StringsKt.m130308X0(str, '#', false, 2, null)) {
            String strSubstring = str.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.String).substring(startIndex)");
            if (strSubstring.length() == 6) {
                strSubstring = Intrinsics.m123821p("FF", strSubstring);
            }
            try {
                return ColorKt.Color((int) Long.parseLong(strSubstring, 16));
            } catch (Exception unused) {
            }
        }
        return defaultColor;
    }

    @NotNull
    /* renamed from: k */
    public final InterfaceC42755d m15718k() {
        InterfaceC42755d interfaceC42755d = this.density;
        if (interfaceC42755d != null) {
            return interfaceC42755d;
        }
        Intrinsics.m123828w("density");
        throw null;
    }

    /* renamed from: l, reason: from getter */
    public final float getForcedScaleFactor() {
        return this.forcedScaleFactor;
    }

    @NotNull
    /* renamed from: m */
    public final Map<InterfaceC3318j0, C71367f> m15720m() {
        return this.frameCache;
    }

    /* renamed from: n, reason: from getter */
    public final int getLayoutCurrentHeight() {
        return this.layoutCurrentHeight;
    }

    /* renamed from: o, reason: from getter */
    public final int getLayoutCurrentWidth() {
        return this.layoutCurrentWidth;
    }

    @NotNull
    /* renamed from: p */
    public final Map<InterfaceC3318j0, AbstractC3298c1> m15723p() {
        return this.placeables;
    }

    @NotNull
    /* renamed from: q */
    public final C3677n0 m15724q() {
        return (C3677n0) this.state.getValue();
    }

    /* renamed from: r */
    public final TextStyle m15725r(HashMap<String, String> params) {
        String str = params.get("size");
        long jM134870a = C42773v.INSTANCE.m134870a();
        if (str != null) {
            jM134870a = C42774w.m134875e(Float.parseFloat(str));
        }
        return new TextStyle(m15708j(this, params.get("color"), 0L, 2, null), jM134870a, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 0L, null, 262140, null);
    }

    /* renamed from: s */
    public final boolean m15726s(C77131e.b dimensionBehaviour, int dimension, int matchConstraintDefaultDimension, int measureStrategy, boolean otherDimensionResolved, boolean currentDimensionResolved, int rootMaxConstraint, int[] outConstraints) {
        int i14 = a.f20357a[dimensionBehaviour.ordinal()];
        if (i14 == 1) {
            outConstraints[0] = dimension;
            outConstraints[1] = dimension;
            return false;
        }
        if (i14 == 2) {
            outConstraints[0] = 0;
            outConstraints[1] = rootMaxConstraint;
            return true;
        }
        if (i14 != 3) {
            if (i14 == 4) {
                outConstraints[0] = rootMaxConstraint;
                outConstraints[1] = rootMaxConstraint;
                return false;
            }
            throw new IllegalStateException((dimensionBehaviour + " is not supported").toString());
        }
        if (ConstraintLayoutKt.f20177a) {
            Log.d("CCL", Intrinsics.m123821p("Measure strategy ", Integer.valueOf(measureStrategy)));
            Log.d("CCL", Intrinsics.m123821p("DW ", Integer.valueOf(matchConstraintDefaultDimension)));
            Log.d("CCL", Intrinsics.m123821p("ODR ", Boolean.valueOf(otherDimensionResolved)));
            Log.d("CCL", Intrinsics.m123821p("IRH ", Boolean.valueOf(currentDimensionResolved)));
        }
        boolean z14 = currentDimensionResolved || ((measureStrategy == C78682b.a.f322610l || measureStrategy == C78682b.a.f322611m) && (measureStrategy == C78682b.a.f322611m || matchConstraintDefaultDimension != 1 || otherDimensionResolved));
        if (ConstraintLayoutKt.f20177a) {
            Log.d("CCL", Intrinsics.m123821p("UD ", Boolean.valueOf(z14)));
        }
        outConstraints[0] = z14 ? dimension : 0;
        if (!z14) {
            dimension = rootMaxConstraint;
        }
        outConstraints[1] = dimension;
        return !z14;
    }

    /* renamed from: t */
    public final void m15727t(@NotNull InterfaceC3676n constraintSet) {
        Intrinsics.checkNotNullParameter(constraintSet, "constraintSet");
        if (constraintSet instanceof C3665h0) {
            ((C3665h0) constraintSet).m15669l(this.designElements);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: u */
    public final void m15728u(@NotNull AbstractC3298c1.a aVar, @NotNull List<? extends InterfaceC3318j0> measurables) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(measurables, "measurables");
        if (this.frameCache.isEmpty()) {
            Iterator<C77131e> it = this.root.m242189t1().iterator();
            while (it.hasNext()) {
                C77131e next = it.next();
                Object objM242042s = next.m242042s();
                if (objM242042s instanceof InterfaceC3318j0) {
                    this.frameCache.put(objM242042s, new C71367f(next.f313347n.m223257h()));
                }
            }
        }
        int size = measurables.size() - 1;
        if (size >= 0) {
            int i14 = 0;
            while (true) {
                int i15 = i14 + 1;
                InterfaceC3318j0 interfaceC3318j0 = measurables.get(i14);
                C71367f c71367f = m15720m().get(interfaceC3318j0);
                if (c71367f == null) {
                    return;
                }
                if (c71367f.m223252c()) {
                    C71367f c71367f2 = m15720m().get(interfaceC3318j0);
                    Intrinsics.m123812g(c71367f2);
                    int i16 = c71367f2.f286004b;
                    C71367f c71367f3 = m15720m().get(interfaceC3318j0);
                    Intrinsics.m123812g(c71367f3);
                    int i17 = c71367f3.f286005c;
                    AbstractC3298c1 abstractC3298c1 = m15723p().get(interfaceC3318j0);
                    if (abstractC3298c1 != null) {
                        AbstractC3298c1.a.m14005k(aVar, abstractC3298c1, C42766o.m134819a(i16, i17), 0.0f, 2, null);
                    }
                } else {
                    f fVar = new f(c71367f);
                    C71367f c71367f4 = m15720m().get(interfaceC3318j0);
                    Intrinsics.m123812g(c71367f4);
                    int i18 = c71367f4.f286004b;
                    C71367f c71367f5 = m15720m().get(interfaceC3318j0);
                    Intrinsics.m123812g(c71367f5);
                    int i19 = c71367f5.f286005c;
                    float f14 = Float.isNaN(c71367f.f286015m) ? 0.0f : c71367f.f286015m;
                    AbstractC3298c1 abstractC3298c12 = m15723p().get(interfaceC3318j0);
                    if (abstractC3298c12 != null) {
                        aVar.m14025v(abstractC3298c12, i18, i19, f14, fVar);
                    }
                }
                if (i15 > size) {
                    break;
                } else {
                    i14 = i15;
                }
            }
        }
        InterfaceC3669j0 interfaceC3669j0 = this.layoutInformationReceiver;
        if ((interfaceC3669j0 == null ? null : interfaceC3669j0.getLayoutInformationMode()) == EnumC3667i0.BOUNDS) {
            m15713e();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: v */
    public final long m15729v(long constraints, @NotNull EnumC42771t layoutDirection, @NotNull InterfaceC3676n constraintSet, @NotNull List<? extends InterfaceC3318j0> measurables, int optimizationLevel, @NotNull InterfaceC3327m0 measureScope) {
        String string;
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        Intrinsics.checkNotNullParameter(constraintSet, "constraintSet");
        Intrinsics.checkNotNullParameter(measurables, "measurables");
        Intrinsics.checkNotNullParameter(measureScope, "measureScope");
        m15731x(measureScope);
        m15732y(measureScope);
        m15724q().m223249u(C42753b.m134725j(constraints) ? C71363b.m223210a(C42753b.m134727l(constraints)) : C71363b.m223216g().m223223n(C42753b.m134729n(constraints)));
        m15724q().m223238i(C42753b.m134724i(constraints) ? C71363b.m223210a(C42753b.m134726k(constraints)) : C71363b.m223216g().m223223n(C42753b.m134728m(constraints)));
        m15724q().m15736A(constraints);
        m15724q().m15743z(layoutDirection);
        m15730w();
        if (constraintSet.mo15609c(measurables)) {
            m15724q().mo15738o();
            constraintSet.mo15608a(m15724q(), measurables);
            ConstraintLayoutKt.m15571g(m15724q(), measurables);
            m15724q().m223231a(this.root);
        } else {
            ConstraintLayoutKt.m15571g(m15724q(), measurables);
        }
        m15712d(constraints);
        this.root.m242088d2();
        if (ConstraintLayoutKt.f20177a) {
            this.root.m241952E0("ConstraintLayout");
            ArrayList<C77131e> arrayListM242189t1 = this.root.m242189t1();
            Intrinsics.checkNotNullExpressionValue(arrayListM242189t1, "root.children");
            for (C77131e c77131e : arrayListM242189t1) {
                Object objM242042s = c77131e.m242042s();
                InterfaceC3318j0 interfaceC3318j0 = objM242042s instanceof InterfaceC3318j0 ? (InterfaceC3318j0) objM242042s : null;
                Object objM14164a = interfaceC3318j0 == null ? null : C3352y.m14164a(interfaceC3318j0);
                String str = "NOTAG";
                if (objM14164a != null && (string = objM14164a.toString()) != null) {
                    str = string;
                }
                c77131e.m241952E0(str);
            }
            Log.d("CCL", Intrinsics.m123821p("ConstraintLayout is asked to measure with ", C42753b.m134732q(constraints)));
            Log.d("CCL", ConstraintLayoutKt.m15575k(this.root));
            Iterator<C77131e> it = this.root.m242189t1().iterator();
            while (it.hasNext()) {
                C77131e child = it.next();
                Intrinsics.checkNotNullExpressionValue(child, "child");
                Log.d("CCL", ConstraintLayoutKt.m15575k(child));
            }
        }
        this.root.m242084Z1(optimizationLevel);
        C77132f c77132f = this.root;
        c77132f.m242080U1(c77132f.m242072M1(), 0, 0, 0, 0, 0, 0, 0, 0);
        Iterator<C77131e> it4 = this.root.m242189t1().iterator();
        while (it4.hasNext()) {
            C77131e next = it4.next();
            Object objM242042s2 = next.m242042s();
            if (objM242042s2 instanceof InterfaceC3318j0) {
                AbstractC3298c1 abstractC3298c1 = this.placeables.get(objM242042s2);
                Integer numValueOf = abstractC3298c1 == null ? null : Integer.valueOf(abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
                Integer numValueOf2 = abstractC3298c1 == null ? null : Integer.valueOf(abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
                int iM241991Y = next.m241991Y();
                if (numValueOf != null && iM241991Y == numValueOf.intValue()) {
                    int iM242053x = next.m242053x();
                    if (numValueOf2 != null && iM242053x == numValueOf2.intValue()) {
                    }
                }
                if (ConstraintLayoutKt.f20177a) {
                    Log.d("CCL", "Final measurement for " + C3352y.m14164a((InterfaceC3318j0) objM242042s2) + " to confirm size " + next.m241991Y() + ' ' + next.m242053x());
                }
                m15723p().put(objM242042s2, ((InterfaceC3318j0) objM242042s2).mo14089Y0(C42753b.INSTANCE.m134736c(next.m241991Y(), next.m242053x())));
            }
        }
        if (ConstraintLayoutKt.f20177a) {
            Log.d("CCL", "ConstraintLayout is at the end " + this.root.m241991Y() + ' ' + this.root.m242053x());
        }
        return C42770s.m134851a(this.root.m241991Y(), this.root.m242053x());
    }

    /* renamed from: w */
    public final void m15730w() {
        this.placeables.clear();
        this.lastMeasures.clear();
        this.frameCache.clear();
    }

    /* renamed from: x */
    public final void m15731x(@NotNull InterfaceC42755d interfaceC42755d) {
        Intrinsics.checkNotNullParameter(interfaceC42755d, "<set-?>");
        this.density = interfaceC42755d;
    }

    /* renamed from: y */
    public final void m15732y(@NotNull InterfaceC3327m0 interfaceC3327m0) {
        Intrinsics.checkNotNullParameter(interfaceC3327m0, "<set-?>");
        this.measureScope = interfaceC3327m0;
    }

    @Override // p690w2.C78682b.b
    /* renamed from: a */
    public void mo15709a() {
    }
}
