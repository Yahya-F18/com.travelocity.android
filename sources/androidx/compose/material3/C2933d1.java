package androidx.compose.material3;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3213q;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import du3.C23268a;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0005a;
import p002a0.InterfaceC0013i;
import p002a0.InterfaceC0016l;
import p002a0.InterfaceC0018n;
import p165d1.C21056b;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21064j;
import p165d1.C21065k;
import p165d1.C21066l;
import p165d1.C21067m;
import p165d1.C21068n;
import p226f1.InterfaceC26244f;
import p394l0.C42556q;
import p760y0.SnapshotStateList;
import xv3.InterfaceC84103o0;

/* compiled from: Slider.kt */
@Metadata(m122959d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006Jv\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013JB\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0096\u0001\u0010,\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u0018\u001a\u00020\u00042!\b\u0002\u0010&\u001a\u001b\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001d\u0018\u00010\"¢\u0006\u0002\b%2%\b\u0002\u0010(\u001a\u001f\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001d0'¢\u0006\u0002\b%2\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010+\u001a\u00020)H\u0007ø\u0001\u0000¢\u0006\u0004\b,\u0010-J\u0096\u0001\u00100\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020.2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u0018\u001a\u00020\u00042!\b\u0002\u0010&\u001a\u001b\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001d\u0018\u00010\"¢\u0006\u0002\b%2%\b\u0002\u0010(\u001a\u001f\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001d0'¢\u0006\u0002\b%2\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010+\u001a\u00020)H\u0007ø\u0001\u0000¢\u0006\u0004\b0\u00101JÄ\u0001\u0010;\u001a\u00020\u001d*\u00020#2\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u0002042\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u00107\u001a\u00020)2\u0006\u00108\u001a\u00020)2\u0006\u00109\u001a\u00020)2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\u001f\u0010&\u001a\u001b\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001d\u0018\u00010\"¢\u0006\u0002\b%2#\u0010(\u001a\u001f\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001d0'¢\u0006\u0002\b%2\u0006\u0010:\u001a\u00020\u0019H\u0002ø\u0001\u0000¢\u0006\u0004\b;\u0010<J>\u0010C\u001a\u00020\u001d*\u00020#2\u0006\u0010=\u001a\u00020$2\u0006\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020\u00072\u0006\u0010A\u001a\u0002042\u0006\u0010B\u001a\u000204H\u0002ø\u0001\u0000¢\u0006\u0004\bC\u0010DJ2\u0010F\u001a\u00020\u001d2\u0006\u0010E\u001a\u00020#2\u0006\u0010=\u001a\u00020$2\u0006\u0010?\u001a\u00020)2\u0006\u0010@\u001a\u00020\u0007H\u0002ø\u0001\u0000¢\u0006\u0004\bF\u0010GR\u001d\u0010K\u001a\u00020)8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b0\u0010H\u001a\u0004\bI\u0010JR\u001d\u0010M\u001a\u00020)8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b,\u0010H\u001a\u0004\bL\u0010JR\u0014\u0010Q\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010U\u001a\u00020\u0004*\u00020R8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bS\u0010T\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006V"}, m122960d2 = {"Landroidx/compose/material3/d1;", "", "<init>", "()V", "Landroidx/compose/material3/b1;", PhoneLaunchActivity.TAG, "(Landroidx/compose/runtime/a;I)Landroidx/compose/material3/b1;", "Landroidx/compose/ui/graphics/Color;", "thumbColor", "activeTrackColor", "activeTickColor", "inactiveTrackColor", "inactiveTickColor", "disabledThumbColor", "disabledActiveTrackColor", "disabledActiveTickColor", "disabledInactiveTrackColor", "disabledInactiveTickColor", "g", "(JJJJJJJJJJLandroidx/compose/runtime/a;III)Landroidx/compose/material3/b1;", "La0/l;", "interactionSource", "Landroidx/compose/ui/Modifier;", "modifier", "colors", "", "enabled", "Ll2/k;", "thumbSize", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(La0/l;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/b1;ZJLandroidx/compose/runtime/a;II)V", "Landroidx/compose/material3/f1;", "sliderState", "Lkotlin/Function2;", "Lf1/f;", "Ld1/g;", "Lkotlin/ExtensionFunctionType;", "drawStopIndicator", "Lkotlin/Function3;", "drawTick", "Ll2/h;", "thumbTrackGapSize", "trackInsideCornerSize", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/material3/f1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/b1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FFLandroidx/compose/runtime/a;II)V", "Landroidx/compose/material3/k0;", "rangeSliderState", "b", "(Landroidx/compose/material3/k0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/b1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FFLandroidx/compose/runtime/a;II)V", "", "tickFractions", "", "activeRangeStart", "activeRangeEnd", OTUXParamsKeys.OT_UX_HEIGHT, "startThumbWidth", "endThumbWidth", "isRangeSlider", "i", "(Lf1/f;[FFFJJJJFFFFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Z)V", "offset", "Ld1/m;", "size", "color", "startCornerRadius", "endCornerRadius", "j", "(Lf1/f;JJJFF)V", "drawScope", "h", "(Lf1/f;JFJ)V", "F", "m", "()F", "TrackStopIndicatorSize", "l", "TickSize", "Landroidx/compose/ui/graphics/l1;", "d", "Landroidx/compose/ui/graphics/l1;", "trackPath", "Landroidx/compose/material3/e;", "k", "(Landroidx/compose/material3/e;)Landroidx/compose/material3/b1;", "defaultSliderColors", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.d1 */
/* loaded from: classes.dex */
public final class C2933d1 {

    /* renamed from: a */
    @NotNull
    public static final C2933d1 f16675a = new C2933d1();

    /* renamed from: b, reason: from kotlin metadata */
    public static final float TrackStopIndicatorSize;

    /* renamed from: c, reason: from kotlin metadata */
    public static final float TickSize;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC3195l1 trackPath;

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material3.SliderDefaults$Thumb$1$1", m123675f = "Slider.kt", m123676l = {954}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material3.d1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f16679d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0016l f16680e;

        /* renamed from: f */
        public final /* synthetic */ SnapshotStateList<InterfaceC0013i> f16681f;

        /* compiled from: Slider.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"La0/i;", "interaction", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(La0/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material3.d1$a$a, reason: collision with other inner class name */
        public static final class C89210a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ SnapshotStateList<InterfaceC0013i> f16682d;

            public C89210a(SnapshotStateList<InterfaceC0013i> snapshotStateList) {
                this.f16682d = snapshotStateList;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(@NotNull InterfaceC0013i interfaceC0013i, @NotNull Continuation<? super Unit> continuation) {
                if (interfaceC0013i instanceof InterfaceC0018n.b) {
                    this.f16682d.add(interfaceC0013i);
                } else if (interfaceC0013i instanceof InterfaceC0018n.c) {
                    this.f16682d.remove(((InterfaceC0018n.c) interfaceC0013i).getPress());
                } else if (interfaceC0013i instanceof InterfaceC0018n.a) {
                    this.f16682d.remove(((InterfaceC0018n.a) interfaceC0013i).getPress());
                } else if (interfaceC0013i instanceof InterfaceC0005a.b) {
                    this.f16682d.add(interfaceC0013i);
                } else if (interfaceC0013i instanceof InterfaceC0005a.c) {
                    this.f16682d.remove(((InterfaceC0005a.c) interfaceC0013i).getStart());
                } else if (interfaceC0013i instanceof InterfaceC0005a.a) {
                    this.f16682d.remove(((InterfaceC0005a.a) interfaceC0013i).getStart());
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0016l interfaceC0016l, SnapshotStateList<InterfaceC0013i> snapshotStateList, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f16680e = interfaceC0016l;
            this.f16681f = snapshotStateList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new a(this.f16680e, this.f16681f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f16679d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<InterfaceC0013i> interfaceC5604iMo15c = this.f16680e.mo15c();
                C89210a c89210a = new C89210a(this.f16681f);
                this.f16679d = 1;
                if (interfaceC5604iMo15c.collect(c89210a, this) == objM68194g) {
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

    /* compiled from: Slider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.d1$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0016l f16684e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f16685f;

        /* renamed from: g */
        public final /* synthetic */ C2927b1 f16686g;

        /* renamed from: h */
        public final /* synthetic */ boolean f16687h;

        /* renamed from: i */
        public final /* synthetic */ long f16688i;

        /* renamed from: j */
        public final /* synthetic */ int f16689j;

        /* renamed from: k */
        public final /* synthetic */ int f16690k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC0016l interfaceC0016l, Modifier modifier, C2927b1 c2927b1, boolean z14, long j14, int i14, int i15) {
            super(2);
            this.f16684e = interfaceC0016l;
            this.f16685f = modifier;
            this.f16686g = c2927b1;
            this.f16687h = z14;
            this.f16688i = j14;
            this.f16689j = i14;
            this.f16690k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2933d1.this.m11629a(this.f16684e, this.f16685f, this.f16686g, this.f16687h, this.f16688i, interfaceC3048a, C53512x1.m167679a(this.f16689j | 1), this.f16690k);
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.d1$c */
    public static final class c extends Lambda implements Function3<InterfaceC26244f, C21061g, Color, Unit> {

        /* renamed from: d */
        public static final c f16691d = new c();

        public c() {
            super(3);
        }

        /* renamed from: a */
        public final void m11641a(@NotNull InterfaceC26244f interfaceC26244f, long j14, long j15) {
            C2933d1 c2933d1 = C2933d1.f16675a;
            c2933d1.m11634h(interfaceC26244f, j14, c2933d1.m11638l(), j15);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f, C21061g c21061g, Color color) {
            m11641a(interfaceC26244f, c21061g.getPackedValue(), color.getValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.d1$d */
    public static final class d extends Lambda implements Function1<InterfaceC26244f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2973k0 f16692d;

        /* renamed from: e */
        public final /* synthetic */ long f16693e;

        /* renamed from: f */
        public final /* synthetic */ long f16694f;

        /* renamed from: g */
        public final /* synthetic */ long f16695g;

        /* renamed from: h */
        public final /* synthetic */ long f16696h;

        /* renamed from: i */
        public final /* synthetic */ float f16697i;

        /* renamed from: j */
        public final /* synthetic */ float f16698j;

        /* renamed from: k */
        public final /* synthetic */ Function2<InterfaceC26244f, C21061g, Unit> f16699k;

        /* renamed from: l */
        public final /* synthetic */ Function3<InterfaceC26244f, C21061g, Color, Unit> f16700l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(C2973k0 c2973k0, long j14, long j15, long j16, long j17, float f14, float f15, Function2<? super InterfaceC26244f, ? super C21061g, Unit> function2, Function3<? super InterfaceC26244f, ? super C21061g, ? super Color, Unit> function3) {
            super(1);
            this.f16692d = c2973k0;
            this.f16693e = j14;
            this.f16694f = j15;
            this.f16695g = j16;
            this.f16696h = j17;
            this.f16697i = f14;
            this.f16698j = f15;
            this.f16699k = function2;
            this.f16700l = function3;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f interfaceC26244f) {
            C2933d1.f16675a.m11635i(interfaceC26244f, this.f16692d.getTickFractions(), this.f16692d.m11922f(), this.f16692d.m11921e(), this.f16693e, this.f16694f, this.f16695g, this.f16696h, interfaceC26244f.mo6766x(this.f16692d.m11937u()), interfaceC26244f.mo6766x(this.f16692d.m11933q()), interfaceC26244f.mo6766x(this.f16692d.m11924h()), this.f16697i, this.f16698j, this.f16699k, this.f16700l, true);
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.d1$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ C2973k0 f16702e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f16703f;

        /* renamed from: g */
        public final /* synthetic */ boolean f16704g;

        /* renamed from: h */
        public final /* synthetic */ C2927b1 f16705h;

        /* renamed from: i */
        public final /* synthetic */ Function2<InterfaceC26244f, C21061g, Unit> f16706i;

        /* renamed from: j */
        public final /* synthetic */ Function3<InterfaceC26244f, C21061g, Color, Unit> f16707j;

        /* renamed from: k */
        public final /* synthetic */ float f16708k;

        /* renamed from: l */
        public final /* synthetic */ float f16709l;

        /* renamed from: m */
        public final /* synthetic */ int f16710m;

        /* renamed from: n */
        public final /* synthetic */ int f16711n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(C2973k0 c2973k0, Modifier modifier, boolean z14, C2927b1 c2927b1, Function2<? super InterfaceC26244f, ? super C21061g, Unit> function2, Function3<? super InterfaceC26244f, ? super C21061g, ? super Color, Unit> function3, float f14, float f15, int i14, int i15) {
            super(2);
            this.f16702e = c2973k0;
            this.f16703f = modifier;
            this.f16704g = z14;
            this.f16705h = c2927b1;
            this.f16706i = function2;
            this.f16707j = function3;
            this.f16708k = f14;
            this.f16709l = f15;
            this.f16710m = i14;
            this.f16711n = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2933d1.this.m11630b(this.f16702e, this.f16703f, this.f16704g, this.f16705h, this.f16706i, this.f16707j, this.f16708k, this.f16709l, interfaceC3048a, C53512x1.m167679a(this.f16710m | 1), this.f16711n);
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.d1$f */
    public static final class f extends Lambda implements Function2<InterfaceC26244f, C21061g, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2927b1 f16712d;

        /* renamed from: e */
        public final /* synthetic */ boolean f16713e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C2927b1 c2927b1, boolean z14) {
            super(2);
            this.f16712d = c2927b1;
            this.f16713e = z14;
        }

        /* renamed from: a */
        public final void m11642a(@NotNull InterfaceC26244f interfaceC26244f, long j14) {
            C2933d1 c2933d1 = C2933d1.f16675a;
            c2933d1.m11634h(interfaceC26244f, j14, c2933d1.m11639m(), this.f16712d.m11589e(this.f16713e, true));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f, C21061g c21061g) {
            m11642a(interfaceC26244f, c21061g.getPackedValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.d1$g */
    public static final class g extends Lambda implements Function3<InterfaceC26244f, C21061g, Color, Unit> {

        /* renamed from: d */
        public static final g f16714d = new g();

        public g() {
            super(3);
        }

        /* renamed from: a */
        public final void m11643a(@NotNull InterfaceC26244f interfaceC26244f, long j14, long j15) {
            C2933d1 c2933d1 = C2933d1.f16675a;
            c2933d1.m11634h(interfaceC26244f, j14, c2933d1.m11638l(), j15);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f, C21061g c21061g, Color color) {
            m11643a(interfaceC26244f, c21061g.getPackedValue(), color.getValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.d1$h */
    public static final class h extends Lambda implements Function1<InterfaceC26244f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2939f1 f16715d;

        /* renamed from: e */
        public final /* synthetic */ long f16716e;

        /* renamed from: f */
        public final /* synthetic */ long f16717f;

        /* renamed from: g */
        public final /* synthetic */ long f16718g;

        /* renamed from: h */
        public final /* synthetic */ long f16719h;

        /* renamed from: i */
        public final /* synthetic */ float f16720i;

        /* renamed from: j */
        public final /* synthetic */ float f16721j;

        /* renamed from: k */
        public final /* synthetic */ Function2<InterfaceC26244f, C21061g, Unit> f16722k;

        /* renamed from: l */
        public final /* synthetic */ Function3<InterfaceC26244f, C21061g, Color, Unit> f16723l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(C2939f1 c2939f1, long j14, long j15, long j16, long j17, float f14, float f15, Function2<? super InterfaceC26244f, ? super C21061g, Unit> function2, Function3<? super InterfaceC26244f, ? super C21061g, ? super Color, Unit> function3) {
            super(1);
            this.f16715d = c2939f1;
            this.f16716e = j14;
            this.f16717f = j15;
            this.f16718g = j16;
            this.f16719h = j17;
            this.f16720i = f14;
            this.f16721j = f15;
            this.f16722k = function2;
            this.f16723l = function3;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f interfaceC26244f) {
            C2933d1.f16675a.m11635i(interfaceC26244f, this.f16715d.getTickFractions(), 0.0f, this.f16715d.m11738f(), this.f16716e, this.f16717f, this.f16718g, this.f16719h, interfaceC26244f.mo6766x(this.f16715d.m11748p()), interfaceC26244f.mo6764w(0), interfaceC26244f.mo6766x(this.f16715d.m11745m()), this.f16720i, this.f16721j, this.f16722k, this.f16723l, false);
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.d1$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ C2939f1 f16725e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f16726f;

        /* renamed from: g */
        public final /* synthetic */ boolean f16727g;

        /* renamed from: h */
        public final /* synthetic */ C2927b1 f16728h;

        /* renamed from: i */
        public final /* synthetic */ Function2<InterfaceC26244f, C21061g, Unit> f16729i;

        /* renamed from: j */
        public final /* synthetic */ Function3<InterfaceC26244f, C21061g, Color, Unit> f16730j;

        /* renamed from: k */
        public final /* synthetic */ float f16731k;

        /* renamed from: l */
        public final /* synthetic */ float f16732l;

        /* renamed from: m */
        public final /* synthetic */ int f16733m;

        /* renamed from: n */
        public final /* synthetic */ int f16734n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(C2939f1 c2939f1, Modifier modifier, boolean z14, C2927b1 c2927b1, Function2<? super InterfaceC26244f, ? super C21061g, Unit> function2, Function3<? super InterfaceC26244f, ? super C21061g, ? super Color, Unit> function3, float f14, float f15, int i14, int i15) {
            super(2);
            this.f16725e = c2939f1;
            this.f16726f = modifier;
            this.f16727g = z14;
            this.f16728h = c2927b1;
            this.f16729i = function2;
            this.f16730j = function3;
            this.f16731k = f14;
            this.f16732l = f15;
            this.f16733m = i14;
            this.f16734n = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2933d1.this.m11631c(this.f16725e, this.f16726f, this.f16727g, this.f16728h, this.f16729i, this.f16730j, this.f16731k, this.f16732l, interfaceC3048a, C53512x1.m167679a(this.f16733m | 1), this.f16734n);
        }
    }

    /* compiled from: Slider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.d1$j */
    public static final class j extends Lambda implements Function2<InterfaceC26244f, C21061g, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2927b1 f16735d;

        /* renamed from: e */
        public final /* synthetic */ boolean f16736e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C2927b1 c2927b1, boolean z14) {
            super(2);
            this.f16735d = c2927b1;
            this.f16736e = z14;
        }

        /* renamed from: a */
        public final void m11644a(@NotNull InterfaceC26244f interfaceC26244f, long j14) {
            C2933d1 c2933d1 = C2933d1.f16675a;
            c2933d1.m11634h(interfaceC26244f, j14, c2933d1.m11639m(), this.f16735d.m11589e(this.f16736e, true));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f, C21061g c21061g) {
            m11644a(interfaceC26244f, c21061g.getPackedValue());
            return Unit.f159932a;
        }
    }

    static {
        C42556q c42556q = C42556q.f169424a;
        TrackStopIndicatorSize = c42556q.m134043o();
        TickSize = c42556q.m134043o();
        trackPath = C3213q.m13537a();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m11629a(@org.jetbrains.annotations.NotNull p002a0.InterfaceC0016l r24, androidx.compose.p019ui.Modifier r25, androidx.compose.material3.C2927b1 r26, boolean r27, long r28, androidx.compose.runtime.InterfaceC3048a r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.C2933d1.m11629a(a0.l, androidx.compose.ui.Modifier, androidx.compose.material3.b1, boolean, long, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0258 A[PHI: r2
  0x0258: PHI (r2v14 kotlin.jvm.functions.Function2<? super f1.f, ? super d1.g, kotlin.Unit>) = 
  (r2v11 kotlin.jvm.functions.Function2<? super f1.f, ? super d1.g, kotlin.Unit>)
  (r2v15 kotlin.jvm.functions.Function2<? super f1.f, ? super d1.g, kotlin.Unit>)
 binds: [B:171:0x0256, B:167:0x024f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:193:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0112  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m11630b(@org.jetbrains.annotations.NotNull androidx.compose.material3.C2973k0 r25, androidx.compose.p019ui.Modifier r26, boolean r27, androidx.compose.material3.C2927b1 r28, kotlin.jvm.functions.Function2<? super p226f1.InterfaceC26244f, ? super p165d1.C21061g, kotlin.Unit> r29, kotlin.jvm.functions.Function3<? super p226f1.InterfaceC26244f, ? super p165d1.C21061g, ? super androidx.compose.p019ui.graphics.Color, kotlin.Unit> r30, float r31, float r32, androidx.compose.runtime.InterfaceC3048a r33, int r34, int r35) {
        /*
            Method dump skipped, instructions count: 717
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.C2933d1.m11630b(androidx.compose.material3.k0, androidx.compose.ui.Modifier, boolean, androidx.compose.material3.b1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, float, float, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0258 A[PHI: r2
  0x0258: PHI (r2v14 kotlin.jvm.functions.Function2<? super f1.f, ? super d1.g, kotlin.Unit>) = 
  (r2v11 kotlin.jvm.functions.Function2<? super f1.f, ? super d1.g, kotlin.Unit>)
  (r2v15 kotlin.jvm.functions.Function2<? super f1.f, ? super d1.g, kotlin.Unit>)
 binds: [B:171:0x0256, B:167:0x024f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:193:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0112  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m11631c(@org.jetbrains.annotations.NotNull androidx.compose.material3.C2939f1 r25, androidx.compose.p019ui.Modifier r26, boolean r27, androidx.compose.material3.C2927b1 r28, kotlin.jvm.functions.Function2<? super p226f1.InterfaceC26244f, ? super p165d1.C21061g, kotlin.Unit> r29, kotlin.jvm.functions.Function3<? super p226f1.InterfaceC26244f, ? super p165d1.C21061g, ? super androidx.compose.p019ui.graphics.Color, kotlin.Unit> r30, float r31, float r32, androidx.compose.runtime.InterfaceC3048a r33, int r34, int r35) {
        /*
            Method dump skipped, instructions count: 717
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.C2933d1.m11631c(androidx.compose.material3.f1, androidx.compose.ui.Modifier, boolean, androidx.compose.material3.b1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, float, float, androidx.compose.runtime.a, int, int):void");
    }

    @NotNull
    /* renamed from: f */
    public final C2927b1 m11632f(InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(1376295968, i14, -1, "androidx.compose.material3.SliderDefaults.colors (Slider.kt:845)");
        }
        C2927b1 c2927b1M11637k = m11637k(C3004v.f17500a.m12077a(interfaceC3048a, 6));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c2927b1M11637k;
    }

    @NotNull
    /* renamed from: g */
    public final C2927b1 m11633g(long j14, long j15, long j16, long j17, long j18, long j19, long j24, long j25, long j26, long j27, InterfaceC3048a interfaceC3048a, int i14, int i15, int i16) {
        long j28;
        long j29;
        long jM13138h = (i16 & 1) != 0 ? Color.INSTANCE.m13138h() : j14;
        long jM13138h2 = (i16 & 2) != 0 ? Color.INSTANCE.m13138h() : j15;
        long jM13138h3 = (i16 & 4) != 0 ? Color.INSTANCE.m13138h() : j16;
        long jM13138h4 = (i16 & 8) != 0 ? Color.INSTANCE.m13138h() : j17;
        long jM13138h5 = (i16 & 16) != 0 ? Color.INSTANCE.m13138h() : j18;
        long jM13138h6 = (i16 & 32) != 0 ? Color.INSTANCE.m13138h() : j19;
        long jM13138h7 = (i16 & 64) != 0 ? Color.INSTANCE.m13138h() : j24;
        long jM13138h8 = (i16 & 128) != 0 ? Color.INSTANCE.m13138h() : j25;
        long j34 = jM13138h;
        long jM13138h9 = (i16 & 256) != 0 ? Color.INSTANCE.m13138h() : j26;
        long jM13138h10 = (i16 & 512) != 0 ? Color.INSTANCE.m13138h() : j27;
        if (C3049b.m12463J()) {
            j28 = jM13138h9;
            j29 = jM13138h2;
            C3049b.m12472S(885588574, i14, i15, "androidx.compose.material3.SliderDefaults.colors (Slider.kt:887)");
        } else {
            j28 = jM13138h9;
            j29 = jM13138h2;
        }
        C2927b1 c2927b1M11585a = m11637k(C3004v.f17500a.m12077a(interfaceC3048a, 6)).m11585a(j34, j29, jM13138h3, jM13138h4, jM13138h5, jM13138h6, jM13138h7, jM13138h8, j28, jM13138h10);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c2927b1M11585a;
    }

    /* renamed from: h */
    public final void m11634h(InterfaceC26244f drawScope, long offset, float size, long color) {
        InterfaceC26244f.m77887a1(drawScope, color, drawScope.mo6765w1(size) / 2.0f, offset, 0.0f, null, null, 0, Constants.SWIPE_MIN_DISTANCE, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x01c1  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m11635i(p226f1.InterfaceC26244f r31, float[] r32, float r33, float r34, long r35, long r37, long r39, long r41, float r43, float r44, float r45, float r46, float r47, kotlin.jvm.functions.Function2<? super p226f1.InterfaceC26244f, ? super p165d1.C21061g, kotlin.Unit> r48, kotlin.jvm.functions.Function3<? super p226f1.InterfaceC26244f, ? super p165d1.C21061g, ? super androidx.compose.p019ui.graphics.Color, kotlin.Unit> r49, boolean r50) {
        /*
            Method dump skipped, instructions count: 539
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.C2933d1.m11635i(f1.f, float[], float, float, long, long, long, long, float, float, float, float, float, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, boolean):void");
    }

    /* renamed from: j */
    public final void m11636j(InterfaceC26244f interfaceC26244f, long j14, long j15, long j16, float f14, float f15) {
        long jM61868a = C21056b.m61868a(f14, f14);
        long jM61868a2 = C21056b.m61868a(f15, f15);
        C21065k c21065kM61956b = C21066l.m61956b(C21064j.m61944b(C21062h.m61909a(C21061g.m61896m(j14), 0.0f), C21068n.m61976a(C21067m.m61968i(j15), C21067m.m61966g(j15))), jM61868a, jM61868a2, jM61868a2, jM61868a);
        InterfaceC3195l1 interfaceC3195l1 = trackPath;
        InterfaceC3195l1.m13487r(interfaceC3195l1, c21065kM61956b, null, 2, null);
        InterfaceC26244f.m77891r1(interfaceC26244f, interfaceC3195l1, j16, 0.0f, null, null, 0, 60, null);
        interfaceC3195l1.rewind();
    }

    @NotNull
    /* renamed from: k */
    public final C2927b1 m11637k(@NotNull ColorScheme colorScheme) {
        C2927b1 defaultSliderColorsCached = colorScheme.getDefaultSliderColorsCached();
        if (defaultSliderColorsCached != null) {
            return defaultSliderColorsCached;
        }
        C42556q c42556q = C42556q.f169424a;
        C2927b1 c2927b1 = new C2927b1(C2937f.m11706d(colorScheme, c42556q.m134037i()), C2937f.m11706d(colorScheme, c42556q.m134030b()), C2937f.m11706d(colorScheme, c42556q.m134041m()), C2937f.m11706d(colorScheme, c42556q.m134041m()), C2937f.m11706d(colorScheme, c42556q.m134030b()), ColorKt.m279780compositeOverOWjLjI(Color.m13120n(C2937f.m11706d(colorScheme, c42556q.m134033e()), c42556q.m134034f(), 0.0f, 0.0f, 0.0f, 14, null), colorScheme.getSurface()), Color.m13120n(C2937f.m11706d(colorScheme, c42556q.m134031c()), c42556q.m134032d(), 0.0f, 0.0f, 0.0f, 14, null), Color.m13120n(C2937f.m11706d(colorScheme, c42556q.m134035g()), c42556q.m134036h(), 0.0f, 0.0f, 0.0f, 14, null), Color.m13120n(C2937f.m11706d(colorScheme, c42556q.m134035g()), c42556q.m134036h(), 0.0f, 0.0f, 0.0f, 14, null), Color.m13120n(C2937f.m11706d(colorScheme, c42556q.m134031c()), c42556q.m134032d(), 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.m11656L(c2927b1);
        return c2927b1;
    }

    /* renamed from: l */
    public final float m11638l() {
        return TickSize;
    }

    /* renamed from: m */
    public final float m11639m() {
        return TrackStopIndicatorSize;
    }
}
