package p760y0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;
import okhttp3.internal.http.StatusLine;
import org.jetbrains.annotations.NotNull;

/* compiled from: SnapshotIdSet.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010(\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\b\u0001\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001'B+\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0000¢\u0006\u0004\b\u0015\u0010\u0014J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006("}, m122960d2 = {"Ly0/n;", "", "", "", "upperSet", "lowerSet", "lowerBound", "", "belowBound", "<init>", "(JJI[I)V", "bit", "", "s", "(I)Z", Defaults.ABLY_VERSION_PARAM, "(I)Ly0/n;", "q", "bits", "p", "(Ly0/n;)Ly0/n;", "u", "", "iterator", "()Ljava/util/Iterator;", "default", "t", "(I)I", "", "toString", "()Ljava/lang/String;", "d", "J", "e", PhoneLaunchActivity.TAG, "I", "g", "[I", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y0.n */
/* loaded from: classes.dex */
public final class C84459n implements Iterable<Integer>, KMappedMarker {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i */
    @NotNull
    public static final C84459n f348048i = new C84459n(0, 0, 0, null);

    /* renamed from: d, reason: from kotlin metadata */
    public final long upperSet;

    /* renamed from: e, reason: from kotlin metadata */
    public final long lowerSet;

    /* renamed from: f, reason: from kotlin metadata */
    public final int lowerBound;

    /* renamed from: g, reason: from kotlin metadata */
    public final int[] belowBound;

    /* compiled from: SnapshotIdSet.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ly0/n$a;", "", "<init>", "()V", "Ly0/n;", "EMPTY", "Ly0/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ly0/n;", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: y0.n$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C84459n m265811a() {
            return C84459n.f348048i;
        }

        public Companion() {
        }
    }

    /* compiled from: SnapshotIdSet.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, m122960d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", ""}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1", m123675f = "SnapshotIdSet.kt", m123676l = {295, 300, StatusLine.HTTP_TEMP_REDIRECT}, m123677m = "invokeSuspend")
    /* renamed from: y0.n$b */
    public static final class b extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Integer>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f348053d;

        /* renamed from: e */
        public int f348054e;

        /* renamed from: f */
        public int f348055f;

        /* renamed from: g */
        public int f348056g;

        /* renamed from: h */
        public /* synthetic */ Object f348057h;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            b bVar = C84459n.this.new b(continuation);
            bVar.f348057h = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0079, code lost:
        
            if (r15.mo130104d(r4, r19) == r1) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x00b4, code lost:
        
            if (r13.mo130104d(r4, r19) == r1) goto L40;
         */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0063  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x007f  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x008c  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0090  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00b9  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00c4  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00c7  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0079 -> B:19:0x007d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x009b -> B:30:0x00b7). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00b4 -> B:30:0x00b7). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00d2 -> B:43:0x00f2). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00f0 -> B:42:0x00f1). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r20) {
            /*
                Method dump skipped, instructions count: 247
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p760y0.C84459n.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull SequenceScope<? super Integer> sequenceScope, Continuation<? super Unit> continuation) {
            return ((b) create(sequenceScope, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C84459n(long j14, long j15, int i14, int[] iArr) {
        this.upperSet = j14;
        this.lowerSet = j15;
        this.lowerBound = i14;
        this.belowBound = iArr;
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<Integer> iterator() {
        return SequencesKt__SequenceBuilderKt.m130108b(new b(null)).iterator();
    }

    @NotNull
    /* renamed from: p */
    public final C84459n m265805p(@NotNull C84459n bits) {
        C84459n c84459n = f348048i;
        if (bits == c84459n) {
            return this;
        }
        if (this == c84459n) {
            return c84459n;
        }
        int i14 = bits.lowerBound;
        int i15 = this.lowerBound;
        if (i14 == i15) {
            int[] iArr = bits.belowBound;
            int[] iArr2 = this.belowBound;
            if (iArr == iArr2) {
                return new C84459n(this.upperSet & (~bits.upperSet), this.lowerSet & (~bits.lowerSet), i15, iArr2);
            }
        }
        int[] iArr3 = bits.belowBound;
        if (iArr3 != null) {
            for (int i16 : iArr3) {
                this = this.m265806q(i16);
            }
        }
        if (bits.lowerSet != 0) {
            for (int i17 = 0; i17 < 64; i17++) {
                if ((bits.lowerSet & (1 << i17)) != 0) {
                    this = this.m265806q(bits.lowerBound + i17);
                }
            }
        }
        if (bits.upperSet != 0) {
            for (int i18 = 0; i18 < 64; i18++) {
                if ((bits.upperSet & (1 << i18)) != 0) {
                    this = this.m265806q(i18 + 64 + bits.lowerBound);
                }
            }
        }
        return this;
    }

    @NotNull
    /* renamed from: q */
    public final C84459n m265806q(int bit) {
        int[] iArr;
        int iM265812a;
        int i14 = this.lowerBound;
        int i15 = bit - i14;
        if (i15 >= 0 && i15 < 64) {
            long j14 = 1 << i15;
            long j15 = this.lowerSet;
            if ((j15 & j14) != 0) {
                return new C84459n(this.upperSet, (~j14) & j15, i14, this.belowBound);
            }
        } else if (i15 >= 64 && i15 < 128) {
            long j16 = 1 << (i15 - 64);
            long j17 = this.upperSet;
            if ((j17 & j16) != 0) {
                return new C84459n((~j16) & j17, this.lowerSet, i14, this.belowBound);
            }
        } else if (i15 < 0 && (iArr = this.belowBound) != null && (iM265812a = C84460o.m265812a(iArr, bit)) >= 0) {
            int length = iArr.length;
            int i16 = length - 1;
            if (i16 == 0) {
                return new C84459n(this.upperSet, this.lowerSet, this.lowerBound, null);
            }
            int[] iArr2 = new int[i16];
            if (iM265812a > 0) {
                ArraysKt___ArraysJvmKt.m123152j(iArr, iArr2, 0, 0, iM265812a);
            }
            if (iM265812a < i16) {
                ArraysKt___ArraysJvmKt.m123152j(iArr, iArr2, iM265812a, iM265812a + 1, length);
            }
            return new C84459n(this.upperSet, this.lowerSet, this.lowerBound, iArr2);
        }
        return this;
    }

    /* renamed from: s */
    public final boolean m265807s(int bit) {
        int[] iArr;
        int i14 = bit - this.lowerBound;
        return (i14 < 0 || i14 >= 64) ? (i14 < 64 || i14 >= 128) ? i14 <= 0 && (iArr = this.belowBound) != null && C84460o.m265812a(iArr, bit) >= 0 : (this.upperSet & (1 << (i14 - 64))) != 0 : (this.lowerSet & (1 << i14)) != 0;
    }

    /* renamed from: t */
    public final int m265808t(int i14) {
        int[] iArr = this.belowBound;
        if (iArr != null) {
            return iArr[0];
        }
        long j14 = this.lowerSet;
        if (j14 != 0) {
            return this.lowerBound + Long.numberOfTrailingZeros(j14);
        }
        long j15 = this.upperSet;
        return j15 != 0 ? this.lowerBound + 64 + Long.numberOfTrailingZeros(j15) : i14;
    }

    @NotNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(super.toString());
        sb4.append(" [");
        ArrayList arrayList = new ArrayList(C41064g.m123540y(this, 10));
        Iterator<Integer> it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(it.next().intValue()));
        }
        sb4.append(C84436b.m265696d(arrayList, null, null, null, 0, null, null, 63, null));
        sb4.append(']');
        return sb4.toString();
    }

    @NotNull
    /* renamed from: u */
    public final C84459n m265809u(@NotNull C84459n bits) {
        C84459n c84459n = f348048i;
        if (bits == c84459n) {
            return this;
        }
        if (this == c84459n) {
            return bits;
        }
        int i14 = bits.lowerBound;
        int i15 = this.lowerBound;
        if (i14 == i15) {
            int[] iArr = bits.belowBound;
            int[] iArr2 = this.belowBound;
            if (iArr == iArr2) {
                return new C84459n(this.upperSet | bits.upperSet, this.lowerSet | bits.lowerSet, i15, iArr2);
            }
        }
        int i16 = 0;
        if (this.belowBound == null) {
            int[] iArr3 = this.belowBound;
            if (iArr3 != null) {
                for (int i17 : iArr3) {
                    bits = bits.m265810v(i17);
                }
            }
            if (this.lowerSet != 0) {
                for (int i18 = 0; i18 < 64; i18++) {
                    if ((this.lowerSet & (1 << i18)) != 0) {
                        bits = bits.m265810v(this.lowerBound + i18);
                    }
                }
            }
            if (this.upperSet != 0) {
                while (i16 < 64) {
                    if ((this.upperSet & (1 << i16)) != 0) {
                        bits = bits.m265810v(i16 + 64 + this.lowerBound);
                    }
                    i16++;
                }
            }
            return bits;
        }
        int[] iArr4 = bits.belowBound;
        if (iArr4 != null) {
            for (int i19 : iArr4) {
                this = this.m265810v(i19);
            }
        }
        if (bits.lowerSet != 0) {
            for (int i24 = 0; i24 < 64; i24++) {
                if ((bits.lowerSet & (1 << i24)) != 0) {
                    this = this.m265810v(bits.lowerBound + i24);
                }
            }
        }
        if (bits.upperSet != 0) {
            while (i16 < 64) {
                if ((bits.upperSet & (1 << i16)) != 0) {
                    this = this.m265810v(i16 + 64 + bits.lowerBound);
                }
                i16++;
            }
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0085 A[PHI: r9
  0x0085: PHI (r9v5 java.util.ArrayList) = (r9v2 java.util.ArrayList), (r9v7 java.util.ArrayList) binds: [B:24:0x0064, B:26:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    @org.jetbrains.annotations.NotNull
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p760y0.C84459n m265810v(int r22) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p760y0.C84459n.m265810v(int):y0.n");
    }
}
