package com.expediagroup.egds.components.core.composables;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2744g3;
import androidx.compose.material.C2749h3;
import androidx.compose.material.C2779m3;
import androidx.compose.material.C2784n3;
import androidx.compose.material.C2789o3;
import androidx.compose.material.FractionalThreshold;
import androidx.compose.material.InterfaceC2717b4;
import androidx.compose.material.InterfaceC2728d3;
import androidx.compose.material.SnackbarKt;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.C3351x0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cb3.C7835a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18526k;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import db3.C21585p;
import db3.EGDSColorTheme;
import du3.C23268a;
import java.util.Map;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C72522f;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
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
import p165d1.C21067m;
import p165d1.C21068n;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import p724x1.TextStyle;
import sb3.EnumC68193r;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: EGDSToast.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a8\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a9\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a)\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a5\u0010\u0014\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001f\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u000f\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u000f\u0010\u001d\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001d\u0010\u001c\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006 ²\u0006\u000e\u0010\u001f\u001a\u00020\u001e8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/material/d3;", "data", "Lsb3/r;", "toastType", "Ll2/h;", "offset", "Lkotlin/Function0;", "", "onAction", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/material/d3;Lsb3/r;FLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/material/h3;", "snackBarHostState", "onDismiss", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/material/h3;Lsb3/r;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "b", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material/h3;Lsb3/r;Landroidx/compose/runtime/a;II)V", "e", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material/h3;Lsb3/r;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", PillElement.JSON_PROPERTY_LABEL, "d", "(Ljava/lang/String;Lsb3/r;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/graphics/Color;", "l", "(Landroidx/compose/runtime/a;I)J", "k", "Ld1/m;", "size", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.w0 */
/* loaded from: classes7.dex */
public final class C18467w0 {

    /* compiled from: EGDSToast.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.w0$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final a f58415d = new a();

        public a() {
            super(1);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSToast.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.w0$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2728d3 f58416d;

        /* renamed from: e */
        public final /* synthetic */ C3143y f58417e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f58418f;

        /* renamed from: g */
        public final /* synthetic */ EnumC68193r f58419g;

        /* compiled from: EGDSToast.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: com.expediagroup.egds.components.core.composables.w0$b$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f58420d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Function0<Unit> function0) {
                super(0);
                this.f58420d = function0;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f58420d.invoke();
            }
        }

        /* compiled from: EGDSToast.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.EGDSToastKt$EGDSSnackBar$1$2$1$2$1", m123675f = "EGDSToast.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expediagroup.egds.components.core.composables.w0$b$b, reason: collision with other inner class name */
        public static final class C89587b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f58421d;

            /* renamed from: e */
            public final /* synthetic */ EnumC68193r f58422e;

            /* renamed from: f */
            public final /* synthetic */ C3143y f58423f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89587b(EnumC68193r enumC68193r, C3143y c3143y, Continuation<? super C89587b> continuation) {
                super(2, continuation);
                this.f58422e = enumC68193r;
                this.f58423f = c3143y;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new C89587b(this.f58422e, this.f58423f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                C23268a.m68194g();
                if (this.f58421d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                if (this.f58422e != EnumC68193r.f272842d) {
                    this.f58423f.m13095g();
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C89587b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC2728d3 interfaceC2728d3, C3143y c3143y, Function0<Unit> function0, EnumC68193r enumC68193r) {
            super(2);
            this.f58416d = interfaceC2728d3;
            this.f58417e = c3143y;
            this.f58418f = function0;
            this.f58419g = enumC68193r;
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
                C3049b.m12472S(1385646644, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSSnackBar.<anonymous>.<anonymous> (EGDSToast.kt:80)");
            }
            String actionLabel = this.f58416d.getActionLabel();
            if (actionLabel != null) {
                C3143y c3143y = this.f58417e;
                Function0<Unit> function0 = this.f58418f;
                EnumC68193r enumC68193r = this.f58419g;
                AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null);
                Modifier modifierM6657c = FocusableKt.m6657c(C3144z.m13102a(Modifier.INSTANCE, c3143y), false, null, 3, null);
                interfaceC3048a.mo12271u(1790571579);
                boolean zMo12268t = interfaceC3048a.mo12268t(function0);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(function0);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                EGDSButtonKt.m45618g(tertiary, (Function0) objMo12199O, modifierM6657c, null, actionLabel, null, true, false, false, null, interfaceC3048a, 1572870, 936);
                Unit unit = Unit.f159932a;
                interfaceC3048a.mo12271u(1790580520);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(enumC68193r);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new C89587b(enumC68193r, c3143y, null);
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C90423g0.m167427g(unit, (Function2) objMo12199O2, interfaceC3048a, 70);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSToast.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.w0$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2728d3 f58424d;

        /* renamed from: e */
        public final /* synthetic */ EnumC68193r f58425e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC2728d3 interfaceC2728d3, EnumC68193r enumC68193r) {
            super(2);
            this.f58424d = interfaceC2728d3;
            this.f58425e = enumC68193r;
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
                C3049b.m12472S(-1162751814, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSSnackBar.<anonymous>.<anonymous> (EGDSToast.kt:77)");
            }
            C18467w0.m46482d(this.f58424d.getMessage(), this.f58425e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSToast.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.w0$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2728d3 f58426d;

        /* renamed from: e */
        public final /* synthetic */ EnumC68193r f58427e;

        /* renamed from: f */
        public final /* synthetic */ float f58428f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f58429g;

        /* renamed from: h */
        public final /* synthetic */ int f58430h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC2728d3 interfaceC2728d3, EnumC68193r enumC68193r, float f14, Function0<Unit> function0, int i14) {
            super(2);
            this.f58426d = interfaceC2728d3;
            this.f58427e = enumC68193r;
            this.f58428f = f14;
            this.f58429g = function0;
            this.f58430h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18467w0.m46479a(this.f58426d, this.f58427e, this.f58428f, this.f58429g, interfaceC3048a, C53512x1.m167679a(this.f58430h | 1));
        }
    }

    /* compiled from: EGDSToast.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.w0$e */
    public static final class e extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final e f58431d = new e();

        public e() {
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

    /* compiled from: EGDSToast.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.w0$f */
    public static final class f extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2749h3 f58432d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f58433e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C2749h3 c2749h3, Function0<Unit> function0) {
            super(0);
            this.f58432d = c2749h3;
            this.f58433e = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            InterfaceC2728d3 interfaceC2728d3M10860b = this.f58432d.m10860b();
            if (interfaceC2728d3M10860b != null) {
                interfaceC2728d3M10860b.dismiss();
            }
            this.f58433e.invoke();
        }
    }

    /* compiled from: EGDSToast.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.w0$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f58434d;

        /* renamed from: e */
        public final /* synthetic */ C2749h3 f58435e;

        /* renamed from: f */
        public final /* synthetic */ EnumC68193r f58436f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f58437g;

        /* renamed from: h */
        public final /* synthetic */ int f58438h;

        /* renamed from: i */
        public final /* synthetic */ int f58439i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Modifier modifier, C2749h3 c2749h3, EnumC68193r enumC68193r, Function0<Unit> function0, int i14, int i15) {
            super(2);
            this.f58434d = modifier;
            this.f58435e = c2749h3;
            this.f58436f = enumC68193r;
            this.f58437g = function0;
            this.f58438h = i14;
            this.f58439i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18467w0.m46481c(this.f58434d, this.f58435e, this.f58436f, this.f58437g, interfaceC3048a, C53512x1.m167679a(this.f58438h | 1), this.f58439i);
        }
    }

    /* compiled from: EGDSToast.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.w0$h */
    public static final class h extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2749h3 f58440d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C2749h3 c2749h3) {
            super(0);
            this.f58440d = c2749h3;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            InterfaceC2728d3 interfaceC2728d3M10860b = this.f58440d.m10860b();
            if (interfaceC2728d3M10860b != null) {
                interfaceC2728d3M10860b.performAction();
            }
        }
    }

    /* compiled from: EGDSToast.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.w0$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f58441d;

        /* renamed from: e */
        public final /* synthetic */ C2749h3 f58442e;

        /* renamed from: f */
        public final /* synthetic */ EnumC68193r f58443f;

        /* renamed from: g */
        public final /* synthetic */ int f58444g;

        /* renamed from: h */
        public final /* synthetic */ int f58445h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Modifier modifier, C2749h3 c2749h3, EnumC68193r enumC68193r, int i14, int i15) {
            super(2);
            this.f58441d = modifier;
            this.f58442e = c2749h3;
            this.f58443f = enumC68193r;
            this.f58444g = i14;
            this.f58445h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18467w0.m46480b(this.f58441d, this.f58442e, this.f58443f, interfaceC3048a, C53512x1.m167679a(this.f58444g | 1), this.f58445h);
        }
    }

    /* compiled from: EGDSToast.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.w0$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f58446d;

        /* renamed from: e */
        public final /* synthetic */ EnumC68193r f58447e;

        /* renamed from: f */
        public final /* synthetic */ int f58448f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, EnumC68193r enumC68193r, int i14) {
            super(2);
            this.f58446d = str;
            this.f58447e = enumC68193r;
            this.f58448f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18467w0.m46482d(this.f58446d, this.f58447e, interfaceC3048a, C53512x1.m167679a(this.f58448f | 1));
        }
    }

    /* compiled from: EGDSToast.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.w0$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f58449d;

        /* renamed from: e */
        public final /* synthetic */ C2749h3 f58450e;

        /* renamed from: f */
        public final /* synthetic */ EnumC68193r f58451f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f58452g;

        /* renamed from: h */
        public final /* synthetic */ int f58453h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Modifier modifier, C2749h3 c2749h3, EnumC68193r enumC68193r, Function0<Unit> function0, int i14) {
            super(2);
            this.f58449d = modifier;
            this.f58450e = c2749h3;
            this.f58451f = enumC68193r;
            this.f58452g = function0;
            this.f58453h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18467w0.m46483e(this.f58449d, this.f58450e, this.f58451f, this.f58452g, interfaceC3048a, C53512x1.m167679a(this.f58453h | 1));
        }
    }

    /* compiled from: EGDSToast.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.w0$l */
    public static final class l extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ C2789o3<EnumC18431g1> f58454d;

        /* renamed from: e */
        public final /* synthetic */ C2749h3 f58455e;

        /* compiled from: EGDSToast.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: com.expediagroup.egds.components.core.composables.w0$l$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f58456a;

            static {
                int[] iArr = new int[EnumC18431g1.values().length];
                try {
                    iArr[EnumC18431g1.f56856f.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC18431g1.f56854d.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f58456a = iArr;
            }
        }

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"com/expediagroup/egds/components/core/composables/w0$l$b", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: com.expediagroup.egds.components.core.composables.w0$l$b */
        public static final class b implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ C2789o3 f58457a;

            /* renamed from: b */
            public final /* synthetic */ C2749h3 f58458b;

            public b(C2789o3 c2789o3, C2749h3 c2749h3) {
                this.f58457a = c2789o3;
                this.f58458b = c2749h3;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                InterfaceC2728d3 interfaceC2728d3M10860b;
                int i14 = a.f58456a[((EnumC18431g1) this.f58457a.m11070o()).ordinal()];
                if ((i14 == 1 || i14 == 2) && (interfaceC2728d3M10860b = this.f58458b.m10860b()) != null) {
                    interfaceC2728d3M10860b.dismiss();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(C2789o3<EnumC18431g1> c2789o3, C2749h3 c2749h3) {
            super(1);
            this.f58454d = c2789o3;
            this.f58455e = c2749h3;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            return new b(this.f58454d, this.f58455e);
        }
    }

    /* compiled from: EGDSToast.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ll2/r;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.w0$m */
    public static final class m extends Lambda implements Function1<C42769r, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<C21067m> f58459d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(InterfaceC53449i1<C21067m> interfaceC53449i1) {
            super(1);
            this.f58459d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m46492a(long j14) {
            C18467w0.m46485g(this.f58459d, C21068n.m61976a(C42769r.m134846g(j14), C42769r.m134845f(j14)));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C42769r c42769r) {
            m46492a(c42769r.getPackedValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSToast.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lcom/expediagroup/egds/components/core/composables/g1;", "<anonymous parameter 0>", "<anonymous parameter 1>", "Landroidx/compose/material/b4;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/expediagroup/egds/components/core/composables/g1;Lcom/expediagroup/egds/components/core/composables/g1;)Landroidx/compose/material/b4;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.w0$n */
    public static final class n extends Lambda implements Function2<EnumC18431g1, EnumC18431g1, InterfaceC2717b4> {

        /* renamed from: d */
        public static final n f58460d = new n();

        public n() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC2717b4 invoke(@NotNull EnumC18431g1 enumC18431g1, @NotNull EnumC18431g1 enumC18431g12) {
            Intrinsics.checkNotNullParameter(enumC18431g1, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(enumC18431g12, "<anonymous parameter 1>");
            return new FractionalThreshold(0.3f);
        }
    }

    /* compiled from: EGDSToast.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/material/d3;", "data", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/material/d3;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.w0$o */
    public static final class o extends Lambda implements Function3<InterfaceC2728d3, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC68193r f58461d;

        /* renamed from: e */
        public final /* synthetic */ float f58462e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f58463f;

        /* compiled from: EGDSToast.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: com.expediagroup.egds.components.core.composables.w0$o$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f58464d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Function0<Unit> function0) {
                super(0);
                this.f58464d = function0;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f58464d.invoke();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(EnumC68193r enumC68193r, float f14, Function0<Unit> function0) {
            super(3);
            this.f58461d = enumC68193r;
            this.f58462e = f14;
            this.f58463f = function0;
        }

        /* renamed from: a */
        public final void m46494a(@NotNull InterfaceC2728d3 data, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(data, "data");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-835201721, i14, -1, "com.expediagroup.egds.components.core.composables.SnackBarHostProxy.<anonymous>.<anonymous> (EGDSToast.kt:183)");
            }
            EnumC68193r enumC68193r = this.f58461d;
            float f14 = this.f58462e;
            interfaceC3048a.mo12271u(538009291);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f58463f);
            Function0<Unit> function0 = this.f58463f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(function0);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18467w0.m46479a(data, enumC68193r, f14, (Function0) objMo12199O, interfaceC3048a, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2728d3 interfaceC2728d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m46494a(interfaceC2728d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSToast.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.w0$p */
    public static final class p extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f58465d;

        /* renamed from: e */
        public final /* synthetic */ C2749h3 f58466e;

        /* renamed from: f */
        public final /* synthetic */ EnumC68193r f58467f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f58468g;

        /* renamed from: h */
        public final /* synthetic */ int f58469h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Modifier modifier, C2749h3 c2749h3, EnumC68193r enumC68193r, Function0<Unit> function0, int i14) {
            super(2);
            this.f58465d = modifier;
            this.f58466e = c2749h3;
            this.f58467f = enumC68193r;
            this.f58468g = function0;
            this.f58469h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18467w0.m46483e(this.f58465d, this.f58466e, this.f58467f, this.f58468g, interfaceC3048a, C53512x1.m167679a(this.f58469h | 1));
        }
    }

    /* compiled from: EGDSToast.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.w0$q */
    public /* synthetic */ class q {

        /* renamed from: a */
        public static final /* synthetic */ int[] f58470a;

        static {
            int[] iArr = new int[EnumC68193r.values().length];
            try {
                iArr[EnumC68193r.f272843e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC68193r.f272844f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC68193r.f272842d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f58470a = iArr;
        }
    }

    /* renamed from: a */
    public static final void m46479a(@NotNull InterfaceC2728d3 data, @NotNull EnumC68193r toastType, float f14, @NotNull Function0<Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(toastType, "toastType");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1762569509);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1762569509, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSSnackBar (EGDSToast.kt:56)");
        }
        interfaceC3048aMo12172C.mo12271u(199739833);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C3143y();
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        C3143y c3143y = (C3143y) objMo12199O;
        interfaceC3048aMo12172C.mo12262r();
        Modifier.Companion companion = Modifier.INSTANCE;
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48153F6(interfaceC3048aMo12172C, i15), 0.0f, c18518c.m48153F6(interfaceC3048aMo12172C, i15), c18518c.m48145E6(interfaceC3048aMo12172C, i15), 2, null);
        InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
        long jM46489k = m46489k(interfaceC3048aMo12172C, 0);
        SnackbarKt.m10556c(C3519q2.m15206a(C2066z0.m7644e(C2043r1.m7559C(C77028m.m241497e(companion, true, a.f58415d), 0.0f, c18518c.m48137D6(interfaceC3048aMo12172C, i15), 1, null), f14, 0.0f, 2, null), "EGDSToast"), C76975c.m241308e(1385646644, true, new b(data, c3143y, onAction, toastType), interfaceC3048aMo12172C, 54), toastType == EnumC68193r.f272844f, C2329e.m8720d(c18518c.m48129C6(interfaceC3048aMo12172C, i15)), jM46489k, 0L, C18526k.f60332a.m48615h(interfaceC3048aMo12172C, C18526k.f60333b).getElevation(), C76975c.m241308e(-1162751814, true, new c(data, toastType), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 12582960, 32);
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(data, toastType, f14, onAction, i14));
        }
    }

    /* renamed from: b */
    public static final void m46480b(Modifier modifier, @NotNull C2749h3 snackBarHostState, @NotNull EnumC68193r toastType, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        Modifier modifier2;
        Intrinsics.checkNotNullParameter(snackBarHostState, "snackBarHostState");
        Intrinsics.checkNotNullParameter(toastType, "toastType");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(707767545);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(snackBarHostState) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(toastType) ? 256 : 128;
        }
        if ((i16 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(707767545, i16, -1, "com.expediagroup.egds.components.core.composables.EGDSSnackBarHost (EGDSToast.kt:138)");
            }
            interfaceC3048aMo12172C.mo12271u(1402066602);
            boolean z14 = (i16 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new h(snackBarHostState);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifier4 = modifier3;
            m46483e(modifier4, snackBarHostState, toastType, (Function0) objMo12199O, interfaceC3048aMo12172C, i16 & 1022);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new i(modifier2, snackBarHostState, toastType, i14, i15));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    @kotlin.Deprecated
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46481c(androidx.compose.p019ui.Modifier r13, @org.jetbrains.annotations.NotNull androidx.compose.material.C2749h3 r14, @org.jetbrains.annotations.NotNull sb3.EnumC68193r r15, kotlin.jvm.functions.Function0<kotlin.Unit> r16, androidx.compose.runtime.InterfaceC3048a r17, int r18, int r19) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18467w0.m46481c(androidx.compose.ui.Modifier, androidx.compose.material.h3, sb3.r, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final void m46482d(String str, EnumC68193r enumC68193r, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Modifier modifierM7352o;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-718468847);
        if ((i14 & 14) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC68193r) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-718468847, i15, -1, "com.expediagroup.egds.components.core.composables.SnackBarContent (EGDSToast.kt:210)");
            }
            long jM46490l = m46490l(interfaceC3048aMo12172C, 0);
            TextStyle textStyleM32277c = C7835a.m32277c(C72522f.f292892a.m228461K0(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 0);
            int i16 = q.f58470a[enumC68193r.ordinal()];
            if (i16 == 1) {
                interfaceC3048aMo12172C.mo12271u(922994734);
                modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, C18518c.f60317a.m48113A6(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null);
                interfaceC3048aMo12172C.mo12262r();
            } else if (i16 == 2) {
                interfaceC3048aMo12172C.mo12271u(923203178);
                modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48121B6(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (i16 != 3) {
                    interfaceC3048aMo12172C.mo12271u(445158894);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(923408460);
                interfaceC3048aMo12172C.mo12262r();
                modifierM7352o = Modifier.INSTANCE;
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, modifierM7352o, jM46490l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleM32277c, interfaceC3048a2, i15 & 14, 0, 65528);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new j(str, enumC68193r, i14));
        }
    }

    /* renamed from: e */
    public static final void m46483e(Modifier modifier, C2749h3 c2749h3, EnumC68193r enumC68193r, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Modifier modifier2;
        EnumC68193r enumC68193r2;
        Function0<Unit> function02;
        InterfaceC3048a interfaceC3048a2;
        float f14;
        Modifier modifierM11036g;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1712508404);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c2749h3) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC68193r) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            enumC68193r2 = enumC68193r;
            function02 = function0;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1712508404, i15, -1, "com.expediagroup.egds.components.core.composables.SnackBarHostProxy (EGDSToast.kt:155)");
            }
            if (c2749h3.m10860b() == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new k(modifier, c2749h3, enumC68193r, function0, i14));
                    return;
                }
                return;
            }
            modifier2 = modifier;
            enumC68193r2 = enumC68193r;
            function02 = function0;
            interfaceC3048aMo12172C.mo12271u(409874497);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(C21067m.m61962c(C21067m.INSTANCE.m61975b()), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            EnumC18431g1 enumC18431g1 = EnumC18431g1.f56855e;
            C2789o3 c2789o3M11035f = C2784n3.m11035f(enumC18431g1, null, null, interfaceC3048aMo12172C, 6, 6);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            long jM46484f = m46484f(interfaceC53449i1);
            interfaceC3048a2.mo12271u(409878602);
            boolean zMo12286z = interfaceC3048a2.mo12286z(jM46484f);
            Object objMo12199O2 = interfaceC3048a2.mo12199O();
            if (zMo12286z || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = Float.valueOf(C21067m.m61968i(m46484f(interfaceC53449i1)) == 0.0f ? 1.0f : C21067m.m61968i(m46484f(interfaceC53449i1)));
                interfaceC3048a2.mo12187I(objMo12199O2);
            }
            float fFloatValue = ((Number) objMo12199O2).floatValue();
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(409881617);
            if (c2789o3M11035f.m11078w()) {
                Unit unit = Unit.f159932a;
                f14 = 0.0f;
                interfaceC3048a2.mo12271u(409883843);
                boolean zMo12268t = interfaceC3048a2.mo12268t(c2789o3M11035f) | ((i15 & 112) == 32);
                Object objMo12199O3 = interfaceC3048a2.mo12199O();
                if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new l(c2789o3M11035f, c2749h3);
                    interfaceC3048a2.mo12187I(objMo12199O3);
                }
                interfaceC3048a2.mo12262r();
                C90423g0.m167423c(unit, (Function1) objMo12199O3, interfaceC3048a2, 6);
            } else {
                f14 = 0.0f;
            }
            interfaceC3048a2.mo12262r();
            float fMo6766x = ((InterfaceC42755d) interfaceC3048a2.mo12231e(C3448c1.m14926g())).mo6766x(c2789o3M11035f.m11074s().getValue().floatValue());
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifier2);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            int i16 = i15;
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier.Companion companion4 = Modifier.INSTANCE;
            Modifier modifierMo7508d = c2024l.mo7508d(companion4, companion2.m12799b());
            interfaceC3048a2.mo12271u(1941748178);
            Object objMo12199O4 = interfaceC3048a2.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new m(interfaceC53449i1);
                interfaceC3048a2.mo12187I(objMo12199O4);
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C3351x0.m14163a(modifierMo7508d, (Function1) objMo12199O4), "egds_snackbar_host");
            if (enumC68193r2 == EnumC68193r.f272842d) {
                Map mapM123594n = C41077t.m123594n(TuplesKt.m122991a(Float.valueOf(-fFloatValue), EnumC18431g1.f56854d), TuplesKt.m122991a(Float.valueOf(f14), enumC18431g1), TuplesKt.m122991a(Float.valueOf(fFloatValue), EnumC18431g1.f56856f));
                modifierM11036g = C2784n3.m11036g(companion4, c2789o3M11035f, mapM123594n, EnumC1906c0.Horizontal, (440 & 8) != 0, (440 & 16) != 0 ? false : false, (440 & 32) != 0 ? null : null, (440 & 64) != 0 ? C2784n3.c.f15127d : n.f58460d, (440 & 128) != 0 ? C2779m3.m11017d(C2779m3.f15098a, mapM123594n.keySet(), 0.0f, 0.0f, 6, null) : null, (440 & 256) != 0 ? C2779m3.f15098a.m11019b() : 0.0f);
            } else {
                modifierM11036g = modifier2;
            }
            C2744g3.m10834b(c2749h3, modifierM15206a.then(modifierM11036g), C76975c.m241308e(-835201721, true, new o(enumC68193r2, fMo6766x, function02), interfaceC3048a2, 54), interfaceC3048a2, ((i16 >> 3) & 14) | 384, 0);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new p(modifier2, c2749h3, enumC68193r2, function02, i14));
        }
    }

    /* renamed from: f */
    public static final long m46484f(InterfaceC53449i1<C21067m> interfaceC53449i1) {
        return interfaceC53449i1.getValue().getPackedValue();
    }

    /* renamed from: g */
    public static final void m46485g(InterfaceC53449i1<C21067m> interfaceC53449i1, long j14) {
        interfaceC53449i1.setValue(C21067m.m61962c(j14));
    }

    /* renamed from: k */
    public static final long m46489k(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1868754399);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1868754399, i14, -1, "com.expediagroup.egds.components.core.composables.toastBackgroundColor (EGDSToast.kt:243)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getInverseSurface()) : null;
        long jM47019Ko = colorM13116j == null ? C18516a.f60310a.m47019Ko(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47019Ko;
    }

    /* renamed from: l */
    public static final long m46490l(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-421436441);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-421436441, i14, -1, "com.expediagroup.egds.components.core.composables.toastContentTextColor (EGDSToast.kt:239)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getInverseOnSurface()) : null;
        long jM47045Lo = colorM13116j == null ? C18516a.f60310a.m47045Lo(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47045Lo;
    }
}
