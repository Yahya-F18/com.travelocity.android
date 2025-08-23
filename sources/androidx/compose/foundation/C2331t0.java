package androidx.compose.foundation;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.p019ui.focus.InterfaceC3115g;
import androidx.compose.p019ui.graphics.C3182i0;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3338r;
import androidx.compose.p019ui.layout.InterfaceC3340s;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import du3.C23268a;
import ju3.C38171b;
import kotlin.C53473n2;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.C76878a;
import kotlin.C76882b;
import kotlin.C76926m;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p226f1.InterfaceC26241c;
import p226f1.InterfaceC26242d;
import p396l2.C42753b;
import p396l2.C42754c;
import p396l2.C42759h;
import p396l2.EnumC42771t;
import p501p1.C59269h;
import p501p1.InterfaceC59290o;
import p501p1.InterfaceC59308x;
import xv3.C84078i;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: BasicMarquee.kt */
@Metadata(m122959d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B7\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0013J\u000f\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0013J@\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ&\u0010&\u001a\u00020#*\u00020\u001e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0016ø\u0001\u0000¢\u0006\u0004\b$\u0010%J#\u0010*\u001a\u00020\u0005*\u00020'2\u0006\u0010 \u001a\u00020(2\u0006\u0010)\u001a\u00020\u0005H\u0016¢\u0006\u0004\b*\u0010+J#\u0010,\u001a\u00020\u0005*\u00020'2\u0006\u0010 \u001a\u00020(2\u0006\u0010)\u001a\u00020\u0005H\u0016¢\u0006\u0004\b,\u0010+J#\u0010.\u001a\u00020\u0005*\u00020'2\u0006\u0010 \u001a\u00020(2\u0006\u0010-\u001a\u00020\u0005H\u0016¢\u0006\u0004\b.\u0010+J#\u0010/\u001a\u00020\u0005*\u00020'2\u0006\u0010 \u001a\u00020(2\u0006\u0010-\u001a\u00020\u0005H\u0016¢\u0006\u0004\b/\u0010+J\u0013\u00101\u001a\u00020\u0011*\u000200H\u0016¢\u0006\u0004\b1\u00102R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u0010\t\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00104R\u0016\u0010\n\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00104R\u001c\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b7\u00108R+\u0010@\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u00058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R+\u0010D\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u00058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bA\u0010;\u001a\u0004\bB\u0010=\"\u0004\bC\u0010?R+\u0010L\u001a\u00020E2\u0006\u00109\u001a\u00020E8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u0018\u0010P\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR+\u0010\f\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u000b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bQ\u0010G\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR1\u0010\b\u001a\u00020\u00072\u0006\u00109\u001a\u00020\u00078F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bV\u0010G\u001a\u0004\bW\u0010=\"\u0004\bX\u0010?R \u0010^\u001a\u000e\u0012\u0004\u0012\u00020Z\u0012\u0004\u0012\u00020[0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u001b\u0010b\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010=R\u0014\u0010e\u001a\u00020Z8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bc\u0010d\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006f"}, m122960d2 = {"Landroidx/compose/foundation/t0;", "Landroidx/compose/ui/Modifier$a;", "Lp1/x;", "Lp1/o;", "Landroidx/compose/ui/focus/g;", "", "iterations", "Landroidx/compose/foundation/s0;", "animationMode", "delayMillis", "initialDelayMillis", "Landroidx/compose/foundation/u0;", "spacing", "Ll2/h;", "velocity", "<init>", "(IIIILandroidx/compose/foundation/u0;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "Y1", "()V", "Z1", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onAttach", "onDetach", "f2", "(IIIILandroidx/compose/foundation/u0;F)V", "Landroidx/compose/ui/focus/f0;", "focusState", "onFocusEvent", "(Landroidx/compose/ui/focus/f0;)V", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "Landroidx/compose/ui/layout/s;", "Landroidx/compose/ui/layout/r;", OTUXParamsKeys.OT_UX_HEIGHT, "minIntrinsicWidth", "(Landroidx/compose/ui/layout/s;Landroidx/compose/ui/layout/r;I)I", "maxIntrinsicWidth", OTUXParamsKeys.OT_UX_WIDTH, "minIntrinsicHeight", "maxIntrinsicHeight", "Lf1/c;", "draw", "(Lf1/c;)V", "d", "I", "e", PhoneLaunchActivity.TAG, "g", "F", "<set-?>", "h", "Ln0/f1;", "U1", "()I", "c2", "(I)V", "contentWidth", "i", "T1", "b2", "containerWidth", "", "j", "Ln0/i1;", "W1", "()Z", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_DROP_OFF_DATE_FORMAT_2, "(Z)V", "hasFocus", "Lxv3/b2;", "k", "Lxv3/b2;", "animationJob", "l", "getSpacing", "()Landroidx/compose/foundation/u0;", "e2", "(Landroidx/compose/foundation/u0;)V", "m", "S1", "a2", "Lv/a;", "", "Lv/m;", "n", "Lv/a;", "offset", "o", "Ln0/d3;", "X1", "spacingPx", "V1", "()F", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.t0 */
/* loaded from: classes.dex */
public final class C2331t0 extends Modifier.AbstractC3066a implements InterfaceC59308x, InterfaceC59290o, InterfaceC3115g {

    /* renamed from: d, reason: from kotlin metadata */
    public int iterations;

    /* renamed from: e, reason: from kotlin metadata */
    public int delayMillis;

    /* renamed from: f, reason: from kotlin metadata */
    public int initialDelayMillis;

    /* renamed from: g, reason: from kotlin metadata */
    public float velocity;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53434f1 contentWidth;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53434f1 containerWidth;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 hasFocus;

    /* renamed from: k, reason: from kotlin metadata */
    public InterfaceC84046b2 animationJob;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 spacing;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 animationMode;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final C76878a<Float, C76926m> offset;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3 spacingPx;

    /* compiled from: BasicMarquee.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.t0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f11763a;

        static {
            int[] iArr = new int[EnumC42771t.values().length];
            try {
                iArr[EnumC42771t.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC42771t.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f11763a = iArr;
        }
    }

    /* compiled from: BasicMarquee.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.t0$b */
    public static final class b extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f11764d;

        /* renamed from: e */
        public final /* synthetic */ C2331t0 f11765e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC3298c1 abstractC3298c1, C2331t0 c2331t0) {
            super(1);
            this.f11764d = abstractC3298c1;
            this.f11765e = c2331t0;
        }

        /* renamed from: a */
        public final void m8755a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a.m14011w(aVar, this.f11764d, C38171b.m114355d((-((Number) this.f11765e.offset.m240822n()).floatValue()) * this.f11765e.m8744V1()), 0, 0.0f, null, 12, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m8755a(aVar);
            return Unit.f159932a;
        }
    }

    /* compiled from: BasicMarquee.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.MarqueeModifierNode$restartAnimation$1", m123675f = "BasicMarquee.kt", m123676l = {349, 350}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.t0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f11766d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84046b2 f11767e;

        /* renamed from: f */
        public final /* synthetic */ C2331t0 f11768f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC84046b2 interfaceC84046b2, C2331t0 c2331t0, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f11767e = interfaceC84046b2;
            this.f11768f = c2331t0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new c(this.f11767e, this.f11768f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
        
            if (r5.m8748Z1(r4) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r4.f11766d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r5)
                goto L39
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.m122984b(r5)
                goto L2e
            L1e:
                kotlin.ResultKt.m122984b(r5)
                xv3.b2 r5 = r4.f11767e
                if (r5 == 0) goto L2e
                r4.f11766d = r3
                java.lang.Object r5 = r5.mo264435l0(r4)
                if (r5 != r0) goto L2e
                goto L38
            L2e:
                androidx.compose.foundation.t0 r5 = r4.f11768f
                r4.f11766d = r2
                java.lang.Object r4 = androidx.compose.foundation.C2331t0.m8740R1(r5, r4)
                if (r4 != r0) goto L39
            L38:
                return r0
            L39:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.C2331t0.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BasicMarquee.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.MarqueeModifierNode$runAnimation$2", m123675f = "BasicMarquee.kt", m123676l = {371}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.t0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f11769d;

        /* compiled from: BasicMarquee.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.t0$d$a */
        public static final class a extends Lambda implements Function0<Float> {

            /* renamed from: d */
            public final /* synthetic */ C2331t0 f11771d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2331t0 c2331t0) {
                super(0);
                this.f11771d = c2331t0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Float invoke() {
                if (this.f11771d.m8743U1() <= this.f11771d.m8742T1()) {
                    return null;
                }
                if (!C2318s0.m8680e(this.f11771d.m8741S1(), C2318s0.INSTANCE.m8684a()) || this.f11771d.m8745W1()) {
                    return Float.valueOf(this.f11771d.m8743U1() + this.f11771d.m8746X1());
                }
                return null;
            }
        }

        /* compiled from: BasicMarquee.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@"}, m122960d2 = {"<anonymous>", "", "contentWithSpacingWidth", ""}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "androidx.compose.foundation.MarqueeModifierNode$runAnimation$2$2", m123675f = "BasicMarquee.kt", m123676l = {384, 386, 390, 390}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.t0$d$b */
        public static final class b extends SuspendLambda implements Function2<Float, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public Object f11772d;

            /* renamed from: e */
            public int f11773e;

            /* renamed from: f */
            public /* synthetic */ Object f11774f;

            /* renamed from: g */
            public final /* synthetic */ C2331t0 f11775g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C2331t0 c2331t0, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f11775g = c2331t0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                b bVar = new b(this.f11775g, continuation);
                bVar.f11774f = obj;
                return bVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:29:0x00bb, code lost:
            
                if (r0.m240829u(r1, r20) != r8) goto L31;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r21) throws java.lang.Throwable {
                /*
                    r20 = this;
                    r5 = r20
                    java.lang.Object r8 = du3.C23268a.m68194g()
                    int r0 = r5.f11773e
                    r9 = 4
                    r10 = 3
                    r1 = 2
                    r2 = 1
                    r11 = 0
                    r12 = 0
                    if (r0 == 0) goto L47
                    if (r0 == r2) goto L36
                    if (r0 == r1) goto L2e
                    if (r0 == r10) goto L29
                    if (r0 == r9) goto L20
                    java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                    java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                    r0.<init>(r1)
                    throw r0
                L20:
                    java.lang.Object r0 = r5.f11774f
                    java.lang.Throwable r0 = (java.lang.Throwable) r0
                    kotlin.ResultKt.m122984b(r21)
                    goto Ld8
                L29:
                    kotlin.ResultKt.m122984b(r21)
                    goto Lbe
                L2e:
                    kotlin.ResultKt.m122984b(r21)     // Catch: java.lang.Throwable -> L33
                    goto Lab
                L33:
                    r0 = move-exception
                    goto Lc1
                L36:
                    java.lang.Object r0 = r5.f11772d
                    v.i r0 = (kotlin.InterfaceC76910i) r0
                    java.lang.Object r2 = r5.f11774f
                    java.lang.Float r2 = (java.lang.Float) r2
                    kotlin.ResultKt.m122984b(r21)
                    r19 = r2
                    r2 = r0
                    r0 = r19
                    goto L91
                L47:
                    kotlin.ResultKt.m122984b(r21)
                    java.lang.Object r0 = r5.f11774f
                    java.lang.Float r0 = (java.lang.Float) r0
                    if (r0 != 0) goto L53
                    kotlin.Unit r0 = kotlin.Unit.f159932a
                    return r0
                L53:
                    androidx.compose.foundation.t0 r3 = r5.f11775g
                    int r13 = androidx.compose.foundation.C2331t0.m8736N1(r3)
                    float r14 = r0.floatValue()
                    androidx.compose.foundation.t0 r3 = r5.f11775g
                    int r15 = androidx.compose.foundation.C2331t0.m8735M1(r3)
                    androidx.compose.foundation.t0 r3 = r5.f11775g
                    int r16 = androidx.compose.foundation.C2331t0.m8732J1(r3)
                    androidx.compose.foundation.t0 r3 = r5.f11775g
                    float r17 = androidx.compose.foundation.C2331t0.m8739Q1(r3)
                    androidx.compose.foundation.t0 r3 = r5.f11775g
                    l2.d r18 = p501p1.C59269h.m185267i(r3)
                    v.i r3 = androidx.compose.foundation.C1888g.m6795a(r13, r14, r15, r16, r17, r18)
                    androidx.compose.foundation.t0 r4 = r5.f11775g
                    v.a r4 = androidx.compose.foundation.C2331t0.m8737O1(r4)
                    java.lang.Float r6 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r12)
                    r5.f11774f = r0
                    r5.f11772d = r3
                    r5.f11773e = r2
                    java.lang.Object r2 = r4.m240829u(r6, r5)
                    if (r2 != r8) goto L90
                    goto Ld7
                L90:
                    r2 = r3
                L91:
                    androidx.compose.foundation.t0 r3 = r5.f11775g     // Catch: java.lang.Throwable -> L33
                    v.a r3 = androidx.compose.foundation.C2331t0.m8737O1(r3)     // Catch: java.lang.Throwable -> L33
                    r5.f11774f = r11     // Catch: java.lang.Throwable -> L33
                    r5.f11772d = r11     // Catch: java.lang.Throwable -> L33
                    r5.f11773e = r1     // Catch: java.lang.Throwable -> L33
                    r1 = r0
                    r0 = r3
                    r3 = 0
                    r4 = 0
                    r6 = 12
                    r7 = 0
                    java.lang.Object r0 = kotlin.C76878a.m240813g(r0, r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L33
                    if (r0 != r8) goto Lab
                    goto Ld7
                Lab:
                    androidx.compose.foundation.t0 r0 = r5.f11775g
                    v.a r0 = androidx.compose.foundation.C2331t0.m8737O1(r0)
                    java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r12)
                    r5.f11773e = r10
                    java.lang.Object r0 = r0.m240829u(r1, r5)
                    if (r0 != r8) goto Lbe
                    goto Ld7
                Lbe:
                    kotlin.Unit r0 = kotlin.Unit.f159932a
                    return r0
                Lc1:
                    androidx.compose.foundation.t0 r1 = r5.f11775g
                    v.a r1 = androidx.compose.foundation.C2331t0.m8737O1(r1)
                    java.lang.Float r2 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r12)
                    r5.f11774f = r0
                    r5.f11772d = r11
                    r5.f11773e = r9
                    java.lang.Object r1 = r1.m240829u(r2, r5)
                    if (r1 != r8) goto Ld8
                Ld7:
                    return r8
                Ld8:
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.C2331t0.d.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Float f14, Continuation<? super Unit> continuation) {
                return ((b) create(f14, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C2331t0.this.new d(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f11769d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM167632s = C53493s2.m167632s(new a(C2331t0.this));
                b bVar = new b(C2331t0.this, null);
                this.f11769d = 1;
                if (C5608k.m25696k(interfaceC5604iM167632s, bVar, this) == objM68194g) {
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

    /* compiled from: BasicMarquee.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "g", "()Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.t0$e */
    public static final class e extends Lambda implements Function0<Integer> {

        /* renamed from: d */
        public final /* synthetic */ C2331t0 f11776d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC2655u0 interfaceC2655u0, C2331t0 c2331t0) {
            super(0);
            this.f11776d = c2331t0;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            C2331t0 c2331t0 = this.f11776d;
            C59269h.m185267i(c2331t0);
            c2331t0.m8743U1();
            c2331t0.m8742T1();
            throw null;
        }
    }

    public /* synthetic */ C2331t0(int i14, int i15, int i16, int i17, InterfaceC2655u0 interfaceC2655u0, float f14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, i15, i16, i17, interfaceC2655u0, f14);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: S1 */
    public final int m8741S1() {
        return ((C2318s0) this.animationMode.getValue()).getValue();
    }

    /* renamed from: T1 */
    public final int m8742T1() {
        return this.containerWidth.getIntValue();
    }

    /* renamed from: U1 */
    public final int m8743U1() {
        return this.contentWidth.getIntValue();
    }

    /* renamed from: V1 */
    public final float m8744V1() {
        float fSignum = Math.signum(this.velocity);
        int i14 = a.f11763a[C59269h.m185270l(this).ordinal()];
        int i15 = 1;
        if (i14 != 1) {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i15 = -1;
        }
        return fSignum * i15;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: W1 */
    public final boolean m8745W1() {
        return ((Boolean) this.hasFocus.getValue()).booleanValue();
    }

    /* renamed from: X1 */
    public final int m8746X1() {
        return ((Number) this.spacingPx.getValue()).intValue();
    }

    /* renamed from: Y1 */
    public final void m8747Y1() {
        InterfaceC84046b2 interfaceC84046b2 = this.animationJob;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        if (getIsAttached()) {
            this.animationJob = C84086k.m264625d(getCoroutineScope(), null, null, new c(interfaceC84046b2, this, null), 3, null);
        }
    }

    /* renamed from: Z1 */
    public final Object m8748Z1(Continuation<? super Unit> continuation) {
        if (this.iterations <= 0) {
            return Unit.f159932a;
        }
        Object objM264606g = C84078i.m264606g(C1866a0.f9107d, new d(null), continuation);
        return objM264606g == C23268a.m68194g() ? objM264606g : Unit.f159932a;
    }

    /* renamed from: a2 */
    public final void m8749a2(int i14) {
        this.animationMode.setValue(C2318s0.m8677b(i14));
    }

    /* renamed from: b2 */
    public final void m8750b2(int i14) {
        this.containerWidth.setIntValue(i14);
    }

    /* renamed from: c2 */
    public final void m8751c2(int i14) {
        this.contentWidth.setIntValue(i14);
    }

    /* renamed from: d2 */
    public final void m8752d2(boolean z14) {
        this.hasFocus.setValue(Boolean.valueOf(z14));
    }

    @Override // p501p1.InterfaceC59290o
    public void draw(@NotNull InterfaceC26241c interfaceC26241c) {
        float fFloatValue = this.offset.m240822n().floatValue() * m8744V1();
        boolean z14 = m8744V1() != 1.0f ? this.offset.m240822n().floatValue() < ((float) m8742T1()) : this.offset.m240822n().floatValue() < ((float) m8743U1());
        boolean z15 = m8744V1() != 1.0f ? this.offset.m240822n().floatValue() > ((float) m8746X1()) : this.offset.m240822n().floatValue() > ((float) ((m8743U1() + m8746X1()) - m8742T1()));
        float fM8743U1 = m8744V1() == 1.0f ? m8743U1() + m8746X1() : (-m8743U1()) - m8746X1();
        float fM8742T1 = fFloatValue + m8742T1();
        float fM61966g = C21067m.m61966g(interfaceC26241c.mo77893d());
        int iM13369b = C3182i0.INSTANCE.m13369b();
        InterfaceC26242d drawContext = interfaceC26241c.getDrawContext();
        long jMo77859d = drawContext.mo77859d();
        drawContext.mo77857b().mo13211v();
        try {
            drawContext.getTransform().mo77867a(fFloatValue, 0.0f, fM8742T1, fM61966g, iM13369b);
            if (z14) {
                interfaceC26241c.mo77875z0();
            }
            if (z15) {
                interfaceC26241c.getDrawContext().getTransform().mo77868b(fM8743U1, 0.0f);
                try {
                    interfaceC26241c.mo77875z0();
                    interfaceC26241c.getDrawContext().getTransform().mo77868b(-fM8743U1, -0.0f);
                } catch (Throwable th4) {
                    interfaceC26241c.getDrawContext().getTransform().mo77868b(-fM8743U1, -0.0f);
                    throw th4;
                }
            }
            drawContext.mo77857b().mo13207n();
            drawContext.mo77860e(jMo77859d);
        } catch (Throwable th5) {
            drawContext.mo77857b().mo13207n();
            drawContext.mo77860e(jMo77859d);
            throw th5;
        }
    }

    /* renamed from: e2 */
    public final void m8753e2(@NotNull InterfaceC2655u0 interfaceC2655u0) {
        this.spacing.setValue(interfaceC2655u0);
    }

    /* renamed from: f2 */
    public final void m8754f2(int iterations, int animationMode, int delayMillis, int initialDelayMillis, @NotNull InterfaceC2655u0 spacing, float velocity) {
        m8753e2(spacing);
        m8749a2(animationMode);
        if (this.iterations == iterations && this.delayMillis == delayMillis && this.initialDelayMillis == initialDelayMillis && C42759h.m134764r(this.velocity, velocity)) {
            return;
        }
        this.iterations = iterations;
        this.delayMillis = delayMillis;
        this.initialDelayMillis = initialDelayMillis;
        this.velocity = velocity;
        m8747Y1();
    }

    @Override // p501p1.InterfaceC59308x
    public int maxIntrinsicHeight(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return interfaceC3338r.mo14136o0(Integer.MAX_VALUE);
    }

    @Override // p501p1.InterfaceC59308x
    public int maxIntrinsicWidth(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return interfaceC3338r.mo14134W0(i14);
    }

    @Override // p501p1.InterfaceC59308x
    @NotNull
    /* renamed from: measure-3p2s80s */
    public InterfaceC3324l0 mo279706measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(C42753b.m134719d(j14, 0, Integer.MAX_VALUE, 0, 0, 13, null));
        m8750b2(C42754c.m134747i(j14, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()));
        m8751c2(abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, m8742T1(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new b(abstractC3298c1Mo14089Y0, this), 4, null);
    }

    @Override // p501p1.InterfaceC59308x
    public int minIntrinsicHeight(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return interfaceC3338r.mo14132I0(Integer.MAX_VALUE);
    }

    @Override // p501p1.InterfaceC59308x
    public int minIntrinsicWidth(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return 0;
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onAttach() {
        m8747Y1();
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onDetach() {
        InterfaceC84046b2 interfaceC84046b2 = this.animationJob;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this.animationJob = null;
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3115g
    public void onFocusEvent(@NotNull InterfaceC3114f0 focusState) {
        m8752d2(focusState.mo12973b());
    }

    public C2331t0(int i14, int i15, int i16, int i17, InterfaceC2655u0 interfaceC2655u0, float f14) {
        this.iterations = i14;
        this.delayMillis = i16;
        this.initialDelayMillis = i17;
        this.velocity = f14;
        this.contentWidth = C53473n2.m167575a(0);
        this.containerWidth = C53473n2.m167575a(0);
        this.hasFocus = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        this.spacing = C53513x2.m167685f(interfaceC2655u0, null, 2, null);
        this.animationMode = C53513x2.m167685f(C2318s0.m8677b(i15), null, 2, null);
        this.offset = C76882b.m240842b(0.0f, 0.0f, 2, null);
        this.spacingPx = C53493s2.m167617d(new e(interfaceC2655u0, this));
    }
}
