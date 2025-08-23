package p760y0;

import androidx.collection.C1770o0;
import androidx.collection.C1792z0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.C53476o1;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p760y0.AbstractC84456l;

/* compiled from: Snapshot.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\t\b\u0017\u0018\u0000 52\u00020\u0001:\u0001dBE\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ?\u0010\u0012\u001a\u00020\u00002\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u000eJ%\u0010\u0018\u001a\u00020\u00012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\bH\u0010¢\u0006\u0004\b\u001e\u0010\u000eJ\u000f\u0010\u001f\u001a\u00020\bH\u0010¢\u0006\u0004\b\u001f\u0010\u000eJ\u000f\u0010 \u001a\u00020\bH\u0010¢\u0006\u0004\b \u0010\u000eJ5\u0010&\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00022\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#\u0018\u00010\"2\u0006\u0010%\u001a\u00020\u0004H\u0000¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\bH\u0000¢\u0006\u0004\b(\u0010\u000eJ\u0017\u0010)\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b+\u0010*J\u0017\u0010.\u001a\u00020\b2\u0006\u0010-\u001a\u00020,H\u0000¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020\u0004H\u0000¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\b2\u0006\u00104\u001a\u000203H\u0010¢\u0006\u0004\b5\u00106R(\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0010X\u0090\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R(\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0010X\u0090\u0004¢\u0006\f\n\u0004\b;\u00108\u001a\u0004\b<\u0010:R\"\u0010A\u001a\u00020\u00028\u0010@\u0010X\u0090\u000e¢\u0006\u0012\n\u0004\b=\u0010&\u001a\u0004\b>\u0010?\"\u0004\b@\u0010*R:\u0010I\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010B2\u000e\u0010C\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010B8\u0010@VX\u0090\u000e¢\u0006\u0012\n\u0004\b>\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR*\u0010P\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010J8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b<\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010V\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u00102R\"\u0010[\u001a\u00020,8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010/R\u0016\u00100\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010&R\"\u0010b\u001a\u00020\\8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u0014\u0010c\u001a\u00020\\8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010_¨\u0006e"}, m122960d2 = {"Ly0/c;", "Ly0/k;", "", "id", "Ly0/n;", "invalid", "Lkotlin/Function1;", "", "", "readObserver", "writeObserver", "<init>", "(ILy0/n;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "R", "()V", "S", "A", "N", "Q", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ly0/c;", "Ly0/l;", "C", "()Ly0/l;", "d", "x", "(Lkotlin/jvm/functions/Function1;)Ly0/k;", "snapshot", "m", "(Ly0/k;)V", "n", "o", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "r", "snapshotId", "", "Ly0/i0;", "optimisticMerges", "invalidSnapshots", "I", "(ILjava/util/Map;Ly0/n;)Ly0/l;", "B", "J", "(I)V", "L", "", "handles", "M", "([I)V", "snapshots", "K", "(Ly0/n;)V", "Ly0/g0;", "state", "p", "(Ly0/g0;)V", "g", "Lkotlin/jvm/functions/Function1;", "H", "()Lkotlin/jvm/functions/Function1;", "h", "k", "i", "j", "()I", "w", "writeCount", "Landroidx/collection/o0;", "<set-?>", "Landroidx/collection/o0;", "E", "()Landroidx/collection/o0;", "P", "(Landroidx/collection/o0;)V", "modified", "", "Ljava/util/List;", "getMerged$runtime_release", "()Ljava/util/List;", "setMerged$runtime_release", "(Ljava/util/List;)V", "merged", "l", "Ly0/n;", "F", "()Ly0/n;", "setPreviousIds$runtime_release", "previousIds", "[I", "G", "()[I", "setPreviousPinnedSnapshots$runtime_release", "previousPinnedSnapshots", "", "Z", "D", "()Z", "O", "(Z)V", "applied", "readOnly", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y0.c */
/* loaded from: classes.dex */
public class C84438c extends AbstractC84454k {

    /* renamed from: q */
    public static final int f347985q = 8;

    /* renamed from: r */
    @NotNull
    public static final int[] f347986r = new int[0];

    /* renamed from: g, reason: from kotlin metadata */
    public final Function1<Object, Unit> readObserver;

    /* renamed from: h, reason: from kotlin metadata */
    public final Function1<Object, Unit> writeObserver;

    /* renamed from: i, reason: from kotlin metadata */
    public int writeCount;

    /* renamed from: j, reason: from kotlin metadata */
    public C1770o0<InterfaceC84447g0> modified;

    /* renamed from: k, reason: from kotlin metadata */
    public List<? extends InterfaceC84447g0> merged;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public C84459n previousIds;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public int[] previousPinnedSnapshots;

    /* renamed from: n, reason: from kotlin metadata */
    public int snapshots;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean applied;

    public C84438c(int i14, @NotNull C84459n c84459n, Function1<Object, Unit> function1, Function1<Object, Unit> function12) {
        super(i14, c84459n, null);
        this.readObserver = function1;
        this.writeObserver = function12;
        this.previousIds = C84459n.INSTANCE.m265811a();
        this.previousPinnedSnapshots = f347986r;
        this.snapshots = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0072  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m265699A() {
        /*
            r15 = this;
            androidx.collection.o0 r0 = r15.mo265702E()
            if (r0 == 0) goto L77
            r15.m265714R()
            r1 = 0
            r15.mo265713P(r1)
            int r1 = r15.getId()
            java.lang.Object[] r2 = r0.elements
            long[] r0 = r0.metadata
            int r3 = r0.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L77
            r4 = 0
            r5 = r4
        L1c:
            r6 = r0[r5]
            long r8 = ~r6
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L72
            int r8 = r5 - r3
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r4
        L36:
            if (r10 >= r8) goto L70
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.32E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L6c
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r2[r11]
            y0.g0 r11 = (p760y0.InterfaceC84447g0) r11
            y0.i0 r11 = r11.getFirstStateRecord()
        L4c:
            if (r11 == 0) goto L6c
            int r12 = r11.getSnapshotId()
            if (r12 == r1) goto L64
            y0.n r12 = r15.previousIds
            int r13 = r11.getSnapshotId()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            boolean r12 = kotlin.collections.CollectionsKt.m123339k0(r12, r13)
            if (r12 == 0) goto L67
        L64:
            r11.m265743h(r4)
        L67:
            y0.i0 r11 = r11.getNext()
            goto L4c
        L6c:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L36
        L70:
            if (r8 != r9) goto L77
        L72:
            if (r5 == r3) goto L77
            int r5 = r5 + 1
            goto L1c
        L77:
            r15.m265751b()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p760y0.C84438c.m265699A():void");
    }

    /* renamed from: B */
    public final void m265700B() {
        m265707J(getId());
        Unit unit = Unit.f159932a;
        if (getApplied() || getDisposed()) {
            return;
        }
        int id4 = getId();
        synchronized (C84461p.m265821I()) {
            int i14 = C84461p.f348063e;
            C84461p.f348063e = i14 + 1;
            mo265759u(i14);
            C84461p.f348062d = C84461p.f348062d.m265810v(getId());
        }
        mo265760v(C84461p.m265872z(getInvalid(), id4 + 1, getId()));
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0186  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p760y0.AbstractC84456l mo265674C() {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p760y0.C84438c.mo265674C():y0.l");
    }

    /* renamed from: D, reason: from getter */
    public final boolean getApplied() {
        return this.applied;
    }

    /* renamed from: E */
    public C1770o0<InterfaceC84447g0> mo265702E() {
        return this.modified;
    }

    @NotNull
    /* renamed from: F, reason: from getter */
    public final C84459n getPreviousIds() {
        return this.previousIds;
    }

    @NotNull
    /* renamed from: G, reason: from getter */
    public final int[] getPreviousPinnedSnapshots() {
        return this.previousPinnedSnapshots;
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: H */
    public Function1<Object, Unit> mo265717h() {
        return this.readObserver;
    }

    @NotNull
    /* renamed from: I */
    public final AbstractC84456l m265706I(int snapshotId, Map<AbstractC84451i0, ? extends AbstractC84451i0> optimisticMerges, @NotNull C84459n invalidSnapshots) {
        C84459n c84459n;
        Object[] objArr;
        long[] jArr;
        C84459n c84459n2;
        Object[] objArr2;
        long[] jArr2;
        int i14;
        AbstractC84451i0 abstractC84451i0M265835W;
        AbstractC84451i0 abstractC84451i0MergeRecords;
        C84459n c84459nM265809u = getInvalid().m265810v(getId()).m265809u(this.previousIds);
        C1770o0<InterfaceC84447g0> c1770o0Mo265702E = mo265702E();
        Intrinsics.m123812g(c1770o0Mo265702E);
        Object[] objArr3 = c1770o0Mo265702E.elements;
        long[] jArr3 = c1770o0Mo265702E.metadata;
        int length = jArr3.length - 2;
        ArrayList arrayList = null;
        List<? extends InterfaceC84447g0> listV0 = null;
        if (length >= 0) {
            int i15 = 0;
            while (true) {
                long j14 = jArr3[i15];
                if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i16 = 8;
                    int i17 = 8 - ((~(i15 - length)) >>> 31);
                    int i18 = 0;
                    while (i18 < i17) {
                        if ((j14 & 255) < 128) {
                            InterfaceC84447g0 interfaceC84447g0 = (InterfaceC84447g0) objArr3[(i15 << 3) + i18];
                            i14 = i16;
                            AbstractC84451i0 firstStateRecord = interfaceC84447g0.getFirstStateRecord();
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            ArrayList arrayList2 = arrayList;
                            AbstractC84451i0 abstractC84451i0M265835W2 = C84461p.m265835W(firstStateRecord, snapshotId, invalidSnapshots);
                            if (abstractC84451i0M265835W2 == null || (abstractC84451i0M265835W = C84461p.m265835W(firstStateRecord, getId(), c84459nM265809u)) == null) {
                                c84459n2 = c84459nM265809u;
                            } else {
                                c84459n2 = c84459nM265809u;
                                if (abstractC84451i0M265835W.getSnapshotId() != 1 && !Intrinsics.m123810e(abstractC84451i0M265835W2, abstractC84451i0M265835W)) {
                                    AbstractC84451i0 abstractC84451i0M265835W3 = C84461p.m265835W(firstStateRecord, getId(), getInvalid());
                                    if (abstractC84451i0M265835W3 == null) {
                                        C84461p.m265834V();
                                        throw new KotlinNothingValueException();
                                    }
                                    if (optimisticMerges == null || (abstractC84451i0MergeRecords = optimisticMerges.get(abstractC84451i0M265835W2)) == null) {
                                        abstractC84451i0MergeRecords = interfaceC84447g0.mergeRecords(abstractC84451i0M265835W, abstractC84451i0M265835W2, abstractC84451i0M265835W3);
                                    }
                                    if (abstractC84451i0MergeRecords == null) {
                                        return new AbstractC84456l.a(this);
                                    }
                                    if (!Intrinsics.m123810e(abstractC84451i0MergeRecords, abstractC84451i0M265835W3)) {
                                        if (Intrinsics.m123810e(abstractC84451i0MergeRecords, abstractC84451i0M265835W2)) {
                                            ArrayList arrayList3 = arrayList2 == null ? new ArrayList() : arrayList2;
                                            arrayList3.add(TuplesKt.m122991a(interfaceC84447g0, abstractC84451i0M265835W2.mo9483d()));
                                            if (listV0 == null) {
                                                listV0 = new ArrayList<>();
                                            }
                                            listV0.add(interfaceC84447g0);
                                            arrayList = arrayList3;
                                        } else {
                                            arrayList = arrayList2 == null ? new ArrayList() : arrayList2;
                                            arrayList.add(!Intrinsics.m123810e(abstractC84451i0MergeRecords, abstractC84451i0M265835W) ? TuplesKt.m122991a(interfaceC84447g0, abstractC84451i0MergeRecords) : TuplesKt.m122991a(interfaceC84447g0, abstractC84451i0M265835W.mo9483d()));
                                        }
                                    }
                                }
                            }
                            arrayList = arrayList2;
                        } else {
                            c84459n2 = c84459nM265809u;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i14 = i16;
                        }
                        j14 >>= i14;
                        i18++;
                        i16 = i14;
                        objArr3 = objArr2;
                        jArr3 = jArr2;
                        c84459nM265809u = c84459n2;
                    }
                    c84459n = c84459nM265809u;
                    objArr = objArr3;
                    jArr = jArr3;
                    if (i17 != i16) {
                        break;
                    }
                } else {
                    c84459n = c84459nM265809u;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                if (i15 == length) {
                    break;
                }
                i15++;
                objArr3 = objArr;
                jArr3 = jArr;
                c84459nM265809u = c84459n;
            }
        }
        if (arrayList != null) {
            m265700B();
            int size = arrayList.size();
            for (int i19 = 0; i19 < size; i19++) {
                Pair pair = (Pair) arrayList.get(i19);
                InterfaceC84447g0 interfaceC84447g02 = (InterfaceC84447g0) pair.m122967a();
                AbstractC84451i0 abstractC84451i0 = (AbstractC84451i0) pair.m122968b();
                abstractC84451i0.m265743h(getId());
                synchronized (C84461p.m265821I()) {
                    abstractC84451i0.m265742g(interfaceC84447g02.getFirstStateRecord());
                    interfaceC84447g02.prependStateRecord(abstractC84451i0);
                    Unit unit = Unit.f159932a;
                }
            }
        }
        if (listV0 != null) {
            int size2 = listV0.size();
            for (int i24 = 0; i24 < size2; i24++) {
                c1770o0Mo265702E.m6201x(listV0.get(i24));
            }
            List<? extends InterfaceC84447g0> list = this.merged;
            if (list != null) {
                listV0 = CollectionsKt.m123319V0(list, listV0);
            }
            this.merged = listV0;
        }
        return AbstractC84456l.b.f348034a;
    }

    /* renamed from: J */
    public final void m265707J(int id4) {
        synchronized (C84461p.m265821I()) {
            this.previousIds = this.previousIds.m265810v(id4);
            Unit unit = Unit.f159932a;
        }
    }

    /* renamed from: K */
    public final void m265708K(@NotNull C84459n snapshots) {
        synchronized (C84461p.m265821I()) {
            this.previousIds = this.previousIds.m265809u(snapshots);
            Unit unit = Unit.f159932a;
        }
    }

    /* renamed from: L */
    public final void m265709L(int id4) {
        if (id4 >= 0) {
            this.previousPinnedSnapshots = ArraysKt___ArraysJvmKt.m123137A(this.previousPinnedSnapshots, id4);
        }
    }

    /* renamed from: M */
    public final void m265710M(@NotNull int[] handles) {
        if (handles.length == 0) {
            return;
        }
        int[] iArr = this.previousPinnedSnapshots;
        if (iArr.length != 0) {
            handles = ArraysKt___ArraysJvmKt.m123138B(iArr, handles);
        }
        this.previousPinnedSnapshots = handles;
    }

    /* renamed from: N */
    public final void m265711N() {
        int length = this.previousPinnedSnapshots.length;
        for (int i14 = 0; i14 < length; i14++) {
            C84461p.m265837Y(this.previousPinnedSnapshots[i14]);
        }
    }

    /* renamed from: O */
    public final void m265712O(boolean z14) {
        this.applied = z14;
    }

    /* renamed from: P */
    public void mo265713P(C1770o0<InterfaceC84447g0> c1770o0) {
        this.modified = c1770o0;
    }

    @NotNull
    /* renamed from: Q */
    public C84438c mo265675Q(Function1<Object, Unit> readObserver, Function1<Object, Unit> writeObserver) {
        C84440d c84440d;
        m265762z();
        m265715S();
        m265707J(getId());
        synchronized (C84461p.m265821I()) {
            int i14 = C84461p.f348063e;
            C84461p.f348063e = i14 + 1;
            C84461p.f348062d = C84461p.f348062d.m265810v(i14);
            C84459n invalid = getInvalid();
            mo265760v(invalid.m265810v(i14));
            c84440d = new C84440d(i14, C84461p.m265872z(invalid, getId() + 1, i14), C84461p.m265824L(readObserver, mo265717h(), false, 4, null), C84461p.m265825M(writeObserver, mo265720k()), this);
        }
        if (getApplied() || getDisposed()) {
            return c84440d;
        }
        int id4 = getId();
        synchronized (C84461p.m265821I()) {
            int i15 = C84461p.f348063e;
            C84461p.f348063e = i15 + 1;
            mo265759u(i15);
            C84461p.f348062d = C84461p.f348062d.m265810v(getId());
            Unit unit = Unit.f159932a;
        }
        mo265760v(C84461p.m265872z(getInvalid(), id4 + 1, getId()));
        return c84440d;
    }

    /* renamed from: R */
    public final void m265714R() {
        if (this.applied) {
            C53476o1.m167580b("Unsupported operation on a snapshot that has been applied");
        }
    }

    /* renamed from: S */
    public final void m265715S() {
        if (!this.applied || this.pinningTrackingHandle >= 0) {
            return;
        }
        C53476o1.m167580b("Unsupported operation on a disposed or applied snapshot");
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: c */
    public void mo265716c() {
        C84461p.f348062d = C84461p.f348062d.m265806q(getId()).m265805p(this.previousIds);
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: d */
    public void mo265678d() {
        if (getDisposed()) {
            return;
        }
        super.mo265678d();
        mo265680n(this);
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: i */
    public boolean mo265718i() {
        return false;
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: j, reason: from getter */
    public int getWriteCount() {
        return this.writeCount;
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: k */
    public Function1<Object, Unit> mo265720k() {
        return this.writeObserver;
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: m */
    public void mo265679m(@NotNull AbstractC84454k snapshot) {
        this.snapshots++;
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: n */
    public void mo265680n(@NotNull AbstractC84454k snapshot) {
        if (!(this.snapshots > 0)) {
            C53476o1.m167579a("no pending nested snapshots");
        }
        int i14 = this.snapshots - 1;
        this.snapshots = i14;
        if (i14 != 0 || this.applied) {
            return;
        }
        m265699A();
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: o */
    public void mo265681o() {
        if (this.applied || getDisposed()) {
            return;
        }
        m265700B();
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: p */
    public void mo265721p(@NotNull InterfaceC84447g0 state) {
        C1770o0<InterfaceC84447g0> c1770o0Mo265702E = mo265702E();
        if (c1770o0Mo265702E == null) {
            c1770o0Mo265702E = C1792z0.m6303a();
            mo265713P(c1770o0Mo265702E);
        }
        c1770o0Mo265702E.m6185h(state);
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: r */
    public void mo265722r() {
        m265711N();
        super.mo265722r();
    }

    @Override // p760y0.AbstractC84454k
    /* renamed from: w */
    public void mo265723w(int i14) {
        this.writeCount = i14;
    }

    @Override // p760y0.AbstractC84454k
    @NotNull
    /* renamed from: x */
    public AbstractC84454k mo265682x(Function1<Object, Unit> readObserver) {
        C84442e c84442e;
        m265762z();
        m265715S();
        int id4 = getId();
        m265707J(getId());
        synchronized (C84461p.m265821I()) {
            int i14 = C84461p.f348063e;
            C84461p.f348063e = i14 + 1;
            C84461p.f348062d = C84461p.f348062d.m265810v(i14);
            c84442e = new C84442e(i14, C84461p.m265872z(getInvalid(), id4 + 1, i14), C84461p.m265824L(readObserver, mo265717h(), false, 4, null), this);
        }
        if (getApplied() || getDisposed()) {
            return c84442e;
        }
        int id5 = getId();
        synchronized (C84461p.m265821I()) {
            int i15 = C84461p.f348063e;
            C84461p.f348063e = i15 + 1;
            mo265759u(i15);
            C84461p.f348062d = C84461p.f348062d.m265810v(getId());
            Unit unit = Unit.f159932a;
        }
        mo265760v(C84461p.m265872z(getInvalid(), id5 + 1, getId()));
        return c84442e;
    }
}
