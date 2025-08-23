package ik3;

import androidx.compose.foundation.gestures.InterfaceC1951z;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2135l;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.input.nestedscroll.C3263c;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import du3.C23268a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.Deprecated;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p396l2.C42776y;
import p396l2.C42777z;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import xv3.InterfaceC84103o0;
import zr3.C88489e;

/* compiled from: Pager.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\u001aÂ\u0001\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2%\b\u0002\u0010\u0015\u001a\u001f\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00102\b\b\u0002\u0010\u0016\u001a\u00020\u00062,\u0010\u001b\u001a(\u0012\u0004\u0012\u00020\u0018\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00190\u0017¢\u0006\u0002\b\u001aH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001aÄ\u0001\u0010!\u001a\u00020\u00192\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2#\u0010\u0015\u001a\u001f\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010 \u001a\u00020\u001f2,\u0010\u001b\u001a(\u0012\u0004\u0012\u00020\u0018\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00190\u0017¢\u0006\u0002\b\u001aH\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b!\u0010\"\u001a)\u0010&\u001a\u00020#*\u00020#2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0006H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b&\u0010'\u001a)\u0010)\u001a\u00020(*\u00020(2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0006H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b)\u0010'\u001a\u001b\u0010+\u001a\u00020**\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0000H\u0007¢\u0006\u0004\b+\u0010,\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006-"}, m122960d2 = {"", "count", "Landroidx/compose/ui/Modifier;", "modifier", "Lik3/f;", "state", "", "reverseLayout", "Ll2/h;", CarouselElement.JSON_PROPERTY_ITEM_SPACING, "Landroidx/compose/foundation/layout/f1;", "contentPadding", "Landroidx/compose/ui/c$c;", "verticalAlignment", "Landroidx/compose/foundation/gestures/z;", "flingBehavior", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "", Element.JSON_PROPERTY_KEY, "userScrollEnabled", "Lkotlin/Function2;", "Lik3/d;", "", "Lkotlin/ExtensionFunctionType;", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILandroidx/compose/ui/Modifier;Lik3/f;ZFLandroidx/compose/foundation/layout/f1;Landroidx/compose/ui/c$c;Landroidx/compose/foundation/gestures/z;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;III)V", "isVertical", "Landroidx/compose/ui/c$b;", "horizontalAlignment", "b", "(ILandroidx/compose/ui/Modifier;Lik3/f;ZFZLandroidx/compose/foundation/gestures/z;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/layout/f1;ZLandroidx/compose/ui/c$c;Landroidx/compose/ui/c$b;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;III)V", "Ld1/g;", "consumeHorizontal", "consumeVertical", PhoneLaunchActivity.TAG, "(JZZ)J", "Ll2/y;", "g", "", "e", "(Lik3/d;I)F", "pager_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@JvmName
@SourceDebugExtension
/* renamed from: ik3.b */
/* loaded from: classes10.dex */
public final class C34869b {

    /* compiled from: Pager.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ik3.b$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f132782d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f132783e;

        /* renamed from: f */
        public final /* synthetic */ PagerState f132784f;

        /* renamed from: g */
        public final /* synthetic */ boolean f132785g;

        /* renamed from: h */
        public final /* synthetic */ float f132786h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC2006f1 f132787i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC3070c.c f132788j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC1951z f132789k;

        /* renamed from: l */
        public final /* synthetic */ Function1<Integer, Object> f132790l;

        /* renamed from: m */
        public final /* synthetic */ boolean f132791m;

        /* renamed from: n */
        public final /* synthetic */ Function4<InterfaceC34871d, Integer, InterfaceC3048a, Integer, Unit> f132792n;

        /* renamed from: o */
        public final /* synthetic */ int f132793o;

        /* renamed from: p */
        public final /* synthetic */ int f132794p;

        /* renamed from: q */
        public final /* synthetic */ int f132795q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(int i14, Modifier modifier, PagerState pagerState, boolean z14, float f14, InterfaceC2006f1 interfaceC2006f1, InterfaceC3070c.c cVar, InterfaceC1951z interfaceC1951z, Function1<? super Integer, ? extends Object> function1, boolean z15, Function4<? super InterfaceC34871d, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4, int i15, int i16, int i17) {
            super(2);
            this.f132782d = i14;
            this.f132783e = modifier;
            this.f132784f = pagerState;
            this.f132785g = z14;
            this.f132786h = f14;
            this.f132787i = interfaceC2006f1;
            this.f132788j = cVar;
            this.f132789k = interfaceC1951z;
            this.f132790l = function1;
            this.f132791m = z15;
            this.f132792n = function4;
            this.f132793o = i15;
            this.f132794p = i16;
            this.f132795q = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C34869b.m104287a(this.f132782d, this.f132783e, this.f132784f, this.f132785g, this.f132786h, this.f132787i, this.f132788j, this.f132789k, this.f132790l, this.f132791m, this.f132792n, interfaceC3048a, C53512x1.m167679a(this.f132793o | 1), C53512x1.m167679a(this.f132794p), this.f132795q);
        }
    }

    /* compiled from: Pager.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "g", "()Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ik3.b$b */
    public static final class b extends Lambda implements Function0<Integer> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC1951z f132796d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC1951z interfaceC1951z) {
            super(0);
            this.f132796d = interfaceC1951z;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            InterfaceC1951z interfaceC1951z = this.f132796d;
            C88489e c88489e = interfaceC1951z instanceof C88489e ? (C88489e) interfaceC1951z : null;
            if (c88489e != null) {
                return c88489e.m278354m();
            }
            return null;
        }
    }

    /* compiled from: Pager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.google.accompanist.pager.Pager$Pager$3$1", m123675f = "Pager.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ik3.b$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f132797d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f132798e;

        /* renamed from: f */
        public final /* synthetic */ int f132799f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(PagerState pagerState, int i14, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f132798e = pagerState;
            this.f132799f = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new c(this.f132798e, this.f132799f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f132797d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            PagerState pagerState = this.f132798e;
            pagerState.m104323u(C41123b.m123969g(Math.min(this.f132799f - 1, pagerState.m104309f()), 0));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Pager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.google.accompanist.pager.Pager$Pager$4$1", m123675f = "Pager.kt", m123676l = {Constants.LX_NEW_SEARCH_PARAMS_RESULT_CODE}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ik3.b$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f132800d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f132801e;

        /* compiled from: Pager.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: ik3.b$d$a */
        public static final class a extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ PagerState f132802d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PagerState pagerState) {
                super(0);
                this.f132802d = pagerState;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(this.f132802d.isScrollInProgress());
            }
        }

        /* compiled from: Pager.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, m122960d2 = {"<anonymous>", "", "it", ""}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: ik3.b$d$b */
        public static final class b implements InterfaceC5606j<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ PagerState f132803d;

            public b(PagerState pagerState) {
                this.f132803d = pagerState;
            }

            /* renamed from: a */
            public final Object m104295a(boolean z14, @NotNull Continuation<? super Unit> continuation) {
                this.f132803d.m104318o();
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Boolean bool, Continuation continuation) {
                return m104295a(bool.booleanValue(), continuation);
            }
        }

        /* compiled from: SafeCollector.common.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: ik3.b$d$c */
        public static final class c implements InterfaceC5604i<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5604i f132804d;

            /* compiled from: Emitters.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
            @SourceDebugExtension
            /* renamed from: ik3.b$d$c$a */
            public static final class a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC5606j f132805d;

                /* compiled from: Emitters.kt */
                @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.google.accompanist.pager.Pager$Pager$4$1$invokeSuspend$$inlined$filter$1$2", m123675f = "Pager.kt", m123676l = {223}, m123677m = "emit")
                @SourceDebugExtension
                /* renamed from: ik3.b$d$c$a$a, reason: collision with other inner class name */
                public static final class C89806a extends ContinuationImpl {

                    /* renamed from: d */
                    public /* synthetic */ Object f132806d;

                    /* renamed from: e */
                    public int f132807e;

                    public C89806a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.f132806d = obj;
                        this.f132807e |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC5606j interfaceC5606j) {
                    this.f132805d = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof ik3.C34869b.d.c.a.C89806a
                        if (r0 == 0) goto L13
                        r0 = r6
                        ik3.b$d$c$a$a r0 = (ik3.C34869b.d.c.a.C89806a) r0
                        int r1 = r0.f132807e
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f132807e = r1
                        goto L18
                    L13:
                        ik3.b$d$c$a$a r0 = new ik3.b$d$c$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.f132806d
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.f132807e
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L48
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.f132805d
                        r6 = r5
                        java.lang.Boolean r6 = (java.lang.Boolean) r6
                        boolean r6 = r6.booleanValue()
                        if (r6 != 0) goto L48
                        r0.f132807e = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L48
                        return r1
                    L48:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: ik3.C34869b.d.c.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public c(InterfaceC5604i interfaceC5604i) {
                this.f132804d = interfaceC5604i;
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(@NotNull InterfaceC5606j<? super Boolean> interfaceC5606j, @NotNull Continuation continuation) {
                Object objCollect = this.f132804d.collect(new a(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(PagerState pagerState, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f132801e = pagerState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new d(this.f132801e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f132800d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25710w = C5608k.m25710w(new c(C53493s2.m167632s(new a(this.f132801e))), 1);
                b bVar = new b(this.f132801e);
                this.f132800d = 1;
                if (interfaceC5604iM25710w.collect(bVar, this) == objM68194g) {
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
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Pager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.google.accompanist.pager.Pager$Pager$5$1", m123675f = "Pager.kt", m123676l = {406}, m123677m = "invokeSuspend")
    /* renamed from: ik3.b$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f132809d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f132810e;

        /* compiled from: Pager.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "g", "()Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: ik3.b$e$a */
        public static final class a extends Lambda implements Function0<Integer> {

            /* renamed from: d */
            public final /* synthetic */ PagerState f132811d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PagerState pagerState) {
                super(0);
                this.f132811d = pagerState;
            }

            @Override // kotlin.jvm.functions.Function0
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                InterfaceC2135l interfaceC2135lM104315l = this.f132811d.m104315l();
                if (interfaceC2135lM104315l != null) {
                    return Integer.valueOf(interfaceC2135lM104315l.getIndex());
                }
                return null;
            }
        }

        /* compiled from: Pager.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@"}, m122960d2 = {"<anonymous>", "", "it", ""}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: ik3.b$e$b */
        public static final class b implements InterfaceC5606j<Integer> {

            /* renamed from: d */
            public final /* synthetic */ PagerState f132812d;

            public b(PagerState pagerState) {
                this.f132812d = pagerState;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Integer num, @NotNull Continuation<? super Unit> continuation) {
                this.f132812d.m104327y();
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(PagerState pagerState, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f132810e = pagerState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new e(this.f132810e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f132809d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C53493s2.m167632s(new a(this.f132810e)));
                b bVar = new b(this.f132810e);
                this.f132809d = 1;
                if (interfaceC5604iM25707t.collect(bVar, this) == objM68194g) {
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
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Pager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.google.accompanist.pager.Pager$Pager$6$1", m123675f = "Pager.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ik3.b$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f132813d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC42755d f132814e;

        /* renamed from: f */
        public final /* synthetic */ PagerState f132815f;

        /* renamed from: g */
        public final /* synthetic */ float f132816g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC42755d interfaceC42755d, PagerState pagerState, float f14, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f132814e = interfaceC42755d;
            this.f132815f = pagerState;
            this.f132816g = f14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new f(this.f132814e, this.f132815f, this.f132816g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f132813d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f132815f.m104325w(this.f132814e.mo6757S0(this.f132816g));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Pager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/lazy/x;", "", "invoke", "(Landroidx/compose/foundation/lazy/x;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ik3.b$g */
    public static final class g extends Lambda implements Function1<InterfaceC2252x, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f132817d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Integer, Object> f132818e;

        /* renamed from: f */
        public final /* synthetic */ C34868a f132819f;

        /* renamed from: g */
        public final /* synthetic */ Function4<InterfaceC34871d, Integer, InterfaceC3048a, Integer, Unit> f132820g;

        /* renamed from: h */
        public final /* synthetic */ C34872e f132821h;

        /* renamed from: i */
        public final /* synthetic */ int f132822i;

        /* compiled from: Pager.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/lazy/c;", "", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: ik3.b$g$a */
        public static final class a extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C34868a f132823d;

            /* renamed from: e */
            public final /* synthetic */ Function4<InterfaceC34871d, Integer, InterfaceC3048a, Integer, Unit> f132824e;

            /* renamed from: f */
            public final /* synthetic */ C34872e f132825f;

            /* renamed from: g */
            public final /* synthetic */ int f132826g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(C34868a c34868a, Function4<? super InterfaceC34871d, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4, C34872e c34872e, int i14) {
                super(4);
                this.f132823d = c34868a;
                this.f132824e = function4;
                this.f132825f = c34872e;
                this.f132826g = i14;
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                int i16;
                Intrinsics.checkNotNullParameter(items, "$this$items");
                if ((i15 & 14) == 0) {
                    i16 = (interfaceC3048a.mo12268t(items) ? 4 : 2) | i15;
                } else {
                    i16 = i15;
                }
                if ((i15 & 112) == 0) {
                    i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
                }
                if ((i16 & 731) == 146 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1889356237, i16, -1, "com.google.accompanist.pager.Pager.<anonymous>.<anonymous>.<anonymous> (Pager.kt:439)");
                }
                Modifier modifierM7563G = C2043r1.m7563G(InterfaceC2082c.m7745c(items, C3263c.m13850b(Modifier.INSTANCE, this.f132823d, null, 2, null), 0.0f, 1, null), null, false, 3, null);
                Function4<InterfaceC34871d, Integer, InterfaceC3048a, Integer, Unit> function4 = this.f132824e;
                C34872e c34872e = this.f132825f;
                int i17 = this.f132826g;
                interfaceC3048a.mo12197N(733328855);
                InterfaceC3321k0 interfaceC3321k0M7209j = BoxKt.m7209j(InterfaceC3070c.INSTANCE.m12812o(), false, interfaceC3048a, 0);
                interfaceC3048a.mo12197N(-1323940314);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM7563G);
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.mo12169B()) {
                    interfaceC3048a.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7209j, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048a)), interfaceC3048a, 0);
                interfaceC3048a.mo12197N(2058660585);
                C2024l c2024l = C2024l.f10204a;
                function4.invoke(c34872e, Integer.valueOf(i14), interfaceC3048a, Integer.valueOf((i17 & 896) | (i16 & 112)));
                interfaceC3048a.mo12221Z();
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12221Z();
                interfaceC3048a.mo12221Z();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(int i14, Function1<? super Integer, ? extends Object> function1, C34868a c34868a, Function4<? super InterfaceC34871d, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4, C34872e c34872e, int i15) {
            super(1);
            this.f132817d = i14;
            this.f132818e = function1;
            this.f132819f = c34868a;
            this.f132820g = function4;
            this.f132821h = c34872e;
            this.f132822i = i15;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2252x interfaceC2252x) {
            invoke2(interfaceC2252x);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC2252x LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            InterfaceC2252x.m8446e(LazyColumn, this.f132817d, this.f132818e, null, C76975c.m241306c(1889356237, true, new a(this.f132819f, this.f132820g, this.f132821h, this.f132822i)), 4, null);
        }
    }

    /* compiled from: Pager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/lazy/x;", "", "invoke", "(Landroidx/compose/foundation/lazy/x;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ik3.b$h */
    public static final class h extends Lambda implements Function1<InterfaceC2252x, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f132827d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Integer, Object> f132828e;

        /* renamed from: f */
        public final /* synthetic */ C34868a f132829f;

        /* renamed from: g */
        public final /* synthetic */ Function4<InterfaceC34871d, Integer, InterfaceC3048a, Integer, Unit> f132830g;

        /* renamed from: h */
        public final /* synthetic */ C34872e f132831h;

        /* renamed from: i */
        public final /* synthetic */ int f132832i;

        /* compiled from: Pager.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/lazy/c;", "", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: ik3.b$h$a */
        public static final class a extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C34868a f132833d;

            /* renamed from: e */
            public final /* synthetic */ Function4<InterfaceC34871d, Integer, InterfaceC3048a, Integer, Unit> f132834e;

            /* renamed from: f */
            public final /* synthetic */ C34872e f132835f;

            /* renamed from: g */
            public final /* synthetic */ int f132836g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(C34868a c34868a, Function4<? super InterfaceC34871d, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4, C34872e c34872e, int i14) {
                super(4);
                this.f132833d = c34868a;
                this.f132834e = function4;
                this.f132835f = c34872e;
                this.f132836g = i14;
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                int i16;
                Intrinsics.checkNotNullParameter(items, "$this$items");
                if ((i15 & 14) == 0) {
                    i16 = (interfaceC3048a.mo12268t(items) ? 4 : 2) | i15;
                } else {
                    i16 = i15;
                }
                if ((i15 & 112) == 0) {
                    i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
                }
                if ((i16 & 731) == 146 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-70560628, i16, -1, "com.google.accompanist.pager.Pager.<anonymous>.<anonymous>.<anonymous> (Pager.kt:468)");
                }
                Modifier modifierM7563G = C2043r1.m7563G(InterfaceC2082c.m7746d(items, C3263c.m13850b(Modifier.INSTANCE, this.f132833d, null, 2, null), 0.0f, 1, null), null, false, 3, null);
                Function4<InterfaceC34871d, Integer, InterfaceC3048a, Integer, Unit> function4 = this.f132834e;
                C34872e c34872e = this.f132835f;
                int i17 = this.f132836g;
                interfaceC3048a.mo12197N(733328855);
                InterfaceC3321k0 interfaceC3321k0M7209j = BoxKt.m7209j(InterfaceC3070c.INSTANCE.m12812o(), false, interfaceC3048a, 0);
                interfaceC3048a.mo12197N(-1323940314);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM7563G);
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.mo12169B()) {
                    interfaceC3048a.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7209j, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048a)), interfaceC3048a, 0);
                interfaceC3048a.mo12197N(2058660585);
                C2024l c2024l = C2024l.f10204a;
                function4.invoke(c34872e, Integer.valueOf(i14), interfaceC3048a, Integer.valueOf((i17 & 896) | (i16 & 112)));
                interfaceC3048a.mo12221Z();
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12221Z();
                interfaceC3048a.mo12221Z();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(int i14, Function1<? super Integer, ? extends Object> function1, C34868a c34868a, Function4<? super InterfaceC34871d, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4, C34872e c34872e, int i15) {
            super(1);
            this.f132827d = i14;
            this.f132828e = function1;
            this.f132829f = c34868a;
            this.f132830g = function4;
            this.f132831h = c34872e;
            this.f132832i = i15;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2252x interfaceC2252x) {
            invoke2(interfaceC2252x);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC2252x LazyRow) {
            Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
            InterfaceC2252x.m8446e(LazyRow, this.f132827d, this.f132828e, null, C76975c.m241306c(-70560628, true, new a(this.f132829f, this.f132830g, this.f132831h, this.f132832i)), 4, null);
        }
    }

    /* compiled from: Pager.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ik3.b$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f132837d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f132838e;

        /* renamed from: f */
        public final /* synthetic */ PagerState f132839f;

        /* renamed from: g */
        public final /* synthetic */ boolean f132840g;

        /* renamed from: h */
        public final /* synthetic */ float f132841h;

        /* renamed from: i */
        public final /* synthetic */ boolean f132842i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC1951z f132843j;

        /* renamed from: k */
        public final /* synthetic */ Function1<Integer, Object> f132844k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC2006f1 f132845l;

        /* renamed from: m */
        public final /* synthetic */ boolean f132846m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC3070c.c f132847n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC3070c.b f132848o;

        /* renamed from: p */
        public final /* synthetic */ Function4<InterfaceC34871d, Integer, InterfaceC3048a, Integer, Unit> f132849p;

        /* renamed from: q */
        public final /* synthetic */ int f132850q;

        /* renamed from: r */
        public final /* synthetic */ int f132851r;

        /* renamed from: s */
        public final /* synthetic */ int f132852s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(int i14, Modifier modifier, PagerState pagerState, boolean z14, float f14, boolean z15, InterfaceC1951z interfaceC1951z, Function1<? super Integer, ? extends Object> function1, InterfaceC2006f1 interfaceC2006f1, boolean z16, InterfaceC3070c.c cVar, InterfaceC3070c.b bVar, Function4<? super InterfaceC34871d, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4, int i15, int i16, int i17) {
            super(2);
            this.f132837d = i14;
            this.f132838e = modifier;
            this.f132839f = pagerState;
            this.f132840g = z14;
            this.f132841h = f14;
            this.f132842i = z15;
            this.f132843j = interfaceC1951z;
            this.f132844k = function1;
            this.f132845l = interfaceC2006f1;
            this.f132846m = z16;
            this.f132847n = cVar;
            this.f132848o = bVar;
            this.f132849p = function4;
            this.f132850q = i15;
            this.f132851r = i16;
            this.f132852s = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C34869b.m104288b(this.f132837d, this.f132838e, this.f132839f, this.f132840g, this.f132841h, this.f132842i, this.f132843j, this.f132844k, this.f132845l, this.f132846m, this.f132847n, this.f132848o, this.f132849p, interfaceC3048a, C53512x1.m167679a(this.f132850q | 1), C53512x1.m167679a(this.f132851r), this.f132852s);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x029e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0110  */
    @kotlin.Deprecated
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m104287a(int r29, androidx.compose.p019ui.Modifier r30, ik3.PagerState r31, boolean r32, float r33, androidx.compose.foundation.layout.InterfaceC2006f1 r34, androidx.compose.p019ui.InterfaceC3070c.c r35, androidx.compose.foundation.gestures.InterfaceC1951z r36, kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.lang.Object> r37, boolean r38, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function4<? super ik3.InterfaceC34871d, ? super java.lang.Integer, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r39, androidx.compose.runtime.InterfaceC3048a r40, int r41, int r42, int r43) {
        /*
            Method dump skipped, instructions count: 690
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ik3.C34869b.m104287a(int, androidx.compose.ui.Modifier, ik3.f, boolean, float, androidx.compose.foundation.layout.f1, androidx.compose.ui.c$c, androidx.compose.foundation.gestures.z, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0485 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0135  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m104288b(int r30, @org.jetbrains.annotations.NotNull androidx.compose.p019ui.Modifier r31, @org.jetbrains.annotations.NotNull ik3.PagerState r32, boolean r33, float r34, boolean r35, @org.jetbrains.annotations.NotNull androidx.compose.foundation.gestures.InterfaceC1951z r36, kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.lang.Object> r37, @org.jetbrains.annotations.NotNull androidx.compose.foundation.layout.InterfaceC2006f1 r38, boolean r39, androidx.compose.p019ui.InterfaceC3070c.c r40, androidx.compose.p019ui.InterfaceC3070c.b r41, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function4<? super ik3.InterfaceC34871d, ? super java.lang.Integer, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r42, androidx.compose.runtime.InterfaceC3048a r43, int r44, int r45, int r46) {
        /*
            Method dump skipped, instructions count: 1206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ik3.C34869b.m104288b(int, androidx.compose.ui.Modifier, ik3.f, boolean, float, boolean, androidx.compose.foundation.gestures.z, kotlin.jvm.functions.Function1, androidx.compose.foundation.layout.f1, boolean, androidx.compose.ui.c$c, androidx.compose.ui.c$b, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int, int):void");
    }

    @Deprecated
    /* renamed from: e */
    public static final float m104291e(@NotNull InterfaceC34871d interfaceC34871d, int i14) {
        Intrinsics.checkNotNullParameter(interfaceC34871d, "<this>");
        return (interfaceC34871d.mo104302a() - i14) + interfaceC34871d.mo104303b();
    }

    /* renamed from: f */
    public static final long m104292f(long j14, boolean z14, boolean z15) {
        return C21062h.m61909a(z14 ? C21061g.m61896m(j14) : 0.0f, z15 ? C21061g.m61897n(j14) : 0.0f);
    }

    /* renamed from: g */
    public static final long m104293g(long j14, boolean z14, boolean z15) {
        return C42777z.m134909a(z14 ? C42776y.m134900h(j14) : 0.0f, z15 ? C42776y.m134901i(j14) : 0.0f);
    }
}
