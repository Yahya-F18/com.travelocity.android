package com.expediagroup.egds.components.search_experience.composables;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.compose.animation.AbstractC1840u;
import androidx.compose.animation.AbstractC1844w;
import androidx.compose.animation.C1811f;
import androidx.compose.animation.EnumC1831p;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.gestures.C1934q0;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.C53423d0;
import kotlin.C53512x1;
import kotlin.C76888c1;
import kotlin.C76960v1;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC76910i;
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
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p226f1.InterfaceC26244f;
import p421m1.InterfaceC45853e0;
import p658v0.C76975c;

/* compiled from: FullScreenOverlay.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a \u0001\u0010\u0015\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2'\u0010\u0014\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00010\u000eH\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001aD\u0010\u001d\u001a\u00020\u00012\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0003ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0015\u0010!\u001a\u0004\u0018\u00010 *\u00020\u001fH\u0001¢\u0006\u0004\b!\u0010\"\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006$²\u0006\f\u0010#\u001a\u00020\u001a8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lkotlin/Function0;", "", "onBackPressed", "", "insetTopPaddingEnabled", "insetBottomPaddingEnabled", "useScrim", "visible", "postExitAnimationEvent", "preExitAnimationEvent", "Landroidx/compose/animation/u;", "enter", "Landroidx/compose/animation/w;", "exit", "Lkotlin/Function1;", "Lv/v1;", "Landroidx/compose/animation/p;", "Lkotlin/ParameterName;", "name", "transition", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function0;ZZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/u;Landroidx/compose/animation/w;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/graphics/Color;", "color", "Lv/i;", "", "animationSpec", "onDismiss", "b", "(JZLv/i;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Landroid/content/Context;", "Landroid/app/Activity;", PhoneLaunchActivity.TAG, "(Landroid/content/Context;)Landroid/app/Activity;", "alpha", "search-experience_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.search_experience.composables.a */
/* loaded from: classes9.dex */
public final class C18511a {

    /* compiled from: FullScreenOverlay.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.search_experience.composables.a$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final a f59909d = new a();

        public a() {
            super(0);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }
    }

    /* compiled from: FullScreenOverlay.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.search_experience.composables.a$b */
    public static final class b extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final b f59910d = new b();

        public b() {
            super(0);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }
    }

    /* compiled from: FullScreenOverlay.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.search_experience.composables.a$c */
    public static final class c extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ FullScreenOverlay f59911d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f59912e;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"com/expediagroup/egds/components/search_experience/composables/a$c$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: com.expediagroup.egds.components.search_experience.composables.a$c$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ FullScreenOverlay f59913a;

            /* renamed from: b */
            public final /* synthetic */ Function0 f59914b;

            public a(FullScreenOverlay fullScreenOverlay, Function0 function0) {
                this.f59913a = fullScreenOverlay;
                this.f59914b = function0;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f59913a.m46720b();
                this.f59914b.invoke();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(FullScreenOverlay fullScreenOverlay, Function0<Unit> function0) {
            super(1);
            this.f59911d = fullScreenOverlay;
            this.f59912e = function0;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            this.f59911d.m46723e();
            return new a(this.f59911d, this.f59912e);
        }
    }

    /* compiled from: FullScreenOverlay.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.search_experience.composables.a$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f59915d;

        /* renamed from: e */
        public final /* synthetic */ boolean f59916e;

        /* renamed from: f */
        public final /* synthetic */ boolean f59917f;

        /* renamed from: g */
        public final /* synthetic */ boolean f59918g;

        /* renamed from: h */
        public final /* synthetic */ boolean f59919h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f59920i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f59921j;

        /* renamed from: k */
        public final /* synthetic */ AbstractC1840u f59922k;

        /* renamed from: l */
        public final /* synthetic */ AbstractC1844w f59923l;

        /* renamed from: m */
        public final /* synthetic */ Function3<C76960v1<EnumC1831p>, InterfaceC3048a, Integer, Unit> f59924m;

        /* renamed from: n */
        public final /* synthetic */ int f59925n;

        /* renamed from: o */
        public final /* synthetic */ int f59926o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Function0<Unit> function0, boolean z14, boolean z15, boolean z16, boolean z17, Function0<Unit> function02, Function0<Unit> function03, AbstractC1840u abstractC1840u, AbstractC1844w abstractC1844w, Function3<? super C76960v1<EnumC1831p>, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15) {
            super(2);
            this.f59915d = function0;
            this.f59916e = z14;
            this.f59917f = z15;
            this.f59918g = z16;
            this.f59919h = z17;
            this.f59920i = function02;
            this.f59921j = function03;
            this.f59922k = abstractC1840u;
            this.f59923l = abstractC1844w;
            this.f59924m = function3;
            this.f59925n = i14;
            this.f59926o = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18511a.m46725a(this.f59915d, this.f59916e, this.f59917f, this.f59918g, this.f59919h, this.f59920i, this.f59921j, this.f59922k, this.f59923l, this.f59924m, interfaceC3048a, C53512x1.m167679a(this.f59925n | 1), this.f59926o);
        }
    }

    /* compiled from: FullScreenOverlay.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.search_experience.composables.a$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f59927d;

        /* renamed from: e */
        public final /* synthetic */ C76888c1<Boolean> f59928e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f59929f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC1840u f59930g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC1844w f59931h;

        /* renamed from: i */
        public final /* synthetic */ Function3<C76960v1<EnumC1831p>, InterfaceC3048a, Integer, Unit> f59932i;

        /* compiled from: FullScreenOverlay.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: com.expediagroup.egds.components.search_experience.composables.a$e$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f59933d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Function0<Unit> function0) {
                super(0);
                this.f59933d = function0;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f59933d.invoke();
            }
        }

        /* compiled from: FullScreenOverlay.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/animation/g;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/animation/g;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.search_experience.composables.a$e$b */
        public static final class b extends Lambda implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function3<C76960v1<EnumC1831p>, InterfaceC3048a, Integer, Unit> f59934d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(Function3<? super C76960v1<EnumC1831p>, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
                super(3);
                this.f59934d = function3;
            }

            /* renamed from: a */
            public final void m46732a(@NotNull InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1982114471, i14, -1, "com.expediagroup.egds.components.search_experience.composables.FullScreenOverlayWithAnimation.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FullScreenOverlay.kt:151)");
                }
                this.f59934d.invoke(AnimatedVisibility.mo6354a(), interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
                m46732a(interfaceC1813g, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(boolean z14, C76888c1<Boolean> c76888c1, Function0<Unit> function0, AbstractC1840u abstractC1840u, AbstractC1844w abstractC1844w, Function3<? super C76960v1<EnumC1831p>, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            super(2);
            this.f59927d = z14;
            this.f59928e = c76888c1;
            this.f59929f = function0;
            this.f59930g = abstractC1840u;
            this.f59931h = abstractC1844w;
            this.f59932i = function3;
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
                C3049b.m12472S(-658358833, i14, -1, "com.expediagroup.egds.components.search_experience.composables.FullScreenOverlayWithAnimation.<anonymous>.<anonymous>.<anonymous> (FullScreenOverlay.kt:141)");
            }
            interfaceC3048a.mo12271u(1613844123);
            if (this.f59927d) {
                boolean zBooleanValue = this.f59928e.mo240898b().booleanValue();
                interfaceC3048a.mo12271u(1613846643);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f59929f);
                Function0<Unit> function0 = this.f59929f;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(function0);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C18511a.m46726b(0L, zBooleanValue, null, (Function0) objMo12199O, interfaceC3048a, 0, 5);
            }
            interfaceC3048a.mo12262r();
            C1811f.m6366f(this.f59928e, null, this.f59930g, this.f59931h, null, C76975c.m241308e(1982114471, true, new b(this.f59932i), interfaceC3048a, 54), interfaceC3048a, C76888c1.f312130d | 196608, 18);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: FullScreenOverlay.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.search_experience.composables.FullScreenOverlayKt$Scrim$1$1", m123675f = "FullScreenOverlay.kt", m123676l = {182}, m123677m = "invokeSuspend")
    /* renamed from: com.expediagroup.egds.components.search_experience.composables.a$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f59935d;

        /* renamed from: e */
        public /* synthetic */ Object f59936e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f59937f;

        /* compiled from: FullScreenOverlay.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: com.expediagroup.egds.components.search_experience.composables.a$f$a */
        public static final class a extends Lambda implements Function1<C21061g, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f59938d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Function0<Unit> function0) {
                super(1);
                this.f59938d = function0;
            }

            /* renamed from: a */
            public final void m46733a(long j14) {
                this.f59938d.invoke();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g) {
                m46733a(c21061g.getPackedValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Function0<Unit> function0, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f59937f = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            f fVar = new f(this.f59937f, continuation);
            fVar.f59936e = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f59935d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f59936e;
                a aVar = new a(this.f59937f);
                this.f59935d = 1;
                if (C1934q0.m7069j(interfaceC45853e0, null, null, null, aVar, this, 7, null) == objM68194g) {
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
            return ((f) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FullScreenOverlay.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.search_experience.composables.a$g */
    public static final class g extends Lambda implements Function1<InterfaceC26244f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ long f59939d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<Float> f59940e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(long j14, InterfaceC53426d3<Float> interfaceC53426d3) {
            super(1);
            this.f59939d = j14;
            this.f59940e = interfaceC53426d3;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f Canvas) {
            Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
            InterfaceC26244f.m77888i1(Canvas, this.f59939d, 0L, 0L, C18511a.m46727c(this.f59940e), null, null, 0, 118, null);
        }
    }

    /* compiled from: FullScreenOverlay.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.search_experience.composables.a$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ long f59941d;

        /* renamed from: e */
        public final /* synthetic */ boolean f59942e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC76910i<Float> f59943f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f59944g;

        /* renamed from: h */
        public final /* synthetic */ int f59945h;

        /* renamed from: i */
        public final /* synthetic */ int f59946i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(long j14, boolean z14, InterfaceC76910i<Float> interfaceC76910i, Function0<Unit> function0, int i14, int i15) {
            super(2);
            this.f59941d = j14;
            this.f59942e = z14;
            this.f59943f = interfaceC76910i;
            this.f59944g = function0;
            this.f59945h = i14;
            this.f59946i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18511a.m46726b(this.f59941d, this.f59942e, this.f59943f, this.f59944g, interfaceC3048a, C53512x1.m167679a(this.f59945h | 1), this.f59946i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:184:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0118  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46725a(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r21, boolean r22, boolean r23, boolean r24, boolean r25, kotlin.jvm.functions.Function0<kotlin.Unit> r26, kotlin.jvm.functions.Function0<kotlin.Unit> r27, androidx.compose.animation.AbstractC1840u r28, androidx.compose.animation.AbstractC1844w r29, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super kotlin.C76960v1<androidx.compose.animation.EnumC1831p>, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 735
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.search_experience.composables.C18511a.m46725a(kotlin.jvm.functions.Function0, boolean, boolean, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.animation.u, androidx.compose.animation.w, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46726b(long r24, boolean r26, kotlin.InterfaceC76910i<java.lang.Float> r27, kotlin.jvm.functions.Function0<kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, int r30, int r31) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.search_experience.composables.C18511a.m46726b(long, boolean, v.i, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final float m46727c(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* renamed from: f */
    public static final Activity m46730f(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(context, "getBaseContext(...)");
        }
        return null;
    }
}
