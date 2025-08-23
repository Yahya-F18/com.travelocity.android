package zb2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3073a;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.flights.shared.FlightsConstants;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.p063eg.shareduicomponents.lodging.C9324R;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import du3.C23268a;
import ef2.C24696p;
import er2.C25553i;
import jc2.C36490a;
import ju3.C38171b;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C76886c;
import kotlin.C76914j;
import kotlin.C76927m0;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import m93.C46459b;
import md3.AbstractC52077e;
import mr1.C53100i;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p307i2.C33519j;
import p396l2.C42759h;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p607t1.C71330i;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62201c;
import rz2.C66903q;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import vj0.InterfaceC77835d;
import vq1.C78228k;
import vq1.C78233p;
import vq1.ComposableSize;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;
import zb2.C87038e0;

/* compiled from: PricingCoachMark.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a_\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a?\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u0017H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001aG\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u00182\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a7\u0010!\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b!\u0010\"\u001a\u001b\u0010#\u001a\u00020\b2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0003¢\u0006\u0004\b#\u0010$\u001a\u001f\u0010(\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020&H\u0003¢\u0006\u0004\b(\u0010)\u001au\u0010.\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010*\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+2\b\b\u0002\u0010-\u001a\u00020+2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\nH\u0007¢\u0006\u0004\b.\u0010/\u001a\u0017\u00101\u001a\u00020\u00182\u0006\u00100\u001a\u00020\u0002H\u0003¢\u0006\u0004\b1\u00102\u001a\u000f\u00103\u001a\u00020\u0018H\u0003¢\u0006\u0004\b3\u00104\u001a!\u00107\u001a\u00020\u00182\u0006\u00105\u001a\u00020\u00022\b\b\u0002\u00106\u001a\u00020\u000bH\u0003¢\u0006\u0004\b7\u00108\u001a\u0017\u00109\u001a\u00020\u00182\u0006\u00105\u001a\u00020\u0002H\u0003¢\u0006\u0004\b9\u00102\u001a5\u0010;\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010-\u001a\u00020+2\u0006\u0010:\u001a\u00020\u000bH\u0003¢\u0006\u0004\b;\u0010<\u001aS\u0010>\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010=\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\nH\u0003¢\u0006\u0004\b>\u0010?\u001a\u0013\u0010A\u001a\u00020\b*\u00020@H\u0002¢\u0006\u0004\bA\u0010B\u001a\u0013\u0010C\u001a\u00020\b*\u00020@H\u0002¢\u0006\u0004\bC\u0010B\u001a)\u0010F\u001a\u00020E2\u0006\u0010D\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010*\u001a\u00020\u0002H\u0001¢\u0006\u0004\bF\u0010G\u001a\u0013\u0010H\u001a\u00020\u0002*\u0004\u0018\u00010\u0005¢\u0006\u0004\bH\u0010I¨\u0006T²\u0006\u000e\u00105\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010J\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010K\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010L\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010M\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\f\u0010N\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010\u001b\u001a\u00020\u00188\nX\u008a\u0084\u0002²\u0006\f\u0010\u001c\u001a\u00020\u00188\nX\u008a\u0084\u0002²\u0006\u000e\u0010:\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010O\u001a\u00020\u00188\nX\u008a\u0084\u0002²\u0006\f\u0010O\u001a\u00020\u00188\nX\u008a\u0084\u0002²\u0006\f\u0010P\u001a\u00020\u00188\nX\u008a\u0084\u0002²\u0006\f\u0010P\u001a\u00020\u00188\nX\u008a\u0084\u0002²\u0006\f\u0010Q\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010R\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00105\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\f\u0010S\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u00100\u001a\u00020\u00028\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "isSRP", "enableAnimation", "Lzb2/i0;", "tnlFields", "Lkotlin/Function0;", "", "onDismiss", "Lkotlin/Function1;", "", "heightCallback", "W", "(Landroidx/compose/ui/Modifier;ZZLzb2/i0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "iconContentDescription", "Landroidx/compose/ui/graphics/Color;", "closeButtonIconColor", "handleDismiss", "backgroundColor", "U", "(Ljava/lang/String;JLkotlin/jvm/functions/Function0;JLzb2/i0;Landroidx/compose/runtime/a;I)V", "Lkotlin/Pair;", "", "y0", "(Landroidx/compose/runtime/a;I)Lkotlin/Pair;", "textAlpha", "closeButtonAlpha", "P", "(Ljava/lang/String;JLkotlin/jvm/functions/Function0;FFLzb2/i0;Landroidx/compose/runtime/a;I)V", "accessibilityString", "tintColor", "M", "(Ljava/lang/String;JLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "R", "(Lzb2/i0;Landroidx/compose/runtime/a;II)V", "subTitle", "Lmd3/e;", "subTitleStyle", "j0", "(Ljava/lang/String;Lmd3/e;Landroidx/compose/runtime/a;I)V", "enableAutoDismiss", "Ld1/g;", "coachMarkOffset", "boxOffset", "A", "(Landroidx/compose/ui/Modifier;ZZLzb2/i0;Lkotlin/jvm/functions/Function0;Ld1/g;JLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "shouldAutoDismiss", "I0", "(ZLandroidx/compose/runtime/a;I)F", "K0", "(Landroidx/compose/runtime/a;I)F", "showCoachMark", "delayMillis", "M0", "(ZILandroidx/compose/runtime/a;II)F", "G0", "coachMarkHeight", "w0", "(Landroidx/compose/ui/Modifier;ZLd1/g;JILandroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "contentModifier", "B", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;ZLzb2/i0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ltz2/v;", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "(Ltz2/v;)V", "c1", "screenHeight", "Lzb2/a;", "O0", "(FZZLandroidx/compose/runtime/a;II)Lzb2/a;", "b1", "(Lzb2/i0;)Z", OTUXParamsKeys.OT_UX_HEIGHT, OTUXParamsKeys.OT_UX_WIDTH, "showText", FlightsConstants.SHOW_CLOSE_BUTTON, "isDismissed", "animatedAlpha", "scale", "onboardingEnabledAndDismissed", "coachMarkYPosition", "isInViewport", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zb2.e0 */
/* loaded from: classes19.dex */
public final class C87038e0 {

    /* compiled from: PricingCoachMark.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.pricingCoachMark.PricingCoachMarkKt$AnimatedPricingCoachMark$3$1", m123675f = "PricingCoachMark.kt", m123676l = {462}, m123677m = "invokeSuspend")
    /* renamed from: zb2.e0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f359828d;

        /* renamed from: e */
        public final /* synthetic */ AnimatedPricingCoachMarkState f359829e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f359830f;

        /* renamed from: g */
        public final /* synthetic */ Context f359831g;

        /* renamed from: h */
        public final /* synthetic */ boolean f359832h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AnimatedPricingCoachMarkState animatedPricingCoachMarkState, Function0<Unit> function0, Context context, boolean z14, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f359829e = animatedPricingCoachMarkState;
            this.f359830f = function0;
            this.f359831g = context;
            this.f359832h = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f359829e, this.f359830f, this.f359831g, this.f359832h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f359828d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (this.f359829e.getShouldAutoDismiss()) {
                    this.f359828d = 1;
                    if (C84143y0.m264760b(300L, this) == objM68194g) {
                        return objM68194g;
                    }
                }
                return Unit.f159932a;
            }
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f359829e.m273117a().invoke();
            this.f359830f.invoke();
            C87042g0 c87042g0 = C87042g0.f359895a;
            Context context = this.f359831g;
            boolean z14 = this.f359832h;
            c87042g0.m273247e(context);
            if (z14) {
                c87042g0.m273252j(context, true);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: zb2.e0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f359833d;

        /* renamed from: e */
        public /* synthetic */ Object f359834e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f359835f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f359836g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f359837h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f359838i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f359835f = interfaceC77835d;
            this.f359836g = coroutineContext;
            this.f359837h = function1;
            this.f359838i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f359835f, this.f359836g, this.f359837h, this.f359838i, continuation);
            bVar.f359834e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f359833d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f359834e;
            this.f359835f.subscribe(Reflection.m123839c(C53100i.class), interfaceC84103o0, this.f359836g, this.f359837h, this.f359838i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PricingCoachMark.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.pricingCoachMark.PricingCoachMarkKt$PricingCoachMark$5$1", m123675f = "PricingCoachMark.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zb2.e0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f359839d;

        /* renamed from: e */
        public final /* synthetic */ Context f359840e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f359840e = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f359840e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f359839d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C87042g0.f359895a.m273252j(this.f359840e, false);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PricingCoachMark.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.pricingCoachMark.PricingCoachMarkKt$PricingCoachMark$6$1", m123675f = "PricingCoachMark.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zb2.e0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f359841d;

        /* renamed from: e */
        public final /* synthetic */ Context f359842e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f359842e = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f359842e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f359841d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C24696p.f88178a.m73027c(this.f359842e);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PricingCoachMark.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zb2.e0$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f359843d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Integer, Unit> f359844e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f359845f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53434f1 f359846g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53434f1 f359847h;

        /* renamed from: i */
        public final /* synthetic */ EnumC87033c f359848i;

        /* renamed from: j */
        public final /* synthetic */ boolean f359849j;

        /* renamed from: k */
        public final /* synthetic */ Ref.LongRef f359850k;

        /* renamed from: l */
        public final /* synthetic */ String f359851l;

        /* renamed from: m */
        public final /* synthetic */ long f359852m;

        /* renamed from: n */
        public final /* synthetic */ Context f359853n;

        /* renamed from: o */
        public final /* synthetic */ boolean f359854o;

        /* renamed from: p */
        public final /* synthetic */ Function0<Unit> f359855p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC77835d f359856q;

        /* renamed from: r */
        public final /* synthetic */ PricingCoachMarkTnlFields f359857r;

        /* renamed from: s */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f359858s;

        /* compiled from: PricingCoachMark.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: zb2.e0$e$a */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
            public a(Object obj) {
                super(0, obj, C87038e0.class, "trackCoachMarkSeen", "trackCoachMarkSeen(Lcom/eg/shareduicore/providers/Tracking;)V", 1);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C87038e0.m273191d1((InterfaceC74590v) this.receiver);
            }
        }

        /* compiled from: PricingCoachMark.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: zb2.e0$e$b */
        public static final class b implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC2039q f359859d;

            public b(InterfaceC2039q interfaceC2039q) {
                this.f359859d = interfaceC2039q;
            }

            /* renamed from: a */
            public final Modifier m273239a(Modifier composedConditional, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(composedConditional, "$this$composedConditional");
                interfaceC3048a.mo12271u(-2120270335);
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-2120270335, i14, -1, "com.eg.shareduicomponents.lodging.common.pricingCoachMark.PricingCoachMark.<anonymous>.<anonymous>.<anonymous> (PricingCoachMark.kt:199)");
                }
                Modifier modifierM7352o = C1998d1.m7352o(this.f359859d.mo7548c(composedConditional, InterfaceC3070c.INSTANCE.m12808k()), C18518c.f60317a.m48215N4(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                interfaceC3048a.mo12262r();
                return modifierM7352o;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
                return m273239a(modifier, interfaceC3048a, num.intValue());
            }
        }

        /* compiled from: PricingCoachMark.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: zb2.e0$e$c */
        public static final class c implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC2039q f359860d;

            public c(InterfaceC2039q interfaceC2039q) {
                this.f359860d = interfaceC2039q;
            }

            /* renamed from: a */
            public final Modifier m273240a(Modifier composedConditional, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(composedConditional, "$this$composedConditional");
                interfaceC3048a.mo12271u(1461051168);
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1461051168, i14, -1, "com.eg.shareduicomponents.lodging.common.pricingCoachMark.PricingCoachMark.<anonymous>.<anonymous>.<anonymous> (PricingCoachMark.kt:200)");
                }
                Modifier modifierM7352o = C1998d1.m7352o(this.f359860d.mo7548c(composedConditional, InterfaceC3070c.INSTANCE.m12807j()), 0.0f, 0.0f, C18518c.f60317a.m48215N4(interfaceC3048a, C18518c.f60318b), 0.0f, 11, null);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                interfaceC3048a.mo12262r();
                return modifierM7352o;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
                return m273240a(modifier, interfaceC3048a, num.intValue());
            }
        }

        /* compiled from: PricingCoachMark.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: zb2.e0$e$d */
        public /* synthetic */ class d extends FunctionReferenceImpl implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC74590v f359861d;

            /* renamed from: e */
            public final /* synthetic */ Function0<Unit> f359862e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC77835d f359863f;

            /* renamed from: g */
            public final /* synthetic */ Context f359864g;

            /* renamed from: h */
            public final /* synthetic */ boolean f359865h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f359866i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(InterfaceC74590v interfaceC74590v, Function0<Unit> function0, InterfaceC77835d interfaceC77835d, Context context, boolean z14, InterfaceC53449i1<Boolean> interfaceC53449i1) {
                super(0, Intrinsics.Kotlin.class, "handleDismiss", "PricingCoachMark$handleDismiss(Lcom/eg/shareduicore/providers/Tracking;Lkotlin/jvm/functions/Function0;Lcom/eg/android/core/signals/SignalProvider;Landroid/content/Context;ZLandroidx/compose/runtime/MutableState;)V", 0);
                this.f359861d = interfaceC74590v;
                this.f359862e = function0;
                this.f359863f = interfaceC77835d;
                this.f359864g = context;
                this.f359865h = z14;
                this.f359866i = interfaceC53449i1;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C87038e0.m273174X(this.f359861d, this.f359862e, this.f359863f, this.f359864g, this.f359865h, this.f359866i);
            }
        }

        /* compiled from: PricingCoachMark.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: zb2.e0$e$e, reason: collision with other inner class name */
        public static final class C90370e implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC2039q f359867d;

            public C90370e(InterfaceC2039q interfaceC2039q) {
                this.f359867d = interfaceC2039q;
            }

            /* renamed from: a */
            public final Modifier m273241a(Modifier composedConditional, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(composedConditional, "$this$composedConditional");
                interfaceC3048a.mo12271u(-601324845);
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-601324845, i14, -1, "com.eg.shareduicomponents.lodging.common.pricingCoachMark.PricingCoachMark.<anonymous>.<anonymous>.<anonymous> (PricingCoachMark.kt:223)");
                }
                Modifier modifierM7352o = C1998d1.m7352o(this.f359867d.mo7548c(C3519q2.m15206a(composedConditional, "triangle_down"), InterfaceC3070c.INSTANCE.m12808k()), C18518c.f60317a.m48215N4(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                interfaceC3048a.mo12262r();
                return modifierM7352o;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
                return m273241a(modifier, interfaceC3048a, num.intValue());
            }
        }

        /* compiled from: PricingCoachMark.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: zb2.e0$e$f */
        public static final class f implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC2039q f359868d;

            public f(InterfaceC2039q interfaceC2039q) {
                this.f359868d = interfaceC2039q;
            }

            /* renamed from: a */
            public final Modifier m273242a(Modifier composedConditional, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(composedConditional, "$this$composedConditional");
                interfaceC3048a.mo12271u(301890994);
                if (C3049b.m12463J()) {
                    C3049b.m12472S(301890994, i14, -1, "com.eg.shareduicomponents.lodging.common.pricingCoachMark.PricingCoachMark.<anonymous>.<anonymous>.<anonymous> (PricingCoachMark.kt:228)");
                }
                Modifier modifierM7352o = C1998d1.m7352o(this.f359868d.mo7548c(C3519q2.m15206a(composedConditional, "right_aligned"), InterfaceC3070c.INSTANCE.m12807j()), 0.0f, 0.0f, C18518c.f60317a.m48215N4(interfaceC3048a, C18518c.f60318b), 0.0f, 11, null);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                interfaceC3048a.mo12262r();
                return modifierM7352o;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
                return m273242a(modifier, interfaceC3048a, num.intValue());
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public e(Modifier modifier, Function1<? super Integer, Unit> function1, InterfaceC74590v interfaceC74590v, InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, EnumC87033c enumC87033c, boolean z14, Ref.LongRef longRef, String str, long j14, Context context, boolean z15, Function0<Unit> function0, InterfaceC77835d interfaceC77835d, PricingCoachMarkTnlFields pricingCoachMarkTnlFields, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f359843d = modifier;
            this.f359844e = function1;
            this.f359845f = interfaceC74590v;
            this.f359846g = interfaceC53434f1;
            this.f359847h = interfaceC53434f12;
            this.f359848i = enumC87033c;
            this.f359849j = z14;
            this.f359850k = longRef;
            this.f359851l = str;
            this.f359852m = j14;
            this.f359853n = context;
            this.f359854o = z15;
            this.f359855p = function0;
            this.f359856q = interfaceC77835d;
            this.f359857r = pricingCoachMarkTnlFields;
            this.f359858s = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m273237h(Function1 function1, InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w coordinates) {
            Intrinsics.checkNotNullParameter(coordinates, "coordinates");
            C87038e0.m273181a0(interfaceC53434f1, C42769r.m134845f(coordinates.mo14052b()));
            C87038e0.m273187c0(interfaceC53434f12, C42769r.m134846g(coordinates.mo14052b()));
            function1.invoke(Integer.valueOf(C87038e0.m273178Z(interfaceC53434f1)));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m273238g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            PricingCoachMarkTnlFields pricingCoachMarkTnlFields;
            String str;
            long j14;
            InterfaceC77835d interfaceC77835d;
            boolean z14;
            Function0<Unit> function0;
            Object obj;
            boolean z15;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-894332700, i14, -1, "com.eg.shareduicomponents.lodging.common.pricingCoachMark.PricingCoachMark.<anonymous> (PricingCoachMark.kt:179)");
            }
            Modifier modifier = this.f359843d;
            interfaceC3048a.mo12271u(-2147327695);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f359844e);
            final Function1<Integer, Unit> function1 = this.f359844e;
            final InterfaceC53434f1 interfaceC53434f1 = this.f359846g;
            final InterfaceC53434f1 interfaceC53434f12 = this.f359847h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: zb2.f0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C87038e0.e.m273237h(function1, interfaceC53434f1, interfaceC53434f12, (InterfaceC3348w) obj2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifier, (Function1) objMo12199O);
            Object obj2 = this.f359845f;
            interfaceC3048a.mo12271u(-2147316968);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(obj2);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new a(obj2);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(modifierM14150a, "price_coach_mark", new ComposableSize(C87038e0.m273178Z(this.f359846g), C87038e0.m273184b0(this.f359847h)), false, false, true, null, (Function0) ((KFunction) objMo12199O2), 40, null);
            EnumC87033c enumC87033c = this.f359848i;
            boolean z16 = this.f359849j;
            Ref.LongRef longRef = this.f359850k;
            String str2 = this.f359851l;
            long j15 = this.f359852m;
            InterfaceC74590v interfaceC74590v = this.f359845f;
            Context context = this.f359853n;
            boolean z17 = this.f359854o;
            Function0<Unit> function02 = this.f359855p;
            InterfaceC77835d interfaceC77835d2 = this.f359856q;
            PricingCoachMarkTnlFields pricingCoachMarkTnlFields2 = this.f359857r;
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f359858s;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM245735z);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a.mo12271u(1011780931);
            if (enumC87033c.m273124b()) {
                pricingCoachMarkTnlFields = pricingCoachMarkTnlFields2;
                str = str2;
                j14 = j15;
                interfaceC77835d = interfaceC77835d2;
                function0 = function02;
                obj = null;
                z15 = false;
                C25553i.m75819o(C3519q2.m15206a(C2066z0.m7644e(C78228k.m245699b(Modifier.INSTANCE, enumC87033c == EnumC87033c.f359815d, new b(c2044s), new c(c2044s)), 0.0f, C42759h.m134762p(1), 1, null), "triangle_up"), false, z16, Color.m13116j(longRef.f160327d), interfaceC3048a, 0, 2);
                z14 = z16;
            } else {
                pricingCoachMarkTnlFields = pricingCoachMarkTnlFields2;
                str = str2;
                j14 = j15;
                interfaceC77835d = interfaceC77835d2;
                z14 = z16;
                function0 = function02;
                obj = null;
                z15 = false;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1011809226);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(interfaceC74590v) | interfaceC3048a.mo12203Q(context) | interfaceC3048a.mo12274v(z17) | interfaceC3048a.mo12268t(function0) | interfaceC3048a.mo12203Q(interfaceC77835d);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                Object dVar = new d(interfaceC74590v, function0, interfaceC77835d, context, z17, interfaceC53449i1);
                interfaceC3048a.mo12187I(dVar);
                objMo12199O3 = dVar;
            }
            interfaceC3048a.mo12262r();
            C87038e0.m273168U(str, j14, (Function0) ((KFunction) objMo12199O3), longRef.f160327d, pricingCoachMarkTnlFields, interfaceC3048a, 0);
            interfaceC3048a.mo12271u(1011814527);
            if (enumC87033c.m273125i()) {
                C25553i.m75819o(C2066z0.m7644e(C78228k.m245699b(Modifier.INSTANCE, enumC87033c == EnumC87033c.f359817f ? true : z15, new C90370e(c2044s), new f(c2044s)), 0.0f, C42759h.m134762p(-1), 1, obj), true, z14, Color.m13116j(longRef.f160327d), interfaceC3048a, 48, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m273238g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PricingCoachMark.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.pricingCoachMark.PricingCoachMarkKt$rememberAnimatedCoachMarkVisibility$1$1", m123675f = "PricingCoachMark.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zb2.e0$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f359869d;

        /* renamed from: e */
        public /* synthetic */ Object f359870e;

        /* renamed from: f */
        public final /* synthetic */ boolean f359871f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f359872g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f359873h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f359874i;

        /* compiled from: PricingCoachMark.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.pricingCoachMark.PricingCoachMarkKt$rememberAnimatedCoachMarkVisibility$1$1$1", m123675f = "PricingCoachMark.kt", m123676l = {292, 294}, m123677m = "invokeSuspend")
        /* renamed from: zb2.e0$f$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f359875d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f359876e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f359877f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f359876e = interfaceC53449i1;
                this.f359877f = interfaceC53449i12;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f359876e, this.f359877f, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0039, code lost:
            
                if (xv3.C84143y0.m264760b(300, r6) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r6.f359875d
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1e
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    kotlin.ResultKt.m122984b(r7)
                    goto L3c
                L12:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L1a:
                    kotlin.ResultKt.m122984b(r7)
                    goto L2c
                L1e:
                    kotlin.ResultKt.m122984b(r7)
                    r6.f359875d = r3
                    r4 = 400(0x190, double:1.976E-321)
                    java.lang.Object r7 = xv3.C84143y0.m264760b(r4, r6)
                    if (r7 != r0) goto L2c
                    goto L3b
                L2c:
                    n0.i1<java.lang.Boolean> r7 = r6.f359876e
                    zb2.C87038e0.m273217q0(r7, r3)
                    r6.f359875d = r2
                    r1 = 300(0x12c, double:1.48E-321)
                    java.lang.Object r7 = xv3.C84143y0.m264760b(r1, r6)
                    if (r7 != r0) goto L3c
                L3b:
                    return r0
                L3c:
                    n0.i1<java.lang.Boolean> r6 = r6.f359877f
                    zb2.C87038e0.m273219r0(r6, r3)
                    kotlin.Unit r6 = kotlin.Unit.f159932a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: zb2.C87038e0.f.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z14, InterfaceC53426d3<Boolean> interfaceC53426d3, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f359871f = z14;
            this.f359872g = interfaceC53426d3;
            this.f359873h = interfaceC53449i1;
            this.f359874i = interfaceC53449i12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.f359871f, this.f359872g, this.f359873h, this.f359874i, continuation);
            fVar.f359870e = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f359869d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f359870e;
            if (!this.f359871f || C87038e0.m273135D0(this.f359872g)) {
                C84086k.m264625d(interfaceC84103o0, null, null, new a(this.f359873h, this.f359874i, null), 3, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PricingCoachMark.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.pricingCoachMark.PricingCoachMarkKt$rememberCoachMarkState$1$1", m123675f = "PricingCoachMark.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zb2.e0$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f359878d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f359879e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f359880f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC53426d3<Boolean> interfaceC53426d3, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f359879e = interfaceC53426d3;
            this.f359880f = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f359879e, this.f359880f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f359878d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (C87038e0.m273173W0(this.f359879e)) {
                C87038e0.m273169U0(this.f359880f, true);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:200:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0115  */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m273128A(androidx.compose.p019ui.Modifier r48, boolean r49, boolean r50, zb2.PricingCoachMarkTnlFields r51, kotlin.jvm.functions.Function0<kotlin.Unit> r52, p165d1.C21061g r53, long r54, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r56, androidx.compose.runtime.InterfaceC3048a r57, final int r58, final int r59) {
        /*
            Method dump skipped, instructions count: 1085
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zb2.C87038e0.m273128A(androidx.compose.ui.Modifier, boolean, boolean, zb2.i0, kotlin.jvm.functions.Function0, d1.g, long, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: A0 */
    public static final void m273129A0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: B */
    public static final void m273130B(final Modifier modifier, final Modifier modifier2, final boolean z14, final PricingCoachMarkTnlFields pricingCoachMarkTnlFields, final Function0<Unit> function0, final Function1<? super Integer, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        PricingCoachMarkTnlFields pricingCoachMarkTnlFields2;
        Function1<? super Integer, Unit> function12;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1668508285);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            pricingCoachMarkTnlFields2 = pricingCoachMarkTnlFields;
            i15 |= interfaceC3048aMo12172C.mo12268t(pricingCoachMarkTnlFields2) ? 2048 : 1024;
        } else {
            pricingCoachMarkTnlFields2 = pricingCoachMarkTnlFields;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 16384 : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            function12 = function1;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 131072 : 65536;
        } else {
            function12 = function1;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1668508285, i15, -1, "com.eg.shareduicomponents.lodging.common.pricingCoachMark.AnimatedPricingCoachMarkContent (PricingCoachMark.kt:592)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-922750558);
                InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12811n(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
                Modifier modifierM7352o = C1998d1.m7352o(C2024l.f10204a.mo7508d(modifier2, companion.m12811n()), 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null);
                interfaceC3048aMo12172C.mo12271u(-1833209461);
                boolean z15 = (i15 & 57344) == 16384;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: zb2.g
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C87038e0.m273132C(function0);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                m273172W(modifierM7352o, true, true, pricingCoachMarkTnlFields2, (Function0) objMo12199O, function12, interfaceC3048aMo12172C, (i15 & 7168) | 432 | (i15 & 458752), 0);
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-922207097);
                interfaceC3048aMo12172C.mo12271u(-999575228);
                boolean z16 = (i15 & 57344) == 16384;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z16 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: zb2.h
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C87038e0.m273134D(function0);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                m273172W(modifier2, false, false, pricingCoachMarkTnlFields, (Function0) objMo12199O2, function1, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | 48 | (i15 & 7168) | (i15 & 458752), 4);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zb2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87038e0.m273136E(modifier, modifier2, z14, pricingCoachMarkTnlFields, function0, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B0 */
    public static final boolean m273131B0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: C */
    public static final Unit m273132C(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: C0 */
    public static final void m273133C0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: D */
    public static final Unit m273134D(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: D0 */
    public static final boolean m273135D0(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: E */
    public static final Unit m273136E(Modifier modifier, Modifier modifier2, boolean z14, PricingCoachMarkTnlFields pricingCoachMarkTnlFields, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m273130B(modifier, modifier2, z14, pricingCoachMarkTnlFields, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E0 */
    public static final float m273137E0(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* renamed from: F */
    public static final Unit m273138F() {
        return Unit.f159932a;
    }

    /* renamed from: F0 */
    public static final float m273139F0(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* renamed from: G */
    public static final Unit m273140G(int i14) {
        return Unit.f159932a;
    }

    /* renamed from: G0 */
    public static final float m273141G0(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-614374585);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-614374585, i14, -1, "com.eg.shareduicomponents.lodging.common.pricingCoachMark.rememberCoachMarkAnimation (PricingCoachMark.kt:550)");
        }
        float fM273143H0 = m273143H0(C76886c.m240890d(z14 ? 1.0f : 0.0f, C76914j.m240974n(600, 0, C76927m0.m241042d(), 2, null), 0.0f, "Scale Animation", null, interfaceC3048a, 3072, 20));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM273143H0;
    }

    /* renamed from: H */
    public static final int m273142H(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: H0 */
    public static final float m273143H0(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* renamed from: I */
    public static final void m273144I(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: I0 */
    public static final float m273145I0(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-2104076046);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2104076046, i14, -1, "com.eg.shareduicomponents.lodging.common.pricingCoachMark.rememberCoachMarkAutoFadeAnimation (PricingCoachMark.kt:520)");
        }
        float fM273147J0 = m273147J0(C76886c.m240890d(z14 ? 0.0f : 1.0f, C76914j.m240974n(300, 0, C76927m0.m241042d(), 2, null), 0.0f, "Coachmark Alpha Animation", null, interfaceC3048a, 3072, 20));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM273147J0;
    }

    /* renamed from: J */
    public static final Unit m273146J(AnimatedPricingCoachMarkState animatedPricingCoachMarkState, InterfaceC42755d interfaceC42755d, InterfaceC3348w coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        animatedPricingCoachMarkState.m273120d().invoke(Integer.valueOf((int) C21061g.m61897n(C3350x.m14162g(coordinates))));
        return Unit.f159932a;
    }

    /* renamed from: J0 */
    public static final float m273147J0(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* renamed from: K */
    public static final Unit m273148K(Function1 function1, InterfaceC53434f1 interfaceC53434f1, int i14) {
        m273144I(interfaceC53434f1, i14);
        function1.invoke(Integer.valueOf(i14));
        return Unit.f159932a;
    }

    /* renamed from: K0 */
    public static final float m273149K0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-2021820050);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2021820050, i14, -1, "com.eg.shareduicomponents.lodging.common.pricingCoachMark.rememberCoachMarkFadeInAnimation (PricingCoachMark.kt:530)");
        }
        float fM273151L0 = m273151L0(C76886c.m240890d(1.0f, C76914j.m240974n(300, 0, C46459b.f186405a.m146331b(interfaceC3048a, C46459b.f186406b), 2, null), 0.0f, "Coachmark Alpha Animation", null, interfaceC3048a, 3078, 20));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM273151L0;
    }

    /* renamed from: L */
    public static final Unit m273150L(Modifier modifier, boolean z14, boolean z15, PricingCoachMarkTnlFields pricingCoachMarkTnlFields, Function0 function0, C21061g c21061g, long j14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m273128A(modifier, z14, z15, pricingCoachMarkTnlFields, function0, c21061g, j14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: L0 */
    public static final float m273151L0(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m273152M(final java.lang.String r21, final long r22, final kotlin.jvm.functions.Function0<kotlin.Unit> r24, androidx.compose.p019ui.Modifier r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zb2.C87038e0.m273152M(java.lang.String, long, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: M0 */
    public static final float m273153M0(boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        interfaceC3048a.mo12271u(1293168342);
        if ((i16 & 2) != 0) {
            i14 = 0;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1293168342, i15, -1, "com.eg.shareduicomponents.lodging.common.pricingCoachMark.rememberCoachMarkScaleAnimation (PricingCoachMark.kt:540)");
        }
        float fM273155N0 = m273155N0(C76886c.m240890d(z14 ? 1.0f : 0.0f, C76914j.m240973m(300, i14, C46459b.f186405a.m146331b(interfaceC3048a, C46459b.f186406b)), 0.0f, "Scale Animation", null, interfaceC3048a, 3072, 20));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM273155N0;
    }

    /* renamed from: N */
    public static final Unit m273154N(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: N0 */
    public static final float m273155N0(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* renamed from: O */
    public static final Unit m273156O(String str, long j14, Function0 function0, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m273152M(str, j14, function0, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @SuppressLint({"UnrememberedMutableState"})
    @NotNull
    /* renamed from: O0 */
    public static final AnimatedPricingCoachMarkState m273157O0(final float f14, boolean z14, final boolean z15, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-637029091);
        if ((i15 & 4) != 0) {
            z15 = false;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-637029091, i14, -1, "com.eg.shareduicomponents.lodging.common.pricingCoachMark.rememberCoachMarkState (PricingCoachMark.kt:719)");
        }
        AbstractC74583o abstractC74583o = (AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M());
        final boolean zBooleanValue = ((Boolean) C53493s2.m167615b(C24696p.f88178a.m73028d(), null, interfaceC3048a, 0, 1).getValue()).booleanValue();
        final boolean zM109002F = C36490a.m109002F(abstractC74583o);
        interfaceC3048a.mo12271u(-1734215615);
        boolean zMo12274v = interfaceC3048a.mo12274v(zM109002F) | interfaceC3048a.mo12274v(zBooleanValue);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12274v || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: zb2.k
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(C87038e0.m273159P0(zM109002F, zBooleanValue));
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        InterfaceC53426d3 interfaceC53426d3M167617d = C53493s2.m167617d((Function0) objMo12199O);
        interfaceC3048a.mo12271u(-1734213135);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = C53513x2.m167685f(0, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-1734211339);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (objMo12199O3 == companion.m12453a()) {
            objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O3;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-1734209307);
        Object objMo12199O4 = interfaceC3048a.mo12199O();
        if (objMo12199O4 == companion.m12453a()) {
            objMo12199O4 = C53493s2.m167617d(new Function0() { // from class: zb2.l
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(C87038e0.m273171V0(f14, interfaceC53449i1));
                }
            });
            interfaceC3048a.mo12187I(objMo12199O4);
        }
        InterfaceC53426d3 interfaceC53426d3 = (InterfaceC53426d3) objMo12199O4;
        interfaceC3048a.mo12262r();
        final float f15 = f14 * (z14 ? 0.25f : 0.12f);
        interfaceC3048a.mo12271u(-1734193178);
        Object objMo12199O5 = interfaceC3048a.mo12199O();
        if (objMo12199O5 == companion.m12453a()) {
            objMo12199O5 = C53493s2.m167617d(new Function0() { // from class: zb2.m
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(C87038e0.m273175X0(z15, f15, interfaceC53449i1, interfaceC53449i12));
                }
            });
            interfaceC3048a.mo12187I(objMo12199O5);
        }
        InterfaceC53426d3 interfaceC53426d32 = (InterfaceC53426d3) objMo12199O5;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-1734186271);
        if (m273161Q0(interfaceC53426d3M167617d)) {
            Boolean boolValueOf = Boolean.valueOf(m273173W0(interfaceC53426d3));
            interfaceC3048a.mo12271u(-1734183983);
            Object objMo12199O6 = interfaceC3048a.mo12199O();
            if (objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new g(interfaceC53426d3, interfaceC53449i12, null);
                interfaceC3048a.mo12187I(objMo12199O6);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(boolValueOf, (Function2) objMo12199O6, interfaceC3048a, 0);
        }
        interfaceC3048a.mo12262r();
        boolean zM273167T0 = m273167T0(interfaceC53449i12);
        boolean zM273177Y0 = m273177Y0(interfaceC53426d32);
        int iM273163R0 = m273163R0(interfaceC53449i1);
        interfaceC3048a.mo12271u(-1734174286);
        Object objMo12199O7 = interfaceC3048a.mo12199O();
        if (objMo12199O7 == companion.m12453a()) {
            objMo12199O7 = new Function1() { // from class: zb2.n
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C87038e0.m273179Z0(interfaceC53449i1, ((Integer) obj).intValue());
                }
            };
            interfaceC3048a.mo12187I(objMo12199O7);
        }
        Function1 function1 = (Function1) objMo12199O7;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-1734172660);
        Object objMo12199O8 = interfaceC3048a.mo12199O();
        if (objMo12199O8 == companion.m12453a()) {
            objMo12199O8 = new Function0() { // from class: zb2.o
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C87038e0.m273182a1(interfaceC53449i12);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O8);
        }
        interfaceC3048a.mo12262r();
        AnimatedPricingCoachMarkState animatedPricingCoachMarkState = new AnimatedPricingCoachMarkState(zM273167T0, zM273177Y0, iM273163R0, function1, (Function0) objMo12199O8);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return animatedPricingCoachMarkState;
    }

    /* renamed from: P */
    public static final void m273158P(@NotNull final String iconContentDescription, final long j14, @NotNull final Function0<Unit> handleDismiss, final float f14, final float f15, final PricingCoachMarkTnlFields pricingCoachMarkTnlFields, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(iconContentDescription, "iconContentDescription");
        Intrinsics.checkNotNullParameter(handleDismiss, "handleDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1430462945);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(iconContentDescription) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(handleDismiss) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f15) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(pricingCoachMarkTnlFields) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1430462945, i15, -1, "com.eg.shareduicomponents.lodging.common.pricingCoachMark.CoachMarkContent (PricingCoachMark.kt:322)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(modifierM7573h, c18518c.m48143E4(interfaceC3048aMo12172C, i16));
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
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
            Modifier modifierMo7508d = c2024l.mo7508d(C3073a.m12816a(companion, f14), companion2.m12805h());
            InterfaceC3070c.c cVarM12806i = companion2.m12806i();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7508d);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            String url = pricingCoachMarkTnlFields != null ? pricingCoachMarkTnlFields.getUrl() : null;
            if (url == null) {
                url = "";
            }
            C18399a0.m45666b(new AbstractC62206h.Remote(url, false, null, false, 14, null), C3519q2.m15206a(companion, "pictogram"), null, new AbstractC62205g.SizeValue(c18518c.m48299Y1(interfaceC3048aMo12172C, i16), c18518c.m48299Y1(interfaceC3048aMo12172C, i16), null), null, null, EnumC62201c.f247586d, 0, false, null, null, null, null, interfaceC3048aMo12172C, 1572912, 0, 8116);
            Modifier modifierM7352o = C1998d1.m7352o(c2038p1.mo7511a(C2043r1.m7559C(companion, 0.0f, C42759h.m134762p(225), 1, null), 1.0f, false), 0.0f, 0.0f, C42759h.m134762p(12), 0.0f, 11, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            m273162R(pricingCoachMarkTnlFields, interfaceC3048aMo12172C, (i15 >> 15) & 14, 0);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            m273152M(iconContentDescription, j14, handleDismiss, C3073a.m12816a(c2024l.mo7508d(companion, companion2.m12811n()), f15), interfaceC3048aMo12172C, i15 & 1022, 0);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zb2.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87038e0.m273160Q(iconContentDescription, j14, handleDismiss, f14, f15, pricingCoachMarkTnlFields, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: P0 */
    public static final boolean m273159P0(boolean z14, boolean z15) {
        return !z14 || z15;
    }

    /* renamed from: Q */
    public static final Unit m273160Q(String str, long j14, Function0 function0, float f14, float f15, PricingCoachMarkTnlFields pricingCoachMarkTnlFields, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m273158P(str, j14, function0, f14, f15, pricingCoachMarkTnlFields, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Q0 */
    public static final boolean m273161Q0(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: R */
    public static final void m273162R(final PricingCoachMarkTnlFields pricingCoachMarkTnlFields, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-461991105);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(pricingCoachMarkTnlFields) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                pricingCoachMarkTnlFields = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-461991105, i16, -1, "com.eg.shareduicomponents.lodging.common.pricingCoachMark.CoachMarkHeadingSubtitleContent (PricingCoachMark.kt:395)");
            }
            String text = pricingCoachMarkTnlFields != null ? pricingCoachMarkTnlFields.getText() : null;
            if (text == null) {
                text = "";
            }
            final String strM223057b = C71330i.m223057b(C9324R.string.pricing_coach_mark_body_content_description, interfaceC3048aMo12172C, 0);
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            float fM48380i4 = c18518c.m48380i4(interfaceC3048aMo12172C, i18);
            float fM48380i42 = c18518c.m48380i4(interfaceC3048aMo12172C, i18);
            AbstractC52077e.p pVar = AbstractC52077e.p.f208300b;
            Modifier modifierM7351n = C1998d1.m7351n(Modifier.INSTANCE, c18518c.m48183J4(interfaceC3048aMo12172C, i18), fM48380i4, c18518c.m48183J4(interfaceC3048aMo12172C, i18), fM48380i42);
            interfaceC3048aMo12172C.mo12271u(-1660018330);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(strM223057b);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: zb2.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C87038e0.m273164S(strM223057b, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM7351n, (Function1) objMo12199O);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241495c);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            m273203j0(text, pVar, interfaceC3048aMo12172C, AbstractC52077e.p.f208309k << 3);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zb2.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87038e0.m273166T(pricingCoachMarkTnlFields, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R0 */
    public static final int m273163R0(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: S */
    public static final Unit m273164S(String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str);
        C77035t.m241666u0(clearAndSetSemantics, "text_body");
        return Unit.f159932a;
    }

    /* renamed from: S0 */
    public static final void m273165S0(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: T */
    public static final Unit m273166T(PricingCoachMarkTnlFields pricingCoachMarkTnlFields, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m273162R(pricingCoachMarkTnlFields, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: T0 */
    public static final boolean m273167T0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: U */
    public static final void m273168U(@NotNull final String iconContentDescription, final long j14, @NotNull final Function0<Unit> handleDismiss, final long j15, final PricingCoachMarkTnlFields pricingCoachMarkTnlFields, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        long j16;
        PricingCoachMarkTnlFields pricingCoachMarkTnlFields2;
        Float fValueOf = Float.valueOf(1.0f);
        Intrinsics.checkNotNullParameter(iconContentDescription, "iconContentDescription");
        Intrinsics.checkNotNullParameter(handleDismiss, "handleDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2123437671);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(iconContentDescription) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            j16 = j14;
            i15 |= interfaceC3048aMo12172C.mo12286z(j16) ? 32 : 16;
        } else {
            j16 = j14;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(handleDismiss) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j15) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            pricingCoachMarkTnlFields2 = pricingCoachMarkTnlFields;
            i15 |= interfaceC3048aMo12172C.mo12268t(pricingCoachMarkTnlFields2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            pricingCoachMarkTnlFields2 = pricingCoachMarkTnlFields;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2123437671, i15, -1, "com.eg.shareduicomponents.lodging.common.pricingCoachMark.CoachMarkSlimVariant (PricingCoachMark.kt:250)");
            }
            boolean zM109010g = C36490a.m109010g((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()));
            interfaceC3048aMo12172C.mo12271u(1629396722);
            Pair<Float, Float> pairM273233y0 = zM109010g ? m273233y0(interfaceC3048aMo12172C, 0) : TuplesKt.m122991a(fValueOf, fValueOf);
            interfaceC3048aMo12172C.mo12262r();
            float fFloatValue = pairM273233y0.m122967a().floatValue();
            float fFloatValue2 = pairM273233y0.m122968b().floatValue();
            Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7572g(C2043r1.m7583r(C3080h.m12843a(Modifier.INSTANCE, C2329e.m8720d(C18518c.f60317a.m48215N4(interfaceC3048aMo12172C, C18518c.f60318b))), 0.0f, 0.0f, C42759h.m134762p(265), 0.0f, 11, null), 0.75f), j15, null, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6778d);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            m273158P(iconContentDescription, j16, handleDismiss, fFloatValue, fFloatValue2, pricingCoachMarkTnlFields2, interfaceC3048aMo12172C, (i15 & 1022) | ((i15 << 3) & 458752));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zb2.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87038e0.m273170V(iconContentDescription, j14, handleDismiss, j15, pricingCoachMarkTnlFields, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: U0 */
    public static final void m273169U0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: V */
    public static final Unit m273170V(String str, long j14, Function0 function0, long j15, PricingCoachMarkTnlFields pricingCoachMarkTnlFields, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m273168U(str, j14, function0, j15, pricingCoachMarkTnlFields, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: V0 */
    public static final boolean m273171V0(float f14, InterfaceC53449i1 interfaceC53449i1) {
        double d14 = f14;
        int i14 = (int) (0.2d * d14);
        int i15 = (int) (d14 * 0.9d);
        int iM273163R0 = m273163R0(interfaceC53449i1);
        return i14 <= iM273163R0 && iM273163R0 <= i15;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x013b  */
    /* renamed from: W */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m273172W(androidx.compose.p019ui.Modifier r152, boolean r153, boolean r154, zb2.PricingCoachMarkTnlFields r155, kotlin.jvm.functions.Function0<kotlin.Unit> r156, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r157, androidx.compose.runtime.InterfaceC3048a r158, final int r159, final int r160) {
        /*
            Method dump skipped, instructions count: 973
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zb2.C87038e0.m273172W(androidx.compose.ui.Modifier, boolean, boolean, zb2.i0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: W0 */
    public static final boolean m273173W0(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: X */
    public static final void m273174X(InterfaceC74590v interfaceC74590v, Function0<Unit> function0, InterfaceC77835d interfaceC77835d, Context context, boolean z14, InterfaceC53449i1<Boolean> interfaceC53449i1) {
        m273188c1(interfaceC74590v);
        C87042g0 c87042g0 = C87042g0.f359895a;
        c87042g0.m273247e(context);
        if (z14) {
            c87042g0.m273252j(context, true);
        }
        m273197g0(interfaceC53449i1, false);
        function0.invoke();
        interfaceC77835d.publish(C53100i.f212945a);
    }

    /* renamed from: X0 */
    public static final boolean m273175X0(boolean z14, float f14, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
        return z14 && ((float) m273163R0(interfaceC53449i1)) <= f14 && m273167T0(interfaceC53449i12);
    }

    /* renamed from: Y */
    public static final Unit m273176Y() {
        return Unit.f159932a;
    }

    /* renamed from: Y0 */
    public static final boolean m273177Y0(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: Z */
    public static final int m273178Z(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: Z0 */
    public static final Unit m273179Z0(InterfaceC53449i1 interfaceC53449i1, int i14) {
        m273165S0(interfaceC53449i1, i14);
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final void m273181a0(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: a1 */
    public static final Unit m273182a1(InterfaceC53449i1 interfaceC53449i1) {
        m273169U0(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final int m273184b0(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: b1 */
    public static final boolean m273185b1(PricingCoachMarkTnlFields pricingCoachMarkTnlFields) {
        if (pricingCoachMarkTnlFields != null) {
            return pricingCoachMarkTnlFields.getText() == null && pricingCoachMarkTnlFields.getUrl() == null;
        }
        return true;
    }

    /* renamed from: c0 */
    public static final void m273187c0(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: c1 */
    public static final void m273188c1(InterfaceC74590v interfaceC74590v) {
        InterfaceC74590v.a.m234672f(interfaceC74590v, "HOT.SR.Cali_coachmark.CLOSED", "Close Cali price coach mark", "click", null, 8, null);
    }

    /* renamed from: d0 */
    public static final Unit m273190d0(Modifier modifier, boolean z14, boolean z15, PricingCoachMarkTnlFields pricingCoachMarkTnlFields, Function0 function0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m273172W(modifier, z14, z15, pricingCoachMarkTnlFields, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: d1 */
    public static final void m273191d1(InterfaceC74590v interfaceC74590v) {
        InterfaceC74590v.a.m234672f(interfaceC74590v, "HOT.SR.Cali_coachmark.DISPLAYED", "Display Cali price coach mark", "impression", null, 8, null);
    }

    /* renamed from: e0 */
    public static final Unit m273193e0(int i14) {
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final boolean m273195f0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: g0 */
    public static final void m273197g0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: h0 */
    public static final Unit m273199h0(InterfaceC53449i1 interfaceC53449i1, C53100i it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m273197g0(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final Unit m273201i0(Modifier modifier, boolean z14, boolean z15, PricingCoachMarkTnlFields pricingCoachMarkTnlFields, Function0 function0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m273172W(modifier, z14, z15, pricingCoachMarkTnlFields, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final void m273203j0(String str, AbstractC52077e abstractC52077e, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final String str2;
        final AbstractC52077e abstractC52077e2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(527239663);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC52077e) : interfaceC3048aMo12172C.mo12203Q(abstractC52077e) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
            abstractC52077e2 = abstractC52077e;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(527239663, i15, -1, "com.eg.shareduicomponents.lodging.common.pricingCoachMark.PricingCoachMarkSubtitleText (PricingCoachMark.kt:430)");
            }
            str2 = str;
            abstractC52077e2 = abstractC52077e;
            C18400a1.m45686b(str2, abstractC52077e2, C3519q2.m15206a(Modifier.INSTANCE, NotificationMessage.NOTIF_KEY_SUB_TITLE), null, false, null, null, C33519j.INSTANCE.m99530f(), interfaceC3048aMo12172C, (i15 & 14) | 384 | (AbstractC52077e.f208154a << 3) | (i15 & 112), Constants.SWIPE_MIN_DISTANCE);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zb2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87038e0.m273205k0(str2, abstractC52077e2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k0 */
    public static final Unit m273205k0(String str, AbstractC52077e abstractC52077e, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m273203j0(str, abstractC52077e, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w0 */
    public static final Modifier m273229w0(Modifier modifier, boolean z14, final C21061g c21061g, final long j14, final int i14, InterfaceC3048a interfaceC3048a, int i15) {
        interfaceC3048a.mo12271u(-2084531918);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2084531918, i15, -1, "com.eg.shareduicomponents.lodging.common.pricingCoachMark.calculateCoachMarkOffset (PricingCoachMark.kt:565)");
        }
        final boolean zM109015l = C36490a.m109015l((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M()));
        if (!z14) {
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(1593386602);
            boolean zMo12274v = ((((i15 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(c21061g)) || (i15 & 384) == 256) | interfaceC3048a.mo12274v(zM109015l) | ((((i15 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12286z(j14)) || (i15 & 3072) == 2048) | ((((57344 & i15) ^ 24576) > 16384 && interfaceC3048a.mo12283y(i14)) || (i15 & 24576) == 16384);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12274v || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                final float f14 = 0.5f;
                Function1 function1 = new Function1() { // from class: zb2.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C87038e0.m273231x0(c21061g, zM109015l, f14, j14, i14, (InterfaceC42755d) obj);
                    }
                };
                interfaceC3048a.mo12187I(function1);
                objMo12199O = function1;
            }
            interfaceC3048a.mo12262r();
            modifier = modifier.then(C2066z0.m7642c(companion, (Function1) objMo12199O));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifier;
    }

    /* renamed from: x0 */
    public static final C42765n m273231x0(C21061g c21061g, boolean z14, float f14, long j14, int i14, InterfaceC42755d offset) {
        long jM134818a;
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        if (c21061g != null) {
            long packedValue = c21061g.getPackedValue();
            jM134818a = C42766o.m134819a(z14 ? C38171b.m114355d(C21061g.m61896m(packedValue) * f14) : C38171b.m114355d(C21061g.m61896m(packedValue)), C38171b.m114355d((C21061g.m61897n(packedValue) - C21061g.m61897n(j14)) - i14));
        } else {
            jM134818a = C42765n.INSTANCE.m134818a();
        }
        return C42765n.m134802b(jM134818a);
    }

    /* renamed from: y0 */
    public static final Pair<Float, Float> m273233y0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(307642684);
        if (C3049b.m12463J()) {
            C3049b.m12472S(307642684, i14, -1, "com.eg.shareduicomponents.lodging.common.pricingCoachMark.rememberAnimatedCoachMarkVisibility (PricingCoachMark.kt:279)");
        }
        interfaceC3048a.mo12271u(1205647087);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1205649071);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
        interfaceC3048a.mo12262r();
        boolean zM109002F = C36490a.m109002F((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M()));
        InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(C24696p.f88178a.m73028d(), null, interfaceC3048a, 0, 1);
        Unit unit = Unit.f159932a;
        Boolean boolValueOf = Boolean.valueOf(m273135D0(interfaceC53426d3M167615b));
        interfaceC3048a.mo12271u(1205659003);
        boolean zMo12274v = interfaceC3048a.mo12274v(zM109002F) | interfaceC3048a.mo12268t(interfaceC53426d3M167615b);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12274v || objMo12199O3 == companion.m12453a()) {
            Object fVar = new f(zM109002F, interfaceC53426d3M167615b, interfaceC53449i1, interfaceC53449i12, null);
            interfaceC3048a.mo12187I(fVar);
            objMo12199O3 = fVar;
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167426f(unit, boolValueOf, (Function2) objMo12199O3, interfaceC3048a, 6);
        Pair<Float, Float> pairM122991a = TuplesKt.m122991a(Float.valueOf(m273137E0(C76886c.m240890d(m273235z0(interfaceC53449i1) ? 1.0f : 0.0f, C76914j.m240973m(200, 100, C76927m0.m241042d()), 0.0f, "Text Fade Animation", null, interfaceC3048a, 3072, 20))), Float.valueOf(m273139F0(C76886c.m240890d(m273131B0(interfaceC53449i12) ? 1.0f : 0.0f, C76914j.m240973m(200, 200, C76927m0.m241042d()), 0.0f, "Close Button Fade Animation", null, interfaceC3048a, 3072, 20))));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return pairM122991a;
    }

    /* renamed from: z0 */
    public static final boolean m273235z0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }
}
