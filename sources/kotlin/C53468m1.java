package kotlin;

import androidx.collection.C1750e0;
import androidx.collection.C1768n0;
import androidx.compose.runtime.C3049b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Composer.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\"\u0010!J\u0015\u0010#\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b#\u0010!R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b)\u0010*R\"\u0010.\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010(\u001a\u0004\b$\u0010*\"\u0004\b,\u0010-R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010%R\u001a\u00103\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00102R-\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0003048FX\u0086\u0084\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b+\u00107R\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0003098F¢\u0006\u0006\u001a\u0004\b5\u0010'\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006;"}, m122960d2 = {"Ln0/m1;", "", "", "Ln0/q0;", "keyInfos", "", "startIndex", "<init>", "(Ljava/util/List;I)V", Element.JSON_PROPERTY_KEY, "dataKey", "d", "(ILjava/lang/Object;)Ln0/q0;", "keyInfo", "", "h", "(Ln0/q0;)Z", UrlParamsAndKeys.originKey, UrlParamsAndKeys.destinationKey, "", "k", "(II)V", "count", "j", "(III)V", "insertIndex", "i", "(Ln0/q0;I)V", "group", "newCount", "n", "(II)Z", "m", "(Ln0/q0;)I", "g", "o", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "I", "e", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "l", "(I)V", "groupIndex", "usedKeys", "Landroidx/collection/e0;", "Ln0/i0;", "Landroidx/collection/e0;", "groupInfos", "Ln0/h1;", PhoneLaunchActivity.TAG, "Lkotlin/Lazy;", "()Landroidx/collection/n0;", "keyMap", "", "used", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n0.m1 */
/* loaded from: classes.dex */
public final class C53468m1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<C53483q0> keyInfos;

    /* renamed from: b, reason: from kotlin metadata */
    public final int startIndex;

    /* renamed from: c, reason: from kotlin metadata */
    public int groupIndex;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<C53483q0> usedKeys;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C1750e0<C53448i0> groupInfos;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Lazy keyMap;

    /* compiled from: Composer.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ln0/h1;", "", "Ln0/q0;", "g", "()Landroidx/collection/n0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: n0.m1$a */
    public static final class a extends Lambda implements Function0<C53444h1<Object, C53483q0>> {
        public a() {
            super(0);
        }

        @NotNull
        /* renamed from: g */
        public final C1768n0 m167506g() {
            C1768n0 c1768n0M12464K = C3049b.m12464K(C53468m1.this.m167492b().size());
            C53468m1 c53468m1 = C53468m1.this;
            int size = c53468m1.m167492b().size();
            for (int i14 = 0; i14 < size; i14++) {
                C53483q0 c53483q0 = c53468m1.m167492b().get(i14);
                C53444h1.m167440f(c1768n0M12464K, C3049b.m12456C(c53483q0), c53483q0);
            }
            return c1768n0M12464K;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C53444h1<Object, C53483q0> invoke() {
            return C53444h1.m167435a(m167506g());
        }
    }

    public C53468m1(@NotNull List<C53483q0> list, int i14) {
        this.keyInfos = list;
        this.startIndex = i14;
        if (!(i14 >= 0)) {
            C53476o1.m167579a("Invalid start index");
        }
        this.usedKeys = new ArrayList();
        C1750e0<C53448i0> c1750e0 = new C1750e0<>(0, 1, null);
        int size = list.size();
        int nodes = 0;
        for (int i15 = 0; i15 < size; i15++) {
            C53483q0 c53483q0 = this.keyInfos.get(i15);
            c1750e0.m6050t(c53483q0.getLocation(), new C53448i0(i15, nodes, c53483q0.getNodes()));
            nodes += c53483q0.getNodes();
        }
        this.groupInfos = c1750e0;
        this.keyMap = LazyKt__LazyJVMKt.m122956b(new a());
    }

    /* renamed from: a, reason: from getter */
    public final int getGroupIndex() {
        return this.groupIndex;
    }

    @NotNull
    /* renamed from: b */
    public final List<C53483q0> m167492b() {
        return this.keyInfos;
    }

    @NotNull
    /* renamed from: c */
    public final C1768n0 m167493c() {
        return ((C53444h1) this.keyMap.getValue()).getMap();
    }

    /* renamed from: d */
    public final C53483q0 m167494d(int key, Object dataKey) {
        return (C53483q0) C53444h1.m167439e(m167493c(), dataKey != null ? new JoinedKey(Integer.valueOf(key), dataKey) : Integer.valueOf(key));
    }

    /* renamed from: e, reason: from getter */
    public final int getStartIndex() {
        return this.startIndex;
    }

    @NotNull
    /* renamed from: f */
    public final List<C53483q0> m167496f() {
        return this.usedKeys;
    }

    /* renamed from: g */
    public final int m167497g(@NotNull C53483q0 keyInfo) {
        C53448i0 c53448i0M6180c = this.groupInfos.m6180c(keyInfo.getLocation());
        if (c53448i0M6180c != null) {
            return c53448i0M6180c.getNodeIndex();
        }
        return -1;
    }

    /* renamed from: h */
    public final boolean m167498h(@NotNull C53483q0 keyInfo) {
        return this.usedKeys.add(keyInfo);
    }

    /* renamed from: i */
    public final void m167499i(@NotNull C53483q0 keyInfo, int insertIndex) {
        this.groupInfos.m6050t(keyInfo.getLocation(), new C53448i0(-1, insertIndex, 0));
    }

    /* renamed from: j */
    public final void m167500j(int from, int to4, int count) {
        char c14;
        long j14;
        char c15;
        long j15;
        char c16 = 7;
        long j16 = -9187201950435737472L;
        if (from > to4) {
            C1750e0<C53448i0> c1750e0 = this.groupInfos;
            Object[] objArr = c1750e0.values;
            long[] jArr = c1750e0.metadata;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i14 = 0;
            while (true) {
                long j17 = jArr[i14];
                if ((((~j17) << c16) & j17 & j16) != j16) {
                    int i15 = 8 - ((~(i14 - length)) >>> 31);
                    int i16 = 0;
                    while (i16 < i15) {
                        if ((j17 & 255) < 128) {
                            c15 = c16;
                            C53448i0 c53448i0 = (C53448i0) objArr[(i14 << 3) + i16];
                            j15 = j16;
                            int nodeIndex = c53448i0.getNodeIndex();
                            if (from <= nodeIndex && nodeIndex < from + count) {
                                c53448i0.m167453e((nodeIndex - from) + to4);
                            } else if (to4 <= nodeIndex && nodeIndex < from) {
                                c53448i0.m167453e(nodeIndex + count);
                            }
                        } else {
                            c15 = c16;
                            j15 = j16;
                        }
                        j17 >>= 8;
                        i16++;
                        c16 = c15;
                        j16 = j15;
                    }
                    c14 = c16;
                    j14 = j16;
                    if (i15 != 8) {
                        return;
                    }
                } else {
                    c14 = c16;
                    j14 = j16;
                }
                if (i14 == length) {
                    return;
                }
                i14++;
                c16 = c14;
                j16 = j14;
            }
        } else {
            if (to4 <= from) {
                return;
            }
            C1750e0<C53448i0> c1750e02 = this.groupInfos;
            Object[] objArr2 = c1750e02.values;
            long[] jArr2 = c1750e02.metadata;
            int length2 = jArr2.length - 2;
            if (length2 < 0) {
                return;
            }
            int i17 = 0;
            while (true) {
                long j18 = jArr2[i17];
                if ((((~j18) << 7) & j18 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i18 = 8 - ((~(i17 - length2)) >>> 31);
                    for (int i19 = 0; i19 < i18; i19++) {
                        if ((j18 & 255) < 128) {
                            C53448i0 c53448i02 = (C53448i0) objArr2[(i17 << 3) + i19];
                            int nodeIndex2 = c53448i02.getNodeIndex();
                            if (from <= nodeIndex2 && nodeIndex2 < from + count) {
                                c53448i02.m167453e((nodeIndex2 - from) + to4);
                            } else if (from + 1 <= nodeIndex2 && nodeIndex2 < to4) {
                                c53448i02.m167453e(nodeIndex2 - count);
                            }
                        }
                        j18 >>= 8;
                    }
                    if (i18 != 8) {
                        return;
                    }
                }
                if (i17 == length2) {
                    return;
                } else {
                    i17++;
                }
            }
        }
    }

    /* renamed from: k */
    public final void m167501k(int from, int to4) {
        char c14;
        long j14;
        char c15;
        long j15;
        char c16 = 7;
        long j16 = -9187201950435737472L;
        if (from > to4) {
            C1750e0<C53448i0> c1750e0 = this.groupInfos;
            Object[] objArr = c1750e0.values;
            long[] jArr = c1750e0.metadata;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i14 = 0;
            while (true) {
                long j17 = jArr[i14];
                if ((((~j17) << c16) & j17 & j16) != j16) {
                    int i15 = 8 - ((~(i14 - length)) >>> 31);
                    int i16 = 0;
                    while (i16 < i15) {
                        if ((j17 & 255) < 128) {
                            c15 = c16;
                            C53448i0 c53448i0 = (C53448i0) objArr[(i14 << 3) + i16];
                            j15 = j16;
                            int slotIndex = c53448i0.getSlotIndex();
                            if (slotIndex == from) {
                                c53448i0.m167454f(to4);
                            } else if (to4 <= slotIndex && slotIndex < from) {
                                c53448i0.m167454f(slotIndex + 1);
                            }
                        } else {
                            c15 = c16;
                            j15 = j16;
                        }
                        j17 >>= 8;
                        i16++;
                        c16 = c15;
                        j16 = j15;
                    }
                    c14 = c16;
                    j14 = j16;
                    if (i15 != 8) {
                        return;
                    }
                } else {
                    c14 = c16;
                    j14 = j16;
                }
                if (i14 == length) {
                    return;
                }
                i14++;
                c16 = c14;
                j16 = j14;
            }
        } else {
            if (to4 <= from) {
                return;
            }
            C1750e0<C53448i0> c1750e02 = this.groupInfos;
            Object[] objArr2 = c1750e02.values;
            long[] jArr2 = c1750e02.metadata;
            int length2 = jArr2.length - 2;
            if (length2 < 0) {
                return;
            }
            int i17 = 0;
            while (true) {
                long j18 = jArr2[i17];
                if ((((~j18) << 7) & j18 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i18 = 8 - ((~(i17 - length2)) >>> 31);
                    for (int i19 = 0; i19 < i18; i19++) {
                        if ((j18 & 255) < 128) {
                            C53448i0 c53448i02 = (C53448i0) objArr2[(i17 << 3) + i19];
                            int slotIndex2 = c53448i02.getSlotIndex();
                            if (slotIndex2 == from) {
                                c53448i02.m167454f(to4);
                            } else if (from + 1 <= slotIndex2 && slotIndex2 < to4) {
                                c53448i02.m167454f(slotIndex2 - 1);
                            }
                        }
                        j18 >>= 8;
                    }
                    if (i18 != 8) {
                        return;
                    }
                }
                if (i17 == length2) {
                    return;
                } else {
                    i17++;
                }
            }
        }
    }

    /* renamed from: l */
    public final void m167502l(int i14) {
        this.groupIndex = i14;
    }

    /* renamed from: m */
    public final int m167503m(@NotNull C53483q0 keyInfo) {
        C53448i0 c53448i0M6180c = this.groupInfos.m6180c(keyInfo.getLocation());
        if (c53448i0M6180c != null) {
            return c53448i0M6180c.getSlotIndex();
        }
        return -1;
    }

    /* renamed from: n */
    public final boolean m167504n(int group, int newCount) {
        int nodeIndex;
        C53448i0 c53448i0M6180c = this.groupInfos.m6180c(group);
        if (c53448i0M6180c == null) {
            return false;
        }
        int nodeIndex2 = c53448i0M6180c.getNodeIndex();
        int nodeCount = newCount - c53448i0M6180c.getNodeCount();
        c53448i0M6180c.m167452d(newCount);
        if (nodeCount == 0) {
            return true;
        }
        C1750e0<C53448i0> c1750e0 = this.groupInfos;
        Object[] objArr = c1750e0.values;
        long[] jArr = c1750e0.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i14 = 0;
        while (true) {
            long j14 = jArr[i14];
            if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i15 = 8 - ((~(i14 - length)) >>> 31);
                for (int i16 = 0; i16 < i15; i16++) {
                    if ((255 & j14) < 128) {
                        C53448i0 c53448i0 = (C53448i0) objArr[(i14 << 3) + i16];
                        if (c53448i0.getNodeIndex() >= nodeIndex2 && !Intrinsics.m123810e(c53448i0, c53448i0M6180c) && (nodeIndex = c53448i0.getNodeIndex() + nodeCount) >= 0) {
                            c53448i0.m167453e(nodeIndex);
                        }
                    }
                    j14 >>= 8;
                }
                if (i15 != 8) {
                    return true;
                }
            }
            if (i14 == length) {
                return true;
            }
            i14++;
        }
    }

    /* renamed from: o */
    public final int m167505o(@NotNull C53483q0 keyInfo) {
        C53448i0 c53448i0M6180c = this.groupInfos.m6180c(keyInfo.getLocation());
        return c53448i0M6180c != null ? c53448i0M6180c.getNodeCount() : keyInfo.getNodes();
    }
}
