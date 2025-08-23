package p331j0;

import android.content.Context;
import android.graphics.Rect;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.List;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p374k8.C38857b;
import p396l2.C42762k;
import p396l2.C42770s;
import p396l2.InterfaceC42755d;
import p402l8.InterfaceC43229c;
import p402l8.InterfaceC43232f;
import p402l8.InterfaceC43239m;

/* compiled from: AndroidWindowAdaptiveInfo.android.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lj0/e;", "b", "(Landroidx/compose/runtime/a;I)Lj0/e;", "Ll2/r;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)J", "Ln0/d3;", "", "Ll8/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)Ln0/d3;", "adaptive_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: j0.b */
/* loaded from: classes.dex */
public final class C35855b {

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: j0.b$a */
    public static final class a implements InterfaceC5604i<List<? extends InterfaceC43229c>> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f137271d;

        /* compiled from: Emitters.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: j0.b$a$a, reason: collision with other inner class name */
        public static final class C89822a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f137272d;

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "androidx.compose.material3.adaptive.AndroidWindowAdaptiveInfo_androidKt$collectFoldingFeaturesAsState$lambda$2$$inlined$map$1$2", m123675f = "AndroidWindowAdaptiveInfo.android.kt", m123676l = {223}, m123677m = "emit")
            @SourceDebugExtension
            /* renamed from: j0.b$a$a$a, reason: collision with other inner class name */
            public static final class C89823a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f137273d;

                /* renamed from: e */
                public int f137274e;

                public C89823a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f137273d = obj;
                    this.f137274e |= Integer.MIN_VALUE;
                    return C89822a.this.emit(null, this);
                }
            }

            public C89822a(InterfaceC5606j interfaceC5606j) {
                this.f137272d = interfaceC5606j;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof p331j0.C35855b.a.C89822a.C89823a
                    if (r0 == 0) goto L13
                    r0 = r7
                    j0.b$a$a$a r0 = (p331j0.C35855b.a.C89822a.C89823a) r0
                    int r1 = r0.f137274e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f137274e = r1
                    goto L18
                L13:
                    j0.b$a$a$a r0 = new j0.b$a$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.f137273d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f137274e
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.m122984b(r7)
                    goto L62
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    kotlin.ResultKt.m122984b(r7)
                    aw3.j r5 = r5.f137272d
                    l8.k r6 = (p402l8.C43237k) r6
                    java.util.List r6 = r6.m136450a()
                    java.lang.Iterable r6 = (java.lang.Iterable) r6
                    java.util.ArrayList r7 = new java.util.ArrayList
                    r7.<init>()
                    java.util.Iterator r6 = r6.iterator()
                L47:
                    boolean r2 = r6.hasNext()
                    if (r2 == 0) goto L59
                    java.lang.Object r2 = r6.next()
                    boolean r4 = r2 instanceof p402l8.InterfaceC43229c
                    if (r4 == 0) goto L47
                    r7.add(r2)
                    goto L47
                L59:
                    r0.f137274e = r3
                    java.lang.Object r5 = r5.emit(r7, r0)
                    if (r5 != r1) goto L62
                    return r1
                L62:
                    kotlin.Unit r5 = kotlin.Unit.f159932a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: p331j0.C35855b.a.C89822a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public a(InterfaceC5604i interfaceC5604i) {
            this.f137271d = interfaceC5604i;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(@NotNull InterfaceC5606j<? super List<? extends InterfaceC43229c>> interfaceC5606j, @NotNull Continuation continuation) {
            Object objCollect = this.f137271d.collect(new C89822a(interfaceC5606j), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC53426d3<List<InterfaceC43229c>> m107214a(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-883534959);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-883534959, i14, -1, "androidx.compose.material3.adaptive.collectFoldingFeaturesAsState (AndroidWindowAdaptiveInfo.android.kt:68)");
        }
        Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        interfaceC3048a.mo12197N(793549594);
        boolean zMo12268t = interfaceC3048a.mo12268t(context);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new a(InterfaceC43232f.INSTANCE.m136443d(context).mo136439b(context));
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12221Z();
        InterfaceC53426d3<List<InterfaceC43229c>> interfaceC53426d3M167614a = C53493s2.m167614a((InterfaceC5604i) objMo12199O, C41063f.m123527n(), null, interfaceC3048a, 48, 2);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return interfaceC53426d3M167614a;
    }

    @NotNull
    /* renamed from: b */
    public static final WindowAdaptiveInfo m107215b(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-2003129230);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2003129230, i14, -1, "androidx.compose.material3.adaptive.currentWindowAdaptiveInfo (AndroidWindowAdaptiveInfo.android.kt:35)");
        }
        interfaceC3048a.mo12197N(-1765630114);
        long jMo6760n = ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6760n(C42770s.m134855e(m107216c(interfaceC3048a, 0)));
        interfaceC3048a.mo12221Z();
        WindowAdaptiveInfo windowAdaptiveInfo = new WindowAdaptiveInfo(C38857b.INSTANCE.m116118a(C42762k.m134793j(jMo6760n), C42762k.m134792i(jMo6760n)), C35854a.m107213a(m107214a(interfaceC3048a, 0).getValue()));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return windowAdaptiveInfo;
    }

    /* renamed from: c */
    public static final long m107216c(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1153163183);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1153163183, i14, -1, "androidx.compose.material3.adaptive.currentWindowSize (AndroidWindowAdaptiveInfo.android.kt:49)");
        }
        interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f());
        Rect rectM136451a = InterfaceC43239m.INSTANCE.m136454a().mo136452a((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).m136451a();
        long jM134851a = C42770s.m134851a(rectM136451a.width(), rectM136451a.height());
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return jM134851a;
    }
}
