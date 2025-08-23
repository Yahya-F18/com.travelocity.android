package zq2;

import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ar2.InterfaceC5119b;
import ar2.RangeTextSelection;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionalElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import du3.C23268a;
import ee3.AbstractC24672c;
import ie.RangeValue;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import jr2.C37919a;
import jr2.C37920b;
import ju3.C38171b;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import kr2.C41583c;
import md0.xk3;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingRangeTextCharacteristics;
import p813zj.ShoppingRangeTextFilterOption;
import p813zj.ShoppingRangeTextInputField;
import rz2.C66903q;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vj0.InterfaceC77835d;
import w12.EnumC78671a;
import xv3.InterfaceC84103o0;
import zq2.C88351n1;

/* compiled from: ShoppingRangeTextInputField.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\u001a/\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a7\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00052\u0006\u0010\u000b\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\f\u0010\r\u001aG\u0010\u0012\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00002\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0089\u0001\u0010!\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\u0018\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u001b0\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\t2\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u0010H\u0003¢\u0006\u0004\b!\u0010\"\u001a\u009b\u0001\u00100\u001a\u00020\u00042\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010%\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u00102\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0\u001b2\u0016\u0010,\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010+\u0012\u0006\u0012\u0004\u0018\u00010+0\u001b2\u0016\u0010-\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010+\u0012\u0006\u0012\u0004\u0018\u00010+0\u001b2\u0016\u0010.\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010+\u0012\u0006\u0012\u0004\u0018\u00010+0\u001b2\u0006\u0010/\u001a\u00020(H\u0002¢\u0006\u0004\b0\u00101\u001aI\u00106\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#2\u0006\u00102\u001a\u00020\u00182\u0006\u00103\u001a\u00020\u00182\b\u00104\u001a\u0004\u0018\u00010+2\u0016\u00105\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010+\u0012\u0006\u0012\u0004\u0018\u00010+0\u001bH\u0002¢\u0006\u0004\b6\u00107\u001a/\u00108\u001a\u00020+2\u0006\u00102\u001a\u00020\u00182\u0016\u00105\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010+\u0012\u0006\u0012\u0004\u0018\u00010+0\u001bH\u0002¢\u0006\u0004\b8\u00109\u001a¯\u0001\u0010?\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'2\u0006\u0010\u001e\u001a\u00020\u001d2\u0018\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u001b0\u001a2\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u001b2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010;2\b\b\u0002\u0010=\u001a\u00020\u00102\b\b\u0002\u0010>\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b?\u0010@\u001aO\u0010D\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010B\u001a\u00020A2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u001b2\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020+0\u001bH\u0002¢\u0006\u0004\bD\u0010E\u001a[\u0010F\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001d2\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u001b2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u001b2\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020+0\u001bH\u0002¢\u0006\u0004\bF\u0010G\u001aO\u0010H\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u001b2\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020+0\u001b2\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\bH\u0010I\u001a?\u0010L\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00052\u0006\u0010J\u001a\u00020\u00182\u0006\u0010K\u001a\u00020\u0018H\u0002¢\u0006\u0004\bL\u0010M\u001aK\u0010Q\u001a\u00020A2\u0012\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u001b2\u0012\u0010O\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u001b2\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u001bH\u0002¢\u0006\u0004\bQ\u0010R\u001a\u001f\u0010U\u001a\u00020+2\u0006\u00102\u001a\u00020(2\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\bU\u0010V\u001a!\u0010X\u001a\u00020+2\b\u0010W\u001a\u0004\u0018\u00010+2\u0006\u00102\u001a\u00020(H\u0000¢\u0006\u0004\bX\u0010Y¨\u0006[²\u0006\u000e\u0010Z\u001a\u00020\u00108\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lzj/v6;", "rangeTextInputField", "Lkotlin/Function1;", "Lar2/b;", "", "Lcom/eg/shareduicomponents/sortandfilter/OnValueChanged;", "onValueChanged", "u", "(Lzj/v6;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lzj/o6;", "shoppingRangeTextFilterOption", "shoppingRangeTextInputField", "s", "(Lzj/o6;Lkotlin/jvm/functions/Function1;Lzj/v6;Landroidx/compose/runtime/a;I)V", "Lvj0/d;", "signalProvider", "", "showDefaultMax", "p", "(Lzj/o6;Lzj/v6;Lkotlin/jvm/functions/Function1;Lvj0/d;ZLandroidx/compose/runtime/a;I)V", "Lie/t0;", "rangeSelected", "Lzj/l6;", "characteristics", "", "steps", "Ln0/i1;", "Lkotlin/Pair;", "cachedRange", "Ltz2/v;", "tracking", "extendedMaxLimit", "validateMaxInput", "i", "(Lie/t0;Lzj/l6;Lzj/v6;ILn0/i1;Ltz2/v;Lzj/o6;Lkotlin/jvm/functions/Function1;Lvj0/d;IZLandroidx/compose/runtime/a;II)V", "Landroid/view/accessibility/AccessibilityManager;", "accessibilityManager", "isStartValueChange", "isEndValueChange", "Lkotlin/ranges/ClosedFloatingPointRange;", "", "rangeSliderValue", "limits", "", "boundedStrings", "minPattern", "maxPattern", "defaultLimit", "A", "(Landroid/view/accessibility/AccessibilityManager;ZZLkotlin/ranges/ClosedFloatingPointRange;Lkotlin/Pair;Lkotlin/Pair;Lkotlin/Pair;Lkotlin/Pair;F)V", "value", "limit", "boundedAccessibility", "pattern", "x", "(Landroid/view/accessibility/AccessibilityManager;IILjava/lang/String;Lkotlin/Pair;)V", "D", "(ILkotlin/Pair;)Ljava/lang/String;", "range", "Lee3/c;", "focusType", "shouldSendEvent", "isExtendedMaxed", "H", "(Lzj/o6;Lzj/v6;Lkotlin/jvm/functions/Function1;Lvj0/d;Lkotlin/ranges/ClosedFloatingPointRange;Ltz2/v;Ln0/i1;Lkotlin/Pair;Lee3/c;ZZI)V", "Lmd0/xk3;", ConditionalElement.JSON_PROPERTY_CONDITION, PillElement.JSON_PROPERTY_LABEL, "B", "(Lzj/o6;Lvj0/d;Lmd0/xk3;Lkotlin/Pair;Lkotlin/Pair;)V", "F", "(Lzj/o6;Ltz2/v;Lkotlin/Pair;Lkotlin/Pair;Lkotlin/Pair;)V", "G", "(Lzj/v6;Ltz2/v;Lkotlin/Pair;Lkotlin/Pair;Lee3/c;)V", "startValue", "endValue", "E", "(Lzj/o6;Lkotlin/jvm/functions/Function1;II)V", "default", "prev", "current", "y", "(Lkotlin/Pair;Lkotlin/Pair;Lkotlin/Pair;)Lmd0/xk3;", "Ljava/util/Locale;", C20314k.a.f69542n, "z", "(FLjava/util/Locale;)Ljava/lang/String;", "numberFormat", "C", "(Ljava/lang/String;F)Ljava/lang/String;", "isRendered", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zq2.n1 */
/* loaded from: classes2.dex */
public final class C88351n1 {

    /* compiled from: ShoppingRangeTextInputField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.ShoppingRangeTextInputFieldKt$DualTextSlider$2$1", m123675f = "ShoppingRangeTextInputField.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zq2.n1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f365618d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f365619e;

        /* renamed from: f */
        public final /* synthetic */ ClientSideAnalytics f365620f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f365621g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f365619e = interfaceC74590v;
            this.f365620f = clientSideAnalytics;
            this.f365621g = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f365619e, this.f365620f, this.f365621g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f365618d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC74590v interfaceC74590v = this.f365619e;
            ClientSideAnalytics clientSideAnalytics = this.f365620f;
            String strValueOf = String.valueOf(clientSideAnalytics != null ? clientSideAnalytics.getReferrerId() : null);
            ClientSideAnalytics clientSideAnalytics2 = this.f365620f;
            InterfaceC74590v.a.m234672f(interfaceC74590v, strValueOf, String.valueOf(clientSideAnalytics2 != null ? clientSideAnalytics2.getLinkName() : null), null, null, 12, null);
            C88351n1.m277943k(this.f365621g, true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShoppingRangeTextInputField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.ShoppingRangeTextInputFieldKt$ShoppingRangeTextFilterOption$1$1", m123675f = "ShoppingRangeTextInputField.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: zq2.n1$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f365622d;

        /* renamed from: e */
        public /* synthetic */ Object f365623e;

        /* renamed from: f */
        public final /* synthetic */ ShoppingRangeTextFilterOption f365624f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC77835d f365625g;

        /* renamed from: h */
        public final /* synthetic */ Function1<InterfaceC5119b, Unit> f365626h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(ShoppingRangeTextFilterOption shoppingRangeTextFilterOption, InterfaceC77835d interfaceC77835d, Function1<? super InterfaceC5119b, Unit> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f365624f = shoppingRangeTextFilterOption;
            this.f365625g = interfaceC77835d;
            this.f365626h = function1;
        }

        /* renamed from: n */
        public static final Unit m277960n(List list, ShoppingRangeTextFilterOption shoppingRangeTextFilterOption, Function1 function1, C41583c c41583c) {
            if (list.contains(c41583c.getTopic())) {
                C37920b.m113642b(shoppingRangeTextFilterOption, c41583c, function1);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f365624f, this.f365625g, this.f365626h, continuation);
            bVar.f365623e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f365622d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f365623e;
            List<ShoppingRangeTextFilterOption.Receiver> listM275816i = this.f365624f.m275816i();
            if (listM275816i != null) {
                List<ShoppingRangeTextFilterOption.Receiver> list = listM275816i;
                final ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ShoppingRangeTextFilterOption.Receiver) it.next()).getSortAndFilterSignalReceiver().getSignalId());
                }
                InterfaceC77835d interfaceC77835d = this.f365625g;
                final ShoppingRangeTextFilterOption shoppingRangeTextFilterOption = this.f365624f;
                final Function1<InterfaceC5119b, Unit> function1 = this.f365626h;
                C37920b.m113646f(interfaceC77835d, interfaceC84103o0, new Function1() { // from class: zq2.o1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C88351n1.b.m277960n(arrayList, shoppingRangeTextFilterOption, function1, (C41583c) obj2);
                    }
                });
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final void m277924A(AccessibilityManager accessibilityManager, boolean z14, boolean z15, ClosedFloatingPointRange<Float> closedFloatingPointRange, Pair<Float, Float> pair, Pair<String, String> pair2, Pair<String, String> pair3, Pair<String, String> pair4, float f14) {
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            return;
        }
        if (z14 || z15) {
            accessibilityManager.interrupt();
            if (z14) {
                m277956x(accessibilityManager, C38171b.m114355d(closedFloatingPointRange.getStart().floatValue()), C38171b.m114355d(pair.m122970e().floatValue()), pair2.m122970e(), pair3);
            } else {
                m277956x(accessibilityManager, C38171b.m114355d(closedFloatingPointRange.mo123923k().floatValue()), C38171b.m114355d(f14), pair2.m122971f(), pair4);
            }
        }
    }

    /* renamed from: B */
    public static final void m277925B(ShoppingRangeTextFilterOption shoppingRangeTextFilterOption, InterfaceC77835d interfaceC77835d, xk3 xk3Var, Pair<Integer, Integer> pair, Pair<String, String> pair2) {
        List listM123527n;
        List<ShoppingRangeTextFilterOption.Emitter> listM275812e = shoppingRangeTextFilterOption.m275812e();
        if (listM275812e != null) {
            List<ShoppingRangeTextFilterOption.Emitter> list = listM275812e;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listM123527n.add(((ShoppingRangeTextFilterOption.Emitter) it.next()).getSortAndFilterSignalEmitter());
            }
        } else {
            listM123527n = null;
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        C37919a.m113638d(interfaceC77835d, listM123527n, xk3Var, 0, new ShoppingPriceRange(pair2.m122970e(), pair.m122970e().intValue(), pair2.m122971f(), pair.m122971f().intValue()), null, 20, null);
    }

    @NotNull
    /* renamed from: C */
    public static final String m277926C(String str, float f14) {
        if (str == null || str.length() == 0) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            return m277958z(f14, locale);
        }
        try {
            DecimalFormat decimalFormat = new DecimalFormat(str);
            decimalFormat.setMaximumFractionDigits(0);
            decimalFormat.setDecimalSeparatorAlwaysShown(false);
            return decimalFormat.format(Float.valueOf(f14));
        } catch (IllegalArgumentException unused) {
            Locale locale2 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
            return m277958z(f14, locale2);
        }
    }

    /* renamed from: D */
    public static final String m277927D(int i14, Pair<String, String> pair) {
        String strM122967a = pair.m122967a();
        String strM122968b = pair.m122968b();
        if (strM122968b == null || strM122967a == null || !StringsKt.m130301U(strM122968b, strM122967a, false, 2, null)) {
            return String.valueOf(i14);
        }
        return C41405k.m130407J(strM122968b, "{" + strM122967a + "}", String.valueOf(i14), false, 4, null);
    }

    /* renamed from: E */
    public static final void m277928E(ShoppingRangeTextFilterOption shoppingRangeTextFilterOption, Function1<? super InterfaceC5119b, Unit> function1, int i14, int i15) {
        function1.invoke(InterfaceC5119b.INSTANCE.m24122a(new RangeTextSelection(ShoppingRangeTextFilterOption.m275808b(shoppingRangeTextFilterOption, null, null, new ShoppingRangeTextFilterOption.Selected("Selected", new RangeValue(shoppingRangeTextFilterOption.getSelected().getRangeValue().getId(), i14, i15)), null, null, null, null, null, 251, null))));
    }

    /* renamed from: F */
    public static final void m277929F(ShoppingRangeTextFilterOption shoppingRangeTextFilterOption, InterfaceC74590v interfaceC74590v, Pair<Integer, Integer> pair, Pair<Integer, Integer> pair2, Pair<String, String> pair3) {
        ShoppingRangeTextFilterOption.Analytics analytics = shoppingRangeTextFilterOption.getAnalytics();
        ClientSideAnalytics clientSideAnalytics = analytics != null ? analytics.getClientSideAnalytics() : null;
        boolean z14 = (pair.m122970e().intValue() == pair2.m122970e().intValue() && pair.m122971f().intValue() == pair2.m122971f().intValue()) ? false : true;
        String str = pair2.m122970e() + "," + pair2.m122971f();
        String str2 = ((Object) pair3.m122970e()) + TypeaheadConstants.DOT_VALUE + ((Object) pair3.m122971f());
        InterfaceC74590v.a.m234672f(interfaceC74590v, (clientSideAnalytics != null ? clientSideAnalytics.getReferrerId() : null) + z14 + TypeaheadConstants.DOT_VALUE + str, (clientSideAnalytics != null ? clientSideAnalytics.getLinkName() : null) + str2, null, null, 12, null);
    }

    /* renamed from: G */
    public static final void m277930G(ShoppingRangeTextInputField shoppingRangeTextInputField, InterfaceC74590v interfaceC74590v, Pair<Integer, Integer> pair, Pair<String, String> pair2, AbstractC24672c abstractC24672c) {
        Pair pair3;
        ClientSideAnalytics clientSideAnalytics;
        ClientSideAnalytics clientSideAnalytics2;
        ClientSideAnalytics clientSideAnalytics3;
        ClientSideAnalytics clientSideAnalytics4;
        String linkName = null;
        if (Intrinsics.m123810e(abstractC24672c, AbstractC24672c.b.f88075a)) {
            ShoppingRangeTextInputField.MinValueAnalytics minValueAnalytics = shoppingRangeTextInputField.getMinValueAnalytics();
            String referrerId = (minValueAnalytics == null || (clientSideAnalytics4 = minValueAnalytics.getClientSideAnalytics()) == null) ? null : clientSideAnalytics4.getReferrerId();
            ShoppingRangeTextInputField.MinValueAnalytics minValueAnalytics2 = shoppingRangeTextInputField.getMinValueAnalytics();
            if (minValueAnalytics2 != null && (clientSideAnalytics3 = minValueAnalytics2.getClientSideAnalytics()) != null) {
                linkName = clientSideAnalytics3.getLinkName();
            }
            pair3 = new Pair(referrerId, linkName);
        } else {
            ShoppingRangeTextInputField.MaxValueAnalytics maxValueAnalytics = shoppingRangeTextInputField.getMaxValueAnalytics();
            String referrerId2 = (maxValueAnalytics == null || (clientSideAnalytics2 = maxValueAnalytics.getClientSideAnalytics()) == null) ? null : clientSideAnalytics2.getReferrerId();
            ShoppingRangeTextInputField.MaxValueAnalytics maxValueAnalytics2 = shoppingRangeTextInputField.getMaxValueAnalytics();
            if (maxValueAnalytics2 != null && (clientSideAnalytics = maxValueAnalytics2.getClientSideAnalytics()) != null) {
                linkName = clientSideAnalytics.getLinkName();
            }
            pair3 = new Pair(referrerId2, linkName);
        }
        String str = pair.m122970e() + "," + pair.m122971f();
        String str2 = ((Object) pair2.m122970e()) + TypeaheadConstants.DOT_VALUE + ((Object) pair2.m122971f());
        InterfaceC74590v.a.m234672f(interfaceC74590v, pair3.m122970e() + TypeaheadConstants.DOT_VALUE + str, pair3.m122971f() + str2, null, null, 12, null);
    }

    /* renamed from: H */
    public static final void m277931H(ShoppingRangeTextFilterOption shoppingRangeTextFilterOption, ShoppingRangeTextInputField shoppingRangeTextInputField, Function1<? super InterfaceC5119b, Unit> function1, InterfaceC77835d interfaceC77835d, ClosedFloatingPointRange<Float> closedFloatingPointRange, InterfaceC74590v interfaceC74590v, InterfaceC53449i1<Pair<Integer, Integer>> interfaceC53449i1, Pair<Integer, Integer> pair, AbstractC24672c abstractC24672c, boolean z14, boolean z15, int i14) {
        String maxLabel;
        int iM114355d = C38171b.m114355d(closedFloatingPointRange.getStart().floatValue());
        int iM114355d2 = C38171b.m114355d(closedFloatingPointRange.mo123923k().floatValue());
        String minLabel = shoppingRangeTextFilterOption.getCharacteristics().getShoppingRangeTextCharacteristics().getMinLabel();
        if (z15) {
            maxLabel = m277926C(shoppingRangeTextInputField != null ? shoppingRangeTextInputField.getNumberFormat() : null, i14);
        } else {
            maxLabel = shoppingRangeTextFilterOption.getCharacteristics().getShoppingRangeTextCharacteristics().getMaxLabel();
        }
        if (iM114355d != pair.m122970e().intValue()) {
            minLabel = m277926C(shoppingRangeTextInputField != null ? shoppingRangeTextInputField.getNumberFormat() : null, closedFloatingPointRange.getStart().floatValue());
        }
        if (iM114355d2 != pair.m122971f().intValue()) {
            maxLabel = m277926C(shoppingRangeTextInputField != null ? shoppingRangeTextInputField.getNumberFormat() : null, closedFloatingPointRange.mo123923k().floatValue());
        }
        if (abstractC24672c != null && shoppingRangeTextInputField != null) {
            m277930G(shoppingRangeTextInputField, interfaceC74590v, new Pair(Integer.valueOf(iM114355d), Integer.valueOf(iM114355d2)), new Pair(minLabel, maxLabel), abstractC24672c);
        } else if (z14) {
            m277929F(shoppingRangeTextFilterOption, interfaceC74590v, pair, new Pair(Integer.valueOf(iM114355d), Integer.valueOf(iM114355d2)), new Pair(minLabel, maxLabel));
        }
        m277925B(shoppingRangeTextFilterOption, interfaceC77835d, m277957y(pair, interfaceC53449i1.getValue(), new Pair(Integer.valueOf(iM114355d), Integer.valueOf(iM114355d2))), new Pair(Integer.valueOf(iM114355d), Integer.valueOf(iM114355d2)), new Pair(minLabel, maxLabel));
        m277928E(shoppingRangeTextFilterOption, function1, iM114355d, iM114355d2);
        interfaceC53449i1.setValue(new Pair<>(Integer.valueOf(iM114355d), Integer.valueOf(iM114355d2)));
    }

    /* renamed from: I */
    public static /* synthetic */ void m277932I(ShoppingRangeTextFilterOption shoppingRangeTextFilterOption, ShoppingRangeTextInputField shoppingRangeTextInputField, Function1 function1, InterfaceC77835d interfaceC77835d, ClosedFloatingPointRange closedFloatingPointRange, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1, Pair pair, AbstractC24672c abstractC24672c, boolean z14, boolean z15, int i14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            shoppingRangeTextInputField = null;
        }
        if ((i15 & 256) != 0) {
            abstractC24672c = null;
        }
        if ((i15 & 512) != 0) {
            z14 = true;
        }
        if ((i15 & 1024) != 0) {
            z15 = false;
        }
        m277931H(shoppingRangeTextFilterOption, shoppingRangeTextInputField, function1, interfaceC77835d, closedFloatingPointRange, interfaceC74590v, interfaceC53449i1, pair, abstractC24672c, z14, z15, i14);
    }

    /* JADX WARN: Removed duplicated region for block: B:180:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x051c  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m277941i(final ie.RangeValue r48, final p813zj.ShoppingRangeTextCharacteristics r49, final p813zj.ShoppingRangeTextInputField r50, final int r51, final kotlin.InterfaceC53449i1<kotlin.Pair<java.lang.Integer, java.lang.Integer>> r52, final tz2.InterfaceC74590v r53, final p813zj.ShoppingRangeTextFilterOption r54, final kotlin.jvm.functions.Function1<? super ar2.InterfaceC5119b, kotlin.Unit> r55, final vj0.InterfaceC77835d r56, final int r57, final boolean r58, androidx.compose.runtime.InterfaceC3048a r59, final int r60, final int r61) {
        /*
            Method dump skipped, instructions count: 1351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zq2.C88351n1.m277941i(ie.t0, zj.l6, zj.v6, int, n0.i1, tz2.v, zj.o6, kotlin.jvm.functions.Function1, vj0.d, int, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final boolean m277942j(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: k */
    public static final void m277943k(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: l */
    public static final String m277944l(ShoppingRangeTextInputField shoppingRangeTextInputField, float f14) {
        return m277926C(shoppingRangeTextInputField.getNumberFormat(), f14);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    public static final Unit m277945m(InterfaceC53449i1 interfaceC53449i1, ShoppingRangeTextFilterOption shoppingRangeTextFilterOption, ShoppingRangeTextInputField shoppingRangeTextInputField, Function1 function1, InterfaceC77835d interfaceC77835d, InterfaceC74590v interfaceC74590v, float f14, float f15, int i14, ShoppingRangeTextCharacteristics shoppingRangeTextCharacteristics, AccessibilityManager accessibilityManager, String str, String str2, String str3, String str4, String str5, String str6, ClosedFloatingPointRange rangeSliderValue) {
        Intrinsics.checkNotNullParameter(rangeSliderValue, "rangeSliderValue");
        boolean z14 = C38171b.m114355d(((Number) rangeSliderValue.getStart()).floatValue()) != ((Number) ((Pair) interfaceC53449i1.getValue()).m122970e()).intValue();
        boolean z15 = C38171b.m114355d(((Number) rangeSliderValue.mo123923k()).floatValue()) != ((Number) ((Pair) interfaceC53449i1.getValue()).m122971f()).intValue();
        m277932I(shoppingRangeTextFilterOption, shoppingRangeTextInputField, function1, interfaceC77835d, rangeSliderValue, interfaceC74590v, interfaceC53449i1, new Pair(Integer.valueOf(C38171b.m114355d(f14)), Integer.valueOf(C38171b.m114355d(f15))), null, true, i14 > shoppingRangeTextCharacteristics.getMax(), i14, 256, null);
        m277924A(accessibilityManager, z14, z15, rangeSliderValue, new Pair(Float.valueOf(f14), Float.valueOf(f15)), new Pair(str, str2), new Pair(str3, str4), new Pair(str5, str6), shoppingRangeTextCharacteristics.getMax());
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m277946n(ShoppingRangeTextFilterOption shoppingRangeTextFilterOption, ShoppingRangeTextInputField shoppingRangeTextInputField, Function1 function1, InterfaceC77835d interfaceC77835d, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1, float f14, float f15, int i14, ShoppingRangeTextCharacteristics shoppingRangeTextCharacteristics, InterfaceC53449i1 interfaceC53449i12, ClosedFloatingPointRange rangeSliderValue, AbstractC24672c focusType) {
        Intrinsics.checkNotNullParameter(rangeSliderValue, "rangeSliderValue");
        Intrinsics.checkNotNullParameter(focusType, "focusType");
        if (m277942j(interfaceC53449i12)) {
            m277931H(shoppingRangeTextFilterOption, shoppingRangeTextInputField, function1, interfaceC77835d, rangeSliderValue, interfaceC74590v, interfaceC53449i1, new Pair(Integer.valueOf(C38171b.m114355d(f14)), Integer.valueOf(C38171b.m114355d(f15))), focusType, false, i14 > shoppingRangeTextCharacteristics.getMax(), i14);
        }
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m277947o(RangeValue rangeValue, ShoppingRangeTextCharacteristics shoppingRangeTextCharacteristics, ShoppingRangeTextInputField shoppingRangeTextInputField, int i14, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, ShoppingRangeTextFilterOption shoppingRangeTextFilterOption, Function1 function1, InterfaceC77835d interfaceC77835d, int i15, boolean z14, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m277941i(rangeValue, shoppingRangeTextCharacteristics, shoppingRangeTextInputField, i14, interfaceC53449i1, interfaceC74590v, shoppingRangeTextFilterOption, function1, interfaceC77835d, i15, z14, interfaceC3048a, C53512x1.m167679a(i16 | 1), C53512x1.m167679a(i17));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m277948p(final ShoppingRangeTextFilterOption shoppingRangeTextFilterOption, final ShoppingRangeTextInputField shoppingRangeTextInputField, final Function1<? super InterfaceC5119b, Unit> function1, final InterfaceC77835d interfaceC77835d, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ShoppingRangeTextInputField shoppingRangeTextInputField2;
        final InterfaceC77835d interfaceC77835d2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1603582411);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(shoppingRangeTextFilterOption) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            shoppingRangeTextInputField2 = shoppingRangeTextInputField;
            i15 |= interfaceC3048aMo12172C.mo12203Q(shoppingRangeTextInputField2) ? 32 : 16;
        } else {
            shoppingRangeTextInputField2 = shoppingRangeTextInputField;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            interfaceC77835d2 = interfaceC77835d;
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC77835d2) ? 2048 : 1024;
        } else {
            interfaceC77835d2 = interfaceC77835d;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1603582411, i15, -1, "com.eg.shareduicomponents.sortandfilter.RangeTextSlider (ShoppingRangeTextInputField.kt:129)");
            }
            ShoppingRangeTextCharacteristics shoppingRangeTextCharacteristics = shoppingRangeTextFilterOption.getCharacteristics().getShoppingRangeTextCharacteristics();
            if (shoppingRangeTextCharacteristics.getStep() <= 0) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    final ShoppingRangeTextInputField shoppingRangeTextInputField3 = shoppingRangeTextInputField2;
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zq2.l1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C88351n1.m277949q(shoppingRangeTextFilterOption, shoppingRangeTextInputField3, function1, interfaceC77835d2, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            int iM101694f = shoppingRangeTextInputField.getShoppingTextInputRange().getShoppingRangeTextFilterOption().getSelected().getRangeValue().m101694f();
            String id4 = shoppingRangeTextFilterOption.getId();
            interfaceC3048aMo12172C.mo12271u(-1274919511);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new LinkedHashMap();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Map map = (Map) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            boolean zIsVariant1 = ((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M())).resolveExperiment(EnumC78671a.f322483Y1.getId()).isVariant1();
            Integer num = (Integer) map.get(id4);
            if (iM101694f > (num != null ? num.intValue() : shoppingRangeTextCharacteristics.getMax()) && zIsVariant1) {
                map.put(id4, Integer.valueOf(iM101694f));
            } else if (z14) {
                map.remove(id4);
            }
            RangeValue rangeValue = shoppingRangeTextFilterOption.getSelected().getRangeValue();
            interfaceC3048aMo12172C.mo12271u(-1274889361);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(new Pair(Integer.valueOf(rangeValue.m101695g()), Integer.valueOf(rangeValue.m101694f())), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            Integer num2 = (Integer) map.get(id4);
            int iIntValue = num2 != null ? num2.intValue() : shoppingRangeTextCharacteristics.getMax();
            int i16 = ((i15 << 3) & 896) | 27648 | ((i15 << 18) & 3670016);
            int i17 = i15 << 15;
            m277941i(rangeValue, shoppingRangeTextCharacteristics, shoppingRangeTextInputField, 0, interfaceC53449i1, tracking, shoppingRangeTextFilterOption, function1, interfaceC77835d, iIntValue, !zIsVariant1, interfaceC3048aMo12172C, i16 | (29360128 & i17) | (i17 & 234881024), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: zq2.m1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88351n1.m277950r(shoppingRangeTextFilterOption, shoppingRangeTextInputField, function1, interfaceC77835d, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m277949q(ShoppingRangeTextFilterOption shoppingRangeTextFilterOption, ShoppingRangeTextInputField shoppingRangeTextInputField, Function1 function1, InterfaceC77835d interfaceC77835d, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m277948p(shoppingRangeTextFilterOption, shoppingRangeTextInputField, function1, interfaceC77835d, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m277950r(ShoppingRangeTextFilterOption shoppingRangeTextFilterOption, ShoppingRangeTextInputField shoppingRangeTextInputField, Function1 function1, InterfaceC77835d interfaceC77835d, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m277948p(shoppingRangeTextFilterOption, shoppingRangeTextInputField, function1, interfaceC77835d, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m277951s(@NotNull ShoppingRangeTextFilterOption shoppingRangeTextFilterOption, @NotNull final Function1<? super InterfaceC5119b, Unit> onValueChanged, @NotNull ShoppingRangeTextInputField shoppingRangeTextInputField, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final ShoppingRangeTextFilterOption shoppingRangeTextFilterOption2 = shoppingRangeTextFilterOption;
        final ShoppingRangeTextInputField shoppingRangeTextInputField2 = shoppingRangeTextInputField;
        Intrinsics.checkNotNullParameter(shoppingRangeTextFilterOption2, "shoppingRangeTextFilterOption");
        Intrinsics.checkNotNullParameter(onValueChanged, "onValueChanged");
        Intrinsics.checkNotNullParameter(shoppingRangeTextInputField2, "shoppingRangeTextInputField");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1315464026);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(shoppingRangeTextFilterOption2) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onValueChanged) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(shoppingRangeTextInputField2) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1315464026, i15, -1, "com.eg.shareduicomponents.sortandfilter.ShoppingRangeTextFilterOption (ShoppingRangeTextInputField.kt:61)");
            }
            float min = shoppingRangeTextFilterOption2.getCharacteristics().getShoppingRangeTextCharacteristics().getMin();
            float max = shoppingRangeTextFilterOption2.getCharacteristics().getShoppingRangeTextCharacteristics().getMax();
            float fM101695g = shoppingRangeTextFilterOption2.getSelected().getRangeValue().m101695g();
            float fM101694f = shoppingRangeTextFilterOption2.getSelected().getRangeValue().m101694f();
            String maxLabel = shoppingRangeTextFilterOption2.getCharacteristics().getShoppingRangeTextCharacteristics().getMaxLabel();
            String minLabel = shoppingRangeTextFilterOption2.getCharacteristics().getShoppingRangeTextCharacteristics().getMinLabel();
            boolean z14 = min == fM101695g && max == fM101694f;
            int i16 = i15;
            boolean z15 = fM101694f == max;
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) objMo12231e;
            interfaceC3048aMo12172C.mo12271u(470612675);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(shoppingRangeTextFilterOption2) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | ((i16 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            List listM123527n = null;
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new b(shoppingRangeTextFilterOption2, interfaceC77835d, onValueChanged, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i17 = i16 & 14;
            C90423g0.m167427g(shoppingRangeTextFilterOption2, (Function2) objMo12199O, interfaceC3048aMo12172C, i17);
            List<ShoppingRangeTextFilterOption.Emitter> listM275812e = shoppingRangeTextFilterOption2.m275812e();
            if (listM275812e != null) {
                List<ShoppingRangeTextFilterOption.Emitter> list = listM275812e;
                listM123527n = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    listM123527n.add(((ShoppingRangeTextFilterOption.Emitter) it.next()).getSortAndFilterSignalEmitter());
                }
            }
            if (listM123527n == null) {
                listM123527n = C41063f.m123527n();
            }
            List list2 = listM123527n;
            xk3 xk3Var = z14 ? xk3.f206181h : xk3.f206180g;
            if (fM101695g != min) {
                minLabel = m277926C(shoppingRangeTextInputField.getNumberFormat(), fM101695g);
            }
            int iM114355d = C38171b.m114355d(fM101695g);
            if (fM101694f != max) {
                maxLabel = m277926C(shoppingRangeTextInputField.getNumberFormat(), fM101694f);
            }
            C37919a.m113638d(interfaceC77835d, list2, xk3Var, 0, new ShoppingPriceRange(minLabel, iM114355d, maxLabel, C38171b.m114355d(fM101694f)), null, 20, null);
            int i18 = ((i16 >> 3) & 112) | i17 | ((i16 << 3) & 896);
            shoppingRangeTextFilterOption2 = shoppingRangeTextFilterOption;
            shoppingRangeTextInputField2 = shoppingRangeTextInputField;
            m277948p(shoppingRangeTextFilterOption2, shoppingRangeTextInputField2, onValueChanged, interfaceC77835d, z15, interfaceC3048aMo12172C, i18);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zq2.k1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88351n1.m277952t(shoppingRangeTextFilterOption2, onValueChanged, shoppingRangeTextInputField2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m277952t(ShoppingRangeTextFilterOption shoppingRangeTextFilterOption, Function1 function1, ShoppingRangeTextInputField shoppingRangeTextInputField, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m277951s(shoppingRangeTextFilterOption, function1, shoppingRangeTextInputField, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m277953u(@NotNull final ShoppingRangeTextInputField rangeTextInputField, @NotNull final Function1<? super InterfaceC5119b, Unit> onValueChanged, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(rangeTextInputField, "rangeTextInputField");
        Intrinsics.checkNotNullParameter(onValueChanged, "onValueChanged");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(572031546);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(rangeTextInputField) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onValueChanged) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(572031546, i15, -1, "com.eg.shareduicomponents.sortandfilter.ShoppingRangeTextInputField (ShoppingRangeTextInputField.kt:45)");
            }
            interfaceC3048aMo12172C.mo12271u(-848327154);
            C88399x1.m278106e(rangeTextInputField.getShoppingSortAndFilterCommonFields(), null, interfaceC3048aMo12172C, 0, 2);
            interfaceC3048aMo12172C.mo12262r();
            m277951s(rangeTextInputField.getShoppingTextInputRange().getShoppingRangeTextFilterOption(), onValueChanged, rangeTextInputField, interfaceC3048aMo12172C, ((i15 << 6) & 896) | (i15 & 112));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zq2.j1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88351n1.m277954v(rangeTextInputField, onValueChanged, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m277954v(ShoppingRangeTextInputField shoppingRangeTextInputField, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m277953u(shoppingRangeTextInputField, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m277956x(AccessibilityManager accessibilityManager, int i14, int i15, String str, Pair<String, String> pair) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(Http2.INITIAL_MAX_FRAME_SIZE);
        if (i14 != i15) {
            str = m277927D(i14, pair);
        }
        accessibilityEventObtain.getText().add(String.valueOf(str));
        accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
    }

    /* renamed from: y */
    public static final xk3 m277957y(Pair<Integer, Integer> pair, Pair<Integer, Integer> pair2, Pair<Integer, Integer> pair3) {
        return (!Intrinsics.m123810e(pair, pair2) || Intrinsics.m123810e(pair, pair3)) ? Intrinsics.m123810e(pair, pair3) ? xk3.f206181h : xk3.f206182i : xk3.f206180g;
    }

    /* renamed from: z */
    public static final String m277958z(float f14, Locale locale) {
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(locale);
        Intrinsics.m123813h(currencyInstance, "null cannot be cast to non-null type java.text.DecimalFormat");
        DecimalFormat decimalFormat = (DecimalFormat) currencyInstance;
        decimalFormat.setMaximumFractionDigits(0);
        decimalFormat.setDecimalSeparatorAlwaysShown(false);
        String str = decimalFormat.format(Float.valueOf(f14));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
