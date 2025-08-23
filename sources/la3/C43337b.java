package la3;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import gc3.C29346b;
import ik3.InterfaceC34871d;
import ik3.PagerState;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: EGDSPagingOutset.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aV\u0010\r\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u001d\u0010\f\u001a\u0019\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011²\u0006\f\u0010\u0010\u001a\u00020\u000f8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lik3/f;", "pagerState", "Landroidx/compose/ui/Modifier;", "modifier", "", "count", "Lgc3/b;", "semantics", "Lkotlin/Function2;", "Landroidx/compose/foundation/layout/k;", "", "Lkotlin/ExtensionFunctionType;", "monthContent", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lik3/f;Landroidx/compose/ui/Modifier;ILgc3/b;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;II)V", "", "talkbackEnabled", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: la3.b */
/* loaded from: classes7.dex */
public final class C43337b {

    /* compiled from: EGDSPagingOutset.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: la3.b$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f173346d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f173347e;

        /* renamed from: f */
        public final /* synthetic */ PagerState f173348f;

        /* compiled from: EGDSPagingOutset.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.calendarNavigation.utils.EGDSPagingOutsetKt$EGDSPagingOutset$1$1$1", m123675f = "EGDSPagingOutset.kt", m123676l = {66}, m123677m = "invokeSuspend")
        /* renamed from: la3.b$a$a, reason: collision with other inner class name */
        public static final class C89934a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f173349d;

            /* renamed from: e */
            public final /* synthetic */ PagerState f173350e;

            /* renamed from: f */
            public final /* synthetic */ int f173351f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89934a(PagerState pagerState, int i14, Continuation<? super C89934a> continuation) {
                super(2, continuation);
                this.f173350e = pagerState;
                this.f173351f = i14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new C89934a(this.f173350e, this.f173351f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f173349d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    PagerState pagerState = this.f173350e;
                    int i15 = this.f173351f - 1;
                    this.f173349d = 1;
                    if (PagerState.m104306e(pagerState, i15, 0.0f, this, 2, null) == objM68194g) {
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
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C89934a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14, InterfaceC84103o0 interfaceC84103o0, PagerState pagerState) {
            super(0);
            this.f173346d = i14;
            this.f173347e = interfaceC84103o0;
            this.f173348f = pagerState;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            int i14 = this.f173346d;
            if (i14 > 0) {
                C84086k.m264625d(this.f173347e, null, null, new C89934a(this.f173348f, i14, null), 3, null);
            }
        }
    }

    /* compiled from: EGDSPagingOutset.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lik3/d;", "", "currentPage", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lik3/d;ILandroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: la3.b$b */
    public static final class b extends Lambda implements Function4<InterfaceC34871d, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> f173352d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function4<? super InterfaceC2021k, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4) {
            super(4);
            this.f173352d = function4;
        }

        /* renamed from: a */
        public final void m136744a(@NotNull InterfaceC34871d HorizontalPager, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(HorizontalPager, "$this$HorizontalPager");
            if ((i15 & 112) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 721) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-126120332, i15, -1, "com.expediagroup.egds.components.core.composables.calendarNavigation.utils.EGDSPagingOutset.<anonymous>.<anonymous> (EGDSPagingOutset.kt:88)");
            }
            InterfaceC3070c interfaceC3070cM12810m = InterfaceC3070c.INSTANCE.m12810m();
            Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> function4 = this.f173352d;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12810m, false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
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
            function4.invoke(C2024l.f10204a, Integer.valueOf(i14), interfaceC3048a, Integer.valueOf((i15 & 112) | 6));
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC34871d interfaceC34871d, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m136744a(interfaceC34871d, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSPagingOutset.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: la3.b$c */
    public static final class c extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f173353d;

        /* renamed from: e */
        public final /* synthetic */ int f173354e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f173355f;

        /* renamed from: g */
        public final /* synthetic */ PagerState f173356g;

        /* compiled from: EGDSPagingOutset.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.calendarNavigation.utils.EGDSPagingOutsetKt$EGDSPagingOutset$1$3$1", m123675f = "EGDSPagingOutset.kt", m123676l = {112}, m123677m = "invokeSuspend")
        /* renamed from: la3.b$c$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f173357d;

            /* renamed from: e */
            public final /* synthetic */ PagerState f173358e;

            /* renamed from: f */
            public final /* synthetic */ int f173359f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PagerState pagerState, int i14, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f173358e = pagerState;
                this.f173359f = i14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f173358e, this.f173359f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f173357d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    PagerState pagerState = this.f173358e;
                    int i15 = this.f173359f + 1;
                    this.f173357d = 1;
                    if (PagerState.m104306e(pagerState, i15, 0.0f, this, 2, null) == objM68194g) {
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
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i14, int i15, InterfaceC84103o0 interfaceC84103o0, PagerState pagerState) {
            super(0);
            this.f173353d = i14;
            this.f173354e = i15;
            this.f173355f = interfaceC84103o0;
            this.f173356g = pagerState;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            int i14 = this.f173353d;
            if (i14 < this.f173354e - 1) {
                C84086k.m264625d(this.f173355f, null, null, new a(this.f173356g, i14, null), 3, null);
            }
        }
    }

    /* compiled from: EGDSPagingOutset.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: la3.b$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PagerState f173360d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f173361e;

        /* renamed from: f */
        public final /* synthetic */ int f173362f;

        /* renamed from: g */
        public final /* synthetic */ Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> f173363g;

        /* renamed from: h */
        public final /* synthetic */ int f173364h;

        /* renamed from: i */
        public final /* synthetic */ int f173365i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(PagerState pagerState, Modifier modifier, int i14, C29346b c29346b, Function4<? super InterfaceC2021k, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4, int i15, int i16) {
            super(2);
            this.f173360d = pagerState;
            this.f173361e = modifier;
            this.f173362f = i14;
            this.f173363g = function4;
            this.f173364h = i15;
            this.f173365i = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C43337b.m136742a(this.f173360d, this.f173361e, this.f173362f, null, this.f173363g, interfaceC3048a, C53512x1.m167679a(this.f173364h | 1), this.f173365i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m136742a(@org.jetbrains.annotations.NotNull ik3.PagerState r34, androidx.compose.p019ui.Modifier r35, int r36, gc3.C29346b r37, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function4<? super androidx.compose.foundation.layout.InterfaceC2021k, ? super java.lang.Integer, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r38, androidx.compose.runtime.InterfaceC3048a r39, int r40, int r41) {
        /*
            Method dump skipped, instructions count: 716
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: la3.C43337b.m136742a(ik3.f, androidx.compose.ui.Modifier, int, gc3.b, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final boolean m136743b(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }
}
