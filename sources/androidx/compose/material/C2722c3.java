package androidx.compose.material;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C1960j0;
import androidx.compose.foundation.C1964k1;
import androidx.compose.foundation.C1965l;
import androidx.compose.foundation.C2259n0;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.gestures.C1900a0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2764j3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3091s;
import androidx.compose.p019ui.graphics.C3180h2;
import androidx.compose.p019ui.graphics.C3215q1;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.location.GeofenceStatusCodes;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53480p1;
import kotlin.C53493s2;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C76878a;
import kotlin.C76882b;
import kotlin.C76926m;
import kotlin.C76969y1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53429e1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.reflect.KFunction;
import lu3.C45420c;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0005a;
import p002a0.InterfaceC0013i;
import p002a0.InterfaceC0016l;
import p002a0.InterfaceC0018n;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21067m;
import p226f1.InterfaceC26244f;
import p396l2.C42753b;
import p396l2.C42759h;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p421m1.C45869m0;
import p421m1.C45870n;
import p421m1.InterfaceC45848c;
import p421m1.InterfaceC45853e0;
import p421m1.PointerInputChange;
import p437n2.C53612b;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p760y0.SnapshotStateList;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: Slider.kt */
@Metadata(m122959d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0081\u0001\u0010\u0011\u001a\u00020\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0018\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0000\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0003\u0010\f\u001a\u00020\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001am\u0010\u001d\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001aF\u0010$\u001a\u00020\u0004*\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010#\u001a\u00020 H\u0003ø\u0001\u0000¢\u0006\u0004\b$\u0010%\u001aU\u0010(\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00152\u0006\u0010&\u001a\u00020\u00012\u0006\u0010'\u001a\u00020\u0001H\u0003¢\u0006\u0004\b(\u0010)\u001a5\u0010-\u001a\u00020\u00012\u0006\u0010*\u001a\u00020\u00012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00152\u0006\u0010+\u001a\u00020\u00012\u0006\u0010,\u001a\u00020\u0001H\u0002¢\u0006\u0004\b-\u0010.\u001a5\u00106\u001a\u0010\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u0001\u0018\u000104*\u00020/2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u000202H\u0082@ø\u0001\u0000¢\u0006\u0004\b6\u00107\u001a\u001d\u00108\u001a\b\u0012\u0004\u0012\u00020\u00010\u00152\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b8\u00109\u001a7\u0010?\u001a\u00020\u00012\u0006\u0010:\u001a\u00020\u00012\u0006\u0010;\u001a\u00020\u00012\u0006\u0010<\u001a\u00020\u00012\u0006\u0010=\u001a\u00020\u00012\u0006\u0010>\u001a\u00020\u0001H\u0002¢\u0006\u0004\b?\u0010@\u001aC\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010:\u001a\u00020\u00012\u0006\u0010;\u001a\u00020\u00012\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010=\u001a\u00020\u00012\u0006\u0010>\u001a\u00020\u0001H\u0002¢\u0006\u0004\bB\u0010C\u001a'\u0010F\u001a\u00020\u00012\u0006\u0010D\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010E\u001a\u00020\u0001H\u0002¢\u0006\u0004\bF\u0010G\u001aU\u0010D\u001a\u00020\u00042\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00010J2\u0006\u0010\u0002\u001a\u00020\u0001H\u0003¢\u0006\u0004\bD\u0010L\u001ac\u0010A\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\bA\u0010M\u001a\u009f\u0001\u0010U\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00010N2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00010N2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010Q\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u00012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0018\u0010R\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u00030N2\u001e\u0010T\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040S0NH\u0002¢\u0006\u0004\bU\u0010V\"\u001a\u0010Z\u001a\u00020 8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bD\u0010W\u001a\u0004\bX\u0010Y\"\u0014\u0010[\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010W\"\u0014\u0010\\\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010W\"\u0014\u0010]\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010W\"\u001a\u0010_\u001a\u00020 8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010W\u001a\u0004\b^\u0010Y\"\u0014\u0010a\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010W\"\u0014\u0010c\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010W\"\u0014\u0010f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010e\"\u001a\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00010g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010i\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006k"}, m122960d2 = {"Lkotlin/ranges/ClosedFloatingPointRange;", "", "value", "Lkotlin/Function1;", "", "onValueChange", "Landroidx/compose/ui/Modifier;", "modifier", "", "enabled", "valueRange", "", "steps", "Lkotlin/Function0;", "onValueChangeFinished", "Landroidx/compose/material/a3;", "colors", "b", "(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLkotlin/ranges/ClosedFloatingPointRange;ILkotlin/jvm/functions/Function0;Landroidx/compose/material/a3;Landroidx/compose/runtime/a;II)V", "positionFractionStart", "positionFractionEnd", "", "tickFractions", OTUXParamsKeys.OT_UX_WIDTH, "La0/l;", "startInteractionSource", "endInteractionSource", "startThumbSemantics", "endThumbSemantics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ZFFLjava/util/List;Landroidx/compose/material/a3;FLa0/l;La0/l;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/layout/k;", "Ll2/h;", "offset", "interactionSource", "thumbSize", "d", "(Landroidx/compose/foundation/layout/k;Landroidx/compose/ui/Modifier;FLa0/l;Landroidx/compose/material/a3;ZFLandroidx/compose/runtime/a;I)V", "thumbPx", "trackStrokeWidth", "e", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material/a3;ZFFLjava/util/List;FFLandroidx/compose/runtime/a;I)V", "current", "minPx", "maxPx", "y", "(FLjava/util/List;FF)F", "Lm1/c;", "Lm1/w;", "id", "Lm1/i0;", "type", "Lkotlin/Pair;", "Lm1/x;", "r", "(Lm1/c;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "z", "(I)Ljava/util/List;", "a1", "b1", "x1", "a2", "b2", Defaults.ABLY_VERSION_PARAM, "(FFFFF)F", "x", "w", "(FFLkotlin/ranges/ClosedFloatingPointRange;FF)Lkotlin/ranges/ClosedFloatingPointRange;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "pos", "s", "(FFF)F", "scaleToOffset", "trackRange", "Ln0/i1;", "valueState", "(Lkotlin/jvm/functions/Function1;Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/ranges/ClosedFloatingPointRange;Ln0/i1;FLandroidx/compose/runtime/a;I)V", "(Landroidx/compose/ui/Modifier;FZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;I)Landroidx/compose/ui/Modifier;", "Ln0/d3;", "rawOffsetStart", "rawOffsetEnd", "isRtl", "gestureEndAction", "Lkotlin/Function2;", "onDrag", "u", "(Landroidx/compose/ui/Modifier;La0/l;La0/l;Ln0/d3;Ln0/d3;ZZFLkotlin/ranges/ClosedFloatingPointRange;Ln0/d3;Ln0/d3;)Landroidx/compose/ui/Modifier;", "F", "t", "()F", "ThumbRadius", "ThumbRippleRadius", "ThumbDefaultElevation", "ThumbPressedElevation", "getTrackHeight", "TrackHeight", PhoneLaunchActivity.TAG, "SliderHeight", "g", "SliderMinWidth", "h", "Landroidx/compose/ui/Modifier;", "DefaultSliderConstraints", "Lv/y1;", "i", "Lv/y1;", "SliderToTickAnimation", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.c3 */
/* loaded from: classes.dex */
public final class C2722c3 {

    /* renamed from: a */
    public static final float f14248a = C42759h.m134762p(10);

    /* renamed from: b */
    public static final float f14249b = C42759h.m134762p(24);

    /* renamed from: c */
    public static final float f14250c = C42759h.m134762p(1);

    /* renamed from: d */
    public static final float f14251d = C42759h.m134762p(6);

    /* renamed from: e */
    public static final float f14252e = C42759h.m134762p(4);

    /* renamed from: f */
    public static final float f14253f;

    /* renamed from: g */
    public static final float f14254g;

    /* renamed from: h */
    @NotNull
    public static final Modifier f14255h;

    /* renamed from: i */
    @NotNull
    public static final C76969y1<Float> f14256i;

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.c3$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f14257d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Float, Float> f14258e;

        /* renamed from: f */
        public final /* synthetic */ float f14259f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Float> f14260g;

        /* renamed from: h */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f14261h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(ClosedFloatingPointRange<Float> closedFloatingPointRange, Function1<? super Float, Float> function1, float f14, InterfaceC53449i1<Float> interfaceC53449i1, ClosedFloatingPointRange<Float> closedFloatingPointRange2) {
            super(0);
            this.f14257d = closedFloatingPointRange;
            this.f14258e = function1;
            this.f14259f = f14;
            this.f14260g = interfaceC53449i1;
            this.f14261h = closedFloatingPointRange2;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            float fFloatValue = (this.f14257d.mo123923k().floatValue() - this.f14257d.getStart().floatValue()) / 1000;
            float fFloatValue2 = this.f14258e.invoke(Float.valueOf(this.f14259f)).floatValue();
            if (Math.abs(fFloatValue2 - this.f14260g.getValue().floatValue()) <= fFloatValue || !this.f14261h.mo123922b(this.f14260g.getValue())) {
                return;
            }
            this.f14260g.setValue(Float.valueOf(fFloatValue2));
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.c3$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Float, Float> f14262d;

        /* renamed from: e */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f14263e;

        /* renamed from: f */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f14264f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Float> f14265g;

        /* renamed from: h */
        public final /* synthetic */ float f14266h;

        /* renamed from: i */
        public final /* synthetic */ int f14267i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super Float, Float> function1, ClosedFloatingPointRange<Float> closedFloatingPointRange, ClosedFloatingPointRange<Float> closedFloatingPointRange2, InterfaceC53449i1<Float> interfaceC53449i1, float f14, int i14) {
            super(2);
            this.f14262d = function1;
            this.f14263e = closedFloatingPointRange;
            this.f14264f = closedFloatingPointRange2;
            this.f14265g = interfaceC53449i1;
            this.f14266h = f14;
            this.f14267i = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2722c3.m10697a(this.f14262d, this.f14263e, this.f14264f, this.f14265g, this.f14266h, interfaceC3048a, C53512x1.m167679a(this.f14267i | 1));
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/n;", "", "h", "(Landroidx/compose/foundation/layout/n;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.c3$c */
    public static final class c extends Lambda implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f14268d;

        /* renamed from: e */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f14269e;

        /* renamed from: f */
        public final /* synthetic */ List<Float> f14270f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f14271g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53426d3<Function1<ClosedFloatingPointRange<Float>, Unit>> f14272h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC0016l f14273i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC0016l f14274j;

        /* renamed from: k */
        public final /* synthetic */ boolean f14275k;

        /* renamed from: l */
        public final /* synthetic */ int f14276l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC2710a3 f14277m;

        /* compiled from: Slider.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.material.c3$c$a */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Float, Float> {

            /* renamed from: d */
            public final /* synthetic */ ClosedFloatingPointRange<Float> f14278d;

            /* renamed from: e */
            public final /* synthetic */ Ref.FloatRef f14279e;

            /* renamed from: f */
            public final /* synthetic */ Ref.FloatRef f14280f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ClosedFloatingPointRange<Float> closedFloatingPointRange, Ref.FloatRef floatRef, Ref.FloatRef floatRef2) {
                super(1, Intrinsics.Kotlin.class, "scaleToOffset", "invoke$scaleToOffset(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;F)F", 0);
                this.f14278d = closedFloatingPointRange;
                this.f14279e = floatRef;
                this.f14280f = floatRef2;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Float invoke(Float f14) {
                return m10728r(f14.floatValue());
            }

            @NotNull
            /* renamed from: r */
            public final Float m10728r(float f14) {
                return Float.valueOf(c.m10725i(this.f14278d, this.f14279e, this.f14280f, f14));
            }
        }

        /* compiled from: Slider.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.material.c3$c$b */
        public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<Float, Float> {

            /* renamed from: d */
            public final /* synthetic */ ClosedFloatingPointRange<Float> f14281d;

            /* renamed from: e */
            public final /* synthetic */ Ref.FloatRef f14282e;

            /* renamed from: f */
            public final /* synthetic */ Ref.FloatRef f14283f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ClosedFloatingPointRange<Float> closedFloatingPointRange, Ref.FloatRef floatRef, Ref.FloatRef floatRef2) {
                super(1, Intrinsics.Kotlin.class, "scaleToOffset", "invoke$scaleToOffset(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;F)F", 0);
                this.f14281d = closedFloatingPointRange;
                this.f14282e = floatRef;
                this.f14283f = floatRef2;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Float invoke(Float f14) {
                return m10729r(f14.floatValue());
            }

            @NotNull
            /* renamed from: r */
            public final Float m10729r(float f14) {
                return Float.valueOf(c.m10725i(this.f14281d, this.f14282e, this.f14283f, f14));
            }
        }

        /* compiled from: Slider.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.c3$c$c, reason: collision with other inner class name */
        public static final class C89162c extends Lambda implements Function1<Float, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53426d3<Function1<ClosedFloatingPointRange<Float>, Unit>> f14284d;

            /* renamed from: e */
            public final /* synthetic */ float f14285e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C89162c(InterfaceC53426d3<? extends Function1<? super ClosedFloatingPointRange<Float>, Unit>> interfaceC53426d3, float f14) {
                super(1);
                this.f14284d = interfaceC53426d3;
                this.f14285e = f14;
            }

            /* renamed from: a */
            public final void m10730a(float f14) {
                this.f14284d.getValue().invoke(C45420c.m143229b(this.f14285e, f14));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Float f14) {
                m10730a(f14.floatValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: Slider.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "isStart", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.c3$c$d */
        public static final class d extends Lambda implements Function1<Boolean, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53429e1 f14286d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53429e1 f14287e;

            /* renamed from: f */
            public final /* synthetic */ List<Float> f14288f;

            /* renamed from: g */
            public final /* synthetic */ Ref.FloatRef f14289g;

            /* renamed from: h */
            public final /* synthetic */ Ref.FloatRef f14290h;

            /* renamed from: i */
            public final /* synthetic */ Function0<Unit> f14291i;

            /* renamed from: j */
            public final /* synthetic */ InterfaceC84103o0 f14292j;

            /* renamed from: k */
            public final /* synthetic */ InterfaceC53426d3<Function1<ClosedFloatingPointRange<Float>, Unit>> f14293k;

            /* renamed from: l */
            public final /* synthetic */ ClosedFloatingPointRange<Float> f14294l;

            /* compiled from: Slider.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.material.SliderKt$RangeSlider$2$gestureEndAction$1$1$1", m123675f = "Slider.kt", m123676l = {366}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.material.c3$c$d$a */
            public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f14295d;

                /* renamed from: e */
                public final /* synthetic */ float f14296e;

                /* renamed from: f */
                public final /* synthetic */ float f14297f;

                /* renamed from: g */
                public final /* synthetic */ Function0<Unit> f14298g;

                /* renamed from: h */
                public final /* synthetic */ boolean f14299h;

                /* renamed from: i */
                public final /* synthetic */ InterfaceC53429e1 f14300i;

                /* renamed from: j */
                public final /* synthetic */ InterfaceC53429e1 f14301j;

                /* renamed from: k */
                public final /* synthetic */ InterfaceC53426d3<Function1<ClosedFloatingPointRange<Float>, Unit>> f14302k;

                /* renamed from: l */
                public final /* synthetic */ Ref.FloatRef f14303l;

                /* renamed from: m */
                public final /* synthetic */ Ref.FloatRef f14304m;

                /* renamed from: n */
                public final /* synthetic */ ClosedFloatingPointRange<Float> f14305n;

                /* compiled from: Slider.kt */
                @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lv/a;", "", "Lv/m;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
                /* renamed from: androidx.compose.material.c3$c$d$a$a, reason: collision with other inner class name */
                public static final class C89163a extends Lambda implements Function1<C76878a<Float, C76926m>, Unit> {

                    /* renamed from: d */
                    public final /* synthetic */ boolean f14306d;

                    /* renamed from: e */
                    public final /* synthetic */ InterfaceC53429e1 f14307e;

                    /* renamed from: f */
                    public final /* synthetic */ InterfaceC53429e1 f14308f;

                    /* renamed from: g */
                    public final /* synthetic */ InterfaceC53426d3<Function1<ClosedFloatingPointRange<Float>, Unit>> f14309g;

                    /* renamed from: h */
                    public final /* synthetic */ Ref.FloatRef f14310h;

                    /* renamed from: i */
                    public final /* synthetic */ Ref.FloatRef f14311i;

                    /* renamed from: j */
                    public final /* synthetic */ ClosedFloatingPointRange<Float> f14312j;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C89163a(boolean z14, InterfaceC53429e1 interfaceC53429e1, InterfaceC53429e1 interfaceC53429e12, InterfaceC53426d3<? extends Function1<? super ClosedFloatingPointRange<Float>, Unit>> interfaceC53426d3, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, ClosedFloatingPointRange<Float> closedFloatingPointRange) {
                        super(1);
                        this.f14306d = z14;
                        this.f14307e = interfaceC53429e1;
                        this.f14308f = interfaceC53429e12;
                        this.f14309g = interfaceC53426d3;
                        this.f14310h = floatRef;
                        this.f14311i = floatRef2;
                        this.f14312j = closedFloatingPointRange;
                    }

                    /* renamed from: a */
                    public final void m10732a(@NotNull C76878a<Float, C76926m> c76878a) {
                        (this.f14306d ? this.f14307e : this.f14308f).mo12772k(c76878a.m240822n().floatValue());
                        this.f14309g.getValue().invoke(c.m10726m(this.f14310h, this.f14311i, this.f14312j, C45420c.m143229b(this.f14307e.mo12771a(), this.f14308f.mo12771a())));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C76878a<Float, C76926m> c76878a) {
                        m10732a(c76878a);
                        return Unit.f159932a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(float f14, float f15, Function0<Unit> function0, boolean z14, InterfaceC53429e1 interfaceC53429e1, InterfaceC53429e1 interfaceC53429e12, InterfaceC53426d3<? extends Function1<? super ClosedFloatingPointRange<Float>, Unit>> interfaceC53426d3, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, ClosedFloatingPointRange<Float> closedFloatingPointRange, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.f14296e = f14;
                    this.f14297f = f15;
                    this.f14298g = function0;
                    this.f14299h = z14;
                    this.f14300i = interfaceC53429e1;
                    this.f14301j = interfaceC53429e12;
                    this.f14302k = interfaceC53426d3;
                    this.f14303l = floatRef;
                    this.f14304m = floatRef2;
                    this.f14305n = closedFloatingPointRange;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new a(this.f14296e, this.f14297f, this.f14298g, this.f14299h, this.f14300i, this.f14301j, this.f14302k, this.f14303l, this.f14304m, this.f14305n, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f14295d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C76878a c76878aM240842b = C76882b.m240842b(this.f14296e, 0.0f, 2, null);
                        Float fM123671c = Boxing.m123671c(this.f14297f);
                        C76969y1 c76969y1 = C2722c3.f14256i;
                        Float fM123671c2 = Boxing.m123671c(0.0f);
                        C89163a c89163a = new C89163a(this.f14299h, this.f14300i, this.f14301j, this.f14302k, this.f14303l, this.f14304m, this.f14305n);
                        this.f14295d = 1;
                        if (c76878aM240842b.m240815f(fM123671c, c76969y1, fM123671c2, c89163a, this) == objM68194g) {
                            return objM68194g;
                        }
                    } else {
                        if (i14 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m122984b(obj);
                    }
                    Function0<Unit> function0 = this.f14298g;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public d(InterfaceC53429e1 interfaceC53429e1, InterfaceC53429e1 interfaceC53429e12, List<Float> list, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, Function0<Unit> function0, InterfaceC84103o0 interfaceC84103o0, InterfaceC53426d3<? extends Function1<? super ClosedFloatingPointRange<Float>, Unit>> interfaceC53426d3, ClosedFloatingPointRange<Float> closedFloatingPointRange) {
                super(1);
                this.f14286d = interfaceC53429e1;
                this.f14287e = interfaceC53429e12;
                this.f14288f = list;
                this.f14289g = floatRef;
                this.f14290h = floatRef2;
                this.f14291i = function0;
                this.f14292j = interfaceC84103o0;
                this.f14293k = interfaceC53426d3;
                this.f14294l = closedFloatingPointRange;
            }

            /* renamed from: a */
            public final void m10731a(boolean z14) {
                float fMo12771a = (z14 ? this.f14286d : this.f14287e).mo12771a();
                float fM10721y = C2722c3.m10721y(fMo12771a, this.f14288f, this.f14289g.f160325d, this.f14290h.f160325d);
                if (fMo12771a != fM10721y) {
                    C84086k.m264625d(this.f14292j, null, null, new a(fMo12771a, fM10721y, this.f14291i, z14, this.f14286d, this.f14287e, this.f14293k, this.f14289g, this.f14290h, this.f14294l, null), 3, null);
                    return;
                }
                Function0<Unit> function0 = this.f14291i;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m10731a(bool.booleanValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: Slider.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "isStart", "", "offset", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZF)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.c3$c$e */
        public static final class e extends Lambda implements Function2<Boolean, Float, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53429e1 f14313d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53429e1 f14314e;

            /* renamed from: f */
            public final /* synthetic */ ClosedFloatingPointRange<Float> f14315f;

            /* renamed from: g */
            public final /* synthetic */ Ref.FloatRef f14316g;

            /* renamed from: h */
            public final /* synthetic */ Ref.FloatRef f14317h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC53426d3<Function1<ClosedFloatingPointRange<Float>, Unit>> f14318i;

            /* renamed from: j */
            public final /* synthetic */ ClosedFloatingPointRange<Float> f14319j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public e(InterfaceC53429e1 interfaceC53429e1, InterfaceC53429e1 interfaceC53429e12, ClosedFloatingPointRange<Float> closedFloatingPointRange, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, InterfaceC53426d3<? extends Function1<? super ClosedFloatingPointRange<Float>, Unit>> interfaceC53426d3, ClosedFloatingPointRange<Float> closedFloatingPointRange2) {
                super(2);
                this.f14313d = interfaceC53429e1;
                this.f14314e = interfaceC53429e12;
                this.f14315f = closedFloatingPointRange;
                this.f14316g = floatRef;
                this.f14317h = floatRef2;
                this.f14318i = interfaceC53426d3;
                this.f14319j = closedFloatingPointRange2;
            }

            /* renamed from: a */
            public final void m10733a(boolean z14, float f14) {
                ClosedFloatingPointRange<Float> closedFloatingPointRangeM143229b;
                if (z14) {
                    InterfaceC53429e1 interfaceC53429e1 = this.f14313d;
                    interfaceC53429e1.mo12772k(interfaceC53429e1.mo12771a() + f14);
                    this.f14314e.mo12772k(c.m10725i(this.f14319j, this.f14316g, this.f14317h, this.f14315f.mo123923k().floatValue()));
                    float fMo12771a = this.f14314e.mo12771a();
                    closedFloatingPointRangeM143229b = C45420c.m143229b(C41123b.m123978p(this.f14313d.mo12771a(), this.f14316g.f160325d, fMo12771a), fMo12771a);
                } else {
                    InterfaceC53429e1 interfaceC53429e12 = this.f14314e;
                    interfaceC53429e12.mo12772k(interfaceC53429e12.mo12771a() + f14);
                    this.f14313d.mo12772k(c.m10725i(this.f14319j, this.f14316g, this.f14317h, this.f14315f.getStart().floatValue()));
                    float fMo12771a2 = this.f14313d.mo12771a();
                    closedFloatingPointRangeM143229b = C45420c.m143229b(fMo12771a2, C41123b.m123978p(this.f14314e.mo12771a(), fMo12771a2, this.f14317h.f160325d));
                }
                this.f14318i.getValue().invoke(c.m10726m(this.f14316g, this.f14317h, this.f14319j, closedFloatingPointRangeM143229b));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Float f14) {
                m10733a(bool.booleanValue(), f14.floatValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: Slider.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.c3$c$f */
        public static final class f extends Lambda implements Function1<Float, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53426d3<Function1<ClosedFloatingPointRange<Float>, Unit>> f14320d;

            /* renamed from: e */
            public final /* synthetic */ float f14321e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public f(InterfaceC53426d3<? extends Function1<? super ClosedFloatingPointRange<Float>, Unit>> interfaceC53426d3, float f14) {
                super(1);
                this.f14320d = interfaceC53426d3;
                this.f14321e = f14;
            }

            /* renamed from: a */
            public final void m10734a(float f14) {
                this.f14320d.getValue().invoke(C45420c.m143229b(f14, this.f14321e));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Float f14) {
                m10734a(f14.floatValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(ClosedFloatingPointRange<Float> closedFloatingPointRange, ClosedFloatingPointRange<Float> closedFloatingPointRange2, List<Float> list, Function0<Unit> function0, InterfaceC53426d3<? extends Function1<? super ClosedFloatingPointRange<Float>, Unit>> interfaceC53426d3, InterfaceC0016l interfaceC0016l, InterfaceC0016l interfaceC0016l2, boolean z14, int i14, InterfaceC2710a3 interfaceC2710a3) {
            super(3);
            this.f14268d = closedFloatingPointRange;
            this.f14269e = closedFloatingPointRange2;
            this.f14270f = list;
            this.f14271g = function0;
            this.f14272h = interfaceC53426d3;
            this.f14273i = interfaceC0016l;
            this.f14274j = interfaceC0016l2;
            this.f14275k = z14;
            this.f14276l = i14;
            this.f14277m = interfaceC2710a3;
        }

        /* renamed from: i */
        public static final float m10725i(ClosedFloatingPointRange<Float> closedFloatingPointRange, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, float f14) {
            return C2722c3.m10718v(closedFloatingPointRange.getStart().floatValue(), closedFloatingPointRange.mo123923k().floatValue(), f14, floatRef.f160325d, floatRef2.f160325d);
        }

        /* renamed from: m */
        public static final ClosedFloatingPointRange<Float> m10726m(Ref.FloatRef floatRef, Ref.FloatRef floatRef2, ClosedFloatingPointRange<Float> closedFloatingPointRange, ClosedFloatingPointRange<Float> closedFloatingPointRange2) {
            return C2722c3.m10719w(floatRef.f160325d, floatRef2.f160325d, closedFloatingPointRange2, closedFloatingPointRange.getStart().floatValue(), closedFloatingPointRange.mo123923k().floatValue());
        }

        /* renamed from: h */
        public final void m10727h(@NotNull InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC2030n interfaceC2030n2;
            int i15;
            Ref.FloatRef floatRef;
            Ref.FloatRef floatRef2;
            if ((i14 & 6) == 0) {
                interfaceC2030n2 = interfaceC2030n;
                i15 = i14 | (interfaceC3048a.mo12268t(interfaceC2030n2) ? 4 : 2);
            } else {
                interfaceC2030n2 = interfaceC2030n;
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(652589923, i15, -1, "androidx.compose.material.RangeSlider.<anonymous> (Slider.kt:320)");
            }
            boolean z14 = interfaceC3048a.mo12231e(C3448c1.m14932m()) == EnumC42771t.Rtl;
            float fM134727l = C42753b.m134727l(interfaceC2030n2.getConstraints());
            Ref.FloatRef floatRef3 = new Ref.FloatRef();
            Ref.FloatRef floatRef4 = new Ref.FloatRef();
            InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
            floatRef3.f160325d = fM134727l - interfaceC42755d.mo6765w1(C2722c3.m10716t());
            floatRef4.f160325d = interfaceC42755d.mo6765w1(C2722c3.m10716t());
            ClosedFloatingPointRange<Float> closedFloatingPointRange = this.f14269e;
            ClosedFloatingPointRange<Float> closedFloatingPointRange2 = this.f14268d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53480p1.m167583a(m10725i(closedFloatingPointRange2, floatRef4, floatRef3, closedFloatingPointRange.getStart().floatValue()));
                interfaceC3048a.mo12187I(objMo12199O);
            }
            InterfaceC53429e1 interfaceC53429e1 = (InterfaceC53429e1) objMo12199O;
            ClosedFloatingPointRange<Float> closedFloatingPointRange3 = this.f14269e;
            ClosedFloatingPointRange<Float> closedFloatingPointRange4 = this.f14268d;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53480p1.m167583a(m10725i(closedFloatingPointRange4, floatRef4, floatRef3, closedFloatingPointRange3.mo123923k().floatValue()));
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            InterfaceC53429e1 interfaceC53429e12 = (InterfaceC53429e1) objMo12199O2;
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f14268d) | interfaceC3048a.mo12277w(floatRef4.f160325d) | interfaceC3048a.mo12277w(floatRef3.f160325d);
            ClosedFloatingPointRange<Float> closedFloatingPointRange5 = this.f14268d;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new a(closedFloatingPointRange5, floatRef4, floatRef3);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            C2722c3.m10697a((Function1) ((KFunction) objMo12199O3), this.f14268d, C45420c.m143229b(floatRef4.f160325d, floatRef3.f160325d), interfaceC53429e1, this.f14269e.getStart().floatValue(), interfaceC3048a, 3072);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f14268d) | interfaceC3048a.mo12277w(floatRef4.f160325d) | interfaceC3048a.mo12277w(floatRef3.f160325d);
            ClosedFloatingPointRange<Float> closedFloatingPointRange6 = this.f14268d;
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new b(closedFloatingPointRange6, floatRef4, floatRef3);
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            C2722c3.m10697a((Function1) ((KFunction) objMo12199O4), this.f14268d, C45420c.m143229b(floatRef4.f160325d, floatRef3.f160325d), interfaceC53429e12, this.f14269e.mo123923k().floatValue(), interfaceC3048a, 3072);
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
                interfaceC3048a.mo12187I(c53498u);
                objMo12199O5 = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O5).getCoroutineScope();
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f14270f) | interfaceC3048a.mo12277w(floatRef4.f160325d) | interfaceC3048a.mo12277w(floatRef3.f160325d) | interfaceC3048a.mo12268t(this.f14271g) | interfaceC3048a.mo12203Q(coroutineScope) | interfaceC3048a.mo12268t(this.f14272h) | interfaceC3048a.mo12268t(this.f14268d);
            List<Float> list = this.f14270f;
            Function0<Unit> function0 = this.f14271g;
            InterfaceC53426d3<Function1<ClosedFloatingPointRange<Float>, Unit>> interfaceC53426d3 = this.f14272h;
            ClosedFloatingPointRange<Float> closedFloatingPointRange7 = this.f14268d;
            Object objMo12199O6 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new d(interfaceC53429e1, interfaceC53429e12, list, floatRef4, floatRef3, function0, coroutineScope, interfaceC53426d3, closedFloatingPointRange7);
                floatRef = floatRef4;
                floatRef2 = floatRef3;
                interfaceC3048a.mo12187I(objMo12199O6);
            } else {
                floatRef2 = floatRef3;
                floatRef = floatRef4;
            }
            InterfaceC53426d3 interfaceC53426d3M167631r = C53493s2.m167631r((Function1) objMo12199O6, interfaceC3048a, 0);
            boolean zMo12268t3 = interfaceC3048a.mo12268t(this.f14268d) | interfaceC3048a.mo12277w(floatRef.f160325d) | interfaceC3048a.mo12277w(floatRef2.f160325d) | interfaceC3048a.mo12268t(this.f14269e) | interfaceC3048a.mo12268t(this.f14272h);
            ClosedFloatingPointRange<Float> closedFloatingPointRange8 = this.f14269e;
            InterfaceC53426d3<Function1<ClosedFloatingPointRange<Float>, Unit>> interfaceC53426d32 = this.f14272h;
            ClosedFloatingPointRange<Float> closedFloatingPointRange9 = this.f14268d;
            Object objMo12199O7 = interfaceC3048a.mo12199O();
            if (zMo12268t3 || objMo12199O7 == companion.m12453a()) {
                objMo12199O7 = new e(interfaceC53429e1, interfaceC53429e12, closedFloatingPointRange8, floatRef, floatRef2, interfaceC53426d32, closedFloatingPointRange9);
                interfaceC3048a.mo12187I(objMo12199O7);
            }
            InterfaceC53426d3 interfaceC53426d3M167631r2 = C53493s2.m167631r((Function2) objMo12199O7, interfaceC3048a, 0);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM10717u = C2722c3.m10717u(companion2, this.f14273i, this.f14274j, interfaceC53429e1, interfaceC53429e12, this.f14275k, z14, fM134727l, this.f14268d, interfaceC53426d3M167631r, interfaceC53426d3M167631r2);
            float fM123978p = C41123b.m123978p(this.f14269e.getStart().floatValue(), this.f14268d.getStart().floatValue(), this.f14269e.mo123923k().floatValue());
            float fM123978p2 = C41123b.m123978p(this.f14269e.mo123923k().floatValue(), this.f14269e.getStart().floatValue(), this.f14268d.mo123923k().floatValue());
            float fM10715s = C2722c3.m10715s(this.f14268d.getStart().floatValue(), this.f14268d.mo123923k().floatValue(), fM123978p);
            float fM10715s2 = C2722c3.m10715s(this.f14268d.getStart().floatValue(), this.f14268d.mo123923k().floatValue(), fM123978p2);
            int iFloor = (int) Math.floor(this.f14276l * fM10715s2);
            int iFloor2 = (int) Math.floor(this.f14276l * (1.0f - fM10715s));
            boolean z15 = this.f14275k;
            boolean zMo12268t4 = interfaceC3048a.mo12268t(this.f14272h) | interfaceC3048a.mo12277w(fM123978p2);
            InterfaceC53426d3<Function1<ClosedFloatingPointRange<Float>, Unit>> interfaceC53426d33 = this.f14272h;
            Object objMo12199O8 = interfaceC3048a.mo12199O();
            if (zMo12268t4 || objMo12199O8 == companion.m12453a()) {
                objMo12199O8 = new f(interfaceC53426d33, fM123978p2);
                interfaceC3048a.mo12187I(objMo12199O8);
            }
            Modifier modifierM10720x = C2722c3.m10720x(companion2, fM123978p, z15, (Function1) objMo12199O8, this.f14271g, C45420c.m143229b(this.f14268d.getStart().floatValue(), fM123978p2), iFloor);
            boolean z16 = this.f14275k;
            boolean zMo12268t5 = interfaceC3048a.mo12268t(this.f14272h) | interfaceC3048a.mo12277w(fM123978p);
            InterfaceC53426d3<Function1<ClosedFloatingPointRange<Float>, Unit>> interfaceC53426d34 = this.f14272h;
            Object objMo12199O9 = interfaceC3048a.mo12199O();
            if (zMo12268t5 || objMo12199O9 == companion.m12453a()) {
                objMo12199O9 = new C89162c(interfaceC53426d34, fM123978p);
                interfaceC3048a.mo12187I(objMo12199O9);
            }
            C2722c3.m10699c(this.f14275k, fM10715s, fM10715s2, this.f14270f, this.f14277m, floatRef2.f160325d - floatRef.f160325d, this.f14273i, this.f14274j, modifierM10717u, modifierM10720x, C2722c3.m10720x(companion2, fM123978p2, z16, (Function1) objMo12199O9, this.f14271g, C45420c.m143229b(fM123978p, this.f14268d.mo123923k().floatValue()), iFloor2), interfaceC3048a, 14155776, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m10727h(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.c3$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f14322d;

        /* renamed from: e */
        public final /* synthetic */ Function1<ClosedFloatingPointRange<Float>, Unit> f14323e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f14324f;

        /* renamed from: g */
        public final /* synthetic */ boolean f14325g;

        /* renamed from: h */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f14326h;

        /* renamed from: i */
        public final /* synthetic */ int f14327i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f14328j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC2710a3 f14329k;

        /* renamed from: l */
        public final /* synthetic */ int f14330l;

        /* renamed from: m */
        public final /* synthetic */ int f14331m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(ClosedFloatingPointRange<Float> closedFloatingPointRange, Function1<? super ClosedFloatingPointRange<Float>, Unit> function1, Modifier modifier, boolean z14, ClosedFloatingPointRange<Float> closedFloatingPointRange2, int i14, Function0<Unit> function0, InterfaceC2710a3 interfaceC2710a3, int i15, int i16) {
            super(2);
            this.f14322d = closedFloatingPointRange;
            this.f14323e = function1;
            this.f14324f = modifier;
            this.f14325g = z14;
            this.f14326h = closedFloatingPointRange2;
            this.f14327i = i14;
            this.f14328j = function0;
            this.f14329k = interfaceC2710a3;
            this.f14330l = i15;
            this.f14331m = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2722c3.m10698b(this.f14322d, this.f14323e, this.f14324f, this.f14325g, this.f14326h, this.f14327i, this.f14328j, this.f14329k, interfaceC3048a, C53512x1.m167679a(this.f14330l | 1), this.f14331m);
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.c3$e */
    public static final class e extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f14332d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(1);
            this.f14332d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
            C77035t.m241632d0(interfaceC77038w, this.f14332d);
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.c3$f */
    public static final class f extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f14333d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str) {
            super(1);
            this.f14333d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
            C77035t.m241632d0(interfaceC77038w, this.f14333d);
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.c3$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f14334d;

        /* renamed from: e */
        public final /* synthetic */ float f14335e;

        /* renamed from: f */
        public final /* synthetic */ float f14336f;

        /* renamed from: g */
        public final /* synthetic */ List<Float> f14337g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC2710a3 f14338h;

        /* renamed from: i */
        public final /* synthetic */ float f14339i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC0016l f14340j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC0016l f14341k;

        /* renamed from: l */
        public final /* synthetic */ Modifier f14342l;

        /* renamed from: m */
        public final /* synthetic */ Modifier f14343m;

        /* renamed from: n */
        public final /* synthetic */ Modifier f14344n;

        /* renamed from: o */
        public final /* synthetic */ int f14345o;

        /* renamed from: p */
        public final /* synthetic */ int f14346p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z14, float f14, float f15, List<Float> list, InterfaceC2710a3 interfaceC2710a3, float f16, InterfaceC0016l interfaceC0016l, InterfaceC0016l interfaceC0016l2, Modifier modifier, Modifier modifier2, Modifier modifier3, int i14, int i15) {
            super(2);
            this.f14334d = z14;
            this.f14335e = f14;
            this.f14336f = f15;
            this.f14337g = list;
            this.f14338h = interfaceC2710a3;
            this.f14339i = f16;
            this.f14340j = interfaceC0016l;
            this.f14341k = interfaceC0016l2;
            this.f14342l = modifier;
            this.f14343m = modifier2;
            this.f14344n = modifier3;
            this.f14345o = i14;
            this.f14346p = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2722c3.m10699c(this.f14334d, this.f14335e, this.f14336f, this.f14337g, this.f14338h, this.f14339i, this.f14340j, this.f14341k, this.f14342l, this.f14343m, this.f14344n, interfaceC3048a, C53512x1.m167679a(this.f14345o | 1), C53512x1.m167679a(this.f14346p));
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material.SliderKt$SliderThumb$1$1$1", m123675f = "Slider.kt", m123676l = {704}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material.c3$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f14347d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0016l f14348e;

        /* renamed from: f */
        public final /* synthetic */ SnapshotStateList<InterfaceC0013i> f14349f;

        /* compiled from: Slider.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"La0/i;", "interaction", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(La0/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.c3$h$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ SnapshotStateList<InterfaceC0013i> f14350d;

            public a(SnapshotStateList<InterfaceC0013i> snapshotStateList) {
                this.f14350d = snapshotStateList;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(@NotNull InterfaceC0013i interfaceC0013i, @NotNull Continuation<? super Unit> continuation) {
                if (interfaceC0013i instanceof InterfaceC0018n.b) {
                    this.f14350d.add(interfaceC0013i);
                } else if (interfaceC0013i instanceof InterfaceC0018n.c) {
                    this.f14350d.remove(((InterfaceC0018n.c) interfaceC0013i).getPress());
                } else if (interfaceC0013i instanceof InterfaceC0018n.a) {
                    this.f14350d.remove(((InterfaceC0018n.a) interfaceC0013i).getPress());
                } else if (interfaceC0013i instanceof InterfaceC0005a.b) {
                    this.f14350d.add(interfaceC0013i);
                } else if (interfaceC0013i instanceof InterfaceC0005a.c) {
                    this.f14350d.remove(((InterfaceC0005a.c) interfaceC0013i).getStart());
                } else if (interfaceC0013i instanceof InterfaceC0005a.a) {
                    this.f14350d.remove(((InterfaceC0005a.a) interfaceC0013i).getStart());
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(InterfaceC0016l interfaceC0016l, SnapshotStateList<InterfaceC0013i> snapshotStateList, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f14348e = interfaceC0016l;
            this.f14349f = snapshotStateList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new h(this.f14348e, this.f14349f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f14347d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<InterfaceC0013i> interfaceC5604iMo15c = this.f14348e.mo15c();
                a aVar = new a(this.f14349f);
                this.f14347d = 1;
                if (interfaceC5604iMo15c.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.c3$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2021k f14351d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f14352e;

        /* renamed from: f */
        public final /* synthetic */ float f14353f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC0016l f14354g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC2710a3 f14355h;

        /* renamed from: i */
        public final /* synthetic */ boolean f14356i;

        /* renamed from: j */
        public final /* synthetic */ float f14357j;

        /* renamed from: k */
        public final /* synthetic */ int f14358k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(InterfaceC2021k interfaceC2021k, Modifier modifier, float f14, InterfaceC0016l interfaceC0016l, InterfaceC2710a3 interfaceC2710a3, boolean z14, float f15, int i14) {
            super(2);
            this.f14351d = interfaceC2021k;
            this.f14352e = modifier;
            this.f14353f = f14;
            this.f14354g = interfaceC0016l;
            this.f14355h = interfaceC2710a3;
            this.f14356i = z14;
            this.f14357j = f15;
            this.f14358k = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2722c3.m10700d(this.f14351d, this.f14352e, this.f14353f, this.f14354g, this.f14355h, this.f14356i, this.f14357j, interfaceC3048a, C53512x1.m167679a(this.f14358k | 1));
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.c3$j */
    public static final class j extends Lambda implements Function1<InterfaceC26244f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f14359d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<Color> f14360e;

        /* renamed from: f */
        public final /* synthetic */ float f14361f;

        /* renamed from: g */
        public final /* synthetic */ float f14362g;

        /* renamed from: h */
        public final /* synthetic */ float f14363h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53426d3<Color> f14364i;

        /* renamed from: j */
        public final /* synthetic */ List<Float> f14365j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53426d3<Color> f14366k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53426d3<Color> f14367l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(float f14, InterfaceC53426d3<Color> interfaceC53426d3, float f15, float f16, float f17, InterfaceC53426d3<Color> interfaceC53426d32, List<Float> list, InterfaceC53426d3<Color> interfaceC53426d33, InterfaceC53426d3<Color> interfaceC53426d34) {
            super(1);
            this.f14359d = f14;
            this.f14360e = interfaceC53426d3;
            this.f14361f = f15;
            this.f14362g = f16;
            this.f14363h = f17;
            this.f14364i = interfaceC53426d32;
            this.f14365j = list;
            this.f14366k = interfaceC53426d33;
            this.f14367l = interfaceC53426d34;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f interfaceC26244f) {
            boolean z14 = interfaceC26244f.getLayoutDirection() == EnumC42771t.Rtl;
            long jM61909a = C21062h.m61909a(this.f14359d, C21061g.m61897n(interfaceC26244f.mo77895v0()));
            long jM61909a2 = C21062h.m61909a(C21067m.m61968i(interfaceC26244f.mo77893d()) - this.f14359d, C21061g.m61897n(interfaceC26244f.mo77895v0()));
            long j14 = z14 ? jM61909a2 : jM61909a;
            long j15 = z14 ? jM61909a : jM61909a2;
            long value = this.f14360e.getValue().getValue();
            float f14 = this.f14361f;
            C3180h2.Companion companion = C3180h2.INSTANCE;
            InterfaceC26244f.m77890q0(interfaceC26244f, value, j14, j15, f14, companion.m13360b(), null, 0.0f, null, 0, 480, null);
            InterfaceC26244f.m77890q0(interfaceC26244f, this.f14364i.getValue().getValue(), C21062h.m61909a(C21061g.m61896m(j14) + ((C21061g.m61896m(j15) - C21061g.m61896m(j14)) * this.f14363h), C21061g.m61897n(interfaceC26244f.mo77895v0())), C21062h.m61909a(C21061g.m61896m(j14) + ((C21061g.m61896m(j15) - C21061g.m61896m(j14)) * this.f14362g), C21061g.m61897n(interfaceC26244f.mo77895v0())), this.f14361f, companion.m13360b(), null, 0.0f, null, 0, 480, null);
            List<Float> list = this.f14365j;
            float f15 = this.f14362g;
            float f16 = this.f14363h;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : list) {
                float fFloatValue = ((Number) obj).floatValue();
                Boolean boolValueOf = Boolean.valueOf(fFloatValue > f15 || fFloatValue < f16);
                Object arrayList = linkedHashMap.get(boolValueOf);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(boolValueOf, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            InterfaceC53426d3<Color> interfaceC53426d3 = this.f14366k;
            InterfaceC53426d3<Color> interfaceC53426d32 = this.f14367l;
            float f17 = this.f14361f;
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                boolean zBooleanValue = ((Boolean) entry.getKey()).booleanValue();
                List list2 = (List) entry.getValue();
                ArrayList arrayList2 = new ArrayList(list2.size());
                int size = list2.size();
                for (int i14 = 0; i14 < size; i14++) {
                    arrayList2.add(C21061g.m61887d(C21062h.m61909a(C21061g.m61896m(C21062h.m61913e(j14, j15, ((Number) list2.get(i14)).floatValue())), C21061g.m61897n(interfaceC26244f.mo77895v0()))));
                }
                InterfaceC26244f.m77886V0(interfaceC26244f, arrayList2, C3215q1.INSTANCE.m13549b(), (zBooleanValue ? interfaceC53426d3 : interfaceC53426d32).getValue().getValue(), f17, C3180h2.INSTANCE.m13360b(), null, 0.0f, null, 0, 480, null);
            }
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.c3$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f14368d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2710a3 f14369e;

        /* renamed from: f */
        public final /* synthetic */ boolean f14370f;

        /* renamed from: g */
        public final /* synthetic */ float f14371g;

        /* renamed from: h */
        public final /* synthetic */ float f14372h;

        /* renamed from: i */
        public final /* synthetic */ List<Float> f14373i;

        /* renamed from: j */
        public final /* synthetic */ float f14374j;

        /* renamed from: k */
        public final /* synthetic */ float f14375k;

        /* renamed from: l */
        public final /* synthetic */ int f14376l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Modifier modifier, InterfaceC2710a3 interfaceC2710a3, boolean z14, float f14, float f15, List<Float> list, float f16, float f17, int i14) {
            super(2);
            this.f14368d = modifier;
            this.f14369e = interfaceC2710a3;
            this.f14370f = z14;
            this.f14371g = f14;
            this.f14372h = f15;
            this.f14373i = list;
            this.f14374j = f16;
            this.f14375k = f17;
            this.f14376l = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2722c3.m10701e(this.f14368d, this.f14369e, this.f14370f, this.f14371g, this.f14372h, this.f14373i, this.f14374j, this.f14375k, interfaceC3048a, C53512x1.m167679a(this.f14376l | 1));
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.material.SliderKt", m123675f = "Slider.kt", m123676l = {821}, m123677m = "awaitSlop-8vUncbI")
    /* renamed from: androidx.compose.material.c3$l */
    public static final class l extends ContinuationImpl {

        /* renamed from: d */
        public Object f14377d;

        /* renamed from: e */
        public /* synthetic */ Object f14378e;

        /* renamed from: f */
        public int f14379f;

        public l(Continuation<? super l> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f14378e = obj;
            this.f14379f |= Integer.MIN_VALUE;
            return C2722c3.m10714r(null, 0L, 0, this);
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lm1/x;", "pointerInput", "", "offset", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/x;F)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.c3$m */
    public static final class m extends Lambda implements Function2<PointerInputChange, Float, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.FloatRef f14380d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(Ref.FloatRef floatRef) {
            super(2);
            this.f14380d = floatRef;
        }

        /* renamed from: a */
        public final void m10736a(@NotNull PointerInputChange pointerInputChange, float f14) {
            pointerInputChange.m144570a();
            this.f14380d.f160325d = f14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange, Float f14) {
            m10736a(pointerInputChange, f14.floatValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material.SliderKt$rangeSliderPressDragModifier$1", m123675f = "Slider.kt", m123676l = {992}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material.c3$n */
    public static final class n extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f14381d;

        /* renamed from: e */
        public /* synthetic */ Object f14382e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC0016l f14383f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC0016l f14384g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53426d3<Float> f14385h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53426d3<Float> f14386i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53426d3<Function2<Boolean, Float, Unit>> f14387j;

        /* renamed from: k */
        public final /* synthetic */ boolean f14388k;

        /* renamed from: l */
        public final /* synthetic */ float f14389l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC53426d3<Function1<Boolean, Unit>> f14390m;

        /* compiled from: Slider.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.material.SliderKt$rangeSliderPressDragModifier$1$1", m123675f = "Slider.kt", m123676l = {993}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.material.c3$n$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f14391d;

            /* renamed from: e */
            public /* synthetic */ Object f14392e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC45853e0 f14393f;

            /* renamed from: g */
            public final /* synthetic */ boolean f14394g;

            /* renamed from: h */
            public final /* synthetic */ float f14395h;

            /* renamed from: i */
            public final /* synthetic */ C2788o2 f14396i;

            /* renamed from: j */
            public final /* synthetic */ InterfaceC53426d3<Float> f14397j;

            /* renamed from: k */
            public final /* synthetic */ InterfaceC53426d3<Function1<Boolean, Unit>> f14398k;

            /* renamed from: l */
            public final /* synthetic */ InterfaceC53426d3<Float> f14399l;

            /* renamed from: m */
            public final /* synthetic */ InterfaceC53426d3<Function2<Boolean, Float, Unit>> f14400m;

            /* compiled from: Slider.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.material.SliderKt$rangeSliderPressDragModifier$1$1$1", m123675f = "Slider.kt", m123676l = {994, GeofenceStatusCodes.GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION, 1023}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.material.c3$n$a$a, reason: collision with other inner class name */
            public static final class C89164a extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public Object f14401d;

                /* renamed from: e */
                public Object f14402e;

                /* renamed from: f */
                public Object f14403f;

                /* renamed from: g */
                public Object f14404g;

                /* renamed from: h */
                public int f14405h;

                /* renamed from: i */
                public /* synthetic */ Object f14406i;

                /* renamed from: j */
                public final /* synthetic */ boolean f14407j;

                /* renamed from: k */
                public final /* synthetic */ float f14408k;

                /* renamed from: l */
                public final /* synthetic */ C2788o2 f14409l;

                /* renamed from: m */
                public final /* synthetic */ InterfaceC53426d3<Float> f14410m;

                /* renamed from: n */
                public final /* synthetic */ InterfaceC84103o0 f14411n;

                /* renamed from: o */
                public final /* synthetic */ InterfaceC53426d3<Function1<Boolean, Unit>> f14412o;

                /* renamed from: p */
                public final /* synthetic */ InterfaceC53426d3<Float> f14413p;

                /* renamed from: q */
                public final /* synthetic */ InterfaceC53426d3<Function2<Boolean, Float, Unit>> f14414q;

                /* compiled from: Slider.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
                @DebugMetadata(m123674c = "androidx.compose.material.SliderKt$rangeSliderPressDragModifier$1$1$1$2", m123675f = "Slider.kt", m123676l = {1040}, m123677m = "invokeSuspend")
                /* renamed from: androidx.compose.material.c3$n$a$a$a, reason: collision with other inner class name */
                public static final class C89165a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                    /* renamed from: d */
                    public int f14415d;

                    /* renamed from: e */
                    public final /* synthetic */ C2788o2 f14416e;

                    /* renamed from: f */
                    public final /* synthetic */ Ref.BooleanRef f14417f;

                    /* renamed from: g */
                    public final /* synthetic */ InterfaceC0005a f14418g;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C89165a(C2788o2 c2788o2, Ref.BooleanRef booleanRef, InterfaceC0005a interfaceC0005a, Continuation<? super C89165a> continuation) {
                        super(2, continuation);
                        this.f14416e = c2788o2;
                        this.f14417f = booleanRef;
                        this.f14418g = interfaceC0005a;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                        return new C89165a(this.f14416e, this.f14417f, this.f14418g, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(@NotNull Object obj) {
                        Object objM68194g = C23268a.m68194g();
                        int i14 = this.f14415d;
                        if (i14 == 0) {
                            ResultKt.m122984b(obj);
                            InterfaceC0016l interfaceC0016lM11047a = this.f14416e.m11047a(this.f14417f.f160321d);
                            InterfaceC0005a interfaceC0005a = this.f14418g;
                            this.f14415d = 1;
                            if (interfaceC0016lM11047a.mo18b(interfaceC0005a, this) == objM68194g) {
                                return objM68194g;
                            }
                        } else {
                            if (i14 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.m122984b(obj);
                        }
                        return Unit.f159932a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                        return ((C89165a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                    }
                }

                /* compiled from: Slider.kt */
                @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lm1/x;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/x;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
                /* renamed from: androidx.compose.material.c3$n$a$a$b */
                public static final class b extends Lambda implements Function1<PointerInputChange, Unit> {

                    /* renamed from: d */
                    public final /* synthetic */ InterfaceC53426d3<Function2<Boolean, Float, Unit>> f14419d;

                    /* renamed from: e */
                    public final /* synthetic */ Ref.BooleanRef f14420e;

                    /* renamed from: f */
                    public final /* synthetic */ boolean f14421f;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public b(InterfaceC53426d3<? extends Function2<? super Boolean, ? super Float, Unit>> interfaceC53426d3, Ref.BooleanRef booleanRef, boolean z14) {
                        super(1);
                        this.f14419d = interfaceC53426d3;
                        this.f14420e = booleanRef;
                        this.f14421f = z14;
                    }

                    /* renamed from: a */
                    public final void m10737a(@NotNull PointerInputChange pointerInputChange) {
                        float fM61896m = C21061g.m61896m(C45870n.m144493g(pointerInputChange));
                        Function2<Boolean, Float, Unit> value = this.f14419d.getValue();
                        Boolean boolValueOf = Boolean.valueOf(this.f14420e.f160321d);
                        if (this.f14421f) {
                            fM61896m = -fM61896m;
                        }
                        value.invoke(boolValueOf, Float.valueOf(fM61896m));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange) {
                        m10737a(pointerInputChange);
                        return Unit.f159932a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C89164a(boolean z14, float f14, C2788o2 c2788o2, InterfaceC53426d3<Float> interfaceC53426d3, InterfaceC84103o0 interfaceC84103o0, InterfaceC53426d3<? extends Function1<? super Boolean, Unit>> interfaceC53426d32, InterfaceC53426d3<Float> interfaceC53426d33, InterfaceC53426d3<? extends Function2<? super Boolean, ? super Float, Unit>> interfaceC53426d34, Continuation<? super C89164a> continuation) {
                    super(2, continuation);
                    this.f14407j = z14;
                    this.f14408k = f14;
                    this.f14409l = c2788o2;
                    this.f14410m = interfaceC53426d3;
                    this.f14411n = interfaceC84103o0;
                    this.f14412o = interfaceC53426d32;
                    this.f14413p = interfaceC53426d33;
                    this.f14414q = interfaceC53426d34;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    C89164a c89164a = new C89164a(this.f14407j, this.f14408k, this.f14409l, this.f14410m, this.f14411n, this.f14412o, this.f14413p, this.f14414q, continuation);
                    c89164a.f14406i = obj;
                    return c89164a;
                }

                /* JADX WARN: Code restructure failed: missing block: B:52:0x0172, code lost:
                
                    if (r1 != r6) goto L54;
                 */
                /* JADX WARN: Removed duplicated region for block: B:36:0x00df  */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r17) {
                    /*
                        Method dump skipped, instructions count: 437
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2722c3.n.a.C89164a.invokeSuspend(java.lang.Object):java.lang.Object");
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(@NotNull InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
                    return ((C89164a) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC45853e0 interfaceC45853e0, boolean z14, float f14, C2788o2 c2788o2, InterfaceC53426d3<Float> interfaceC53426d3, InterfaceC53426d3<? extends Function1<? super Boolean, Unit>> interfaceC53426d32, InterfaceC53426d3<Float> interfaceC53426d33, InterfaceC53426d3<? extends Function2<? super Boolean, ? super Float, Unit>> interfaceC53426d34, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f14393f = interfaceC45853e0;
                this.f14394g = z14;
                this.f14395h = f14;
                this.f14396i = c2788o2;
                this.f14397j = interfaceC53426d3;
                this.f14398k = interfaceC53426d32;
                this.f14399l = interfaceC53426d33;
                this.f14400m = interfaceC53426d34;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.f14393f, this.f14394g, this.f14395h, this.f14396i, this.f14397j, this.f14398k, this.f14399l, this.f14400m, continuation);
                aVar.f14392e = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f14391d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f14392e;
                    InterfaceC45853e0 interfaceC45853e0 = this.f14393f;
                    C89164a c89164a = new C89164a(this.f14394g, this.f14395h, this.f14396i, this.f14397j, interfaceC84103o0, this.f14398k, this.f14399l, this.f14400m, null);
                    this.f14391d = 1;
                    if (C1900a0.m6816d(interfaceC45853e0, c89164a, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public n(InterfaceC0016l interfaceC0016l, InterfaceC0016l interfaceC0016l2, InterfaceC53426d3<Float> interfaceC53426d3, InterfaceC53426d3<Float> interfaceC53426d32, InterfaceC53426d3<? extends Function2<? super Boolean, ? super Float, Unit>> interfaceC53426d33, boolean z14, float f14, InterfaceC53426d3<? extends Function1<? super Boolean, Unit>> interfaceC53426d34, Continuation<? super n> continuation) {
            super(2, continuation);
            this.f14383f = interfaceC0016l;
            this.f14384g = interfaceC0016l2;
            this.f14385h = interfaceC53426d3;
            this.f14386i = interfaceC53426d32;
            this.f14387j = interfaceC53426d33;
            this.f14388k = z14;
            this.f14389l = f14;
            this.f14390m = interfaceC53426d34;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            n nVar = new n(this.f14383f, this.f14384g, this.f14385h, this.f14386i, this.f14387j, this.f14388k, this.f14389l, this.f14390m, continuation);
            nVar.f14382e = obj;
            return nVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f14381d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                a aVar = new a((InterfaceC45853e0) this.f14382e, this.f14388k, this.f14389l, new C2788o2(this.f14383f, this.f14384g, this.f14385h, this.f14386i, this.f14387j), this.f14385h, this.f14390m, this.f14386i, this.f14387j, null);
                this.f14381d = 1;
                if (C84107p0.m264718e(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((n) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.c3$o */
    public static final class o extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f14422d;

        /* renamed from: e */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f14423e;

        /* renamed from: f */
        public final /* synthetic */ int f14424f;

        /* renamed from: g */
        public final /* synthetic */ float f14425g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Float, Unit> f14426h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f14427i;

        /* compiled from: Slider.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "targetValue", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.c3$o$a */
        public static final class a extends Lambda implements Function1<Float, Boolean> {

            /* renamed from: d */
            public final /* synthetic */ ClosedFloatingPointRange<Float> f14428d;

            /* renamed from: e */
            public final /* synthetic */ int f14429e;

            /* renamed from: f */
            public final /* synthetic */ float f14430f;

            /* renamed from: g */
            public final /* synthetic */ Function1<Float, Unit> f14431g;

            /* renamed from: h */
            public final /* synthetic */ Function0<Unit> f14432h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(ClosedFloatingPointRange<Float> closedFloatingPointRange, int i14, float f14, Function1<? super Float, Unit> function1, Function0<Unit> function0) {
                super(1);
                this.f14428d = closedFloatingPointRange;
                this.f14429e = i14;
                this.f14430f = f14;
                this.f14431g = function1;
                this.f14432h = function0;
            }

            @NotNull
            /* renamed from: a */
            public final Boolean m10738a(float f14) {
                int i14;
                float fM123978p = C41123b.m123978p(f14, this.f14428d.getStart().floatValue(), this.f14428d.mo123923k().floatValue());
                int i15 = this.f14429e;
                boolean z14 = false;
                if (i15 > 0 && (i14 = i15 + 1) >= 0) {
                    float fAbs = fM123978p;
                    float f15 = fAbs;
                    int i16 = 0;
                    while (true) {
                        float fM168073b = C53612b.m168073b(this.f14428d.getStart().floatValue(), this.f14428d.mo123923k().floatValue(), i16 / (this.f14429e + 1));
                        float f16 = fM168073b - fM123978p;
                        if (Math.abs(f16) <= fAbs) {
                            fAbs = Math.abs(f16);
                            f15 = fM168073b;
                        }
                        if (i16 == i14) {
                            break;
                        }
                        i16++;
                    }
                    fM123978p = f15;
                }
                if (fM123978p != this.f14430f) {
                    this.f14431g.invoke(Float.valueOf(fM123978p));
                    Function0<Unit> function0 = this.f14432h;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    z14 = true;
                }
                return Boolean.valueOf(z14);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Float f14) {
                return m10738a(f14.floatValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public o(boolean z14, ClosedFloatingPointRange<Float> closedFloatingPointRange, int i14, float f14, Function1<? super Float, Unit> function1, Function0<Unit> function0) {
            super(1);
            this.f14422d = z14;
            this.f14423e = closedFloatingPointRange;
            this.f14424f = i14;
            this.f14425g = f14;
            this.f14426h = function1;
            this.f14427i = function0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
            if (!this.f14422d) {
                C77035t.m241647l(interfaceC77038w);
            }
            C77035t.m241650m0(interfaceC77038w, null, new a(this.f14423e, this.f14424f, this.f14425g, this.f14426h, this.f14427i), 1, null);
        }
    }

    static {
        float fM134762p = C42759h.m134762p(48);
        f14253f = fM134762p;
        float fM134762p2 = C42759h.m134762p(144);
        f14254g = fM134762p2;
        f14255h = C2043r1.m7576k(C2043r1.m7559C(Modifier.INSTANCE, fM134762p2, 0.0f, 2, null), 0.0f, fM134762p, 1, null);
        f14256i = new C76969y1<>(100, 0, null, 6, null);
    }

    /* renamed from: a */
    public static final void m10697a(Function1<? super Float, Float> function1, ClosedFloatingPointRange<Float> closedFloatingPointRange, ClosedFloatingPointRange<Float> closedFloatingPointRange2, InterfaceC53449i1<Float> interfaceC53449i1, float f14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        float f15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-743965752);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(closedFloatingPointRange) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(closedFloatingPointRange2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            f15 = f14;
            i15 |= interfaceC3048aMo12172C.mo12277w(f15) ? 16384 : Segment.SIZE;
        } else {
            f15 = f14;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-743965752, i15, -1, "androidx.compose.material.CorrectValueSideEffect (Slider.kt:847)");
            }
            boolean z14 = ((i15 & 112) == 32) | ((i15 & 14) == 4) | ((57344 & i15) == 16384) | ((i15 & 7168) == 2048) | ((i15 & 896) == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                a aVar = new a(closedFloatingPointRange, function1, f15, interfaceC53449i1, closedFloatingPointRange2);
                interfaceC3048aMo12172C.mo12187I(aVar);
                objMo12199O = aVar;
            }
            C90423g0.m167429i((Function0) objMo12199O, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(function1, closedFloatingPointRange, closedFloatingPointRange2, interfaceC53449i1, f14, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010d  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m10698b(@org.jetbrains.annotations.NotNull kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r39, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super kotlin.ranges.ClosedFloatingPointRange<java.lang.Float>, kotlin.Unit> r40, androidx.compose.p019ui.Modifier r41, boolean r42, kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r43, int r44, kotlin.jvm.functions.Function0<kotlin.Unit> r45, androidx.compose.material.InterfaceC2710a3 r46, androidx.compose.runtime.InterfaceC3048a r47, int r48, int r49) {
        /*
            Method dump skipped, instructions count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2722c3.m10698b(kotlin.ranges.ClosedFloatingPointRange, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, kotlin.ranges.ClosedFloatingPointRange, int, kotlin.jvm.functions.Function0, androidx.compose.material.a3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final void m10699c(boolean z14, float f14, float f15, List<Float> list, InterfaceC2710a3 interfaceC2710a3, float f16, InterfaceC0016l interfaceC0016l, InterfaceC0016l interfaceC0016l2, Modifier modifier, Modifier modifier2, Modifier modifier3, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        boolean z15;
        int i16;
        List<Float> list2;
        InterfaceC2710a3 interfaceC2710a32;
        int i17;
        Modifier modifier4;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-278895713);
        if ((i14 & 6) == 0) {
            z15 = z14;
            i16 = (interfaceC3048aMo12172C.mo12274v(z15) ? 4 : 2) | i14;
        } else {
            z15 = z14;
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12277w(f14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12277w(f15) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            list2 = list;
            i16 |= interfaceC3048aMo12172C.mo12203Q(list2) ? 2048 : 1024;
        } else {
            list2 = list;
        }
        if ((i14 & 24576) == 0) {
            interfaceC2710a32 = interfaceC2710a3;
            i16 |= interfaceC3048aMo12172C.mo12268t(interfaceC2710a32) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            interfaceC2710a32 = interfaceC2710a3;
        }
        if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12277w(f16) ? 131072 : 65536;
        }
        if ((i14 & 1572864) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(interfaceC0016l) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i14 & 12582912) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(interfaceC0016l2) ? 8388608 : 4194304;
        }
        if ((i14 & 100663296) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 67108864 : 33554432;
        }
        if ((i14 & 805306368) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier2) ? 536870912 : 268435456;
        }
        if ((i15 & 6) == 0) {
            i17 = i15 | (interfaceC3048aMo12172C.mo12268t(modifier3) ? 4 : 2);
        } else {
            i17 = i15;
        }
        if ((i16 & 306783379) == 306783378 && (i17 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier4 = modifier3;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-278895713, i16, i17, "androidx.compose.material.RangeSliderImpl (Slider.kt:633)");
            }
            C2764j3.Companion companion = C2764j3.INSTANCE;
            String strM10950a = C2769k3.m10950a(companion.m10924g(), interfaceC3048aMo12172C, 6);
            String strM10950a2 = C2769k3.m10950a(companion.m10923f(), interfaceC3048aMo12172C, 6);
            Modifier modifierThen = modifier.then(f14255h);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierThen);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            float fMo6765w1 = interfaceC42755d.mo6765w1(f14252e);
            float f17 = f14248a;
            float fMo6765w12 = interfaceC42755d.mo6765w1(f17);
            float fMo6766x = interfaceC42755d.mo6766x(f16);
            float fM134762p = C42759h.m134762p(f17 * 2);
            float fM134762p2 = C42759h.m134762p(fMo6766x * f14);
            float fM134762p3 = C42759h.m134762p(fMo6766x * f15);
            Modifier.Companion companion4 = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(c2024l.mo7508d(companion4, companion2.m12805h()), 0.0f, 1, null);
            int i18 = i16 >> 9;
            int i19 = i16 << 6;
            int i24 = i16;
            m10701e(modifierM7571f, interfaceC2710a32, z15, f14, f15, list2, fMo6765w12, fMo6765w1, interfaceC3048aMo12172C, (i19 & 896) | (i18 & 112) | (i19 & 7168) | (i19 & 57344) | (i19 & 458752));
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(strM10950a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new e(strM10950a);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            int i25 = i24 & 57344;
            int i26 = (i24 << 15) & 458752;
            m10700d(c2024l, FocusableKt.m6656b(C77028m.m241497e(companion4, true, (Function1) objMo12199O), true, interfaceC0016l).then(modifier2), fM134762p2, interfaceC0016l, interfaceC2710a3, z14, fM134762p, interfaceC3048aMo12172C, (i18 & 7168) | 1572870 | i25 | i26);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(strM10950a2);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new f(strM10950a2);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            modifier4 = modifier3;
            m10700d(c2024l, FocusableKt.m6656b(C77028m.m241497e(companion4, true, (Function1) objMo12199O2), true, interfaceC0016l2).then(modifier4), fM134762p3, interfaceC0016l2, interfaceC2710a3, z14, fM134762p, interfaceC3048aMo12172C, ((i24 >> 12) & 7168) | 1572870 | i25 | i26);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new g(z14, f14, f15, list, interfaceC2710a3, f16, interfaceC0016l, interfaceC0016l2, modifier, modifier2, modifier4, i14, i15));
        }
    }

    /* renamed from: d */
    public static final void m10700d(InterfaceC2021k interfaceC2021k, Modifier modifier, float f14, InterfaceC0016l interfaceC0016l, InterfaceC2710a3 interfaceC2710a3, boolean z14, float f15, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(428907178);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2021k) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC0016l) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC2710a3) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f15) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(428907178, i15, -1, "androidx.compose.material.SliderThumb (Slider.kt:696)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, f14, 0.0f, 0.0f, 0.0f, 14, null);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            Modifier modifierMo7508d = interfaceC2021k.mo7508d(modifierM7352o, companion.m12805h());
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7508d);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion3.m12453a()) {
                objMo12199O = C53493s2.m167619f();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            SnapshotStateList snapshotStateList = (SnapshotStateList) objMo12199O;
            boolean z15 = (i15 & 7168) == 2048;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = new h(interfaceC0016l, snapshotStateList, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            int i16 = i15 >> 9;
            C90423g0.m167427g(interfaceC0016l, (Function2) objMo12199O2, interfaceC3048aMo12172C, i16 & 14);
            C2049t1.m7612a(C1882e.m6777c(C3091s.m12877b(C1960j0.m7180b(C2259n0.m8483b(C2043r1.m7589x(modifier, f15, f15), interfaceC0016l, C2811s2.m11180g(false, f14249b, 0L, interfaceC3048aMo12172C, 54, 4)), interfaceC0016l, false, 2, null), z14 ? !snapshotStateList.isEmpty() ? f14251d : f14250c : C42759h.m134762p(0), C2329e.m8723g(), false, 0L, 0L, 24, null), interfaceC2710a3.mo10601c(z14, interfaceC3048aMo12172C, ((i15 >> 15) & 14) | (i16 & 112)).getValue().getValue(), C2329e.m8723g()), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new i(interfaceC2021k, modifier, f14, interfaceC0016l, interfaceC2710a3, z14, f15, i14));
        }
    }

    /* renamed from: e */
    public static final void m10701e(Modifier modifier, InterfaceC2710a3 interfaceC2710a3, boolean z14, float f14, float f15, List<Float> list, float f16, float f17, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        float f18;
        float f19;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1833126050);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC2710a3) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            f18 = f15;
            i15 |= interfaceC3048aMo12172C.mo12277w(f18) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            f18 = f15;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            f19 = f16;
            i15 |= interfaceC3048aMo12172C.mo12277w(f19) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        } else {
            f19 = f16;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f17) ? 8388608 : 4194304;
        }
        if ((i15 & 4793491) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1833126050, i15, -1, "androidx.compose.material.Track (Slider.kt:747)");
            }
            int i17 = ((i15 >> 6) & 14) | 48 | ((i15 << 3) & 896);
            InterfaceC53426d3<Color> interfaceC53426d3Mo10599a = interfaceC2710a3.mo10599a(z14, false, interfaceC3048aMo12172C, i17);
            InterfaceC53426d3<Color> interfaceC53426d3Mo10599a2 = interfaceC2710a3.mo10599a(z14, true, interfaceC3048aMo12172C, i17);
            InterfaceC53426d3<Color> interfaceC53426d3Mo10600b = interfaceC2710a3.mo10600b(z14, false, interfaceC3048aMo12172C, i17);
            InterfaceC53426d3<Color> interfaceC53426d3Mo10600b2 = interfaceC2710a3.mo10600b(z14, true, interfaceC3048aMo12172C, i17);
            boolean zMo12268t = ((29360128 & i15) == 8388608) | ((i15 & 3670016) == 1048576) | interfaceC3048aMo12172C.mo12268t(interfaceC53426d3Mo10599a) | ((57344 & i15) == 16384) | ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12268t(interfaceC53426d3Mo10599a2) | interfaceC3048aMo12172C.mo12203Q(list) | interfaceC3048aMo12172C.mo12268t(interfaceC53426d3Mo10600b) | interfaceC3048aMo12172C.mo12268t(interfaceC53426d3Mo10600b2);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                i16 = i15;
                Object jVar = new j(f19, interfaceC53426d3Mo10599a, f17, f18, f14, interfaceC53426d3Mo10599a2, list, interfaceC53426d3Mo10600b, interfaceC53426d3Mo10600b2);
                interfaceC3048aMo12172C.mo12187I(jVar);
                objMo12199O = jVar;
            } else {
                i16 = i15;
            }
            C1965l.m7193a(modifier, (Function1) objMo12199O, interfaceC3048aMo12172C, i16 & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new k(modifier, interfaceC2710a3, z14, f14, f15, list, f16, f17, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m10714r(p421m1.InterfaceC45848c r8, long r9, int r11, kotlin.coroutines.Continuation<? super kotlin.Pair<p421m1.PointerInputChange, java.lang.Float>> r12) {
        /*
            boolean r0 = r12 instanceof androidx.compose.material.C2722c3.l
            if (r0 == 0) goto L14
            r0 = r12
            androidx.compose.material.c3$l r0 = (androidx.compose.material.C2722c3.l) r0
            int r1 = r0.f14379f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f14379f = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            androidx.compose.material.c3$l r0 = new androidx.compose.material.c3$l
            r0.<init>(r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.f14378e
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r6.f14379f
            r2 = 1
            if (r1 == 0) goto L37
            if (r1 != r2) goto L2f
            java.lang.Object r8 = r6.f14377d
            kotlin.jvm.internal.Ref$FloatRef r8 = (kotlin.jvm.internal.Ref.FloatRef) r8
            kotlin.ResultKt.m122984b(r12)
            goto L55
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            kotlin.ResultKt.m122984b(r12)
            kotlin.jvm.internal.Ref$FloatRef r12 = new kotlin.jvm.internal.Ref$FloatRef
            r12.<init>()
            androidx.compose.material.c3$m r5 = new androidx.compose.material.c3$m
            r5.<init>(r12)
            r6.f14377d = r12
            r6.f14379f = r2
            r1 = r8
            r2 = r9
            r4 = r11
            java.lang.Object r8 = androidx.compose.material.C2814t0.m11185a(r1, r2, r4, r5, r6)
            if (r8 != r0) goto L52
            return r0
        L52:
            r7 = r12
            r12 = r8
            r8 = r7
        L55:
            m1.x r12 = (p421m1.PointerInputChange) r12
            if (r12 == 0) goto L64
            float r8 = r8.f160325d
            java.lang.Float r8 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r8)
            kotlin.Pair r8 = kotlin.TuplesKt.m122991a(r12, r8)
            return r8
        L64:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2722c3.m10714r(m1.c, long, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: s */
    public static final float m10715s(float f14, float f15, float f16) {
        float f17 = f15 - f14;
        float f18 = f17 == 0.0f ? 0.0f : (f16 - f14) / f17;
        float f19 = f18 >= 0.0f ? f18 : 0.0f;
        if (f19 > 1.0f) {
            return 1.0f;
        }
        return f19;
    }

    /* renamed from: t */
    public static final float m10716t() {
        return f14248a;
    }

    /* renamed from: u */
    public static final Modifier m10717u(Modifier modifier, InterfaceC0016l interfaceC0016l, InterfaceC0016l interfaceC0016l2, InterfaceC53426d3<Float> interfaceC53426d3, InterfaceC53426d3<Float> interfaceC53426d32, boolean z14, boolean z15, float f14, ClosedFloatingPointRange<Float> closedFloatingPointRange, InterfaceC53426d3<? extends Function1<? super Boolean, Unit>> interfaceC53426d33, InterfaceC53426d3<? extends Function2<? super Boolean, ? super Float, Unit>> interfaceC53426d34) {
        return z14 ? C45869m0.m144486e(modifier, new Object[]{interfaceC0016l, interfaceC0016l2, Float.valueOf(f14), Boolean.valueOf(z15), closedFloatingPointRange}, new n(interfaceC0016l, interfaceC0016l2, interfaceC53426d3, interfaceC53426d32, interfaceC53426d34, z15, f14, interfaceC53426d33, null)) : modifier;
    }

    /* renamed from: v */
    public static final float m10718v(float f14, float f15, float f16, float f17, float f18) {
        return C53612b.m168073b(f17, f18, m10715s(f14, f15, f16));
    }

    /* renamed from: w */
    public static final ClosedFloatingPointRange<Float> m10719w(float f14, float f15, ClosedFloatingPointRange<Float> closedFloatingPointRange, float f16, float f17) {
        return C45420c.m143229b(m10718v(f14, f15, closedFloatingPointRange.getStart().floatValue(), f16, f17), m10718v(f14, f15, closedFloatingPointRange.mo123923k().floatValue(), f16, f17));
    }

    /* renamed from: x */
    public static final Modifier m10720x(Modifier modifier, float f14, boolean z14, Function1<? super Float, Unit> function1, Function0<Unit> function0, ClosedFloatingPointRange<Float> closedFloatingPointRange, int i14) {
        return C1964k1.m7191b(C77028m.m241498f(modifier, false, new o(z14, closedFloatingPointRange, i14, C41123b.m123978p(f14, closedFloatingPointRange.getStart().floatValue(), closedFloatingPointRange.mo123923k().floatValue()), function1, function0), 1, null), f14, closedFloatingPointRange, i14);
    }

    /* renamed from: y */
    public static final float m10721y(float f14, List<Float> list, float f15, float f16) {
        Float f17;
        if (list.isEmpty()) {
            f17 = null;
        } else {
            Float f18 = list.get(0);
            float fAbs = Math.abs(C53612b.m168073b(f15, f16, f18.floatValue()) - f14);
            int iM123529p = C41063f.m123529p(list);
            int i14 = 1;
            if (1 <= iM123529p) {
                while (true) {
                    Float f19 = list.get(i14);
                    float fAbs2 = Math.abs(C53612b.m168073b(f15, f16, f19.floatValue()) - f14);
                    if (Float.compare(fAbs, fAbs2) > 0) {
                        f18 = f19;
                        fAbs = fAbs2;
                    }
                    if (i14 == iM123529p) {
                        break;
                    }
                    i14++;
                }
            }
            f17 = f18;
        }
        Float f24 = f17;
        return f24 != null ? C53612b.m168073b(f15, f16, f24.floatValue()) : f14;
    }

    /* renamed from: z */
    public static final List<Float> m10722z(int i14) {
        if (i14 == 0) {
            return C41063f.m123527n();
        }
        int i15 = i14 + 2;
        ArrayList arrayList = new ArrayList(i15);
        for (int i16 = 0; i16 < i15; i16++) {
            arrayList.add(Float.valueOf(i16 / (i14 + 1)));
        }
        return arrayList;
    }
}
