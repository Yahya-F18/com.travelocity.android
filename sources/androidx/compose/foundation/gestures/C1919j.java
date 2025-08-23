package androidx.compose.foundation.gestures;

import androidx.compose.foundation.EnumC2657v0;
import androidx.compose.foundation.relocation.InterfaceC2312h;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.input.nestedscroll.C3266f;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import du3.C23268a;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21063i;
import p165d1.C21067m;
import p396l2.C42769r;
import p396l2.C42770s;
import p500p0.C59138b;
import p501p1.C59263f;
import p501p1.C59269h;
import p501p1.InterfaceC59260e;
import p501p1.InterfaceC59306w;
import xv3.C84056d2;
import xv3.C84061e2;
import xv3.C84086k;
import xv3.C84106p;
import xv3.EnumC84111q0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84098n;
import xv3.InterfaceC84103o0;

/* compiled from: ContentInViewNode.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001[B)\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0015\u001a\u00020\u00142\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0013H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010 \u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\"\u0010#J\u0011\u0010$\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0014H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020(2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b)\u0010*J\u0011\u0010+\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b+\u0010%J\"\u0010.\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u001bH\u0002ø\u0001\u0000¢\u0006\u0004\b.\u0010/J \u00100\u001a\u00020\t*\u00020\u000f2\b\b\u0002\u0010\u001c\u001a\u00020\u001bH\u0002ø\u0001\u0000¢\u0006\u0004\b0\u00101J\"\u00103\u001a\u0002022\u0006\u0010,\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u001bH\u0002ø\u0001\u0000¢\u0006\u0004\b3\u00104J\u001f\u00107\u001a\u000206*\u00020\u001b2\u0006\u00105\u001a\u00020\u001bH\u0082\u0002ø\u0001\u0000¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\u000206*\u0002092\u0006\u00105\u001a\u000209H\u0082\u0002ø\u0001\u0000¢\u0006\u0004\b:\u00108R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010F\u001a\u00020\t8\u0016X\u0096D¢\u0006\f\n\u0004\bC\u0010@\u001a\u0004\bD\u0010ER\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010M\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010P\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010R\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010@R*\u0010X\u001a\u00020\u001b2\u0006\u0010S\u001a\u00020\u001b8\u0000@BX\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u0016\u0010Z\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010@\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\\"}, m122960d2 = {"Landroidx/compose/foundation/gestures/j;", "Landroidx/compose/ui/Modifier$a;", "Landroidx/compose/foundation/relocation/h;", "Lp1/w;", "Lp1/e;", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "Landroidx/compose/foundation/gestures/p0;", "scrollingLogic", "", "reverseDirection", "Landroidx/compose/foundation/gestures/h;", "bringIntoViewSpec", "<init>", "(Landroidx/compose/foundation/gestures/c0;Landroidx/compose/foundation/gestures/p0;ZLandroidx/compose/foundation/gestures/h;)V", "Ld1/i;", "localRect", "o0", "(Ld1/i;)Ld1/i;", "Lkotlin/Function0;", "", "x1", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/layout/w;", "newBounds", "b2", "(Landroidx/compose/ui/layout/w;)V", "Ll2/r;", "size", "onRemeasured-ozmzZPI", "(J)V", "onRemeasured", "e2", "(Landroidx/compose/foundation/gestures/c0;ZLandroidx/compose/foundation/gestures/h;)V", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_DROP_OFF_DATE_FORMAT_2, "()Landroidx/compose/foundation/gestures/h;", "W1", "()Ld1/i;", "a2", "()V", "", "R1", "(Landroidx/compose/foundation/gestures/h;)F", "V1", "childBounds", "containerSize", "U1", "(Ld1/i;J)Ld1/i;", "Y1", "(Ld1/i;J)Z", "Ld1/g;", "c2", "(Ld1/i;J)J", "other", "", "S1", "(JJ)I", "Ld1/m;", "T1", "d", "Landroidx/compose/foundation/gestures/c0;", "e", "Landroidx/compose/foundation/gestures/p0;", PhoneLaunchActivity.TAG, "Z", "g", "Landroidx/compose/foundation/gestures/h;", "h", "getShouldAutoInvalidate", "()Z", "shouldAutoInvalidate", "Landroidx/compose/foundation/gestures/g;", "i", "Landroidx/compose/foundation/gestures/g;", "bringIntoViewRequests", "j", "Landroidx/compose/ui/layout/w;", "focusedChild", "k", "Ld1/i;", "focusedChildBoundsFromPreviousRemeasure", "l", "trackingFocusedChild", "<set-?>", "m", "J", "X1", "()J", "viewportSize", "n", "isAnimationRunning", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.gestures.j */
/* loaded from: classes.dex */
public final class C1919j extends Modifier.AbstractC3066a implements InterfaceC2312h, InterfaceC59306w, InterfaceC59260e {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public EnumC1906c0 orientation;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C1932p0 scrollingLogic;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean reverseDirection;

    /* renamed from: g, reason: from kotlin metadata */
    public InterfaceC1915h bringIntoViewSpec;

    /* renamed from: h, reason: from kotlin metadata */
    public final boolean shouldAutoInvalidate;

    /* renamed from: j, reason: from kotlin metadata */
    public InterfaceC3348w focusedChild;

    /* renamed from: k, reason: from kotlin metadata */
    public C21063i focusedChildBoundsFromPreviousRemeasure;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean trackingFocusedChild;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean isAnimationRunning;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C1913g bringIntoViewRequests = new C1913g();

    /* renamed from: m, reason: from kotlin metadata */
    public long viewportSize = C42769r.INSTANCE.m134850a();

    /* compiled from: ContentInViewNode.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\r\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Landroidx/compose/foundation/gestures/j$a;", "", "Lkotlin/Function0;", "Ld1/i;", "currentBounds", "Lxv3/n;", "", "continuation", "<init>", "(Lkotlin/jvm/functions/Function0;Lxv3/n;)V", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function0;", "b", "()Lkotlin/jvm/functions/Function0;", "Lxv3/n;", "()Lxv3/n;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.gestures.j$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Function0<C21063i> currentBounds;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC84098n<Unit> continuation;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull Function0<C21063i> function0, @NotNull InterfaceC84098n<? super Unit> interfaceC84098n) {
            this.currentBounds = function0;
            this.continuation = interfaceC84098n;
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC84098n<Unit> m6919a() {
            return this.continuation;
        }

        @NotNull
        /* renamed from: b */
        public final Function0<C21063i> m6920b() {
            return this.currentBounds;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0050  */
        @org.jetbrains.annotations.NotNull
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.String toString() {
            /*
                r4 = this;
                xv3.n<kotlin.Unit> r0 = r4.continuation
                kotlin.coroutines.CoroutineContext r0 = r0.getContext()
                xv3.n0$a r1 = xv3.CoroutineName.INSTANCE
                kotlin.coroutines.CoroutineContext$Element r0 = r0.get(r1)
                xv3.n0 r0 = (xv3.CoroutineName) r0
                if (r0 == 0) goto L15
                java.lang.String r0 = r0.getName()
                goto L16
            L15:
                r0 = 0
            L16:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "Request@"
                r1.append(r2)
                int r2 = r4.hashCode()
                r3 = 16
                int r3 = kotlin.text.CharsKt.checkRadix(r3)
                java.lang.String r2 = java.lang.Integer.toString(r2, r3)
                java.lang.String r3 = "toString(this, checkRadix(radix))"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
                r1.append(r2)
                if (r0 == 0) goto L50
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                r3 = 91
                r2.append(r3)
                r2.append(r0)
                java.lang.String r0 = "]("
                r2.append(r0)
                java.lang.String r0 = r2.toString()
                if (r0 != 0) goto L52
            L50:
                java.lang.String r0 = "("
            L52:
                r1.append(r0)
                java.lang.String r0 = "currentBounds()="
                r1.append(r0)
                kotlin.jvm.functions.Function0<d1.i> r0 = r4.currentBounds
                java.lang.Object r0 = r0.invoke()
                r1.append(r0)
                java.lang.String r0 = ", continuation="
                r1.append(r0)
                xv3.n<kotlin.Unit> r4 = r4.continuation
                r1.append(r4)
                r4 = 41
                r1.append(r4)
                java.lang.String r4 = r1.toString()
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1919j.a.toString():java.lang.String");
        }
    }

    /* compiled from: ContentInViewNode.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.gestures.j$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f9347a;

        static {
            int[] iArr = new int[EnumC1906c0.values().length];
            try {
                iArr[EnumC1906c0.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1906c0.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f9347a = iArr;
        }
    }

    /* compiled from: ContentInViewNode.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2", m123675f = "ContentInViewNode.kt", m123676l = {196}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.j$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9348d;

        /* renamed from: e */
        public /* synthetic */ Object f9349e;

        /* renamed from: g */
        public final /* synthetic */ C1904b1 f9351g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC1915h f9352h;

        /* compiled from: ContentInViewNode.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/gestures/b0;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/b0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1", m123675f = "ContentInViewNode.kt", m123676l = {201}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.gestures.j$c$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC1903b0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f9353d;

            /* renamed from: e */
            public /* synthetic */ Object f9354e;

            /* renamed from: f */
            public final /* synthetic */ C1904b1 f9355f;

            /* renamed from: g */
            public final /* synthetic */ C1919j f9356g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC1915h f9357h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC84046b2 f9358i;

            /* compiled from: ContentInViewNode.kt */
            @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "delta", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            /* renamed from: androidx.compose.foundation.gestures.j$c$a$a, reason: collision with other inner class name */
            public static final class C89075a extends Lambda implements Function1<Float, Unit> {

                /* renamed from: d */
                public final /* synthetic */ C1919j f9359d;

                /* renamed from: e */
                public final /* synthetic */ C1904b1 f9360e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC84046b2 f9361f;

                /* renamed from: g */
                public final /* synthetic */ InterfaceC1903b0 f9362g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89075a(C1919j c1919j, C1904b1 c1904b1, InterfaceC84046b2 interfaceC84046b2, InterfaceC1903b0 interfaceC1903b0) {
                    super(1);
                    this.f9359d = c1919j;
                    this.f9360e = c1904b1;
                    this.f9361f = interfaceC84046b2;
                    this.f9362g = interfaceC1903b0;
                }

                /* renamed from: a */
                public final void m6922a(float f14) {
                    float f15 = this.f9359d.reverseDirection ? 1.0f : -1.0f;
                    C1932p0 c1932p0 = this.f9359d.scrollingLogic;
                    float fM7016A = f15 * c1932p0.m7016A(c1932p0.m7027u(this.f9362g.mo6824b(c1932p0.m7027u(c1932p0.m7017B(f15 * f14)), C3266f.INSTANCE.m13870d())));
                    if (Math.abs(fM7016A) < Math.abs(f14)) {
                        C84061e2.m264503f(this.f9361f, "Scroll animation cancelled because scroll was not consumed (" + fM7016A + " < " + f14 + ')', null, 2, null);
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Float f14) {
                    m6922a(f14.floatValue());
                    return Unit.f159932a;
                }
            }

            /* compiled from: ContentInViewNode.kt */
            @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: androidx.compose.foundation.gestures.j$c$a$b */
            public static final class b extends Lambda implements Function0<Unit> {

                /* renamed from: d */
                public final /* synthetic */ C1919j f9363d;

                /* renamed from: e */
                public final /* synthetic */ C1904b1 f9364e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC1915h f9365f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(C1919j c1919j, C1904b1 c1904b1, InterfaceC1915h interfaceC1915h) {
                    super(0);
                    this.f9363d = c1919j;
                    this.f9364e = c1904b1;
                    this.f9365f = interfaceC1915h;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    C1913g c1913g = this.f9363d.bringIntoViewRequests;
                    C1919j c1919j = this.f9363d;
                    while (true) {
                        if (!c1913g.requests.m185082t()) {
                            break;
                        }
                        C21063i c21063iInvoke = ((a) c1913g.requests.m185083u()).m6920b().invoke();
                        if (!(c21063iInvoke == null ? true : C1919j.m6903Z1(c1919j, c21063iInvoke, 0L, 1, null))) {
                            break;
                        } else {
                            ((a) c1913g.requests.m185087y(c1913g.requests.getSize() - 1)).m6919a().resumeWith(Result.m122974b(Unit.f159932a));
                        }
                    }
                    if (this.f9363d.trackingFocusedChild) {
                        C21063i c21063iM6909W1 = this.f9363d.m6909W1();
                        if (c21063iM6909W1 != null && C1919j.m6903Z1(this.f9363d, c21063iM6909W1, 0L, 1, null)) {
                            this.f9363d.trackingFocusedChild = false;
                        }
                    }
                    this.f9364e.m6834j(this.f9363d.m6904R1(this.f9365f));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C1904b1 c1904b1, C1919j c1919j, InterfaceC1915h interfaceC1915h, InterfaceC84046b2 interfaceC84046b2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f9355f = c1904b1;
                this.f9356g = c1919j;
                this.f9357h = interfaceC1915h;
                this.f9358i = interfaceC84046b2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.f9355f, this.f9356g, this.f9357h, this.f9358i, continuation);
                aVar.f9354e = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f9353d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC1903b0 interfaceC1903b0 = (InterfaceC1903b0) this.f9354e;
                    this.f9355f.m6834j(this.f9356g.m6904R1(this.f9357h));
                    C1904b1 c1904b1 = this.f9355f;
                    C89075a c89075a = new C89075a(this.f9356g, c1904b1, this.f9358i, interfaceC1903b0);
                    b bVar = new b(this.f9356g, this.f9355f, this.f9357h);
                    this.f9353d = 1;
                    if (c1904b1.m6832h(c89075a, bVar, this) == objM68194g) {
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
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull InterfaceC1903b0 interfaceC1903b0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC1903b0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C1904b1 c1904b1, InterfaceC1915h interfaceC1915h, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f9351g = c1904b1;
            this.f9352h = interfaceC1915h;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            c cVar = C1919j.this.new c(this.f9351g, this.f9352h, continuation);
            cVar.f9349e = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9348d;
            try {
                try {
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC84046b2 interfaceC84046b2M264476m = C84056d2.m264476m(((InterfaceC84103o0) this.f9349e).getCoroutineContext());
                        C1919j.this.isAnimationRunning = true;
                        C1932p0 c1932p0 = C1919j.this.scrollingLogic;
                        EnumC2657v0 enumC2657v0 = EnumC2657v0.Default;
                        a aVar = new a(this.f9351g, C1919j.this, this.f9352h, interfaceC84046b2M264476m, null);
                        this.f9348d = 1;
                        if (c1932p0.m7028v(enumC2657v0, aVar, this) == objM68194g) {
                            return objM68194g;
                        }
                    } else {
                        if (i14 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m122984b(obj);
                    }
                    C1919j.this.bringIntoViewRequests.m6873d();
                    C1919j.this.isAnimationRunning = false;
                    C1919j.this.bringIntoViewRequests.m6871b(null);
                    C1919j.this.trackingFocusedChild = false;
                    return Unit.f159932a;
                } catch (CancellationException e14) {
                    throw e14;
                }
            } catch (Throwable th4) {
                C1919j.this.isAnimationRunning = false;
                C1919j.this.bringIntoViewRequests.m6871b(null);
                C1919j.this.trackingFocusedChild = false;
                throw th4;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C1919j(@NotNull EnumC1906c0 enumC1906c0, @NotNull C1932p0 c1932p0, boolean z14, InterfaceC1915h interfaceC1915h) {
        this.orientation = enumC1906c0;
        this.scrollingLogic = c1932p0;
        this.reverseDirection = z14;
        this.bringIntoViewSpec = interfaceC1915h;
    }

    /* renamed from: Z1 */
    public static /* synthetic */ boolean m6903Z1(C1919j c1919j, C21063i c21063i, long j14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            j14 = c1919j.viewportSize;
        }
        return c1919j.m6911Y1(c21063i, j14);
    }

    /* renamed from: R1 */
    public final float m6904R1(InterfaceC1915h bringIntoViewSpec) {
        if (C42769r.m134844e(this.viewportSize, C42769r.INSTANCE.m134850a())) {
            return 0.0f;
        }
        C21063i c21063iM6908V1 = m6908V1();
        if (c21063iM6908V1 == null) {
            c21063iM6908V1 = this.trackingFocusedChild ? m6909W1() : null;
            if (c21063iM6908V1 == null) {
                return 0.0f;
            }
        }
        long jM134855e = C42770s.m134855e(this.viewportSize);
        int i14 = b.f9347a[this.orientation.ordinal()];
        if (i14 == 1) {
            return bringIntoViewSpec.mo6884b(c21063iM6908V1.m61933r(), c21063iM6908V1.m61924i() - c21063iM6908V1.m61933r(), C21067m.m61966g(jM134855e));
        }
        if (i14 == 2) {
            return bringIntoViewSpec.mo6884b(c21063iM6908V1.m61930o(), c21063iM6908V1.m61931p() - c21063iM6908V1.m61930o(), C21067m.m61968i(jM134855e));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: S1 */
    public final int m6905S1(long j14, long j15) {
        int i14 = b.f9347a[this.orientation.ordinal()];
        if (i14 == 1) {
            return Intrinsics.m123814i(C42769r.m134845f(j14), C42769r.m134845f(j15));
        }
        if (i14 == 2) {
            return Intrinsics.m123814i(C42769r.m134846g(j14), C42769r.m134846g(j15));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: T1 */
    public final int m6906T1(long j14, long j15) {
        int i14 = b.f9347a[this.orientation.ordinal()];
        if (i14 == 1) {
            return Float.compare(C21067m.m61966g(j14), C21067m.m61966g(j15));
        }
        if (i14 == 2) {
            return Float.compare(C21067m.m61968i(j14), C21067m.m61968i(j15));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: U1 */
    public final C21063i m6907U1(C21063i childBounds, long containerSize) {
        return childBounds.m61917B(C21061g.m61904u(m6914c2(childBounds, containerSize)));
    }

    /* renamed from: V1 */
    public final C21063i m6908V1() {
        C59138b c59138b = this.bringIntoViewRequests.requests;
        int size = c59138b.getSize();
        C21063i c21063i = null;
        if (size > 0) {
            int i14 = size - 1;
            Object[] objArrM185078p = c59138b.m185078p();
            do {
                C21063i c21063iInvoke = ((a) objArrM185078p[i14]).m6920b().invoke();
                if (c21063iInvoke != null) {
                    if (m6906T1(c21063iInvoke.m61932q(), C42770s.m134855e(this.viewportSize)) > 0) {
                        return c21063i == null ? c21063iInvoke : c21063i;
                    }
                    c21063i = c21063iInvoke;
                }
                i14--;
            } while (i14 >= 0);
        }
        return c21063i;
    }

    /* renamed from: W1 */
    public final C21063i m6909W1() {
        if (!getIsAttached()) {
            return null;
        }
        InterfaceC3348w interfaceC3348wM185269k = C59269h.m185269k(this);
        InterfaceC3348w interfaceC3348w = this.focusedChild;
        if (interfaceC3348w != null) {
            if (!interfaceC3348w.isAttached()) {
                interfaceC3348w = null;
            }
            if (interfaceC3348w != null) {
                return interfaceC3348wM185269k.mo14054i0(interfaceC3348w, false);
            }
        }
        return null;
    }

    /* renamed from: X1, reason: from getter */
    public final long getViewportSize() {
        return this.viewportSize;
    }

    /* renamed from: Y1 */
    public final boolean m6911Y1(C21063i c21063i, long j14) {
        long jM6914c2 = m6914c2(c21063i, j14);
        return Math.abs(C21061g.m61896m(jM6914c2)) <= 0.5f && Math.abs(C21061g.m61897n(jM6914c2)) <= 0.5f;
    }

    /* renamed from: a2 */
    public final void m6912a2() {
        InterfaceC1915h interfaceC1915hM6915d2 = m6915d2();
        if (this.isAnimationRunning) {
            throw new IllegalStateException("launchAnimation called when previous animation was running");
        }
        C84086k.m264625d(getCoroutineScope(), null, EnumC84111q0.f346806g, new c(new C1904b1(interfaceC1915hM6915d2.mo6883a()), interfaceC1915hM6915d2, null), 1, null);
    }

    /* renamed from: b2 */
    public final void m6913b2(InterfaceC3348w newBounds) {
        this.focusedChild = newBounds;
    }

    /* renamed from: c2 */
    public final long m6914c2(C21063i childBounds, long containerSize) {
        long jM134855e = C42770s.m134855e(containerSize);
        int i14 = b.f9347a[this.orientation.ordinal()];
        if (i14 == 1) {
            return C21062h.m61909a(0.0f, m6915d2().mo6884b(childBounds.m61933r(), childBounds.m61924i() - childBounds.m61933r(), C21067m.m61966g(jM134855e)));
        }
        if (i14 == 2) {
            return C21062h.m61909a(m6915d2().mo6884b(childBounds.m61930o(), childBounds.m61931p() - childBounds.m61930o(), C21067m.m61968i(jM134855e)), 0.0f);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: d2 */
    public final InterfaceC1915h m6915d2() {
        InterfaceC1915h interfaceC1915h = this.bringIntoViewSpec;
        return interfaceC1915h == null ? (InterfaceC1915h) C59263f.m185257a(this, C1917i.m6888a()) : interfaceC1915h;
    }

    /* renamed from: e2 */
    public final void m6916e2(@NotNull EnumC1906c0 orientation, boolean reverseDirection, InterfaceC1915h bringIntoViewSpec) {
        this.orientation = orientation;
        this.reverseDirection = reverseDirection;
        this.bringIntoViewSpec = bringIntoViewSpec;
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // androidx.compose.foundation.relocation.InterfaceC2312h
    @NotNull
    /* renamed from: o0 */
    public C21063i mo6917o0(@NotNull C21063i localRect) {
        if (C42769r.m134844e(this.viewportSize, C42769r.INSTANCE.m134850a())) {
            throw new IllegalStateException("Expected BringIntoViewRequester to not be used before parents are placed.");
        }
        return m6907U1(localRect, this.viewportSize);
    }

    @Override // p501p1.InterfaceC59306w
    /* renamed from: onRemeasured-ozmzZPI */
    public void mo279716onRemeasuredozmzZPI(long size) {
        C21063i c21063iM6909W1;
        long j14 = this.viewportSize;
        this.viewportSize = size;
        if (m6905S1(size, j14) < 0 && (c21063iM6909W1 = m6909W1()) != null) {
            C21063i c21063i = this.focusedChildBoundsFromPreviousRemeasure;
            if (c21063i == null) {
                c21063i = c21063iM6909W1;
            }
            if (!this.isAnimationRunning && !this.trackingFocusedChild && m6911Y1(c21063i, j14) && !m6911Y1(c21063iM6909W1, size)) {
                this.trackingFocusedChild = true;
                m6912a2();
            }
            this.focusedChildBoundsFromPreviousRemeasure = c21063iM6909W1;
        }
    }

    @Override // androidx.compose.foundation.relocation.InterfaceC2312h
    /* renamed from: x1 */
    public Object mo6918x1(@NotNull Function0<C21063i> function0, @NotNull Continuation<? super Unit> continuation) {
        C21063i c21063iInvoke = function0.invoke();
        if (c21063iInvoke == null || m6903Z1(this, c21063iInvoke, 0L, 1, null)) {
            return Unit.f159932a;
        }
        C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
        c84106p.m264689B();
        if (this.bringIntoViewRequests.m6872c(new a(function0, c84106p)) && !this.isAnimationRunning) {
            m6912a2();
        }
        Object objM264711u = c84106p.m264711u();
        if (objM264711u == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM264711u == C23268a.m68194g() ? objM264711u : Unit.f159932a;
    }
}
