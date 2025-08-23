package it2;

import a03.C0083j;
import android.content.res.Configuration;
import androidx.compose.foundation.C1965l;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.foundation.lazy.InterfaceC2135l;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3213q;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import db3.C21575f;
import db3.C21584o;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import jt2.C37989a;
import kb2.TripsSaveItemVM;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.C20502s;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21067m;
import p226f1.InterfaceC26244f;
import p396l2.C42759h;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import p659v1.InterfaceC77038w;
import rz2.C66903q;
import s30.TripsCoachmark;
import s72.C68042r;
import tz2.InterfaceC74590v;
import u40.SharedUIAndroid_MarkTripsCoachMarkAsSeenMutation;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv2.C84037a;
import xv3.InterfaceC84103o0;

/* compiled from: TripsCoachMark.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u001aG\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a=\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001d\u001a%\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001f\u001a!\u0010\"\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010!\u001a\u0004\u0018\u00010 H\u0007¢\u0006\u0004\b\"\u0010#\u001aM\u0010-\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$2\u0006\u0010'\u001a\u00020$2\u0006\u0010(\u001a\u00020$2\u0006\u0010)\u001a\u00020\u00182\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.\u001a\u001f\u00101\u001a\u00020\u00072\u0006\u00100\u001a\u00020/2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b1\u00102\u001a\u0017\u00105\u001a\u0002042\b\u00103\u001a\u0004\u0018\u00010+¢\u0006\u0004\b5\u00106\u001a/\u0010:\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/2\u0006\u00109\u001a\u00020$H\u0000¢\u0006\u0004\b:\u0010;\u001a-\u0010=\u001a\u0002042\u0006\u0010<\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u00100\u001a\u00020/2\u0006\u00109\u001a\u00020$¢\u0006\u0004\b=\u0010>\u001aq\u0010F\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u00022\u0006\u0010B\u001a\u0002042\u0006\u0010D\u001a\u00020C2\u0006\u0010E\u001a\u00020\u00182\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\bF\u0010G\u001a'\u0010K\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010I\u001a\u00020H2\u0006\u0010J\u001a\u00020HH\u0003¢\u0006\u0004\bK\u0010L\u001a_\u0010M\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u00022\u0006\u0010B\u001a\u0002042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\bM\u0010N\u001a-\u0010O\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\bO\u0010P¨\u0006U²\u0006\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010Q\u001a\u00020C8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0019\u001a\u00020\u00188\n@\nX\u008a\u008e\u0002²\u0006\f\u0010R\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010S\u001a\u0002048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010T\u001a\u00020$8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "pageName", "La03/j;", "mutationsViewModel", "Lkotlin/Function0;", "", "onCoachMarkSeen", "onButtonClick", "G", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;La03/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "x", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lmd0/u40;", "context", "j0", "(La03/j;Ljava/lang/String;Lmd0/u40;)V", "Lvj0/d;", "egSignalProvider", "Lit2/g;", "positionInWindowCoordinates", "Lit2/f;", "positionInRootCoordinates", "Ll2/r;", "itemSize", "Ls30/w4;", "tripsCoachMark", "l0", "(Lvj0/d;Ljava/lang/String;Lit2/g;Lit2/f;JLs30/w4;)V", "f0", "(Lvj0/d;Ljava/lang/String;Ls30/w4;)V", "", Element.JSON_PROPERTY_KEY, "A", "(Ljava/lang/String;Ljava/lang/Object;Landroidx/compose/runtime/a;I)V", "", "xCoordinatePositionInWindow", "yCoordinatePositionInWindow", "xCoordinatePositionInRoot", "yCoordinatePositionInRoot", "size", "expectedCoachMark", "Lkb2/s1;", "tripsSaveItemVM", "g0", "(Ljava/lang/String;FFFFJLs30/w4;Lkb2/s1;)V", "Landroidx/compose/foundation/lazy/LazyListState;", "lazyListState", "V", "(Landroidx/compose/foundation/lazy/LazyListState;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "tripSaveItemVM", "", "h0", "(Lkb2/s1;)Z", "Lit2/a;", "data", "screenHeight", "m0", "(Lvj0/d;Lit2/a;Landroidx/compose/foundation/lazy/LazyListState;F)V", "position", "i0", "(Lit2/g;JLandroidx/compose/foundation/lazy/LazyListState;F)Z", "coachMarkHeaders", "coachMarkText", "coachMarkButtonLabel", "showCoachMarkButton", "Ld1/g;", "focusedItemPosition", "focusedItemSize", "X", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Ll2/h;", "trianglePointerWidth", "trianglePointerHeight", "D", "(Landroidx/compose/ui/Modifier;FFLandroidx/compose/runtime/a;I)V", "s", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "itemPosition", "currentPageName", "isCoachMarkVisible", "popupHeight", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: it2.b0 */
/* loaded from: classes2.dex */
public final class C35550b0 {

    /* compiled from: TripsCoachMark.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: it2.b0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f135806d;

        /* renamed from: e */
        public final /* synthetic */ String f135807e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f135808f;

        public a(Modifier modifier, String str, Function0<Unit> function0) {
            this.f135806d = modifier;
            this.f135807e = str;
            this.f135808f = function0;
        }

        /* renamed from: a */
        public final void m106189a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1317105593, i14, -1, "com.eg.shareduicomponents.trips.coachmark.CoachMarkButton.<anonymous> (TripsCoachMark.kt:559)");
            }
            EGDSButtonKt.m45617f(new EGDSButtonAttributes(new AbstractC82441k.Secondary(EnumC82438h.f340253g), null, this.f135807e, false, false, false, null, 122, null), this.f135808f, C3519q2.m15206a(this.f135806d, "coachMarkButton"), null, interfaceC3048a, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m106189a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"it2/b0$b", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: it2.b0$b */
    public static final class b implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ String f135809a;

        public b(String str) {
            this.f135809a = str;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            C35549b.m106119a(this.f135809a);
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"it2/b0$c", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: it2.b0$c */
    public static final class c implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ String f135810a;

        public c(String str) {
            this.f135810a = str;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            CoachMarkData c35547a = C35549b.m106121c().get(this.f135810a);
            if (c35547a != null) {
                c35547a.m106117c(null);
            }
        }
    }

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: it2.b0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f135811d;

        /* renamed from: e */
        public /* synthetic */ Object f135812e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f135813f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f135814g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f135815h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f135816i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f135813f = interfaceC77835d;
            this.f135814g = coroutineContext;
            this.f135815h = function1;
            this.f135816i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f135813f, this.f135814g, this.f135815h, this.f135816i, continuation);
            dVar.f135812e = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f135811d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f135812e;
            this.f135813f.subscribe(Reflection.m123839c(C35557i.class), interfaceC84103o0, this.f135814g, this.f135815h, this.f135816i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: it2.b0$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f135817d;

        /* renamed from: e */
        public /* synthetic */ Object f135818e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f135819f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f135820g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f135821h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f135822i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f135819f = interfaceC77835d;
            this.f135820g = coroutineContext;
            this.f135821h = function1;
            this.f135822i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f135819f, this.f135820g, this.f135821h, this.f135822i, continuation);
            eVar.f135818e = obj;
            return eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f135817d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f135818e;
            this.f135819f.subscribe(Reflection.m123839c(C35553e.class), interfaceC84103o0, this.f135820g, this.f135821h, this.f135822i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsCoachMark.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.coachmark.TripsCoachMarkKt$TripsCoachMarkScrollListener$1$1", m123675f = "TripsCoachMark.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: it2.b0$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f135823d;

        /* renamed from: e */
        public final /* synthetic */ String f135824e;

        /* renamed from: f */
        public final /* synthetic */ LazyListState f135825f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC77835d f135826g;

        /* renamed from: h */
        public final /* synthetic */ float f135827h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, LazyListState lazyListState, InterfaceC77835d interfaceC77835d, float f14, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f135824e = str;
            this.f135825f = lazyListState;
            this.f135826g = interfaceC77835d;
            this.f135827h = f14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f135824e, this.f135825f, this.f135826g, this.f135827h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            TripsCoachmark tripsCoachMark;
            C23268a.m68194g();
            if (this.f135823d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            CoachMarkData c35547a = C35549b.m106121c().get(this.f135824e);
            if (c35547a != null) {
                LazyListState lazyListState = this.f135825f;
                InterfaceC77835d interfaceC77835d = this.f135826g;
                float f14 = this.f135827h;
                String str = this.f135824e;
                if (lazyListState.isScrollInProgress()) {
                    ShowCoachMarkData showCoachMarkDataM106115a = c35547a.getShowCoachMarkData();
                    if (showCoachMarkDataM106115a != null && (tripsCoachMark = showCoachMarkDataM106115a.getTripsCoachMark()) != null) {
                        C35550b0.m106161f0(interfaceC77835d, str, tripsCoachMark);
                    }
                } else if (C35550b0.m106165h0(c35547a.getTripSaveItemVM())) {
                    C35550b0.m106175m0(interfaceC77835d, c35547a, lazyListState, f14);
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsCoachMark.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: it2.b0$g */
    public static final class g implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public static final g f135828d = new g();

        /* renamed from: a */
        public final void m106190a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3691y.Companion bVar = InterfaceC3691y.INSTANCE;
            constrainAs.m15655v(bVar.m15786b());
            constrainAs.m15652s(bVar.m15788d());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m106190a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: TripsCoachMark.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: it2.b0$h */
    public static final class h implements Function1<InterfaceC3348w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Float> f135829d;

        public h(InterfaceC53449i1<Float> interfaceC53449i1) {
            this.f135829d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m106191a(InterfaceC3348w coordinates) {
            Intrinsics.checkNotNullParameter(coordinates, "coordinates");
            C35550b0.m106149Z(this.f135829d, C42769r.m134845f(coordinates.mo14052b()));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3348w interfaceC3348w) {
            m106191a(interfaceC3348w);
            return Unit.f159932a;
        }
    }

    /* compiled from: TripsCoachMark.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: it2.b0$i */
    public static final class i implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f135830d;

        public i(C3662g c3662g) {
            this.f135830d = c3662g;
        }

        /* renamed from: a */
        public final void m106192a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f135830d.getTop(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m106192a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: it2.b0$j */
    public static final class j extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f135831d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C3673l0 c3673l0) {
            super(1);
            this.f135831d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f135831d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: it2.b0$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f135832d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f135833e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f135834f;

        /* renamed from: g */
        public final /* synthetic */ float f135835g;

        /* renamed from: h */
        public final /* synthetic */ long f135836h;

        /* renamed from: i */
        public final /* synthetic */ float f135837i;

        /* renamed from: j */
        public final /* synthetic */ float f135838j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53449i1 f135839k;

        /* renamed from: l */
        public final /* synthetic */ String f135840l;

        /* renamed from: m */
        public final /* synthetic */ String f135841m;

        /* renamed from: n */
        public final /* synthetic */ String f135842n;

        /* renamed from: o */
        public final /* synthetic */ boolean f135843o;

        /* renamed from: p */
        public final /* synthetic */ Function0 f135844p;

        /* renamed from: q */
        public final /* synthetic */ Function0 f135845q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, float f14, long j14, float f15, float f16, InterfaceC53449i1 interfaceC53449i1, String str, String str2, String str3, boolean z14, Function0 function02, Function0 function03) {
            super(2);
            this.f135833e = constraintLayoutScope;
            this.f135834f = function0;
            this.f135835g = f14;
            this.f135836h = j14;
            this.f135837i = f15;
            this.f135838j = f16;
            this.f135839k = interfaceC53449i1;
            this.f135840l = str;
            this.f135841m = str2;
            this.f135842n = str3;
            this.f135843o = z14;
            this.f135844p = function02;
            this.f135845q = function03;
            this.f135832d = i14;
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
            int helpersHashCode = this.f135833e.getHelpersHashCode();
            this.f135833e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f135833e;
            interfaceC3048a.mo12271u(1264416833);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-1760323664);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = g.f135828d;
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o = constraintLayoutScope.m15580o(companion, c3662gM15584b, (Function1) objMo12199O);
            interfaceC3048a.mo12271u(-1760319102);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new h(this.f135839k);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierM15580o, (Function1) objMo12199O2);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM14150a);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C35550b0.m106181s(C2043r1.m7561E(C2043r1.m7573h(companion, 0.0f, 1, null), null, false, 3, null), this.f135840l, this.f135841m, this.f135842n, this.f135843o, this.f135844p, this.f135845q, interfaceC3048a, 6, 0);
            interfaceC3048a.mo12244l();
            Modifier modifierM15206a = C3519q2.m15206a(companion, "coachMarkTriangleTop");
            interfaceC3048a.mo12271u(-1760296450);
            boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15584b);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new i(c3662gM15584b);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C35550b0.m106127D(C2066z0.m7644e(constraintLayoutScope.m15580o(modifierM15206a, c3662gM15583a, (Function1) objMo12199O3), C42759h.m134762p(C20502s.m59795b(this.f135835g + (C42769r.m134846g(this.f135836h) / 2), null, interfaceC3048a, 0, 1) - C42759h.m134762p(this.f135837i / 2)), 0.0f, 2, null), this.f135837i, this.f135838j, interfaceC3048a, 384);
            interfaceC3048a.mo12262r();
            if (this.f135833e.getHelpersHashCode() != helpersHashCode) {
                this.f135834f.invoke();
            }
        }
    }

    /* renamed from: A */
    public static final void m106124A(@NotNull final String pageName, final Object obj, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(459475730);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(pageName) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(obj) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(459475730, i15, -1, "com.eg.shareduicomponents.trips.coachmark.DisposeCoachMarkWhenFocusedItemDestroyed (TripsCoachMark.kt:231)");
            }
            interfaceC3048aMo12172C.mo12271u(-853571911);
            boolean z14 = (i15 & 14) == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: it2.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C35550b0.m106125B(pageName, (C53423d0) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167423c(obj, (Function1) objMo12199O, interfaceC3048aMo12172C, (i15 >> 3) & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: it2.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C35550b0.m106126C(pageName, obj, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final InterfaceC53418c0 m106125B(String str, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new c(str);
    }

    /* renamed from: C */
    public static final Unit m106126C(String str, Object obj, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m106124A(str, obj, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m106127D(final Modifier modifier, final float f14, final float f15, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1328337512);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f15) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1328337512, i15, -1, "com.eg.shareduicomponents.trips.coachmark.TriangleTop (TripsCoachMark.kt:465)");
            }
            final long jM47598h = C18516a.f60310a.m47598h(interfaceC3048aMo12172C, C18516a.f60311b);
            Modifier modifierM7589x = C2043r1.m7589x(modifier, f14, f15);
            interfaceC3048aMo12172C.mo12271u(1024275333);
            boolean zMo12286z = interfaceC3048aMo12172C.mo12286z(jM47598h);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12286z || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: it2.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35550b0.m106128E(jM47598h, (InterfaceC26244f) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C1965l.m7193a(modifierM7589x, (Function1) objMo12199O, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: it2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35550b0.m106129F(modifier, f14, f15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m106128E(long j14, InterfaceC26244f Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        InterfaceC3195l1 interfaceC3195l1M13537a = C3213q.m13537a();
        interfaceC3195l1M13537a.mo13464a(C21067m.m61968i(Canvas.mo77893d()) / 2.0f, 0.0f);
        interfaceC3195l1M13537a.mo13465b(C21067m.m61968i(Canvas.mo77893d()), C21067m.m61966g(Canvas.mo77893d()));
        interfaceC3195l1M13537a.mo13465b(0.0f, C21067m.m61966g(Canvas.mo77893d()));
        interfaceC3195l1M13537a.close();
        InterfaceC26244f.m77891r1(Canvas, interfaceC3195l1M13537a, j14, 0.0f, null, null, 0, 60, null);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m106129F(Modifier modifier, float f14, float f15, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m106127D(modifier, f14, f15, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0073  */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m106130G(androidx.compose.p019ui.Modifier r38, @org.jetbrains.annotations.NotNull final java.lang.String r39, a03.C0083j r40, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r41, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r42, androidx.compose.runtime.InterfaceC3048a r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 1100
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: it2.C35550b0.m106130G(androidx.compose.ui.Modifier, java.lang.String, a03.j, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: H */
    public static final TripsCoachmark m106131H(InterfaceC53449i1<TripsCoachmark> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: I */
    public static final String m106132I(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: J */
    public static final boolean m106133J(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: K */
    public static final void m106134K(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: L */
    public static final Unit m106135L(String str, Function0 function0, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v) {
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalyticsM113991c;
        TripsSaveItemVM tripsSaveItemVMM106116b;
        CoachMarkData c35547a = C35549b.m106121c().get(str);
        if (c35547a != null && (tripsSaveItemVMM106116b = c35547a.getTripSaveItemVM()) != null) {
            tripsSaveItemVMM106116b.m116829F();
        }
        TripsCoachmark tripsCoachmarkM106131H = m106131H(interfaceC53449i1);
        if (tripsCoachmarkM106131H != null && (clientSideImpressionEventAnalyticsM113991c = C37989a.m113991c(tripsCoachmarkM106131H)) != null) {
            C84037a.m264406c(interfaceC74590v, clientSideImpressionEventAnalyticsM113991c, null, 2, null);
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final void m106136M(InterfaceC53449i1<TripsCoachmark> interfaceC53449i1, TripsCoachmark tripsCoachmark) {
        interfaceC53449i1.setValue(tripsCoachmark);
    }

    /* renamed from: N */
    public static final Unit m106137N(C0083j c0083j, String str, ContextInput contextInput, Function0 function0, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i12) {
        ClientSideAnalytics clientSideAnalyticsM113989a;
        m106169j0(c0083j, str, contextInput);
        TripsCoachmark tripsCoachmarkM106131H = m106131H(interfaceC53449i1);
        if (tripsCoachmarkM106131H != null && (clientSideAnalyticsM113989a = C37989a.m113989a(tripsCoachmarkM106131H)) != null) {
            C68042r.m213549l(interfaceC74590v, clientSideAnalyticsM113989a);
        }
        m106134K(interfaceC53449i12, false);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m106138O(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, InterfaceC53449i1 interfaceC53449i14, InterfaceC53449i1 interfaceC53449i15, C35557i signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        ShowCoachMarkData payload = signal.getPayload();
        if (Intrinsics.m123810e(m106132I(interfaceC53449i1), payload.getPageName())) {
            m106142S(interfaceC53449i12, C21062h.m61909a(payload.getPositionInRootCoordinates().getXCoordinate(), payload.getPositionInRootCoordinates().getYCoordinate()));
            m106144U(interfaceC53449i13, payload.getItemSize());
            m106136M(interfaceC53449i14, payload.getTripsCoachMark());
            m106134K(interfaceC53449i15, true);
        }
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m106139P(C0083j c0083j, ContextInput contextInput, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, InterfaceC74590v interfaceC74590v, C35553e signal) {
        ClientSideAnalytics clientSideAnalyticsM113990b;
        Intrinsics.checkNotNullParameter(signal, "signal");
        HideCoachMarkData payload = signal.getPayload();
        if (Intrinsics.m123810e(m106132I(interfaceC53449i1), payload.getPageName()) && m106133J(interfaceC53449i12)) {
            m106169j0(c0083j, payload.getPageName(), contextInput);
            TripsCoachmark tripsCoachmarkM106131H = m106131H(interfaceC53449i13);
            if (tripsCoachmarkM106131H != null && (clientSideAnalyticsM113990b = C37989a.m113990b(tripsCoachmarkM106131H)) != null) {
                C68042r.m213549l(interfaceC74590v, clientSideAnalyticsM113990b);
            }
            m106134K(interfaceC53449i12, false);
        }
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m106140Q(Modifier modifier, String str, C0083j c0083j, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m106130G(modifier, str, c0083j, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final long m106141R(InterfaceC53449i1<C21061g> interfaceC53449i1) {
        return interfaceC53449i1.getValue().getPackedValue();
    }

    /* renamed from: S */
    public static final void m106142S(InterfaceC53449i1<C21061g> interfaceC53449i1, long j14) {
        interfaceC53449i1.setValue(C21061g.m61887d(j14));
    }

    /* renamed from: T */
    public static final long m106143T(InterfaceC53449i1<C42769r> interfaceC53449i1) {
        return interfaceC53449i1.getValue().getPackedValue();
    }

    /* renamed from: U */
    public static final void m106144U(InterfaceC53449i1<C42769r> interfaceC53449i1, long j14) {
        interfaceC53449i1.setValue(C42769r.m134841b(j14));
    }

    /* renamed from: V */
    public static final void m106145V(@NotNull LazyListState lazyListState, @NotNull String pageName, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final LazyListState lazyListState2;
        final String str;
        Intrinsics.checkNotNullParameter(lazyListState, "lazyListState");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-839533514);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(lazyListState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(pageName) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            lazyListState2 = lazyListState;
            str = pageName;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-839533514, i15, -1, "com.eg.shareduicomponents.trips.coachmark.TripsCoachMarkScrollListener (TripsCoachMark.kt:291)");
            }
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            float fM59797d = C20502s.m59797d(C42759h.m134762p(((Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenHeightDp), null, interfaceC3048aMo12172C, 0, 1);
            Boolean boolValueOf = Boolean.valueOf(lazyListState.isScrollInProgress());
            interfaceC3048aMo12172C.mo12271u(-919200596);
            boolean zMo12203Q = ((i15 & 112) == 32) | ((i15 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12277w(fM59797d);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                lazyListState2 = lazyListState;
                str = pageName;
                f fVar = new f(str, lazyListState2, interfaceC77835d, fM59797d, null);
                interfaceC3048aMo12172C.mo12187I(fVar);
                objMo12199O = fVar;
            } else {
                lazyListState2 = lazyListState;
                str = pageName;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(boolValueOf, (Function2) objMo12199O, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: it2.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35550b0.m106146W(lazyListState2, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: W */
    public static final Unit m106146W(LazyListState lazyListState, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m106145V(lazyListState, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0109  */
    /* renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m106147X(androidx.compose.p019ui.Modifier r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, final boolean r26, final long r27, final long r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 831
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: it2.C35550b0.m106147X(androidx.compose.ui.Modifier, java.lang.String, java.lang.String, java.lang.String, boolean, long, long, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: Y */
    public static final float m106148Y(InterfaceC53449i1<Float> interfaceC53449i1) {
        return interfaceC53449i1.getValue().floatValue();
    }

    /* renamed from: Z */
    public static final void m106149Z(InterfaceC53449i1<Float> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(Float.valueOf(f14));
    }

    /* renamed from: a0 */
    public static final C42765n m106151a0(float f14, float f15, InterfaceC42755d offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        return C42765n.m134802b(C42766o.m134819a((int) f14, (int) f15));
    }

    /* renamed from: b0 */
    public static final Unit m106153b0(Modifier modifier, String str, String str2, String str3, boolean z14, long j14, long j15, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m106147X(modifier, str, str2, str3, z14, j14, j15, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final void m106161f0(@NotNull InterfaceC77835d egSignalProvider, @NotNull String pageName, @NotNull TripsCoachmark tripsCoachMark) {
        Intrinsics.checkNotNullParameter(egSignalProvider, "egSignalProvider");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(tripsCoachMark, "tripsCoachMark");
        egSignalProvider.publish(new C35553e(new HideCoachMarkData(pageName, tripsCoachMark)));
    }

    /* renamed from: g0 */
    public static final void m106163g0(@NotNull String pageName, float f14, float f15, float f16, float f17, long j14, @NotNull TripsCoachmark expectedCoachMark, @NotNull TripsSaveItemVM tripsSaveItemVM) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(expectedCoachMark, "expectedCoachMark");
        Intrinsics.checkNotNullParameter(tripsSaveItemVM, "tripsSaveItemVM");
        if (!tripsSaveItemVM.getCanShowCoachMark() || tripsSaveItemVM.getIsCoachMarkShown()) {
            return;
        }
        CoachMarkData c35547a = C35549b.m106121c().get(pageName);
        if (c35547a != null) {
            c35547a.m106117c(new ShowCoachMarkData(pageName, new PositionInWindowCoordinates(f14, f15), new PositionInRootCoordinates(f16, f17), j14, expectedCoachMark, null));
            c35547a.m106118d(tripsSaveItemVM);
        } else {
            C35549b.m106121c().put(pageName, new CoachMarkData(tripsSaveItemVM, new ShowCoachMarkData(pageName, new PositionInWindowCoordinates(f14, f15), new PositionInRootCoordinates(f16, f17), j14, expectedCoachMark, null)));
        }
    }

    /* renamed from: h0 */
    public static final boolean m106165h0(TripsSaveItemVM tripsSaveItemVM) {
        return (tripsSaveItemVM == null || !tripsSaveItemVM.getCanShowCoachMark() || tripsSaveItemVM.getIsCoachMarkShown()) ? false : true;
    }

    /* renamed from: i0 */
    public static final boolean m106167i0(@NotNull PositionInWindowCoordinates position, long j14, @NotNull LazyListState lazyListState, float f14) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(lazyListState, "lazyListState");
        InterfaceC2135l interfaceC2135l = (InterfaceC2135l) CollectionsKt.firstOrNull(lazyListState.m7718t().mo7673h());
        int offset = interfaceC2135l != null ? interfaceC2135l.getOffset() : 0;
        int iM134845f = C42769r.m134845f(lazyListState.m7718t().mo7667b()) + offset;
        float yCoordinate = position.getYCoordinate();
        return yCoordinate >= ((float) offset) + (f14 * 0.2f) && ((float) C42769r.m134845f(j14)) + yCoordinate <= ((float) iM134845f) - (0.1f * f14);
    }

    /* renamed from: j0 */
    public static final void m106169j0(C0083j c0083j, String str, ContextInput contextInput) {
        String strM106120b = C35549b.m106120b(str);
        if (strM106120b != null) {
            C0083j.m233s3(c0083j, new SharedUIAndroid_MarkTripsCoachMarkAsSeenMutation(contextInput, strM106120b), null, new Function1() { // from class: it2.l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C35550b0.m106171k0((AbstractC76863d) obj);
                }
            }, 2, null);
        }
    }

    /* renamed from: k0 */
    public static final Unit m106171k0(AbstractC76863d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final void m106173l0(@NotNull InterfaceC77835d egSignalProvider, @NotNull String pageName, @NotNull PositionInWindowCoordinates positionInWindowCoordinates, @NotNull PositionInRootCoordinates positionInRootCoordinates, long j14, @NotNull TripsCoachmark tripsCoachMark) {
        Intrinsics.checkNotNullParameter(egSignalProvider, "egSignalProvider");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(positionInWindowCoordinates, "positionInWindowCoordinates");
        Intrinsics.checkNotNullParameter(positionInRootCoordinates, "positionInRootCoordinates");
        Intrinsics.checkNotNullParameter(tripsCoachMark, "tripsCoachMark");
        egSignalProvider.publish(new C35557i(new ShowCoachMarkData(pageName, positionInWindowCoordinates, positionInRootCoordinates, j14, tripsCoachMark, null)));
    }

    /* renamed from: m0 */
    public static final void m106175m0(@NotNull InterfaceC77835d egSignalProvider, @NotNull CoachMarkData data, @NotNull LazyListState lazyListState, float f14) {
        Intrinsics.checkNotNullParameter(egSignalProvider, "egSignalProvider");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(lazyListState, "lazyListState");
        ShowCoachMarkData showCoachMarkDataM106115a = data.getShowCoachMarkData();
        if (showCoachMarkDataM106115a != null) {
            try {
                if (m106167i0(showCoachMarkDataM106115a.getPositionInWindowCoordinates(), showCoachMarkDataM106115a.getItemSize(), lazyListState, f14)) {
                    m106173l0(egSignalProvider, showCoachMarkDataM106115a.getPageName(), showCoachMarkDataM106115a.getPositionInWindowCoordinates(), showCoachMarkDataM106115a.getPositionInRootCoordinates(), showCoachMarkDataM106115a.getItemSize(), showCoachMarkDataM106115a.getTripsCoachMark());
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x018b  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m106181s(final androidx.compose.p019ui.Modifier r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, final boolean r38, final kotlin.jvm.functions.Function0<kotlin.Unit> r39, final kotlin.jvm.functions.Function0<kotlin.Unit> r40, androidx.compose.runtime.InterfaceC3048a r41, final int r42, final int r43) {
        /*
            Method dump skipped, instructions count: 1060
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: it2.C35550b0.m106181s(androidx.compose.ui.Modifier, java.lang.String, java.lang.String, java.lang.String, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m106182t(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m106183u(Modifier modifier, String str, String str2, String str3, boolean z14, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m106181s(modifier, str, str2, str3, z14, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m106184v(final Modifier modifier, final String str, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(235511277);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(235511277, i15, -1, "com.eg.shareduicomponents.trips.coachmark.CoachMarkButton (TripsCoachMark.kt:557)");
            }
            C21575f.m63405d(C21584o.m63419a(interfaceC3048aMo12172C, 0), C76975c.m241308e(1317105593, true, new a(modifier, str, function0), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: it2.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35550b0.m106185w(modifier, str, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m106185w(Modifier modifier, String str, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m106184v(modifier, str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m106186x(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1715515745);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1715515745, i15, -1, "com.eg.shareduicomponents.trips.coachmark.DisposeCoachMarkDataWhenScreenClosed (TripsCoachMark.kt:168)");
            }
            interfaceC3048aMo12172C.mo12271u(984926748);
            int i16 = i15 & 14;
            boolean z14 = i16 == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: it2.a0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35550b0.m106187y(str, (C53423d0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167423c(str, (Function1) objMo12199O, interfaceC3048aMo12172C, i16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: it2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35550b0.m106188z(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final InterfaceC53418c0 m106187y(String str, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new b(str);
    }

    /* renamed from: z */
    public static final Unit m106188z(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m106186x(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
