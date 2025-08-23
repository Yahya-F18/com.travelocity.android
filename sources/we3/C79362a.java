package we3;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3082j;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.C3177h;
import androidx.compose.p019ui.graphics.C3180h2;
import androidx.compose.p019ui.graphics.C3213q;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import androidx.compose.p019ui.graphics.InterfaceC3199m1;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3691y;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18519d;
import cu3.C20691b;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p165d1.C21062h;
import p165d1.C21067m;
import p165d1.C21068n;
import p226f1.InterfaceC26244f;
import p226f1.Stroke;
import p307i2.C33529t;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.C42773v;
import p396l2.InterfaceC42755d;
import p607t1.C71323b;
import p607t1.C71327f;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import p724x1.TextLayoutResult;
import xe3.C82652k;
import xe3.ChartLineData;
import xe3.EnumC82649h;
import xe3.GraphParameters;
import xe3.IconTextMessage;
import xe3.Legend;
import xe3.LegendLabel;
import xe3.TimeSeriesGraphArea;
import xe3.TimeSeriesGraphBubble;
import xe3.TimeSeriesGraphMarker;
import xe3.TimeSeriesGraphPoint;

/* compiled from: EGDSTeamChartLine.kt */
@Metadata(m122959d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\f\u001a\u00020\u0006*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\nH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a/\u0010\u0019\u001a\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u000e\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001d\u0010\u001c\u001a\u00020\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a)\u0010\u001f\u001a\u00020\u0006*\u00020\u001e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a#\u0010!\u001a\u00020\u0006*\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\"\u001a#\u0010%\u001a\u00020\u0006*\u00020\u001e2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b%\u0010&\u001a#\u0010'\u001a\u00020\u0006*\u00020\u001e2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b'\u0010&\u001a7\u0010,\u001a\u00020\u0006*\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\n2\u0012\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00150\u00152\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-\u001aM\u00106\u001a\u00020\u0006*\u00020\u001e2\u0006\u0010/\u001a\u00020.2\u0006\u0010+\u001a\u00020*2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u0002022\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020204H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b6\u00107\u001a5\u0010=\u001a\u00020\u0006*\u00020\u001e2\u0006\u00108\u001a\u00020(2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010:\u001a\u0002092\b\u0010<\u001a\u0004\u0018\u00010;H\u0002¢\u0006\u0004\b=\u0010>\u001aA\u0010C\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u000202040\u00152\u0006\u0010?\u001a\u0002022\u0006\u0010@\u001a\u0002022\u0006\u0010A\u001a\u0002022\u0006\u0010B\u001a\u000202H\u0002¢\u0006\u0004\bC\u0010D\u001a\u000f\u0010E\u001a\u00020\nH\u0003¢\u0006\u0004\bE\u0010F\u001a\u001f\u0010I\u001a\u00020H2\u0006\u0010G\u001a\u00020;2\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\bI\u0010J\u001a\u001f\u0010O\u001a\u00020H2\u0006\u0010L\u001a\u00020K2\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bO\u0010P\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006Q"}, m122960d2 = {"Lxe3/a;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "", "accessibilityContent", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lxe3/a;Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Landroidx/constraintlayout/compose/ConstraintLayoutScope;", "Lxe3/b;", "graphParams", PhoneLaunchActivity.TAG, "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Lxe3/b;Lxe3/a;Landroidx/compose/runtime/a;I)V", "graphParameters", "d", "(Lxe3/a;Lxe3/b;Landroidx/compose/runtime/a;I)V", "Lxe3/c;", "iconTextMessage", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lxe3/c;Landroidx/compose/runtime/a;I)V", "", "Lxe3/d;", "verticalLabels", "averagePriceLabel", "e", "(Ljava/util/List;Lxe3/d;Lxe3/b;Landroidx/compose/runtime/a;I)V", "unorderedHorizontalLabels", "b", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lf1/f;", "x", "(Lf1/f;Ljava/util/List;Lxe3/b;)V", "r", "(Lf1/f;Lxe3/d;Lxe3/b;)V", "Lxe3/f;", "range", "s", "(Lf1/f;Lxe3/f;Lxe3/b;)V", "w", "Lxe3/j;", "lines", "Lxe3/h;", "timeSeriesGraphLineType", "t", "(Lf1/f;Lxe3/b;Ljava/util/List;Lxe3/h;)V", "Landroidx/compose/ui/graphics/l1;", "path", "Landroidx/compose/ui/graphics/Color;", "graphLineColor", "", "graphLineWidth", "Lkotlin/Pair;", "predictionInterval", "u", "(Lf1/f;Landroidx/compose/ui/graphics/l1;Lxe3/h;JFLkotlin/Pair;)V", "marker", "Landroid/content/Context;", "context", "Lxe3/g;", "avgLabel", Defaults.ABLY_VERSION_PARAM, "(Lf1/f;Lxe3/j;Lxe3/b;Landroid/content/Context;Lxe3/g;)V", "x1", "y1", "x2", "y2", "A", "(FFFF)Ljava/util/List;", "q", "(Landroidx/compose/runtime/a;I)Lxe3/b;", "bubble", "Landroid/graphics/Bitmap;", "z", "(Lxe3/g;Landroid/content/Context;)Landroid/graphics/Bitmap;", "Landroid/view/ViewGroup;", "containerLayout", "Landroid/view/View;", "targetDrawLayout", "y", "(Landroid/view/ViewGroup;Landroid/view/View;)Landroid/graphics/Bitmap;", "price-tracking-and-predictions_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: we3.a */
/* loaded from: classes9.dex */
public final class C79362a {

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: we3.a$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f327174d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3673l0 c3673l0) {
            super(1);
            this.f327174d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f327174d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: we3.a$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f327175d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f327176e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f327177f;

        /* renamed from: g */
        public final /* synthetic */ GraphParameters f327178g;

        /* renamed from: h */
        public final /* synthetic */ ChartLineData f327179h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, GraphParameters graphParameters, ChartLineData chartLineData) {
            super(2);
            this.f327176e = constraintLayoutScope;
            this.f327177f = function0;
            this.f327178g = graphParameters;
            this.f327179h = chartLineData;
            this.f327175d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f327176e.getHelpersHashCode();
            this.f327176e.mo15579m();
            C79362a.m250133f(this.f327176e, this.f327178g, this.f327179h, interfaceC3048a, ConstraintLayoutScope.f20191i | 584);
            IconTextMessage textMessage = this.f327179h.getTextMessage();
            interfaceC3048a.mo12197N(1403944526);
            if (textMessage != null) {
                C79362a.m250130c(this.f327179h.getTextMessage(), interfaceC3048a, AbstractC52073a.f208120e);
            }
            interfaceC3048a.mo12221Z();
            if (this.f327176e.getHelpersHashCode() != helpersHashCode) {
                this.f327177f.invoke();
            }
        }
    }

    /* compiled from: EGDSTeamChartLine.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: we3.a$c */
    public static final class c extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f327180d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(1);
            this.f327180d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            String str = this.f327180d;
            if (str != null) {
                C77035t.m241632d0(clearAndSetSemantics, str);
            }
        }
    }

    /* compiled from: EGDSTeamChartLine.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: we3.a$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ChartLineData f327181d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f327182e;

        /* renamed from: f */
        public final /* synthetic */ String f327183f;

        /* renamed from: g */
        public final /* synthetic */ int f327184g;

        /* renamed from: h */
        public final /* synthetic */ int f327185h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ChartLineData chartLineData, Modifier modifier, String str, int i14, int i15) {
            super(2);
            this.f327181d = chartLineData;
            this.f327182e = modifier;
            this.f327183f = str;
            this.f327184g = i14;
            this.f327185h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C79362a.m250128a(this.f327181d, this.f327182e, this.f327183f, interfaceC3048a, C53512x1.m167679a(this.f327184g | 1), this.f327185h);
        }
    }

    /* compiled from: EGDSTeamChartLine.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: we3.a$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<Legend> f327186d;

        /* renamed from: e */
        public final /* synthetic */ int f327187e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(List<Legend> list, int i14) {
            super(2);
            this.f327186d = list;
            this.f327187e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C79362a.m250129b(this.f327186d, interfaceC3048a, C53512x1.m167679a(this.f327187e | 1));
        }
    }

    /* compiled from: Comparisons.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"<anonymous>", "", "T", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: we3.a$f */
    public static final class f<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t14, T t15) {
            return C20691b.m60631d(Float.valueOf(((Legend) t14).getNormalizedValue()), Float.valueOf(((Legend) t15).getNormalizedValue()));
        }
    }

    /* compiled from: EGDSTeamChartLine.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: we3.a$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IconTextMessage f327188d;

        /* renamed from: e */
        public final /* synthetic */ int f327189e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(IconTextMessage iconTextMessage, int i14) {
            super(2);
            this.f327188d = iconTextMessage;
            this.f327189e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C79362a.m250130c(this.f327188d, interfaceC3048a, C53512x1.m167679a(this.f327189e | 1));
        }
    }

    /* compiled from: EGDSTeamChartLine.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: we3.a$h */
    public static final class h extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Pair<TimeSeriesGraphArea, TimeSeriesGraphArea> f327190d;

        /* renamed from: e */
        public final /* synthetic */ Pair<List<List<TimeSeriesGraphPoint>>, List<List<TimeSeriesGraphPoint>>> f327191e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(Pair<TimeSeriesGraphArea, TimeSeriesGraphArea> pair, Pair<? extends List<? extends List<TimeSeriesGraphPoint>>, ? extends List<? extends List<TimeSeriesGraphPoint>>> pair2) {
            super(1);
            this.f327190d = pair;
            this.f327191e = pair2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C82652k c82652k = C82652k.f341259a;
            c82652k.m261113b(semantics, this.f327190d);
            c82652k.m261112a(semantics, this.f327191e);
        }
    }

    /* compiled from: EGDSTeamChartLine.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: we3.a$i */
    public static final class i extends Lambda implements Function1<InterfaceC26244f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ GraphParameters f327192d;

        /* renamed from: e */
        public final /* synthetic */ ChartLineData f327193e;

        /* renamed from: f */
        public final /* synthetic */ List<Legend> f327194f;

        /* renamed from: g */
        public final /* synthetic */ Legend f327195g;

        /* renamed from: h */
        public final /* synthetic */ Pair<TimeSeriesGraphArea, TimeSeriesGraphArea> f327196h;

        /* renamed from: i */
        public final /* synthetic */ Pair<List<List<TimeSeriesGraphPoint>>, List<List<TimeSeriesGraphPoint>>> f327197i;

        /* renamed from: j */
        public final /* synthetic */ Context f327198j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(GraphParameters graphParameters, ChartLineData chartLineData, List<Legend> list, Legend legend, Pair<TimeSeriesGraphArea, TimeSeriesGraphArea> pair, Pair<? extends List<? extends List<TimeSeriesGraphPoint>>, ? extends List<? extends List<TimeSeriesGraphPoint>>> pair2, Context context) {
            super(1);
            this.f327192d = graphParameters;
            this.f327193e = chartLineData;
            this.f327194f = list;
            this.f327195g = legend;
            this.f327196h = pair;
            this.f327197i = pair2;
            this.f327198j = context;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f drawBehind) {
            Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
            float fM61968i = C21067m.m61968i(drawBehind.mo77893d());
            this.f327192d.m261092u(fM61968i);
            this.f327192d.m261093v(this.f327193e.getTotalHorizontalPoints() > 0 ? fM61968i / (this.f327193e.getTotalHorizontalPoints() - 1) : 0.0f);
            C79362a.m250151x(drawBehind, this.f327194f, this.f327192d);
            Legend legend = this.f327195g;
            if (legend != null) {
                C79362a.m250145r(drawBehind, legend, this.f327192d);
            }
            Pair<TimeSeriesGraphArea, TimeSeriesGraphArea> pair = this.f327196h;
            TimeSeriesGraphArea timeSeriesGraphAreaM122967a = pair.m122967a();
            TimeSeriesGraphArea timeSeriesGraphAreaM122968b = pair.m122968b();
            if (timeSeriesGraphAreaM122967a != null) {
                C79362a.m250146s(drawBehind, timeSeriesGraphAreaM122967a, this.f327192d);
            }
            if (timeSeriesGraphAreaM122968b != null) {
                C79362a.m250150w(drawBehind, timeSeriesGraphAreaM122968b, this.f327192d);
            }
            Pair<List<List<TimeSeriesGraphPoint>>, List<List<TimeSeriesGraphPoint>>> pair2 = this.f327197i;
            List<List<TimeSeriesGraphPoint>> listM122967a = pair2.m122967a();
            List<List<TimeSeriesGraphPoint>> listM122968b = pair2.m122968b();
            if (listM122967a != null) {
                C79362a.m250147t(drawBehind, this.f327192d, listM122967a, EnumC82649h.f341251d);
            }
            if (listM122968b != null) {
                C79362a.m250147t(drawBehind, this.f327192d, listM122968b, EnumC82649h.f341252e);
            }
            TimeSeriesGraphPoint markerPoint = this.f327193e.getMarkerPoint();
            if (markerPoint != null) {
                C79362a.m250149v(drawBehind, markerPoint, this.f327192d, this.f327198j, this.f327193e.getAvgPriceLabel());
            }
        }
    }

    /* compiled from: EGDSTeamChartLine.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: we3.a$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ChartLineData f327199d;

        /* renamed from: e */
        public final /* synthetic */ GraphParameters f327200e;

        /* renamed from: f */
        public final /* synthetic */ int f327201f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(ChartLineData chartLineData, GraphParameters graphParameters, int i14) {
            super(2);
            this.f327199d = chartLineData;
            this.f327200e = graphParameters;
            this.f327201f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C79362a.m250131d(this.f327199d, this.f327200e, interfaceC3048a, C53512x1.m167679a(this.f327201f | 1));
        }
    }

    /* compiled from: EGDSTeamChartLine.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lx1/o0;", "layoutResult", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: we3.a$k */
    public static final class k extends Lambda implements Function1<TextLayoutResult, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Integer> f327202d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(InterfaceC53449i1<Integer> interfaceC53449i1) {
            super(1);
            this.f327202d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m250154a(@NotNull TextLayoutResult layoutResult) {
            Intrinsics.checkNotNullParameter(layoutResult, "layoutResult");
            this.f327202d.setValue(Integer.valueOf(C42769r.m134845f(layoutResult.getSize())));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
            m250154a(textLayoutResult);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamChartLine.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lx1/o0;", "layoutResult", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: we3.a$l */
    public static final class l extends Lambda implements Function1<TextLayoutResult, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Integer> f327203d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(InterfaceC53449i1<Integer> interfaceC53449i1) {
            super(1);
            this.f327203d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m250155a(@NotNull TextLayoutResult layoutResult) {
            Intrinsics.checkNotNullParameter(layoutResult, "layoutResult");
            this.f327203d.setValue(Integer.valueOf(C42769r.m134845f(layoutResult.getSize())));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
            m250155a(textLayoutResult);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamChartLine.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: we3.a$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<Legend> f327204d;

        /* renamed from: e */
        public final /* synthetic */ Legend f327205e;

        /* renamed from: f */
        public final /* synthetic */ GraphParameters f327206f;

        /* renamed from: g */
        public final /* synthetic */ int f327207g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(List<Legend> list, Legend legend, GraphParameters graphParameters, int i14) {
            super(2);
            this.f327204d = list;
            this.f327205e = legend;
            this.f327206f = graphParameters;
            this.f327207g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C79362a.m250132e(this.f327204d, this.f327205e, this.f327206f, interfaceC3048a, C53512x1.m167679a(this.f327207g | 1));
        }
    }

    /* compiled from: EGDSTeamChartLine.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: we3.a$n */
    public static final class n extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f327208d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(C3662g c3662g) {
            super(1);
            this.f327208d = c3662g;
        }

        /* renamed from: a */
        public final void m250156a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            C3660f.m15637p(constrainAs, constrainAs.getParent().getStart(), this.f327208d.getStart(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 124, null);
            constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m250156a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamChartLine.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: we3.a$o */
    public static final class o extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f327209d;

        /* renamed from: e */
        public final /* synthetic */ C3662g f327210e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(C3662g c3662g, C3662g c3662g2) {
            super(1);
            this.f327209d = c3662g;
            this.f327210e = c3662g2;
        }

        /* renamed from: a */
        public final void m250157a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            C3660f.m15637p(constrainAs, this.f327209d.getEnd(), this.f327210e.getStart(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 124, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m250157a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamChartLine.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/f;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: we3.a$p */
    public static final class p extends Lambda implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f327211d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(C3662g c3662g) {
            super(1);
            this.f327211d = c3662g;
        }

        /* renamed from: a */
        public final void m250158a(@NotNull C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            C3660f.m15637p(constrainAs, this.f327211d.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 124, null);
            constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15787c());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m250158a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamChartLine.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: we3.a$q */
    public static final class q extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ConstraintLayoutScope f327212d;

        /* renamed from: e */
        public final /* synthetic */ GraphParameters f327213e;

        /* renamed from: f */
        public final /* synthetic */ ChartLineData f327214f;

        /* renamed from: g */
        public final /* synthetic */ int f327215g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(ConstraintLayoutScope constraintLayoutScope, GraphParameters graphParameters, ChartLineData chartLineData, int i14) {
            super(2);
            this.f327212d = constraintLayoutScope;
            this.f327213e = graphParameters;
            this.f327214f = chartLineData;
            this.f327215g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C79362a.m250133f(this.f327212d, this.f327213e, this.f327214f, interfaceC3048a, C53512x1.m167679a(this.f327215g | 1));
        }
    }

    /* renamed from: A */
    public static final List<Pair<Float, Float>> m250127A(float f14, float f15, float f16, float f17) {
        ArrayList arrayList = new ArrayList();
        if (f17 > f15) {
            float f18 = (f16 - f14) / 1.5f;
            arrayList.add(new Pair(Float.valueOf(f14 + f18), Float.valueOf(f15)));
            arrayList.add(new Pair(Float.valueOf(f16 - f18), Float.valueOf(f17)));
            return arrayList;
        }
        if (f17 >= f15) {
            arrayList.add(new Pair(Float.valueOf(f14), Float.valueOf(f15)));
            arrayList.add(new Pair(Float.valueOf(f16), Float.valueOf(f17)));
            return arrayList;
        }
        float f19 = (f16 - f14) / 1.5f;
        arrayList.add(new Pair(Float.valueOf(f14 + f19), Float.valueOf(f15)));
        arrayList.add(new Pair(Float.valueOf(f16 - f19), Float.valueOf(f17)));
        return arrayList;
    }

    /* renamed from: a */
    public static final void m250128a(@NotNull ChartLineData data, Modifier modifier, String str, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2006901473);
        Modifier modifier2 = (i15 & 2) != 0 ? Modifier.INSTANCE : modifier;
        String str2 = (i15 & 4) != 0 ? null : str;
        if (C3049b.m12463J()) {
            i16 = i14;
            C3049b.m12472S(2006901473, i16, -1, "com.expediagroup.egds.components.price_tracking_and_predictions.composables.EGDSTeamChartLine (EGDSTeamChartLine.kt:79)");
        } else {
            i16 = i14;
        }
        GraphParameters graphParametersM250144q = m250144q(interfaceC3048aMo12172C, 0);
        Modifier modifier3 = modifier2;
        Modifier modifierM6657c = FocusableKt.m6657c(C2043r1.m7574i(C2043r1.m7573h(C1882e.m6778d(modifier3, C18516a.f60310a.m46865F0(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), 0.0f, 1, null), graphParametersM250144q.getGraphBoxHeightDp()), false, null, 3, null);
        interfaceC3048aMo12172C.mo12197N(1157296644);
        boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(str2);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new c(str2);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12221Z();
        Modifier modifierM241495c = C77028m.m241495c(modifierM6657c, (Function1) objMo12199O);
        interfaceC3048aMo12172C.mo12197N(-270267587);
        interfaceC3048aMo12172C.mo12197N(-3687241);
        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new C3673l0();
            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
        }
        interfaceC3048aMo12172C.mo12221Z();
        C3673l0 c3673l0 = (C3673l0) objMo12199O2;
        interfaceC3048aMo12172C.mo12197N(-3687241);
        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O3 == companion.m12453a()) {
            objMo12199O3 = new ConstraintLayoutScope();
            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
        }
        interfaceC3048aMo12172C.mo12221Z();
        ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O3;
        interfaceC3048aMo12172C.mo12197N(-3687241);
        Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O4 == companion.m12453a()) {
            objMo12199O4 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O4);
        }
        interfaceC3048aMo12172C.mo12221Z();
        Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O4, c3673l0, interfaceC3048aMo12172C, 4544);
        C3297c0.m13978a(C77028m.m241498f(modifierM241495c, false, new a(c3673l0), 1, null), C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new b(constraintLayoutScope, 0, pairM15574j.m122968b(), graphParametersM250144q, data)), pairM15574j.m122967a(), interfaceC3048aMo12172C, 48, 0);
        interfaceC3048aMo12172C.mo12221Z();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new d(data, modifier3, str2, i16, i15));
    }

    /* renamed from: b */
    public static final void m250129b(@NotNull List<Legend> unorderedHorizontalLabels, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(unorderedHorizontalLabels, "unorderedHorizontalLabels");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-841877986);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-841877986, i14, -1, "com.expediagroup.egds.components.price_tracking_and_predictions.composables.HorizontalLegend (EGDSTeamChartLine.kt:290)");
        }
        Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(C2043r1.m7561E(Modifier.INSTANCE, null, false, 3, null), 0.0f, 1, null), "horizontalLegend");
        interfaceC3048aMo12172C.mo12197N(733328855);
        InterfaceC3321k0 interfaceC3321k0M7209j = BoxKt.m7209j(InterfaceC3070c.INSTANCE.m12812o(), false, interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(-1323940314);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
        Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM15206a);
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7209j, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(2058660585);
        C2024l c2024l = C2024l.f10204a;
        List listF1 = CollectionsKt.m123330f1(unorderedHorizontalLabels, new f());
        interfaceC3048aMo12172C.mo12197N(477906380);
        int size = listF1.size();
        int i16 = 0;
        while (i16 < size) {
            Legend legend = (Legend) listF1.get(i16);
            LegendLabel label = legend.getLabel();
            interfaceC3048aMo12172C.mo12197N(367721076);
            if (label == null) {
                i15 = i16;
            } else {
                InterfaceC3070c interfaceC3070cM12805h = i16 == 0 ? InterfaceC3070c.INSTANCE.m12805h() : i16 == listF1.size() - 1 ? InterfaceC3070c.INSTANCE.m12803f() : InterfaceC3070c.INSTANCE.m12802e();
                LegendLabel label2 = legend.getLabel();
                i15 = i16;
                C18465v0.m46468a(label2.getText(), label2.getEgdsTextStyle(), c2024l.mo7508d(Modifier.INSTANCE, interfaceC3070cM12805h), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f208120e << 3, 56);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12221Z();
            i16 = i15 + 1;
        }
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new e(unorderedHorizontalLabels, i14));
    }

    /* renamed from: c */
    public static final void m250130c(IconTextMessage iconTextMessage, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-869306055);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(iconTextMessage) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-869306055, i15, -1, "com.expediagroup.egds.components.price_tracking_and_predictions.composables.ShowTextBasedGraph (EGDSTeamChartLine.kt:213)");
            }
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(modifierM7571f, c18518c.m48215N4(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48215N4(interfaceC3048aMo12172C, i16), 0.0f, 10, null), "optMessage");
            interfaceC3048aMo12172C.mo12197N(-483455358);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, bVarM12804g, interfaceC3048aMo12172C, 54);
            interfaceC3048aMo12172C.mo12197N(-1323940314);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12197N(2058660585);
            C2044s c2044s = C2044s.f10280a;
            C18470y.m46500a(iconTextMessage.getIconToken(), iconTextMessage.getIconSize(), C3519q2.m15206a(companion, "optIcon"), null, Integer.valueOf(iconTextMessage.getIconTint()), interfaceC3048aMo12172C, 384, 8);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48143E4(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            C18465v0.m46468a(iconTextMessage.getLabel(), iconTextMessage.getStyle(), null, C33529t.INSTANCE.m99604b(), 3, null, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | 27648, 36);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new g(iconTextMessage, i14));
    }

    /* renamed from: d */
    public static final void m250131d(ChartLineData chartLineData, GraphParameters graphParameters, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-39943511);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-39943511, i14, -1, "com.expediagroup.egds.components.price_tracking_and_predictions.composables.TimeSeriesGraph (EGDSTeamChartLine.kt:153)");
        }
        Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        Triple triple = new Triple(chartLineData.m261071k(), chartLineData.m261064d(), chartLineData.getAveragePriceLegend());
        List list = (List) triple.m122985a();
        Legend legend = (Legend) triple.m122987c();
        float fMo6766x = ((InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g())).mo6766x(graphParameters.getTierHeight());
        Pair pair = new Pair(chartLineData.getShadingSolid(), chartLineData.getShadingHatch());
        Pair pair2 = new Pair(chartLineData.m261068h(), chartLineData.m261063c());
        BoxKt.m7200a(C3082j.m12847b(C77028m.m241498f(C2043r1.m7573h(C2043r1.m7574i(Modifier.INSTANCE, fMo6766x), 0.0f, 1, null), false, new h(pair, pair2), 1, null), new i(graphParameters, chartLineData, list, legend, pair, pair2, context)), interfaceC3048aMo12172C, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new j(chartLineData, graphParameters, i14));
    }

    /* renamed from: e */
    public static final void m250132e(List<Legend> list, Legend legend, GraphParameters graphParameters, InterfaceC3048a interfaceC3048a, int i14) {
        LegendLabel legendLabel;
        InterfaceC53449i1 interfaceC53449i1;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-51492939);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-51492939, i14, -1, "com.expediagroup.egds.components.price_tracking_and_predictions.composables.VerticalLegend (EGDSTeamChartLine.kt:243)");
        }
        interfaceC3048aMo12172C.mo12197N(-492369756);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        LegendLabel legendLabel2 = null;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(0, null, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12221Z();
        InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048aMo12172C.mo12197N(-492369756);
        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = C53513x2.m167685f(0, null, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
        }
        interfaceC3048aMo12172C.mo12221Z();
        InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O2;
        InterfaceC3070c interfaceC3070cM12811n = InterfaceC3070c.INSTANCE.m12811n();
        Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "verticalLegend");
        interfaceC3048aMo12172C.mo12197N(733328855);
        InterfaceC3321k0 interfaceC3321k0M7209j = BoxKt.m7209j(interfaceC3070cM12811n, false, interfaceC3048aMo12172C, 6);
        interfaceC3048aMo12172C.mo12197N(-1323940314);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
        Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM15206a);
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7209j, companion2.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(2058660585);
        C2024l c2024l = C2024l.f10204a;
        interfaceC3048aMo12172C.mo12197N(8423087);
        int size = list.size();
        int i15 = 0;
        while (i15 < size) {
            LegendLabel label = list.get(i15).getLabel();
            if (label == null) {
                interfaceC53449i1 = interfaceC53449i12;
                legendLabel = legendLabel2;
            } else {
                float fMo6766x = ((InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g())).mo6766x((((graphParameters.getGraphHeight() + graphParameters.getTierHeight()) / 2.0f) - (list.get(i15).getNormalizedValue() * graphParameters.getTierHeight())) - (((Number) interfaceC53449i12.getValue()).floatValue() / 2.0f));
                C81400d c81400d = new C81400d(label.getText(), null, null, 6, null);
                AbstractC52073a egdsTextStyle = label.getEgdsTextStyle();
                int iM99603a = C33529t.INSTANCE.m99603a();
                Modifier modifierM7641b = C2066z0.m7641b(Modifier.INSTANCE, 0.0f, fMo6766x, 1, legendLabel2);
                interfaceC3048aMo12172C.mo12197N(1157296644);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53449i12);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new k(interfaceC53449i12);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12221Z();
                legendLabel = legendLabel2;
                interfaceC53449i1 = interfaceC53449i12;
                C18465v0.m46469b(c81400d, egdsTextStyle, modifierM7641b, iM99603a, 0, (Function1) objMo12199O3, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | 3072, 16);
            }
            i15++;
            legendLabel2 = legendLabel;
            interfaceC53449i12 = interfaceC53449i1;
        }
        LegendLabel legendLabel3 = legendLabel2;
        interfaceC3048aMo12172C.mo12221Z();
        LegendLabel label2 = legend != null ? legend.getLabel() : legendLabel3;
        interfaceC3048aMo12172C.mo12197N(-457643203);
        if (label2 != null) {
            float fMo6766x2 = ((InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g())).mo6766x((((graphParameters.getGraphHeight() + graphParameters.getTierHeight()) / 2) - (legend.getNormalizedValue() * graphParameters.getTierHeight())) - (((Number) interfaceC53449i13.getValue()).floatValue() / 2.0f));
            C81400d c81400d2 = new C81400d(label2.getText(), null, null, 6, null);
            AbstractC52073a egdsTextStyle2 = label2.getEgdsTextStyle();
            int iM99603a2 = C33529t.INSTANCE.m99603a();
            Modifier modifierM7641b2 = C2066z0.m7641b(Modifier.INSTANCE, 0.0f, fMo6766x2, 1, legendLabel3);
            interfaceC3048aMo12172C.mo12197N(1157296644);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(interfaceC53449i13);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new l(interfaceC53449i13);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C18465v0.m46469b(c81400d2, egdsTextStyle2, modifierM7641b2, iM99603a2, 0, (Function1) objMo12199O4, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | 3072, 16);
        }
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new m(list, legend, graphParameters, i14));
    }

    /* renamed from: f */
    public static final void m250133f(ConstraintLayoutScope constraintLayoutScope, GraphParameters graphParameters, ChartLineData chartLineData, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-597938021);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-597938021, i14, -1, "com.expediagroup.egds.components.price_tracking_and_predictions.composables.VerticalLegendRight (EGDSTeamChartLine.kt:107)");
        }
        Triple triple = new Triple(chartLineData.m261071k(), chartLineData.m261064d(), chartLineData.getAveragePriceLegend());
        List list = (List) triple.m122985a();
        List list2 = (List) triple.m122986b();
        Legend legend = (Legend) triple.m122987c();
        ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
        C3662g c3662gM15583a = c3648aM15582q.m15583a();
        C3662g c3662gM15584b = c3648aM15582q.m15584b();
        C3662g c3662gM15585c = c3648aM15582q.m15585c();
        Modifier.Companion companion = Modifier.INSTANCE;
        interfaceC3048aMo12172C.mo12197N(1157296644);
        boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(c3662gM15584b);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new n(c3662gM15584b);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12221Z();
        Modifier modifierM15580o = constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O);
        interfaceC3048aMo12172C.mo12197N(693286680);
        C2008g c2008g = C2008g.f10113a;
        C2008g.e eVarM7426g = c2008g.m7426g();
        InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(-1323940314);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
        Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM15580o);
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(2058660585);
        C2038p1 c2038p1 = C2038p1.f10238a;
        interfaceC3048aMo12172C.mo12197N(-483455358);
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(-1323940314);
        int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
        Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
        Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d2 = C3297c0.m13981d(companion);
        if (interfaceC3048aMo12172C.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048aMo12172C.mo12250n();
        if (interfaceC3048aMo12172C.getInserting()) {
            interfaceC3048aMo12172C.mo12213V(function0M14357a2);
        } else {
            interfaceC3048aMo12172C.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
        if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
            interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
            interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
        }
        function3M13981d2.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(2058660585);
        C2044s c2044s = C2044s.f10280a;
        C2049t1.m7612a(C2043r1.m7574i(companion, graphParameters.getTierMarginTopBottomDp()), interfaceC3048aMo12172C, 0);
        m250131d(chartLineData, graphParameters, interfaceC3048aMo12172C, 72);
        C2049t1.m7612a(C2043r1.m7574i(companion, graphParameters.getTierMarginTopBottomDp()), interfaceC3048aMo12172C, 0);
        m250129b(list2, interfaceC3048aMo12172C, 8);
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12197N(511388516);
        boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(c3662gM15583a) | interfaceC3048aMo12172C.mo12268t(c3662gM15585c);
        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new o(c3662gM15583a, c3662gM15585c);
            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
        }
        interfaceC3048aMo12172C.mo12221Z();
        C2049t1.m7612a(C2043r1.m7557A(constraintLayoutScope.m15580o(companion, c3662gM15584b, (Function1) objMo12199O2), C18518c.f60317a.m48215N4(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(1157296644);
        boolean zMo12268t3 = interfaceC3048aMo12172C.mo12268t(c3662gM15584b);
        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O3 = new p(c3662gM15584b);
            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
        }
        interfaceC3048aMo12172C.mo12221Z();
        Modifier modifierM15580o2 = constraintLayoutScope.m15580o(companion, c3662gM15585c, (Function1) objMo12199O3);
        interfaceC3048aMo12172C.mo12197N(693286680);
        InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(-1323940314);
        int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
        Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
        Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d3 = C3297c0.m13981d(modifierM15580o2);
        if (interfaceC3048aMo12172C.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048aMo12172C.mo12250n();
        if (interfaceC3048aMo12172C.getInserting()) {
            interfaceC3048aMo12172C.mo12213V(function0M14357a3);
        } else {
            interfaceC3048aMo12172C.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
        C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b2, companion3.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
        if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
            interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
            interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
        }
        function3M13981d3.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(2058660585);
        m250132e(list, legend, graphParameters, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | 520);
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new q(constraintLayoutScope, graphParameters, chartLineData, i14));
    }

    /* renamed from: q */
    public static final GraphParameters m250144q(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-2043307551);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2043307551, i14, -1, "com.expediagroup.egds.components.price_tracking_and_predictions.composables.createGraphParameters (EGDSTeamChartLine.kt:548)");
        }
        interfaceC3048a.mo12197N(-196925316);
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        float fMo6765w1 = interfaceC42755d.mo6765w1(C42759h.m134762p(c18518c.m48127C4(interfaceC3048a, i15) + c18518c.m48516z4(interfaceC3048a, i15)));
        interfaceC3048a.mo12221Z();
        interfaceC3048a.mo12197N(-196925199);
        float fMo6765w12 = ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6765w1(C42759h.m134762p(c18518c.m48151F4(interfaceC3048a, i15) + c18518c.m48143E4(interfaceC3048a, i15)));
        interfaceC3048a.mo12221Z();
        float fMo6766x = ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6766x((fMo6765w12 - fMo6765w1) / 2);
        interfaceC3048a.mo12197N(-196924974);
        float fM134762p = C42759h.m134762p(((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6766x(fMo6765w12) + c18518c.m48183J4(interfaceC3048a, i15));
        interfaceC3048a.mo12221Z();
        interfaceC3048a.mo12197N(-196924875);
        float fMo6765w13 = ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6765w1(c18518c.m48396k4(interfaceC3048a, i15));
        interfaceC3048a.mo12221Z();
        interfaceC3048a.mo12197N(-196924782);
        float fMo6765w14 = ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6765w1(c18518c.m48396k4(interfaceC3048a, i15));
        interfaceC3048a.mo12221Z();
        interfaceC3048a.mo12197N(-196924700);
        TimeSeriesGraphMarker timeSeriesGraphMarker = new TimeSeriesGraphMarker(((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6765w1(c18518c.m48516z4(interfaceC3048a, i15)), true);
        interfaceC3048a.mo12221Z();
        C18516a c18516a = C18516a.f60310a;
        int i16 = C18516a.f60311b;
        long jM47255U0 = c18516a.m47255U0(interfaceC3048a, i16);
        long jM223039a = C71323b.m223039a(C18515R.color.accent__1__500, interfaceC3048a, 0);
        interfaceC3048a.mo12197N(-196924441);
        float fMo6765w15 = ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6765w1(C71327f.m223050a(C18515R.dimen.elevation__2, interfaceC3048a, 0));
        interfaceC3048a.mo12221Z();
        GraphParameters graphParameters = new GraphParameters(fMo6765w1, fMo6765w12, fMo6766x, fM134762p, jM223039a, fMo6765w15, jM47255U0, C71323b.m223039a(C18515R.color.neutral__1__200, interfaceC3048a, 0), c18516a.m47255U0(interfaceC3048a, i16), c18516a.m47255U0(interfaceC3048a, i16), fMo6765w13, fMo6765w14, timeSeriesGraphMarker, C42773v.m134866h(C18519d.f60319a.m48522d(interfaceC3048a, C18519d.f60320b)), c18518c.m48345e1(interfaceC3048a, i15), ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6765w1(c18518c.m48143E4(interfaceC3048a, i15)), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 4128768, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return graphParameters;
    }

    /* renamed from: r */
    public static final void m250145r(InterfaceC26244f interfaceC26244f, Legend legend, GraphParameters graphParameters) {
        InterfaceC26244f.m77890q0(interfaceC26244f, graphParameters.getAverageLegendLineColor(), C21062h.m61909a(graphParameters.getGraphStartX(), graphParameters.getTierHeight() - (legend.getNormalizedValue() * graphParameters.getTierHeight())), C21062h.m61909a(graphParameters.getGraphStartX() + graphParameters.getGraphViewWidth(), graphParameters.getTierHeight() - (legend.getNormalizedValue() * graphParameters.getTierHeight())), graphParameters.getAverageLineHeight(), 0, null, 0.0f, null, 0, 496, null);
    }

    /* renamed from: s */
    public static final void m250146s(InterfaceC26244f interfaceC26244f, TimeSeriesGraphArea timeSeriesGraphArea, GraphParameters graphParameters) {
        InterfaceC26244f.m77888i1(interfaceC26244f, graphParameters.getAverageShadeColor(), C21062h.m61909a(graphParameters.getGraphStartX() + (timeSeriesGraphArea.getTopLeft().getOffsetHorizontal() * graphParameters.getGraphViewWidth()), (graphParameters.getTierHeight() - (timeSeriesGraphArea.getTopLeft().getNormalizedValue() * graphParameters.getTierHeight())) - graphParameters.getLegendLineHeight()), C21068n.m61976a(graphParameters.getGraphViewWidth(), ((timeSeriesGraphArea.getTopRight().getNormalizedValue() - timeSeriesGraphArea.getBottomRight().getNormalizedValue()) * graphParameters.getTierHeight()) + (graphParameters.getLegendLineHeight() * 2)), graphParameters.getShadeAreaAlpha(), null, null, 0, 112, null);
    }

    /* renamed from: t */
    public static final void m250147t(InterfaceC26244f interfaceC26244f, GraphParameters graphParameters, List<? extends List<TimeSeriesGraphPoint>> list, EnumC82649h enumC82649h) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List list2 = (List) it.next();
            InterfaceC3195l1 interfaceC3195l1M13537a = C3213q.m13537a();
            interfaceC3195l1M13537a.mo13464a(graphParameters.getGraphStartX() + (((TimeSeriesGraphPoint) list2.get(0)).getOffsetHorizontal() * graphParameters.getHorizontalRatio()), graphParameters.getTierHeight() - (((TimeSeriesGraphPoint) list2.get(0)).getNormalizedValue() * graphParameters.getTierHeight()));
            int size = list2.size() - 1;
            int i14 = 0;
            while (i14 < size) {
                int i15 = i14 + 1;
                List<Pair<Float, Float>> listM250127A = m250127A(graphParameters.getGraphStartX() + (((TimeSeriesGraphPoint) list2.get(i14)).getOffsetHorizontal() * graphParameters.getHorizontalRatio()), graphParameters.getTierHeight() - (((TimeSeriesGraphPoint) list2.get(i14)).getNormalizedValue() * graphParameters.getTierHeight()), graphParameters.getGraphStartX() + (((TimeSeriesGraphPoint) list2.get(i15)).getOffsetHorizontal() * graphParameters.getHorizontalRatio()), graphParameters.getTierHeight() - (((TimeSeriesGraphPoint) list2.get(i15)).getNormalizedValue() * graphParameters.getTierHeight()));
                interfaceC3195l1M13537a.mo13466c(listM250127A.get(0).m122970e().floatValue(), listM250127A.get(0).m122971f().floatValue(), listM250127A.get(1).m122970e().floatValue(), listM250127A.get(1).m122971f().floatValue(), graphParameters.getGraphStartX() + (((TimeSeriesGraphPoint) list2.get(i15)).getOffsetHorizontal() * graphParameters.getHorizontalRatio()), graphParameters.getTierHeight() - (((TimeSeriesGraphPoint) list2.get(i15)).getNormalizedValue() * graphParameters.getTierHeight()));
                i14 = i15;
            }
            m250148u(interfaceC26244f, interfaceC3195l1M13537a, enumC82649h, graphParameters.getGraphLineColor(), graphParameters.getGraphLineWidth(), new Pair(Float.valueOf(graphParameters.getPredictionDashIntervalStart()), Float.valueOf(graphParameters.getPredictionDashIntervalEnd())));
        }
    }

    /* renamed from: u */
    public static final void m250148u(InterfaceC26244f interfaceC26244f, InterfaceC3195l1 interfaceC3195l1, EnumC82649h enumC82649h, long j14, float f14, Pair<Float, Float> pair) {
        InterfaceC26244f.m77891r1(interfaceC26244f, interfaceC3195l1, j14, 0.0f, new Stroke(f14, 0.0f, C3180h2.INSTANCE.m13360b(), 0, enumC82649h == EnumC82649h.f341252e ? InterfaceC3199m1.Companion.m13492b(InterfaceC3199m1.INSTANCE, CollectionsKt.m123346n1(C41063f.m123530q(Float.valueOf(pair.m122970e().floatValue()), Float.valueOf(pair.m122971f().floatValue()))), 0.0f, 2, null) : null, 10, null), null, 0, 52, null);
    }

    /* renamed from: v */
    public static final void m250149v(InterfaceC26244f interfaceC26244f, TimeSeriesGraphPoint timeSeriesGraphPoint, GraphParameters graphParameters, Context context, TimeSeriesGraphBubble timeSeriesGraphBubble) {
        InterfaceC26244f.m77890q0(interfaceC26244f, graphParameters.getMarkerLineColor(), C21062h.m61909a(graphParameters.getGraphStartX() + (graphParameters.getHorizontalRatio() * timeSeriesGraphPoint.getOffsetHorizontal()), 0.0f), C21062h.m61909a(graphParameters.getGraphStartX() + (graphParameters.getHorizontalRatio() * timeSeriesGraphPoint.getOffsetHorizontal()), graphParameters.getTierHeight()), graphParameters.getLegendLineHeight(), 0, null, 0.0f, null, 0, 496, null);
        InterfaceC26244f.m77887a1(interfaceC26244f, graphParameters.getGraphLineColor(), graphParameters.getMarker().getRadius(), C21062h.m61909a(graphParameters.getGraphStartX() + (graphParameters.getHorizontalRatio() * timeSeriesGraphPoint.getOffsetHorizontal()), graphParameters.getTierHeight() - (timeSeriesGraphPoint.getNormalizedValue() * graphParameters.getTierHeight())), 0.0f, null, null, 0, Constants.SWIPE_MIN_DISTANCE, null);
        if (timeSeriesGraphBubble != null) {
            InterfaceC26244f.m77877E0(interfaceC26244f, C3177h.m13343c(m250153z(timeSeriesGraphBubble, context)), C21062h.m61909a((graphParameters.getGraphStartX() + (graphParameters.getHorizontalRatio() * timeSeriesGraphPoint.getOffsetHorizontal())) - (C41405k.m130407J(timeSeriesGraphBubble.getText(), ",", "", false, 4, null).length() * graphParameters.getPinX()), graphParameters.getTierHeight() - ((timeSeriesGraphPoint.getNormalizedValue() + 0.4f) * graphParameters.getTierHeight())), 0.0f, null, null, 0, 60, null);
        }
        if (graphParameters.getMarker().getFilled()) {
            return;
        }
        InterfaceC26244f.m77887a1(interfaceC26244f, Color.INSTANCE.m13139i(), graphParameters.getMarker().getRadius() - graphParameters.getGraphLineWidth(), C21062h.m61909a(graphParameters.getGraphStartX() + (graphParameters.getHorizontalRatio() * timeSeriesGraphPoint.getOffsetHorizontal()), graphParameters.getTierHeight() - (timeSeriesGraphPoint.getNormalizedValue() * graphParameters.getTierHeight())), 0.0f, null, null, 0, Constants.SWIPE_MIN_DISTANCE, null);
    }

    /* renamed from: w */
    public static final void m250150w(InterfaceC26244f interfaceC26244f, TimeSeriesGraphArea timeSeriesGraphArea, GraphParameters graphParameters) {
        AbstractC3154b0.Companion companion = AbstractC3154b0.INSTANCE;
        Color.Companion companion2 = Color.INSTANCE;
        InterfaceC26244f.m77878K0(interfaceC26244f, AbstractC3154b0.Companion.m13218g(companion, C41063f.m123530q(Color.m13116j(companion2.m13131a()), Color.m13116j(companion2.m13134d())), 0L, 0L, 0, 14, null), C21062h.m61909a(graphParameters.getGraphStartX() + (timeSeriesGraphArea.getTopLeft().getOffsetHorizontal() * graphParameters.getHorizontalRatio()), graphParameters.getTierHeight() - (timeSeriesGraphArea.getTopLeft().getNormalizedValue() * graphParameters.getTierHeight())), C21068n.m61976a(graphParameters.getGraphStartX() + ((timeSeriesGraphArea.getTopRight().getOffsetHorizontal() - timeSeriesGraphArea.getTopLeft().getOffsetHorizontal()) * graphParameters.getHorizontalRatio()), timeSeriesGraphArea.getTopLeft().getNormalizedValue() * graphParameters.getTierHeight()), graphParameters.getShadeAreaAlpha(), null, null, 0, 112, null);
    }

    /* renamed from: x */
    public static final void m250151x(InterfaceC26244f interfaceC26244f, List<Legend> list, GraphParameters graphParameters) {
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            InterfaceC26244f.m77890q0(interfaceC26244f, graphParameters.getVerticalLegendLineColor(), C21062h.m61909a(graphParameters.getGraphStartX(), graphParameters.getTierHeight() - (list.get(i14).getNormalizedValue() * graphParameters.getTierHeight())), C21062h.m61909a(graphParameters.getGraphStartX() + graphParameters.getGraphViewWidth(), graphParameters.getTierHeight() - (list.get(i14).getNormalizedValue() * graphParameters.getTierHeight())), graphParameters.getLegendLineHeight(), 0, null, 0.0f, null, 0, 496, null);
        }
    }

    /* renamed from: y */
    public static final Bitmap m250152y(ViewGroup viewGroup, View view) {
        viewGroup.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        viewGroup.layout(0, 0, viewGroup.getMeasuredWidth(), viewGroup.getMeasuredHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(viewGroup.getMeasuredWidth(), viewGroup.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        view.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    /* renamed from: z */
    public static final Bitmap m250153z(TimeSeriesGraphBubble timeSeriesGraphBubble, Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C18376R.layout.egds_map_product_text_marker, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        View viewFindViewById = viewInflate.findViewById(C18376R.id.layout_container);
        Intrinsics.m123813h(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        View viewFindViewById2 = viewInflate.findViewById(C18376R.id.saved_icon_layout);
        Intrinsics.m123813h(viewFindViewById2, "null cannot be cast to non-null type android.widget.FrameLayout");
        View viewFindViewById3 = viewInflate.findViewById(C18376R.id.txv_label);
        Intrinsics.m123813h(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
        View viewFindViewById4 = viewInflate.findViewById(C18376R.id.view_tail);
        Intrinsics.m123813h(viewFindViewById4, "null cannot be cast to non-null type android.widget.ImageView");
        View viewFindViewById5 = viewInflate.findViewById(C18376R.id.view_tail_shadow);
        Intrinsics.m123813h(viewFindViewById5, "null cannot be cast to non-null type android.widget.ImageView");
        ((TextView) viewFindViewById3).setText(timeSeriesGraphBubble.getText());
        ((FrameLayout) viewFindViewById2).setVisibility(8);
        ((ImageView) viewFindViewById4).setVisibility(8);
        ((ImageView) viewFindViewById5).setVisibility(8);
        return m250152y((FrameLayout) viewFindViewById, viewInflate);
    }
}
