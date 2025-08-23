package androidx.compose.foundation;

import android.view.View;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p226f1.InterfaceC26241c;
import p396l2.C42759h;
import p396l2.C42762k;
import p396l2.C42769r;
import p396l2.C42770s;
import p396l2.InterfaceC42755d;
import p501p1.C59269h;
import p501p1.C59272i;
import p501p1.C59301t0;
import p501p1.InterfaceC59268g1;
import p501p1.InterfaceC59290o;
import p501p1.InterfaceC59294q;
import p501p1.InterfaceC59299s0;
import p659v1.InterfaceC77038w;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zv3.C88751j;
import zv3.C88752k;
import zv3.InterfaceC88748g;

/* compiled from: Magnifier.android.kt */
@Metadata(m122959d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u009b\u0001\u0012\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t\u0012\u001b\b\u0002\u0010\u000b\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0002\b\t\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\f\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ\u0092\u0001\u0010 \u001a\u00020\r2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t2\u0019\u0010\u000b\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0002\b\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00112\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u00062\u0006\u0010\u0019\u001a\u00020\u0018ø\u0001\u0000¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\rH\u0016¢\u0006\u0004\b\"\u0010\u001dJ\u000f\u0010#\u001a\u00020\rH\u0016¢\u0006\u0004\b#\u0010\u001dJ\u000f\u0010$\u001a\u00020\rH\u0016¢\u0006\u0004\b$\u0010\u001dJ\u0013\u0010&\u001a\u00020\r*\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\r2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u0013\u0010-\u001a\u00020\r*\u00020,H\u0016¢\u0006\u0004\b-\u0010.R3\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R5\u0010\u000b\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0002\b\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00100\u001a\u0004\b6\u00102\"\u0004\b7\u00104R0\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00100\u001a\u0004\b9\u00102\"\u0004\b:\u00104R\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR(\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR(\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bM\u0010<\u001a\u0004\bN\u0010>\"\u0004\bO\u0010@R(\u0010\u0016\u001a\u00020\u00148\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bP\u0010<\u001a\u0004\bQ\u0010>\"\u0004\bR\u0010@R\"\u0010\u0017\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010B\u001a\u0004\bT\u0010D\"\u0004\bU\u0010FR\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u0018\u0010_\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010f\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR/\u0010m\u001a\u0004\u0018\u00010(2\b\u0010g\u001a\u0004\u0018\u00010(8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010+R\u001e\u0010p\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010oR\u001c\u0010r\u001a\u00020\b8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bq\u0010HR\u001e\u0010v\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bt\u0010uR\u001e\u0010z\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u001a\u0010|\u001a\u00020\b8BX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b{\u0010J\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006}"}, m122960d2 = {"Landroidx/compose/foundation/q0;", "Landroidx/compose/ui/Modifier$a;", "Lp1/q;", "Lp1/o;", "Lp1/g1;", "Lp1/s0;", "Lkotlin/Function1;", "Ll2/d;", "Ld1/g;", "Lkotlin/ExtensionFunctionType;", "sourceCenter", "magnifierCenter", "Ll2/k;", "", "onSizeChanged", "", "zoom", "", "useTextDefault", "size", "Ll2/h;", "cornerRadius", "elevation", "clippingEnabled", "Landroidx/compose/foundation/e1;", "platformMagnifierFactory", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLandroidx/compose/foundation/e1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "N1", "()V", "Q1", "R1", "P1", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLkotlin/jvm/functions/Function1;Landroidx/compose/foundation/e1;)V", "onAttach", "onDetach", "P0", "Lf1/c;", "draw", "(Lf1/c;)V", "Landroidx/compose/ui/layout/w;", "coordinates", "onGloballyPositioned", "(Landroidx/compose/ui/layout/w;)V", "Lv1/w;", "applySemantics", "(Lv1/w;)V", "d", "Lkotlin/jvm/functions/Function1;", "getSourceCenter", "()Lkotlin/jvm/functions/Function1;", "setSourceCenter", "(Lkotlin/jvm/functions/Function1;)V", "e", "getMagnifierCenter", "setMagnifierCenter", PhoneLaunchActivity.TAG, "getOnSizeChanged", "setOnSizeChanged", "g", "F", "getZoom", "()F", "setZoom", "(F)V", "h", "Z", "getUseTextDefault", "()Z", "setUseTextDefault", "(Z)V", "i", "J", "getSize-MYxV2XQ", "()J", "setSize-EaSLcWc", "(J)V", "j", "getCornerRadius-D9Ej5fM", "setCornerRadius-0680j_4", "k", "getElevation-D9Ej5fM", "setElevation-0680j_4", "l", "getClippingEnabled", "setClippingEnabled", "m", "Landroidx/compose/foundation/e1;", "getPlatformMagnifierFactory", "()Landroidx/compose/foundation/e1;", "setPlatformMagnifierFactory", "(Landroidx/compose/foundation/e1;)V", "Landroid/view/View;", "n", "Landroid/view/View;", "view", "o", "Ll2/d;", "density", "Landroidx/compose/foundation/d1;", "p", "Landroidx/compose/foundation/d1;", "magnifier", "<set-?>", "q", "Ln0/i1;", "r", "()Landroidx/compose/ui/layout/w;", "O1", "layoutCoordinates", "Ln0/d3;", "Ln0/d3;", "anchorPositionInRootState", "s", "sourceCenterInRoot", "Ll2/r;", "t", "Ll2/r;", "previousSize", "Lzv3/g;", "u", "Lzv3/g;", "drawSignalChannel", "M1", "anchorPositionInRoot", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.q0 */
/* loaded from: classes.dex */
public final class C2303q0 extends Modifier.AbstractC3066a implements InterfaceC59294q, InterfaceC59290o, InterfaceC59268g1, InterfaceC59299s0 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Function1<? super InterfaceC42755d, C21061g> sourceCenter;

    /* renamed from: e, reason: from kotlin metadata */
    public Function1<? super InterfaceC42755d, C21061g> magnifierCenter;

    /* renamed from: f, reason: from kotlin metadata */
    public Function1<? super C42762k, Unit> onSizeChanged;

    /* renamed from: g, reason: from kotlin metadata */
    public float zoom;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean useTextDefault;

    /* renamed from: i, reason: from kotlin metadata */
    public long size;

    /* renamed from: j, reason: from kotlin metadata */
    public float cornerRadius;

    /* renamed from: k, reason: from kotlin metadata */
    public float elevation;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean clippingEnabled;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public InterfaceC1884e1 platformMagnifierFactory;

    /* renamed from: n, reason: from kotlin metadata */
    public View view;

    /* renamed from: o, reason: from kotlin metadata */
    public InterfaceC42755d density;

    /* renamed from: p, reason: from kotlin metadata */
    public InterfaceC1876d1 magnifier;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 layoutCoordinates;

    /* renamed from: r, reason: from kotlin metadata */
    public InterfaceC53426d3<C21061g> anchorPositionInRootState;

    /* renamed from: s, reason: from kotlin metadata */
    public long sourceCenterInRoot;

    /* renamed from: t, reason: from kotlin metadata */
    public C42769r previousSize;

    /* renamed from: u, reason: from kotlin metadata */
    public InterfaceC88748g<Unit> drawSignalChannel;

    /* compiled from: Magnifier.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ld1/g;", "g", "()J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.q0$a */
    public static final class a extends Lambda implements Function0<C21061g> {
        public a() {
            super(0);
        }

        /* renamed from: g */
        public final long m8636g() {
            InterfaceC3348w interfaceC3348wM8629r = C2303q0.this.m8629r();
            return interfaceC3348wM8629r != null ? C3350x.m14161f(interfaceC3348wM8629r) : C21061g.INSTANCE.m61907b();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C21061g invoke() {
            return C21061g.m61887d(m8636g());
        }
    }

    /* compiled from: Magnifier.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ld1/g;", "g", "()J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.q0$b */
    public static final class b extends Lambda implements Function0<C21061g> {
        public b() {
            super(0);
        }

        /* renamed from: g */
        public final long m8637g() {
            return C2303q0.this.sourceCenterInRoot;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C21061g invoke() {
            return C21061g.m61887d(m8637g());
        }
    }

    /* compiled from: Magnifier.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.MagnifierNode$onAttach$1", m123675f = "Magnifier.android.kt", m123676l = {380, 384}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.q0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f11644d;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C2303q0.this.new c(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
        
            if (kotlin.C53515y0.m167690b(r5, r4) == r0) goto L20;
         */
        /* JADX WARN: Path cross not found for [B:13:0x0029, B:16:0x0032], limit reached: 23 */
        /* JADX WARN: Path cross not found for [B:16:0x0032, B:13:0x0029], limit reached: 23 */
        /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0038 -> B:11:0x0021). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0042 -> B:21:0x0045). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r4.f11644d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r5)
                goto L45
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.m122984b(r5)
                goto L32
            L1e:
                kotlin.ResultKt.m122984b(r5)
            L21:
                androidx.compose.foundation.q0 r5 = androidx.compose.foundation.C2303q0.this
                zv3.g r5 = androidx.compose.foundation.C2303q0.m8624H1(r5)
                if (r5 == 0) goto L32
                r4.f11644d = r3
                java.lang.Object r5 = r5.mo278843e(r4)
                if (r5 != r0) goto L32
                goto L44
            L32:
                androidx.compose.foundation.q0 r5 = androidx.compose.foundation.C2303q0.this
                androidx.compose.foundation.d1 r5 = androidx.compose.foundation.C2303q0.m8626J1(r5)
                if (r5 == 0) goto L21
                androidx.compose.foundation.q0$c$a r5 = androidx.compose.foundation.C2303q0.c.a.f11646d
                r4.f11644d = r2
                java.lang.Object r5 = kotlin.C53515y0.m167690b(r5, r4)
                if (r5 != r0) goto L45
            L44:
                return r0
            L45:
                androidx.compose.foundation.q0 r5 = androidx.compose.foundation.C2303q0.this
                androidx.compose.foundation.d1 r5 = androidx.compose.foundation.C2303q0.m8626J1(r5)
                if (r5 == 0) goto L21
                r5.mo6746d()
                goto L21
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.C2303q0.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* compiled from: Magnifier.android.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.q0$c$a */
        public static final class a extends Lambda implements Function1<Long, Unit> {

            /* renamed from: d */
            public static final a f11646d = new a();

            public a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Long l14) {
                m8638a(l14.longValue());
                return Unit.f159932a;
            }

            /* renamed from: a */
            public final void m8638a(long j14) {
            }
        }
    }

    /* compiled from: Magnifier.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.q0$d */
    public static final class d extends Lambda implements Function0<Unit> {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C2303q0.this.m8634Q1();
        }
    }

    public /* synthetic */ C2303q0(Function1 function1, Function1 function12, Function1 function13, float f14, boolean z14, long j14, float f15, float f16, boolean z15, InterfaceC1884e1 interfaceC1884e1, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, function12, function13, f14, z14, j14, f15, f16, z15, interfaceC1884e1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public final InterfaceC3348w m8629r() {
        return (InterfaceC3348w) this.layoutCoordinates.getValue();
    }

    /* renamed from: M1 */
    public final long m8630M1() {
        if (this.anchorPositionInRootState == null) {
            this.anchorPositionInRootState = C53493s2.m167617d(new a());
        }
        InterfaceC53426d3<C21061g> interfaceC53426d3 = this.anchorPositionInRootState;
        return interfaceC53426d3 != null ? interfaceC53426d3.getValue().getPackedValue() : C21061g.INSTANCE.m61907b();
    }

    /* renamed from: N1 */
    public final void m8631N1() {
        InterfaceC1876d1 interfaceC1876d1 = this.magnifier;
        if (interfaceC1876d1 != null) {
            interfaceC1876d1.dismiss();
        }
        View viewM185276a = this.view;
        if (viewM185276a == null) {
            viewM185276a = C59272i.m185276a(this);
        }
        View view = viewM185276a;
        this.view = view;
        InterfaceC42755d interfaceC42755dM185267i = this.density;
        if (interfaceC42755dM185267i == null) {
            interfaceC42755dM185267i = C59269h.m185267i(this);
        }
        InterfaceC42755d interfaceC42755d = interfaceC42755dM185267i;
        this.density = interfaceC42755d;
        this.magnifier = this.platformMagnifierFactory.mo6783b(view, this.useTextDefault, this.size, this.cornerRadius, this.elevation, this.clippingEnabled, interfaceC42755d, this.zoom);
        m8635R1();
    }

    /* renamed from: O1 */
    public final void m8632O1(InterfaceC3348w interfaceC3348w) {
        this.layoutCoordinates.setValue(interfaceC3348w);
    }

    @Override // p501p1.InterfaceC59299s0
    /* renamed from: P0 */
    public void mo6781P0() {
        C59301t0.m185447a(this, new d());
    }

    /* renamed from: P1 */
    public final void m8633P1(@NotNull Function1<? super InterfaceC42755d, C21061g> sourceCenter, Function1<? super InterfaceC42755d, C21061g> magnifierCenter, float zoom, boolean useTextDefault, long size, float cornerRadius, float elevation, boolean clippingEnabled, Function1<? super C42762k, Unit> onSizeChanged, @NotNull InterfaceC1884e1 platformMagnifierFactory) {
        float f14 = this.zoom;
        long j14 = this.size;
        float f15 = this.cornerRadius;
        boolean z14 = this.useTextDefault;
        float f16 = this.elevation;
        boolean z15 = this.clippingEnabled;
        InterfaceC1884e1 interfaceC1884e1 = this.platformMagnifierFactory;
        View view = this.view;
        InterfaceC42755d interfaceC42755d = this.density;
        this.sourceCenter = sourceCenter;
        this.magnifierCenter = magnifierCenter;
        this.zoom = zoom;
        this.useTextDefault = useTextDefault;
        this.size = size;
        this.cornerRadius = cornerRadius;
        this.elevation = elevation;
        this.clippingEnabled = clippingEnabled;
        this.onSizeChanged = onSizeChanged;
        this.platformMagnifierFactory = platformMagnifierFactory;
        View viewM185276a = C59272i.m185276a(this);
        InterfaceC42755d interfaceC42755dM185267i = C59269h.m185267i(this);
        if (this.magnifier != null && ((!C2304r0.m8639a(zoom, f14) && !platformMagnifierFactory.mo6782a()) || !C42762k.m134791h(size, j14) || !C42759h.m134764r(cornerRadius, f15) || !C42759h.m134764r(elevation, f16) || useTextDefault != z14 || clippingEnabled != z15 || !Intrinsics.m123810e(platformMagnifierFactory, interfaceC1884e1) || !Intrinsics.m123810e(viewM185276a, view) || !Intrinsics.m123810e(interfaceC42755dM185267i, interfaceC42755d))) {
            m8631N1();
        }
        m8634Q1();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005e  */
    /* renamed from: Q1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m8634Q1() {
        /*
            r8 = this;
            l2.d r0 = r8.density
            if (r0 != 0) goto La
            l2.d r0 = p501p1.C59269h.m185267i(r8)
            r8.density = r0
        La:
            kotlin.jvm.functions.Function1<? super l2.d, d1.g> r1 = r8.sourceCenter
            java.lang.Object r1 = r1.invoke(r0)
            d1.g r1 = (p165d1.C21061g) r1
            long r1 = r1.getPackedValue()
            boolean r3 = p165d1.C21062h.m61911c(r1)
            if (r3 == 0) goto L7b
            long r3 = r8.m8630M1()
            boolean r3 = p165d1.C21062h.m61911c(r3)
            if (r3 == 0) goto L7b
            long r3 = r8.m8630M1()
            long r1 = p165d1.C21061g.m61901r(r3, r1)
            r8.sourceCenterInRoot = r1
            kotlin.jvm.functions.Function1<? super l2.d, d1.g> r1 = r8.magnifierCenter
            if (r1 == 0) goto L5e
            java.lang.Object r0 = r1.invoke(r0)
            d1.g r0 = (p165d1.C21061g) r0
            long r0 = r0.getPackedValue()
            d1.g r0 = p165d1.C21061g.m61887d(r0)
            long r1 = r0.getPackedValue()
            boolean r1 = p165d1.C21062h.m61911c(r1)
            if (r1 == 0) goto L4d
            goto L4e
        L4d:
            r0 = 0
        L4e:
            if (r0 == 0) goto L5e
            long r0 = r0.getPackedValue()
            long r2 = r8.m8630M1()
            long r0 = p165d1.C21061g.m61901r(r2, r0)
        L5c:
            r5 = r0
            goto L65
        L5e:
            d1.g$a r0 = p165d1.C21061g.INSTANCE
            long r0 = r0.m61907b()
            goto L5c
        L65:
            androidx.compose.foundation.d1 r0 = r8.magnifier
            if (r0 != 0) goto L6c
            r8.m8631N1()
        L6c:
            androidx.compose.foundation.d1 r2 = r8.magnifier
            if (r2 == 0) goto L77
            long r3 = r8.sourceCenterInRoot
            float r7 = r8.zoom
            r2.mo6745c(r3, r5, r7)
        L77:
            r8.m8635R1()
            return
        L7b:
            d1.g$a r0 = p165d1.C21061g.INSTANCE
            long r0 = r0.m61907b()
            r8.sourceCenterInRoot = r0
            androidx.compose.foundation.d1 r8 = r8.magnifier
            if (r8 == 0) goto L8a
            r8.dismiss()
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.C2303q0.m8634Q1():void");
    }

    /* renamed from: R1 */
    public final void m8635R1() {
        InterfaceC42755d interfaceC42755d;
        InterfaceC1876d1 interfaceC1876d1 = this.magnifier;
        if (interfaceC1876d1 == null || (interfaceC42755d = this.density) == null || C42769r.m134843d(interfaceC1876d1.mo6744b(), this.previousSize)) {
            return;
        }
        Function1<? super C42762k, Unit> function1 = this.onSizeChanged;
        if (function1 != null) {
            function1.invoke(C42762k.m134786c(interfaceC42755d.mo6760n(C42770s.m134855e(interfaceC1876d1.mo6744b()))));
        }
        this.previousSize = C42769r.m134841b(interfaceC1876d1.mo6744b());
    }

    @Override // p501p1.InterfaceC59268g1
    public void applySemantics(@NotNull InterfaceC77038w interfaceC77038w) {
        interfaceC77038w.mo241479b(C2304r0.m8640b(), new b());
    }

    @Override // p501p1.InterfaceC59290o
    public void draw(@NotNull InterfaceC26241c interfaceC26241c) {
        interfaceC26241c.mo77875z0();
        InterfaceC88748g<Unit> interfaceC88748g = this.drawSignalChannel;
        if (interfaceC88748g != null) {
            C88752k.m278928b(interfaceC88748g.mo136338j(Unit.f159932a));
        }
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onAttach() {
        mo6781P0();
        this.drawSignalChannel = C88751j.m278926b(0, null, null, 7, null);
        C84086k.m264625d(getCoroutineScope(), null, null, new c(null), 3, null);
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onDetach() {
        InterfaceC1876d1 interfaceC1876d1 = this.magnifier;
        if (interfaceC1876d1 != null) {
            interfaceC1876d1.dismiss();
        }
        this.magnifier = null;
    }

    @Override // p501p1.InterfaceC59294q
    public void onGloballyPositioned(@NotNull InterfaceC3348w coordinates) {
        m8632O1(coordinates);
    }

    public /* synthetic */ C2303q0(Function1 function1, Function1 function12, Function1 function13, float f14, boolean z14, long j14, float f15, float f16, boolean z15, InterfaceC1884e1 interfaceC1884e1, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, (i14 & 2) != 0 ? null : function12, (i14 & 4) != 0 ? null : function13, (i14 & 8) != 0 ? Float.NaN : f14, (i14 & 16) != 0 ? false : z14, (i14 & 32) != 0 ? C42762k.INSTANCE.m134797a() : j14, (i14 & 64) != 0 ? C42759h.INSTANCE.m134772c() : f15, (i14 & 128) != 0 ? C42759h.INSTANCE.m134772c() : f16, (i14 & 256) != 0 ? true : z15, (i14 & 512) != 0 ? InterfaceC1884e1.INSTANCE.m6784a() : interfaceC1884e1, null);
    }

    public C2303q0(Function1<? super InterfaceC42755d, C21061g> function1, Function1<? super InterfaceC42755d, C21061g> function12, Function1<? super C42762k, Unit> function13, float f14, boolean z14, long j14, float f15, float f16, boolean z15, InterfaceC1884e1 interfaceC1884e1) {
        this.sourceCenter = function1;
        this.magnifierCenter = function12;
        this.onSizeChanged = function13;
        this.zoom = f14;
        this.useTextDefault = z14;
        this.size = j14;
        this.cornerRadius = f15;
        this.elevation = f16;
        this.clippingEnabled = z15;
        this.platformMagnifierFactory = interfaceC1884e1;
        this.layoutCoordinates = C53493s2.m167623j(null, C53493s2.m167625l());
        this.sourceCenterInRoot = C21061g.INSTANCE.m61907b();
    }
}
