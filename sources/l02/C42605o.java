package l02;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.gestures.InterfaceC1951z;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l02.C42605o;
import okio.Segment;
import p002a0.C0009e;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import xv3.InterfaceC84103o0;

/* compiled from: DiscoveryLoopedGallery.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001am\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00052,\u0010\u000e\u001a(\u0012\u0004\u0012\u00020\t\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a]\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132,\u0010\u000e\u001a(\u0012\u0004\u0012\u00020\t\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0002\b\rH\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u0018\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001b\u0010\u001c\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0019\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b!\u0010\"¨\u0006$²\u0006\f\u0010#\u001a\u00020\u00038\nX\u008a\u0084\u0002²\u0006\f\u0010\u001b\u001a\u00020\u001a8\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "lazyRowModifier", "", "pageCount", "Lkotlin/Function1;", "", "onIndexSelected", "Lkotlin/Function2;", "Landroidx/compose/foundation/layout/k;", "Lkotlin/ParameterName;", "name", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lkotlin/ExtensionFunctionType;", "pageContent", "j", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/lazy/LazyListState;", "state", "Landroidx/compose/foundation/gestures/z;", "flingBehavior", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "g", "(Landroidx/compose/ui/Modifier;ILandroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/gestures/z;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;I)V", Defaults.ABLY_VERSION_PARAM, "(II)I", "", "isFocused", "t", "(Landroidx/compose/ui/Modifier;Z)Landroidx/compose/ui/Modifier;", "Landroid/view/accessibility/AccessibilityManager;", "accessibilityManager", "Landroidx/compose/ui/graphics/Color;", "u", "(Landroid/view/accessibility/AccessibilityManager;)J", "currentIndex", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l02.o */
/* loaded from: classes19.dex */
public final class C42605o {

    /* compiled from: DiscoveryLoopedGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: l02.o$a */
    public static final class a implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f169850d;

        /* renamed from: e */
        public final /* synthetic */ Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> f169851e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(int i14, Function4<? super InterfaceC2021k, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4) {
            this.f169850d = i14;
            this.f169851e = function4;
        }

        /* renamed from: h */
        private static final boolean m134233h(InterfaceC53426d3<Boolean> interfaceC53426d3) {
            return interfaceC53426d3.getValue().booleanValue();
        }

        /* renamed from: i */
        public static final Unit m134234i(Context context, int i14, int i15, String str, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, C42577a.m134158a(context, i14, i15));
            C77035t.m241664t0(semantics, str);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m134235g(InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
            int i16;
            Intrinsics.checkNotNullParameter(items, "$this$items");
            if ((i15 & 6) == 0) {
                i16 = (interfaceC3048a.mo12268t(items) ? 4 : 2) | i15;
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
                C3049b.m12472S(-1411678186, i16, -1, "com.eg.shareduicomponents.discovery.mediaItem.CarouselFreeScrollLazyRowContainerCopy.<anonymous>.<anonymous>.<anonymous> (DiscoveryLoopedGallery.kt:99)");
            }
            final int iM134231v = C42605o.m134231v(i14, this.f169850d);
            final Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            final String strM134159b = C42577a.m134159b(this.f169850d, iM134231v, interfaceC3048a, 0);
            interfaceC3048a.mo12271u(1970800706);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C0015k.m16a();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            InterfaceC0016l interfaceC0016l = (InterfaceC0016l) objMo12199O;
            interfaceC3048a.mo12262r();
            Modifier modifierM7746d = InterfaceC2082c.m7746d(items, FocusableKt.m6657c(C42605o.m134229t(Modifier.INSTANCE, m134233h(C0009e.m10a(interfaceC0016l, interfaceC3048a, 6))), false, interfaceC0016l, 1, null), 0.0f, 1, null);
            interfaceC3048a.mo12271u(1970814351);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(context) | interfaceC3048a.mo12283y(iM134231v) | interfaceC3048a.mo12283y(this.f169850d) | interfaceC3048a.mo12268t(strM134159b);
            final int i17 = this.f169850d;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: l02.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C42605o.a.m134234i(context, iM134231v, i17, strM134159b, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM7746d, true, (Function1) objMo12199O2);
            Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> function4 = this.f169851e;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241497e);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            function4.invoke(C2024l.f10204a, Integer.valueOf(iM134231v), interfaceC3048a, 6);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) throws Resources.NotFoundException {
            m134235g(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DiscoveryLoopedGallery.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.discovery.mediaItem.DiscoveryLoopedGalleryKt$DiscoveryLoopedGallery$4$1", m123675f = "DiscoveryLoopedGallery.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: l02.o$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f169852d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Integer, Unit> f169853e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<Integer> f169854f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super Integer, Unit> function1, InterfaceC53426d3<Integer> interfaceC53426d3, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f169853e = function1;
            this.f169854f = interfaceC53426d3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f169853e, this.f169854f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f169852d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f169853e.invoke(Boxing.m123672d(C42605o.m134223n(this.f169854f)));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DiscoveryLoopedGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: l02.o$c */
    public static final class c implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ boolean f169855d;

        public c(boolean z14) {
            this.f169855d = z14;
        }

        /* renamed from: a */
        public final Modifier m134236a(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(1436562558);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1436562558, i14, -1, "com.eg.shareduicomponents.discovery.mediaItem.focusBorderHighlight.<anonymous> (DiscoveryLoopedGallery.kt:134)");
            }
            Modifier modifierM6646h = (this.f169855d && (((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).keyboard != 1)) ? BorderKt.m6646h(composed, C18518c.f60317a.m48516z4(interfaceC3048a, C18518c.f60318b), C42605o.m134230u((AccessibilityManager) ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getSystemService(AccessibilityManager.class)), null, 4, null) : composed;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM6646h;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m134236a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* renamed from: g */
    public static final void m134216g(final Modifier modifier, final int i14, final LazyListState lazyListState, final InterfaceC1951z interfaceC1951z, final Function4<? super InterfaceC2021k, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        LazyListState lazyListState2;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-277801311);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            lazyListState2 = lazyListState;
            i16 |= interfaceC3048aMo12172C.mo12268t(lazyListState2) ? 256 : 128;
        } else {
            lazyListState2 = lazyListState;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(interfaceC1951z) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function4) ? 16384 : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-277801311, i16, -1, "com.eg.shareduicomponents.discovery.mediaItem.CarouselFreeScrollLazyRowContainerCopy (DiscoveryLoopedGallery.kt:87)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C42759h.m134762p(0));
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "EGDSCarousel");
            boolean z14 = i14 > 1;
            interfaceC3048aMo12172C.mo12271u(1316787089);
            boolean z15 = ((i16 & 112) == 32) | ((57344 & i16) == 16384);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: l02.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C42605o.m134217h(i14, function4, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2080b.m7740b(modifierM15206a, lazyListState2, null, false, fVarM7434o, cVarM12806i, interfaceC1951z, z14, (Function1) objMo12199O, interfaceC3048a2, ((i16 >> 3) & 112) | 221184 | ((i16 << 9) & 3670016), 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l02.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42605o.m134218i(modifier, i14, lazyListState, interfaceC1951z, function4, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m134217h(int i14, Function4 function4, InterfaceC2252x LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        InterfaceC2252x.m8446e(LazyRow, Integer.MAX_VALUE, null, null, C76975c.m241306c(-1411678186, true, new a(i14, function4)), 6, null);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m134218i(Modifier modifier, int i14, LazyListState lazyListState, InterfaceC1951z interfaceC1951z, Function4 function4, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m134216g(modifier, i14, lazyListState, interfaceC1951z, function4, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0102  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m134219j(androidx.compose.p019ui.Modifier r19, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r20, final int r21, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function4<? super androidx.compose.foundation.layout.InterfaceC2021k, ? super java.lang.Integer, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 598
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l02.C42605o.m134219j(androidx.compose.ui.Modifier, androidx.compose.ui.Modifier, int, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m134220k(int i14) {
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m134221l(Modifier modifier, Modifier modifier2, int i14, Function1 function1, Function4 function4, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m134219j(modifier, modifier2, i14, function1, function4, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final int m134222m(LazyListState lazyListState, int i14) {
        return m134231v(lazyListState.m7712n(), i14);
    }

    /* renamed from: n */
    public static final int m134223n(InterfaceC53426d3<Integer> interfaceC53426d3) {
        return interfaceC53426d3.getValue().intValue();
    }

    /* renamed from: o */
    public static final Unit m134224o(Modifier modifier, Modifier modifier2, int i14, Function1 function1, Function4 function4, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m134219j(modifier, modifier2, i14, function1, function4, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Modifier m134229t(Modifier modifier, boolean z14) {
        return C3093f.m12880c(modifier, null, new c(z14), 1, null);
    }

    /* renamed from: u */
    public static final long m134230u(AccessibilityManager accessibilityManager) {
        return (Build.VERSION.SDK_INT < 31 || accessibilityManager == null) ? ColorKt.Color(Color.parseColor("#6bc840")) : ColorKt.Color(accessibilityManager.getAccessibilityFocusColor());
    }

    /* renamed from: v */
    public static final int m134231v(int i14, int i15) {
        int i16 = (i14 - 1073741823) % i15;
        return i16 + (i15 & (((i16 ^ i15) & ((-i16) | i16)) >> 31));
    }
}
