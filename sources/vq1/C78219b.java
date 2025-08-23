package vq1;

import android.content.res.Configuration;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import vq1.C78219b;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: AdVisibleOnScreen.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\u001aU\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000f\u001a>\u0010\u0015\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\f0\u0010¢\u0006\u0004\b\u0015\u0010\u0016\u001ax\u0010\u0017\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t2%\b\u0002\u0010\u0014\u001a\u001f\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\f\u0018\u00010\u00102\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001aM\u0010\u0019\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001f\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001f\u0010!\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\u001f¨\u0006#²\u0006\u000e\u0010\"\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\"\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "", "uniqueKeyName", "", "seenSet", "", "visibilityThreshold", "", "isHorizontalScrollable", "", "requiredDurationMs", "Lkotlin/Function0;", "", "onViewed", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/util/Set;FZJLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "visibility", "onVisibilityChanged", "j", "(Landroidx/compose/ui/Modifier;FLkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "h", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/util/Set;FJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "g", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/util/Set;FJLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/layout/w;", "layoutCoordinates", "screenHeightInPx", "e", "(Landroidx/compose/ui/layout/w;F)F", "screenWidthInPx", PhoneLaunchActivity.TAG, "isVisible", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vq1.b */
/* loaded from: classes18.dex */
public final class C78219b {

    /* compiled from: AdVisibleOnScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vq1.b$a */
    public static final class a implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ Set<String> f320427d;

        /* renamed from: e */
        public final /* synthetic */ String f320428e;

        /* renamed from: f */
        public final /* synthetic */ long f320429f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f320430g;

        /* renamed from: h */
        public final /* synthetic */ float f320431h;

        /* compiled from: AdVisibleOnScreen.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.modifier.AdVisibleOnScreenKt$onScreenByArea$1$1$1", m123675f = "AdVisibleOnScreen.kt", m123676l = {134}, m123677m = "invokeSuspend")
        /* renamed from: vq1.b$a$a, reason: collision with other inner class name */
        public static final class C90256a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f320432d;

            /* renamed from: e */
            public final /* synthetic */ Set<String> f320433e;

            /* renamed from: f */
            public final /* synthetic */ String f320434f;

            /* renamed from: g */
            public final /* synthetic */ long f320435g;

            /* renamed from: h */
            public final /* synthetic */ Function0<Unit> f320436h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f320437i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90256a(Set<String> set, String str, long j14, Function0<Unit> function0, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super C90256a> continuation) {
                super(2, continuation);
                this.f320433e = set;
                this.f320434f = str;
                this.f320435g = j14;
                this.f320436h = function0;
                this.f320437i = interfaceC53449i1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C90256a(this.f320433e, this.f320434f, this.f320435g, this.f320436h, this.f320437i, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f320432d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    if (a.m245660i(this.f320437i) && !this.f320433e.contains(this.f320434f)) {
                        long j14 = this.f320435g;
                        this.f320432d = 1;
                        if (C84143y0.m264760b(j14, this) == objM68194g) {
                            return objM68194g;
                        }
                    }
                    return Unit.f159932a;
                }
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.f320433e.add(this.f320434f);
                this.f320436h.invoke();
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C90256a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public a(Set<String> set, String str, long j14, Function0<Unit> function0, float f14) {
            this.f320427d = set;
            this.f320428e = str;
            this.f320429f = j14;
            this.f320430g = function0;
            this.f320431h = f14;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final boolean m245660i(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            return interfaceC53449i1.getValue().booleanValue();
        }

        /* renamed from: k */
        private static final void m245661k(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
            interfaceC53449i1.setValue(Boolean.valueOf(z14));
        }

        /* renamed from: m */
        public static final Unit m245662m(InterfaceC42755d interfaceC42755d, float f14, Configuration configuration, InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w layoutCoordinates) {
            Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
            m245661k(interfaceC53449i1, C78219b.m245651e(layoutCoordinates, interfaceC42755d.mo6765w1(C42759h.m134762p((float) configuration.screenHeightDp))) * C78219b.m245652f(layoutCoordinates, interfaceC42755d.mo6765w1(C42759h.m134762p((float) configuration.screenWidthDp))) >= ((float) (C42769r.m134845f(layoutCoordinates.mo14052b()) * C42769r.m134846g(layoutCoordinates.mo14052b()))) * f14);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final Modifier m245663h(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(519640937);
            if (C3049b.m12463J()) {
                C3049b.m12472S(519640937, i14, -1, "com.eg.shareduicomponents.common.composable.modifier.onScreenByArea.<anonymous> (AdVisibleOnScreen.kt:127)");
            }
            interfaceC3048a.mo12271u(-219026391);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            final Configuration configuration = (Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f());
            final InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
            Boolean boolValueOf = Boolean.valueOf(m245660i(interfaceC53449i1));
            interfaceC3048a.mo12271u(-219021479);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f320427d) | interfaceC3048a.mo12268t(this.f320428e) | interfaceC3048a.mo12286z(this.f320429f) | interfaceC3048a.mo12268t(this.f320430g);
            Set<String> set = this.f320427d;
            String str = this.f320428e;
            long j14 = this.f320429f;
            Function0<Unit> function0 = this.f320430g;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                Object c90256a = new C90256a(set, str, j14, function0, interfaceC53449i1, null);
                interfaceC3048a.mo12187I(c90256a);
                objMo12199O2 = c90256a;
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(boolValueOf, (Function2) objMo12199O2, interfaceC3048a, 0);
            interfaceC3048a.mo12271u(-219014524);
            boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC42755d) | interfaceC3048a.mo12203Q(configuration) | interfaceC3048a.mo12277w(this.f320431h);
            final float f14 = this.f320431h;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: vq1.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C78219b.a.m245662m(interfaceC42755d, f14, configuration, interfaceC53449i1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(composed, (Function1) objMo12199O3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM14150a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m245663h(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: AdVisibleOnScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vq1.b$b */
    public static final class b implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f320438d;

        /* renamed from: e */
        public final /* synthetic */ float f320439e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Boolean, Unit> f320440f;

        /* renamed from: g */
        public final /* synthetic */ Set<String> f320441g;

        /* renamed from: h */
        public final /* synthetic */ String f320442h;

        /* renamed from: i */
        public final /* synthetic */ long f320443i;

        /* compiled from: AdVisibleOnScreen.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.modifier.AdVisibleOnScreenKt$onScreenByHeight$1$1$1$1", m123675f = "AdVisibleOnScreen.kt", m123676l = {91}, m123677m = "invokeSuspend")
        /* renamed from: vq1.b$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f320444d;

            /* renamed from: e */
            public final /* synthetic */ Set<String> f320445e;

            /* renamed from: f */
            public final /* synthetic */ String f320446f;

            /* renamed from: g */
            public final /* synthetic */ long f320447g;

            /* renamed from: h */
            public final /* synthetic */ Function0<Unit> f320448h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f320449i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Set<String> set, String str, long j14, Function0<Unit> function0, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f320445e = set;
                this.f320446f = str;
                this.f320447g = j14;
                this.f320448h = function0;
                this.f320449i = interfaceC53449i1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f320445e, this.f320446f, this.f320447g, this.f320448h, this.f320449i, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f320444d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    if (b.m245666i(this.f320449i) && !this.f320445e.contains(this.f320446f)) {
                        long j14 = this.f320447g;
                        this.f320444d = 1;
                        if (C84143y0.m264760b(j14, this) == objM68194g) {
                            return objM68194g;
                        }
                    }
                    return Unit.f159932a;
                }
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.f320445e.add(this.f320446f);
                this.f320448h.invoke();
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function0<Unit> function0, float f14, Function1<? super Boolean, Unit> function1, Set<String> set, String str, long j14) {
            this.f320438d = function0;
            this.f320439e = f14;
            this.f320440f = function1;
            this.f320441g = set;
            this.f320442h = str;
            this.f320443i = j14;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final boolean m245666i(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            return interfaceC53449i1.getValue().booleanValue();
        }

        /* renamed from: k */
        private static final void m245667k(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
            interfaceC53449i1.setValue(Boolean.valueOf(z14));
        }

        /* renamed from: m */
        public static final Unit m245668m(float f14, Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w coordinates) {
            C21063i c21063iM61942a;
            Intrinsics.checkNotNullParameter(coordinates, "coordinates");
            InterfaceC3348w interfaceC3348wMo14055k0 = coordinates.mo14055k0();
            if (interfaceC3348wMo14055k0 == null || (c21063iM61942a = C3350x.m14158c(interfaceC3348wMo14055k0)) == null) {
                c21063iM61942a = C21063i.INSTANCE.m61942a();
            }
            C21063i c21063iM14158c = C3350x.m14158c(coordinates);
            boolean z14 = (C41123b.m123973k(c21063iM14158c.m61924i(), c21063iM61942a.m61924i()) - C41123b.m123968f(c21063iM14158c.m61933r(), c21063iM61942a.m61933r())) / ((float) C42769r.m134845f(coordinates.mo14052b())) >= f14;
            if (function1 != null && z14 != m245666i(interfaceC53449i1)) {
                function1.invoke(Boolean.valueOf(z14));
            }
            m245667k(interfaceC53449i1, z14);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final Modifier m245669h(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(-508083876);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-508083876, i14, -1, "com.eg.shareduicomponents.common.composable.modifier.onScreenByHeight.<anonymous> (AdVisibleOnScreen.kt:85)");
            }
            interfaceC3048a.mo12271u(-18318973);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            Function0<Unit> function0 = this.f320438d;
            interfaceC3048a.mo12271u(-18317159);
            if (function0 != null) {
                Set<String> set = this.f320441g;
                String str = this.f320442h;
                long j14 = this.f320443i;
                Function0<Unit> function02 = this.f320438d;
                Boolean boolValueOf = Boolean.valueOf(m245666i(interfaceC53449i1));
                interfaceC3048a.mo12271u(-945988118);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(set) | interfaceC3048a.mo12268t(str) | interfaceC3048a.mo12286z(j14) | interfaceC3048a.mo12268t(function02);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                    Object aVar = new a(set, str, j14, function02, interfaceC53449i1, null);
                    interfaceC3048a.mo12187I(aVar);
                    objMo12199O2 = aVar;
                }
                interfaceC3048a.mo12262r();
                C90423g0.m167427g(boolValueOf, (Function2) objMo12199O2, interfaceC3048a, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-18307903);
            boolean zMo12277w = interfaceC3048a.mo12277w(this.f320439e) | interfaceC3048a.mo12268t(this.f320440f);
            final float f14 = this.f320439e;
            final Function1<Boolean, Unit> function1 = this.f320440f;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12277w || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: vq1.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C78219b.b.m245668m(f14, function1, interfaceC53449i1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(composed, (Function1) objMo12199O3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM14150a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m245669h(modifier, interfaceC3048a, num.intValue());
        }
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m245649c(@NotNull Modifier modifier, @NotNull String uniqueKeyName, @NotNull Set<String> seenSet, float f14, boolean z14, long j14, @NotNull Function0<Unit> onViewed) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(uniqueKeyName, "uniqueKeyName");
        Intrinsics.checkNotNullParameter(seenSet, "seenSet");
        Intrinsics.checkNotNullParameter(onViewed, "onViewed");
        return z14 ? m245653g(modifier, uniqueKeyName, seenSet, f14, j14, onViewed) : m245655i(modifier, uniqueKeyName, seenSet, f14, j14, null, onViewed, 16, null);
    }

    /* renamed from: d */
    public static /* synthetic */ Modifier m245650d(Modifier modifier, String str, Set set, float f14, boolean z14, long j14, Function0 function0, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            set = new LinkedHashSet();
        }
        Set set2 = set;
        if ((i14 & 4) != 0) {
            f14 = 0.5f;
        }
        float f15 = f14;
        if ((i14 & 8) != 0) {
            z14 = false;
        }
        boolean z15 = z14;
        if ((i14 & 16) != 0) {
            j14 = 1000;
        }
        return m245649c(modifier, str, set2, f15, z15, j14, function0);
    }

    /* renamed from: e */
    public static final float m245651e(InterfaceC3348w interfaceC3348w, float f14) {
        C21063i c21063iM14158c = C3350x.m14158c(interfaceC3348w);
        if (c21063iM14158c.m61933r() >= 0.0f && c21063iM14158c.m61924i() <= f14) {
            return c21063iM14158c.m61929n();
        }
        if (c21063iM14158c.m61933r() < 0.0f && c21063iM14158c.m61924i() > 0.0f) {
            return c21063iM14158c.m61924i();
        }
        if (c21063iM14158c.m61933r() >= f14 || c21063iM14158c.m61924i() <= f14) {
            return 0.0f;
        }
        return f14 - c21063iM14158c.m61933r();
    }

    /* renamed from: f */
    public static final float m245652f(InterfaceC3348w interfaceC3348w, float f14) {
        C21063i c21063iM14158c = C3350x.m14158c(interfaceC3348w);
        if (c21063iM14158c.m61930o() >= 0.0f && c21063iM14158c.m61931p() <= f14) {
            return c21063iM14158c.m61937v();
        }
        if (c21063iM14158c.m61930o() < 0.0f && c21063iM14158c.m61931p() > 0.0f) {
            return c21063iM14158c.m61931p();
        }
        if (c21063iM14158c.m61930o() >= f14 || c21063iM14158c.m61931p() <= f14) {
            return 0.0f;
        }
        return f14 - c21063iM14158c.m61930o();
    }

    @NotNull
    /* renamed from: g */
    public static final Modifier m245653g(@NotNull Modifier modifier, @NotNull String uniqueKeyName, @NotNull Set<String> seenSet, float f14, long j14, @NotNull Function0<Unit> onViewed) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(uniqueKeyName, "uniqueKeyName");
        Intrinsics.checkNotNullParameter(seenSet, "seenSet");
        Intrinsics.checkNotNullParameter(onViewed, "onViewed");
        return C3093f.m12880c(modifier, null, new a(seenSet, uniqueKeyName, j14, onViewed, f14), 1, null);
    }

    @NotNull
    /* renamed from: h */
    public static final Modifier m245654h(@NotNull Modifier modifier, @NotNull String uniqueKeyName, @NotNull Set<String> seenSet, float f14, long j14, Function1<? super Boolean, Unit> function1, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(uniqueKeyName, "uniqueKeyName");
        Intrinsics.checkNotNullParameter(seenSet, "seenSet");
        return C3093f.m12880c(modifier, null, new b(function0, f14, function1, seenSet, uniqueKeyName, j14), 1, null);
    }

    /* renamed from: i */
    public static /* synthetic */ Modifier m245655i(Modifier modifier, String str, Set set, float f14, long j14, Function1 function1, Function0 function0, int i14, Object obj) {
        return m245654h(modifier, str, (i14 & 2) != 0 ? new LinkedHashSet() : set, (i14 & 4) != 0 ? 0.5f : f14, (i14 & 8) != 0 ? 1000L : j14, (i14 & 16) != 0 ? null : function1, (i14 & 32) != 0 ? null : function0);
    }

    @NotNull
    /* renamed from: j */
    public static final Modifier m245656j(@NotNull Modifier modifier, float f14, @NotNull Function1<? super Boolean, Unit> onVisibilityChanged) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(onVisibilityChanged, "onVisibilityChanged");
        return m245655i(modifier, "", null, f14, 0L, onVisibilityChanged, null, 42, null);
    }

    /* renamed from: k */
    public static /* synthetic */ Modifier m245657k(Modifier modifier, float f14, Function1 function1, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = 0.5f;
        }
        return m245656j(modifier, f14, function1);
    }
}
