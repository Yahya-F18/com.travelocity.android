package kotlin;

import androidx.compose.foundation.layout.C2007f2;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.layout.InterfaceC2064y1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material.C2813t;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3204n2;
import androidx.compose.p019ui.graphics.C3244y0;
import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.window.AndroidPopup_androidKt;
import androidx.compose.p019ui.window.C3640n;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18526k;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C76885b2;
import kotlin.C76888c1;
import kotlin.C76914j;
import kotlin.C76926m;
import kotlin.C76927m0;
import kotlin.C76960v1;
import kotlin.C76963w1;
import kotlin.C76969y1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC76931n0;
import kotlin.InterfaceC76972z1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ob3.C57260b;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p396l2.C42759h;
import p396l2.C42760i;
import p396l2.C42767p;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;

/* compiled from: ScrollableDropDownMenu.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a\u0087\u0001\u0010\u0015\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2#\u0010\u0014\u001a\u001f\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0010¢\u0006\u0002\b\u0013H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001av\u0010\u001c\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u00002\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\t\u001a\u00020\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\b\b\u0002\u0010\u000b\u001a\u00020\n2#\u0010\u0014\u001a\u001f\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0010¢\u0006\u0002\b\u0013H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a^\u0010&\u001a\u00020\u00062\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u001f\u001a\u00020\u00012\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020\"2\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00060$¢\u0006\u0002\b\u0013H\u0001¢\u0006\u0004\b&\u0010'\u001a\u001f\u0010+\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(H\u0002¢\u0006\u0004\b+\u0010,\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00060²\u0006\u0012\u0010.\u001a\u00020-\"\u0004\b\u0000\u0010\u00008\nX\u008a\u0084\u0002²\u0006\u0012\u0010/\u001a\u00020-\"\u0004\b\u0000\u0010\u00008\nX\u008a\u0084\u0002"}, m122960d2 = {"T", "", "expanded", "", "items", "Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/foundation/lazy/LazyListState;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Ll2/j;", "offset", "Landroidx/compose/ui/window/n;", "properties", "Lkotlin/Function3;", "Landroidx/compose/foundation/lazy/c;", "", "Lkotlin/ExtensionFunctionType;", "content", "b", "(ZLjava/util/List;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/window/n;Lkotlin/jvm/functions/Function5;Landroidx/compose/runtime/a;II)V", "Lv/c1;", "expandedStates", "Ln0/i1;", "Landroidx/compose/ui/graphics/n2;", "transformOriginState", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lv/c1;Ln0/i1;Landroidx/compose/foundation/lazy/LazyListState;Ljava/util/List;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function5;Landroidx/compose/runtime/a;II)V", "onClick", "enabled", "Landroidx/compose/foundation/layout/f1;", "contentPadding", "La0/l;", "interactionSource", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/o1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/layout/f1;La0/l;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Ll2/p;", "parentBounds", "menuBounds", "j", "(Ll2/p;Ll2/p;)J", "", "scale", "alpha", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ua3.g */
/* loaded from: classes7.dex */
public final class C75360g {

    /* compiled from: ScrollableDropDownMenu.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.g$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f305101d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2035o1 f305102e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC2035o1 interfaceC2035o1) {
            super(2);
            this.f305101d = function3;
            this.f305102e = interfaceC2035o1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1445713115, i14, -1, "com.expediagroup.egds.components.core.composables.input.DropdownMenuItemContainer.<anonymous>.<anonymous> (ScrollableDropDownMenu.kt:200)");
            }
            this.f305101d.invoke(this.f305102e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ScrollableDropDownMenu.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.g$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f305103d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f305104e;

        /* renamed from: f */
        public final /* synthetic */ boolean f305105f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC2006f1 f305106g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC0016l f305107h;

        /* renamed from: i */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f305108i;

        /* renamed from: j */
        public final /* synthetic */ int f305109j;

        /* renamed from: k */
        public final /* synthetic */ int f305110k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function0<Unit> function0, Modifier modifier, boolean z14, InterfaceC2006f1 interfaceC2006f1, InterfaceC0016l interfaceC0016l, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15) {
            super(2);
            this.f305103d = function0;
            this.f305104e = modifier;
            this.f305105f = z14;
            this.f305106g = interfaceC2006f1;
            this.f305107h = interfaceC0016l;
            this.f305108i = function3;
            this.f305109j = i14;
            this.f305110k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75360g.m236366a(this.f305103d, this.f305104e, this.f305105f, this.f305106g, this.f305107h, this.f305108i, interfaceC3048a, C53512x1.m167679a(this.f305109j | 1), this.f305110k);
        }
    }

    /* compiled from: ScrollableDropDownMenu.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"T", "", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.g$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C76888c1<Boolean> f305111d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<C3204n2> f305112e;

        /* renamed from: f */
        public final /* synthetic */ LazyListState f305113f;

        /* renamed from: g */
        public final /* synthetic */ List<T> f305114g;

        /* renamed from: h */
        public final /* synthetic */ Modifier f305115h;

        /* renamed from: i */
        public final /* synthetic */ Function5<InterfaceC2082c, Integer, T, InterfaceC3048a, Integer, Unit> f305116i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(C76888c1<Boolean> c76888c1, InterfaceC53449i1<C3204n2> interfaceC53449i1, LazyListState lazyListState, List<? extends T> list, Modifier modifier, Function5<? super InterfaceC2082c, ? super Integer, ? super T, ? super InterfaceC3048a, ? super Integer, Unit> function5) {
            super(2);
            this.f305111d = c76888c1;
            this.f305112e = interfaceC53449i1;
            this.f305113f = lazyListState;
            this.f305114g = list;
            this.f305115h = modifier;
            this.f305116i = function5;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1771537564, i14, -1, "com.expediagroup.egds.components.core.composables.input.ScrollableDropdownMenu.<anonymous> (ScrollableDropDownMenu.kt:87)");
            }
            C75360g.m236368c(this.f305111d, this.f305112e, this.f305113f, this.f305114g, this.f305115h, this.f305116i, interfaceC3048a, C76888c1.f312130d | 4144, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ScrollableDropDownMenu.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.g$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f305117d;

        /* renamed from: e */
        public final /* synthetic */ List<T> f305118e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f305119f;

        /* renamed from: g */
        public final /* synthetic */ LazyListState f305120g;

        /* renamed from: h */
        public final /* synthetic */ Modifier f305121h;

        /* renamed from: i */
        public final /* synthetic */ long f305122i;

        /* renamed from: j */
        public final /* synthetic */ C3640n f305123j;

        /* renamed from: k */
        public final /* synthetic */ Function5<InterfaceC2082c, Integer, T, InterfaceC3048a, Integer, Unit> f305124k;

        /* renamed from: l */
        public final /* synthetic */ int f305125l;

        /* renamed from: m */
        public final /* synthetic */ int f305126m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(boolean z14, List<? extends T> list, Function0<Unit> function0, LazyListState lazyListState, Modifier modifier, long j14, C3640n c3640n, Function5<? super InterfaceC2082c, ? super Integer, ? super T, ? super InterfaceC3048a, ? super Integer, Unit> function5, int i14, int i15) {
            super(2);
            this.f305117d = z14;
            this.f305118e = list;
            this.f305119f = function0;
            this.f305120g = lazyListState;
            this.f305121h = modifier;
            this.f305122i = j14;
            this.f305123j = c3640n;
            this.f305124k = function5;
            this.f305125l = i14;
            this.f305126m = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75360g.m236367b(this.f305117d, this.f305118e, this.f305119f, this.f305120g, this.f305121h, this.f305122i, this.f305123j, this.f305124k, interfaceC3048a, C53512x1.m167679a(this.f305125l | 1), this.f305126m);
        }
    }

    /* compiled from: ScrollableDropDownMenu.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Ll2/p;", "parentBounds", "menuBounds", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/p;Ll2/p;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.g$e */
    public static final class e extends Lambda implements Function2<C42767p, C42767p, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<C3204n2> f305127d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC53449i1<C3204n2> interfaceC53449i1) {
            super(2);
            this.f305127d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m236376a(@NotNull C42767p parentBounds, @NotNull C42767p menuBounds) {
            Intrinsics.checkNotNullParameter(parentBounds, "parentBounds");
            Intrinsics.checkNotNullParameter(menuBounds, "menuBounds");
            this.f305127d.setValue(C3204n2.m13506b(C75360g.m236375j(parentBounds, menuBounds)));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(C42767p c42767p, C42767p c42767p2) {
            m236376a(c42767p, c42767p2);
            return Unit.f159932a;
        }
    }

    /* compiled from: ScrollableDropDownMenu.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Landroidx/compose/ui/graphics/z0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/z0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.g$f */
    public static final class f extends Lambda implements Function1<InterfaceC3247z0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<C3204n2> f305128d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<Float> f305129e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<Float> f305130f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC53449i1<C3204n2> interfaceC53449i1, InterfaceC53426d3<Float> interfaceC53426d3, InterfaceC53426d3<Float> interfaceC53426d32) {
            super(1);
            this.f305128d = interfaceC53449i1;
            this.f305129e = interfaceC53426d3;
            this.f305130f = interfaceC53426d32;
        }

        /* renamed from: a */
        public final void m236377a(@NotNull InterfaceC3247z0 graphicsLayer) {
            Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
            graphicsLayer.mo13171j(C75360g.m236369d(this.f305129e));
            graphicsLayer.mo13174l(C75360g.m236369d(this.f305129e));
            graphicsLayer.mo13162c(C75360g.m236370e(this.f305130f));
            graphicsLayer.mo13159W(this.f305128d.getValue().getPackedValue());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3247z0 interfaceC3247z0) {
            m236377a(interfaceC3247z0);
            return Unit.f159932a;
        }
    }

    /* compiled from: ScrollableDropDownMenu.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"T", "", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.g$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f305131d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f305132e;

        /* renamed from: f */
        public final /* synthetic */ List<T> f305133f;

        /* renamed from: g */
        public final /* synthetic */ Function5<InterfaceC2082c, Integer, T, InterfaceC3048a, Integer, Unit> f305134g;

        /* compiled from: ScrollableDropDownMenu.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/x;", "", "invoke", "(Landroidx/compose/foundation/lazy/x;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: ua3.g$g$a */
        public static final class a extends Lambda implements Function1<InterfaceC2252x, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List<T> f305135d;

            /* renamed from: e */
            public final /* synthetic */ Function5<InterfaceC2082c, Integer, T, InterfaceC3048a, Integer, Unit> f305136e;

            /* compiled from: LazyDsl.kt */
            @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
            @SourceDebugExtension
            /* renamed from: ua3.g$g$a$a, reason: collision with other inner class name */
            public static final class C90181a extends Lambda implements Function1<Integer, Object> {

                /* renamed from: d */
                public final /* synthetic */ List f305137d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C90181a(List list) {
                    super(1);
                    this.f305137d = list;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int i14) {
                    this.f305137d.get(i14);
                    return null;
                }
            }

            /* compiled from: LazyDsl.kt */
            @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
            @SourceDebugExtension
            /* renamed from: ua3.g$g$a$b */
            public static final class b extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ List f305138d;

                /* renamed from: e */
                public final /* synthetic */ Function5 f305139e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(List list, Function5 function5) {
                    super(4);
                    this.f305138d = list;
                    this.f305139e = function5;
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                    invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                    int i16;
                    if ((i15 & 6) == 0) {
                        i16 = (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2) | i15;
                    } else {
                        i16 = i15;
                    }
                    if ((i15 & 48) == 0) {
                        i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
                    }
                    if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1091073711, i16, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
                    }
                    Object obj = this.f305138d.get(i14);
                    interfaceC3048a.mo12271u(1256908538);
                    this.f305139e.invoke(interfaceC2082c, Integer.valueOf(i14), obj, interfaceC3048a, Integer.valueOf(i16 & WebSocketProtocol.PAYLOAD_SHORT));
                    interfaceC3048a.mo12262r();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(List<? extends T> list, Function5<? super InterfaceC2082c, ? super Integer, ? super T, ? super InterfaceC3048a, ? super Integer, Unit> function5) {
                super(1);
                this.f305135d = list;
                this.f305136e = function5;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2252x interfaceC2252x) {
                invoke2(interfaceC2252x);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC2252x LazyColumn) {
                Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
                List<T> list = this.f305135d;
                LazyColumn.mo7967j(list.size(), null, new C90181a(list), C76975c.m241306c(-1091073711, true, new b(list, this.f305136e)));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(Modifier modifier, LazyListState lazyListState, List<? extends T> list, Function5<? super InterfaceC2082c, ? super Integer, ? super T, ? super InterfaceC3048a, ? super Integer, Unit> function5) {
            super(2);
            this.f305131d = modifier;
            this.f305132e = lazyListState;
            this.f305133f = list;
            this.f305134g = function5;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1060025512, i14, -1, "com.expediagroup.egds.components.core.composables.input.ScrollableDropdownMenuContent.<anonymous> (ScrollableDropDownMenu.kt:167)");
            }
            C2080b.m7739a(this.f305131d, this.f305132e, null, false, null, null, null, false, new a(this.f305133f, this.f305134g), interfaceC3048a, 0, 252);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ScrollableDropDownMenu.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ua3.g$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C76888c1<Boolean> f305140d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<C3204n2> f305141e;

        /* renamed from: f */
        public final /* synthetic */ LazyListState f305142f;

        /* renamed from: g */
        public final /* synthetic */ List<T> f305143g;

        /* renamed from: h */
        public final /* synthetic */ Modifier f305144h;

        /* renamed from: i */
        public final /* synthetic */ Function5<InterfaceC2082c, Integer, T, InterfaceC3048a, Integer, Unit> f305145i;

        /* renamed from: j */
        public final /* synthetic */ int f305146j;

        /* renamed from: k */
        public final /* synthetic */ int f305147k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(C76888c1<Boolean> c76888c1, InterfaceC53449i1<C3204n2> interfaceC53449i1, LazyListState lazyListState, List<? extends T> list, Modifier modifier, Function5<? super InterfaceC2082c, ? super Integer, ? super T, ? super InterfaceC3048a, ? super Integer, Unit> function5, int i14, int i15) {
            super(2);
            this.f305140d = c76888c1;
            this.f305141e = interfaceC53449i1;
            this.f305142f = lazyListState;
            this.f305143g = list;
            this.f305144h = modifier;
            this.f305145i = function5;
            this.f305146j = i14;
            this.f305147k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C75360g.m236368c(this.f305140d, this.f305141e, this.f305142f, this.f305143g, this.f305144h, this.f305145i, interfaceC3048a, C53512x1.m167679a(this.f305146j | 1), this.f305147k);
        }
    }

    /* compiled from: ScrollableDropDownMenu.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00020\u00020\u0001H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Lv/v1$b;", "", "Lv/n0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/v1$b;Landroidx/compose/runtime/a;I)Lv/n0;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.g$i */
    public static final class i extends Lambda implements Function3<C76960v1.b<Boolean>, InterfaceC3048a, Integer, InterfaceC76931n0<Float>> {

        /* renamed from: d */
        public final /* synthetic */ int f305148d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(int i14) {
            super(3);
            this.f305148d = i14;
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC76931n0<Float> m236378a(@NotNull C76960v1.b<Boolean> animateFloat, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(animateFloat, "$this$animateFloat");
            interfaceC3048a.mo12271u(1111830106);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1111830106, i14, -1, "com.expediagroup.egds.components.core.composables.input.ScrollableDropdownMenuContent.<anonymous> (ScrollableDropDownMenu.kt:141)");
            }
            C76969y1 c76969y1M240974n = animateFloat.m241227a(Boolean.FALSE, Boolean.TRUE) ? C76914j.m240974n(30, 0, null, 6, null) : C76914j.m240974n(this.f305148d, 0, null, 6, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return c76969y1M240974n;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ InterfaceC76931n0<Float> invoke(C76960v1.b<Boolean> bVar, InterfaceC3048a interfaceC3048a, Integer num) {
            return m236378a(bVar, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: ScrollableDropDownMenu.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00020\u00020\u0001H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Lv/v1$b;", "", "Lv/n0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/v1$b;Landroidx/compose/runtime/a;I)Lv/n0;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ua3.g$j */
    public static final class j extends Lambda implements Function3<C76960v1.b<Boolean>, InterfaceC3048a, Integer, InterfaceC76931n0<Float>> {

        /* renamed from: d */
        public final /* synthetic */ int f305149d;

        /* renamed from: e */
        public final /* synthetic */ int f305150e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(int i14, int i15) {
            super(3);
            this.f305149d = i14;
            this.f305150e = i15;
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC76931n0<Float> m236379a(@NotNull C76960v1.b<Boolean> animateFloat, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(animateFloat, "$this$animateFloat");
            interfaceC3048a.mo12271u(1030513134);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1030513134, i14, -1, "com.expediagroup.egds.components.core.composables.input.ScrollableDropdownMenuContent.<anonymous> (ScrollableDropDownMenu.kt:115)");
            }
            C76969y1 c76969y1M240974n = animateFloat.m241227a(Boolean.FALSE, Boolean.TRUE) ? C76914j.m240974n(this.f305149d, 0, C76927m0.m241044f(), 2, null) : C76914j.m240974n(1, this.f305150e - 1, null, 4, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return c76969y1M240974n;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ InterfaceC76931n0<Float> invoke(C76960v1.b<Boolean> bVar, InterfaceC3048a interfaceC3048a, Integer num) {
            return m236379a(bVar, interfaceC3048a, num.intValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m236366a(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r21, androidx.compose.p019ui.Modifier r22, boolean r23, androidx.compose.foundation.layout.InterfaceC2006f1 r24, p002a0.InterfaceC0016l r25, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2035o1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 567
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C75360g.m236366a(kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, boolean, androidx.compose.foundation.layout.f1, a0.l, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final <T> void m236367b(boolean z14, @NotNull List<? extends T> items, @NotNull Function0<Unit> onDismissRequest, @NotNull LazyListState state, Modifier modifier, long j14, C3640n c3640n, @NotNull Function5<? super InterfaceC2082c, ? super Integer, ? super T, ? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        long jM134773a;
        Modifier modifier2;
        InterfaceC3048a interfaceC3048a2;
        C3640n c3640n2;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(onDismissRequest, "onDismissRequest");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1508029141);
        Modifier modifier3 = (i15 & 16) != 0 ? Modifier.INSTANCE : modifier;
        if ((i15 & 32) != 0) {
            float f14 = 0;
            jM134773a = C42760i.m134773a(C42759h.m134762p(f14), C42759h.m134762p(f14));
        } else {
            jM134773a = j14;
        }
        C3640n c3640n3 = (i15 & 64) != 0 ? new C3640n(true, false, false, false, 14, (DefaultConstructorMarker) null) : c3640n;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1508029141, i14, -1, "com.expediagroup.egds.components.core.composables.input.ScrollableDropdownMenu (ScrollableDropDownMenu.kt:64)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
        float fM134762p = C42759h.m134762p(C18518c.f60317a.m48185J6(interfaceC3048aMo12172C, C18518c.f60318b) * C57260b.m178530c(interfaceC3048aMo12172C, 0));
        interfaceC3048aMo12172C.mo12271u(1435951777);
        float fMo6764w = interfaceC42755d.mo6764w(C2007f2.m7417e(InterfaceC2064y1.INSTANCE, interfaceC3048aMo12172C, 8).mo7244d(interfaceC42755d));
        interfaceC3048aMo12172C.mo12262r();
        float fM134762p2 = C42759h.m134762p(fM134762p + fMo6764w);
        interfaceC3048aMo12172C.mo12271u(1435956459);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = new C76888c1(Boolean.FALSE);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        C76888c1 c76888c1 = (C76888c1) objMo12199O;
        interfaceC3048aMo12172C.mo12262r();
        c76888c1.m240903i(Boolean.valueOf(z14));
        if (((Boolean) c76888c1.mo240897a()).booleanValue() || ((Boolean) c76888c1.mo240898b()).booleanValue()) {
            interfaceC3048aMo12172C.mo12271u(1435962516);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(C3204n2.m13506b(C3204n2.INSTANCE.m13515a()), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC42755d interfaceC42755d2 = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            interfaceC3048aMo12172C.mo12271u(1435970596);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new e(interfaceC53449i1);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            ScrollableDropdownMenuPositionProvider scrollableDropdownMenuPositionProvider = new ScrollableDropdownMenuPositionProvider(fM134762p2, jM134773a, interfaceC42755d2, (Function2) objMo12199O3, null);
            modifier2 = modifier3;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C3640n c3640n4 = c3640n3;
            AndroidPopup_androidKt.m15491a(scrollableDropdownMenuPositionProvider, onDismissRequest, c3640n4, C76975c.m241308e(-1771537564, true, new c(c76888c1, interfaceC53449i1, state, items, modifier3, content), interfaceC3048aMo12172C, 54), interfaceC3048a2, ((i14 >> 3) & 112) | 3072 | ((i14 >> 12) & 896), 0);
            c3640n2 = c3640n4;
        } else {
            modifier2 = modifier3;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            c3640n2 = c3640n3;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(z14, items, onDismissRequest, state, modifier2, jM134773a, c3640n2, content, i14, i15));
        }
    }

    /* renamed from: c */
    public static final <T> void m236368c(C76888c1<Boolean> c76888c1, InterfaceC53449i1<C3204n2> interfaceC53449i1, LazyListState lazyListState, List<? extends T> list, Modifier modifier, Function5<? super InterfaceC2082c, ? super Integer, ? super T, ? super InterfaceC3048a, ? super Integer, Unit> function5, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(935085061);
        Modifier modifier2 = (i15 & 16) != 0 ? Modifier.INSTANCE : modifier;
        if (C3049b.m12463J()) {
            C3049b.m12472S(935085061, i14, -1, "com.expediagroup.egds.components.core.composables.input.ScrollableDropdownMenuContent (ScrollableDropDownMenu.kt:108)");
        }
        C76960v1 c76960v1M241263h = C76963w1.m241263h(c76888c1, "DropDownMenu", interfaceC3048aMo12172C, C76888c1.f312130d | 48 | (i14 & 14), 0);
        j jVar = new j(Constants.SWIPE_MIN_DISTANCE, 75);
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.f160314a;
        InterfaceC76972z1<Float, C76926m> interfaceC76972z1M240862e = C76885b2.m240862e(floatCompanionObject);
        boolean zBooleanValue = ((Boolean) c76960v1M241263h.m241198h()).booleanValue();
        interfaceC3048aMo12172C.mo12271u(751890025);
        if (C3049b.m12463J()) {
            C3049b.m12472S(751890025, 0, -1, "com.expediagroup.egds.components.core.composables.input.ScrollableDropdownMenuContent.<anonymous> (ScrollableDropDownMenu.kt:130)");
        }
        float f14 = zBooleanValue ? 1.0f : 0.8f;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048aMo12172C.mo12262r();
        Float fValueOf = Float.valueOf(f14);
        boolean zBooleanValue2 = ((Boolean) c76960v1M241263h.m241205o()).booleanValue();
        interfaceC3048aMo12172C.mo12271u(751890025);
        if (C3049b.m12463J()) {
            C3049b.m12472S(751890025, 0, -1, "com.expediagroup.egds.components.core.composables.input.ScrollableDropdownMenuContent.<anonymous> (ScrollableDropDownMenu.kt:130)");
        }
        float f15 = zBooleanValue2 ? 1.0f : 0.8f;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048aMo12172C.mo12262r();
        InterfaceC53426d3 interfaceC53426d3M241259d = C76963w1.m241259d(c76960v1M241263h, fValueOf, Float.valueOf(f15), jVar.invoke(c76960v1M241263h.m241203m(), interfaceC3048aMo12172C, 0), interfaceC76972z1M240862e, "", interfaceC3048aMo12172C, 196608);
        i iVar = new i(75);
        InterfaceC76972z1<Float, C76926m> interfaceC76972z1M240862e2 = C76885b2.m240862e(floatCompanionObject);
        boolean zBooleanValue3 = ((Boolean) c76960v1M241263h.m241198h()).booleanValue();
        interfaceC3048aMo12172C.mo12271u(833206997);
        if (C3049b.m12463J()) {
            C3049b.m12472S(833206997, 0, -1, "com.expediagroup.egds.components.core.composables.input.ScrollableDropdownMenuContent.<anonymous> (ScrollableDropDownMenu.kt:150)");
        }
        float f16 = zBooleanValue3 ? 1.0f : 0.0f;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048aMo12172C.mo12262r();
        Float fValueOf2 = Float.valueOf(f16);
        boolean zBooleanValue4 = ((Boolean) c76960v1M241263h.m241205o()).booleanValue();
        interfaceC3048aMo12172C.mo12271u(833206997);
        if (C3049b.m12463J()) {
            C3049b.m12472S(833206997, 0, -1, "com.expediagroup.egds.components.core.composables.input.ScrollableDropdownMenuContent.<anonymous> (ScrollableDropDownMenu.kt:150)");
        }
        float f17 = zBooleanValue4 ? 1.0f : 0.0f;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048aMo12172C.mo12262r();
        InterfaceC53426d3 interfaceC53426d3M241259d2 = C76963w1.m241259d(c76960v1M241263h, fValueOf2, Float.valueOf(f17), iVar.invoke(c76960v1M241263h.m241203m(), interfaceC3048aMo12172C, 0), interfaceC76972z1M240862e2, "", interfaceC3048aMo12172C, 196608);
        Modifier.Companion companion = Modifier.INSTANCE;
        interfaceC3048aMo12172C.mo12271u(-58541551);
        boolean zMo12268t = ((((i14 & 112) ^ 48) > 32 && interfaceC3048aMo12172C.mo12268t(interfaceC53449i1)) || (i14 & 48) == 32) | interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M241259d) | interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M241259d2);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new f(interfaceC53449i1, interfaceC53426d3M241259d, interfaceC53426d3M241259d2);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12262r();
        C2813t.m11183a(C3244y0.m13758a(companion, (Function1) objMo12199O), null, 0L, 0L, null, C18526k.f60332a.m48612e(interfaceC3048aMo12172C, C18526k.f60333b).getElevation(), C76975c.m241308e(1060025512, true, new g(modifier2, lazyListState, list, function5), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 30);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new h(c76888c1, interfaceC53449i1, lazyListState, list, modifier2, function5, i14, i15));
        }
    }

    /* renamed from: d */
    public static final float m236369d(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* renamed from: e */
    public static final float m236370e(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000d  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long m236375j(p396l2.C42767p r5, p396l2.C42767p r6) {
        /*
            int r0 = r6.getLeft()
            int r1 = r5.getRight()
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 0
            if (r0 < r1) goto Lf
        Ld:
            r0 = r3
            goto L49
        Lf:
            int r0 = r6.getRight()
            int r1 = r5.getLeft()
            if (r0 > r1) goto L1b
            r0 = r2
            goto L49
        L1b:
            int r0 = r6.m134834l()
            if (r0 != 0) goto L22
            goto Ld
        L22:
            int r0 = r5.getLeft()
            int r1 = r6.getLeft()
            int r0 = java.lang.Math.max(r0, r1)
            int r1 = r5.getRight()
            int r4 = r6.getRight()
            int r1 = java.lang.Math.min(r1, r4)
            int r0 = r0 + r1
            int r0 = r0 / 2
            int r1 = r6.getLeft()
            int r0 = r0 - r1
            float r0 = (float) r0
            int r1 = r6.m134834l()
            float r1 = (float) r1
            float r0 = r0 / r1
        L49:
            int r1 = r6.getTop()
            int r4 = r5.getBottom()
            if (r1 < r4) goto L55
        L53:
            r2 = r3
            goto L8f
        L55:
            int r1 = r6.getBottom()
            int r4 = r5.getTop()
            if (r1 > r4) goto L60
            goto L8f
        L60:
            int r1 = r6.m134828f()
            if (r1 != 0) goto L67
            goto L53
        L67:
            int r1 = r5.getTop()
            int r2 = r6.getTop()
            int r1 = java.lang.Math.max(r1, r2)
            int r5 = r5.getBottom()
            int r2 = r6.getBottom()
            int r5 = java.lang.Math.min(r5, r2)
            int r1 = r1 + r5
            int r1 = r1 / 2
            int r5 = r6.getTop()
            int r1 = r1 - r5
            float r5 = (float) r1
            int r6 = r6.m134828f()
            float r6 = (float) r6
            float r2 = r5 / r6
        L8f:
            long r5 = androidx.compose.p019ui.graphics.C3208o2.m13518a(r0, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C75360g.m236375j(l2.p, l2.p):long");
    }
}
