package cw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import cw3.InterfaceC20895m0;
import java.lang.Comparable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ThreadSafeHeap.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u000f\b\u0017\u0018\u0000*\u0012\b\u0000\u0010\u0003*\u00020\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0004j\u0002`\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\n\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00018\u0000H\u0001¢\u0006\u0004\b\u000f\u0010\tJ\u0017\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00028\u0000H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u0010H\u0082\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u0010H\u0082\u0010¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001fR$\u0010$\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00108F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010\u0018R\u0011\u0010'\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u000b\u0010(\u001a\u00020\u00048\u0002X\u0082\u0004¨\u0006)"}, m122960d2 = {"Lcw3/l0;", "Lcw3/m0;", "", "T", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "<init>", "()V", PhoneLaunchActivity.TAG, "()Lcw3/m0;", "j", "node", "", "h", "(Lcw3/m0;)Z", "b", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "i", "(I)Lcw3/m0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcw3/m0;)V", "m", "(I)V", "l", "", "g", "()[Lcw3/m0;", "n", "(II)V", "[Lcw3/m0;", "value", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()I", "k", "size", "e", "()Z", "isEmpty", "_size", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cw3.l0 */
/* loaded from: classes11.dex */
public class C20893l0<T extends InterfaceC20895m0 & Comparable<? super T>> {

    /* renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f71969b = AtomicIntegerFieldUpdater.newUpdater(C20893l0.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;
    public T[] a;

    @PublishedApi
    /* renamed from: a */
    public final void m61104a(@NotNull T node) {
        node.mo61119i(this);
        InterfaceC20895m0[] interfaceC20895m0ArrM61109g = m61109g();
        int iM61106c = m61106c();
        m61113k(iM61106c + 1);
        interfaceC20895m0ArrM61109g[iM61106c] = node;
        node.setIndex(iM61106c);
        m61115m(iM61106c);
    }

    @PublishedApi
    /* renamed from: b */
    public final T m61105b() {
        T[] tArr = this.a;
        if (tArr != null) {
            return tArr[0];
        }
        return null;
    }

    /* renamed from: c */
    public final int m61106c() {
        return f71969b.get(this);
    }

    /* renamed from: e */
    public final boolean m61107e() {
        return m61106c() == 0;
    }

    /* renamed from: f */
    public final T m61108f() {
        T t14;
        synchronized (this) {
            t14 = (T) m61105b();
        }
        return t14;
    }

    /* renamed from: g */
    public final T[] m61109g() {
        T[] tArr = this.a;
        if (tArr == null) {
            T[] tArr2 = (T[]) new InterfaceC20895m0[4];
            this.a = tArr2;
            return tArr2;
        }
        if (m61106c() < tArr.length) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, m61106c() * 2);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        T[] tArr3 = (T[]) ((InterfaceC20895m0[]) objArrCopyOf);
        this.a = tArr3;
        return tArr3;
    }

    /* renamed from: h */
    public final boolean m61110h(@NotNull T node) {
        boolean z14;
        synchronized (this) {
            if (node.mo61118a() == null) {
                z14 = false;
            } else {
                m61111i(node.getIndex());
                z14 = true;
            }
        }
        return z14;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
    @kotlin.PublishedApi
    @org.jetbrains.annotations.NotNull
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final T m61111i(int r6) {
        /*
            r5 = this;
            T extends cw3.m0 & java.lang.Comparable<? super T>[] r0 = r5.a
            kotlin.jvm.internal.Intrinsics.m123812g(r0)
            int r1 = r5.m61106c()
            r2 = -1
            int r1 = r1 + r2
            r5.m61113k(r1)
            int r1 = r5.m61106c()
            if (r6 >= r1) goto L3d
            int r1 = r5.m61106c()
            r5.m61116n(r6, r1)
            int r1 = r6 + (-1)
            int r1 = r1 / 2
            if (r6 <= 0) goto L3a
            r3 = r0[r6]
            kotlin.jvm.internal.Intrinsics.m123812g(r3)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            r4 = r0[r1]
            kotlin.jvm.internal.Intrinsics.m123812g(r4)
            int r3 = r3.compareTo(r4)
            if (r3 >= 0) goto L3a
            r5.m61116n(r6, r1)
            r5.m61115m(r1)
            goto L3d
        L3a:
            r5.m61114l(r6)
        L3d:
            int r6 = r5.m61106c()
            r6 = r0[r6]
            kotlin.jvm.internal.Intrinsics.m123812g(r6)
            r1 = 0
            r6.mo61119i(r1)
            r6.setIndex(r2)
            int r5 = r5.m61106c()
            r0[r5] = r1
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: cw3.C20893l0.m61111i(int):cw3.m0");
    }

    /* renamed from: j */
    public final T m61112j() {
        T t14;
        synchronized (this) {
            t14 = m61106c() > 0 ? (T) m61111i(0) : null;
        }
        return t14;
    }

    /* renamed from: k */
    public final void m61113k(int i14) {
        f71969b.set(this, i14);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m61114l(int r6) {
        /*
            r5 = this;
        L0:
            int r0 = r6 * 2
            int r1 = r0 + 1
            int r2 = r5.m61106c()
            if (r1 < r2) goto Lb
            goto L3e
        Lb:
            T extends cw3.m0 & java.lang.Comparable<? super T>[] r2 = r5.a
            kotlin.jvm.internal.Intrinsics.m123812g(r2)
            int r0 = r0 + 2
            int r3 = r5.m61106c()
            if (r0 >= r3) goto L2b
            r3 = r2[r0]
            kotlin.jvm.internal.Intrinsics.m123812g(r3)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            r4 = r2[r1]
            kotlin.jvm.internal.Intrinsics.m123812g(r4)
            int r3 = r3.compareTo(r4)
            if (r3 >= 0) goto L2b
            goto L2c
        L2b:
            r0 = r1
        L2c:
            r1 = r2[r6]
            kotlin.jvm.internal.Intrinsics.m123812g(r1)
            java.lang.Comparable r1 = (java.lang.Comparable) r1
            r2 = r2[r0]
            kotlin.jvm.internal.Intrinsics.m123812g(r2)
            int r1 = r1.compareTo(r2)
            if (r1 > 0) goto L3f
        L3e:
            return
        L3f:
            r5.m61116n(r6, r0)
            r6 = r0
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: cw3.C20893l0.m61114l(int):void");
    }

    /* renamed from: m */
    public final void m61115m(int i14) {
        while (i14 > 0) {
            T[] tArr = this.a;
            Intrinsics.m123812g(tArr);
            int i15 = (i14 - 1) / 2;
            T t14 = tArr[i15];
            Intrinsics.m123812g(t14);
            T t15 = tArr[i14];
            Intrinsics.m123812g(t15);
            if (((Comparable) t14).compareTo(t15) <= 0) {
                return;
            }
            m61116n(i14, i15);
            i14 = i15;
        }
    }

    /* renamed from: n */
    public final void m61116n(int i14, int j14) {
        T[] tArr = this.a;
        Intrinsics.m123812g(tArr);
        T t14 = tArr[j14];
        Intrinsics.m123812g(t14);
        T t15 = tArr[i14];
        Intrinsics.m123812g(t15);
        tArr[i14] = t14;
        tArr[j14] = t15;
        t14.setIndex(i14);
        t15.setIndex(j14);
    }
}
