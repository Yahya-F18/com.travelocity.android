package androidx.compose.foundation.gestures;

import androidx.compose.p019ui.Modifier;
import com.appsflyer.AppsFlyerProperties;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;

/* compiled from: Transformable.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a-\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001aC\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\b2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a>\u0010\u0013\u001a\u00020\u0012*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\bH\u0082@¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/gestures/z0;", "state", "", "lockRotationOnZoomPan", "enabled", "d", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/gestures/z0;ZZ)Landroidx/compose/ui/Modifier;", "Lkotlin/Function1;", "Ld1/g;", "canPan", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/gestures/z0;Lkotlin/jvm/functions/Function1;ZZ)Landroidx/compose/ui/Modifier;", "Lm1/c;", "panZoomLock", "Lzv3/g;", "Landroidx/compose/foundation/gestures/u0;", AppsFlyerProperties.CHANNEL, "", "b", "(Lm1/c;ZLzv3/g;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.gestures.x0 */
/* loaded from: classes.dex */
public final class C1948x0 {

    /* compiled from: Transformable.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.TransformableKt", m123675f = "Transformable.kt", m123676l = {216, 218, 262}, m123677m = "detectZoom")
    /* renamed from: androidx.compose.foundation.gestures.x0$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f9815d;

        /* renamed from: e */
        public Object f9816e;

        /* renamed from: f */
        public Object f9817f;

        /* renamed from: g */
        public Object f9818g;

        /* renamed from: h */
        public boolean f9819h;

        /* renamed from: i */
        public float f9820i;

        /* renamed from: j */
        public float f9821j;

        /* renamed from: k */
        public float f9822k;

        /* renamed from: l */
        public long f9823l;

        /* renamed from: m */
        public int f9824m;

        /* renamed from: n */
        public int f9825n;

        /* renamed from: o */
        public int f9826o;

        /* renamed from: p */
        public /* synthetic */ Object f9827p;

        /* renamed from: q */
        public int f9828q;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9827p = obj;
            this.f9828q |= Integer.MIN_VALUE;
            return C1948x0.m7135b(null, false, null, null, this);
        }
    }

    /* compiled from: Transformable.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.gestures.x0$b */
    public static final class b extends Lambda implements Function1<C21061g, Boolean> {

        /* renamed from: d */
        public static final b f9829d = new b();

        public b() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean m7139a(long j14) {
            return Boolean.TRUE;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(C21061g c21061g) {
            return m7139a(c21061g.getPackedValue());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x02b2, code lost:
    
        if (r6 != 0) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x02b4, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02b9 A[EDGE_INSN: B:103:0x02b9->B:92:0x02b9 BREAK  A[LOOP:0: B:86:0x02a4->B:91:0x02b6], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x014d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02c9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x0288 -> B:85:0x0297). Please report as a decompilation issue!!! */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m7135b(p421m1.InterfaceC45848c r30, boolean r31, zv3.InterfaceC88748g<androidx.compose.foundation.gestures.AbstractC1942u0> r32, kotlin.jvm.functions.Function1<? super p165d1.C21061g, java.lang.Boolean> r33, kotlin.coroutines.Continuation<? super kotlin.Unit> r34) {
        /*
            Method dump skipped, instructions count: 742
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1948x0.m7135b(m1.c, boolean, zv3.g, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m7136c(@NotNull Modifier modifier, @NotNull InterfaceC1952z0 interfaceC1952z0, @NotNull Function1<? super C21061g, Boolean> function1, boolean z14, boolean z15) {
        return modifier.then(new TransformableElement(interfaceC1952z0, function1, z14, z15));
    }

    @NotNull
    /* renamed from: d */
    public static final Modifier m7137d(@NotNull Modifier modifier, @NotNull InterfaceC1952z0 interfaceC1952z0, boolean z14, boolean z15) {
        return m7136c(modifier, interfaceC1952z0, b.f9829d, z14, z15);
    }

    /* renamed from: e */
    public static /* synthetic */ Modifier m7138e(Modifier modifier, InterfaceC1952z0 interfaceC1952z0, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        if ((i14 & 4) != 0) {
            z15 = true;
        }
        return m7137d(modifier, interfaceC1952z0, z14, z15);
    }
}
