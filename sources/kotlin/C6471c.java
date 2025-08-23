package kotlin;

import androidx.compose.animation.EnumC1831p;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.gestures.C1945w;
import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.gestures.InterfaceC1949y;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3091s;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cf3.C8145a;
import cf3.SheetGrabberAttr;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.search_experience.C18507R;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import ju3.C38171b;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C76954t1;
import kotlin.C76960v1;
import kotlin.InterfaceC53429e1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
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
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p607t1.C71327f;
import xv3.InterfaceC84103o0;

/* compiled from: EGDSTeamBottomSheetModalDialog.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\u001ay\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0019²\u0006\u000e\u0010\u0015\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0017\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0018\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcf3/a;", "sheetState", "", "useScrim", "Lcf3/d;", "sheetGrabberAttr", "insetTopPaddingEnabled", "insetBottomPaddingEnabled", "Lkotlin/Function0;", "", "onDismiss", "onBackPressed", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Lcf3/a;ZLcf3/d;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "attr", PhoneLaunchActivity.TAG, "(Lcf3/d;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/material/g2;", "prevSheetValue", "", "expandedY", "offsetY", "search-experience_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bf3.c */
/* loaded from: classes9.dex */
public final class C6471c {

    /* compiled from: EGDSTeamBottomSheetModalDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.c$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final a f33677d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* compiled from: EGDSTeamBottomSheetModalDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.c$b */
    public static final class b extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C8145a f33678d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C8145a c8145a) {
            super(0);
            this.f33678d = c8145a;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f33678d.m33440f();
        }
    }

    /* compiled from: EGDSTeamBottomSheetModalDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.search_experience.composables.EGDSTeamBottomSheetModalDialogKt$EGDSTeamBottomSheetModalDialog$13$1", m123675f = "EGDSTeamBottomSheetModalDialog.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: bf3.c$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f33679d;

        /* renamed from: e */
        public final /* synthetic */ C8145a f33680e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C8145a c8145a, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f33680e = c8145a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new c(this.f33680e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f33679d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f33680e.getInitialVisible()) {
                this.f33680e.m33442h();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSTeamBottomSheetModalDialog.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "fullHeight", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: bf3.c$d */
    public static final class d extends Lambda implements Function1<Integer, Integer> {

        /* renamed from: d */
        public static final d f33681d = new d();

        public d() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m28092a(int i14) {
            return Integer.valueOf(i14);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return m28092a(num.intValue());
        }
    }

    /* compiled from: EGDSTeamBottomSheetModalDialog.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "fullHeight", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: bf3.c$e */
    public static final class e extends Lambda implements Function1<Integer, Integer> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53429e1 f33682d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC53429e1 interfaceC53429e1) {
            super(1);
            this.f33682d = interfaceC53429e1;
        }

        @NotNull
        /* renamed from: a */
        public final Integer m28093a(int i14) {
            return Integer.valueOf(i14 - C38171b.m114355d(C6471c.m28082b(this.f33682d)));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return m28093a(num.intValue());
        }
    }

    /* compiled from: EGDSTeamBottomSheetModalDialog.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.c$f */
    public static final class f extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f33683d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Function0<Unit> function0) {
            super(0);
            this.f33683d = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f33683d.invoke();
        }
    }

    /* compiled from: EGDSTeamBottomSheetModalDialog.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.c$g */
    public static final class g extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f33684d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53429e1 f33685e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53429e1 f33686f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Function0<Unit> function0, InterfaceC53429e1 interfaceC53429e1, InterfaceC53429e1 interfaceC53429e12) {
            super(0);
            this.f33684d = function0;
            this.f33685e = interfaceC53429e1;
            this.f33686f = interfaceC53429e12;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C6471c.m28085e(this.f33685e, 0.0f);
            C6471c.m28083c(this.f33686f, 0.0f);
            this.f33684d.invoke();
        }
    }

    /* compiled from: EGDSTeamBottomSheetModalDialog.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.c$h */
    public static final class h extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3143y f33687d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C3143y c3143y) {
            super(0);
            this.f33687d = c3143y;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f33687d.m13095g();
        }
    }

    /* compiled from: EGDSTeamBottomSheetModalDialog.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lv/v1;", "Landroidx/compose/animation/p;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/v1;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: bf3.c$i */
    public static final class i extends Lambda implements Function3<C76960v1<EnumC1831p>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3143y f33688d;

        /* renamed from: e */
        public final /* synthetic */ C8145a f33689e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f33690f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53429e1 f33691g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53429e1 f33692h;

        /* renamed from: i */
        public final /* synthetic */ SheetGrabberAttr f33693i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f33694j;

        /* compiled from: EGDSTeamBottomSheetModalDialog.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ll2/d;", "Ll2/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/d;)J"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: bf3.c$i$a */
        public static final class a extends Lambda implements Function1<InterfaceC42755d, C42765n> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53429e1 f33695d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC53429e1 interfaceC53429e1) {
                super(1);
                this.f33695d = interfaceC53429e1;
            }

            /* renamed from: a */
            public final long m28095a(@NotNull InterfaceC42755d offset) {
                Intrinsics.checkNotNullParameter(offset, "$this$offset");
                return C42766o.m134819a(0, C38171b.m114355d(C6471c.m28082b(this.f33695d)));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ C42765n invoke(InterfaceC42755d interfaceC42755d) {
                return C42765n.m134802b(m28095a(interfaceC42755d));
            }
        }

        /* compiled from: EGDSTeamBottomSheetModalDialog.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "delta", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: bf3.c$i$b */
        public static final class b extends Lambda implements Function1<Float, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3143y f33696d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53429e1 f33697e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C3143y c3143y, InterfaceC53429e1 interfaceC53429e1) {
                super(1);
                this.f33696d = c3143y;
                this.f33697e = interfaceC53429e1;
            }

            /* renamed from: a */
            public final void m28096a(float f14) {
                if (C6471c.m28082b(this.f33697e) + f14 >= 0.0f) {
                    InterfaceC53429e1 interfaceC53429e1 = this.f33697e;
                    C6471c.m28083c(interfaceC53429e1, C6471c.m28082b(interfaceC53429e1) + f14);
                    this.f33696d.m13095g();
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Float f14) {
                m28096a(f14.floatValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: EGDSTeamBottomSheetModalDialog.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lxv3/o0;", "", "it", "", "<anonymous>", "(Lxv3/o0;F)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @DebugMetadata(m123674c = "com.expediagroup.egds.components.search_experience.composables.EGDSTeamBottomSheetModalDialogKt$EGDSTeamBottomSheetModalDialog$19$3$1", m123675f = "EGDSTeamBottomSheetModalDialog.kt", m123676l = {318}, m123677m = "invokeSuspend")
        /* renamed from: bf3.c$i$c */
        public static final class c extends SuspendLambda implements Function3<InterfaceC84103o0, Float, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f33698d;

            /* renamed from: e */
            public final /* synthetic */ C8145a f33699e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53429e1 f33700f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53429e1 f33701g;

            /* compiled from: EGDSTeamBottomSheetModalDialog.kt */
            @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "value", "<anonymous parameter 1>", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FF)V"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: bf3.c$i$c$a */
            public static final class a extends Lambda implements Function2<Float, Float, Unit> {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC53429e1 f33702d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(InterfaceC53429e1 interfaceC53429e1) {
                    super(2);
                    this.f33702d = interfaceC53429e1;
                }

                /* renamed from: a */
                public final void m28097a(float f14, float f15) {
                    C6471c.m28083c(this.f33702d, f14);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Float f14, Float f15) {
                    m28097a(f14.floatValue(), f15.floatValue());
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C8145a c8145a, InterfaceC53429e1 interfaceC53429e1, InterfaceC53429e1 interfaceC53429e12, Continuation<? super c> continuation) {
                super(3, continuation);
                this.f33699e = c8145a;
                this.f33700f = interfaceC53429e1;
                this.f33701g = interfaceC53429e12;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC84103o0 interfaceC84103o0, Float f14, Continuation<? super Unit> continuation) {
                return invoke(interfaceC84103o0, f14.floatValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f33698d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    if (C6471c.m28082b(this.f33700f) > C6471c.m28084d(this.f33701g) * 0.2d) {
                        this.f33699e.m33440f();
                    } else {
                        float fM28082b = C6471c.m28082b(this.f33700f);
                        a aVar = new a(this.f33700f);
                        this.f33698d = 1;
                        if (C76954t1.m241108e(fM28082b, 0.0f, 0.0f, null, aVar, this, 12, null) == objM68194g) {
                            return objM68194g;
                        }
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return Unit.f159932a;
            }

            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, float f14, Continuation<? super Unit> continuation) {
                return new c(this.f33699e, this.f33700f, this.f33701g, continuation).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: EGDSTeamBottomSheetModalDialog.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/layout/w;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/w;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: bf3.c$i$d */
        public static final class d extends Lambda implements Function1<InterfaceC3348w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53429e1 f33703d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(InterfaceC53429e1 interfaceC53429e1) {
                super(1);
                this.f33703d = interfaceC53429e1;
            }

            /* renamed from: a */
            public final void m28098a(@NotNull InterfaceC3348w it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C6471c.m28084d(this.f33703d) == 0.0f) {
                    C6471c.m28085e(this.f33703d, C42769r.m134845f(it.mo14052b()));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3348w interfaceC3348w) {
                m28098a(interfaceC3348w);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(C3143y c3143y, C8145a c8145a, Modifier modifier, InterfaceC53429e1 interfaceC53429e1, InterfaceC53429e1 interfaceC53429e12, SheetGrabberAttr sheetGrabberAttr, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            super(3);
            this.f33688d = c3143y;
            this.f33689e = c8145a;
            this.f33690f = modifier;
            this.f33691g = interfaceC53429e1;
            this.f33692h = interfaceC53429e12;
            this.f33693i = sheetGrabberAttr;
            this.f33694j = function2;
        }

        /* renamed from: a */
        public final void m28094a(@NotNull C76960v1<EnumC1831p> it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-402764356, i14, -1, "com.expediagroup.egds.components.search_experience.composables.EGDSTeamBottomSheetModalDialog.<anonymous> (EGDSTeamBottomSheetModalDialog.kt:295)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM6657c = FocusableKt.m6657c(C3144z.m13102a(companion, this.f33688d), false, null, 3, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            Modifier modifierM7563G = C2043r1.m7563G(modifierM6657c, companion2.m12799b(), false, 2, null);
            interfaceC3048a.mo12271u(-853951014);
            InterfaceC53429e1 interfaceC53429e1 = this.f33691g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion3.m12453a()) {
                objMo12199O = new a(interfaceC53429e1);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM7642c = C2066z0.m7642c(modifierM7563G, (Function1) objMo12199O);
            interfaceC3048a.mo12271u(-853946950);
            C3143y c3143y = this.f33688d;
            InterfaceC53429e1 interfaceC53429e12 = this.f33691g;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = new b(c3143y, interfaceC53429e12);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            InterfaceC1949y interfaceC1949yM7118i = C1945w.m7118i((Function1) objMo12199O2, interfaceC3048a, 6);
            EnumC1906c0 enumC1906c0 = EnumC1906c0.Vertical;
            interfaceC3048a.mo12271u(-853933234);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f33689e);
            C8145a c8145a = this.f33689e;
            InterfaceC53429e1 interfaceC53429e13 = this.f33691g;
            InterfaceC53429e1 interfaceC53429e14 = this.f33692h;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O3 == companion3.m12453a()) {
                objMo12199O3 = new c(c8145a, interfaceC53429e13, interfaceC53429e14, null);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM7117h = C1945w.m7117h(modifierM7642c, interfaceC1949yM7118i, enumC1906c0, false, null, false, null, (Function3) objMo12199O3, false, 188, null);
            interfaceC3048a.mo12271u(-853912537);
            InterfaceC53429e1 interfaceC53429e15 = this.f33692h;
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (objMo12199O4 == companion3.m12453a()) {
                objMo12199O4 = new d(interfaceC53429e15);
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierThen = C3343t0.m14150a(modifierM7117h, (Function1) objMo12199O4).then(this.f33690f);
            SheetGrabberAttr sheetGrabberAttr = this.f33693i;
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f33694j;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierThen);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2024l c2024l = C2024l.f10204a;
            float fM223050a = C71327f.m223050a(C18507R.dimen.sheet__centered__corner_radius, interfaceC3048a, 0);
            Modifier modifierM12877b = C3091s.m12877b(companion, C71327f.m223050a(C18507R.dimen.sheet__modal__elevation_elevation, interfaceC3048a, 0), C2329e.m8722f(fM223050a, fM223050a, 0.0f, 0.0f, 12, null), false, 0L, 0L, 28, null);
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM12877b);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, companion);
            Function0<InterfaceC3377c> function0M14357a3 = companion4.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion4.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a.mo12271u(2098998152);
            if (sheetGrabberAttr != null && sheetGrabberAttr.getIsVisible()) {
                C6471c.m28086f(sheetGrabberAttr, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            function2.invoke(interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C76960v1<EnumC1831p> c76960v1, InterfaceC3048a interfaceC3048a, Integer num) {
            m28094a(c76960v1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamBottomSheetModalDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.c$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f33704d;

        /* renamed from: e */
        public final /* synthetic */ C8145a f33705e;

        /* renamed from: f */
        public final /* synthetic */ boolean f33706f;

        /* renamed from: g */
        public final /* synthetic */ SheetGrabberAttr f33707g;

        /* renamed from: h */
        public final /* synthetic */ boolean f33708h;

        /* renamed from: i */
        public final /* synthetic */ boolean f33709i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f33710j;

        /* renamed from: k */
        public final /* synthetic */ Function0<Unit> f33711k;

        /* renamed from: l */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f33712l;

        /* renamed from: m */
        public final /* synthetic */ int f33713m;

        /* renamed from: n */
        public final /* synthetic */ int f33714n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(Modifier modifier, C8145a c8145a, boolean z14, SheetGrabberAttr sheetGrabberAttr, boolean z15, boolean z16, Function0<Unit> function0, Function0<Unit> function02, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f33704d = modifier;
            this.f33705e = c8145a;
            this.f33706f = z14;
            this.f33707g = sheetGrabberAttr;
            this.f33708h = z15;
            this.f33709i = z16;
            this.f33710j = function0;
            this.f33711k = function02;
            this.f33712l = function2;
            this.f33713m = i14;
            this.f33714n = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6471c.m28081a(this.f33704d, this.f33705e, this.f33706f, this.f33707g, this.f33708h, this.f33709i, this.f33710j, this.f33711k, this.f33712l, interfaceC3048a, C53512x1.m167679a(this.f33713m | 1), this.f33714n);
        }
    }

    /* compiled from: EGDSTeamBottomSheetModalDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.c$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ SheetGrabberAttr f33715d;

        /* renamed from: e */
        public final /* synthetic */ int f33716e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(SheetGrabberAttr sheetGrabberAttr, int i14) {
            super(2);
            this.f33715d = sheetGrabberAttr;
            this.f33716e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6471c.m28086f(this.f33715d, interfaceC3048a, C53512x1.m167679a(this.f33716e | 1));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:201:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0125  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m28081a(androidx.compose.p019ui.Modifier r30, @org.jetbrains.annotations.NotNull cf3.C8145a r31, boolean r32, cf3.SheetGrabberAttr r33, boolean r34, boolean r35, kotlin.jvm.functions.Function0<kotlin.Unit> r36, kotlin.jvm.functions.Function0<kotlin.Unit> r37, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r38, androidx.compose.runtime.InterfaceC3048a r39, int r40, int r41) {
        /*
            Method dump skipped, instructions count: 931
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C6471c.m28081a(androidx.compose.ui.Modifier, cf3.a, boolean, cf3.d, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final float m28082b(InterfaceC53429e1 interfaceC53429e1) {
        return interfaceC53429e1.mo12771a();
    }

    /* renamed from: c */
    public static final void m28083c(InterfaceC53429e1 interfaceC53429e1, float f14) {
        interfaceC53429e1.mo12772k(f14);
    }

    /* renamed from: d */
    public static final float m28084d(InterfaceC53429e1 interfaceC53429e1) {
        return interfaceC53429e1.mo12771a();
    }

    /* renamed from: e */
    public static final void m28085e(InterfaceC53429e1 interfaceC53429e1, float f14) {
        interfaceC53429e1.mo12772k(f14);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [androidx.compose.ui.Modifier] */
    /* renamed from: f */
    public static final void m28086f(SheetGrabberAttr sheetGrabberAttr, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Modifier modifierM6778d;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1361459632);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(sheetGrabberAttr) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1361459632, i15, -1, "com.expediagroup.egds.components.search_experience.composables.SheetGrabber (EGDSTeamBottomSheetModalDialog.kt:349)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            Color backgroundColor = sheetGrabberAttr.getBackgroundColor();
            if (backgroundColor == null || (modifierM6778d = C1882e.m6778d(companion, backgroundColor.getValue(), null, 2, null)) == null) {
                modifierM6778d = companion;
            }
            Modifier modifierThen = modifierM7573h.then(modifierM6778d);
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null);
            Color grabberColor = sheetGrabberAttr.getGrabberColor();
            interfaceC3048aMo12172C.mo12271u(-2061348411);
            Modifier.Companion companionM6777c = grabberColor == null ? null : C1882e.m6777c(companion, grabberColor.getValue(), C2329e.m8720d(c18518c.m48361g1(interfaceC3048aMo12172C, i16)));
            interfaceC3048aMo12172C.mo12262r();
            if (companionM6777c != null) {
                companion = companionM6777c;
            }
            BoxKt.m7200a(C3519q2.m15206a(FocusableKt.m6657c(c2044s.mo7548c(C2043r1.m7557A(C2043r1.m7574i(modifierM7352o.then(companion), c18518c.m48516z4(interfaceC3048aMo12172C, i16)), c18518c.m48247R4(interfaceC3048aMo12172C, i16)), companion2.m12804g()), true, null, 2, null), "sheetGrabber"), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new k(sheetGrabberAttr, i14));
        }
    }
}
