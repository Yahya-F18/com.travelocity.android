package androidx.compose.material3.internal;

import androidx.compose.p019ui.platform.InterfaceC3450c3;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p421m1.C45861i0;
import p421m1.C45868m;
import p421m1.C45882w;
import p421m1.PointerInputChange;

/* compiled from: DragGestureDetectorCopy.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aa\u0010\u000e\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u000326\u0010\r\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0005H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001e\u0010\u0012\u001a\u00020\u0011*\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u0001H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001e\u0010\u0015\u001a\u00020\n*\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\"\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018\"\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0018\"\u0014\u0010\u001b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, m122960d2 = {"Lm1/c;", "Lm1/w;", "pointerId", "Lm1/i0;", "pointerType", "Lkotlin/Function2;", "Lm1/x;", "Lkotlin/ParameterName;", "name", "change", "", "overSlop", "", "onPointerSlopReached", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/c;JILkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lm1/m;", "", "b", "(Lm1/m;J)Z", "Landroidx/compose/ui/platform/c3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/platform/c3;I)F", "Ll2/h;", "F", "mouseSlop", "defaultTouchSlop", "mouseToTouchSlopRatio", "material3_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.internal.g */
/* loaded from: classes.dex */
public final class C2956g {

    /* renamed from: a */
    public static final float f17016a;

    /* renamed from: b */
    public static final float f17017b;

    /* renamed from: c */
    public static final float f17018c;

    /* compiled from: DragGestureDetectorCopy.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.material3.internal.DragGestureDetectorCopyKt", m123675f = "DragGestureDetectorCopy.kt", m123676l = {145, 183}, m123677m = "awaitHorizontalPointerSlopOrCancellation-gDDlDlE")
    /* renamed from: androidx.compose.material3.internal.g$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f17019d;

        /* renamed from: e */
        public Object f17020e;

        /* renamed from: f */
        public Object f17021f;

        /* renamed from: g */
        public Object f17022g;

        /* renamed from: h */
        public float f17023h;

        /* renamed from: i */
        public float f17024i;

        /* renamed from: j */
        public /* synthetic */ Object f17025j;

        /* renamed from: k */
        public int f17026k;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f17025j = obj;
            this.f17026k |= Integer.MIN_VALUE;
            return C2956g.m11848a(null, 0L, 0, null, this);
        }
    }

    static {
        float fM134762p = C42759h.m134762p((float) 0.125d);
        f17016a = fM134762p;
        float fM134762p2 = C42759h.m134762p(18);
        f17017b = fM134762p2;
        f17018c = fM134762p / fM134762p2;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x016b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0123 -> B:47:0x012b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0163 -> B:54:0x0165). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0180 -> B:47:0x012b). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m11848a(@org.jetbrains.annotations.NotNull p421m1.InterfaceC45848c r20, long r21, int r23, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super p421m1.PointerInputChange, ? super java.lang.Float, kotlin.Unit> r24, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super p421m1.PointerInputChange> r25) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.internal.C2956g.m11848a(m1.c, long, int, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: b */
    public static final boolean m11849b(C45868m c45868m, long j14) {
        PointerInputChange pointerInputChange;
        List<PointerInputChange> listM144477c = c45868m.m144477c();
        int size = listM144477c.size();
        boolean z14 = false;
        int i14 = 0;
        while (true) {
            if (i14 >= size) {
                pointerInputChange = null;
                break;
            }
            pointerInputChange = listM144477c.get(i14);
            if (C45882w.m144565d(pointerInputChange.getId(), j14)) {
                break;
            }
            i14++;
        }
        PointerInputChange pointerInputChange2 = pointerInputChange;
        if (pointerInputChange2 != null && pointerInputChange2.getPressed()) {
            z14 = true;
        }
        return true ^ z14;
    }

    /* renamed from: c */
    public static final float m11850c(@NotNull InterfaceC3450c3 interfaceC3450c3, int i14) {
        return C45861i0.m144447g(i14, C45861i0.INSTANCE.m144451b()) ? interfaceC3450c3.mo14331c() * f17018c : interfaceC3450c3.mo14331c();
    }
}
